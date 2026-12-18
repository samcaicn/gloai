package com.bytedance.android.livehostapi.foundation;

import android.content.Context;
import android.util.Pair;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.a_.a;
import com.bytedance.android.livehostapi.foundation.base.IBaseHostContext;
import com.bytedance.android.livehostapi.foundation.callback.TicketCallback;
import com.bytedance.android.livehostapi.foundation.depend.HostBoeParams;
import com.bytedance.android.livehostapi.foundation.depend.LocationResult;
import java.util.Locale;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostContext extends IService, IBaseHostContext {
    int appIcon();

    int appId();

    String appName();

    Context context();

    Locale currentLocale();

    String ecHostAppId();

    boolean enableLynxProfileAB();

    String gameId();

    String gameName();

    String getChannel();

    <T> T getClientABTestValue(a<T> aVar, boolean z);

    LocationResult getCurrentLocation();

    Map<String, String> getExtraParams();

    Map<String, String> getFEParamExtra();

    Pair<String, String> getFreeFlowModel();

    HostBoeParams getHostBoeParams();

    String getHostEffectAccessKey();

    String getNearbyCityCode();

    String getPackageName();

    String getPlayActivityName();

    String getServerDeviceId();

    <T> T getSetting(String str, T t);

    int getUpdateVersionCode();

    String getVersionCode();

    String getVersionName();

    String getXTTicket(TicketCallback ticketCallback);

    boolean hasLocation();

    int hostAppId();

    boolean isBoe();

    @Deprecated
    boolean isLocalTest();

    boolean isNeedProtectUnderage();

    boolean isSettingEnableForTargetKey(String str);

    int liveId();

    void refreshClientABTestValues();
}
