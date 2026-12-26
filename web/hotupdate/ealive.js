/* ealive 风格兼容 API（快直播 soundlive 壳）
 * 路径全部来自反编译还原：api/user/*, api/ealive.user/*, api/ealive.voice_character/* 等
 * 响应契约：{ code: 1 成功 / 0 失败, msg, time, data }；鉴权失败返回 HTTP 401（拦截器触发登出）
 * 鉴权：请求头 token（H4/a 拦截器注入），值为 member.js 签发的 HMAC token
 * 模型字段（反编译 NetworkXxx$$serializer 还原，缺一字段都会反序列化失败）：
 *   NetworkUserInfo: id, site_id, username, nickname, mobile, avatar, score, token, user_id, createtime, expiretime, expires_in
 *   NetworkVoiceCharacter: id, name, avatar, voice, demo_url, ref_voice_src, ref_text, is_active, createtime, active_score, dialect_name
 *   NetworkScoreRecord: id, memo, date, score
 *   NetworkAppVersion: version_code, version_name, content, download_url, is_force
 *   NetworkUpload: url, fullurl
 *   NetworkSegment: id, talent_id, content, audio_src, status, goods_index, sequence, delay
 *   NetworkTalent: id, title, content, voice_character_id, faq, guide, popup, writer_status, reference_material, local_audio, train_prompt, live_prompt, training_submission_time
 *   NetworkCloneDialectOption: code, label
 *   NetworkPlatformScript: platform_js, url
 *   NetworkPopup: index, content, number
 *   NetworkFaq: ask, answer
 *   NetworkChat: reply_content, audio_src
 *   NetworkClonePreview: demo_url, trial_token, ref_voice_src, clone_type, dialect
 */

import { verifyToken, hashPassword, verifyPassword, signToken } from './member.js';
import { createCloneVoice, dashSynth, fetchAudioBytes } from './clone-tts.js';

const TOKEN_TTL = 7 * 24 * 3600;

// ── 服务端 AI（App 直连 worker，密钥在 Pages secrets，默认通义千问）──────
const DASHSCOPE_CHAT_BASE = 'https://dashscope.aliyuncs.com/compatible-mode/v1';

/** DashScope OpenAI 兼容对话，返回文本；未配置 key 时抛出异常由调用方降级 */
async function aiChat(env, messages, model, temperature) {
  const key = String(env.DASHSCOPE_API_KEY || '').trim();
  if (!key) throw new Error('服务端未配置 DASHSCOPE_API_KEY');
  const m = String(model || env.AI_MODEL || 'qwen-plus').slice(0, 80);
  const upstream = await fetch(DASHSCOPE_CHAT_BASE + '/chat/completions', {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + key, 'content-type': 'application/json; charset=utf-8' },
    body: JSON.stringify({
      model: m, messages,
      temperature: Math.min(1.5, Math.max(0, Number(temperature) || 0.8)),
      stream: false,
    }),
    signal: AbortSignal.timeout(30000),
  });
  const text = await upstream.text();
  if (!upstream.ok) throw new Error(`AI 上游 ${upstream.status}: ${text.slice(0, 160)}`);
  let data; try { data = JSON.parse(text); } catch { throw new Error('AI 上游响应非 JSON'); }
  return String(data?.choices?.[0]?.message?.content || '').trim();
}

/**
 * 热更新下发的默认直播脚本（与 APK assets 内置版同构，保证行为一致）。
 * 运维中如需真正“热更换脚本”，把新 JS 全文放到 Pages secret/env 的 PLATFORM_JS 即可，无需重新打包。
 */
const DEFAULT_PLATFORM_JS = [
  'var keepActiveInterval = null;',
  'setInterval(() => { console.log("=======platform-script-loaded") }, 2000);',
  'const keepActive = (interval = 50000, moveRange = 20) => {',
  '  if (!keepActiveInterval) {',
  '    const baseX = window.innerWidth / 2, baseY = window.innerHeight / 2;',
  '    keepActiveInterval = setInterval(() => {',
  '      const offsetX = Math.random() * moveRange - moveRange / 2;',
  '      const offsetY = Math.random() * moveRange - moveRange / 2;',
  '      document.dispatchEvent(new MouseEvent("mousemove", { bubbles: true, cancelable: true, clientX: baseX + offsetX, clientY: baseY + offsetY }));',
  '    }, interval);',
  '  }',
  '};',
  'const stopKeepActive = () => { if (keepActiveInterval) { clearInterval(keepActiveInterval); keepActiveInterval = null; } };',
  'const sendMessage = (content) => { if (window.AndroidBridge && window.AndroidBridge.onMessage) { window.AndroidBridge.onMessage(JSON.stringify({ name: "主播助手", content: String(content), type: "message" })); } };',
  'const run = () => { keepActive(); };',
  'const stop = () => { if (window.AndroidBridge && window.AndroidBridge.log) window.AndroidBridge.log("停止监测."); stopKeepActive(); };',
].join('\n');

function json(body, status = 200, extraHeaders = {}) {
  return new Response(JSON.stringify(body), {
    status,
    headers: {
      'content-type': 'application/json; charset=utf-8',
      'access-control-allow-origin': '*',
      'access-control-allow-headers': 'Authorization,Content-Type,token,app-version,oem-id',
      'access-control-allow-methods': 'GET,POST,PATCH,DELETE,OPTIONS',
      'cache-control': 'no-store',
      ...extraHeaders,
    },
  });
}

