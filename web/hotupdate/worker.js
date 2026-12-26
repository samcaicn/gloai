/* LvMuZhibo APK 热更新代理（独立 Pages Worker，照搬 WeAuto 的 updateProxy 模式）。
 *
 * 服务端只做两件事：用只读 GITHUB_TOKEN 查 samcaicn/gloai 的 speech-apk-* artifact；
 * 把 zip 流式回包给客户端（大陆设备直连 GitHub/Azure 困难）。token 只在服务端，
 * 客户端零密钥；版本口径 = artifact 名尾号 = CI 注入的 versionCode（100+run_number）。
 *
 * 端点：
 *   GET /health                    健康检查
 *   GET /api/update-android        最新构建元信息（version_code/size/artifact）
 *   GET /api/update-android/download  最新 artifact zip 流式回包
 *   GET /model-manifest.json       大文件（模型）四层源清单，随 GitHub Release 动态生成
 *   GET /api/model/azure/:name     把 Release asset 实时翻译成 Azure CDN 直链（302，签名永远新鲜）
 *   GET /api/model/r2/:name        302 到 R2 兜底桶（配置 R2_BASE 后启用）
 *
 * ── 大文件下载铁律（所有项目通用）──────────────────────────────────
 *   ① AZURE   GitHub Release asset 302 直链（release-assets.githubusercontent.com，
 *             国内快）。签名 1 小时过期 → 本端点运行时翻译，绝不固化到客户端。
 *   ② HF      hf-mirror.com 镜像（国内稳定）
 *   ③ MODELSCOPE 魔搭 modelscope.cn（国内源，配置 MODELSCOPE_BASE 后启用）
 *   ④ R2      自建 R2 静态桶（*.r2.dev，最终兜底，配置 R2_BASE 后启用）
 *   ⑤ GITHUB  github.com 永久中转（最后兜底）
 *   GitHub Action 只负责下载/校验/上传 Release asset；manifest 由本 Worker 读
 *   GitHub Release API 动态生成，asset 的 size/sha256(digest) 直接取 GitHub，
 *   因此模型一更新，客户端无需改代码、无需重新部署 Worker。
 */
'use strict';

import { handleMember } from './member.js';
import { handleEalive, serveUpload } from './ealive.js';

// 统一服务 kuai-zhibo.pages.dev：热更新 + 业务 API(TTS/话术) + 会员系统
// 所有 Key 只在 Pages secrets，客户端零密钥；已彻底脱离 lvmuzhibo.top / SSO。

const ARTIFACT_PREFIX = 'speech-apk-';
const OWNER = 'samcaicn';
const REPO = 'gloai';
const UA = 'Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Mobile Safari/537.36';

// ── 大文件源配置（按需在 Pages 环境变量里覆盖，无需改代码重新部署）──────
const MODEL_RELEASE_TAG = 'asr-models';
const HF_SENSE_VOICE_BASE =
  'https://hf-mirror.com/csukuangfj/sherpa-onnx-sense-voice-zh-en-ja-ko-yue-2024-07-17/resolve/main';
// 魔搭/R2 可选： Pages 里配 MODELSCOPE_BASE（如 https://www.modelscope.cn/models/<ns>/<repo>/resolve/master）
// 与 R2_BASE（如 https://<bucket>.r2.dev/sense-voice）后自动进入 manifest 的 fallback 链。

function json(obj, status = 200) {
  return new Response(JSON.stringify(obj), {
    status,
    headers: {
      'content-type': 'application/json; charset=utf-8',
      'access-control-allow-origin': '*',
      'cache-control': 'no-store',
    },
  });
}

/** 列出未过期且匹配 speech-apk-* 的 artifact，按更新时间倒序取最新。 */
async function latestArtifact(env) {
  const token = (env.GITHUB_TOKEN || '').trim();
  if (!token) throw Object.assign(new Error('github_token_missing'), { code: 503 });
  const r = await fetch(`https://api.github.com/repos/${OWNER}/${REPO}/actions/artifacts?per_page=100`, {
    headers: { Authorization: `Bearer ${token}`, Accept: 'application/vnd.github+json', 'user-agent': UA },
  });
  if (!r.ok) throw Object.assign(new Error(`github_api_error_${r.status}`), { code: 502 });
  const data = await r.json();
  const arts = (data.artifacts || []).filter(
    (a) => !a.expired && typeof a.name === 'string' && a.name.startsWith(ARTIFACT_PREFIX)
  );
  arts.sort((a, b) => (a.updated_at < b.updated_at ? 1 : a.updated_at > b.updated_at ? -1 : 0));
  if (!arts.length) throw Object.assign(new Error('no_artifact'), { code: 404 });
  return arts[0];
}

function versionOf(name) {
  const m = String(name || '').match(/(\d+)\s*$/);
  return m ? parseInt(m[1], 10) : 0;
}

