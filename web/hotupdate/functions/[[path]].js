// Pages Functions catch-all：只接管 API 路由，静态页面回退给 Pages 自动服务。
// Pages 域名 *.pages.dev 在大陆可达（workers.dev 被污染）。
import worker from '../worker.js';

export async function onRequest(context) {
  const path = new URL(context.request.url).pathname;
  const isApi =
    path === '/health' ||
    path === '/model-manifest.json' ||
    path === '/update' ||
    path === '/update/download' ||
    path.startsWith('/api/') ||
    path.startsWith('/admin/api/') ||
    path.startsWith('/v1/') ||
    path.startsWith('/voice-icons/');
  if (!isApi) return context.next(); // 静态首页 /cases /download /admin 等走 public/ 静态文件
  return worker.fetch(context.request, context.env, context.ctx);
}
