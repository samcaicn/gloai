package com.iflytek.sparkchain.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface LLMResult extends LLMBaseOutput {
    int getCompletionTokens();

    String getContent();

    String getFunctionCall();

    byte[] getImage();

    int getPromptTokens();

    String getRaw();

    String getRole();

    int getStatus();

    int getTotalTokens();
}
