/* 端侧 TTS：浏览器原生 speechSynthesis（零下载，中文好）兜底；
   kokoro-js WebGPU 作为高质量升级（Worker 隔离）；录音克隆=提取音色特征+参数复现。 */
(function (global) {
  'use strict';

  function nativeVoices() {
    if (!('speechSynthesis' in global)) return [];
    var all = speechSynthesis.getVoices() || [];
    var zh = all.filter(function (v) { return /zh|cmn|Chinese/i.test(v.lang + ' ' + v.name); });
    var list = (zh.length ? zh : all).slice(0, 12).map(function (v, i) {
      return { id: 'native:' + i, name: v.name, lang: v.lang, source: 'native', ref: v };
    });
    return list;
  }

  function pcmToWav(int16, sr) {
    var buf = new ArrayBuffer(44 + int16.byteLength), v = new DataView(buf);
    function s(o, str) { for (var i=0;i<str.length;i++) v.setUint8(o+i, str.charCodeAt(i)); }
    s(0,'RIFF'); v.setUint32(4, 36+int16.byteLength, true); s(8,'WAVE'); s(12,'fmt ');
    v.setUint32(16,16,true); v.setUint16(20,1,true); v.setUint16(22,1,true);
    v.setUint32(24,sr,true); v.setUint32(28,sr*2,true); v.setUint16(32,2,true); v.setUint16(34,16,true);
    s(36,'data'); v.setUint32(40,int16.byteLength,true);
    new Int16Array(buf, 44).set(new Int16Array(int16));
    return new Blob([buf], { type: 'audio/wav' });
  }

  var KOKORO_VOICES = [
    { id:'zf_xiaobei', name:'晓北（女·标准）' }, { id:'zf_xiaoni', name:'晓妮（女·甜美）' },
    { id:'zf_xiaoxiao', name:'晓晓（女·温柔）' }, { id:'zf_xiaoyi', name:'晓伊（女·活泼）' },
    { id:'zm_yunjian', name:'云健（男·沉稳）' }, { id:'zm_yunxi', name:'云希（男·磁性）' },
    { id:'zm_yunyang', name:'云扬（男·清朗）' }
  ];

  function TTSEngine() {
    this.worker = null; this.kokoroReady = false; this.nativeReady = false;
    this.pending = {}; this.engine = 'native';
  }
  TTSEngine.prototype.initNative = function () {
    var self = this;
    if (!('speechSynthesis' in global)) return Promise.resolve(false);
    // 某些浏览器 voices 是异步加载
    return new Promise(function (resolve) {
      speechSynthesis.getVoices();
      if (speechSynthesis.getVoices().length) { self.nativeReady = true; return resolve(true); }
      speechSynthesis.onvoiceschanged = function () { self.nativeReady = true; resolve(true); };
      setTimeout(function () { resolve(self.nativeReady); }, 2000);
    });
  };
  TTSEngine.prototype.initKokoro = function (cfg) {
    cfg = cfg || {};
    var self = this;
    if (!this.worker) {
      this.worker = new Worker('workers/tts.worker.js');
      if (cfg.libUrl) this.worker.postMessage({ type:'liburl', libUrl: cfg.libUrl });
      this.worker.onmessage = function (e) {
        var m = e.data || {};
        if (m.type === 'ready') self.kokoroReady = true;
        if (m.type === 'audio' && self.pending.speak) {
          var p = self.pending.speak; self.pending.speak = null;
          p.resolve(pcmToWav(new Int16Array(m.pcm), m.sampleRate));
        }
        if (m.type === 'error' && self.pending.speak) {
          var q = self.pending.speak; self.pending.speak = null; q.reject(new Error(m.message));
        }
        if (self.onEvent) self.onEvent(m);
      };
    }
    this.worker.postMessage({ type:'init', model: cfg.model || 'onnx-community/Kokoro-82M-v1.0-ONNX',
                              dtype: cfg.dtype || 'q8', device: cfg.device || 'webgpu' });
    return new Promise(function (resolve) {
      var t = setInterval(function () { if (self.kokoroReady) { clearInterval(t); resolve(true); } }, 300);
      setTimeout(function () { clearInterval(t); resolve(self.kokoroReady); }, 180000);
    });
  };
  TTSEngine.prototype.speak = function (text, voiceId, speed, style) {
    speed = speed || 1.0;
    if (this.engine === 'kokoro' && this.kokoroReady && this.worker && (voiceId||'').indexOf('native:') !== 0) {
      var self = this;
      return new Promise(function (resolve, reject) {
        var to = setTimeout(function () { if (self.pending.speak) { self.pending.speak=null; reject(new Error('合成超时')); } }, 60000);
        self.pending.speak = { resolve: function (b) { clearTimeout(to); resolve(b); },
                               reject: function (e) { clearTimeout(to); reject(e); } };
        self.worker.postMessage({ type:'speak', text: text, voice: voiceId || 'zf_xiaoxia', speed: speed });
      });
    }
    // 原生播讲（返回 null，直接发声）
    this.speakNative(text, voiceId, speed, style);
    return Promise.resolve(null);
  };
  TTSEngine.prototype.speakNative = function (text, voiceId, speed, style) {
    if (!('speechSynthesis' in global)) return;
    speechSynthesis.cancel();
    var u = new SpeechSynthesisUtterance(text);
    var voices = nativeVoices();
    if (voiceId && voiceId.indexOf('native:') === 0) {
      var idx = parseInt(voiceId.split(':')[1], 10);
      if (voices[idx] && voices[idx].ref) u.voice = voices[idx].ref;
    } else if (voices.length && voices[0].ref) {
      u.voice = voices[0].ref;
    }
    u.lang = (u.voice && u.voice.lang) || 'zh-CN';
    u.rate = Math.max(0.5, Math.min(2.0, speed * ((style && style.rate) || 1)));
    u.pitch = (style && style.pitch) || 1;      // 专属音色：录音提取的音高特征
    u.volume = (style && style.volume) || 1;
    speechSynthesis.speak(u);
    return u;
  };
  TTSEngine.prototype.stop = function () {
    if ('speechSynthesis' in global) speechSynthesis.cancel();
  };
  TTSEngine.prototype.allVoices = function () {
    var list = [];
    if (this.engine === 'kokoro' && this.kokoroReady) list = list.concat(KOKORO_VOICES);
    return list.concat(nativeVoices());
  };

  // 端侧音色特征：从录音提取音高(RMS过零率近似)、响度、节奏
  TTSEngine.prototype.analyzeVoice = function (audioBuffer) {
    var ch = audioBuffer.getChannelData(0), n = ch.length;
    var zcr = 0, rms = 0, step = Math.max(1, Math.floor(n / 20000));
    var count = 0;
    for (var i = 1; i < n; i += step) {
      if ((ch[i-1] < 0) !== (ch[i] < 0)) zcr++;
      rms += ch[i]*ch[i]; count++;
    }
    zcr = zcr / Math.max(1, count);
    rms = Math.sqrt(rms / Math.max(1, count));
    // 过零率→基频近似→speechSynthesis pitch 映射（女声 zcr 高）
    var pitch = Math.max(0.6, Math.min(1.8, 0.7 + zcr * 18));
    var volume = Math.max(0.6, Math.min(1.4, 0.8 + rms * 3));
    return { pitch: +pitch.toFixed(2), volume: +volume.toFixed(2), rate: 1.0,
             zcr: +zcr.toFixed(4), rms: +rms.toFixed(4),
             note: '端侧提取的音高/响度特征，用原生引擎复现（非神经网络声音克隆）' };
  };
  TTSEngine.prototype.KOKORO_VOICES = KOKORO_VOICES;
  global.TTSEngine = TTSEngine;
})(window);
