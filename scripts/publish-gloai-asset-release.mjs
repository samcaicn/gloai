#!/usr/bin/env node
/**
 * 一次性发布脚本：把本地构建的 CEOBuddy/SAG-Wiki Windows 安装包 + 现算 latest.yml
 * 作为 asset-only Release 发到 samcaicn/gloai（热更新 Worker 的 Release-only 数据源）。
 *
 * 用法：
 *   GITHUB_TOKEN=<token> node publish-gloai-asset-release.mjs <version> <exePath> [ymlPath]
 *
 * 硬规矩：仅经 API 创建 Release（不挂源码包）、target 指向空树分支 tmp-empty。
 */
import { readFileSync } from 'node:fs';
import { basename } from 'node:path';

const API = 'https://api.github.com';
const OWNER = 'samcaicn';
const REPO = 'gloai';
const TARGET = 'tmp-empty';

const version = process.argv[2];
const exePath = process.argv[3];
const ymlPath = process.argv[4] ?? null;
if (!version || !exePath) {
  console.error('usage: node publish-gloai-asset-release.mjs <version> <exePath> [ymlPath]');
  process.exit(2);
}
const token = process.env.GITHUB_TOKEN;
if (!token) {
  console.error('[FAIL] 缺少 GITHUB_TOKEN');
  process.exit(2);
}

async function gh(method, path, body, headers = {}, base = API) {
  const res = await fetch(base + path, {
    method,
    headers: {
      Authorization: `Bearer ${token}`,
      Accept: 'application/vnd.github+json',
      'User-Agent': 'ceobuddy-gloai-publish',
      ...headers,
    },
    body: body ?? undefined,
  });
  const text = await res.text();
  let data = null;
  try { data = JSON.parse(text); } catch { data = text; }
  if (!res.ok) throw new Error(`${method} ${path} -> ${res.status}: ${text.slice(0, 400)}`);
  return data;
}

const tag = `v${version}`;

// 1) 已有同 tag Release 则复用，否则新建（API 创建不挂源码包）
let release = null;
try {
  release = await gh('GET', `/repos/${OWNER}/${REPO}/releases/tags/${tag}`);
  console.log(`[INFO] 复用已有 Release ${tag} (#${release.id})`);
} catch {
  release = null;
}
if (!release) {
  release = await gh('POST', `/repos/${OWNER}/${REPO}/releases`, JSON.stringify({
    tag_name: tag,
    target_commitish: TARGET,
    name: `CEOBuddy ${version} (Windows)`,
    body: `CEOBuddy 桌面端 ${version} Windows 安装包与热更新清单（asset-only）。`,
    draft: false,
    prerelease: false,
    generate_release_notes: false,
  }), { 'Content-Type': 'application/json' });
  console.log(`[OK] 创建 Release ${tag} #${release.id} -> ${release.html_url}`);
}

// 2) 上传 assets（同名已存在则跳过/覆盖为报错提示）
for (const file of [exePath, ymlPath].filter(Boolean)) {
  const name = basename(file);
  const exists = release.assets?.some((a) => a.name === name);
  if (exists) {
    console.log(`[SKIP] asset 已存在: ${name}`);
    continue;
  }
  const bytes = readFileSync(file);
  const up = await gh(
    'POST',
    `/repos/${OWNER}/${REPO}/releases/${release.id}/assets?name=${encodeURIComponent(name)}`,
    bytes,
    { 'Content-Type': 'application/octet-stream', 'Content-Length': String(bytes.length) },
    'https://uploads.github.com'
  );
  console.log(`[OK] 上传 ${name} (${up.size} bytes) -> ${up.browser_download_url}`);
}
console.log('[DONE]');
