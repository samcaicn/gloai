package com.bytedance.android.livehostapi.foundation.flavor.xt;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.a.a;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostContext;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostContextForXT extends IService, IBaseHostContext {
    int appIcon();

    int appId();

    String appName();

    Context context();

    String getChannel();

    <T> T getClientABTestValue(a<T> aVar, boolean z);

    String getPackageName();

    String getServerDeviceId();

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    boolean isLocalTest();

    @Deprecated
    boolean isNeedProtectUnderage();

    int liveId();

    void refreshClientABTestValues();
}
