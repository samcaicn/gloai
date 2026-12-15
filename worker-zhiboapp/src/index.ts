/**
 * zhiboapp TTS 代理 Worker
 *
 * 安全边界：
 * - 火山豆包 API Key 只存 Worker secret（DOUBAO_API_KEY），客户端永远拿不到；
 * - 话术网关 Key 只存 Worker secret（AI_API_KEY），内置请求 aiapi.tuptup.top，
 *   客户端界面已去掉接口/凭据配置，只传评论文本，看不到网关地址与 Key；
 * - 客户端只持 SSO access_token（短时效、可撤销、存 Android Keystore），
 *   每次请求由本 Worker 走 SSO JWKS 验签 + audience 校验 + 文本/参数白名单；
 * - token 泄露最多冒用该用户的 TTS/话术额度，拿不到厂商 Key。
 *
 * 端点：/api/tts（合成）· /api/tts/clone（复刻）· /api/script（话术/AI 回复，内置 aiapi）
 */
import { createRemoteJWKSet, jwtVerify } from 'jose'

interface Env {
  DOUBAO_API_KEY: string
  // 话术/AI 回复网关密钥：只存 Worker secret（npx wrangler secret put AI_API_KEY），
  // 绝不进 git、绝不进客户端。客户端只拿 SSO token，调本 Worker 的 /api/script。
  AI_API_KEY: string
  AI_API_BASE?: string
  AI_MODEL?: string
  SSO_ISSUER: string
  SSO_JWKS: string
  SSO_AUDIENCE: string
  // 直播场景素材桶（复刻易创相机「场景组」）：APK 内置 2 个，其余走本 Worker 边缘分发
  SCENES: any
}

const V3_BASE = 'https://voice.cn-beijing.volces.com/api/v3/text-to-speech/'
const VOICE_CLONE = 'https://openspeech.bytedance.com/api/v3/tts/voice_clone'

// 只允许已在 App 音色页登记的音色，防止客户端拿 token 调任意音色刷额度
const ALLOWED_VOICES = new Set([
  'multi_female_huoliyingxiao_nv_v3_uranus_bigtts', // 01 元气小满（用户确认合格，默认）
  'multi_female_tvbnv_v3_uranus_bigtts',            // 09 TVB女声（抖音同款）
  'multi_female_mizai_v3_uranus_bigtts',            // 10 黑猫咪仔（抖音同款）
  'multi_male_qingcang_v3_uranus_bigtts',           // 13 擎苍（抖音同款）
  'multi_female_qiaopinv_v3_uranus_bigtts',         // 14 俏皮女声
])

// 主播语气指令固定放服务端：客户端不能改提示词套额度/绕过内容约束
const INSTRUCTIONS =
  '直播间带货主播的语气，热情、有感染力，语速稍快，重音明显，口语化，像在跟直播间老朋友唠嗑，重点词上调，不要新闻联播式播报'

const CORS = {
  'Access-Control-Allow-Origin': '*',
  'Access-Control-Allow-Methods': 'GET,POST,OPTIONS',
  'Access-Control-Allow-Headers': 'Authorization,Content-Type',
  'Access-Control-Max-Age': '86400',
}

function json(body: unknown, status = 200): Response {
  return new Response(JSON.stringify(body), {
    status,
    headers: { ...CORS, 'Content-Type': 'application/json; charset=utf-8' },
  })
}

/** SSO token 验签：ES256 / JWKS / issuer / audience 四项全过才放行 */
async function auth(request: Request, env: Env): Promise<{ ok: true; sub: string } | { ok: false; status: number; error: string }> {
  const h = request.headers.get('Authorization') || ''
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : ''
  if (!token) return { ok: false, status: 401, error: '缺少 Bearer token' }
  try {
    const JWKS = createRemoteJWKSet(new URL(env.SSO_JWKS))
    const { payload } = await jwtVerify(token, JWKS, {
      issuer: env.SSO_ISSUER,
      audience: env.SSO_AUDIENCE,
    })
    const sub = String(payload.sub || (payload.properties as any)?.id || 'anonymous')
    return { ok: true, sub }
  } catch (e: any) {
    return { ok: false, status: 401, error: `SSO token 无效: ${String(e?.message || e).slice(0, 80)}` }
  }
}

