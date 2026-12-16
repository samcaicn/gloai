package com.bytedance.android.openbroadcast.wrapper.model;

import android.app.Application;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.wrapper.IAuthInfoDelegateWrapper;
import com.bytedance.android.openbroadcast.wrapper.IBroadcastInterceptWrapper;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: BroadcastInitConfigWrapper.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u0001:\u0001.B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B7\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0004@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0016\u0010\u001c\u001a\u00020\u00068FX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u000fR*\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010$R\u0014\u0010%\u001a\u00020\fX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b&\u0010$R\u0013\u0010'\u001a\u0004\u0018\u00010(¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u000f¨\u0006/"}, d2 = {"Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastInitConfigWrapper;", "", "()V", "application", "Landroid/app/Application;", "appId", "", "appName", "versionName", "versionCode", "", "isDebug", "", "(Landroid/app/Application;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZ)V", "getAppId", "()Ljava/lang/String;", "getAppName", "<set-?>", "getApplication", "()Landroid/app/Application;", "authInfoDelegate", "Lcom/bytedance/android/openbroadcast/wrapper/IAuthInfoDelegateWrapper;", "getAuthInfoDelegate", "()Lcom/bytedance/android/openbroadcast/wrapper/IAuthInfoDelegateWrapper;", "broadcastIntercept", "Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastInterceptWrapper;", "getBroadcastIntercept", "()Lcom/bytedance/android/openbroadcast/wrapper/IBroadcastInterceptWrapper;", Api.KEY_CHANNEL, "getChannel", "initExtra", "", "getInitExtra", "()Ljava/util/Map;", "setInitExtra", "(Ljava/util/Map;)V", "()Z", "pauseWhenAppBackground", "getPauseWhenAppBackground", "privacyConfig", "Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastPrivacyConfigWrapper;", "getPrivacyConfig", "()Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastPrivacyConfigWrapper;", "getVersionCode", "()J", "getVersionName", "Companion", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastInitConfigWrapper {
    public static final String BASE_CLASS_NAME = "com.bytedance.android.openlive.broadcast.api.BroadcastInitConfig";
    private final String appId;
    private final String appName;
    private Application application;
    private final IAuthInfoDelegateWrapper authInfoDelegate;
    private final IBroadcastInterceptWrapper broadcastIntercept;
    private final String channel;
    private Map<String, String> initExtra;
    private final boolean isDebug;
    private final boolean pauseWhenAppBackground;
    private final BroadcastPrivacyConfigWrapper privacyConfig;
    private final long versionCode;
    private final String versionName;

    public final Application getApplication() {
        Application application = this.application;
        if (application != null) {
            return application;
        }
        l.c("application");
        return null;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getVersionName() {
        return this.versionName;
    }

    public final long getVersionCode() {
        return this.versionCode;
    }

    public final String getChannel() {
        Map<String, String> map = this.initExtra;
        String str = map != null ? map.get("channel_inner") : null;
        String str2 = str;
        return !(str2 == null || str2.length() == 0) ? str : l.a(AppConstants.CHANNEL_LOCAL_TEST, this.channel) ? Constants.DEFAULT_GROUP : this.channel;
    }

    /* renamed from: isDebug, reason: from getter */
    public final boolean getIsDebug() {
        return this.isDebug;
    }

    public final BroadcastPrivacyConfigWrapper getPrivacyConfig() {
        return this.privacyConfig;
    }

    public final IAuthInfoDelegateWrapper getAuthInfoDelegate() {
        return this.authInfoDelegate;
    }

    public final IBroadcastInterceptWrapper getBroadcastIntercept() {
        return this.broadcastIntercept;
    }

    public final boolean getPauseWhenAppBackground() {
        return this.pauseWhenAppBackground;
    }

    public final Map<String, String> getInitExtra() {
        return this.initExtra;
    }

    public final void setInitExtra(Map<String, String> map) {
        this.initExtra = map;
    }

    public BroadcastInitConfigWrapper() {
        this.channel = Constants.DEFAULT_GROUP;
        this.pauseWhenAppBackground = true;
        this.appId = "";
        this.appName = "";
        this.versionName = "";
        this.versionCode = 0L;
        this.isDebug = false;
    }

    public BroadcastInitConfigWrapper(Application application, String str, String str2, String str3, long j, boolean z) {
        l.e(application, "application");
        l.e(str, "appId");
        l.e(str2, "appName");
        l.e(str3, "versionName");
        this.channel = Constants.DEFAULT_GROUP;
        this.pauseWhenAppBackground = true;
        this.application = application;
        this.appId = str;
        this.appName = str2;
        this.versionName = str3;
        this.versionCode = j;
        this.isDebug = z;
    }
}
