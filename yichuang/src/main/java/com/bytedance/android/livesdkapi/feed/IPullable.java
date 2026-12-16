package com.bytedance.android.livesdkapi.feed;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IPullable<T> {

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IPullCallback<T> {
        void onError(Throwable th);

        void onSuccess(T t);
    }

    void pullToRefresh(IPullCallback<T> iPullCallback);
}
