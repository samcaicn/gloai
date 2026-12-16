package com.bytedance.android.livesdkapi.lifecycle;

import com.bytedance.android.live.base.IService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ILiveLifecycle extends IService {
    void addInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor);

    void addObserver(ILiveLifecycleObserver iLiveLifecycleObserver);

    void removeInterceptor(ILiveLifecycleInterceptor iLiveLifecycleInterceptor);

    void removeObserver(ILiveLifecycleObserver iLiveLifecycleObserver);
}
