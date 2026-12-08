// Cloudflare Pages 备份入口：与 Worker 共用同一套 TTS/克隆/鉴权逻辑
import { handleFetch } from '../../src/index'

export const onRequest = async (context: any) => handleFetch(context.request, context.env as any)
