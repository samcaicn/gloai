/* Service Worker：静态资源缓存优先，API/模型 请求走网络（模型由浏览器 Cache API 缓存）*/
var CACHE = 'kuaizhibo-mobile-v4';
var ASSETS = ['./', './index.html', './style.css', './app.js', './manifest.json', './icon.svg',
  './js/store.js', './js/context.js', './js/jev.js', './js/api_llm.js', './js/tts.js',
  './workers/jev.worker.js', './workers/tts.worker.js'];

self.addEventListener('install', function (e) {
  self.skipWaiting();
  e.waitUntil(caches.open(CACHE).then(function (c) { return c.addAll(ASSETS); }).catch(function () {}));
});
self.addEventListener('activate', function (e) {
  e.waitUntil(caches.keys().then(function (keys) {
    return Promise.all(keys.filter(function (k) { return k !== CACHE; })
      .map(function (k) { return caches.delete(k); }));
  }));
  self.clients.claim();
});
self.addEventListener('fetch', function (e) {
  var url = new URL(e.request.url);
  // API / 模型下载 / 外部数据：不缓存
  if (url.pathname.indexOf('/api/') >= 0 || /huggingface|jsdelivr|open-meteo|iesdouyin|weibo|baidu|imsyy/i.test(url.host)) return;
  e.respondWith(
    caches.match(e.request).then(function (hit) {
      return hit || fetch(e.request).then(function (res) {
        if (res && res.status === 200) {
          var copy = res.clone();
          caches.open(CACHE).then(function (c) { c.put(e.request, copy); });
        }
        return res;
      });
    })
  );
});
