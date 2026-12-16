package com.bytedance.android.openlive;

import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.applog.server.Api;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: MiddlewareAppInfo.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\bH\u0016J\b\u0010\r\u001a\u00020\bH\u0016J\b\u0010\u000e\u001a\u00020\bH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\bH\u0016J\b\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\nH\u0016J\b\u0010\u0019\u001a\u00020\nH\u0016J\b\u0010\u001a\u001a\u00020\nH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u001c"}, d2 = {"Lcom/bytedance/android/openlive/MiddlewareAppInfo;", "Lcom/bytedance/android/live/saas/middleware/IAppInfo;", "appContext", "Lcom/bytedance/android/openlive/LiveContext;", "(Lcom/bytedance/android/openlive/LiveContext;)V", "getAppContext", "()Lcom/bytedance/android/openlive/LiveContext;", "apiHost", "", "appIcon", "", "appId", "appName", "boeLane", Api.KEY_CHANNEL, "clientKey", "devicesId", "hostAppId", "isBoe", "", "isDebug", "isPPE", "ppeLane", "runInLiveProcess", "sdkVersion", "updateVersionCode", "versionCode", "versionName", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class MiddlewareAppInfo implements IAppInfo {
    private final LiveContext appContext;

    public String boeLane() {
        return "";
    }

    public boolean isPPE() {
        return false;
    }

    public String ppeLane() {
        return "";
    }

    public int sdkVersion() {
        return 2114;
    }

    public int updateVersionCode() {
        return 21140000;
    }

    public MiddlewareAppInfo(LiveContext liveContext) {
        l.d(liveContext, "appContext");
        this.appContext = liveContext;
    }

    public final LiveContext getAppContext() {
        return this.appContext;
    }

    public int appIcon() {
        return this.appContext.get$localAppIcon();
    }

    public String appName() {
        return this.appContext.getAppName();
    }

    public String hostAppId() {
        return this.appContext.get$localGeneralAppId();
    }

    public int appId() {
        return this.appContext.get$localAid();
    }

    public boolean isDebug() {
        return this.appContext.get$localDebug();
    }

    public boolean isBoe() {
        return this.appContext.get$localIsBoe();
    }

    public String channel() {
        return this.appContext.get$localChannel();
    }

    public int versionCode() {
        return this.appContext.get$localVersionCode();
    }

    public String versionName() {
        return this.appContext.getVersion();
    }

    public String apiHost() {
        return this.appContext.get$localIsBoe() ? "webcast-open.byted.org" : "webcast-open.douyin.com";
    }

    public String devicesId() {
        String did;
        IAppLog appLog = BDLiveSdk.appLog();
        return (appLog == null || (did = appLog.getDid()) == null) ? "" : did;
    }

    public boolean runInLiveProcess() {
        return this.appContext.getRunInLiveProcess();
    }

    public String clientKey() {
        return this.appContext.getClientKey();
    }
}
