package com.bytedance.android.live.base.api.callback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public interface CommonCallbackWrapper<T, D> {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.live.base.api.callback.CommonCallback";

    void onFail(D d);

    void onSuccess(T t);
}