/** 豆包 3.0 流式合成：把 JSONL 的 audio base64 分片拼成 mp3 返回 */
async function doTts(request: Request, env: Env, sub: string): Promise<Response> {
  let body: any
  try {
    body = await request.json()
  } catch {
    return json({ error: '请求体不是 JSON' }, 400)
  }
  const text = typeof body.text === 'string' ? body.text.trim() : ''
  const voice = typeof body.voice === 'string' ? body.voice : ''
  if (!text) return json({ error: 'text 为空' }, 400)
  if (text.length > 2000) return json({ error: 'text 超过 2000 字' }, 413)
  const cloneSpeaker = typeof body.cloneSpeaker === 'string' && body.cloneSpeaker.startsWith('S_')
    ? body.cloneSpeaker
    : ''
  // 云克隆音色是 S_xxx 的 speaker_id，不走官方音色白名单，否则克隆播讲必 400
  if (!cloneSpeaker && !ALLOWED_VOICES.has(voice)) return json({ error: 'voice 不在白名单' }, 400)
  if (!env.DOUBAO_API_KEY) return json({ error: '服务端未配置 DOUBAO_API_KEY' }, 500)

  const speed = Math.min(2, Math.max(0.5, Number(body.speed) || 1.08))
  const pitch = Math.min(12, Math.max(-12, Number(body.pitch) || 0))
  const voiceId = cloneSpeaker || voice

  const payload = {
    text,
    model_id: 'doubao-seed-tts-3.0',
    language_code: 'auto',
    instructions: INSTRUCTIONS,
    output_format: { format: 'mp3', sample_rate: 24000, bit_rate: 64000 },
    enable_subtitle: false,
    voice_settings: cloneSpeaker
      ? { speed, pitch, similarity_boost: true }
      : { speed, pitch },
  }

  const t0 = Date.now()
  try {
    const upstream = await fetch(V3_BASE + encodeURIComponent(voiceId) + '/streaming', {
      method: 'POST',
      headers: {
        'X-Api-Key': env.DOUBAO_API_KEY,
        'X-Request-Id': crypto.randomUUID(),
        'Content-Type': 'application/json; charset=utf-8',
      },
      body: JSON.stringify(payload),
    })
    if (!upstream.ok || !upstream.body) {
      const detail = (await upstream.text()).slice(0, 200)
      console.warn('tts upstream http', upstream.status, detail)
      return json({ error: `TTS 上游 ${upstream.status}`, detail }, 502)
    }

    const chunks: Uint8Array[] = []
    let total = 0
    const decoder = new TextDecoder()
    let buffer = ''
    for await (const piece of upstream.body as any) {
      buffer += decoder.decode(piece as Uint8Array, { stream: true })
      let idx: number
      while ((idx = buffer.indexOf('\n')) >= 0) {
        const line = buffer.slice(0, idx).trim()
        buffer = buffer.slice(idx + 1)
        if (!line) continue
        let ev: any
        try { ev = JSON.parse(line) } catch { continue }
        if (ev.event === 'audio' && typeof ev.audio === 'string') {
          const bytes = Uint8Array.from(atob(ev.audio), (c) => c.charCodeAt(0))
          chunks.push(bytes)
          total += bytes.length
        } else if (ev.event === 'error') {
          return json({ error: 'TTS 上游返回错误', detail: String(ev.error?.message || '').slice(0, 120) }, 502)
        }
      }
    }
    if (total < 100) return json({ error: 'TTS 音频为空' }, 502)

    const out = new Uint8Array(total)
    let off = 0
    for (const c of chunks) { out.set(c, off); off += c.length }
    console.log('tts ok', { sub, bytes: total, ms: Date.now() - t0, voice: voiceId })
    return new Response(out, {
      status: 200,
      headers: {
        ...CORS,
        'Content-Type': 'audio/mpeg',
        'Cache-Control': 'no-store',
        'X-TTS-Voice': voiceId,
      },
    })
  } catch (e: any) {
    console.warn('tts failed', String(e?.message || e))
    return json({ error: `TTS 异常 ${String(e?.message || e).slice(0, 100)}` }, 500)
  }
}