/** fastadmin 风格成功/失败响应 */
function fa(data, msg = '', code = 1) {
  return json({ code, msg, time: Math.floor(Date.now() / 1000), data });
}
function faErr(msg, code = 0) {
  return fa(null, msg, code);
}

async function formOrJson(request) {
  const ct = (request.headers.get('content-type') || '').toLowerCase();
  try {
    if (ct.includes('application/json')) return await request.json();
    if (ct.includes('form')) {
      const fd = await request.formData();
      const o = {};
      for (const [k, v] of fd.entries()) o[k] = typeof v === 'string' ? v : v.name;
      return o;
    }
    const t = await request.text();
    return t ? JSON.parse(t) : {};
  } catch { return {}; }
}

/** ealive 鉴权：token 头（兼容 Authorization Bearer），返回 { ok, member } */
async function ealiveAuth(request, env) {
  const db = env.DB;
  const raw = (request.headers.get('token') || '').trim() ||
    (request.headers.get('Authorization') || '').replace(/^Bearer\s+/i, '').trim();
  if (!raw || !db) return { ok: false };
  const payload = await verifyToken(raw, env.ADMIN_SECRET || 'change-me');
  if (!payload || !String(payload.sub || '').startsWith('member:')) return { ok: false };
  const id = parseInt(String(payload.sub).split(':')[1], 10);
  const member = await db.prepare('SELECT id, username, nickname, mobile, status, score, expires_at, created_at FROM kzb_members WHERE id = ?').bind(id).first();
  if (!member || member.status !== 'active') return { ok: false };
  return { ok: true, member, token: raw };
}

/** NetworkUserInfo 组装（字段一个都不能少） */
function userInfo(m, token) {
  const now = Math.floor(Date.now() / 1000);
  const expiretime = m.expires_at ? Math.floor(new Date(m.expires_at).getTime() / 1000) : 0;
  return {
    id: m.id,
    site_id: 1,
    username: m.username || '',
    nickname: m.nickname || m.username || '',
    mobile: m.mobile || '',
    avatar: m.avatar || '',
    score: m.score || 0,
    token,
    user_id: m.id,
    createtime: m.created_at ? Math.floor(new Date(m.created_at).getTime() / 1000) : now,
    expiretime,
    expires_in: expiretime > now ? expiretime - now : 0,
  };
}

/** 克隆试听音频落 kzb_uploads，返回可访问 URL（与 /api/common/upload 同构，限 4MB） */
async function storeDemoAudio(db, origin, bytes, mime = 'audio/wav') {
  if (!bytes || !bytes.byteLength) return '';
  if (bytes.byteLength > 4 * 1024 * 1024) return '';
  let b64 = '';
  const CHUNK = 0x8000;
  for (let i = 0; i < bytes.length; i += CHUNK) {
    b64 += String.fromCharCode.apply(null, bytes.subarray(i, i + CHUNK));
  }
  const ins = await db.prepare('INSERT INTO kzb_uploads (filename, mime, size, data) VALUES (?, ?, ?, ?)')
    .bind('clone_demo.wav', mime, bytes.byteLength, btoa(b64)).run();
  return `${origin}/ealive/uploads/${ins.meta.last_row_id}`;
}

/** NetworkClonePreview 组装：{demo_url, trial_token, ref_voice_src, clone_type, dialect} */
function clonePreview(demoUrl, trial, refUrl, dialect) {
  return { demo_url: demoUrl, trial_token: trial, ref_voice_src: refUrl, clone_type: 'ali_cosyvoice', dialect };
}

/** 话术内容：客户端提交的是 content_lines 数组，需还原为多行文本（\n 分隔） */
function contentText(body) {
  const cl = body.content_lines;
  if (Array.isArray(cl)) return cl.map((s) => String(s ?? '')).join('\n').slice(0, 20000);
  if (cl !== undefined && cl !== null && String(cl).trim()) return String(cl).slice(0, 20000);
  return String(body.content ?? '').slice(0, 20000);
}

/** List<String> / List<{ask,answer}> / List<{index,content,number}> 列解析 */
function strListJson(v) {
  if (Array.isArray(v)) return JSON.stringify(v);
  if (v === undefined || v === null) return '[]';
  return String(v).slice(0, 8000) || '[]';
}
function parseStrList(s) {
  if (!s) return [];
  try { const a = JSON.parse(s); if (Array.isArray(a)) return a.map((x) => (typeof x === 'string' ? x : String(x == null ? '' : x))); } catch {}
  return String(s).split(/[,\n]/).map((t) => t.trim()).filter(Boolean);
}
function parseFaqList(s) {
  if (!s) return [];
  try {
    const a = JSON.parse(s);
    if (Array.isArray(a)) return a.filter((x) => x && typeof x === 'object').map((x) => ({ ask: String(x.ask ?? ''), answer: String(x.answer ?? '') }));
  } catch {}
  return [];
}
function parsePopupList(s) {
  if (!s) return [];
  try {
    const a = JSON.parse(s);
    if (Array.isArray(a)) return a.filter((x) => x && typeof x === 'object').map((x) => ({ index: parseInt(x.index ?? 0, 10) || 0, content: String(x.content ?? ''), number: parseInt(x.number ?? 0, 10) || 0 }));
  } catch {}
  return [];
}

/** NetworkSegment 组装：{id, talent_id, content, audio_src, status, goods_index, sequence, delay} */
function segRow(r) {
  return {
    id: r.id,
    talent_id: r.talent_id || 0,
    content: r.content || '',
    audio_src: r.audio_src || '',
    status: r.status || 0,
    goods_index: r.goods_index || 0,
    sequence: r.sequence || 0,
    delay: r.delay || 0,
  };
}

