package com.bytedance.android.live;

import com.bytedance.android.live.saas.middleware.IAppInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public abstract class AbsLiveAppInfo implements IAppInfo {
    public String apiHost() {
        return "webcast-open.douyin.com";
    }

    public String boeLane() {
        return "";
    }

    public String hostAppId() {
        return "";
    }

    public boolean isBoe() {
        return false;
    }

    public abstract boolean isFreeFlow();

    public boolean isPPE() {
        return false;
    }

    public String ppeLane() {
        return "";
    }

    public boolean runInLiveProcess() {
        return false;
    }

    public int sdkVersion() {
        return 2114;
    }

    @Deprecated
    public int hostAid() {
        return appId();
    }

    public int webcastId() {
        return appId();
    }
}
