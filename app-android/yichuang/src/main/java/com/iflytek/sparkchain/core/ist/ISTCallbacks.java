package com.iflytek.sparkchain.core.ist;

import com.iflytek.sparkchain.core.ist.IST;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface ISTCallbacks {
    void onError(IST.ISTError iSTError, Object obj);

    void onProcess(String str, Object obj);

    void onResult(IST.ISTResult iSTResult, Object obj);
}
