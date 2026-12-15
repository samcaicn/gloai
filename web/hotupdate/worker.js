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
