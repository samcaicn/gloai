package com.bytedance.android.livesdk;

import com.bytedance.android.livesdkapi.ITTLiveSDKProxy;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* compiled from: TTInnerLiveSDKProxy.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class p implements ITTLiveSDKProxy {
    public ILiveService getLiveService() {
        return TTLiveSDKContext.getLiveService();
    }

    public <T> T getService(Class<T> cls) {
        return (T) TTLiveSDKContext.getService(cls);
    }
}
