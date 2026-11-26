/* 端侧上下文：时间(本地) + 天气(Open-Meteo, CORS *) + 热点(多源, Capacitor Http 绕过 CORS)。
   全部在手机浏览器内完成，无 PC 后端。任一源失败都降级，不阻断话术生成。 */
(function (global) {
  'use strict';

  var WEEK = ['星期日','星期一','星期二','星期三','星期四','星期五','星期六'];
  var WMO = {0:'晴',1:'大部晴朗',2:'多云',3:'阴',45:'雾',48:'雾凇',51:'小毛毛雨',53:'毛毛雨',
    55:'大毛毛雨',61:'小雨',63:'中雨',65:'大雨',71:'小雪',73:'中雪',75:'大雪',77:'雪粒',
    80:'阵雨',81:'强阵雨',82:'暴雨',85:'阵雪',86:'强阵雪',95:'雷阵雨',96:'雷阵雨伴冰雹',99:'强雷阵雨伴冰雹'};

  // Capacitor 原生 HTTP 插件（绕过 CORS）；Web 环境回退 fetch
  async function httpGet(url, opts) {
    opts = opts || {};
    try {
      if (global.Capacitor && global.Capacitor.isNativePlatform && global.Capacitor.isNativePlatform()) {
        var res = await global.CapacitorHttp.get({ url: url, headers: opts.headers || {}, timeout: 8000 });
        return typeof res.data === 'string' ? JSON.parse(res.data) : res.data;
      }
    } catch (e) { /* 原生失败回退 fetch */ }
    var r = await fetch(url, { headers: opts.headers || {}, signal: opts.signal });
    var ct = r.headers.get('content-type') || '';
    return ct.indexOf('json') >= 0 ? r.json() : r.text();
  }

  // ---- 时间 ----
  function timeCtx() {
    var d = new Date(), h = d.getHours(), p;
    if (h < 9) p = '清晨'; else if (h < 12) p = '上午'; else if (h < 14) p = '中午';
    else if (h < 18) p = '下午'; else if (h < 22) p = '晚上'; else p = '深夜';
    var pad = function (n) { return n < 10 ? '0' + n : '' + n; };
    return {
      datetime: d.getFullYear() + '-' + pad(d.getMonth()+1) + '-' + pad(d.getDate()) + ' ' + pad(h) + ':' + pad(d.getMinutes()),
      weekday: WEEK[d.getDay()], period: p, isWeekend: d.getDay() === 0 || d.getDay() === 6,
      month: d.getMonth() + 1
    };
  }

  // ---- 天气 ----
  function weatherCtx(shop) {
    var city = (shop.city || shop.location || '').trim();
    var lat = shop.lat, lon = shop.lon;
    function fetchWeather(la, lo) {
      var url = 'https://api.open-meteo.com/v1/forecast?latitude=' + la + '&longitude=' + lo +
        '&current=temperature_2m,relative_humidity_2m,weather_code,wind_speed_10m' +
        '&daily=temperature_2m_max,temperature_2m_min,precipitation_probability_max' +
        '&timezone=auto&forecast_days=1';
      return httpGet(url).then(function (d) {
        var cur = d.current || {}, daily = d.daily || {};
        var desc = WMO[cur.weather_code] || '天气多变';
        var parts = [], t = cur.temperature_2m;
        var hi = (daily.temperature_2m_max || [])[0], lo = (daily.temperature_2m_min || [])[0];
        var rain = (daily.precipitation_probability_max || [])[0];
        if (t != null) parts.push('当前' + Math.round(t) + '度');
        if (lo != null && hi != null) parts.push('今天' + Math.round(lo) + '到' + Math.round(hi) + '度');
        parts.push(desc);
        if (rain != null && rain >= 40) parts.push('降水概率' + Math.round(rain) + '%');
        return { ok: true, city: city, summary: parts.join('，'), description: desc,
                 temperature: t, high: hi, low: lo, rain: rain };
      });
    }
    function geocode(name) {
      return httpGet('https://geocoding-api.open-meteo.com/v1/search?name=' +
        encodeURIComponent(name) + '&count=1&language=zh&format=json').then(function (d) {
        var r = (d.results || [])[0];
        return r ? { lat: r.latitude, lon: r.longitude } : null;
      });
    }
    if ((lat == null || lon == null) && city) {
      return geocode(city).then(function (g) {
        return g ? fetchWeather(g.lat, g.lon) : { ok:false, reason:'未找到城市', summary:'' };
      }).catch(function (e) { return { ok:false, reason:String(e.message||e).slice(0,80), summary:'' }; });
    }
    if (lat != null && lon != null) {
      return fetchWeather(lat, lon).catch(function (e) { return { ok:false, reason:String(e.message||e).slice(0,80), summary:'' }; });
    }
    return Promise.resolve({ ok:false, reason:'未设置城市/经纬度', summary:'' });
  }

  // ---- 热点（多源，尽力而为）----
  var HOT_SOURCES = [
    { name:'百度', url:'https://top.baidu.com/board?tab=realtime', type:'baidu' },
    { name:'抖音', url:'https://www.iesdouyin.com/web/api/v2/hotsearch/billboard/word/', type:'douyin' },
    { name:'微博', url:'https://weibo.com/ajax/side/hotSearch', type:'weibo' },
    // 支持 CORS 的聚合源作为补充
    { name:'聚合', url:'https://api-hot.imsyy.top/weibo', type:'agg' }
  ];
  function parseHot(text, type) {
    var out = [], i;
    if (type === 'baidu') {
      var re = /"word":"(.*?)"/g, m;
      while ((m = re.exec(text)) && out.length < 8) {
        var raw = m[1];
        var title = raw.indexOf('\\u') >= 0 ? raw.replace(/\\u([0-9a-fA-F]{4})/g, function (_,c) { return String.fromCharCode(parseInt(c,16)); }) : raw;
        if (title && out.indexOf(title) < 0) out.push(title);
      }
    } else if (type === 'douyin') {
      try { var d = JSON.parse(text); (d.word_list || []).slice(0,8).forEach(function (w) { out.push(w.word); }); } catch (e) {}
    } else if (type === 'weibo') {
      try { var d = JSON.parse(text); ((d.data||{}).realtime || []).slice(0,8).forEach(function (w) { out.push(w.word); }); } catch (e) {}
    } else if (type === 'agg') {
      try { var d = JSON.parse(text); var arr = d.data || d.list || []; arr.slice(0,8).forEach(function (w) { out.push(w.title || w.name || w.word); }); } catch (e) {}
    }
    return out.filter(Boolean);
  }
  function hotspotsCtx(limit) {
    limit = limit || 3;
    var tasks = HOT_SOURCES.map(function (s) {
      return httpGet(s.url, { timeout: 6000 }).then(function (r) {
        return { name: s.name, items: parseHot(typeof r === 'string' ? r : JSON.stringify(r), s.type) };
      }).catch(function () { return { name: s.name, items: [] }; });
    });
    return Promise.all(tasks).then(function (results) {
      var picked = [], seen = {};
      for (var round = 0; round < 2; round++) {
        for (var i = 0; i < results.length && picked.length < limit; i++) {
          var t = results[i].items[round];
          if (t && !seen[t]) { seen[t] = 1; picked.push({ platform: results[i].name, title: t }); }
        }
      }
      return { ok: picked.length > 0, items: picked,
               summary: picked.map(function (x) { return x.platform + '热搜：' + x.title; }).join('；'),
               sources: results.map(function (r) { return r.name + ':' + r.items.length; }) };
    });
  }

  function build(shop) {
    return Promise.all([ weatherCtx(shop), hotspotsCtx(3) ]).then(function (r) {
      return { time: timeCtx(), shop: { name: shop.name||'', location: shop.location||'', features: shop.features||'', city: shop.city||'' },
               weather: r[0], hotspots: r[1], builtAt: Date.now() };
    });
  }

  global.ContextEngine = { build: build, timeCtx: timeCtx, weatherCtx: weatherCtx, hotspotsCtx: hotspotsCtx };
})(window);