/** 保存模型后：按 content（\n 分隔）重建该模型的段落，保证「主播话术」tab 逐条展示 */
async function syncSegments(env, memberId, talentId, content) {
  try {
    const db = env.DB;
    if (!db || !talentId) return;
    await db.prepare('DELETE FROM kzb_segments WHERE member_id = ? AND talent_id = ?').bind(memberId, talentId).run();
    const lines = String(content || '').split('\n').map((s) => s.trim()).filter(Boolean);
    for (let i = 0; i < lines.length; i++) {
      await db.prepare('INSERT INTO kzb_segments (member_id, talent_id, content, sequence) VALUES (?, ?, ?, ?)')
        .bind(memberId, talentId, lines[i].slice(0, 2000), i).run();
    }
  } catch (e) {}
}

/** NetworkTalent 组装（字段与壳内反序列化模型一一对应） */
function talentRow(r) {
  return {
    id: r.id,
    title: r.title || '',
    content: r.content || '',
    voice_character_id: r.voice_character_id || 0,
    // 客户端模型：faq/guide/popup/reference_material/local_audio 均为数组；writer_status 为 String；training_submission_time 为 Long
    faq: parseFaqList(r.faq),
    guide: parseStrList(r.guide),
    popup: parsePopupList(r.popup),
    writer_status: String(r.writer_status ?? ''),
    reference_material: parseStrList(r.reference_material),
    local_audio: parseStrList(r.local_audio),
    train_prompt: r.train_prompt || '',
    live_prompt: r.live_prompt || '',
    training_submission_time: Number(r.training_submission_time) || 0,
  };
}

/** 总入口：路径形如 /api/user/login、/api/ealive.user/info（worker.js 已剥掉 https://host） */
export async function handleEalive(request, env, path) {
  const db = env.DB;
  if (!db) return faErr('D1 未配置');
  const method = request.method;
  if (method === 'OPTIONS') return new Response(null, { status: 204, headers: {
    'access-control-allow-origin': '*',
    'access-control-allow-headers': 'Authorization,Content-Type,token,app-version,oem-id',
    'access-control-allow-methods': 'GET,POST,OPTIONS',
  } });

  // ── 账号域（无需 token）────────────────────────────────────
  if (path === '/api/user/login' && method === 'POST') {
    const body = await formOrJson(request);
    const account = String(body.account || body.username || '').trim();
    const password = String(body.password || '');
    const member = await db.prepare('SELECT id, username, nickname, mobile, status, score, expires_at, created_at, password_hash FROM kzb_members WHERE username = ?').bind(account).first();
    if (!member || member.status !== 'active' || !(await verifyPassword(password, member.password_hash, env.ADMIN_SECRET || 'change-me'))) {
      return faErr('账号或密码错误');
    }
    const token = await signToken({ sub: 'member:' + member.id, role: 'member', name: member.username }, env.ADMIN_SECRET || 'change-me');
    return fa(userInfo(member, token));
  }

  if (path === '/api/user/register' && method === 'POST') {
    const body = await formOrJson(request);
    const username = String(body.account || body.username || '').trim();
    const password = String(body.password || '');
    if (!/^[a-zA-Z0-9_-]{3,32}$/.test(username)) return faErr('用户名需 3-32 位字母数字下划线');
    if (password.length < 6) return faErr('密码至少 6 位');
    const exists = await db.prepare('SELECT id FROM kzb_members WHERE username = ?').bind(username).first();
    if (exists) return faErr('用户名已存在');
    const hash = await hashPassword(password, env.ADMIN_SECRET || 'change-me');
    await db.prepare('INSERT INTO kzb_members (username, password_hash, nickname) VALUES (?, ?, ?)').bind(username, hash, '用户' + username.slice(-4)).run();
    return fa({});
  }

  if (path === '/api/sms/send') return fa({}); // 设备登录模式不会用到
  if (path === '/api/user/logout') return fa({});

  // ── 需要鉴权的域 ────────────────────────────────────────────
  const needAuthPaths = ['/api/ealive.user/', '/api/ealive.score_record/', '/api/ealive.voice_character/', '/api/ealive.talent/', '/api/ealive.segment/', '/api/ealive.chat/', '/api/common/upload'];
  if (needAuthPaths.some((p) => path.startsWith(p))) {
    const a = await ealiveAuth(request, env);
    if (!a.ok) return new Response(JSON.stringify({ code: 0, msg: '登录已过期', time: Math.floor(Date.now() / 1000), data: null }), { status: 401, headers: { 'content-type': 'application/json; charset=utf-8' } });
    const resp = await handleAuthed(request, env, path, method, a.member, a.token);
    // 诊断：记录全部鉴权请求与结果，便于定位「加载失败」类问题
    try {
      const txt = await resp.clone().text();
      let code = '';
      try { code = String(JSON.parse(txt)?.code ?? ''); } catch {}
      await db.prepare('INSERT INTO kzb_diag (member_id, path, body) VALUES (?, ?, ?)')
        .bind(a.member.id, 'HTTP' + resp.status + ' code=' + code + ' ' + request.url.replace(/^https?:\/\/[^/]+/, ''), txt.slice(0, 400)).run();
    } catch (e) {}
    return resp;
  }

  // ── 免鉴权杂项 ─────────────────────────────────────────────
  if (path === '/api/ealive.app/getVersion') {
    const vc = parseInt(env.EALIVE_VERSION_CODE || '298', 10);
    return fa({
      version_code: vc,
      version_name: env.EALIVE_VERSION_NAME || '2.9.8',
      content: '修复已知问题',
      download_url: '',
      is_force: 0,
    });
  }
  if (path === '/api/ealive.live/platform_script') {
    // 热更新通道：PLATFORM_JS（Pages secret/env）优先，否则下发内置默认脚本（保活+消息桥接）。
    // App 拿到非空 platform_js 即执行下发脚本，从而实现不发版热更换直播逻辑。
    const js = String(env.PLATFORM_JS || '').trim() || DEFAULT_PLATFORM_JS;
    return fa({ platform_js: js, url: '' });
  }
  if (path === '/api/ealive.popup/index') {
    return fa({ list: [], total: 0, per_page: 0, current_page: 1 });
  }
  if (path === '/api/ealive.faq/index') {
    return fa({ list: [], total: 0, per_page: 0, current_page: 1 });
  }
  if (path === '/api/ealive.feedback/add' || path === '/api/ealive.diag_log/upload' || path === '/api/ealive.live/domSnapshot') {
    return fa({});
  }
  if (path === '/api/ealive.score_record/index' || path === '/api/ealive.segment/index' || path === '/api/ealive.talent/index') {
    // 无 token 也回空（首屏并发拉取时不至于 401 循环）
    return fa([]);
  }

  return faErr('接口不存在: ' + path);
}

