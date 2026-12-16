package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.m.d;
import com.bytedance.android.live.m.e;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.LocationResult;
import com.bytedance.android.livehostapi.wrap.AbsHostContext;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class LiveHostContext extends AbsHostContext {
    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public Locale currentLocale() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public LocationResult getCurrentLocation() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getHostEffectAccessKey() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getNearbyCityCode() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean hasLocation() {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostContext, com.bytedance.android.livehostapi.foundation.IHostContext
    public int hostAppId() {
        return 0;
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public boolean isNeedProtectUnderage() {
        return false;
    }

    public LiveHostContext() {
        e.a((Class<IService>) IHostContext.class, (IService) ZeusTransformUtils.preCheckCast(d.a(this, IHostContext.class), IService.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.livehostapi.wrap.AbsHostContext, com.bytedance.android.livehostapi.foundation.IHostContext
    public String getServerDeviceId() {
        return DeviceRegisterManager.getDeviceId();
    }

    @Override // com.bytedance.android.livehostapi.foundation.IHostContext
    public String getPlayActivityName() {
        return DefaultLivePlayerActivity.class.getName();
    }
}