/** 取 artifact 的无鉴权签名直链。坑：Workers fetch 跟随跨域 302 会带 Authorization，
 *  Azure SAS 拒绝「签名 URL + 无效 Bearer」组合（实测 401）——必须 redirect:"manual"。 */
async function signedUrl(target, token) {
  const res = await fetch(target.archive_download_url, {
    headers: { Authorization: `Bearer ${token}`, 'user-agent': UA },
    redirect: 'manual',
  });
  if (res.status === 301 || res.status === 302 || res.status === 303 || res.status === 307 || res.status === 308) {
    const loc = res.headers.get('location');
    if (loc) return loc;
  }
  return target.archive_download_url;
}

/** 查 GitHub Release（tag=MODEL_RELEASE_TAG）的 assets，返回 [{name,size,sha256,url}]。
 *  sha256 取 GitHub 的 digest 字段（sha256:xxx），CI 上传 asset 时 GitHub 自动算。 */
async function modelAssets(env) {
  const headers = { Accept: 'application/vnd.github+json', 'user-agent': UA };
  const token = (env.GITHUB_TOKEN || '').trim();
  if (token) headers.Authorization = `Bearer ${token}`;
  const r = await fetch(
    `https://api.github.com/repos/${OWNER}/${REPO}/releases/tags/${MODEL_RELEASE_TAG}`,
    { headers }
  );
  if (!r.ok) throw Object.assign(new Error(`release_api_${r.status}`), { code: 502 });
  const rel = await r.json();
  const assets = (rel.assets || []).map((a) => {
    const digest = String(a.digest || '');
    const sha256 = digest.startsWith('sha256:') ? digest.slice(7) : '';
    return { name: a.name, size: a.size || 0, sha256, url: a.browser_download_url };
  });
  return assets;
}

/** 把某个 Release asset 的 browser_download_url 翻译成 Azure CDN 直链。
 *  GitHub Release asset 下载走 302 → release-assets.githubusercontent.com（Azure），
 *  签名 1 小时过期，所以每次请求现翻译；redirect:manual 拿 Location。 */
async function azureDirect(assetName, env) {
  const assets = await modelAssets(env);
  const asset = assets.find((a) => a.name === assetName);
  if (!asset) throw Object.assign(new Error('asset_not_found'), { code: 404 });
  const res = await fetch(asset.url, { redirect: 'manual', headers: { 'user-agent': UA } });
  const loc = res.headers.get('location');
  if ([301, 302, 303, 307, 308].includes(res.status) && loc) return loc;
  // 有些情况直接 200（未跟随），退回用原 URL 让客户端自己跟
  return asset.url;
}

/** 动态生成大文件四层源清单。 */
async function modelManifest(env, origin) {
  const assets = await modelAssets(env);
  const files = {};
  for (const a of assets) {
    const urls = {
      // Azure 直链走本 Worker 的实时翻译端点，签名永远新鲜
      AZURE: `${origin}/api/model/azure/${encodeURIComponent(a.name)}`,
      HF: `${HF_SENSE_VOICE_BASE}/${a.name}`,
      GITHUB: a.url,
    };
    const msBase = (env.MODELSCOPE_BASE || '').trim().replace(/\/+$/, '');
    const r2Base = (env.R2_BASE || '').trim().replace(/\/+$/, '');
    if (msBase) urls.MODELSCOPE = `${msBase}/${a.name}`;
    if (r2Base) urls.R2 = `${r2Base}/${a.name}`;
    files[a.name] = { size: a.size, sha256: a.sha256, urls };
  }
  return {
    ok: true,
    version: 1,
    model: 'sense-voice-int8',
    generatedAt: new Date().toISOString(),
    files,
  };
}

// ═══════════════════════════════════════════════════════════════
// 业务 API：豆包 TTS / 声音克隆 / 话术代理（对接 kuai-zhibo.pages.dev）
// ═══════════════════════════════════════════════════════════════

// 内置默认角色图标：静态托管不可靠，改由 Worker 直接输出图片字节
import { VOICE_ICON_PNG_BASE64 } from './voice-icon.js';

const VOICE_ICON_BYTES = Uint8Array.from(atob(VOICE_ICON_PNG_BASE64), (c) => c.charCodeAt(0));

/** GET /voice-icons/* ：返回内置默认头像 */
function serveVoiceIcon(env) {
// 诊断：记录图片请求，用于确认客户端是否真的拉取头像
try {
  if (env && env.DB) {
    env.DB.prepare('INSERT INTO kzb_diag (member_id, path, body) VALUES (?, ?, ?)')
      .bind(0, 'IMG voice-icon', new Date().toISOString()).run();
  }
} catch (e) {}
return new Response(VOICE_ICON_BYTES.slice(), {
    status: 200,
    headers: {
      'content-type': 'image/png',
      'cache-control': 'public, max-age=86400',
      'access-control-allow-origin': '*',
    },
  });
}

