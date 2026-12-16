package com.bytedance.android.livehostapi.platform.depend;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public interface IHostAppConfig {
    boolean canPlayInMobile();

    int enableHotsoonCityLiveVideoMix();

    boolean enableLiveVideoMixOpt();

    String getMobileFlowUrl();

    boolean isFreeFlow();

    boolean isLivePlayFragmentOpen();

    boolean isMessageJsonPrintEnable();

    boolean isNetworkStateChanged();

    boolean isShowDebugInfo();

    void setCanPlayInMobile(boolean z);

    void setLiveFragmentOpen(boolean z);

    void setSettingLoaded(boolean z);

    boolean settingLoaded();
}
