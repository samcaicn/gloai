/* 阿里 DashScope（百炼）语音能力共享模块
 *  - dashSynth：CosyVoice HTTP 同步合成（wav），供官方复刻音色与克隆试听/播讲复用
 *  - createCloneVoice：声音复刻（训练式），产出 ali_voice_id（形如 cosyvoice-v3-flash-<prefix>-xxxx）
 *  - fetchAudioBytes：拉取参考音频（校验大小）
 *
 * 说明：线上 DASHSCOPE_API_KEY 已配置；字节 DOUBAO_API_KEY 未配置，因此「我的克隆」一律走本模块的阿里链路。
 */

const DASHSCOPE_BASE = 'https://dashscope.aliyuncs.com';
export const CLONE_MODEL = 'cosyvoice-v3-flash'; // 可用 Pages env.CLONE_MODEL 覆盖（如切 cosyvoice-v2）

function keyOf(env) {
  const k = String(env?.DASHSCOPE_API_KEY || '').trim();
  if (!k) throw Object.assign(new Error('服务端未配置 DASHSCOPE_API_KEY'), { code: 500 });
  return k;
}

/** CosyVoice 同步合成：返回 { bytes, contentType }；失败抛错（带上游 status + detail，便于端上定位） */
export async function dashSynth(env, { model, voice, text, speed }) {
  const payload = {
    model: model || CLONE_MODEL,
    input: {
      text,
      voice,
      format: 'wav',
      sample_rate: 24000,
      volume: 50,
      speech_rate: Math.min(2, Math.max(0.5, Number(speed) || 1.0)),
    },
  };
  const upstream = await fetch(DASHSCOPE_BASE + '/api/v1/services/audio/tts/SpeechSynthesizer', {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + keyOf(env), 'content-type': 'application/json; charset=utf-8' },
    body: JSON.stringify(payload),
    signal: AbortSignal.timeout(60000),
  });
  if (!upstream.ok) {
    const detail = (await upstream.text()).slice(0, 300);
    throw Object.assign(new Error(`DashScope 合成 ${upstream.status}: ${detail}`), { code: 502 });
  }
  const data = await upstream.json();
  const b64 = data?.output?.audio?.data;
  if (b64) {
    return { bytes: Uint8Array.from(atob(b64), (c) => c.charCodeAt(0)), contentType: 'audio/wav' };
  }
  const url = data?.output?.audio?.url;
  if (url) {
    const dl = await fetch(url, { signal: AbortSignal.timeout(30000) });
    if (!dl.ok || !dl.body) throw Object.assign(new Error(`音频下载失败 ${dl.status}`), { code: 502 });
    return { bytes: new Uint8Array(await dl.arrayBuffer()), contentType: dl.headers.get('content-type') || 'audio/wav' };
  }
  throw Object.assign(new Error('DashScope 未返回音频'), { code: 502 });
}

/** 拉取参考音频字节（限 4MB，复刻要求 5-30s 清晰人声） */
export async function fetchAudioBytes(url, maxBytes = 4 * 1024 * 1024) {
  const u = String(url || '').trim();
  if (!u || !/^https?:\/\//i.test(u)) throw Object.assign(new Error('参考音频地址无效'), { code: 400 });
  const resp = await fetch(u, { signal: AbortSignal.timeout(30000) });
  if (!resp.ok) throw Object.assign(new Error(`参考音频下载失败 ${resp.status}`), { code: 502 });
  const buf = new Uint8Array(await resp.arrayBuffer());
  if (!buf.byteLength) throw Object.assign(new Error('参考音频为空'), { code: 400 });
  if (buf.byteLength > maxBytes) throw Object.assign(new Error('参考音频过大（上限 4MB）'), { code: 400 });
  return buf;
}

/**
 * 声音复刻（训练式）。两种上游形态自动降级，兼容不同 API 版本：
 *  A. customization 直收音频 URL：input.urls
 *  B. 先传文件拿 file_id，再创建：multipart /files + input.file_id
 * 成功返回 ali_voice_id 字符串。
 */
export async function createCloneVoice(env, refUrl, refText, prefix = 'kzb') {
  const key = keyOf(env);
  const model = String(env.CLONE_MODEL || CLONE_MODEL).trim() || CLONE_MODEL;
  const text = String(refText || '').slice(0, 200);
  const pfx = String(prefix || 'kzb').toLowerCase().replace(/[^a-z0-9]/g, '').slice(0, 16) || 'kzb';
  const headers = { Authorization: 'Bearer ' + key, 'content-type': 'application/json; charset=utf-8' };

  async function pickVoice(obj, raw) {
    const v = obj?.output?.voice || obj?.output?.voice_id || obj?.output?.customization?.voice;
    if (v) return String(v);
    throw new Error(`复刻未返回 voice（上游响应：${String(raw).slice(0, 200)}）`);
  }

  // 形态 A：URL 直传
  try {
    const upstream = await fetch(DASHSCOPE_BASE + '/api/v1/services/audio/tts/customization', {
      method: 'POST',
      headers,
      body: JSON.stringify({ model, input: { action: 'create_voice', prefix: pfx, urls: [refUrl], text } }),
      signal: AbortSignal.timeout(120000),
    });
    const raw = await upstream.text();
    if (upstream.ok) {
      let obj; try { obj = JSON.parse(raw); } catch {}
      try { return await pickVoice(obj, raw); } catch (e) { throw new Error(String(e.message)); }
    }
    // 落到形态 B 时带上 A 的错误详情，方便定位
    var errA = `A 形态 ${upstream.status}: ${raw.slice(0, 160)}`;
  } catch (e) {
    if (String(e?.message || '').startsWith('复刻未返回')) throw e;
    var errA = String(e?.message || e).slice(0, 200);
  }

  // 形态 B：multipart 上传文件 → file_id → 创建
  const bytes = await fetchAudioBytes(refUrl);
  const fd = new FormData();
  fd.append('file', new Blob([bytes], { type: 'audio/wav' }), 'ref.wav');
  const up = await fetch(DASHSCOPE_BASE + '/api/v1/services/audio/tts/files', {
    method: 'POST',
    headers: { Authorization: 'Bearer ' + key }, // multipart 不能手工设 content-type
    body: fd,
    signal: AbortSignal.timeout(60000),
  });
  const upRaw = await up.text();
  if (!up.ok) throw Object.assign(new Error(`复刻上传失败 ${up.status}: ${upRaw.slice(0, 160)}（URL 直传形态：${errA}）`), { code: 502 });
  let upObj; try { upObj = JSON.parse(upRaw); } catch {}
  const fileId = upObj?.output?.file_id || upObj?.file_id;
  if (!fileId) throw Object.assign(new Error(`复刻上传未返回 file_id: ${upRaw.slice(0, 160)}`), { code: 502 });

  const mk = await fetch(DASHSCOPE_BASE + '/api/v1/services/audio/tts/customization', {
    method: 'POST',
    headers,
    body: JSON.stringify({ model, input: { action: 'create_voice', prefix: pfx, file_id: String(fileId), text } }),
    signal: AbortSignal.timeout(120000),
  });
  const mkRaw = await mk.text();
  if (!mk.ok) throw Object.assign(new Error(`复刻创建失败 ${mk.status}: ${mkRaw.slice(0, 200)}`), { code: 502 });
  let mkObj; try { mkObj = JSON.parse(mkRaw); } catch {}
  return pickVoice(mkObj, mkRaw);
}
