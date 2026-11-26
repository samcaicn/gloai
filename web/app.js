/* tuptup 端侧话术助手 —— 纯前端，零 PC 后端。
   架构：Jev 端侧决策（手机GPU，从候选话术策略秒选）→ 文本 API 生成话术 → 端侧 TTS 播讲。 */
(function () {
  'use strict';
  var state = null, ctx = null, lines = [], currentVoice = '', audioBlobUrl = null;
  var jev = new JevEngine(), llm = new LLMClient(), tts = new TTSEngine(), playingIdx = -1;
  var lastDecision = null;

  function $(id) { return document.getElementById(id); }
  function toast(msg) {
    var t = $('toast'); t.textContent = msg; t.classList.add('show');
    clearTimeout(t._t); t._t = setTimeout(function () { t.classList.remove('show'); }, 2800);
  }
  function esc(s) { return String(s == null ? '' : s).replace(/[&<>"]/g, function (c) {
    return { '&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;' }[c]; }); }
  function maskKey(k) { return k ? k.slice(0,4) + '****' + k.slice(-4) : ''; }

  document.querySelectorAll('.tab').forEach(function (tab) {
    tab.addEventListener('click', function () {
      document.querySelectorAll('.tab').forEach(function (t) { t.classList.remove('active'); });
      document.querySelectorAll('.page').forEach(function (p) { p.classList.remove('active'); });
      tab.classList.add('active'); $('page-' + tab.dataset.page).classList.add('active');
      window.scrollTo(0, 0);
    });
  });

  function setStatus(text, cls) {
    $('statusText').textContent = text;
    $('statusDot').className = 'dot ' + (cls || '');
  }
  function refreshEngineInfo() {
    var gpu = !!(navigator.gpu);
    var apiOk = !!(state.api.baseUrl && state.api.apiKey && state.api.model);
    var jevMode = jev.ready ? 'GPU决策' : '规则决策';
    var tengine = (tts.engine === 'kokoro' && tts.kokoroReady) ? 'Kokoro' : '系统语音';
    setStatus(jevMode + ' · ' + tengine, jev.ready ? 'ok' : '');
    $('engineInfo').textContent = 'WebGPU：' + (gpu ? '可用' : '不可用') +
      ' ｜ Jev决策：' + (jev.ready ? '端侧模型(' + (lastDecision ? lastDecision.latencyMs + 'ms' : '就绪') + ')' : '规则降级' +
      (jev.lastError ? '(' + jev.lastError.slice(0,40) + ')' : '')) +
      ' ｜ 文本API：' + (apiOk ? state.api.model : '未配置→模板') + ' ｜ 播讲：' + tengine;
  }

  async function init() {
    state = await Store.get();
    await tts.initNative();
    currentVoice = state.tts.voice || '';
    renderShop(); renderProducts(); renderVoices(); fillSettings();
    if (state.jev.enabled) {
      setStatus('加载端侧决策模型…', '');
      jev.onEvent = function (m) {
        if (m.type === 'progress' && m.stage === 'download') setStatus('下载决策模型 ' + Math.round((m.progress||0)*100) + '%','');
      };
      jev.init({ model: state.jev.model }).then(function (ok) {
        refreshEngineInfo();
        if (ok) toast('端侧 Jev 决策模型已就绪');
      });
    }
    ContextEngine.build(state.shop).then(function (c) { ctx = c; }).catch(function () {});
    refreshEngineInfo();
  }

  // ---- 店铺 ----
  function renderShop() {
    var s = state.shop;
    $('shopName').value = s.name || ''; $('shopLocation').value = s.location || '';
    $('shopFeatures').value = s.features || ''; $('shopCity').value = s.city || '';
    $('shopLat').value = s.lat || ''; $('shopLon').value = s.lon || '';
  }
  $('btnSaveShop').onclick = async function () {
    var s = state.shop;
    s.name = $('shopName').value.trim(); s.location = $('shopLocation').value.trim();
    s.features = $('shopFeatures').value.trim(); s.city = $('shopCity').value.trim();
    s.lat = $('shopLat').value.trim() || null; s.lon = $('shopLon').value.trim() || null;
    await Store.update(function (d) { d.shop = s; return d; });
    ctx = null; ContextEngine.build(s).then(function (c) { ctx = c; }).catch(function () {});
    toast('店铺信息已保存到本机');
  };

  // ---- 产品 ----
  function renderProducts() {
    var list = state.products || [], box = $('prodList');
    $('prodCount').textContent = '共 ' + list.length + ' 个';
    if (!list.length) { box.innerHTML = '<div class="empty">还没有产品，先添加一个吧</div>'; return; }
    box.innerHTML = list.map(function (p) {
      return '<div class="product"><div><div class="name">' + esc(p.name) + '</div>' +
        '<div class="pts">' + esc((p.points||[]).join(' · ')) + '</div></div>' +
        '<button class="btn sm ghost danger" data-del="' + esc(p.id) + '">删除</button></div>';
    }).join('');
    box.querySelectorAll('[data-del]').forEach(function (b) {
      b.onclick = async function () {
        var id = b.getAttribute('data-del');
        await Store.update(function (d) { d.products = d.products.filter(function (x) { return x.id !== id; }); return d; });
        state = await Store.get(); renderProducts(); toast('已删除');
      };
    });
  }
  $('btnAddProd').onclick = async function () {
    var name = $('prodName').value.trim();
    if (!name) { toast('请填产品名称'); return; }
    var pts = $('prodPoints').value.split('\n').map(function (x) { return x.trim(); }).filter(Boolean).slice(0,12);
    await Store.update(function (d) {
      d.products.push({ id: 'p_' + Date.now().toString(36), name: name, points: pts }); return d;
    });
    $('prodName').value = ''; $('prodPoints').value = '';
    state = await Store.get(); renderProducts(); toast('产品已添加');
  };

  // ---- 话术生成：Jev 决策 → API 生成 ----
  $('btnGen').onclick = async function () {
    var btn = $('btnGen');
    btn.disabled = true; btn.innerHTML = '<span class="spin"></span> 生成中';
    try {
      setStatus('获取实时上下文…', '');
      ctx = await ContextEngine.build(state.shop);
      renderCtx(ctx);

      // 1) Jev 决策：从候选策略里秒选
      setStatus('Jev 决策中…', '');
      lastDecision = await jev.decide(ctx, $('scene').value.trim() || '日常迎客');
      var strategy = jev.strategyById(lastDecision.selected);
      $('decisionInfo').textContent = 'Jev 决策：' + strategy.name +
        '（置信度 ' + Math.round(lastDecision.confidence * 100) + '%' +
        '，' + (lastDecision.mode === 'webgpu' ? '端侧GPU ' + lastDecision.latencyMs + 'ms' : '规则降级') + '）';
      $('decisionCard').style.display = 'block';

      // 2) 文本 API 生成（按策略）
      setStatus((state.api.baseUrl ? 'API 生成话术…' : '本地模板生成…'), '');
      var result = await llm.generate(state.api, ctx, state.products, strategy,
                                      $('scene').value.trim() || '日常迎客',
                                      parseInt($('count').value, 10) || 4);
      lines = result.lines || [];
      if (!lines.length) { toast('未生成话术'); return; }
      $('linesCard').style.display = 'block';
      renderLines();
      toast(result.mode === 'api' ? 'API 话术已生成（' + strategy.name + '）' : (result.note || '模板话术'));
      refreshEngineInfo();
    } catch (e) {
      toast('生成失败：' + e.message);
    } finally {
      btn.disabled = false; btn.textContent = '生成话术';
    }
  };

  function renderCtx(c) {
    $('ctxCard').style.display = 'block'; $('ctxChips').innerHTML = '';
    [['时间', (c.time.datetime||'') + ' ' + (c.time.weekday||'')],
     ['天气', c.weather.summary || '不可用'],
     ['热点', (c.hotspots.items||[]).slice(0,2).map(function (x) { return x.platform+'：'+x.title; }).join('；') || '不可用']
    ].forEach(function (kv) {
      var el = document.createElement('span'); el.className = 'chip';
      el.innerHTML = '<b>' + esc(kv[0]) + '</b> ' + esc(String(kv[1]).slice(0, 56));
      $('ctxChips').appendChild(el);
    });
  }

  function renderLines() {
    $('lines').innerHTML = lines.map(function (text, i) {
      return '<div class="line" data-i="' + i + '"><span class="idx">' + (i+1) + '</span>' +
        '<span class="txt">' + esc(text) + '</span><span class="acts">' +
        '<button class="btn sm ghost" data-play="' + i + '">▶</button>' +
        '<button class="btn sm ghost" data-copy="' + i + '">复制</button></span></div>';
    }).join('');
    $('lines').querySelectorAll('[data-play]').forEach(function (b) {
      b.onclick = function () { playLine(parseInt(b.getAttribute('data-play'), 10)); };
    });
    $('lines').querySelectorAll('[data-copy]').forEach(function (b) {
      b.onclick = function () {
        var i = parseInt(b.getAttribute('data-copy'), 10);
        if (navigator.clipboard) navigator.clipboard.writeText(lines[i]).then(function(){toast('已复制');});
        else toast('当前环境不支持复制');
      };
    });
  }

  function markPlaying(i) {
    document.querySelectorAll('.line').forEach(function (el) { el.classList.remove('playing'); });
    if (i >= 0) { var row = document.querySelector('.line[data-i="' + i + '"]'); if (row) row.classList.add('playing'); }
    playingIdx = i;
  }
  async function playLine(i) {
    tts.stop(); markPlaying(i);
    var style = currentVoice.indexOf('voice:') === 0 ? (state.voices.filter(function (v) { return v.id === currentVoice.slice(6); })[0] || {}).style : null;
    try {
      var blob = await tts.speak(lines[i], currentVoice, state.tts.speed || 1, style);
      if (blob) {
        if (audioBlobUrl) URL.revokeObjectURL(audioBlobUrl);
        audioBlobUrl = URL.createObjectURL(blob);
        var a = new Audio(audioBlobUrl);
        a.onended = function () { markPlaying(-1); };
        await a.play();
      } else {
        var ms = Math.max(1500, lines[i].length * 220 / (state.tts.speed || 1));
        setTimeout(function () { if (playingIdx === i) markPlaying(-1); }, ms);
      }
    } catch (e) { toast('播讲失败：' + e.message); markPlaying(-1); }
  }
  $('btnPlayAll').onclick = async function () {
    if (!lines.length) { toast('请先生成话术'); return; }
    for (var i = 0; i < lines.length; i++) {
      await playLine(i);
      await new Promise(function (r) { setTimeout(r, 400); });
      while (playingIdx === i) await new Promise(function (r) { setTimeout(r, 200); });
    }
  };
  $('btnStop').onclick = function () { tts.stop(); markPlaying(-1); toast('已停止'); };

  // ---- 音色 ----
  function renderVoices() {
    var list = tts.allVoices();
    (state.voices || []).forEach(function (v) {
      list.push({ id: 'voice:' + v.id, name: v.name, source: 'cloned' });
    });
    if (!currentVoice && list.length) currentVoice = list[0].id;
    $('voiceGrid').innerHTML = list.map(function (v) {
      return '<div class="voice' + (v.id === currentVoice ? ' sel' : '') + '" data-v="' + esc(v.id) + '">' +
        '<div class="vn">' + esc(v.name) + '</div><div class="vs">' +
        (v.source === 'preset' ? '预设' : v.source === 'cloned' ? '专属' : '系统') + '</div>' +
        (v.source === 'cloned' ? '<span class="badge">专属</span>' : '') + '</div>';
    }).join('');
    $('voiceGrid').querySelectorAll('[data-v]').forEach(function (el) {
      el.onclick = async function () {
        currentVoice = el.getAttribute('data-v');
        await Store.update(function (d) { d.tts.voice = currentVoice; return d; });
        state = await Store.get(); renderVoices(); toast('已选择音色');
      };
    });
  }

  // ---- 录音克隆（端侧）----
  var recorder = null, chunks = [], recBlob = null, timer = null, t0 = 0;
  $('btnRec').onclick = async function () {
    if (recorder) { recorder.stop(); return; }
    if (!navigator.mediaDevices || !window.MediaRecorder) { toast('浏览器不支持录音'); return; }
    try {
      var stream = await navigator.mediaDevices.getUserMedia({ audio: true });
      chunks = [];
      recorder = new MediaRecorder(stream);
      recorder.ondataavailable = function (e) { if (e.data.size) chunks.push(e.data); };
      recorder.onstop = function () {
        stream.getTracks().forEach(function (t) { t.stop(); });
        clearInterval(timer); $('btnRec').textContent = '开始录音'; $('recTimer').textContent = '';
        if (chunks.length) {
          recBlob = new Blob(chunks, { type: recorder.mimeType || 'audio/webm' });
          $('btnUploadClone').disabled = false;
          $('recHint').textContent = '录音完成 ' + Math.round(recBlob.size/1024) + 'KB';
        }
        recorder = null;
      };
      recorder.start(); $('btnRec').textContent = '停止录音'; t0 = Date.now();
      timer = setInterval(function () { $('recTimer').textContent = ((Date.now()-t0)/1000).toFixed(1) + 's'; }, 100);
      setTimeout(function () { if (recorder) recorder.stop(); }, 30000);
    } catch (e) { toast('无法访问麦克风：' + e.message); }
  };
  $('btnUploadClone').onclick = async function () {
    if (!recBlob) { toast('请先录音'); return; }
    if (!$('consent').checked) { toast('请先确认声音授权'); return; }
    try {
      var arr = await recBlob.arrayBuffer();
      var actx = new (window.AudioContext || window.webkitAudioContext)();
      var buf = await actx.decodeAudioData(arr);
      var style = tts.analyzeVoice(buf);
      var id = 'v_' + Date.now().toString(36);
      var name = $('cloneName').value.trim() || '我的声音';
      await Store.update(function (d) {
        d.voices.push({ id: id, name: name, style: style, createdAt: Date.now() }); return d;
      });
      await Store.saveBlob(id, recBlob);
      state = await Store.get();
      recBlob = null; $('btnUploadClone').disabled = true; $('recHint').textContent = '';
      $('cloneName').value = '';
      currentVoice = 'voice:' + id;
      renderVoices();
      toast('专属音色已创建（端侧特征复现）');
    } catch (e) { toast('创建失败：' + e.message); }
  };

  // ---- 设置 ----
  function fillSettings() {
    $('apiBase').value = state.api.baseUrl || '';
    $('apiKey').value = ''; $('apiKey').placeholder = state.api.apiKey ? ('已配置 ' + maskKey(state.api.apiKey) + '，留空不修改') : '填写 API Key';
    $('apiModel').value = state.api.model || 'qwen-flash';
    $('apiTemp').value = state.api.temperature || 0.8;
    $('ttsSpeed').value = state.tts.speed || 1.0;
    $('voiceEngine').value = state.tts.engine || 'native';
    $('jevEnabled').checked = state.jev.enabled !== false;
  }
  $('btnSaveAPI').onclick = async function () {
    await Store.update(function (d) {
      d.api.baseUrl = $('apiBase').value.trim().replace(/\/+$/, '');
      d.api.model = $('apiModel').value.trim();
      d.api.temperature = parseFloat($('apiTemp').value) || 0.8;
      var k = $('apiKey').value.trim(); if (k) d.api.apiKey = k;
      return d;
    });
    state = await Store.get(); $('apiKey').value = ''; fillSettings();
    toast('文本 API 设置已保存到本机'); refreshEngineInfo();
  };
  $('btnTestAPI').onclick = async function () {
    var cfg = { baseUrl: $('apiBase').value.trim().replace(/\/+$/,''), model: $('apiModel').value.trim(),
                apiKey: $('apiKey').value.trim() || state.api.apiKey };
    if (!cfg.baseUrl || !cfg.model || !cfg.apiKey) { toast('请先填全 base_url / model / key'); return; }
    toast('测试 API 连接中…');
    var r = await llm.generate(cfg, { time:{}, weather:{}, hotspots:{}, shop:{} }, [], null, '测试', 2);
    toast(r.mode === 'api' ? 'API 连接成功' : ('API 测试失败：' + (r.note||'').slice(0,60)));
  };
  $('btnSaveTTSSpeed').onclick = async function () {
    var sp = parseFloat($('ttsSpeed').value) || 1.0;
    await Store.update(function (d) { d.tts.speed = sp; return d; });
    state = await Store.get(); toast('语速已保存');
  };
  $('btnSaveVoiceEngine').onclick = async function () {
    var eng = $('voiceEngine').value;
    await Store.update(function (d) { d.tts.engine = eng; return d; });
    state = await Store.get(); tts.engine = eng;
    if (eng === 'kokoro' && !tts.kokoroReady) {
      toast('加载 Kokoro 高质量音色（首次约150MB）');
      tts.onEvent = function (m) { if (m.type==='progress' && m.stage==='download') setStatus('下载音色 '+Math.round((m.progress||0)*100)+'%',''); };
      try { await tts.initKokoro(); toast('Kokoro 已就绪'); renderVoices(); }
      catch (e) { toast('Kokoro 加载失败，用系统语音：'+e.message); }
    }
    refreshEngineInfo();
  };
  $('btnSaveJev').onclick = async function () {
    var en = $('jevEnabled').checked;
    await Store.update(function (d) { d.jev.enabled = en; return d; });
    state = await Store.get();
    if (en && !jev.ready) { toast('加载端侧 Jev 决策模型（约60MB）'); jev.init({ model: state.jev.model }).then(refreshEngineInfo); }
    else refreshEngineInfo();
    toast('Jev 设置已保存');
  };
  $('btnReset').onclick = async function () {
    if (!confirm('确定清空本机所有店铺/产品/音色数据？')) return;
    await Store.reset(); state = await Store.get();
    renderShop(); renderProducts(); renderVoices(); fillSettings(); toast('已恢复演示数据');
  };

  init();
})();
