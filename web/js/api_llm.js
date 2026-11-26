/* 文本话术生成：调用 OpenAI 兼容 API（浏览器直连，可配置 base_url/key/model）。
   Jev 决策先选出策略，本模块按策略生成话术文本 —— 快慢分工。 */
(function (global) {
  'use strict';

  var SYSTEM = '你是门店主播，正在给顾客做口头介绍。规则：纯口语接地气，每句不超过45字，' +
    '自然融入时间/天气/热点但不硬凑，遵守选定策略，不编造价格功效，不用绝对化用语。' +
    '只输出JSON：{"lines":["...","..."]}，不要多余文字。';

  function buildPrompt(ctx, products, strategy, scene, count) {
    var t = ctx.time || {}, w = ctx.weather || {}, h = ctx.hotspots || {}, s = ctx.shop || {};
    var prod = (products || []).slice(0, 6).map(function (p) {
      return '- ' + p.name + '：' + ((p.points || []).join('；') || '无要点');
    }).join('\n') || '（未添加产品，围绕店铺特色泛介绍）';
    return '【选定话术策略】' + (strategy ? (strategy.name + '：' + strategy.description) : '热情迎客') + '\n' +
      '现在时间：' + (t.datetime||'') + ' ' + (t.weekday||'') + ' ' + (t.period||'') + '\n' +
      '店铺名称：' + (s.name||'未填写') + '\n店铺地点：' + (s.location||'未填写') + '\n' +
      '店铺特色：' + (s.features||'未填写') + '\n天气：' + (w.summary||'暂不可用') + '\n' +
      '热点：' + (h.summary||'暂不可用') + '\n目标场景：' + (scene||'日常迎客') + '\n产品清单：\n' + prod +
      '\n\n按选定策略生成 ' + count + ' 句连贯口播话术，输出JSON {"lines":[...]}';
  }

  function templateLines(ctx, products, strategy, scene) {
    var t = ctx.time||{}, w = ctx.weather||{}, h = ctx.hotspots||{}, s = ctx.shop||{};
    var name = s.name || '咱们店', lines = [], sid = strategy && strategy.id;
    if (sid === 'weather' && w.summary) lines.push((t.period||'今天') + '好，' + w.summary + '，' + name + '给您备好了应季好货');
    else if (sid === 'hotspot' && h.items && h.items.length) lines.push('最近' + h.items[0].platform + '上都在说' + h.items[0].title + '，咱们' + name + '也有新鲜事');
    else if (sid === 'promo') lines.push((t.period||'今天') + '好，' + name + '今天有特别优惠，进来看看准没错');
    else if (sid === 'weekend') lines.push('周末好呀，来' + name + '逛逛，轻松挑点喜欢的');
    else lines.push((t.period||'今天') + '好，欢迎来到' + name + (w.summary ? '，' + w.summary : '') + '，进来看看有什么喜欢的');
    (products || []).slice(0, 2).forEach(function (p) {
      var pts = (p.points || []).join('，');
      lines.push(p.name + (pts ? '，' + pts : '，是我们家的招牌'));
    });
    lines.push('喜欢哪样跟我说一声，我帮您介绍');
    return lines.map(function (x) { return x.replace(/\s+/g, '').slice(0, 60); }).slice(0, 6);
  }

  function extractLines(text) {
    text = (text || '').trim();
    var f = text.match(/```(?:json)?\s*(\{[\s\S]*?\})\s*```/);
    if (f) text = f[1];
    try {
      var o = JSON.parse(text);
      if (o && Array.isArray(o.lines)) return o.lines.map(function (x) { return String(x).trim(); }).filter(Boolean).slice(0,6);
    } catch (e) {}
    return text.split('\n').map(function (l) {
      return l.replace(/^\s*[\d.、\-*]+\s*/, '').replace(/^["'"]|["'"]$/g, '').trim();
    }).filter(function (l) { return l.length > 3; }).slice(0, 6).map(function (l) { return l.slice(0, 60); });
  }

  function LLMClient() {}

  LLMClient.prototype.generate = function (cfg, ctx, products, strategy, scene, count) {
    count = count || 4;
    var base = (cfg.baseUrl || '').trim().replace(/\/+$/, '');
    var key = (cfg.apiKey || '').trim(), model = (cfg.model || '').trim();
    if (!base || !key || !model) {
      return Promise.resolve({ ok: true, mode: 'template',
        lines: templateLines(ctx, products, strategy, scene),
        note: '未配置 API（base_url/key/model），使用本地模板话术' });
    }
    var url = base + '/chat/completions';
    var body = {
      model: model,
      messages: [ { role: 'system', content: SYSTEM },
                  { role: 'user', content: buildPrompt(ctx, products, strategy, scene, count) } ],
      temperature: cfg.temperature != null ? cfg.temperature : 0.8,
      stream: false
    };
    return fetch(url, { method: 'POST',
      headers: { 'Content-Type': 'application/json', 'Authorization': 'Bearer ' + key },
      body: JSON.stringify(body)
    }).then(function (r) {
      if (!r.ok) return r.text().then(function (t) { throw new Error('API HTTP ' + r.status + ': ' + t.slice(0,120)); });
      return r.json();
    }).then(function (d) {
      var text = d.choices && d.choices[0] && d.choices[0].message && d.choices[0].message.content || '';
      var lines = extractLines(text);
      if (!lines.length) throw new Error('API 未返回可解析话术');
      return { ok: true, mode: 'api', lines: lines, model: model };
    }).catch(function (e) {
      return { ok: true, mode: 'template', lines: templateLines(ctx, products, strategy, scene),
               note: 'API 调用失败，降级模板：' + String(e.message||e).slice(0,120) };
    });
  };
  global.LLMClient = LLMClient;
})(window);