const V3_BASE = 'https://voice.cn-beijing.volces.com/api/v3/text-to-speech/';
const VOICE_CLONE = 'https://openspeech.bytedance.com/api/v3/tts/voice_clone';
// ── 服务端 AI（App 直接请求 worker，无需自带 key）─────────────────
// 默认走阿里云 DashScope 兼容模式（通义千问），密钥 DASHSCOPE_API_KEY。
const DASHSCOPE_CHAT_BASE = 'https://dashscope.aliyuncs.com/compatible-mode/v1';

/** DashScope OpenAI 兼容对话：返回文本内容。 */
async function dashChat(env, messages, model, temperature) {
  if (!env.DASHSCOPE_API_KEY) throw Object.assign(new Error('服务端未配置 DASHSCOPE_API_KEY'), { code: 500 });
  const m = String(model || env.AI_MODEL || 'qwen-plus').slice(0, 80);
  const upstream = await fetch(DASHSCOPE_CHAT_BASE + '/chat/completions', {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + env.DASHSCOPE_API_KEY, 'content-type': 'application/json; charset=utf-8' },
    body: JSON.stringify({
      model: m, messages,
      temperature: Math.min(1.5, Math.max(0, Number(temperature) || 0.8)),
      stream: false,
    }),
    signal: AbortSignal.timeout(30000),
  });
  const text = await upstream.text();
  if (!upstream.ok) throw Object.assign(new Error(`AI 上游 ${upstream.status}: ${text.slice(0, 200)}`), { code: 502 });
  let data; try { data = JSON.parse(text); } catch { throw Object.assign(new Error('AI 上游响应非 JSON'), { code: 502 }); }
  const content = String(data?.choices?.[0]?.message?.content || '').trim();
  if (!content) throw Object.assign(new Error('AI 未返回内容'), { code: 502 });
  return { content, model: m };
}

/** 把 OpenAI 风格响应统一包装成 chat.completion */
function chatCompletionReply(content, model) {
  return jsonCors({
    id: 'chatcmpl-' + crypto.randomUUID().replaceAll('-', '').slice(0, 24),
    object: 'chat.completion', created: Math.floor(Date.now() / 1000),
    model: model || 'qwen-plus',
    choices: [{ index: 0, message: { role: 'assistant', content }, finish_reason: 'stop' }],
    usage: { prompt_tokens: 0, completion_tokens: 0, total_tokens: 0 },
  });
}
const ALLOWED_VOICES = new Set([
  'multi_female_huoliyingxiao_nv_v3_uranus_bigtts',
  'multi_female_tvbnv_v3_uranus_bigtts',
  'multi_female_mizai_v3_uranus_bigtts',
  'multi_male_qingcang_v3_uranus_bigtts',
  'multi_female_qiaopinv_v3_uranus_bigtts',
]);
const INSTRUCTIONS =
  '直播间带货主播的语气，热情、有感染力，语速稍快，重音明显，口语化，像在跟直播间老朋友唠嗑，重点词上调，不要新闻联播式播报';

function jsonCors(body, status = 200) {
  return new Response(JSON.stringify(body), {
    status,
    headers: {
      'content-type': 'application/json; charset=utf-8',
      'access-control-allow-origin': '*',
      'access-control-allow-headers': 'Authorization,Content-Type',
      'access-control-allow-methods': 'GET,POST,OPTIONS',
      'cache-control': 'no-store',
    },
  });
}

/** 业务 API 鉴权：自建会员 token（会员系统在 member.js 里签发），不再走 SSO */
async function memberAuth(request, env, db) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : h.trim();
  if (!token) return { ok: false, resp: jsonCors({ error: '缺少 token' }, 401) };
  // 复用 member.js 的 token 校验（HMAC ADMIN_SECRET）
  try {
    const mod = await import('./member.js');
    const payload = await mod.verifyToken(token, env.ADMIN_SECRET || 'change-me');
    if (!payload) return { ok: false, resp: jsonCors({ error: 'token 无效或过期' }, 401) };
    if (payload.role === 'admin') return { ok: true, member: { id: 0, username: payload.name }, sub: String(payload.sub) };
    const id = parseInt(String(payload.sub || '').split(':')[1], 10);
    const member = await mod.getMemberById(db, id);
    if (!member || member.status !== 'active') return { ok: false, resp: jsonCors({ error: '会员状态异常' }, 403) };
    // 到期检查
    if (member.expires_at && new Date(member.expires_at) < new Date()) {
      return { ok: false, resp: jsonCors({ error: '会员已到期' }, 403) };
    }
    return { ok: true, member, sub: String(payload.sub) };
  } catch (e) {
    return { ok: false, resp: jsonCors({ error: '鉴权异常: ' + String(e?.message || e) }, 500) };
  }
}

