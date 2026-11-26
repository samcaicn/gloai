/* Jev 决策层（端侧）：从候选话术策略里快速选一条。
   模型就绪走 WebGPU OpenJev/Verdict；否则规则打分降级，接口一致。 */
(function (global) {
  'use strict';

  // 候选话术策略集：Jev 在这些封闭选项里做 choice 决策
  var STRATEGIES = [
    { id: 'greet',      name: '热情迎客',   description: '热情打招呼，邀请顾客进店看看',
      keywords: ['日常迎客', '早上', '上午', '进店'] },
    { id: 'weather',    name: '天气关怀',   description: '结合天气变化关心顾客，顺势引出产品',
      keywords: ['冷', '热', '下雨', '雨', '晴', '降温', '天气'] },
    { id: 'hotspot',    name: '热点借势',   description: '结合当下热点话题打开话匣子',
      keywords: ['热搜', '热点', '新闻', '抖音', '微博', '百度'] },
    { id: 'promo',      name: '促销推荐',   description: '强调优惠和限时活动，促成购买',
      keywords: ['促销', '优惠', '折扣', '周末', '活动', '特价'] },
    { id: 'product',    name: '产品聚焦',   description: '重点介绍主打产品的卖点和要点',
      keywords: ['新品', '招牌', '推荐', '产品介绍', '要点'] },
    { id: 'weekend',    name: '周末闲聊',   description: '周末轻松聊天式开场，拉近距离',
      keywords: ['周末', '星期六', '星期日', '休息'] }
  ];

  function JevEngine() {
    this.worker = null; this.ready = false; this.mode = 'rule';
    this.pending = {}; this.seq = 0;
  }
  JevEngine.prototype.init = function (cfg) {
    cfg = cfg || {};
    var self = this;
    if (!this.worker) {
      this.worker = new Worker('workers/jev.worker.js');
      this.worker.onmessage = function (e) {
        var m = e.data || {};
        if (m.type === 'ready') { self.ready = true; self.mode = 'webgpu'; }
        if (m.type === 'error') { self.ready = false; self.mode = 'rule'; self.lastError = m.message; }
        if (m.type === 'decision' && self.pending[m.requestId]) {
          var p = self.pending[m.requestId]; delete self.pending[m.requestId];
          p(m.result);
        }
        if (self.onEvent) self.onEvent(m);
      };
    }
    this.worker.postMessage({ type: 'init', model: cfg.model || 'heman10x/rlcd-modernbert-151m',
                              modelUrl: cfg.modelUrl, tokenizerUrl: cfg.tokenizerUrl });
    return new Promise(function (resolve) {
      var t = setInterval(function () { if (self.ready || self.lastError) { clearInterval(t); resolve(self.ready); } }, 300);
      setTimeout(function () { clearInterval(t); resolve(self.ready); }, 120000);
    });
  };
  JevEngine.prototype.decide = function (state, scene) {
    var self = this;
    var question = '根据场景选择最合适的门店话术策略';
    var stateObj = Object.assign({}, state, { scene: scene || '日常迎客' });
    var id = ++this.seq;
    return new Promise(function (resolve) {
      var timeout = setTimeout(function () {
        if (self.pending[id]) { delete self.pending[id]; resolve(self._rule(stateObj)); }
      }, 8000);
      self.pending[id] = function (r) { clearTimeout(timeout); resolve(r); };
      if (self.worker) {
        self.worker.postMessage({ type: 'setQuestion', question: question });
        self.worker.postMessage({ type: 'decide', requestId: id, state: stateObj, options: STRATEGIES });
      } else {
        clearTimeout(timeout); delete self.pending[id]; resolve(self._rule(stateObj));
      }
    });
  };
  JevEngine.prototype._rule = function (state) {
    var text = JSON.stringify(state || {}), scores = STRATEGIES.map(function (o) {
      var hit = (o.keywords || []).filter(function (k) { return k && text.indexOf(k) >= 0; }).length;
      return Math.exp(hit * 0.8);
    });
    var sum = scores.reduce(function (a,b) { return a+b; }, 0) || 1, best = 0;
    var probs = scores.map(function (s) { return s/sum; });
    probs.forEach(function (p,i) { if (p > probs[best]) best = i; });
    return { selected: STRATEGIES[best].id, probabilities: probs, confidence: probs[best], mode: 'rule' };
  };
  JevEngine.prototype.strategyById = function (id) {
    return STRATEGIES.filter(function (s) { return s.id === id; })[0] || STRATEGIES[0];
  };
  JevEngine.prototype.STRATEGIES = STRATEGIES;
  global.JevEngine = JevEngine;
})(window);
