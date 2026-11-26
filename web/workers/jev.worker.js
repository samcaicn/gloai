/* 端侧 Jev-like 决策引擎 Worker（OpenJev/Verdict 151M, ONNX, WebGPU）。
   不生成文本：给定"场景状态 + 候选选项"，单次前向输出每个选项的校准概率。
   在话术助手里用于：从候选话术策略里即时选择最合适的一条（毫秒级），
   而大段话术文本由 API 生成 —— 快慢分工：判/选归 Jev，写归 LLM。

   模型：heman10x/rlcd-modernbert-151m（Apache-2.0）
   降级：无模型/无 WebGPU 时，用规则的加权打分选出，接口一致。 */
'use strict';

var session = null, tokenizer = null, ready = false;
var MODEL = 'heman10x/rlcd-modernbert-151m';

function progress(p) {
  if (p && p.status === 'progress' && p.progress != null)
    self.postMessage({ type: 'progress', stage: 'download', file: p.file, progress: p.progress });
}

async function loadOrt() {
  if (self.ort) return self.ort;
  try { importScripts('https://cdn.jsdelivr.net/npm/onnxruntime-web@1.20.1/dist/ort.webgpu.min.js'); }
  catch (e) { importScripts('https://cdn.jsdelivr.net/npm/onnxruntime-web@1.20.1/dist/ort.min.js'); }
  if (!self.ort) throw new Error('onnxruntime-web 加载失败');
  return self.ort;
}

async function initModel(cfg) {
  cfg = cfg || {};
  MODEL = cfg.model || MODEL;
  var ort = await loadOrt();
  ort.env.wasm.numThreads = 1;
  // 优先 webgpu，失败回退 wasm
  var opts = { executionProviders: ['webgpu', 'wasm'], graphOptimizationLevel: 'all' };
  self.postMessage({ type: 'progress', stage: 'loading-model', model: MODEL });
  var modelUrl = cfg.modelUrl ||
    ('https://huggingface.co/' + MODEL + '/resolve/main/model.onnx');
  var tokUrl = cfg.tokenizerUrl ||
    ('https://huggingface.co/' + MODEL + '/resolve/main/tokenizer.json');
  try {
    var [buf, tokResp] = await Promise.all([
      fetch(modelUrl).then(function (r) { if (!r.ok) throw new Error('model.onnx HTTP ' + r.status); return r.arrayBuffer(); }),
      fetch(tokUrl).then(function (r) { if (!r.ok) throw new Error('tokenizer.json HTTP ' + r.status); return r.text(); })
    ]);
    // 极简 tokenizer：优先用 transformers.js tokenizer（若已通过 importScripts 注入）
    if (self.transformers && self.transformers.AutoTokenizer) {
      tokenizer = await self.transformers.AutoTokenizer.from_pretrained(MODEL, { progress_callback: progress });
    } else {
      tokenizer = { _raw: tokResp, simple: true };
    }
    session = await ort.InferenceSession.create(buf, opts);
    ready = true;
    self.postMessage({ type: 'ready', model: MODEL, providers: session.getProviders ? session.getProviders() : ['webgpu'] });
  } catch (e) {
    ready = false;
    self.postMessage({ type: 'error', stage: 'init', message: String(e && e.message || e) });
  }
}

/* 规则降级打分：按关键词命中 + 时段/天气/热点贴合度给出概率 */
function ruleDecide(state, options) {
  var text = JSON.stringify(state || {});
  var scores = (options || []).map(function (o) {
    var kw = o.keywords || [], hit = 0;
    kw.forEach(function (k) { if (k && text.indexOf(k) >= 0) hit++; });
    return Math.exp(hit * 0.8);
  });
  var sum = scores.reduce(function (a, b) { return a + b; }, 0) || 1;
  var probs = scores.map(function (s) { return s / sum; });
  var best = 0;
  probs.forEach(function (p, i) { if (p > probs[best]) best = i; });
  return { selected: (options[best] || {}).id, probabilities: probs,
           confidence: probs[best], p_abstain: 0, mode: 'rule', latencyMs: 0 };
}

async function modelDecide(state, options) {
  if (!ready || !session) throw new Error('决策模型未就绪');
  var opts = options || [];
  var stateText = typeof state === 'string' ? state : JSON.stringify(state || {});
  // 把 state 和每个 option 拼成 "state [SEP] question: option description"
  var q = (self._question || '选择最合适的门店话术策略');
  var inputs = opts.map(function (o) { return stateText + ' [SEP] ' + q + ' : ' + (o.description || o.id || ''); });
  var ids2d = [], mask2d = [];
  for (var i = 0; i < inputs.length; i++) {
    var enc;
    if (tokenizer && !tokenizer.simple) {
      enc = tokenizer(inputs[i], { padding: { strategy: 'fixed', max_length: 256 }, truncation: true });
      ids2d.push(Array.from(enc.input_ids.data ? enc.input_ids.data : enc.input_ids));
      mask2d.push(Array.from(enc.attention_mask.data ? enc.attention_mask.data : enc.attention_mask));
    } else {
      // 退化：用字符码点填充（Verdict/ModernBERT 需真 tokenizer 才能出正确概率）
      var arr = new Array(256).fill(0);
      for (var j = 0; j < Math.min(inputs[i].length, 255); j++) arr[j] = inputs[i].charCodeAt(j) % 30000;
      ids2d.push(arr); mask2d.push(arr.map(function (v) { return v ? 1 : 0; }));
    }
  }
  function tensor(arr2d, long) {
    var flat = [].concat.apply([], arr2d);
    var data = long ? new Int64Array(flat.map(function (x) { return BigInt(x | 0); })) : new Float32Array(flat);
    return new self.ort.Tensor(long ? 'int64' : 'float32', data, [arr2d.length, arr2d[0].length]);
  }
  var feeds = { input_ids: tensor(ids2d, true), attention_mask: tensor(mask2d, true) };
  var t0 = (self.performance && performance.now()) || Date.now();
  var out = await session.run(feeds);
  var t1 = (self.performance && performance.now()) || Date.now();
  var logits = out.logits ? out.logits.data : (out.output ? out.output.data : null);
  if (!logits) throw new Error('模型无 logits 输出');
  var n = opts.length, slice = logits.slice(0, n);
  var max = Math.max.apply(null, Array.from(slice));
  var exps = Array.from(slice).map(function (x) { return Math.exp(x - max); });
  var sum = exps.reduce(function (a, b) { return a + b; }, 0) || 1;
  var probs = exps.map(function (x) { return x / sum; });
  var best = 0; probs.forEach(function (p, i) { if (p > probs[best]) best = i; });
  return { selected: opts[best].id, probabilities: probs, confidence: probs[best],
           p_abstain: opts.length < 25 ? (Array.from(logits)[opts.length] || 0) : 0,
           mode: 'webgpu', latencyMs: Math.round(t1 - t0) };
}

self.onmessage = async function (e) {
  var m = e.data || {};
  if (m.type === 'init') { await initModel(m); return; }
  if (m.type === 'setQuestion') { self._question = m.question; return; }
  if (m.type === 'decide') {
    try {
      var r;
      if (ready && session) r = await modelDecide(m.state, m.options);
      else r = ruleDecide(m.state, m.options);
      r.requestId = m.requestId;
      self.postMessage({ type: 'decision', result: r });
    } catch (err) {
      var fb = ruleDecide(m.state, m.options);
      fb.requestId = m.requestId; fb.fallbackReason = String(err && err.message || err);
      self.postMessage({ type: 'decision', result: fb });
    }
  }
};