/** 从音色库解析阿里复刻音色：voice 可传 ali_voice_id / 原App src_id / 音色名 */
async function resolveAliVoice(db, v) {
  if (!db || !v) return null;
  const s = String(v).trim();
  if (!s) return null;
  let row = await db.prepare('SELECT name, ali_voice_id, ali_model, dialect, demo_url FROM kzb_voices WHERE ali_voice_id = ? AND is_active = 1').bind(s).first();
  if (!row && /^\d+$/.test(s)) row = await db.prepare('SELECT name, ali_voice_id, ali_model, dialect, demo_url FROM kzb_voices WHERE src_id = ? AND is_active = 1').bind(parseInt(s, 10)).first();
  if (!row) row = await db.prepare('SELECT name, ali_voice_id, ali_model, dialect, demo_url FROM kzb_voices WHERE name = ? AND is_active = 1').bind(s).first();
  return row && row.ali_voice_id ? row : null;
}

/** 额度检查 + 扣减（score = 剩余可合成字符）+ 用量流水。admin 免额度。 */
async function chargeQuota(db, member, chars, voiceId) {
  if (!member || !member.id) return null; // admin 不计费
  const cur = await db.prepare('SELECT score FROM kzb_members WHERE id = ?').bind(member.id).first();
  if (!cur || (cur.score || 0) < chars) {
    return jsonCors({ error: `语音余额不足（剩 ${cur?.score || 0} 字符，本次需 ${chars}），请兑换券码充值` }, 402);
  }
  await db.batch([
    db.prepare('UPDATE kzb_members SET score = score - ? WHERE id = ?').bind(chars, member.id),
    db.prepare('INSERT INTO kzb_tts_usage (member_id, voice_id, chars, memo) VALUES (?, ?, ?, ?)').bind(member.id, String(voiceId || ''), chars, 'TTS合成'),
  ]);
  return null;
}

/** 阿里 CosyVoice 合成（复刻音色），返回 wav 音频流 */
async function aliTts(env, text, aliVoiceId, model, speed) {
  if (!env.DASHSCOPE_API_KEY) throw Object.assign(new Error('服务端未配置 DASHSCOPE_API_KEY'), { code: 500 });
  const payload = {
    model: model || 'cosyvoice-v3-flash',
    input: {
      text, voice: aliVoiceId, format: 'wav', sample_rate: 24000, volume: 50,
      speech_rate: Math.min(2, Math.max(0.5, Number(speed) || 1.0)),
    },
  };
  const upstream = await fetch('https://dashscope.aliyuncs.com/api/v1/services/audio/tts/SpeechSynthesizer', {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + env.DASHSCOPE_API_KEY, 'content-type': 'application/json; charset=utf-8' },
    body: JSON.stringify(payload),
    signal: AbortSignal.timeout(60000),
  });
  if (!upstream.ok) {
    const detail = (await upstream.text()).slice(0, 300);
    throw Object.assign(new Error(`CosyVoice 上游 ${upstream.status}: ${detail}`), { code: 502 });
  }
  const data = await upstream.json();
  const b64 = data?.output?.audio?.data;
  if (b64) {
    const bytes = Uint8Array.from(atob(b64), (c) => c.charCodeAt(0));
    return new Response(bytes, { status: 200, headers: {
      'content-type': 'audio/wav', 'cache-control': 'no-store',
      'access-control-allow-origin': '*', 'x-tts-voice': aliVoiceId,
    }});
  }
  const url = data?.output?.audio?.url;
  if (url) {
    // DashScope 有时只回临时下载 URL（不回 base64），服务端拉取后回传音频流
    const dl = await fetch(url, { signal: AbortSignal.timeout(30000) });
    if (!dl.ok || !dl.body) throw Object.assign(new Error(`音频下载失败 ${dl.status}`), { code: 502 });
    return new Response(dl.body, { status: 200, headers: {
      'content-type': 'audio/wav', 'cache-control': 'no-store',
      'access-control-allow-origin': '*', 'x-tts-voice': aliVoiceId,
    }});
  }
  throw Object.assign(new Error('CosyVoice 未返回音频'), { code: 502 });
}