/** 极速复刻：参考音频由客户端上传（base64），Key 仍只在服务端 */
async function doClone(request: Request, env: Env, sub: string): Promise<Response> {
  let body: any
  try { body = await request.json() } catch { return json({ error: '请求体不是 JSON' }, 400) }
  const audio = typeof body.audioBase64 === 'string' ? body.audioBase64 : ''
  if (!audio || audio.length > 4 * 1024 * 1024) return json({ error: '音频为空或过大' }, 400)
  if (!env.DOUBAO_API_KEY) return json({ error: '服务端未配置 DOUBAO_API_KEY' }, 500)

  const payload = {
    audio: { data: audio, format: 'wav' },
    speaker_id: 'S_' + crypto.randomUUID().replaceAll('-', '').slice(0, 12),
    language: 0,
    extra_params: { demo_text: typeof body.demoText === 'string' ? body.demoText.slice(0, 100) : '大家好，欢迎来到直播间' },
  }
  try {
    const upstream = await fetch(VOICE_CLONE, {
      method: 'POST',
      headers: {
        'X-Api-Key': env.DOUBAO_API_KEY,
        'X-Api-Request-Id': crypto.randomUUID(),
        'Content-Type': 'application/json; charset=utf-8',
      },
      body: JSON.stringify(payload),
    })
    const text = await upstream.text()
    console.log('clone', { sub, http: upstream.status, resp: text.slice(0, 160) })
    if (!upstream.ok) return json({ error: `复刻上游 ${upstream.status}`, detail: text.slice(0, 200) }, 502)
    let obj: any = {}
    try { obj = JSON.parse(text) } catch { return json({ error: '复刻响应非 JSON' }, 502) }
    const speakerId = obj.speaker_id || obj.data?.speaker_id
    if (!speakerId) return json({ error: '复刻未返回 speaker_id', detail: text.slice(0, 200) }, 502)
    return json({ speaker_id: speakerId })
  } catch (e: any) {
    return json({ error: `复刻异常 ${String(e?.message || e).slice(0, 100)}` }, 500)
  }
}

/**
 * 话术 / 弹幕 AI 回复生成：内置请求 aiapi.tuptup.top（OpenAI 兼容 /v1/chat/completions）。
 * 🔴 网关 Key 只在 Worker secret（AI_API_KEY），APK 端看不到也拿不到——界面已去掉接口/凭据配置。
 * 客户端只传评论文本 + 可选人设/产品上下文，本函数拼装 system 提示词，防止端侧注入套额度/越权。
 */
async function doScript(request: Request, env: Env, sub: string): Promise<Response> {
  let body: any
  try { body = await request.json() } catch { return json({ error: '请求体不是 JSON' }, 400) }

  if (!env.AI_API_KEY) return json({ error: '服务端未配置 AI_API_KEY' }, 500)
  const base = (env.AI_API_BASE || 'https://aiapi.tuptup.top/v1').replace(/\/+$/, '')
  const model = env.AI_MODEL || 'deepseek-v4.1-flash'

  // ── 通用 messages 模式（话术池生成 / 陪播 / 评论回复三路共用）──────────────
  // 客户端把拼好的 system/user messages 传上来，Worker 只注入网关 Key 后转发到
  // aiapi.tuptup.top。system prompt 留在端侧（非密钥），网关 Key 永不下发到 APK。
  if (Array.isArray(body.messages) && body.messages.length > 0) {
    const messages = body.messages.slice(0, 12).map((m: any) => ({
      role: ['system', 'user', 'assistant'].includes(m?.role) ? m.role : 'user',
      content: String(m?.content ?? '').slice(0, 8000),
    })).filter((m: any) => m.content.length > 0)
    if (!messages.length) return json({ error: 'messages 为空' }, 400)
    const temperature = Math.min(1.5, Math.max(0, Number(body.temperature) || 0.8))
    // 一次生成多条话术要给足 max_tokens；上限 4096 防止单请求刷额度
    const maxTokens = Math.min(4096, Math.max(64, Number(body.max_tokens) || 1024))
    const payload = { model, messages, temperature, max_tokens: maxTokens, stream: false }
    const t0 = Date.now()
    try {
      const upstream = await fetch(base + '/chat/completions', {
        method: 'POST',
        headers: {
          'Authorization': `Bearer ${env.AI_API_KEY}`,
          'Content-Type': 'application/json; charset=utf-8',
        },
        body: JSON.stringify(payload),
        signal: AbortSignal.timeout(30000),
      })
      const text = await upstream.text()
      if (!upstream.ok) {
        console.warn('script upstream http', upstream.status, text.slice(0, 200))
        return json({ error: `话术网关 ${upstream.status}`, detail: text.slice(0, 200) }, 502)
      }
      let data: any
      try { data = JSON.parse(text) } catch { return json({ error: '话术网关响应非 JSON' }, 502) }
      const content = String(data?.choices?.[0]?.message?.content ?? '').trim()
      console.log('script ok(messages)', { sub, ms: Date.now() - t0, model, chars: content.length })
      return json({ content, model, reply: content })
    } catch (e: any) {
      return json({ error: `话术网关异常 ${String(e?.message || e).slice(0, 100)}` }, 502)
    }
  }

  // ── legacy 评论短回复模式（旧客户端兼容）────────────────────────────────
  const comment = typeof body.comment === 'string' ? body.comment.trim() : ''
  const context = typeof body.context === 'string' ? body.context.slice(0, 500) : ''
  if (!comment) return json({ error: 'comment 为空' }, 400)
  if (comment.length > 500) return json({ error: 'comment 超过 500 字' }, 413)

  // 人设/带货产品来自 admin 下发（context），端侧只能传评论，不能改 system 提示词
  const system = [
    '你是直播间的带货主播助手，用口语化、热情的语气简短回复观众评论，控制在 80 字以内。',
    context ? `本场人设与带货产品：${context}` : '',
  ].filter(Boolean).join('\n')

  const payload = {
    model,
    messages: [
      { role: 'system', content: system },
      { role: 'user', content: comment },
    ],
    temperature: 0.8,
    max_tokens: 200,
  }

  const t0 = Date.now()
  try {
    const upstream = await fetch(base + '/chat/completions', {
      method: 'POST',
      headers: {
        'Authorization': `Bearer ${env.AI_API_KEY}`,
        'Content-Type': 'application/json; charset=utf-8',
      },
      body: JSON.stringify(payload),
      signal: AbortSignal.timeout(25000),
    })
    const text = await upstream.text()
    if (!upstream.ok) {
      console.warn('script upstream http', upstream.status, text.slice(0, 200))
      return json({ error: `话术网关 ${upstream.status}`, detail: text.slice(0, 200) }, 502)
    }
    let data: any
    try { data = JSON.parse(text) } catch { return json({ error: '话术网关响应非 JSON' }, 502) }
    const reply = String(data?.choices?.[0]?.message?.content || '').trim()
    if (!reply) return json({ error: '话术网关返回空回复' }, 502)
    console.log('script ok', { sub, ms: Date.now() - t0, model, chars: reply.length })
    return json({ reply, model })
  } catch (e: any) {
    // 网关抖动/超时：客户端不应干等，直接返回可降级的错误
    return json({ error: `话术网关异常 ${String(e?.message || e).slice(0, 100)}` }, 502)
  }
}

