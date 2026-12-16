package com.iflytek.sparkchain.core;

import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface AiResponseListener {
    void onError(String str, int i, int i2, String str2, Object obj);

    void onEvent(String str, int i, int i2, List<AiResponse> list, Object obj);

    void onResult(String str, int i, List<AiResponse> list, Object obj);
}
