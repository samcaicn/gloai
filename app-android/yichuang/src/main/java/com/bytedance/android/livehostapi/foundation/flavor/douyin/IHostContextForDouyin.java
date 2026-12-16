package com.bytedance.android.livehostapi.foundation.flavor.douyin;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.a.a;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostContext;
import com.bytedance.android.livehostapi.foundation.depend.LocationResult;
import com.ss.android.ugc.effectmanager.e;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostContextForDouyin extends IService, IBaseHostContext {
    int appIcon();

    int appId();

    String appName();

    Context context();

    Locale currentLocale();

    String getChannel();

    <T> T getClientABTestValue(a<T> aVar, boolean z);

    LocationResult getCurrentLocation();

    e getEffectManager();

    String getNearbyCityCode();

    String getPackageName();

    String getServerDeviceId();

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    boolean hasLocation();

    boolean isBoe();

    boolean isLocalTest();

    @Deprecated
    boolean isNeedProtectUnderage();

    int liveId();

    void refreshClientABTestValues();
}
