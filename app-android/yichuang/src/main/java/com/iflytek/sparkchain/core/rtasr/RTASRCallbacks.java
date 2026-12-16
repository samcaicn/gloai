package com.iflytek.sparkchain.core.rtasr;

import com.iflytek.sparkchain.core.rtasr.RTASR;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface RTASRCallbacks {
    void onBeginOfSpeech();

    void onEndOfSpeech();

    void onError(RTASR.RtAsrError rtAsrError, Object obj);

    void onResult(RTASR.RtAsrResult rtAsrResult, Object obj);
}
