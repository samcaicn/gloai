package com.bytedance.android.livesdkapi.service;

import kotlin.Metadata;

/* compiled from: ILiveCallback.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0004\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0015\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00028\u0000H&¢\u0006\u0002\u0010\t¨\u0006\n"}, d2 = {"Lcom/bytedance/android/livesdkapi/service/ILiveCallback;", "T", "", "onFailed", "", "throwable", "", "onSuccess", "data", "(Ljava/lang/Object;)V", "liveplugin-api_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveCallback<T> {
    void onFailed(Throwable throwable);

    void onSuccess(T data);
}