/** 豆包 3.0 流式合成 */
async function doTts(request, env, member) {
  let body;
  try { body = await request.json(); } catch { return jsonCors({ error: '请求体不是 JSON' }, 400); }
  const text = typeof body.text === 'string' ? body.text.trim() : '';
  const voice = typeof (body.voice || body.voice_id) === 'string' ? String(body.voice || body.voice_id) : String(body.voice_id || '');
  if (!text) return jsonCors({ error: 'text 为空' }, 400);
  if (text.length > 2000) return jsonCors({ error: 'text 超过 2000 字' }, 413);
  const cloneSpeaker = typeof body.cloneSpeaker === 'string' && body.cloneSpeaker.startsWith('S_') ? body.cloneSpeaker : '';

  // ① 音色库（阿里复刻音色）优先：voice 可传 ali_voice_id / 原App id / 音色名
  if (env.DB) {
    const ali = await resolveAliVoice(env.DB, voice);
    if (ali) {
      const charge = await chargeQuota(env.DB, member, text.length, ali.ali_voice_id);
      if (charge) return charge;
      try {
        return await aliTts(env, text, ali.ali_voice_id, ali.ali_model, body.speed);
      } catch (e) {
        return jsonCors({ error: String(e?.message || e).slice(0, 200) }, e.code || 500);
      }
    }
  }
  // ② 豆包内置音色 / 自克隆 speaker
  if (!cloneSpeaker && !ALLOWED_VOICES.has(voice)) return jsonCors({ error: 'voice 不在白名单且不在音色库' }, 400);
  if (env.DB) {
    const charge = await chargeQuota(env.DB, member, text.length, voice);
    if (charge) return charge;
  }
  if (!env.DOUBAO_API_KEY) return jsonCors({ error: '服务端未配置 DOUBAO_API_KEY' }, 500);

  const speed = Math.min(2, Math.max(0.5, Number(body.speed) || 1.08));
  const pitch = Math.min(12, Math.max(-12, Number(body.pitch) || 0));
  const voiceId = cloneSpeaker || voice;
  const payload = {
    text, model_id: 'doubao-seed-tts-3.0', language_code: 'auto', instructions: INSTRUCTIONS,
    output_format: { format: 'mp3', sample_rate: 24000, bit_rate: 64000 }, enable_subtitle: false,
    voice_settings: cloneSpeaker ? { speed, pitch, similarity_boost: true } : { speed, pitch },
  };
  try {
    const upstream = await fetch(V3_BASE + encodeURIComponent(voiceId) + '/streaming', {
      method: 'POST',
      headers: { 'X-Api-Key': env.DOUBAO_API_KEY, 'X-Request-Id': crypto.randomUUID(), 'content-type': 'application/json; charset=utf-8' },
      body: JSON.stringify(payload),
    });
    if (!upstream.ok || !upstream.body) {
      const detail = (await upstream.text()).slice(0, 200);
      return jsonCors({ error: `TTS 上游 ${upstream.status}`, detail }, 502);
    }
    const chunks = []; let total = 0; const decoder = new TextDecoder(); let buffer = '';
    for await (const piece of upstream.body) {
      buffer += decoder.decode(piece, { stream: true });
      let idx;
      while ((idx = buffer.indexOf('\n')) >= 0) {
        const line = buffer.slice(0, idx).trim(); buffer = buffer.slice(idx + 1);
        if (!line) continue;
        let ev; try { ev = JSON.parse(line); } catch { continue; }
        if (ev.event === 'audio' && typeof ev.audio === 'string') {
          const bytes = Uint8Array.from(atob(ev.audio), (c) => c.charCodeAt(0));
          chunks.push(bytes); total += bytes.length;
        } else if (ev.event === 'error') {
          return jsonCors({ error: 'TTS 上游返回错误', detail: String(ev.error?.message || '').slice(0, 120) }, 502);
        }
      }
    }
    if (total < 100) return jsonCors({ error: 'TTS 音频为空' }, 502);
    const out = new Uint8Array(total); let off = 0;
    for (const c of chunks) { out.set(c, off); off += c.length; }
    return new Response(out, { status: 200, headers: {
      'content-type': 'audio/mpeg', 'cache-control': 'no-store',
      'access-control-allow-origin': '*', 'x-tts-voice': voiceId,
    }});
  } catch (e) {
    return jsonCors({ error: `TTS 异常 ${String(e?.message || e).slice(0, 100)}` }, 500);
  }
}

/** 声音克隆 */
async function doClone(request, env) {
  let body;
  try { body = await request.json(); } catch { return jsonCors({ error: '请求体不是 JSON' }, 400); }
  const audio = typeof body.audioBase64 === 'string' ? body.audioBase64 : '';
  if (!audio || audio.length > 4 * 1024 * 1024) return jsonCors({ error: '音频为空或过大' }, 400);
  if (!env.DOUBAO_API_KEY) return jsonCors({ error: '服务端未配置 DOUBAO_API_KEY' }, 500);
  const payload = {
    audio: { data: audio, format: 'wav' },
    speaker_id: 'S_' + crypto.randomUUID().replaceAll('-', '').slice(0, 12),
    language: 0,
    extra_params: { demo_text: typeof body.demoText === 'string' ? body.demoText.slice(0, 100) : '大家好，欢迎来到直播间' },
  };
  try {
    const upstream = await fetch(VOICE_CLONE, {
      method: 'POST',
      headers: { 'X-Api-Key': env.DOUBAO_API_KEY, 'X-Api-Request-Id': crypto.randomUUID(), 'content-type': 'application/json; charset=utf-8' },
      body: JSON.stringify(payload),
    });
    const text = await upstream.text();
    if (!upstream.ok) return jsonCors({ error: `复刻上游 ${upstream.status}`, detail: text.slice(0, 200) }, 502);
    let obj = {}; try { obj = JSON.parse(text); } catch { return jsonCors({ error: '复刻响应非 JSON' }, 502); }
    const speakerId = obj.speaker_id || obj.data?.speaker_id;
    if (!speakerId) return jsonCors({ error: '复刻未返回 speaker_id', detail: text.slice(0, 200) }, 502);
    return jsonCors({ speaker_id: speakerId });
  } catch (e) {
    return jsonCors({ error: `复刻异常 ${String(e?.message || e).slice(0, 100)}` }, 500);
  }
}

