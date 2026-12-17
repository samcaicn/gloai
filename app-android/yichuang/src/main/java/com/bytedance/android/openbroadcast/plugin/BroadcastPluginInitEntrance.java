package com.bytedance.android.openbroadcast.plugin;

import android.app.Application;
import android.util.Log;
import android.util.Pair;
import com.apm.applog.a;
import com.bytedance.android.dy.saas.a.a.b;
import com.bytedance.android.dy.saas.a.a.c;
import com.bytedance.android.live.base.api.ILiveHostContextParamWrapper;
import com.bytedance.android.live.base.api.ILiveInitCallbackWrapper;
import com.bytedance.android.live.core.utils.ar;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.openbroadcast.broadcast.BroadcastAuth;
import com.bytedance.android.openbroadcast.broadcast.LiveRequestManager;
import com.bytedance.android.openbroadcast.broadcast.util.AppBackgroundState;
import com.bytedance.android.openbroadcast.broadcast.util.e;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.openbroadcast.plugin.auth.LiveAuthCallStub;
import com.bytedance.android.openbroadcast.wrapper.InitBroadcastListenerWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastInitConfigWrapper;
import com.bytedance.android.openbroadcast.wrapper.model.BroadcastPrivacyConfigWrapper;
import com.bytedance.android.openlive.IHostServiceTransformer;
import com.bytedance.android.openlive.Live;
import com.bytedance.android.openlive.LiveInitWrapper;
import com.bytedance.android.openlive.OpenLiveBackdoor;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.IDataObserver;
import com.bytedance.applog.server.Api;
import com.bytedance.geckox.Constants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: BroadcastPluginInitEntrance.kt */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001#B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0006H\u0002J\b\u0010\u0011\u001a\u00020\u000fH\u0002J@\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\u0016\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u00192\u0006\u0010\u001a\u001a\u00020\u001bH\u0003J\u0016\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001dJ\u0016\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u001a\u001a\u00020\u001bJ\u0012\u0010!\u001a\u00020\u000f2\b\u0010\"\u001a\u0004\u0018\u00010\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006@BX\u0086.¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/BroadcastPluginInitEntrance;", "", "()V", "LIVE_PLUGIN_PACKAGE_NAME", "", "<set-?>", "Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastInitConfigWrapper;", "broadcastInitConfig", "getBroadcastInitConfig", "()Lcom/bytedance/android/openbroadcast/wrapper/model/BroadcastInitConfigWrapper;", "lastInitTime", "", "materialManager", "Lcom/bytedance/android/dy/saas/paramsfetcher/material/LiveInitMaterialManager;", "checkPrivacy", "", MetadataParser.ParserState.START_CONFIG, "initAppLog", "initBroadcastInPlugin", "context", "Landroid/app/Application;", "appId", "builder", "Lcom/bytedance/android/live/base/api/ILiveHostContextParamWrapper$BuilderWrapper;", "initExtra", "", "liveInitCallback", "Lcom/bytedance/android/live/base/api/ILiveInitCallbackWrapper;", "initCallback", "Lcom/bytedance/android/openbroadcast/wrapper/InitBroadcastListenerWrapper;", "initLivePlugin", "param", "Lcom/bytedance/android/live/base/api/ILiveHostContextParamWrapper;", "onRegisterSuccess", "did", "LiveInitRunnable", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class BroadcastPluginInitEntrance {
    public static final BroadcastPluginInitEntrance INSTANCE = new BroadcastPluginInitEntrance();
    public static final String LIVE_PLUGIN_PACKAGE_NAME = "com.byted.broadcast.lite";
    private static BroadcastInitConfigWrapper broadcastInitConfig;
    private static volatile long lastInitTime;
    private static c materialManager;

    private BroadcastPluginInitEntrance() {
    }

    public final BroadcastInitConfigWrapper getBroadcastInitConfig() {
        BroadcastInitConfigWrapper broadcastInitConfigWrapper = broadcastInitConfig;
        if (broadcastInitConfigWrapper != null) {
            return broadcastInitConfigWrapper;
        }
        l.c("broadcastInitConfig");
        return null;
    }

    public final void initBroadcastInPlugin(BroadcastInitConfigWrapper config, final InitBroadcastListenerWrapper initCallback) {
        l.e(config, MetadataParser.ParserState.START_CONFIG);
        l.e(initCallback, "initCallback");
        broadcastInitConfig = config;
        try {
            Application application = config.getApplication();
            AppBackgroundState.a.a(application);
            checkPrivacy(config);
            ILiveHostContextParamWrapper.BuilderWrapper versionCode = new ILiveHostContextParamWrapper.BuilderWrapper().setAppName(application.getPackageName()).setChannel(config.getChannel()).setECHostAppId("1371").setVersion(config.getVersionName()).setVersionCode((int) config.getVersionCode());
            BroadcastPrivacyConfigWrapper privacyConfig = config.getPrivacyConfig();
            if (privacyConfig == null) {
                privacyConfig = new BroadcastPrivacyConfigWrapper();
            }
            ILiveHostContextParamWrapper.BuilderWrapper addHostInitExtra = versionCode.setHostPermission(new BroadcastHostPermission(privacyConfig)).addHostInitExtra(config.getInitExtra());
            initAppLog();
            String appId = config.getAppId();
            l.c(addHostInitExtra, "builder");
            initBroadcastInPlugin(application, appId, addHostInitExtra, config.getInitExtra(), new ILiveInitCallbackWrapper() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initBroadcastInPlugin$1
                public void onLiveInitFinish() {
                    final InitBroadcastListenerWrapper initBroadcastListenerWrapper = InitBroadcastListenerWrapper.this;
                    if (e.a()) {
                        initBroadcastListenerWrapper.onInitializeSuccess();
                    } else {
                        e.b(new Runnable() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initBroadcastInPlugin$1$onLiveInitFinish$$inlined$runInMainThread$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                InitBroadcastListenerWrapper.this.onInitializeSuccess();
                            }
                        });
                    }
                }

                public void onLiveInitFailed(final String errorMsg) {
                    final InitBroadcastListenerWrapper initBroadcastListenerWrapper = InitBroadcastListenerWrapper.this;
                    if (e.a()) {
                        initBroadcastListenerWrapper.onInitializeFail(errorMsg);
                    } else {
                        e.b(new Runnable() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initBroadcastInPlugin$1$onLiveInitFailed$$inlined$runInMainThread$1
                            @Override // java.lang.Runnable
                            public final void run() {
                                InitBroadcastListenerWrapper.this.onInitializeFail(errorMsg);
                            }
                        });
                    }
                }
            });
        } catch (Throwable th) {
            e.b(new Runnable() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initBroadcastInPlugin$$inlined$postRunInMainThread$1
                @Override // java.lang.Runnable
                public final void run() {
                    InitBroadcastListenerWrapper.this.onInitializeFail(th.getMessage());
                }
            });
            th.printStackTrace();
        }
    }

    private final void checkPrivacy(BroadcastInitConfigWrapper config) {
        boolean a;
        Map<String, String> initExtra = config.getInitExtra();
        boolean z = true;
        if (initExtra == null || initExtra.isEmpty()) {
            a = true;
        } else {
            boolean z2 = !l.a(Room.USER_FROM_TIMELINE, initExtra.get("can_use_oaid"));
            a = true ^ l.a(Room.USER_FROM_TIMELINE, initExtra.get("can_use_android_id"));
            z = z2;
        }
        BroadcastPrivacyConfigWrapper privacyConfig = config.getPrivacyConfig();
        if (privacyConfig == null) {
            if (!z) {
                a.b(false);
            }
            if (a) {
                return;
            }
            a.a(false);
            return;
        }
        if (!z) {
            privacyConfig.setCanUseOaId(false);
        }
        if (!a) {
            privacyConfig.setCanUseAndroidId(false);
        }
        if (!privacyConfig.getIsCanUseOaId()) {
            a.b(false);
        }
        if (privacyConfig.getIsCanUseAndroidId()) {
            return;
        }
        a.a(false);
    }

    private final void initAppLog() {
        AppLog.addDataObserver(new IDataObserver() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initAppLog$1
            @Override // com.bytedance.applog.IDataObserver
            public void onAbVidsChange(String vids, String extVids) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public void onRemoteAbConfigGet(boolean changed, JSONObject abConfig) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public void onRemoteConfigGet(boolean changed, JSONObject config) {
            }

            @Override // com.bytedance.applog.IDataObserver
            public void onIdLoaded(String did, String iid, String ssid) {
                BroadcastPluginInitEntrance.INSTANCE.onRegisterSuccess(iid);
            }

            @Override // com.bytedance.applog.IDataObserver
            public void onRemoteIdGet(boolean changed, String oldDid, String newDid, String oldIid, String newIid, String oldSsid, String newSsid) {
                BroadcastPluginInitEntrance.INSTANCE.onRegisterSuccess(newIid);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRegisterSuccess(String did) {
        LiveRequestManager.a.a(getBroadcastInitConfig().getAppId(), String.valueOf(getBroadcastInitConfig().getVersionCode()), getBroadcastInitConfig().getChannel(), did, getBroadcastInitConfig().getInitExtra());
    }

    private final void initBroadcastInPlugin(final Application context, String appId, final ILiveHostContextParamWrapper.BuilderWrapper builder, Map<String, String> initExtra, final ILiveInitCallbackWrapper liveInitCallback) {
        try {
            if (l.a(ar.a("debug.ttlive.toblog.enable"), "true")) {
                TTLogger.openDebugMode();
                com.bytedance.android.dy.saas.a.a.e.a();
            }
        } catch (Throwable unused) {
        }
        if (getBroadcastInitConfig().getIsDebug()) {
            TTLogger.openDebugMode();
            com.bytedance.android.dy.saas.a.a.e.a();
        }
        TTLogger.d("broadcast init : LivePluginInitEntrance init live start ~~~");
        synchronized (this) {
            if (System.currentTimeMillis() - lastInitTime < 10000) {
                TTLogger.d("broadcast init : initLiveInPlugin in 10s, skip");
                return;
            }
            lastInitTime = System.currentTimeMillis();
            ab abVar = ab.a;
            if (materialManager == null) {
                materialManager = new c();
            }
            String str = initExtra != null ? initExtra.get("tob_broadcast_ppe_channel") : null;
            String str2 = str;
            if (!(str2 == null || str2.length() == 0)) {
                HashMap hashMap = new HashMap();
                hashMap.put("x-tt-env", str);
                hashMap.put("x-use-ppe", "1");
                c cVar = materialManager;
                l.a(cVar);
                cVar.a(hashMap);
                OpenLiveBackdoor.setPpeValue(str);
            }
            c cVar2 = materialManager;
            l.a(cVar2);
            cVar2.a(appId, context, Live.INSTANCE.getMaterialDownloadPath(context), new b() { // from class: com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance$initBroadcastInPlugin$4
                public void onMaterialGet(com.bytedance.android.dy.saas.a.a.a aVar) {
                    if (aVar != null && aVar.i) {
                        TTLogger.d("broadcast init : on material get success ~~~");
                        JSONObject jSONObject = aVar.j;
                        String optString = jSONObject.optString("game_id", "");
                        String optString2 = jSONObject.optString("game_name", "");
                        BroadcastAuth.a.a(jSONObject.optBoolean("allow_open_live_data_scope"));
                        LiveRequestManager liveRequestManager = LiveRequestManager.a;
                        l.c(optString, "gameId");
                        liveRequestManager.a(optString);
                        LiveRequestManager liveRequestManager2 = LiveRequestManager.a;
                        String str3 = aVar.d;
                        l.c(str3, "params.clientKey");
                        liveRequestManager2.b(str3);
                        LiveRequestManager.a.c(String.valueOf(aVar.b));
                        com.bytedance.android.dy.saas.auth.DouyinAuthManager bVar = com.bytedance.android.dy.saas.auth.DouyinAuthManager.a;
                        Application application = context;
                        String str4 = aVar.d;
                        l.c(str4, "params.clientKey");
                        bVar.a(application, str4);
                        HashMap hashMap2 = new HashMap();
                        if (!aVar.j.optBoolean("enable_cover_setting", true)) {
                            hashMap2.put("enable_cover_setting", Room.USER_FROM_TIMELINE);
                        }
                        HashMap hashMap3 = hashMap2;
                        String optString3 = aVar.j.optString("game_app_id");
                        l.c(optString3, "params.extraSettings.optString(\"game_app_id\")");
                        hashMap3.put("game_app_id", optString3);
                        builder.addHostInitExtra(hashMap3);
                        Application application2 = context;
                        ILiveHostContextParamWrapper.BuilderWrapper builderWrapper = builder;
                        l.c(optString2, "gameName");
                        new BroadcastPluginInitEntrance.LiveInitRunnable(application2, builderWrapper, aVar, optString, optString2, liveInitCallback).run();
                        return;
                    }
                    TTLogger.d("broadcast init : on material get error : null or illegal");
                    liveInitCallback.onLiveInitFailed("broadcast init : on material get error : null or illegal");
                }

                public void materialGetFailed(String errorMsg) {
                    l.e(errorMsg, "errorMsg");
                    TTLogger.d("broadcast init : materialGetFailed : " + errorMsg);
                    liveInitCallback.onLiveInitFailed("broadcast init : materialGetFailed : " + errorMsg);
                }
            });
        }
    }

    public final void initLivePlugin(ILiveHostContextParamWrapper param, ILiveInitCallbackWrapper liveInitCallback) {
        l.e(param, "param");
        l.e(liveInitCallback, "liveInitCallback");
        try {
            Pair<ILiveHostContextParamWrapper, ILiveInitCallbackWrapper> wrap = LiveAuthCallStub.wrap(param, liveInitCallback, param.getRunInLiveProcess());
            IHostServiceTransformer transformer = LiveAuthCallStub.getTransformer();
            TTLogger.d("broadcast init : start call LiveInitWrapper init ...");
            LiveInitWrapper.initWithTransform((ILiveHostContextParamWrapper) wrap.first, (ILiveInitCallbackWrapper) wrap.second, transformer);
        } catch (Throwable th) {
            TTLogger.e("broadcast init : LiveInitWrapper init error");
            liveInitCallback.onLiveInitFailed("broadcast init : LiveInitWrapper init error : " + th);
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: BroadcastPluginInitEntrance.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0002\u0010\rJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/android/openbroadcast/plugin/BroadcastPluginInitEntrance$LiveInitRunnable;", "Ljava/lang/Runnable;", "context", "Landroid/app/Application;", "builder", "Lcom/bytedance/android/live/base/api/ILiveHostContextParamWrapper$BuilderWrapper;", Api.COL_PARAM, "Lcom/bytedance/android/dy/saas/paramsfetcher/material/ConfigParams;", "gameId", "", "gameName", "liveInitCallback", "Lcom/bytedance/android/live/base/api/ILiveInitCallbackWrapper;", "(Landroid/app/Application;Lcom/bytedance/android/live/base/api/ILiveHostContextParamWrapper$BuilderWrapper;Lcom/bytedance/android/dy/saas/paramsfetcher/material/ConfigParams;Ljava/lang/String;Ljava/lang/String;Lcom/bytedance/android/live/base/api/ILiveInitCallbackWrapper;)V", "run", "", "ds_broadcast_plugin_release"}, k = 1, mv = {1, 7, 1}, xi = Constants.EventMessageType.SubType.BLOCK_UPDATE_INTERCEPT)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class LiveInitRunnable implements Runnable {
        private final ILiveHostContextParamWrapper.BuilderWrapper builder;
        private final Application context;
        private final String gameId;
        private final String gameName;
        private final ILiveInitCallbackWrapper liveInitCallback;
        private final com.bytedance.android.dy.saas.a.a.a params;

        public LiveInitRunnable(Application application, ILiveHostContextParamWrapper.BuilderWrapper builderWrapper, com.bytedance.android.dy.saas.a.a.a aVar, String str, String str2, ILiveInitCallbackWrapper iLiveInitCallbackWrapper) {
            l.e(application, "context");
            l.e(builderWrapper, "builder");
            l.e(aVar, Api.COL_PARAM);
            l.e(str, "gameId");
            l.e(str2, "gameName");
            l.e(iLiveInitCallbackWrapper, "liveInitCallback");
            this.context = application;
            this.builder = builderWrapper;
            this.params = aVar;
            this.gameId = str;
            this.gameName = str2;
            this.liveInitCallback = iLiveInitCallbackWrapper;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.builder.setContext(this.context);
            this.builder.setAid((int) this.params.b);
            String str = this.params.h;
            if (str == null || str.length() == 0) {
                this.builder.setAppName(this.context.getPackageName());
            } else {
                this.builder.setAppName(this.params.h);
            }
            this.builder.setGeneralAppId(String.valueOf(this.params.a));
            this.builder.setTtSDKAppId(String.valueOf(this.params.c));
            this.builder.setTtSDKCertAssetsPath("file://" + this.params.f);
            this.builder.setClientKey(this.params.d);
            this.builder.setGameId(this.gameId);
            this.builder.setGameName(this.gameName);
            try {
                if (this.params.j == null) {
                    this.params.j = new JSONObject();
                }
                this.builder.setParamsExtraSettings(this.params.j);
            } catch (Throwable unused) {
                Log.i("broadcast init", "run: extraSettings error");
            }
            this.builder.setNativeLibraryDir(com.bytedance.android.dy.a.a.a(BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            this.builder.setCjAppId("");
            this.builder.setCjMerchantId("");
            ILiveHostContextParamWrapper build = this.builder.build();
            String channel = build.getChannel();
            if (channel == null || channel.length() == 0) {
                this.builder.setChannel("dk_update");
            }
            String eCHostAppId = build.getECHostAppId();
            if (eCHostAppId == null || eCHostAppId.length() == 0) {
                this.builder.setECHostAppId("1371");
            }
            if (build.getPartner() == null) {
                this.builder.setPartner("");
            }
            if (build.getPartnerSecret() == null) {
                this.builder.setPartnerSecret("");
            }
            BroadcastPluginInitEntrance broadcastPluginInitEntrance = BroadcastPluginInitEntrance.INSTANCE;
            ILiveHostContextParamWrapper build2 = this.builder.build();
            l.c(build2, "builder.build()");
            broadcastPluginInitEntrance.initLivePlugin(build2, this.liveInitCallback);
        }
    }
}
