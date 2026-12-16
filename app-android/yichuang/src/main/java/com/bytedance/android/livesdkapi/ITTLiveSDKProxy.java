package com.bytedance.android.livesdkapi;

import com.bytedance.android.livesdkapi.service.ILiveService;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface ITTLiveSDKProxy {
    ILiveService getLiveService();

    <T> T getService(Class<T> cls);
}
