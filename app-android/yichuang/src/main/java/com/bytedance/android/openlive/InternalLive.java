package com.bytedance.android.openlive;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.bytedance.android.dy.saas.utuid.UtUidConfig;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.base.api.MethodChannelServiceWrapper;
import com.bytedance.android.live.base.api.PartnerExtra;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.m.b;
import com.bytedance.android.live.preinit.setting.LiveSettingManager;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.BDLiveSdkConfig;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.live.saas.middleware.alog.ALogConfig;
import com.bytedance.android.live.saas.middleware.alog.ILogProtocol;
import com.bytedance.android.live.saas.middleware.applog.AppLogConfig;
import com.bytedance.android.live.saas.middleware.applog.DefaultNetworkClient;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.live.saas.middleware.fresco.FrescoConfig;
import com.bytedance.android.live.saas.middleware.login.LoginConfig;
import com.bytedance.android.live.saas.middleware.monitor.IMonitorReport;
import com.bytedance.android.live.saas.middleware.monitor.MonitorConfig;
import com.bytedance.android.live.saas.middleware.network.IRetrofitProvider;
import com.bytedance.android.live.saas.middleware.network.NetworkConfig;
import com.bytedance.android.live.saas.middleware.npth.NpthConfig;
import com.bytedance.android.live.saas.middleware.sec.ISecSdk;
import com.bytedance.android.live.saas.middleware.sec.SecConfig;
import com.bytedance.android.livehostapi.IBaseHostService;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livesdk.ao.c;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.LiveToBFeatureConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openlive.utils.HostLiveCoreContext;
import com.bytedance.android.openlive.utils.HostLivePlayerContext;
import com.bytedance.android.openlive.utils.LynxInitializer;
import com.bytedance.common.utility.NetworkClient;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.internal.l;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: InternalLive.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J2\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fJ\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u001a\u0010\u000e\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J2\u0010\u0011\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0002¨\u0006\u0012"}, d2 = {"Lcom/bytedance/android/openlive/InternalLive;", "", "()V", "init", "", "liveContext", "Lcom/bytedance/android/openlive/LiveContext;", "initCallback", "Lcom/bytedance/android/live/base/api/ILiveInitCallbackWrapper;", "sdkConfigBuilder", "Lcom/bytedance/android/live/saas/middleware/BDLiveSdkConfig$Builder;", "hostServiceTransformer", "Lcom/bytedance/android/openlive/IHostServiceTransformer;", "initKaFeatureInfo", "initMiddleware", "initPlayer", "initTTSDK", "realInit", "live-host-integration-default_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class InternalLive {
    public static /* synthetic */ void init$default(InternalLive internalLive, LiveContext liveContext, ILiveInitCallbackWrapper iLiveInitCallbackWrapper, BDLiveSdkConfig.Builder builder, IHostServiceTransformer iHostServiceTransformer, int i, Object obj) {
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(iHostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 2) != 0) {
            iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.preCheckCast((Object) null, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 4) != 0) {
            builder = (BDLiveSdkConfig.Builder) ZeusTransformUtils.preCheckCast((Object) null, BDLiveSdkConfig.Builder.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        if ((i & 8) != 0) {
            iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.preCheckCast((Object) null, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        internalLive.init(liveContext, iLiveInitCallbackWrapper2, builder, iHostServiceTransformer2);
    }

    public final void init(LiveContext liveContext, ILiveInitCallbackWrapper initCallback, BDLiveSdkConfig.Builder sdkConfigBuilder, IHostServiceTransformer hostServiceTransformer) {
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(initCallback, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(hostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(liveContext, "liveContext");
        realInit(liveContext, iLiveInitCallbackWrapper, sdkConfigBuilder, iHostServiceTransformer);
    }

    static /* synthetic */ void realInit$default(InternalLive internalLive, LiveContext liveContext, ILiveInitCallbackWrapper iLiveInitCallbackWrapper, BDLiveSdkConfig.Builder builder, IHostServiceTransformer iHostServiceTransformer, int i, Object obj) {
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper2 = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(iLiveInitCallbackWrapper, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(iHostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i & 8) != 0) {
            iHostServiceTransformer2 = (IHostServiceTransformer) ZeusTransformUtils.preCheckCast((Object) null, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        internalLive.realInit(liveContext, iLiveInitCallbackWrapper2, builder, iHostServiceTransformer2);
    }

    private final void realInit(LiveContext liveContext, ILiveInitCallbackWrapper initCallback, BDLiveSdkConfig.Builder sdkConfigBuilder, IHostServiceTransformer hostServiceTransformer) {
        IBaseHostService iBaseHostService;
        ILiveInitCallbackWrapper iLiveInitCallbackWrapper = (ILiveInitCallbackWrapper) ZeusTransformUtils.wrapperContextForParams(initCallback, ILiveInitCallbackWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        IHostServiceTransformer iHostServiceTransformer = (IHostServiceTransformer) ZeusTransformUtils.wrapperContextForParams(hostServiceTransformer, IHostServiceTransformer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (liveContext == null) {
            if (iLiveInitCallbackWrapper != null) {
                iLiveInitCallbackWrapper.onLiveInitFailed("live context must not null");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new RuntimeException("live context must not null"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        if (!ZeusTransformUtils.instanceOf((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Application.class)) {
            if (iLiveInitCallbackWrapper != null) {
                iLiveInitCallbackWrapper.onLiveInitFailed("live context must be application");
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("live context must be application"), Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(context, Application.class)) {
            context = null;
        }
        Application application = (Application) ZeusTransformUtils.preCheckCast(context, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (application != null) {
            b.a(application);
        }
        HttpRequestInfo.injectCreate();
        NetworkClient.setDefault((NetworkClient) ZeusTransformUtils.preCheckCast(new DefaultNetworkClient(), NetworkClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        initMiddleware(sdkConfigBuilder, liveContext);
        if (!l.a(liveContext.getInitExtra() != null ? (String) ZeusTransformUtils.preCheckCast(r7.get("allow_lynx_init"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Room.USER_FROM_TIMELINE)) {
            Context context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (context2 != null) {
                LynxInitializer.initialize((Application) ZeusTransformUtils.preCheckCast(context2, Application.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), BDLiveSdk.getAppInfo().isDebug());
            } else {
                throw new u("null cannot be cast to non-null type android.app.Application");
            }
        }
        initTTSDK(liveContext);
        HostServiceImpl hostServiceImpl = new HostServiceImpl(liveContext);
        if (iHostServiceTransformer == null || (iBaseHostService = iHostServiceTransformer.transform((IBaseHostService) ZeusTransformUtils.preCheckCast(hostServiceImpl, IBaseHostService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) == null) {
            iBaseHostService = (IBaseHostService) ZeusTransformUtils.preCheckCast(hostServiceImpl, IBaseHostService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        TTLiveSDK.initialize(iBaseHostService, true);
        TTLiveSDK.delayInit();
        LiveSettingManager.INSTANCE.syncLiveSDKSettings((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        initKaFeatureInfo(liveContext);
        if (iLiveInitCallbackWrapper != null) {
            iLiveInitCallbackWrapper.onLiveInitFinish();
        }
    }

    private final void initKaFeatureInfo(LiveContext liveContext) {
        c cVar = com.bytedance.android.livesdk.ao.b.gL;
        l.b(cVar, "LivePluginProperties.LIVE_ALLOW_KA_FEATURE");
        JSONObject paramsExtraSettings = liveContext.getParamsExtraSettings();
        cVar.setValue(Boolean.valueOf(paramsExtraSettings != null ? paramsExtraSettings.optBoolean("allow_ka_feature", false) : false));
    }

    private final void initTTSDK(LiveContext liveContext) {
        new HostLiveCoreContext(liveContext.get$localTtSDKAppId(), liveContext.get$localTtSDKCertAssetsPath(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        new HostLivePlayerContext(liveContext.get$localTtSDKAppId(), liveContext.get$localTtSDKCertAssetsPath(), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    private final void initPlayer() {
        try {
            System.loadLibrary("ttmplayer");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private final void initMiddleware(BDLiveSdkConfig.Builder sdkConfigBuilder, LiveContext liveContext) {
        Boolean bool;
        BDLiveSdkConfig build;
        String str;
        String str2;
        String valueOf = String.valueOf(liveContext.get$localAid());
        String str3 = liveContext.get$localGeneralAppId();
        String str4 = liveContext.get$localPartner();
        String str5 = liveContext.get$localPartnerSecret();
        PartnerExtra partnerExtra = liveContext.getPartnerExtra();
        String str6 = (partnerExtra == null || (str2 = partnerExtra.originPartner) == null) ? "" : str2;
        PartnerExtra partnerExtra2 = liveContext.getPartnerExtra();
        e eVar = new e(true, valueOf, str3, str4, str5, str6, (partnerExtra2 == null || (str = partnerExtra2.originUUID) == null) ? "" : str);
        MethodChannelServiceWrapper provideMethodChannel = liveContext.provideMethodChannel();
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (provideMethodChannel != null) {
            try {
                map.put("pangle_plugin_version", String.valueOf(provideMethodChannel.invokeMethod("getPanglePluginVersion", ak.a())));
            } catch (Throwable unused) {
            }
        }
        Map<String, String> initExtra = liveContext.getInitExtra();
        boolean z = !l.a(initExtra != null ? (String) ZeusTransformUtils.preCheckCast(initExtra.get("allow_npth_init"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Room.USER_FROM_TIMELINE);
        JSONObject paramsExtraSettings = liveContext.getParamsExtraSettings();
        if (paramsExtraSettings != null) {
            z = paramsExtraSettings.optBoolean("allow_npth_init", z);
        }
        boolean z2 = z;
        Map<String, String> initExtra2 = liveContext.getInitExtra();
        boolean z3 = !l.a(initExtra2 != null ? (String) ZeusTransformUtils.preCheckCast(initExtra2.get("allow_apm_init"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Room.USER_FROM_TIMELINE);
        JSONObject paramsExtraSettings2 = liveContext.getParamsExtraSettings();
        if (paramsExtraSettings2 != null) {
            z3 = paramsExtraSettings2.optBoolean("allow_apm_init", z3);
        }
        boolean z4 = z3;
        Map<String, String> initExtra3 = liveContext.getInitExtra();
        boolean z5 = !l.a(initExtra3 != null ? (String) ZeusTransformUtils.preCheckCast(initExtra3.get("allow_vlog_init"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Room.USER_FROM_TIMELINE);
        JSONObject paramsExtraSettings3 = liveContext.getParamsExtraSettings();
        if (paramsExtraSettings3 != null) {
            z5 = paramsExtraSettings3.optBoolean("allow_vlog_init", z5);
        }
        boolean z6 = z5;
        Map<String, String> initExtra4 = liveContext.getInitExtra();
        boolean z7 = !l.a(initExtra4 != null ? (String) ZeusTransformUtils.preCheckCast(initExtra4.get("use_cronet"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Room.USER_FROM_TIMELINE);
        boolean z8 = false;
        try {
            SettingKey settingKey = LiveConfigSettingKeys.LIVE_TOB_BYPASS_OFFLINE_CHECK;
            l.b(settingKey, "LiveConfigSettingKeys.LI…_TOB_BYPASS_OFFLINE_CHECK");
            bool = (Boolean) ZeusTransformUtils.preCheckCast(settingKey.getValue(), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable unused2) {
            Log.i("live init", "initMiddleware: appLogConfig.isStopOnEnterBackground error");
            bool = false;
        }
        if (sdkConfigBuilder == null || (build = sdkConfigBuilder.build()) == null) {
            BDLiveSdkConfig.Builder aLogConfig = new BDLiveSdkConfig.Builder().utUidConfig(eVar).npthConfig(new NpthConfig(true, true, liveContext.get$localGeneralAppId(), map, z2)).accountConfig(new LoginConfig(liveContext.getUserId())).aLogConfig(new ALogConfig((ILogProtocol) null, true, true, liveContext.get$localDebug(), z6));
            AppLogConfig appLogConfig = new AppLogConfig((IAppLog) null, true, true, liveContext.get$localGeneralAppId(), liveContext.getHostPermission());
            try {
                Map<String, String> initExtra5 = liveContext.getInitExtra();
                if (l.a(initExtra5 != null ? (String) ZeusTransformUtils.preCheckCast(initExtra5.get("stop_applog_on_background"), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, "1")) {
                    SettingKey settingKey2 = LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH;
                    l.b(settingKey2, "LiveConfigSettingKeys.LIVE_TOB_FEATURE_SWITCH");
                    if (((as) ZeusTransformUtils.preCheckCast(settingKey2.getValue(), as.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).h() != 2) {
                        z8 = true;
                    }
                }
                appLogConfig.setStopOnEnterBackground(z8);
            } catch (Throwable unused3) {
                Log.i("live init", "initMiddleware: appLogConfig.isStopOnEnterBackground error");
            }
            BDLiveSdkConfig.Builder appLogConfig2 = aLogConfig.appLogConfig(appLogConfig);
            l.b(bool, "bypassOfflineCheck");
            build = appLogConfig2.networkConfig(new NetworkConfig((IRetrofitProvider) null, true, z7, true, bool.booleanValue())).frescoConfig(new FrescoConfig(true, true, liveContext.getNativeLibraryDir())).secConfig(new SecConfig((ISecSdk) null, true, true, liveContext.getMsSDKAppId(), liveContext.getHostPermission())).monitorConfig(new MonitorConfig((IMonitorReport) null, true, true, liveContext.get$localGeneralAppId(), z4)).setHostPermission(liveContext.getHostPermission()).build();
        }
        BDLiveSdk.initialize$default((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), build, (IAppInfo) ZeusTransformUtils.preCheckCast(new SecAppInfoWrapper((IAppInfo) ZeusTransformUtils.preCheckCast(new MiddlewareAppInfo(liveContext), IAppInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(liveContext.get$localContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), IAppInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false, 8, (Object) null);
        BDLiveSdk.doInitTask();
    }
}
