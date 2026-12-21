/* 端侧数据存储：IndexedDB 为主，localStorage 兜底。无 PC 后端。 */
(function (global) {
  'use strict';
  var DB_NAME = 'tuptup_mobile', DB_VER = 1, STORE = 'kv';
  var _db = null;

  function openDB() {
    return new Promise(function (resolve, reject) {
      if (_db) return resolve(_db);
      if (!window.indexedDB) return reject(new Error('IndexedDB 不可用'));
      var req = indexedDB.open(DB_NAME, DB_VER);
      req.onupgradeneeded = function () {
        if (!req.result.objectStoreNames.contains(STORE)) req.result.createObjectStore(STORE);
      };
      req.onsuccess = function () { _db = req.result; resolve(_db); };
      req.onerror = function () { reject(req.error); };
    });
  }
  function idbGet(key) {
    return openDB().then(function (db) {
      return new Promise(function (resolve, reject) {
        var tx = db.transaction(STORE, 'readonly');
        var r = tx.objectStore(STORE).get(key);
        r.onsuccess = function () { resolve(r.result); };
        r.onerror = function () { reject(r.error); };
      });
    });
  }
  function idbSet(key, val) {
    return openDB().then(function (db) {
      return new Promise(function (resolve, reject) {
        var tx = db.transaction(STORE, 'readwrite');
        tx.objectStore(STORE).put(val, key);
        tx.oncomplete = function () { resolve(val); };
        tx.onerror = function () { reject(tx.error); };
      });
    });
  }
  function idbDel(key) {
    return openDB().then(function (db) {
      return new Promise(function (resolve) {
        var tx = db.transaction(STORE, 'readwrite');
        tx.objectStore(STORE).delete(key);
        tx.oncomplete = function () { resolve(true); };
        tx.onerror = function () { resolve(false); };
      });
    });
  }

  var DEMO = {
    shop: { name: '老王水果店', location: '杭州西湖文化广场',
            features: '产地直供，现切现卖，二十年老店', city: '杭州', lat: null, lon: null },
    products: [
      { id: 'demo_grape', name: '阳光玫瑰葡萄', points: ['甜度高，脆嫩多汁', '当天现摘现发', '无籽免吐皮'] },
      { id: 'demo_box', name: '现切鲜果盒', points: ['当日现切，六种搭配', '不添加防腐剂'] }
    ],
    tts: { voice: 'zh_female', speed: 1.0, engine: 'native' },  // native | kokoro
    // 文本话术生成：默认直连 worker AI（OpenAI 兼容，服务端持有密钥，可零配置使用；仍可改为自建网关）
    api: { baseUrl: 'https://kuai-zhibo.pages.dev/v1', apiKey: 'worker-ai', model: 'qwen-plus', temperature: 0.8 },
    // Jev 决策模型：端侧 WebGPU（OpenJev/Verdict 151M），失败自动规则降级
    jev: { enabled: true, model: 'heman10x/rlcd-modernbert-151m' },
    voices: [],   // 录制的专属音色: [{id,name,style,createdAt}]
    booted: false
  };

  function readAll() {
    return idbGet('state').then(function (s) {
      if (!s) { var fresh = JSON.parse(JSON.stringify(DEMO)); return idbSet('state', fresh); }
      // 新字段补齐
      Object.keys(DEMO).forEach(function (k) { if (s[k] === undefined) s[k] = JSON.parse(JSON.stringify(DEMO[k])); });
      // api 子字段：缺失或空则填默认（老用户升级后也能直连 worker AI）
      if (!s.api) s.api = {};
      Object.keys(DEMO.api).forEach(function (k) {
        if (s.api[k] === undefined || s.api[k] === '') s.api[k] = DEMO.api[k];
      });
      return s;
    }).catch(function () {
      // localStorage 兜底
      var raw = localStorage.getItem('tuptup_state');
      return raw ? JSON.parse(raw) : JSON.parse(JSON.stringify(DEMO));
    });
  }
  function writeAll(s) {
    localStorage.setItem('tuptup_state', JSON.stringify(s));   // 同步镜像，防 IndexedDB 不可用
    return idbSet('state', s).catch(function () {});
  }

  var Store = {
    DEMO: DEMO,
    get: function () { return readAll(); },
    update: function (fn) {
      return readAll().then(function (s) { var out = fn(s) || s; return writeAll(out).then(function () { return out; }); });
    },
    reset: function () { return writeAll(JSON.parse(JSON.stringify(DEMO))); },
    saveBlob: function (id, blob) { return idbSet('audio_' + id, blob); },
    getBlob: function (id) { return idbGet('audio_' + id); },
    delBlob: function (id) { return idbDel('audio_' + id); }
  };
  global.Store = Store;
})(window);
