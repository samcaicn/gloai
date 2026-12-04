// Pages Functions catch-all：转交给 worker.js 的 export default。
// Pages 域名 *.pages.dev 在大陆可达（workers.dev 被污染）。
import worker from '../worker.js';

export async function onRequest(context) {
  return worker.fetch(context.request, context.env, context.ctx);
}
