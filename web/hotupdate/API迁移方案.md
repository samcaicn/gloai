# 业务 API 收敛到 pages.dev 方案

> 目标：soundlive 所有云端 API 走 `kuaizhibo-update.pages.dev`，不使用任何 `lvmuzhibo.top` 域名。
> 现状：pages.dev Worker 只有热更新 + 模型清单；业务 API 在 `zhiboapp` Worker（`zhibo.lvmuzhibo.top`）。
> 决策：把 zhiboapp 的业务路由整体搬进 pages.dev Worker，凭据迁为 Pages secrets。

## 一、当前链路

| 能力 | 现在 | 上游 | 凭据 |
|---|---|---|---|
| 热更新 | `kuaizhibo-update.pages.dev` | GitHub artifact | GITHUB_TOKEN |
| 模型清单 | 同上 | GitHub Release | GITHUB_TOKEN |
| TTS 合成 | `zhibo.lvmuzhibo.top/api/tts` | `voice.cn-beijing.volces.com`（火山 doubao-seed-tts-3.0） | DOUBAO_API_KEY |
| 声音复刻 | `zhibo.lvmuzhibo.top/api/tts/clone` | `openspeech.bytedance.com` | DOUBAO_API_KEY |
| 话术/AI 回复 | `zhibo.lvmuzhibo.top/api/script` | `aiapi.lvmuzhibo.top/v1/chat/completions` | AI_API_KEY |
| 场景资源 | `zhibo.lvmuzhibo.top/scene/*` | R2 bucket | R2 binding |

**关键结论**：豆包 TTS 是 `zhiboapp` Worker **直接代理**火山官方接口，不经过 aiapi 站点；只有"话术/AI 回复"才走 aiapi。

## 二、目标链路（全 pages.dev）

```
App (soundlive)
   │
   └── kuaizhibo-update.pages.dev
         ├── /api/update-android*     热更新（已有）
         ├── /model-manifest.json     模型清单（已有）
         ├── /api/tts                 → 火山 voice.cn-beijing.volces.com
         ├── /api/tts/clone           → 火山 openspeech.bytedance.com
         ├── /api/script              → LLM 网关（见下方"待确认"）
         └── /scene/*                 → R2 / 静态资源
```

所有 Key 只存 Pages secrets，客户端零密钥。

## 三、需要迁移的代码

`worker-zhiboapp/src/index.ts` 里这些函数/常量整体搬到 `web/hotupdate/worker.js`：

1. `doTts()` — TTS 合成（流式 SSE 转音频）
2. `doClone()` — 声音复刻
3. `doScript()` — 话术生成 / AI 回复
4. `auth()` — SSO JWT 鉴权（`createRemoteJWKSet` + jose 库）
5. `serveScene()` — 场景资源
6. 常量：`V3_BASE`、`VOICE_CLONE`、`ALLOWED_VOICES`、`INSTRUCTIONS`、音色白名单

**依赖注意**：zhiboapp 用了 `jose`（JWT 验签），pages.dev Worker 需要在 package.json 加依赖，或直接改成 Pages Functions 的 ESM import。

## 四、需要配置的 Pages secrets

在 `kuaizhibo-update` Pages 项目执行：

```bash
wrangler pages secret put DOUBAO_API_KEY --project-name kuaizhibo-update
wrangler pages secret put AI_API_KEY      --project-name kuaizhibo-update
wrangler pages secret put SSO_ISSUER      --project-name kuaizhibo-update
wrangler pages secret put SSO_JWKS        --project-name kuaizhibo-update
wrangler pages secret put SSO_AUDIENCE    --project-name kuaizhibo-update
```

R2 binding 需在 `wrangler.pages.toml` 里加 `[[r2_buckets]]`。

## 五、待确认的关键点

1. **话术网关不能用 lvmuzhibo.top**：`/api/script` 的上游 `aiapi.lvmuzhibo.top` 需要替换。可选：
   - 直接在 pages.dev Worker 里调 LLM 厂商官方 API（Key 存 Pages secret）
   - 用其他已在用的 OpenAI 兼容网关（给我地址）
2. **SSO 鉴权**：soundlive 是独立包名/签名，用户体系是否与LvMuZhibo共用？若不共用，`auth()` 的 SSO 配置要换，或改成 soundlive 自己的 token。
3. **原厂业务 API（zxlive.tianln.top）怎么办**：账号/积分/克隆数据都在原厂。是继续用原厂，还是也迁到 pages.dev 自建后端？这是工作量最大的部分。

## 六、App 端改动

迁移完成后，App 里的域名常量统一改为 `https://kuaizhibo-update.pages.dev`：
- 主业务 baseUrl（4 处）：`smali_classes2/H2/X.smali`、`network/f.1.smali`、`network/model/NetworkSegment.smali`（2 处）
- 热更新已是 pages.dev（已修复）
- 若新增 TTS/话术调用，走同域 `/api/tts`、`/api/script`