/** 登录后的业务接口 */
async function handleAuthed(request, env, path, method, member, token) {
  const db = env.DB;

  // 用户信息
  if (path === '/api/ealive.user/info') {
    return fa(userInfo(member, token));
  }

  // 兑换码（激活卡）
  if (path === '/api/ealive.user/activateCard' && method === 'POST') {
    const body = await formOrJson(request);
    const code = String(body.card_number || body.cardNumber || body.code || '').trim().toUpperCase();
    if (!code) return faErr('请输入兑换码');
    const row = await db.prepare('SELECT * FROM kzb_activation_codes WHERE code = ?').bind(code).first();
    if (!row) return faErr('兑换码不存在');
    if (row.status !== 'unused') return faErr('兑换码已被使用');
    const m = await db.prepare('SELECT expires_at FROM kzb_members WHERE id = ?').bind(member.id).first();
    let newExp = new Date();
    if (m.expires_at && new Date(m.expires_at) > newExp) newExp = new Date(m.expires_at);
    newExp.setDate(newExp.getDate() + (row.days || 0));
    const chars = row.chars || row.score || 0;
    const tierLabel = ({ trial: '体验券', day: '日券', month: '月券' }[row.tier]) || row.tier || '兑换码';
    await db.batch([
      db.prepare('UPDATE kzb_activation_codes SET status = ?, used_by = ?, used_at = datetime("now") WHERE id = ?').bind('used', member.id, row.id),
      db.prepare('UPDATE kzb_members SET score = score + ?, expires_at = ? WHERE id = ?').bind(chars, row.days ? newExp.toISOString() : m.expires_at, member.id),
      db.prepare('INSERT INTO kzb_score_logs (member_id, delta, memo) VALUES (?, ?, ?)').bind(member.id, chars, tierLabel + ' 兑换 ' + code),
    ]);
    return fa({});
  }

  // 积分明细
  if (path === '/api/ealive.score_record/index') {
    const rows = await db.prepare('SELECT id, delta, memo, created_at FROM kzb_score_logs WHERE member_id = ? ORDER BY id DESC LIMIT 200').bind(member.id).all();
    const items = (rows.results || []).map((r) => ({
      id: r.id,
      date: String(r.created_at || '').slice(0, 10),
      score: r.delta || 0,
      memo: r.memo || '',
    }));
    return fa(items);
  }

  // 修改密码（设备账号随机密码，接口保留）
  if (path === '/api/ealive.user/changepwd' && method === 'POST') {
    const body = await formOrJson(request);
    const row = await db.prepare('SELECT password_hash FROM kzb_members WHERE id = ?').bind(member.id).first();
    if (!row || !(await verifyPassword(String(body.oldpassword || ''), row.password_hash, env.ADMIN_SECRET || 'change-me'))) return faErr('原密码错误');
    if (String(body.newpassword || '').length < 6) return faErr('新密码至少 6 位');
    const hash = await hashPassword(String(body.newpassword), env.ADMIN_SECRET || 'change-me');
    await db.prepare('UPDATE kzb_members SET password_hash = ? WHERE id = ?').bind(hash, member.id).run();
    return fa({});
  }

  // ── 音色库 ──────────────────────────────────────────────────
  if (path === '/api/ealive.voice_character/index') {
    const rows = await db.prepare('SELECT id, name, ali_voice_id, demo_url, ref_url, ref_text, dialect, status, is_active, created_at, avatar FROM kzb_voices WHERE is_active = 1 AND ali_voice_id != "" ORDER BY id').all();
    // 角色图标：优先用库里的 avatar，为空时回退到内置默认头像（保证列表有图）
    const defaultAvatar = new URL(request.url).origin + '/voice-icons/default.png?v=3';
    const items = (rows.results || []).map((r) => ({
      id: r.id,
      name: r.name || '',
      avatar: String(r.avatar || '').trim() || defaultAvatar,
      voice: r.ali_voice_id || '',
      demo_url: r.demo_url || '',
      ref_voice_src: r.ref_url || '',
      ref_text: r.ref_text || '',
      is_active: r.is_active ? 1 : 0,
      createtime: r.created_at ? Math.floor(new Date(r.created_at).getTime() / 1000) : 0,
      active_score: 0,
      dialect_name: r.dialect || '普通话',
    }));
    return fa(items);
  }

  // 我的克隆音色（阿里复刻，会员私有）
  if (path === '/api/ealive.voice_character/getCloneVoices') {
    const rows = await db.prepare(`SELECT id, name, avatar, ali_voice_id, ali_model, dialect, ref_url, demo_url,
      ref_text, status, is_active, created_at
      FROM kzb_clone_voices WHERE member_id = ? AND is_active = 1 ORDER BY id DESC`).bind(member.id).all();
    const defaultAvatar = new URL(request.url).origin + '/voice-icons/default.png?v=3';
    const items = (rows.results || []).map((r) => ({
      id: r.id,
      name: r.name || '',
      avatar: String(r.avatar || '').trim() || defaultAvatar,
      voice: r.ali_voice_id || '',
      model: r.ali_model || 'cosyvoice-v3-flash',
      demo_url: r.demo_url || '',
      ref_voice_src: r.ref_url || '',
      ref_text: r.ref_text || '',
      is_active: r.is_active ? 1 : 0,
      createtime: r.created_at ? Math.floor(new Date(r.created_at).getTime() / 1000) : 0,
      active_score: 0,
      dialect_name: r.dialect || '普通话',
      status: r.status || '',
    }));
    return fa(items);
  }

  if (path === '/api/ealive.voice_character/getCloneDialectOptions') {
    const rows = await db.prepare("SELECT DISTINCT dialect FROM kzb_voices WHERE is_active = 1 AND dialect IS NOT NULL AND dialect != '' ORDER BY dialect").all();
    const seen = new Set(['普通话']);
    const items = [{ code: '普通话', label: '普通话' }];
    for (const r of rows.results || []) {
      const d = String(r.dialect || '').trim();
      if (d && !seen.has(d)) { seen.add(d); items.push({ code: d, label: d }); }
    }
    return fa(items);
  }

  // ── 声音克隆（阿里 DashScope 复刻）────────────────────────────
  // 预览=训练复刻+合成试听（返回 trial_token）；保存=按 trial_token 正式入库。
  if (path === '/api/ealive.voice_character/previewCloneVoice' && method === 'POST') {
    const body = await formOrJson(request);
    const dialect = String(body.dialect || '普通话').slice(0, 20);
    const refUrl = String(body.ref_voice_src || body.ref_url || '').trim();
    const refText = String(body.ref_text || '').trim();
    if (!refUrl) return faErr('请先上传参考音频');
    if (!refText) return faErr('请填写参考文本');
    try {
      await fetchAudioBytes(refUrl); // 提前校验可达性，避免上游报晦涩错误
      const voiceId = await createCloneVoice(env, refUrl, refText);
      let demoUrl = '';
      try {
        const { bytes } = await dashSynth(env, { model: 'cosyvoice-v3-flash', voice: voiceId, text: refText.slice(0, 200), speed: 1.0 });
        demoUrl = await storeDemoAudio(db, new URL(request.url).origin, bytes);
      } catch (e) { /* 复刻已成功、试听合成失败：允许先保存，试听稍后重试 */ }
      const trial = crypto.randomUUID();
      await db.prepare(`INSERT INTO kzb_clone_voices
        (member_id, name, ali_voice_id, ali_model, dialect, ref_url, demo_url, ref_text, status, is_active, trial_token)
        VALUES (?, ?, ?, 'cosyvoice-v3-flash', ?, ?, ?, ?, 'trial', 1, ?)`)
        .bind(member.id, '克隆音色-' + dialect, voiceId, dialect, refUrl, demoUrl, refText.slice(0, 500), trial).run();
      return fa(clonePreview(demoUrl, trial, refUrl, dialect));
    } catch (e) {
      return faErr(`音色复刻失败：${String(e?.message || e).slice(0, 160)}`);
    }
  }

  // 保存克隆：优先按 trial_token 激活预览记录；也支持按 id 改名/改文本
  if (path === '/api/ealive.voice_character/saveCloneVoice' && method === 'POST') {
    const body = await formOrJson(request);
    const name = String(body.title || body.name || '').trim().slice(0, 40);
    if (!name) return faErr('请填写音色名称');
    const dialect = String(body.dialect || '普通话').slice(0, 20);
    const refUrl = String(body.ref_voice_src || body.ref_url || '').trim();
    const refText = String(body.ref_text || '').trim().slice(0, 500);
    const id = parseInt(body.id ?? 0, 10) || 0;
    const trial = String(body.trial_token || '').trim();
    if (id > 0) {
      const r = await db.prepare(`UPDATE kzb_clone_voices SET name = ?, dialect = ?, ref_text = ?,
        status = 'ready', updated_at = datetime('now') WHERE id = ? AND member_id = ?`)
        .bind(name, dialect, refText, id, member.id).run();
      if (!r.meta?.changes) return faErr('音色不存在或已删除');
      return fa({ id });
    }
    if (trial) {
      const r = await db.prepare(`UPDATE kzb_clone_voices SET name = ?, dialect = ?, ref_text = ?, status = 'ready',
        trial_token = '', updated_at = datetime('now') WHERE trial_token = ? AND member_id = ?`)
        .bind(name, dialect, refText, trial, member.id).run();
      if (!r.meta?.changes) return faErr('试听已过期，请重新克隆');
      const row = await db.prepare('SELECT id FROM kzb_clone_voices WHERE member_id = ? ORDER BY id DESC LIMIT 1').bind(member.id).first();
      return fa({ id: row?.id || 0 });
    }
    // 无 trial：直接保存外部已复刻好的 ali_voice_id
    const voice = String(body.voice || '').trim();
    if (!voice) return faErr('缺少复刻音色 ID');
    const ins = await db.prepare(`INSERT INTO kzb_clone_voices
      (member_id, name, ali_voice_id, ali_model, dialect, ref_url, ref_text, status, is_active)
      VALUES (?, ?, ?, 'cosyvoice-v3-flash', ?, ?, ?, 'ready', 1)`)
      .bind(member.id, name, voice, dialect, refUrl, refText).run();
    return fa({ id: Number(ins.meta.last_row_id) });
  }

  // 修改参考文本：更新文本并用复刻音色重新合成试听
  if (path === '/api/ealive.voice_character/updateRefText' && method === 'POST') {
    const body = await formOrJson(request);
    const id = parseInt(body.id ?? 0, 10) || 0;
    const refText = String(body.ref_text || '').trim();
    if (!id) return faErr('缺少音色 ID');
    const row = await db.prepare('SELECT ali_voice_id FROM kzb_clone_voices WHERE id = ? AND member_id = ?').bind(id, member.id).first();
    if (!row) return faErr('音色不存在或已删除');
    await db.prepare("UPDATE kzb_clone_voices SET ref_text = ?, updated_at = datetime('now') WHERE id = ? AND member_id = ?")
      .bind(refText.slice(0, 500), id, member.id).run();
    let demoUrl = '';
    if (row.ali_voice_id && refText) {
      try {
        const { bytes } = await dashSynth(env, { model: 'cosyvoice-v3-flash', voice: row.ali_voice_id, text: refText.slice(0, 200), speed: 1.0 });
        demoUrl = await storeDemoAudio(db, new URL(request.url).origin, bytes);
        await db.prepare('UPDATE kzb_clone_voices SET demo_url = ? WHERE id = ? AND member_id = ?').bind(demoUrl, id, member.id).run();
      } catch (e) { /* 试听重合成失败不影响文本保存 */ }
    }
    return fa({ demo_url: demoUrl });
  }

  if (path === '/api/ealive.voice_character/deleteCloneVoice' && method === 'POST') {
    const body = await formOrJson(request);
    const id = parseInt(body.id ?? 0, 10) || 0;
    if (!id) return faErr('缺少音色 ID');
    await db.prepare('DELETE FROM kzb_clone_voices WHERE id = ? AND member_id = ?').bind(id, member.id).run();
    return fa({});
  }

  // 其余克隆子路径：明确报错，避免静默丢请求
  if (path.startsWith('/api/ealive.voice_character/')) {
    return faErr('不支持的克隆操作');
  }

  // ── 上传（克隆参考音频等，D1 兜底存储）───────────────────────
  if (path === '/api/common/upload' && method === 'POST') {
    const ct = (request.headers.get('content-type') || '').toLowerCase();
    let buf = null, filename = 'upload.bin', mime = 'application/octet-stream';
    if (ct.includes('multipart/form-data')) {
      const fd = await request.formData();
      const f = fd.get('file') || fd.get('filedata') || fd.values().next().value;
      if (f && typeof f !== 'string') {
        buf = new Uint8Array(await f.arrayBuffer());
        filename = f.name || filename; mime = f.type || mime;
      } else if (typeof f === 'string' && f.startsWith('data:')) {
        const [meta, b64] = f.split(',');
        mime = meta.slice(5).split(';')[0] || mime;
        buf = Uint8Array.from(atob(b64), (c) => c.charCodeAt(0));
      } else if (typeof f === 'string' && f) {
        buf = Uint8Array.from(atob(f), (c) => c.charCodeAt(0));
      }
    } else {
      const b = await request.arrayBuffer();
      if (b.byteLength) buf = new Uint8Array(b);
    }
    if (!buf || !buf.byteLength) return faErr('上传内容为空');
    if (buf.byteLength > 700 * 1024) return faErr('文件过大（上限 700KB）');
    const b64 = btoa(String.fromCharCode(...buf));
    const ins = await db.prepare('INSERT INTO kzb_uploads (filename, mime, size, data) VALUES (?, ?, ?, ?)')
      .bind(String(filename).slice(0, 120), mime, buf.byteLength, b64).run();
    const id = ins.meta.last_row_id;
    const origin = new URL(request.url).origin;
    const url = `${origin}/ealive/uploads/${id}`;
    return fa({ url, fullurl: url });
  }

  // ── 主播/话术模型（「保存模型」= create / edit）──────────────
  if (path === '/api/ealive.talent/create' && method === 'POST') {
    const body = await formOrJson(request);
    try { await db.prepare('INSERT INTO kzb_diag (member_id, path, body) VALUES (?, ?, ?)').bind(member.id, path, JSON.stringify(body).slice(0, 4000)).run(); } catch (e) {}
    const title = String(body.title || '').slice(0, 120);
    const content = contentText(body);
    const raw = String(body.raw_content ?? '').slice(0, 20000);
    const vcid = parseInt(body.voice_character_id ?? 0, 10) || 0;
    const faqC = strListJson(body.faq);
    const guideC = strListJson(body.guide);
    const popupC = strListJson(body.popup);
    const refMatC = strListJson(body.reference_material);
    const localAudioC = strListJson(body.local_audio);
    if (!title.trim()) return faErr('请填写模型名称');
    try {
      const ins = await db.prepare(
        'INSERT INTO kzb_talents (member_id, title, content, raw_content, voice_character_id, faq, guide, popup, reference_material, local_audio) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)'
      ).bind(member.id, title, content, raw, vcid, faqC, guideC, popupC, refMatC, localAudioC).run();
      const newId = Number(ins.meta.last_row_id);
      await syncSegments(env, member.id, newId, content);
      return fa({ id: newId });
    } catch (e) {
      return faErr('保存失败: ' + String(e?.message || e).slice(0, 60));
    }
  }

  if (path === '/api/ealive.talent/edit' && method === 'POST') {
    const body = await formOrJson(request);
    try { await db.prepare('INSERT INTO kzb_diag (member_id, path, body) VALUES (?, ?, ?)').bind(member.id, path, JSON.stringify(body).slice(0, 4000)).run(); } catch (e) {}
    const wantId = parseInt(body.id ?? body.talent_id ?? 0, 10) || 0;
    const title = String(body.title ?? '').slice(0, 120);
    const content = contentText(body);
    const raw = String(body.raw_content ?? '').slice(0, 20000);
    const vcid = parseInt(body.voice_character_id ?? 0, 10) || 0;
// 这些字段在客户端是数组，收到数组时按 JSON 存库，保证回读仍是数组
const faq = strListJson(body.faq);
const guide = strListJson(body.guide);
const popup = strListJson(body.popup);
const refMat = strListJson(body.reference_material);
const localAudio = strListJson(body.local_audio);
    const trainPrompt = String(body.train_prompt ?? '').slice(0, 8000);
    const livePrompt = String(body.live_prompt ?? '').slice(0, 8000);
    const writerStatus = parseInt(body.writer_status ?? 0, 10) || 0;
    const trainTime = Number(body.training_submission_time ?? 0) || 0;
    // 兼容客户端：id 缺失/非法/不属于本人时，回退到本人最近一条模型（没有就新建），保证「保存」不失败
    let row = wantId ? await db.prepare('SELECT * FROM kzb_talents WHERE id = ? AND member_id = ?').bind(wantId, member.id).first() : null;
    if (!row) {
      row = await db.prepare('SELECT * FROM kzb_talents WHERE member_id = ? ORDER BY id DESC LIMIT 1').bind(member.id).first();
    }
    if (row) {
      await db.prepare(
        `UPDATE kzb_talents SET title = ?, content = ?, raw_content = COALESCE(NULLIF(?, ''), raw_content),
         voice_character_id = ?, faq = ?, guide = ?, popup = ?, reference_material = ?, local_audio = ?,
         train_prompt = ?, live_prompt = ?, writer_status = ?, training_submission_time = ?, updated_at = datetime('now')
         WHERE id = ?`
      ).bind(title, content, raw, vcid, faq, guide, popup, refMat, localAudio, trainPrompt, livePrompt, writerStatus, trainTime ? String(trainTime) : '', row.id).run();
      await syncSegments(env, member.id, row.id, content);
      return fa({ id: row.id });
    }
    // 无历史模型时也要把本次提交的全部字段落库
    const ins = await db.prepare(
      'INSERT INTO kzb_talents (member_id, title, content, raw_content, voice_character_id, faq, guide, popup, reference_material, local_audio, train_prompt, live_prompt, writer_status, training_submission_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)'
    ).bind(member.id, title, content, raw, vcid, faq, guide, popup, refMat, localAudio, trainPrompt, livePrompt, writerStatus, trainTime ? String(trainTime) : '').run();
    const newId = Number(ins.meta.last_row_id);
    await syncSegments(env, member.id, newId, content);
    return fa({ id: newId });
  }

  if (path === '/api/ealive.talent/index') {
    // 仅返回本人活跃模型（历史遗留数据 member_id=4 归设备用户）
    const rows = await db.prepare('SELECT * FROM kzb_talents WHERE member_id = ? AND is_active = 1 ORDER BY id DESC LIMIT 200').bind(member.id).all();
    const items = (rows.results || []).map(talentRow);
    return fa(items);
  }
  if (path === '/api/ealive.talent/detail') {
    const url = new URL(request.url);
    const id = parseInt(url.searchParams.get('id') || '', 10);
    // 客户端保存后可能不带 id 拉详情：缺 id / 找不到时回退该用户最新模型，避免弹「缺少 id」
    let row = id ? await db.prepare('SELECT * FROM kzb_talents WHERE id = ? AND is_active = 1').bind(id).first() : null;
    // 缺 id 时回退「最近更新」的模型（保存后立即拉详情能命中；避免固定取 id 最大导致串数据）
    if (!row) row = await db.prepare("SELECT * FROM kzb_talents WHERE member_id = ? AND is_active = 1 ORDER BY updated_at DESC, id DESC LIMIT 1").bind(member.id).first();
    if (!row) return faErr('暂无模型');
    return fa(talentRow(row));
  }
  if (path === '/api/ealive.talent/delete') {
    // 客户端为 DELETE + ?id=；同时兼容 POST body
    const url = new URL(request.url);
    let id = parseInt(url.searchParams.get('id') || '', 10) || 0;
    if (!id && method !== 'GET') {
      const b = await formOrJson(request);
      id = parseInt(b.id ?? b.talent_id ?? 0, 10) || 0;
    }
    if (!id) return faErr('缺少 id');
    await db.prepare('UPDATE kzb_talents SET is_active = 0 WHERE id = ? AND member_id = ?').bind(id, member.id).run();
    await db.prepare('DELETE FROM kzb_segments WHERE member_id = ? AND talent_id = ?').bind(member.id, id).run();
    return fa({});
  }
  if (path === '/api/ealive.talent/activateTalent' && method !== 'GET') {
    const url = new URL(request.url);
    const q = url.searchParams.get('talent_id') || '';
    const body = q ? {} : await formOrJson(request);
    const id = parseInt(q || body.talent_id || body.id || 0, 10);
    if (!id) return faErr('缺少 talent_id');
    await db.prepare('UPDATE kzb_talents SET writer_status = 1, training_submission_time = datetime("now") WHERE id = ? AND member_id = ?').bind(id, member.id).run();
    return fa({});
  }
  if (path === '/api/ealive.talent/generateContent' && method === 'POST') {
    // 复用话术网关：raw_content → AI 生成话术
    const body = await formOrJson(request);
    const raw = String(body.raw_content || '').trim();
    if (!raw) return faErr('素材为空');
    try {
      const content = await aiChat(env, [
        { role: 'system', content: '你是直播话术写手，根据素材写 5-8 条口语化直播话术，每条一行，禁止长篇大论。' },
        { role: 'user', content: raw.slice(0, 3000) },
      ]);
      if (!content) return faErr('生成失败');
      return fa({ content });
    } catch (e) {
      return faErr('生成异常: ' + String(e?.message || e).slice(0, 60));
    }
  }
if (path.startsWith('/api/ealive.talent/')) return fa({});
// ── 段落（话术逐条）CRUD：客户端 add/edit/delete 期望返回 List<NetworkSegment> ──
if (path.startsWith('/api/ealive.segment/')) {
  const sub = path.split('/').pop();
  const segUrl = new URL(request.url);
  const wantTid = parseInt(segUrl.searchParams.get('talent_id') || '', 10) || 0;
  // 段落属于模型：未指定 talent_id 时取该账号最新模型，避免把别的模型的段落串出来
  const curTid = wantTid || (await db.prepare("SELECT id FROM kzb_talents WHERE member_id = ? AND is_active = 1 ORDER BY updated_at DESC, id DESC LIMIT 1").bind(member.id).first())?.id || 0;
  const listRows = async () => {
    const r = await db.prepare('SELECT * FROM kzb_segments WHERE member_id = ? AND talent_id = ? ORDER BY sequence, id').bind(member.id, curTid).all();
    return (r.results || []).map(segRow);
  };
  if (sub === 'index' || sub === 'getVariants' || sub === 'confirmVariants' || sub === 'batchUpdateDelays' || sub === 'train') {
    return fa(await listRows());
  }
  const body = await formOrJson(request);
  if (sub === 'add') {
    const content = String(body.content ?? '').slice(0, 2000);
    const tid = parseInt(body.talent_id ?? 0, 10) || 0;
    const seq = parseInt(body.sequence ?? 0, 10) || 0;
    const delay = parseInt(body.delay ?? 0, 10) || 0;
    const ins = await db.prepare('INSERT INTO kzb_segments (member_id, talent_id, content, sequence, delay) VALUES (?, ?, ?, ?, ?)')
      .bind(member.id, tid, content, seq, delay).run();
    // 客户端把 add 响应解析为 List<NetworkSegment>，必须回数组
    return fa(await listRows());
  }
  if (sub === 'edit' || sub === 'batchUpdateDelays') {
    const id = parseInt(body.id ?? 0, 10) || 0;
    const content = body.content !== undefined ? String(body.content).slice(0, 2000) : null;
    const delay = body.delay !== undefined ? (parseInt(body.delay, 10) || 0) : null;
    const status = body.status !== undefined ? (parseInt(body.status, 10) || 0) : null;
    if (id) {
      await db.prepare(
        `UPDATE kzb_segments SET content = COALESCE(?, content), delay = COALESCE(?, delay),
         status = COALESCE(?, status) WHERE id = ? AND member_id = ?`
      ).bind(content, delay, status, id, member.id).run();
    }
    return fa(await listRows());
  }
  const delId = sub === 'deleteById'
    ? (parseInt(body.id ?? new URL(request.url).searchParams.get('id') ?? 0, 10) || 0)
    : (parseInt(body.id ?? 0, 10) || 0);
  if (delId) await db.prepare('DELETE FROM kzb_segments WHERE id = ? AND member_id = ?').bind(delId, member.id).run();
  if (sub === 'delete' || sub === 'deleteById') return fa(await listRows());
  return fa(await listRows());
}

  // ── AI 对话（直播间问答：文字回复走服务端 AI，语音后续再接 TTS）──────
  if (path === '/api/ealive.chat/onMessage' && method === 'POST') {
    const body = await formOrJson(request);
    const text = String(body.content ?? body.message ?? body.text ?? body.comment ?? '').trim().slice(0, 500);
    let reply = '';
    if (text) {
      try {
        reply = await aiChat(env, [
          { role: 'system', content: '你是直播间的主播助手，用口语化、热情的语气简短回复观众，控制在 80 字以内。' },
          { role: 'user', content: text },
        ]);
      } catch (e) {
        reply = '';
      }
    }
    return fa({ reply_content: reply, audio_src: '' });
  }

  return faErr('接口不存在: ' + path);
}

/** 上传文件回读：GET /ealive/uploads/<id> */
export async function serveUpload(env, idStr) {
  const id = parseInt(idStr, 10);
  if (!id || !env.DB) return new Response('not found', { status: 404 });
  const row = await env.DB.prepare('SELECT mime, data FROM kzb_uploads WHERE id = ?').bind(id).first();
  if (!row) return new Response('not found', { status: 404 });
  const bin = Uint8Array.from(atob(row.data), (c) => c.charCodeAt(0));
  return new Response(bin, {
    headers: { 'content-type': row.mime || 'application/octet-stream', 'cache-control': 'public, max-age=86400' },
  });
}