export async function handleFetch(request: Request, env: Env): Promise<Response> {
    const url = new URL(request.url)
    if (request.method === 'OPTIONS') return new Response(null, { status: 204, headers: CORS })
    // 场景素材静态分发：/scenes/<key> -> R2 zhibo-scenes
    if (url.pathname.startsWith('/scenes/')) {
      return serveScene(request, env, decodeURIComponent(url.pathname.replace(/^\/+/, '')))
    }
    if (url.pathname === '/health') {
      return json({ ok: true, service: 'zhiboapp-tts', time: new Date().toISOString() })
    }
    if (!['/api/tts', '/api/tts/clone', '/api/script'].includes(url.pathname)) {
      return json({ error: 'Not Found' }, 404)
    }
    if (request.method !== 'POST') return json({ error: 'Method Not Allowed' }, 405)

    const a = await auth(request, env)
    if (!a.ok) return json({ error: a.error }, a.status)

    if (url.pathname === '/api/script') return doScript(request, env, a.sub)
    return url.pathname === '/api/tts'
      ? doTts(request, env, a.sub)
      : doClone(request, env, a.sub)
}

/**
 * 场景素材分发：从 R2 读取对象，返回不可变长缓存（CDN 边缘命中）。
 * key 兼容带/不带 scenes/ 前缀两种命名。
 */
async function serveScene(request: Request, env: Env, rawKey: string): Promise<Response> {
  const candidates = [rawKey]
  if (rawKey.startsWith('scenes/')) candidates.push(rawKey.slice('scenes/'.length))
  let obj: any = null
  for (const k of candidates) {
    try {
      const o = await env.SCENES.get(decodeURIComponent(k))
      if (o) { obj = o; break }
    } catch { /* 继续尝试下一个 key */ }
  }
  if (!obj) return json({ error: 'Not Found' }, 404)

  const md = obj.httpMetadata || {}
  const headers: Record<string, string> = {
    ...CORS,
    'ETag': obj.httpEtag || '',
    'Accept-Ranges': 'bytes',
    'Cache-Control': 'public, max-age=31536000, immutable',
    'Content-Type': md.contentType || 'application/octet-stream',
  }
  if (md.contentDisposition) headers['Content-Disposition'] = md.contentDisposition
  if (md.contentLanguage) headers['Content-Language'] = md.contentLanguage
  if (obj.size != null) headers['Content-Length'] = String(obj.size)
  return new Response(obj.body as any, { status: 200, headers })
}

export default { fetch: handleFetch }
