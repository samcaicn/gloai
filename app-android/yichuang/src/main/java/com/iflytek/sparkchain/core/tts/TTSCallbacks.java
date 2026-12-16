package com.iflytek.sparkchain.core.tts;

import com.iflytek.sparkchain.core.tts.TTS;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface TTSCallbacks {
    void onError(TTS.TTSError tTSError, Object obj);

    void onEvent(TTS.TTSEvent tTSEvent, Object obj);

    void onResult(TTS.TTSResult tTSResult, Object obj);
}
