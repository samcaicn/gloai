/* 快直播 APK 热更新代理（独立 Pages Worker，照搬 WeAuto 的 updateProxy 模式）。
 *
 * 服务端只做两件事：用只读 GITHUB_TOKEN 查 samcaicn/gloai 的 speech-apk-* artifact；
 * 把 zip 流式回包给客户端（大陆设备直连 GitHub/Azure 困难）。token 只在服务端，
 * 客户端零密钥；版本口径 = artifact 名尾号 = CI 注入的 versionCode（100+run_number）。
 *
 * 端点：
 *   GET /health                    健康检查
 *   GET /api/update-android        最新构建元信息（version_code/size/artifact）
 *   GET /api/update-android/download  最新 artifact zip 流式回包
 */
'use strict';

const ARTIFACT_PREFIX = 'speech-apk-';
const OWNER = 'samcaicn';
const REPO = 'gloai';
const UA = 'Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 Mobile Safari/537.36';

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

async function handle(request, env) {
  const path = new URL(request.url).pathname.replace(/\/+$/, '') || '/';

  if (path === '/health') {
    return json({
      ok: true,
      service: 'kuaizhibo-update-proxy',
      github_token: !!(env.GITHUB_TOKEN || '').trim(),
      repo: `${OWNER}/${REPO}`,
      prefix: ARTIFACT_PREFIX,
    });
  }

  if (path === '/api/update-android') {
    try {
      const target = await latestArtifact(env);
      const versionCode = versionOf(target.name);
      if (!versionCode) return json({ ok: false, error: 'bad_version_name' }, 500);
      return json({
        ok: true,
        version_code: versionCode,
        version: target.updated_at,
        artifact: target.name,
        artifact_id: target.id,
        size_in_bytes: target.size_in_bytes,
        download_proxy: new URL(request.url).origin + '/api/update-android/download',
      });
    } catch (e) {
      return json({ ok: false, error: e.message || String(e) }, e.code || 502);
    }
  }

  if (path === '/api/update-android/download') {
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

  return json({ ok: false, error: 'not_found' }, 404);
}

export default { fetch: handle };
