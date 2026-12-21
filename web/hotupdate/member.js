/* 会员管理系统（自建账号体系，脱离 SSO）
 * 依赖：Cloudflare D1 (env.DB，复用 bbt-zb-db)、环境变量 ADMIN_SECRET (HMAC 签名 + 密码 pepper)
 * 所有表加 kzb_ 前缀，与 bbt-zb-db 原有业务表完全隔离。
 * 所有密码 PBKDF2-SHA256 加盐存储，登录发 HMAC-signed token（7 天有效）。
 */

const TOKEN_TTL = 7 * 24 * 3600;

function json(body, status = 200, extraHeaders = {}) {
  return new Response(JSON.stringify(body), {
    status,
    headers: {
      'content-type': 'application/json; charset=utf-8',
      'access-control-allow-origin': '*',
      'access-control-allow-headers': 'Authorization,Content-Type',
      'access-control-allow-methods': 'GET,POST,PATCH,DELETE,OPTIONS',
      'cache-control': 'no-store',
      ...extraHeaders,
    },
  });
}

const enc = new TextEncoder();

function b64url(bytes) {
  const s = String.fromCharCode(...new Uint8Array(bytes));
  return btoa(s).replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/, '');
}
function unb64url(str) {
  const s = String(str).replace(/-/g, '+').replace(/_/g, '/');
  const bin = atob(s + '='.repeat((4 - (s.length % 4)) % 4));
  return Uint8Array.from(bin, (c) => c.charCodeAt(0));
}

async function importKey(secret, usages) {
  return crypto.subtle.importKey('raw', enc.encode(secret), { name: 'HMAC', hash: 'SHA-256' }, false, usages);
}

/** PBKDF2 密码哈希：返回 salt$hash（b64url） */
async function hashPassword(password, pepper) {
  const salt = crypto.getRandomValues(new Uint8Array(16));
  const key = await crypto.subtle.importKey('raw', enc.encode(password + (pepper || '')), 'PBKDF2', false, ['deriveBits']);
  const bits = await crypto.subtle.deriveBits(
    { name: 'PBKDF2', salt, iterations: 100000, hash: 'SHA-256' }, key, 256
  );
  return b64url(salt) + '$' + b64url(bits);
}

async function verifyPassword(password, stored, pepper) {
  try {
    const [saltStr, hashStr] = String(stored).split('$');
    const salt = unb64url(saltStr);
    const key = await crypto.subtle.importKey('raw', enc.encode(password + (pepper || '')), 'PBKDF2', false, ['deriveBits']);
    const bits = await crypto.subtle.deriveBits(
      { name: 'PBKDF2', salt, iterations: 100000, hash: 'SHA-256' }, key, 256
    );
    return b64url(bits) === hashStr;
  } catch { return false; }
}

/** 签发 token: base64url(payload).base64url(hmac) */
async function signToken(payload, secret) {
  const body = b64url(enc.encode(JSON.stringify({ ...payload, exp: Math.floor(Date.now() / 1000) + TOKEN_TTL })));
  const key = await importKey(secret, ['sign']);
  const sig = b64url(await crypto.subtle.sign('HMAC', key, enc.encode(body)));
  return body + '.' + sig;
}

async function verifyToken(token, secret) {
  try {
    const [body, sig] = String(token).split('.');
    if (!body || !sig) return null;
    const key = await importKey(secret, ['verify']);
    const ok = await crypto.subtle.verify('HMAC', key, unb64url(sig), enc.encode(body));
    if (!ok) return null;
    const payload = JSON.parse(new TextDecoder().decode(unb64url(body)));
    if (payload.exp && payload.exp < Math.floor(Date.now() / 1000)) return null;
    return payload;
  } catch { return null; }
}

async function auth(request, env) {
  const h = request.headers.get('Authorization') || '';
  const token = h.startsWith('Bearer ') ? h.slice(7).trim() : h.trim();
  if (!token) return null;
  return verifyToken(token, env.ADMIN_SECRET || 'change-me');
}

function needAuth(request, env) {
  return auth(request, env).then((p) => p ? { ok: true, payload: p } : { ok: false, resp: json({ error: '未登录或 token 失效' }, 401) });
}

