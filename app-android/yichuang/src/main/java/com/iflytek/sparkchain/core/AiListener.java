package com.iflytek.sparkchain.core;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface AiListener {
    void onError(int i, int i2, String str, Object obj);

    void onEvent(int i, int i2, List<AiResponse> list, Object obj);

    void onResult(int i, List<AiResponse> list, Object obj);
}
