package com.android.ttcjpaysdk.base.network;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface ICJPayNetWorkCallback<T> {
    void onFailure(String str, String str2);

    void onSuccess(T t);
}
