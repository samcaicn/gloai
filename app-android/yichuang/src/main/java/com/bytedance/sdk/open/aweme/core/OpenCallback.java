package com.bytedance.sdk.open.aweme.core;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface OpenCallback<T> {
    void onFail(int i, String str);

    void onSuccess(T t);
}