/**
 * 话术/AI 回复代理。
 * 默认走服务端 AI（DashScope，密钥在 Pages secrets），App 直连 worker 即可、无需自带 key；
 * 仅当 App 显式传 base+apiKey 时才透传到它自带的 OpenAI 兼容网关（旧逻辑保留）。
 */
async function doScript(request, env) {
  let body;
  try { body = await request.json(); } catch { return jsonCors({ error: '请求体不是 JSON' }, 400); }
  const base = String(body.base || '').trim().replace(/\/+$/, '');
  const apiKey = String(body.apiKey || '').trim();
  let messages = [];
  if (Array.isArray(body.messages)) {
    messages = body.messages.slice(0, 12).map((m) => ({
      role: ['system', 'user', 'assistant'].includes(m?.role) ? m.role : 'user',
      content: String(m?.content ?? '').slice(0, 8000),
    })).filter((m) => m.content.length > 0);
  } else if (typeof body.comment === 'string' && body.comment.trim()) {
    const system = [
      '你是直播间的带货主播助手，用口语化、热情的语气简短回复观众评论，控制在 80 字以内。',
      body.context ? `本场人设与带货产品：${String(body.context).slice(0, 500)}` : '',
    ].filter(Boolean).join('\n');
    messages = [{ role: 'system', content: system }, { role: 'user', content: body.comment.trim().slice(0, 500) }];
  }
  if (!messages.length) return jsonCors({ error: 'messages / comment 为空' }, 400);
  const model = String(body.model || env.AI_MODEL || 'qwen-plus').slice(0, 80);
  // ① App 自带网关：仅在显式提供 base + apiKey 时透传（兼容旧客户端）
  if (base && /^https?:\/\//.test(base)) {
    if (!apiKey) return jsonCors({ error: '提供了网关地址但未提供 API Key；如走服务端 AI 请不传 base/apiKey' }, 400);
    const payload = {
      model, messages,
      temperature: Math.min(1.5, Math.max(0, Number(body.temperature) || 0.8)),
      max_tokens: Math.min(4096, Math.max(64, Number(body.max_tokens) || 1024)),
      stream: false,
    };
    try {
      const upstream = await fetch(base + '/chat/completions', {
        method: 'POST',
        headers: { Authorization: `Bearer ${apiKey}`, 'content-type': 'application/json; charset=utf-8' },
        body: JSON.stringify(payload),
        signal: AbortSignal.timeout(30000),
      });
      const text = await upstream.text();
      if (!upstream.ok) return jsonCors({ error: `话术网关 ${upstream.status}`, detail: text.slice(0, 200) }, 502);
      let data; try { data = JSON.parse(text); } catch { return jsonCors({ error: '话术网关响应非 JSON' }, 502); }
      const content = String(data?.choices?.[0]?.message?.content ?? '').trim();
      return jsonCors({ content, reply: content, model });
    } catch (e) {
      return jsonCors({ error: `话术网关异常 ${String(e?.message || e).slice(0, 100)}` }, 502);
    }
  }
  // ② 服务端 AI（默认）：DashScope，App 直连 worker 即可
  try {
    const r = await dashChat(env, messages, model, body.temperature);
    return jsonCors({ content: r.content, reply: r.content, model: r.model, source: 'worker-ai' });
  } catch (e) {
    return jsonCors({ error: String(e?.message || e).slice(0, 200) }, e.code || 500);
  }
}

/**
 * OpenAI 兼容入口：App / 前端把 baseUrl 指向 https://<host>/v1 即可直连 worker AI。
 * 支持 POST /v1/chat/completions（非流式）与 GET /v1/models。密钥由服务端持有。
 */
async function doOpenAICompat(request, env, path) {
  if (path === '/v1/models') {
    const mid = String(env.AI_MODEL || 'qwen-plus');
    return jsonCors({ object: 'list', data: [
      { id: mid, object: 'model', owned_by: 'worker-ai' },
      { id: 'qwen-plus', object: 'model', owned_by: 'worker-ai' },
      { id: 'qwen-flash', object: 'model', owned_by: 'worker-ai' },
    ] });
  }
  let body;
  try { body = await request.json(); } catch { return jsonCors({ error: '请求体不是 JSON' }, 400); }
  const messages = Array.isArray(body.messages) ? body.messages.slice(0, 20).map((m) => ({
    role: ['system', 'user', 'assistant'].includes(m?.role) ? m.role : 'user',
    content: String(m?.content ?? '').slice(0, 8000),
  })).filter((m) => m.content.length > 0) : [];
  if (!messages.length) return jsonCors({ error: 'messages 为空' }, 400);
  try {
    const r = await dashChat(env, messages, body.model, body.temperature);
    return chatCompletionReply(r.content, r.model);
  } catch (e) {
    return jsonCors({ error: String(e?.message || e).slice(0, 200) }, e.code || 500);
  }
}

