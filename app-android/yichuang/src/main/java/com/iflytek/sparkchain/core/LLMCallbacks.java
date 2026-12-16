package com.iflytek.sparkchain.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface LLMCallbacks {
    void onLLMError(LLMError lLMError, Object obj);

    void onLLMEvent(LLMEvent lLMEvent, Object obj);

    void onLLMResult(LLMResult lLMResult, Object obj);
}
