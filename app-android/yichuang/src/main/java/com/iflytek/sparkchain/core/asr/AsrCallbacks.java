package com.iflytek.sparkchain.core.asr;

import com.iflytek.sparkchain.core.asr.ASR;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface AsrCallbacks {
    void onBeginOfSpeech();

    void onEndOfSpeech();

    void onError(ASR.ASRError aSRError, Object obj);

    void onRecordVolume(double d, int i);

    void onResult(ASR.ASRResult aSRResult, Object obj);
}