/** 兑换码三档预设：额度按 TTS 字符（score = 剩余可合成字符），中文语速约 200 字/分钟 */
const CODE_TIERS = {
  trial: { label: '体验券（≈5分钟语音）', chars: 1200, days: 1 },
  day:   { label: '日券（≈1天语音量）',   chars: 48000, days: 3 },
  month: { label: '月券（≈1个月语音量）', chars: 600000, days: 30 },
};

function genCode() {
  // KZB-XXXX-XXXX-XXXX（去掉易混淆字符的无卧底 base32）
  const alphabet = 'ABCDEFGHJKMNPQRSTUVWXYZ23456789';
  const bytes = crypto.getRandomValues(new Uint8Array(12));
  const g = (o, n) => Array.from(bytes.slice(o, o + n), (b) => alphabet[b % alphabet.length]).join('');
  return `KZB-${g(0, 4)}-${g(4, 4)}-${g(8, 4)}`;
}

/** 按积分 id 取会员（供 worker.js 业务 API 鉴权用） */
export async function getMemberById(db, id) {
  return db.prepare('SELECT id, username, status, score, expires_at FROM kzb_members WHERE id = ?').bind(id).first();
}

/** 会员系统总入口：路径形如 /admin/api/xxx */
export async function handleMember(request, env, path) {
  const db = env.DB;
  if (!db) return json({ error: 'D1 未配置 (env.DB)' }, 500);
  const secret = env.ADMIN_SECRET || 'change-me';
  const method = request.method;

  if (method === 'OPTIONS') return new Response(null, { status: 204, headers: {
    'access-control-allow-origin': '*', 'access-control-allow-headers': 'Authorization,Content-Type',
    'access-control-allow-methods': 'GET,POST,PATCH,DELETE,OPTIONS',
  } });

  // 登录（无需 token）
  if (path === '/admin/api/login' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const username = String(body.username || '').trim();
    const password = String(body.password || '');
    if (!username || !password) return json({ error: '用户名或密码为空' }, 400);
    const admin = await db.prepare('SELECT id, username, password_hash FROM kzb_admins WHERE username = ?').bind(username).first();
    if (admin && await verifyPassword(password, admin.password_hash, secret)) {
      await db.prepare('UPDATE kzb_admins SET last_login_at = datetime("now") WHERE id = ?').bind(admin.id).run();
      const token = await signToken({ sub: 'admin:' + admin.id, role: 'admin', name: admin.username }, secret);
      return json({ ok: true, token, role: 'admin', name: admin.username });
    }
    const member = await db.prepare('SELECT id, username, password_hash, role, status FROM kzb_members WHERE username = ?').bind(username).first();
    if (member && member.status === 'active' && await verifyPassword(password, member.password_hash, secret)) {
      await db.prepare('UPDATE kzb_members SET last_login_at = datetime("now") WHERE id = ?').bind(member.id).run();
      const token = await signToken({ sub: 'member:' + member.id, role: member.role, name: member.username }, secret);
      return json({ ok: true, token, role: member.role, name: member.username });
    }
    return json({ error: '账号或密码错误' }, 401);
  }

  // 注册（会员自助）
  if (path === '/admin/api/register' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const username = String(body.username || '').trim();
    const password = String(body.password || '');
    if (!/^[a-zA-Z0-9_-]{3,32}$/.test(username)) return json({ error: '用户名需 3-32 位字母数字下划线' }, 400);
    if (password.length < 6) return json({ error: '密码至少 6 位' }, 400);
    const exists = await db.prepare('SELECT id FROM kzb_members WHERE username = ?').bind(username).first();
    if (exists) return json({ error: '用户名已存在' }, 409);
    const hash = await hashPassword(password, secret);
    await db.prepare('INSERT INTO kzb_members (username, password_hash, nickname) VALUES (?, ?, ?)')
      .bind(username, hash, String(body.nickname || '').slice(0, 50)).run();
    return json({ ok: true, message: '注册成功' });
  }

  // 设备自动注册/登录（免输入）：App 上报硬件指纹摘要（客户端已 SHA-256 摘要，
  // 服务端再 HMAC(pepper) 落库，库内无原始硬件标识）。
  // 匹配：seed(AndroidKeyStore 种子，卸载重装不变) → machine(SSAID) 命中即复用同一会员账号。
  if (path === '/admin/api/device-register' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const comps = body.components || {};
    const seed = String(comps.seed || '').trim().slice(0, 128);
    const machine = String(comps.machine || '').trim().slice(0, 128);
    const cpu = String(comps.cpu || '').trim().slice(0, 128);
    if (!seed && !machine) return json({ error: 'components 缺少 seed/machine 指纹' }, 400);
    const fp = async (d) => b64url(await crypto.subtle.sign('HMAC', await importKey(secret, ['sign']), enc.encode(d)));
    const fpSeed = seed ? await fp('seed:' + seed) : '';
    const fpMachine = machine ? await fp('machine:' + machine) : '';
    const fpCpu = cpu ? await fp('cpu:' + cpu) : '';
    // 查已有设备（seed 优先，卸载重装不变；machine 兜底）
    let dev = null;
    if (fpSeed) dev = await db.prepare('SELECT * FROM kzb_devices WHERE fp_seed = ? AND status = ?').bind(fpSeed, 'active').first();
    if (!dev && fpMachine) dev = await db.prepare('SELECT * FROM kzb_devices WHERE fp_machine = ? AND status = ?').bind(fpMachine, 'active').first();
    let memberId, username, nickname, reactivated = false;
    if (dev) {
      memberId = dev.member_id;
      const m = await db.prepare('SELECT username, nickname, status FROM kzb_members WHERE id = ?').bind(memberId).first();
      if (!m || m.status !== 'active') return json({ error: '设备绑定的账号状态异常' }, 403);
      username = m.username; nickname = m.nickname; reactivated = true;
      await db.prepare('UPDATE kzb_devices SET last_seen_at = datetime("now"), fp_cpu = COALESCE(NULLIF(?, \'\'), fp_cpu) WHERE id = ?').bind(fpCpu, dev.id).run();
    } else {
      // 新设备：自动建会员（随机凭据，用户永远不需要输入；登录全部走设备指纹）
      const bytes = crypto.getRandomValues(new Uint8Array(8));
      username = 'dev_' + Array.from(bytes, (b) => b.toString(16).padStart(2, '0')).join('');
      nickname = String(body.nickname || '设备用户').slice(0, 50);
      const rndPwd = b64url(crypto.getRandomValues(new Uint8Array(24)));
      const hash = await hashPassword(rndPwd, secret);
      const ins = await db.prepare('INSERT INTO kzb_members (username, password_hash, nickname, role) VALUES (?, ?, ?, ?)')
        .bind(username, hash, nickname, 'member').run();
      memberId = ins.meta.last_row_id;
      const devId = 'kzb_dev_' + b64url(crypto.getRandomValues(new Uint8Array(9)));
      await db.prepare('INSERT INTO kzb_devices (device_id, member_id, fp_seed, fp_machine, fp_cpu, platform) VALUES (?, ?, ?, ?, ?, ?)')
        .bind(devId, memberId, fpSeed, fpMachine, fpCpu, String(body.platform || 'android').slice(0, 20)).run();
      username = username; 
    }
    const token = await signToken({ sub: 'member:' + memberId, role: 'member', name: username }, secret);
    return json({ ok: true, token, device_id: dev?.device_id || null, username, nickname, reactivated, platform: body.platform || 'android' });
  }

  // 以下均需 token
  const a = await needAuth(request, env);
  if (!a.ok) return a.resp;
  const isAdmin = a.payload.role === 'admin';

  if (path === '/admin/api/me') {
    return json({ ok: true, sub: a.payload.sub, role: a.payload.role, name: a.payload.name });
  }

  // 修改密码
  if (path === '/admin/api/password' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const oldPw = String(body.old_password || '');
    const newPw = String(body.new_password || '');
    if (newPw.length < 6) return json({ error: '新密码至少 6 位' }, 400);
    const id = parseInt(String(a.payload.sub).split(':')[1], 10);
    const table = a.payload.role === 'admin' ? 'kzb_admins' : 'kzb_members';
    const row = await db.prepare(`SELECT password_hash FROM ${table} WHERE id = ?`).bind(id).first();
    if (!row || !await verifyPassword(oldPw, row.password_hash, secret)) return json({ error: '原密码错误' }, 401);
    const hash = await hashPassword(newPw, secret);
    await db.prepare(`UPDATE ${table} SET password_hash = ? WHERE id = ?`).bind(hash, id).run();
    return json({ ok: true });
  }

  // 激活码兑换（会员）
  if (path === '/admin/api/redeem' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const code = String(body.code || '').trim().toUpperCase();
    const id = parseInt(String(a.payload.sub).split(':')[1], 10);
    if (isAdmin) return json({ error: '管理员账号不参与兑换' }, 400);
    const row = await db.prepare('SELECT * FROM kzb_activation_codes WHERE code = ?').bind(code).first();
    if (!row) return json({ error: '激活码不存在' }, 404);
    if (row.status !== 'unused') return json({ error: '激活码已使用' }, 409);
    const member = await db.prepare('SELECT expires_at FROM kzb_members WHERE id = ?').bind(id).first();
    let newExp = new Date();
    if (member.expires_at && new Date(member.expires_at) > newExp) newExp = new Date(member.expires_at);
    newExp.setDate(newExp.getDate() + (row.days || 0));
    const chars = row.chars || row.score || 0;
    const tierLabel = (CODE_TIERS[row.tier] || {}).label || row.tier || '激活码';
    await db.batch([
      db.prepare('UPDATE kzb_activation_codes SET status = ?, used_by = ?, used_at = datetime("now") WHERE id = ?').bind('used', id, row.id),
      db.prepare('UPDATE kzb_members SET score = score + ?, expires_at = ? WHERE id = ?').bind(chars, row.days ? newExp.toISOString() : member.expires_at, id),
      db.prepare('INSERT INTO kzb_score_logs (member_id, delta, memo) VALUES (?, ?, ?)').bind(id, chars, tierLabel + ' 兑换 ' + code),
    ]);
    return json({ ok: true, tier: row.tier, chars, days: row.days, balance: chars });
  }

  // ===== 管理员接口 =====
  if (!isAdmin) return json({ error: '需要管理员权限' }, 403);

  // 会员列表
  if (path === '/admin/api/members' && method === 'GET') {
    const rows = await db.prepare('SELECT id, username, nickname, mobile, status, role, score, expires_at, created_at, last_login_at FROM kzb_members ORDER BY id DESC LIMIT 500').all();
    return json({ ok: true, items: rows.results || [] });
  }

  // 创建会员
  if (path === '/admin/api/members' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const username = String(body.username || '').trim();
    const password = String(body.password || '123456');
    if (!/^[a-zA-Z0-9_-]{3,32}$/.test(username)) return json({ error: '用户名不合法' }, 400);
    const exists = await db.prepare('SELECT id FROM kzb_members WHERE username = ?').bind(username).first();
    if (exists) return json({ error: '用户名已存在' }, 409);
    const hash = await hashPassword(password, secret);
    await db.prepare('INSERT INTO kzb_members (username, password_hash, nickname, mobile, role, score, expires_at) VALUES (?, ?, ?, ?, ?, ?, ?)')
      .bind(username, hash, String(body.nickname || '').slice(0, 50), String(body.mobile || '').slice(0, 20),
            body.role === 'vip' ? 'vip' : 'member', parseInt(body.score) || 0, body.expires_at || null).run();
    return json({ ok: true });
  }

  // 会员详情/更新/删除：/admin/api/members/<id>
  const m = path.match(/^\/admin\/api\/members\/(\d+)$/);
  if (m) {
    const id = parseInt(m[1], 10);
    if (method === 'GET') {
      const row = await db.prepare('SELECT id, username, nickname, mobile, status, role, score, expires_at, created_at, last_login_at FROM kzb_members WHERE id = ?').bind(id).first();
      if (!row) return json({ error: '不存在' }, 404);
      const logs = await db.prepare('SELECT id, delta, memo, created_at FROM kzb_score_logs WHERE member_id = ? ORDER BY id DESC LIMIT 50').bind(id).all();
      return json({ ok: true, member: row, logs: logs.results || [] });
    }
    if (method === 'PATCH') {
      let body;
      try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
      const allowed = ['nickname', 'mobile', 'status', 'role', 'expires_at'];
      const sets = [], vals = [];
      for (const k of allowed) {
        if (k in body) { sets.push(k + ' = ?'); vals.push(String(body[k] || '').slice(0, 50)); }
      }
      if ('score' in body) { sets.push('score = ?'); vals.push(parseInt(body.score) || 0); }
      if (!sets.length) return json({ error: '无更新字段' }, 400);
      vals.push(id);
      await db.prepare('UPDATE kzb_members SET ' + sets.join(', ') + ' WHERE id = ?').bind(...vals).run();
      return json({ ok: true });
    }
    if (method === 'DELETE') {
      await db.batch([
        db.prepare('DELETE FROM kzb_score_logs WHERE member_id = ?').bind(id),
        db.prepare('DELETE FROM kzb_members WHERE id = ?').bind(id),
      ]);
      return json({ ok: true });
    }
  }

  // 调整积分：/admin/api/members/<id>/score
  const s = path.match(/^\/admin\/api\/members\/(\d+)\/score$/);
  if (s && method === 'POST') {
    const id = parseInt(s[1], 10);
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const delta = parseInt(body.delta, 10);
    if (!delta) return json({ error: 'delta 无效' }, 400);
    await db.batch([
      db.prepare('UPDATE kzb_members SET score = score + ? WHERE id = ?').bind(delta, id),
      db.prepare('INSERT INTO kzb_score_logs (member_id, delta, memo) VALUES (?, ?, ?)').bind(id, delta, String(body.memo || '管理员调整').slice(0, 100)),
    ]);
    return json({ ok: true });
  }

  // 兑换码列表/生成（三档：trial≈5分钟 / day≈1天 / month≈1个月语音量）
  if (path === '/admin/api/codes' && method === 'GET') {
    const rows = await db.prepare('SELECT id, code, tier, chars, score, days, status, used_by, used_at, created_at FROM kzb_activation_codes ORDER BY id DESC LIMIT 500').all();
    return json({ ok: true, items: rows.results || [], tiers: CODE_TIERS });
  }
  if (path === '/admin/api/codes' && method === 'POST') {
    let body;
    try { body = await request.json(); } catch { return json({ error: '无效 JSON' }, 400); }
    const tier = String(body.tier || 'trial');
    const preset = CODE_TIERS[tier];
    if (!preset) return json({ error: 'tier 无效（trial/day/month）' }, 400);
    const count = Math.min(200, Math.max(1, parseInt(body.count) || 1));
    // chars/days 可覆盖预设（自定义额度）
    const chars = body.chars != null && parseInt(body.chars) > 0 ? parseInt(body.chars) : preset.chars;
    const days = body.days != null && parseInt(body.days) > 0 ? parseInt(body.days) : preset.days;
    const codes = [];
    const stmts = [];
    for (let i = 0; i < count; i++) {
      const code = genCode();
      codes.push(code);
      stmts.push(db.prepare('INSERT INTO kzb_activation_codes (code, tier, chars, score, days) VALUES (?, ?, ?, ?, ?)').bind(code, tier, chars, chars, days));
    }
    await db.batch(stmts);
    return json({ ok: true, tier, chars, days, codes });
  }

  // 音色库列表（复刻映射核对）
  if (path === '/admin/api/voices' && method === 'GET') {
    const rows = await db.prepare('SELECT id, src_id, name, ali_voice_id, ali_model, dialect, status, is_active, demo_url FROM kzb_voices ORDER BY id').all();
    return json({ ok: true, items: rows.results || [] });
  }

  return json({ error: 'not_found' }, 404);
}

/** 生成默认管理员（首次部署调用一次，密码从 env 传；返回明文密码让用户保存） */
export async function seedAdmin(db, username, password, secret) {
  const exists = await db.prepare('SELECT id FROM kzb_admins WHERE username = ?').bind(username).first();
  if (exists) return { ok: false, message: '管理员已存在' };
  const hash = await hashPassword(password, secret);
  await db.prepare('INSERT INTO kzb_admins (username, password_hash) VALUES (?, ?)').bind(username, hash).run();
  return { ok: true, username, password };
}

export { hashPassword, verifyPassword, signToken, verifyToken };