async function handle(request, env) {
  const path = new URL(request.url).pathname.replace(/\/+$/, '') || '/';

  // ── 角色图标（内置兜底）───────────────────────────────────────
  if (path.startsWith('/voice-icons/')) {
    return serveVoiceIcon(env);
  }

  // ── 服务端 AI（OpenAI 兼容）：App 直连 worker ──────────────────
  if (path === '/v1/chat/completions' || path === '/v1/models') {
    return doOpenAICompat(request, env, path);
  }

  // ── ealive 兼容 API（soundlive 壳）──────────────────────────────
  if (path.startsWith('/api/') && !['/api/voices', '/api/quota', '/api/tts', '/api/tts/clone', '/api/script', '/api/update-android', '/api/update-android/download', '/api/update-soundlive', '/api/update-soundlive/download', '/api/model/manifest'].includes(path) && !path.startsWith('/api/model/')) {
    return handleEalive(request, env, path);
  }
  if (path.startsWith('/ealive/uploads/')) {
    return serveUpload(env, path.slice('/ealive/uploads/'.length));
  }

  // ── 会员系统（自建账号，D1 · aiapi-gw-db 的 kzb_ 前缀表）────────
  if (path.startsWith('/admin/api/')) {
    // 一次性初始化管理员：Worker 用 env.ADMIN_SECRET 现场 hash，保证 pepper 一致
    if (path === '/admin/api/seed' && request.method === 'POST') {
      const seedKey = (env.SEED_KEY || '').trim();
      let body;
      try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
      if (!seedKey || String(body.seedKey || '') !== seedKey) return json({ error: 'seedKey 无效' }, 403);
      try {
        const mod = await import('./member.js');
        const r = await mod.seedAdmin(env.DB, String(body.username || 'admin'), String(body.password || ''), env.ADMIN_SECRET || 'change-me');
        return json(r, r.ok ? 200 : 409);
      } catch (e) {
        return json({ error: 'seed_exception', detail: String(e?.message || e).slice(0, 200) }, 500);
      }
    }
    return handleMember(request, env, path);
  }

  // ── 业务 API（会员 token 鉴权）──────────────────────────────
  // 音色库列表（APK 拉取可用的复刻音色）
  if (path === '/api/voices' && request.method === 'GET') {
    if (!env.DB) return jsonCors({ error: 'D1 未配置' }, 500);
    const a = await memberAuth(request, env, env.DB);
    if (!a.ok) return a.resp;
    const rows = await env.DB.prepare('SELECT id, src_id, name, ali_voice_id AS voice, ali_model AS model, dialect, demo_url FROM kzb_voices WHERE is_active = 1 AND ali_voice_id != "" ORDER BY id').all();
    return jsonCors({ ok: true, items: rows.results || [] });
  }
  // 当前会员额度（score = 剩余可合成字符）
  if (path === '/api/quota' && request.method === 'GET') {
    if (!env.DB) return jsonCors({ error: 'D1 未配置' }, 500);
    const a = await memberAuth(request, env, env.DB);
    if (!a.ok) return a.resp;
    let used = 0;
    if (a.member.id) {
      const u = await env.DB.prepare('SELECT COALESCE(SUM(chars),0) AS c FROM kzb_tts_usage WHERE member_id = ?').bind(a.member.id).first();
      used = u?.c || 0;
    }
    return jsonCors({ ok: true, balance: a.member.score || 0, used, expires_at: a.member.expires_at || null, username: a.member.username || '' });
  }

  if (['/api/tts', '/api/tts/clone', '/api/script'].includes(path)) {
    if (request.method === 'OPTIONS') return new Response(null, { status: 204, headers: { 'access-control-allow-origin': '*', 'access-control-allow-headers': 'Authorization,Content-Type', 'access-control-allow-methods': 'POST,OPTIONS' } });
    if (request.method !== 'POST') return jsonCors({ error: 'Method Not Allowed' }, 405);
    // 话术代理由 App 自带网关，不需要会员 token；TTS/克隆需要会员鉴权
    if (path === '/api/script') return doScript(request, env);
    if (!env.DB) return jsonCors({ error: 'D1 未配置' }, 500);
    const a = await memberAuth(request, env, env.DB);
    if (!a.ok) return a.resp;
    // 每次合成扣 1 积分（可选，comment out 则不扣）
    // await env.DB.prepare('UPDATE members SET score = score - 1 WHERE id = ?').bind(a.member.id).run();
    return path === '/api/tts' ? doTts(request, env, a.member) : doClone(request, env);
  }

  if (path === '/health') {
    return json({
      ok: true,
      service: 'kuai-zhibo',
      github_token: !!(env.GITHUB_TOKEN || '').trim(),
      doubao_key: !!(env.DOUBAO_API_KEY || '').trim(),
      dashscope_key: !!(env.DASHSCOPE_API_KEY || '').trim(),
      admin_secret: !!(env.ADMIN_SECRET || '').trim(),
      d1: !!env.DB,
      repo: `${OWNER}/${REPO}`,
      prefix: ARTIFACT_PREFIX,
    });
  }

  // /update 与旧 /api/update-android 等价（feat/soundlive-ui 客户端已切到 kuai-zhibo.pages.dev/update）
  if (path === '/api/update-android' || path === '/update') {
    try {
      const target = await latestArtifact(env);
      const versionCode = versionOf(target.name);
      if (!versionCode) return json({ ok: false, error: 'bad_version_name' }, 500);
      const dlPath = path === '/update' ? '/update/download' : '/api/update-android/download';
      return json({
        ok: true,
        version_code: versionCode,
        version: target.updated_at,
        artifact: target.name,
        artifact_id: target.id,
        size_in_bytes: target.size_in_bytes,
        download_proxy: new URL(request.url).origin + dlPath,
      });
    } catch (e) {
      return json({ ok: false, error: e.message || String(e) }, e.code || 502);
    }
  }

  // soundlive 壳自己的热更新源（与 app-android 的 speech-apk-* 区分开，避免误装错包）
  if (path === '/api/update-soundlive') {
    const vc = parseInt(env.SOUNDLIVE_VERSION_CODE || '313', 10);
    const origin = new URL(request.url).origin;
    const name = 'soundlive-' + vc;
    return json({
      ok: true,
      version_code: vc,
      version: env.SOUNDLIVE_VERSION_NAME || ('v' + vc),
      artifact: name,
      size_in_bytes: 0,
      download_url: env.SOUNDLIVE_DOWNLOAD_URL || (origin + '/' + name + '.apk'),
      download_proxy: origin + '/api/update-soundlive/download',
    });
  }

  if (path === '/api/update-soundlive/download') {
    // 安装包体积大（~25MB），不消耗 Worker 流量：直接 302 到真实存储地址（GitHub Release / R2 / CDN）。
    const vc = parseInt(env.SOUNDLIVE_VERSION_CODE || '313', 10);
    const url = String(env.SOUNDLIVE_DOWNLOAD_URL || '').trim();
    if (!url) return json({ ok: false, error: 'soundlive_download_url 未配置' }, 500);
    return new Response(null, {
      status: 302,
      headers: { location: url, 'cache-control': 'no-store', 'access-control-allow-origin': '*' },
    });
  }

  if (path === '/api/update-android/download' || path === '/update/download') {
    try {
      const token = (env.GITHUB_TOKEN || '').trim();
      const target = await latestArtifact(env);
      const signed = await signedUrl(target, token);
      const res = await fetch(signed, { headers: { 'user-agent': UA } });
      if (!res.ok || !res.body) {
        return json({ ok: false, error: 'artifact_download_failed', status: res.status }, 502);
      }
      const h = new Headers();
      h.set('content-type', 'application/zip');
      h.set('content-disposition', `attachment; filename="${target.name}.zip"`);
      h.set('content-length', String(target.size_in_bytes || ''));
      h.set('access-control-allow-origin', '*');
      h.set('cache-control', 'no-store');
      return new Response(res.body, { status: 200, headers: h });
    } catch (e) {
      return json({ ok: false, error: e.message || String(e) }, e.code || 502);
    }
  }

  // ── 大文件下载铁律端点 ──────────────────────────────────────────
  if (path === '/model-manifest.json' || path === '/api/model/manifest') {
    try {
      const mf = await modelManifest(env, new URL(request.url).origin);
      return json(mf);
    } catch (e) {
      return json({ ok: false, error: e.message || String(e) }, e.code || 502);
    }
  }

  if (path.startsWith('/api/model/azure/')) {
    try {
      const name = decodeURIComponent(path.slice('/api/model/azure/'.length));
      const direct = await azureDirect(name, env);
      // 302 给客户端，让设备直连 Azure CDN 下载（不经 Worker 中转，省流量）
      return new Response(null, {
        status: 302,
        headers: {
          location: direct,
          'access-control-allow-origin': '*',
          'cache-control': 'no-store',
        },
      });
    } catch (e) {
      return json({ ok: false, error: e.message || String(e) }, e.code || 502);
    }
  }

  if (path.startsWith('/api/model/r2/')) {
    const base = (env.R2_BASE || '').trim().replace(/\/+$/, '');
    if (!base) return json({ ok: false, error: 'r2_base_not_configured' }, 404);
    const name = decodeURIComponent(path.slice('/api/model/r2/'.length));
    return new Response(null, {
      status: 302,
      headers: { location: `${base}/${name}`, 'access-control-allow-origin': '*', 'cache-control': 'no-store' },
    });
  }

  return json({ ok: false, error: 'not_found' }, 404);
}

export default { fetch: handle };
