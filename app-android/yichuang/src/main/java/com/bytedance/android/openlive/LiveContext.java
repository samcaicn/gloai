package com.bytedance.android.openlive;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.bytedance.android.live.base.api.ActivityType;
import com.bytedance.android.live.base.api.DefaultHostPermissionWrapper;
import com.bytedance.android.live.base.api.IHostPermissionWrapper;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.base.api.PartnerExtra;
import com.bytedance.android.livehostapi.business.IHostShare;
import com.bytedance.android.livehostapi.business.IHostWallet;
import com.bytedance.android.livehostapi.platform.IHostAccountAuth;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IHostTokenInjectionAuthWrapper;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livehostapi.platform.LiveHostApp;
import com.bytedance.android.livehostapi.platform.TokenInfoWrapper;
import com.bytedance.android.livehostapi.platform.TokenRefreshCallbackWrapper;
import com.bytedance.android.livehostapi.wrap.AbsHostAction;
import com.bytedance.android.livehostapi.wrap.AbsHostApp;
import com.bytedance.android.livehostapi.wrap.AbsHostShare;
import com.bytedance.android.livehostapi.wrap.AbsHostWallet;
import com.bytedance.android.livehostapi.wrap.AbsHostWebView;
import com.bytedance.android.livesdk.open.DefaultFeedActivity;
import com.bytedance.android.livesdk.open.DefaultLivePlayerActivity;
import com.bytedance.android.livesdk.open.DefaultLiveStartActivity;
import com.bytedance.android.livesdk.open.LiveDummyActivity;
import com.bytedance.android.livesdk.open.SimpleWebViewActivity;
import com.bytedance.android.livesdkapi.app.AppConstants;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: LiveContext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001^B\u0005¢\u0006\u0002\u0010\u0002J\n\u0010F\u001a\u0004\u0018\u00010GH&J\b\u0010H\u001a\u00020IH&J\u0018\u0010J\u001a\b\u0012\u0002\b\u0003\u0018\u00010K2\b\b\u0001\u0010L\u001a\u00020\u0004H\u0016J\b\u0010M\u001a\u0004\u0018\u00010NJ\u0016\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001eH\u0016J\b\u0010P\u001a\u00020\nH\u0016J\n\u0010Q\u001a\u0004\u0018\u00010RH\u0016J\b\u0010S\u001a\u00020TH&J\b\u0010U\u001a\u00020\nH&J\b\u0010V\u001a\u00020WH&J\b\u0010X\u001a\u00020YH&J\n\u0010Z\u001a\u0004\u0018\u00010[H&J\n\u0010\\\u001a\u0004\u0018\u00010]H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0012\u0010\t\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\n8&X§\u0004¢\u0006\f\u0012\u0004\b\u000e\u0010\u0002\u001a\u0004\b\u000f\u0010\fR\u0014\u0010\u0010\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0012\u0010\u0012\u001a\u00020\u0013X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0002\u001a\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\fR\"\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u001eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010!\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\fR\u0016\u0010#\u001a\u0004\u0018\u00010\nX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\fR\u0012\u0010%\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b&\u0010\fR\u0014\u0010'\u001a\u00020(X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020\u00178&X§\u0004¢\u0006\f\u0012\u0004\b,\u0010\u0002\u001a\u0004\b+\u0010\u001aR\u0012\u0010-\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b.\u0010\fR\u0014\u0010/\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001aR\u001a\u00101\u001a\u00020\n8&X§\u0004¢\u0006\f\u0012\u0004\b2\u0010\u0002\u001a\u0004\b3\u0010\fR\u0012\u00104\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b5\u0010\fR\u0016\u00106\u001a\u0004\u0018\u000107X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0012\u0010:\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b;\u0010\fR\u0014\u0010<\u001a\u00020\u0017X\u0096D¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\u001aR\u0012\u0010>\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\b?\u0010\fR\u0012\u0010@\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\bA\u0010\fR\u0012\u0010B\u001a\u00020\nX¦\u0004¢\u0006\u0006\u001a\u0004\bC\u0010\fR\u0012\u0010D\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\bE\u0010\u0006¨\u0006_"}, d2 = {"Lcom/bytedance/android/openlive/LiveContext;", "", "()V", Api.KEY_AID, "", "getAid", "()I", "appIcon", "getAppIcon", "appName", "", "getAppName", "()Ljava/lang/String;", Api.KEY_CHANNEL, "channel$annotations", "getChannel", "clientKey", "getClientKey", "context", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "debug", "", "debug$annotations", "getDebug", "()Z", "ecHostAppId", "getEcHostAppId", "feParamsExtra", "", "getFeParamsExtra", "()Ljava/util/Map;", "gameId", "getGameId", "gameName", "getGameName", "generalAppId", "getGeneralAppId", "hostPermission", "Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "getHostPermission", "()Lcom/bytedance/android/live/base/api/IHostPermissionWrapper;", "isBoe", "isBoe$annotations", "msSDKAppId", "getMsSDKAppId", "needInitNetwork", "getNeedInitNetwork", "npthAppId", "npthAppId$annotations", "getNpthAppId", "partner", "getPartner", "partnerExtra", "Lcom/bytedance/android/live/base/api/PartnerExtra;", "getPartnerExtra", "()Lcom/bytedance/android/live/base/api/PartnerExtra;", "partnerSecret", "getPartnerSecret", "runInLiveProcess", "getRunInLiveProcess", "ttSDKAppId", "getTtSDKAppId", "ttSDKCertAssetsPath", "getTtSDKCertAssetsPath", "version", "getVersion", "versionCode", "getVersionCode", "getAccountAuth", "Lcom/bytedance/android/livehostapi/platform/IHostAccountAuth;", "getHostAction", "Lcom/bytedance/android/livehostapi/platform/IHostAction;", "getHostActivity", "Ljava/lang/Class;", "type", "getHostApp", "Lcom/bytedance/android/livehostapi/wrap/AbsHostApp;", "getInitExtra", "getNativeLibraryDir", "getParamsExtraSettings", "Lorg/json/JSONObject;", "getShare", "Lcom/bytedance/android/livehostapi/business/IHostShare;", "getUserId", "getWallet", "Lcom/bytedance/android/livehostapi/business/IHostWallet;", "getWebView", "Lcom/bytedance/android/livehostapi/platform/IHostWebView;", "injectAccount", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", "provideMethodChannel", "Lcom/bytedance/android/live/base/api/MethodChannelServiceWrapper;", "Builder", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class LiveContext {
    private final String ecHostAppId;
    private final Map<String, String> feParamsExtra;
    private final String gameId;
    private final String gameName;
    private final PartnerExtra partnerExtra;
    private final boolean runInLiveProcess;
    private final String clientKey = "";
    private final boolean needInitNetwork = true;
    private final IHostPermissionWrapper hostPermission = (IHostPermissionWrapper) ZeusTransformUtils.preCheckCast(new DefaultHostPermissionWrapper(), IHostPermissionWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
    public static /* synthetic */ void channel$annotations() {
    }

    @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
    public static /* synthetic */ void debug$annotations() {
    }

    @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
    public static /* synthetic */ void isBoe$annotations() {
    }

    @Deprecated(message = "字段已经废弃，老版本和generalAppId保持一致。新版的接入方无需关注此参数。")
    public static /* synthetic */ void npthAppId$annotations() {
    }

    public abstract IHostAccountAuth getAccountAuth();

    /* renamed from: getAid */
    public abstract int get$localAid();

    /* renamed from: getAppIcon */
    public abstract int get$localAppIcon();

    public abstract String getAppName();

    /* renamed from: getChannel */
    public abstract String get$localChannel();

    /* renamed from: getContext */
    public abstract Context get$localContext();

    /* renamed from: getDebug */
    public abstract boolean get$localDebug();

    /* renamed from: getGeneralAppId */
    public abstract String get$localGeneralAppId();

    /* renamed from: getHostAction */
    public abstract IHostAction get$localAction();

    public Class<?> getHostActivity(@ActivityType int type) {
        return null;
    }

    public Map<String, String> getInitExtra() {
        return null;
    }

    public abstract String getMsSDKAppId();

    public String getNativeLibraryDir() {
        return "";
    }

    public abstract String getNpthAppId();

    public JSONObject getParamsExtraSettings() {
        return null;
    }

    /* renamed from: getPartner */
    public abstract String get$localPartner();

    /* renamed from: getPartnerSecret */
    public abstract String get$localPartnerSecret();

    public abstract IHostShare getShare();

    /* renamed from: getTtSDKAppId */
    public abstract String get$localTtSDKAppId();

    /* renamed from: getTtSDKCertAssetsPath */
    public abstract String get$localTtSDKCertAssetsPath();

    public abstract String getUserId();

    public abstract String getVersion();

    /* renamed from: getVersionCode */
    public abstract int get$localVersionCode();

    public abstract IHostWallet getWallet();

    public abstract IHostWebView getWebView();

    /* renamed from: injectAccount */
    public abstract IHostTokenInjectionAuthWrapper get$localAuth();

    /* renamed from: isBoe */
    public abstract boolean get$localIsBoe();

    public MethodChannelServiceWrapper provideMethodChannel() {
        return null;
    }

    public final AbsHostApp getHostApp() {
        return (AbsHostApp) ZeusTransformUtils.preCheckCast(new LiveHostApp(), AbsHostApp.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    /* renamed from: getClientKey, reason: from getter */
    public String get$localClientKey() {
        return this.clientKey;
    }

    public boolean getRunInLiveProcess() {
        return this.runInLiveProcess;
    }

    /* renamed from: getPartnerExtra, reason: from getter */
    public PartnerExtra get$localPartnerExtra() {
        return this.partnerExtra;
    }

    public Map<String, String> getFeParamsExtra() {
        return this.feParamsExtra;
    }

    public String getEcHostAppId() {
        return this.ecHostAppId;
    }

    public String getGameId() {
        return this.gameId;
    }

    public String getGameName() {
        return this.gameName;
    }

    /* renamed from: getNeedInitNetwork, reason: from getter */
    public boolean get$localNeedInitNetwork() {
        return this.needInitNetwork;
    }

    public IHostPermissionWrapper getHostPermission() {
        return this.hostPermission;
    }

    /* compiled from: LiveContext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001PB\u0005¢\u0006\u0002\u0010\u0002J\u0006\u00100\u001a\u000201J\u0010\u00102\u001a\n 4*\u0004\u0018\u00010303H\u0002J\u000e\u00105\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u00106\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u00107\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u00108\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u000e\u00109\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010:\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\nJ\u000e\u0010;\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\nJ\u000e\u0010<\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\nJ\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\nJ\u000e\u0010=\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020>J\u000e\u0010?\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0019J\u0010\u0010@\u001a\u00020\u00002\b\u0010\u001b\u001a\u0004\u0018\u00010\nJ\u000e\u0010A\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\nJ\u000e\u0010B\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u0019J\u000e\u0010C\u001a\u00020D2\u0006\u0010\u001f\u001a\u00020\u0019J\u000e\u0010E\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\nJ\u0010\u0010F\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010$J\u000e\u0010G\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\nJ\u000e\u0010H\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'J\u000e\u0010I\u001a\u00020\u00002\u0006\u0010(\u001a\u00020\nJ\u000e\u0010J\u001a\u00020\u00002\u0006\u0010)\u001a\u00020\nJ\u000e\u0010K\u001a\u00020\u00002\u0006\u0010*\u001a\u00020LJ\u000e\u0010M\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\nJ\u000e\u0010N\u001a\u00020\u00002\u0006\u0010-\u001a\u00020\u0006J\u000e\u0010O\u001a\u00020\u00002\u0006\u0010.\u001a\u00020/R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\r\u001a\u00020\n8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u000e\u0010\u0002R\u000e\u0010\u000f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u0018\u0010\u0018\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u0002R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u001d\u001a\u00020\u00198\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0000\u0012\u0004\b\u001e\u0010\u0002R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0+X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010-\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\bR\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006Q"}, d2 = {"Lcom/bytedance/android/openlive/LiveContext$Builder;", "", "()V", "action", "Lcom/bytedance/android/livehostapi/platform/IHostAction;", Api.KEY_AID, "", "appIcon", "Ljava/lang/Integer;", "appName", "", "auth", "Lcom/bytedance/android/livehostapi/platform/IHostTokenInjectionAuthWrapper;", Api.KEY_CHANNEL, "channel$annotations", "cjAppId", "cjMerchantId", "clientKey", "getClientKey", "()Ljava/lang/String;", "setClientKey", "(Ljava/lang/String;)V", "context", "Landroid/content/Context;", "debug", "", "debug$annotations", "ecHostAppId", "generalAppId", "isBoe", "isBoe$annotations", "needInitNetwork", "paramsExtra", "", "partner", "partnerExtra", "Lcom/bytedance/android/live/base/api/PartnerExtra;", "partnerSecret", "share", "Lcom/bytedance/android/livehostapi/business/IHostShare;", "ttSDKAppId", "ttSDKCertAssetsPath", "userIdGetter", "Lkotlin/Function0;", "version", "versionCode", "webView", "Lcom/bytedance/android/livehostapi/platform/IHostWebView;", "build", "Lcom/bytedance/android/openlive/LiveContext;", "packageInfo", "Landroid/content/pm/PackageInfo;", "kotlin.jvm.PlatformType", "setAction", "setAid", "setAppIcon", "setAppName", "setAuth", "setChannel", "setCjAppId", "setCjMerchantId", "setContext", "Landroid/app/Application;", "setDebug", "setECHostAppId", "setGeneralAppId", "setIsBoe", "setNeedInitNetwork", "", "setPartner", "setPartnerExtra", "setPartnerSecret", "setShare", "setTtSDKAppId", "setTtSDKCertAssetsPath", "setUserIdGetter", "Lcom/bytedance/android/openlive/LiveContext$Builder$IUserIdGetter;", "setVersion", "setVersionCode", "setWebView", "IUserIdGetter", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class Builder {
        private Integer appIcon;
        private String appName;
        private Context context;
        private boolean debug;
        private String ecHostAppId;
        private boolean isBoe;
        private Map<String, String> paramsExtra;
        private String partner;
        private PartnerExtra partnerExtra;
        private String partnerSecret;
        private String ttSDKAppId;
        private String ttSDKCertAssetsPath;
        private String version;
        private Integer versionCode;
        private IHostAction action = (IHostAction) ZeusTransformUtils.preCheckCast(new AbsHostAction() { // from class: com.bytedance.android.openlive.LiveContext$Builder$action$1
            public void openLiveBrowser(String url, Bundle bundle, Context context) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(url, "url");
                l.d(bundle, "bundle");
                l.d(context2, "context");
                Intent intent = new Intent(context2, (Class<?>) LiveDummyActivity.class);
                bundle.putString("url", url);
                bundle.putBoolean(AppConstants.BUNDLE_SHOW_PROGRESS, false);
                intent.putExtra("intent_type", 1);
                intent.putExtras(bundle);
                ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public void openLiveBrowser(Context context, String url) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(context2, "context");
                l.d(url, "url");
                Intent intent = new Intent(context2, (Class<?>) SimpleWebViewActivity.class);
                intent.putExtra("url", url);
                ZeusTransformUtils.startActivity(context2, intent, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }

            public void startFeed(Context context, String feedParamsString) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(context2, "context");
                l.d(feedParamsString, "feedParamsString");
                DefaultFeedActivity.Companion.start(context2, feedParamsString);
            }

            public void startLive(Context context, long roomId, Bundle bundle) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(context2, "context");
                DefaultLivePlayerActivity.start(context2, roomId, bundle);
            }

            public void startBroadcast(Context context, Bundle bundle) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                if (context2 != null) {
                    DefaultLiveStartActivity.Companion.start(context2);
                }
            }
        }, IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private String cjAppId = "";
        private String cjMerchantId = "";
        private IHostWebView webView = (IHostWebView) ZeusTransformUtils.preCheckCast(new AbsHostWebView(), IHostWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private IHostShare share = (IHostShare) ZeusTransformUtils.preCheckCast(new AbsHostShare(), IHostShare.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private String channel = "demo_master";
        private Function0<String> userIdGetter = (Function0) ZeusTransformUtils.preCheckCast(LiveContext$Builder$userIdGetter$1.INSTANCE, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private IHostTokenInjectionAuthWrapper auth = (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.preCheckCast(new IHostTokenInjectionAuthWrapper() { // from class: com.bytedance.android.openlive.LiveContext$Builder$auth$1
            public TokenInfoWrapper getTokenInfo() {
                return null;
            }

            public boolean isLogin() {
                return true;
            }

            public void onTokenInvalid(TokenInfoWrapper tokenInfo, TokenRefreshCallbackWrapper callback, Activity activity, Map<String, String> extra) {
                TokenRefreshCallbackWrapper tokenRefreshCallbackWrapper = (TokenRefreshCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(callback, TokenRefreshCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                l.d(tokenRefreshCallbackWrapper, "callback");
                tokenRefreshCallbackWrapper.onFailed((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("not impl"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }, IHostTokenInjectionAuthWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        private int aid = 203317;
        private String generalAppId = String.valueOf(219989);
        private String clientKey = "awo62l5tuun23aqs";
        private boolean needInitNetwork = true;

        /* compiled from: LiveContext.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/openlive/LiveContext$Builder$IUserIdGetter;", "", "getUserId", "", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
        public interface IUserIdGetter {
            String getUserId();
        }

        @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
        private static /* synthetic */ void channel$annotations() {
        }

        @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
        private static /* synthetic */ void debug$annotations() {
        }

        @Deprecated(message = "从1.8.7之后本参数将废弃，外部接入方能够设置该参数，但是不再能生效。控制行为收敛到字节环境。")
        private static /* synthetic */ void isBoe$annotations() {
        }

        public final String getClientKey() {
            return this.clientKey;
        }

        /* renamed from: setClientKey, reason: collision with other method in class */
        public final void m57setClientKey(String str) {
            l.d(str, "<set-?>");
            this.clientKey = str;
        }

        public final void setNeedInitNetwork(boolean needInitNetwork) {
            this.needInitNetwork = needInitNetwork;
        }

        public final Builder setPartnerExtra(PartnerExtra partnerExtra) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).partnerExtra = partnerExtra;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setECHostAppId(String ecHostAppId) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ecHostAppId = ecHostAppId;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setPartner(String partner) {
            l.d(partner, "partner");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).partner = partner;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setPartnerSecret(String partnerSecret) {
            l.d(partnerSecret, "partnerSecret");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).partnerSecret = partnerSecret;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setAction(IHostAction action) {
            IHostAction iHostAction = (IHostAction) ZeusTransformUtils.wrapperContextForParams(action, IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iHostAction, "action");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).action = iHostAction;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setCjAppId(String cjAppId) {
            l.d(cjAppId, "cjAppId");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cjAppId = cjAppId;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setCjMerchantId(String cjMerchantId) {
            l.d(cjMerchantId, "cjMerchantId");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).cjMerchantId = cjMerchantId;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setWebView(IHostWebView webView) {
            IHostWebView iHostWebView = (IHostWebView) ZeusTransformUtils.wrapperContextForParams(webView, IHostWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iHostWebView, "webView");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).webView = iHostWebView;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setShare(IHostShare share) {
            IHostShare iHostShare = (IHostShare) ZeusTransformUtils.wrapperContextForParams(share, IHostShare.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iHostShare, "share");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).share = iHostShare;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setDebug(boolean debug) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).debug = debug;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setIsBoe(boolean isBoe) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isBoe = isBoe;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setChannel(String channel) {
            l.d(channel, Api.KEY_CHANNEL);
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).channel = channel;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setUserIdGetter(IUserIdGetter userIdGetter) {
            IUserIdGetter iUserIdGetter = (IUserIdGetter) ZeusTransformUtils.wrapperContextForParams(userIdGetter, IUserIdGetter.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iUserIdGetter, "userIdGetter");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).userIdGetter = (Function0) ZeusTransformUtils.preCheckCast(new LiveContext$Builder$setUserIdGetter$$inlined$apply$lambda$1(iUserIdGetter), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setAuth(IHostTokenInjectionAuthWrapper auth) {
            IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper = (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.wrapperContextForParams(auth, IHostTokenInjectionAuthWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(iHostTokenInjectionAuthWrapper, "auth");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).auth = iHostTokenInjectionAuthWrapper;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setAid(int aid) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).aid = aid;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setContext(Application context) {
            Application application = (Application) ZeusTransformUtils.wrapperContextForParams(context, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            l.d(application, "context");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).context = ZeusTransformUtils.wrapperContext((Context) ZeusTransformUtils.preCheckCast(application, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setGeneralAppId(String generalAppId) {
            l.d(generalAppId, "generalAppId");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).generalAppId = generalAppId;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setTtSDKAppId(String ttSDKAppId) {
            l.d(ttSDKAppId, "ttSDKAppId");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ttSDKAppId = ttSDKAppId;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setTtSDKCertAssetsPath(String ttSDKCertAssetsPath) {
            l.d(ttSDKCertAssetsPath, "ttSDKCertAssetsPath");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).ttSDKCertAssetsPath = ttSDKCertAssetsPath;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setVersionCode(int versionCode) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).versionCode = Integer.valueOf(versionCode);
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setAppName(String appName) {
            l.d(appName, "appName");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appName = appName;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setVersion(String version) {
            l.d(version, "version");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).version = version;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setAppIcon(int appIcon) {
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).appIcon = Integer.valueOf(appIcon);
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        public final Builder setClientKey(String clientKey) {
            l.d(clientKey, "clientKey");
            ((Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).clientKey = clientKey;
            return (Builder) ZeusTransformUtils.preCheckCast(this, Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.android.openlive.LiveContext$Builder$build$wallet$1] */
        public final LiveContext build() {
            final int i = this.aid;
            final Context context = this.context;
            if (context == null) {
                l.c("context");
            }
            final String str = this.clientKey;
            final String str2 = this.generalAppId;
            final String str3 = this.ttSDKAppId;
            if (str3 == null) {
                l.c("ttSDKAppId");
            }
            final String str4 = this.ttSDKCertAssetsPath;
            if (str4 == null) {
                l.c("ttSDKCertAssetsPath");
            }
            final String str5 = this.cjAppId;
            final String str6 = this.cjMerchantId;
            final boolean z = this.debug;
            final boolean z2 = this.isBoe;
            final String str7 = this.channel;
            final Function0<String> function0 = this.userIdGetter;
            final IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper = this.auth;
            final IHostAction iHostAction = this.action;
            String str8 = this.appName;
            if (str8 == null) {
                str8 = packageInfo().applicationInfo.name;
            }
            final String str9 = str8;
            Integer num = this.appIcon;
            final int intValue = num != null ? num.intValue() : packageInfo().applicationInfo.icon;
            Integer num2 = this.versionCode;
            final int intValue2 = num2 != null ? num2.intValue() : packageInfo().versionCode;
            String str10 = this.version;
            if (str10 == null) {
                str10 = packageInfo().versionName;
            }
            final String str11 = str10;
            final boolean z3 = this.needInitNetwork;
            final PartnerExtra partnerExtra = this.partnerExtra;
            final Map<String, String> map = this.paramsExtra;
            final String str12 = this.partner;
            if (str12 == null) {
                l.c("partner");
            }
            final String str13 = this.partnerSecret;
            if (str13 == null) {
                l.c("partnerSecret");
            }
            final var r0 = new AbsHostWallet() { // from class: com.bytedance.android.openlive.LiveContext$Builder$build$wallet$1
                /* renamed from: getCJAppId, reason: from getter */
                public String get$localCjAppId() {
                    return str5;
                }

                /* renamed from: getCJMerchantId, reason: from getter */
                public String get$localCjMerchantId() {
                    return str6;
                }
            };
            return (LiveContext) ZeusTransformUtils.preCheckCast(new LiveContext(r0, iHostAction, iHostTokenInjectionAuthWrapper, function0, str3, str4, str7, context, str11, str9, intValue2, i, intValue, z, z2, str2, str, str12, str13, z3, partnerExtra, map) { // from class: com.bytedance.android.openlive.LiveContext$Builder$build$1
                final /* synthetic */ IHostAction $localAction;
                final /* synthetic */ int $localAid;
                final /* synthetic */ int $localAppIcon;
                final /* synthetic */ String $localAppName;
                final /* synthetic */ IHostTokenInjectionAuthWrapper $localAuth;
                final /* synthetic */ String $localChannel;
                final /* synthetic */ String $localClientKey;
                final /* synthetic */ Context $localContext;
                final /* synthetic */ boolean $localDebug;
                final /* synthetic */ String $localGeneralAppId;
                final /* synthetic */ boolean $localIsBoe;
                final /* synthetic */ boolean $localNeedInitNetwork;
                final /* synthetic */ Map $localParamsExtra;
                final /* synthetic */ String $localPartner;
                final /* synthetic */ PartnerExtra $localPartnerExtra;
                final /* synthetic */ String $localPartnerSecret;
                final /* synthetic */ String $localTtSDKAppId;
                final /* synthetic */ String $localTtSDKCertAssetsPath;
                final /* synthetic */ Function0 $localUserIdGetter;
                final /* synthetic */ String $localVersion;
                final /* synthetic */ int $localVersionCode;
                final /* synthetic */ LiveContext$Builder$build$wallet$1 $wallet;

                @Override // com.bytedance.android.openlive.LiveContext
                public IHostAccountAuth getAccountAuth() {
                    return null;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    IHostAction iHostAction2 = (IHostAction) ZeusTransformUtils.wrapperContextForParams(iHostAction, IHostAction.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    IHostTokenInjectionAuthWrapper iHostTokenInjectionAuthWrapper2 = (IHostTokenInjectionAuthWrapper) ZeusTransformUtils.wrapperContextForParams(iHostTokenInjectionAuthWrapper, IHostTokenInjectionAuthWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.$localAction = iHostAction2;
                    this.$localAuth = iHostTokenInjectionAuthWrapper2;
                    this.$localUserIdGetter = function02;
                    this.$localTtSDKAppId = str3;
                    this.$localTtSDKCertAssetsPath = str4;
                    this.$localChannel = str7;
                    this.$localContext = ZeusTransformUtils.wrapperContext(context2, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    this.$localVersion = str11;
                    this.$localAppName = str9;
                    this.$localVersionCode = intValue2;
                    this.$localAid = i;
                    this.$localAppIcon = intValue;
                    this.$localDebug = z;
                    this.$localIsBoe = z2;
                    this.$localGeneralAppId = str2;
                    this.$localClientKey = str;
                    this.$localPartner = str12;
                    this.$localPartnerSecret = str13;
                    this.$localNeedInitNetwork = z3;
                    this.$localPartnerExtra = partnerExtra;
                    this.$localParamsExtra = map2;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public IHostWallet getWallet() {
                    return (IHostWallet) ZeusTransformUtils.preCheckCast(this.$wallet, IHostWallet.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getHostAction, reason: from getter */
                public IHostAction get$localAction() {
                    return this.$localAction;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public IHostWebView getWebView() {
                    return (IHostWebView) ZeusTransformUtils.preCheckCast(new AbsHostWebView(), IHostWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public IHostShare getShare() {
                    return (IHostShare) ZeusTransformUtils.preCheckCast(new AbsHostShare(), IHostShare.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: injectAccount, reason: from getter */
                public IHostTokenInjectionAuthWrapper get$localAuth() {
                    return this.$localAuth;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public String getUserId() {
                    return (String) ZeusTransformUtils.preCheckCast(this.$localUserIdGetter.invoke(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getTtSDKAppId, reason: from getter */
                public String get$localTtSDKAppId() {
                    return this.$localTtSDKAppId;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getTtSDKCertAssetsPath, reason: from getter */
                public String get$localTtSDKCertAssetsPath() {
                    return this.$localTtSDKCertAssetsPath;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public String getMsSDKAppId() {
                    return get$localGeneralAppId();
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getChannel, reason: from getter */
                public String get$localChannel() {
                    return this.$localChannel;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getContext, reason: from getter */
                public Context get$localContext() {
                    return this.$localContext;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public String getVersion() {
                    String str14 = this.$localVersion;
                    l.b(str14, "localVersion");
                    return str14;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public String getAppName() {
                    String str14 = this.$localAppName;
                    l.b(str14, "localAppName");
                    return str14;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getVersionCode, reason: from getter */
                public int get$localVersionCode() {
                    return this.$localVersionCode;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getAid, reason: from getter */
                public int get$localAid() {
                    return this.$localAid;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getAppIcon, reason: from getter */
                public int get$localAppIcon() {
                    return this.$localAppIcon;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getDebug, reason: from getter */
                public boolean get$localDebug() {
                    return this.$localDebug;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: isBoe, reason: from getter */
                public boolean get$localIsBoe() {
                    return this.$localIsBoe;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public String getNpthAppId() {
                    return get$localGeneralAppId();
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getGeneralAppId, reason: from getter */
                public String get$localGeneralAppId() {
                    return this.$localGeneralAppId;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getClientKey, reason: from getter */
                public String get$localClientKey() {
                    return this.$localClientKey;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getPartner, reason: from getter */
                public String get$localPartner() {
                    return this.$localPartner;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getPartnerSecret, reason: from getter */
                public String get$localPartnerSecret() {
                    return this.$localPartnerSecret;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getNeedInitNetwork, reason: from getter */
                public boolean get$localNeedInitNetwork() {
                    return this.$localNeedInitNetwork;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                /* renamed from: getPartnerExtra, reason: from getter */
                public PartnerExtra get$localPartnerExtra() {
                    return this.$localPartnerExtra;
                }

                @Override // com.bytedance.android.openlive.LiveContext
                public Map<String, String> getFeParamsExtra() {
                    return this.$localParamsExtra;
                }
            }, LiveContext.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }

        private final PackageInfo packageInfo() {
            Context context = this.context;
            if (context == null) {
                l.c("context");
            }
            PackageManager packageManager = context.getPackageManager();
            Context context2 = this.context;
            if (context2 == null) {
                l.c("context");
            }
            return packageManager.getPackageInfo(context2.getPackageName(), 0);
        }
    }
}
