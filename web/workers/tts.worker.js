/* 端侧 TTS Worker：kokoro-js + Kokoro-82M，WebGPU/WASM 推理。
   中文音色用 z*/f*/m* 系列；模型首次加载约 80-160MB，缓存后离线可用。 */
'use strict';

var tts = null, libPromise = null;
var LIB_URL = self.LIB_URL || '';

function loadLib() {
  if (tts) return Promise.resolve();
  if (!libPromise) {
    libPromise = import(LIB_URL || 'https://cdn.jsdelivr.net/npm/kokoro-js@1.2.1/+esm');
  }
  return libPromise;
}

self.onmessage = function (e) {
  var msg = e.data || {};
  if (msg.type === 'liburl') { self.LIB_URL = msg.libUrl; return; }
  if (msg.type === 'init') {
    loadLib().then(function (mod) {
      var K = mod.KokoroTTS || mod.default || mod;
      self.postMessage({ type: 'progress', stage: 'loading-model' });
      return K.from_pretrained(msg.model || 'onnx-community/Kokoro-82M-v1.0-ONNX', {
        dtype: msg.dtype || 'q8',
        device: msg.device || 'webgpu',
        progress_callback: function (p) {
          if (p.status === 'progress' && p.progress != null)
            self.postMessage({ type: 'progress', stage: 'download', file: p.file, progress: p.progress });
        }
      });
    }).then(function (engine) {
      tts = engine;
      self.postMessage({ type: 'ready' });
    }).catch(function (err) {
      self.postMessage({ type: 'error', stage: 'init', message: String(err && err.message || err) });
    });
    return;
  }
  if (msg.type === 'speak') {
    if (!tts) { self.postMessage({ type: 'error', stage: 'speak', message: 'TTS 模型未就绪' }); return; }
    try {
      tts.generate(msg.text, { voice: msg.voice || 'af_heart', speed: msg.speed || 1.0 })
        .then(function (audio) {
          // kokoro 的 audio 对象：.audio (Float32Array) + .sampling_rate，或 .toBlob()
          var pcm, sr;
          if (audio && audio.audio) { pcm = audio.audio; sr = audio.sampling_rate || 24000; }
          else if (audio instanceof Float32Array) { pcm = audio; sr = 24000; }
          else { self.postMessage({ type: 'error', stage: 'speak', message: '未知音频格式' }); return; }
          // Float32 [-1,1] -> Int16 PCM
          var out = new Int16Array(pcm.length);
          for (var i = 0; i < pcm.length; i++) {
            var v = Math.max(-1, Math.min(1, pcm[i]));
            out[i] = v < 0 ? v * 0x8000 : v * 0x7fff;
          }
          self.postMessage({ type: 'audio', pcm: out.buffer, sampleRate: sr }, [out.buffer]);
        }).catch(function (err) {
          self.postMessage({ type: 'error', stage: 'speak', message: String(err && err.message || err) });
        });
    } catch (err) {
      self.postMessage({ type: 'error', stage: 'speak', message: String(err && err.message || err) });
    }
  }
};
