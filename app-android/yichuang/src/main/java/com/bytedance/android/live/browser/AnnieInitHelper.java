package com.bytedance.android.live.browser;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Bundle;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.FragmentStateFulProvider;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.bridge.RegisterPolicy;
import com.bytedance.android.annie.api.bridge.ShareInfo;
import com.bytedance.android.annie.api.container.HybridFragment;
import com.bytedance.android.annie.bridge.ICalendarProvider;
import com.bytedance.android.annie.bridge.JSBridgeManager;
import com.bytedance.android.annie.c.fragment.AnnieFragment;
import com.bytedance.android.annie.config.CommonConfig;
import com.bytedance.android.annie.config.CommonParamsProvider;
import com.bytedance.android.annie.config.CompatConfig;
import com.bytedance.android.annie.config.DynamicConfigProvider;
import com.bytedance.android.annie.config.IWebViewDownloadProvider;
import com.bytedance.android.annie.config.WebConfig;
import com.bytedance.android.annie.monitor.web.AnnieMonitorWebViewEnv;
import com.bytedance.android.annie.param.GlobalPropsParams;
import com.bytedance.android.annie.param.IGlobalPropsExtService;
import com.bytedance.android.annie.param.IUserAgentExtService;
import com.bytedance.android.annie.resource.AnnieForestEnv;
import com.bytedance.android.annie.resource.AnnieGeckoConfig;
import com.bytedance.android.annie.resource.AnnieResourceInterceptor;
import com.bytedance.android.annie.resource.AnnieResourceServiceImpl;
import com.bytedance.android.annie.service.IAnnieService;
import com.bytedance.android.annie.service.ability.IAbilityProvider;
import com.bytedance.android.annie.service.ability.IScreenShotProvider;
import com.bytedance.android.annie.service.ability.StatusDataProvider;
import com.bytedance.android.annie.service.alog.IALogService;
import com.bytedance.android.annie.service.debug.AnnieDebugDelegate;
import com.bytedance.android.annie.service.debug.DebugTatPosition;
import com.bytedance.android.annie.service.debug.IDebugProviderService;
import com.bytedance.android.annie.service.expand.IExpandService;
import com.bytedance.android.annie.service.external.IExternalService;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.params.ILiveParamsService;
import com.bytedance.android.annie.service.prefetch.AnniePrefetch;
import com.bytedance.android.annie.service.qrcode.IAnnieDebugService;
import com.bytedance.android.annie.service.resource.IResourceService;
import com.bytedance.android.annie.service.scheme.ISchemeHandlerService;
import com.bytedance.android.annie.service.share.IShareService;
import com.bytedance.android.annie.service.xbridge.IXBridgeService;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.h;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.jsbridge.IPrefetchProcessor;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.android.live.browser.jsbridge.base.IResultCode;
import com.bytedance.android.live.browser.jsbridge.base.IResultModel;
import com.bytedance.android.live.browser.jsbridge.base.ResultCodeEnumSerializer;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.bytedance.android.live.core.monitor.LiveHybridMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.an;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.saas.middleware.BDLiveSdk;
import com.bytedance.android.live.saas.middleware.IAppInfo;
import com.bytedance.android.live.saas.middleware.applog.IAppLog;
import com.bytedance.android.livehostapi.TTLiveSDK;
import com.bytedance.android.livehostapi.business.depend.share.IShareCallback;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.SimpleShareCallback;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.depend.IHostAppMonitorListener;
import com.bytedance.android.livehostapi.foundation.depend.LiveCall;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.chatroom.i;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdkapi.depend.model.follow.FollowPair;
import com.bytedance.android.livesdkapi.jsb.ExternalJsBridgeMethodInjector;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.geckox.logger.DefaultLogger;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.logger.Logger;
import com.bytedance.geckox.net.INetWork;
import com.bytedance.ies.web.jsbridge2.e;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.FlowableConverter;
import io.reactivex.ObservableConverter;
import io.reactivex.Single;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.InputStream;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.w;
import kotlin.o;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: AnnieInitHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J,\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u001a\u0010\u0013\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015\u0018\u00010\u0014H\u0002J\u001e\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\u00172\u000e\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0019H\u0002J,\u0010\u001a\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0015\u0018\u00010\u00142\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u001eH\u0002J \u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020,H\u0002J(\u0010+\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\u0006\u0010-\u001a\u00020.2\u0006\u0010'\u001a\u00020(2\b\u0010/\u001a\u0004\u0018\u000100J\u0006\u00101\u001a\u00020,J\u0010\u00102\u001a\u00020,2\b\u00103\u001a\u0004\u0018\u000104J\b\u00105\u001a\u00020,H\u0002J,\u00106\u001a\u00020,2\u0006\u0010!\u001a\u00020\"2\b\u0010/\u001a\u0004\u0018\u0001002\b\u0010-\u001a\u0004\u0018\u00010.2\u0006\u0010'\u001a\u00020(H\u0002J\u0012\u00107\u001a\u00020,2\b\u00108\u001a\u0004\u0018\u000109H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006:"}, d2 = {"Lcom/bytedance/android/live/browser/AnnieInitHelper;", "", "()V", "isGeckoInit", "", "isInit", "()Z", "setInit", "(Z)V", "appendParam", "", "url", "convertHttpResponseToAnnieResponse", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "httpResponse", "Lcom/bytedance/android/livesdkapi/model/HttpResponse;", "convertListToNameValuePair", "", "Lcom/bytedance/android/live/base/model/NameValuePair;", "headers", "", "Landroid/util/Pair;", "convertLiveCallToAnnieCall", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "liveCall", "Lcom/bytedance/android/livehostapi/foundation/depend/LiveCall;", "convertNameValuePairToList", "createCommonConfig", "Lcom/bytedance/android/annie/config/CommonConfig;", "createCompatConfig", "Lcom/bytedance/android/annie/config/CompatConfig;", "createStatusDataProvider", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "jsBridgeService", "Lcom/bytedance/android/live/browser/IJsBridgeService;", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "createWebConfig", "Lcom/bytedance/android/annie/config/WebConfig;", "h5Service", "Lcom/bytedance/android/live/browser/IH5Service;", "getGeckoEnvType", "Lcom/bytedance/geckox/GeckoGlobalConfig$ENVType;", "initAnnieEnv", "", "lynxService", "Lcom/bytedance/android/live/browser/ILynxService;", "prefetchProcessor", "Lcom/bytedance/android/live/browser/jsbridge/IPrefetchProcessor;", "initAnnieGecko", "initGeckoGlobalConfig", "context", "Landroid/content/Context;", "registerAppListener", "registerService", "showHybridDevTool", "annieCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class AnnieInitHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final AnnieInitHelper f2400a = new AnnieInitHelper();

    /* renamed from: b, reason: collision with root package name */
    private static boolean f2401b;

    /* renamed from: c, reason: collision with root package name */
    private static boolean f2402c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$i */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class i<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        public static final i f2409a = new i();

        i() {
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Object call() {
            call();
            return kotlin.ab.a;
        }

        @Override // java.util.concurrent.Callable
        public final void call() {
            AnnieResourceInterceptor annieResourceInterceptor = AnnieResourceInterceptor.f1510a;
            AnnieGeckoConfig annieGeckoConfig = new AnnieGeckoConfig();
            annieGeckoConfig.a("saas");
            annieGeckoConfig.a(true);
            annieResourceInterceptor.a(annieGeckoConfig);
        }
    }

    private AnnieInitHelper() {
    }

    public static final /* synthetic */ StatusDataProvider a(AnnieInitHelper annieInitHelper, IJsBridgeService iJsBridgeService, IJSBridgeManager iJSBridgeManager, String str) {
        return annieInitHelper.a((IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite"), (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"), str);
    }

    public static final /* synthetic */ com.bytedance.android.annie.service.network.c a(AnnieInitHelper annieInitHelper, LiveCall liveCall) {
        return annieInitHelper.a((LiveCall<HttpResponse>) ZeusTransformUtils.wrapperContextForParams(liveCall, LiveCall.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ List a(AnnieInitHelper annieInitHelper, List list) {
        return annieInitHelper.a((List<Pair<String, String>>) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite"));
    }

    public final void a(IJsBridgeService iJsBridgeService, ILynxService iLynxService, IH5Service iH5Service, IPrefetchProcessor iPrefetchProcessor) {
        IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
        ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
        IH5Service iH5Service2 = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        IPrefetchProcessor iPrefetchProcessor2 = (IPrefetchProcessor) ZeusTransformUtils.wrapperContextForParams(iPrefetchProcessor, IPrefetchProcessor.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(iJsBridgeService2, "jsBridgeService");
        kotlin.jvm.internal.l.d(iLynxService2, "lynxService");
        kotlin.jvm.internal.l.d(iH5Service2, "h5Service");
        if (f2401b) {
            return;
        }
        d();
        iLynxService2.d();
        AnnieEnv.f1249c.update(f());
        AnnieEnv.f1249c.update(e());
        AnnieEnv.f1249c.update(a(iH5Service2));
        a(iJsBridgeService2, iPrefetchProcessor2, iLynxService2, iH5Service2);
        iJsBridgeService2.d();
        AnniePrefetch.a(AnniePrefetch.f1735a, null, 1, null);
        c();
        AnnieForestEnv.f1495a.a();
        f2401b = true;
    }

    public final void a(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (f2402c || context2 == null) {
            return;
        }
        IAppLog appLog = BDLiveSdk.appLog();
        String did = appLog != null ? appLog.getDid() : null;
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(did, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || charSequence.length() == 0) {
            return;
        }
        f2402c = true;
        GeckoGlobalConfig build = new GeckoGlobalConfig.Builder(context2).host("gecko.zijieapi.com").appVersion("1.0.0").appId(7060L).netStack((INetWork) ZeusTransformUtils.preCheckCast(new GeckoNetWork(), INetWork.class, "com.byted.broadcast.lite")).env(b()).deviceId(did).build();
        kotlin.jvm.internal.l.b(build, "GeckoGlobalConfig.Builde…\n                .build()");
        GeckoGlobalManager.inst().init(build);
        GeckoGlobalManager.inst().syncGlobalSettings();
        GeckoLogger.addLogger((Logger) ZeusTransformUtils.preCheckCast(new DefaultLogger(), Logger.class, "com.byted.broadcast.lite"));
    }

    private final GeckoGlobalConfig.ENVType b() {
        IAppInfo appInfo = BDLiveSdk.getAppInfo();
        if (appInfo.isBoe()) {
            return GeckoGlobalConfig.ENVType.BOE;
        }
        if (appInfo.isPPE()) {
            return GeckoGlobalConfig.ENVType.DEV;
        }
        return GeckoGlobalConfig.ENVType.PROD;
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0016J\u0010\u0010\f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0018\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u0016¨\u0006\u0013"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerAppListener$1$1", "Lcom/bytedance/android/livehostapi/foundation/depend/IHostAppMonitorListener;", "appEnterBackground", "", "background", "", "isRegister", "onActivityCreated", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$j */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class j implements IHostAppMonitorListener {
        public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void onActivityDestroyed(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void onActivityResumed(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
            kotlin.jvm.internal.l.d(outState, "outState");
        }

        public void onActivityStarted(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.l.d((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "activity");
        }

        j() {
        }

        public void appEnterBackground(boolean background, boolean isRegister) {
            if (isRegister) {
                return;
            }
            Annie.a(background);
        }
    }

    private final void c() {
        IHostApp iHostApp = (IHostApp) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostApp.class), IHostApp.class, "com.byted.broadcast.lite");
        if (iHostApp != null) {
            iHostApp.registerLiveLifeCycleListener((IHostAppMonitorListener) ZeusTransformUtils.preCheckCast(new j(), IHostAppMonitorListener.class, "com.byted.broadcast.lite"));
        }
    }

    private final void d() {
        if (AnnieEnv.f1249c.j()) {
            return;
        }
        AnnieEnv.a(AnnieEnv.f1249c, e(), null, null, 6, null);
    }

    public final void a() {
        d();
        AnnieEnv.f1249c.a(IExternalService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new LiveExternalService(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IAnnieNetworkService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new h(), IAnnieService.class, "com.byted.broadcast.lite"));
        Single.fromCallable((Callable) ZeusTransformUtils.preCheckCast(i.f2409a, Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).subscribe();
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000y\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JF\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\b2\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\n\u0018\u00010\bH\u0016JL\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016JL\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\nH\u0016J3\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u0012H\u0096\u0002JB\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0002\u0010\u0018J\u0014\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\bH\u0016J\b\u0010\u001a\u001a\u00020\u0005H\u0016J\b\u0010\u001b\u001a\u00020\u0005H\u0016J*\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\"H\u0016J\u001c\u0010#\u001a\u00020\u001d2\b\u0010$\u001a\u0004\u0018\u00010%2\b\u0010&\u001a\u0004\u0018\u00010'H\u0016JF\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010+H\u0016JU\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010,J`\u0010-\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u001a\u0010\u0007\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0013\u0018\u00010\u00122\b\u0010)\u001a\u0004\u0018\u00010\u00052\b\u0010*\u001a\u0004\u0018\u00010+2\u0006\u0010.\u001a\u00020/2\b\u00100\u001a\u0004\u0018\u00010\u0005H\u0016¨\u00061"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$initAnnieGecko$1", "Lcom/bytedance/android/annie/service/network/IAnnieNetworkService;", "doPost", "Ljava/io/InputStream;", "url", "", "contentType", "headers", "", "params", "", "downloadFile", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "addCommonPara", "", "maxLength", "", "", "Landroid/util/Pair;", "extraInfo", "downloadFileStreaming", "get", "addCommonParam", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "getCommonParams", "getHostDomain", "getNetworkAccessType", "handleFetchError", "", "view", "Landroid/view/View;", "method", "error", "", "handleStatusCodeInterception", "result", "Lcom/google/gson/JsonObject;", "context", "Landroid/content/Context;", "post", "mediaType", "body", "", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;[BLjava/lang/Boolean;)Lcom/bytedance/android/annie/service/network/AnnieCall;", "uploadFile", "length", "", "md5Stub", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$h */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class h implements IAnnieNetworkService {
        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public void handleStatusCodeInterception(JsonObject result, Context context) {
        }

        h() {
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> get(String str, List<Pair<String, String>> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return AnnieInitHelper.a(annieInitHelper, iNetworkService != null ? iNetworkService.get(str, AnnieInitHelper.a(AnnieInitHelper.f2400a, list2)) : null);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> get(String str, List<Pair<String, String>> list, Boolean bool) {
            LiveCall liveCall;
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            if (iNetworkService != null) {
                List a2 = AnnieInitHelper.a(AnnieInitHelper.f2400a, list2);
                if (bool == null) {
                    bool = true;
                }
                liveCall = iNetworkService.get(str, a2, bool);
            } else {
                liveCall = null;
            }
            return AnnieInitHelper.a(annieInitHelper, liveCall);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return AnnieInitHelper.a(annieInitHelper, iNetworkService != null ? iNetworkService.post(str, AnnieInitHelper.a(AnnieInitHelper.f2400a, list2), str2, bArr) : null);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> post(String str, List<Pair<String, String>> list, String str2, byte[] bArr, Boolean bool) {
            LiveCall liveCall;
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            if (iNetworkService != null) {
                List a2 = AnnieInitHelper.a(AnnieInitHelper.f2400a, list2);
                if (bool == null) {
                    bool = true;
                }
                liveCall = iNetworkService.post(str, a2, str2, bArr, bool);
            } else {
                liveCall = null;
            }
            return AnnieInitHelper.a(annieInitHelper, liveCall);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> downloadFile(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return AnnieInitHelper.a(annieInitHelper, iNetworkService != null ? iNetworkService.downloadFile(z, i, str, AnnieInitHelper.a(AnnieInitHelper.f2400a, list2), obj) : null);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> downloadFileStreaming(boolean z, int i, String str, List<Pair<String, String>> list, Object obj) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return AnnieInitHelper.a(annieInitHelper, iNetworkService != null ? iNetworkService.downloadFileStreaming(z, i, str, AnnieInitHelper.a(AnnieInitHelper.f2400a, list2), obj) : null);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> uploadFile(int i, String str, List<Pair<String, String>> list, String str2, byte[] bArr, long j, String str3) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return AnnieInitHelper.a(annieInitHelper, iNetworkService != null ? iNetworkService.uploadFile(i, str, AnnieInitHelper.a(AnnieInitHelper.f2400a, list2), str2, bArr, j, str3) : null);
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public String getNetworkAccessType() {
            String networkAccessType = NetworkUtils.getNetworkAccessType((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).context(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"));
            kotlin.jvm.internal.l.b(networkAccessType, "NetworkUtils.getNetworkA…).context()\n            )");
            Objects.requireNonNull(networkAccessType, "null cannot be cast to non-null type java.lang.String");
            String upperCase = networkAccessType.toUpperCase();
            kotlin.jvm.internal.l.c(upperCase, "(this as java.lang.String).toUpperCase()");
            return upperCase;
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public Map<String, String> getCommonParams() {
            Map<String, String> commonParams;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return (iNetworkService == null || (commonParams = iNetworkService.getCommonParams()) == null) ? (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite") : commonParams;
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public String getHostDomain() {
            String hostDomain;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            return (iNetworkService == null || (hostDomain = iNetworkService.getHostDomain()) == null) ? "" : hostDomain;
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public void handleFetchError(View view, String url, String method, Throwable error) {
            ILiveWebViewMonitorHelperWrapper webViewMonitorHelper;
            kotlin.jvm.internal.l.d(url, "url");
            kotlin.jvm.internal.l.d(method, "method");
            kotlin.jvm.internal.l.d(error, "error");
            com.bytedance.android.live.base.model.e.a aVar = (com.bytedance.android.live.base.model.e.a) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(error, com.bytedance.android.live.base.model.e.a.class) ? null : error, com.bytedance.android.live.base.model.e.a.class, "com.byted.broadcast.lite");
            int i = aVar != null ? aVar.f2184a : -1;
            if (view == null) {
                return;
            }
            if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
                IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
                if (iBrowserService == null || (webViewMonitorHelper = iBrowserService.webViewMonitorHelper()) == null) {
                    return;
                }
                webViewMonitorHelper.a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), url, method, i, error.getMessage());
                return;
            }
            IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            if (iBrowserService2 != null) {
                iBrowserService2.reportLynxFetchJsbError(view, url, method, i, error.getMessage());
            }
        }

        @Override // com.bytedance.android.annie.service.network.IAnnieNetworkService
        public InputStream doPost(String url, String contentType, Map<String, String> headers, Map<String, Object> params) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(headers, Map.class, "com.byted.broadcast.lite");
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(params, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(url, "url");
            InputStream doPost = ((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).doPost(url, contentType, map, map2);
            kotlin.jvm.internal.l.b(doPost, "ServiceManager.getServic…entType, headers, params)");
            return doPost;
        }
    }

    private final CommonConfig e() {
        CommonConfig commonConfig = new CommonConfig();
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        commonConfig.a(com.bytedance.android.livesdk.utils.k.a());
        commonConfig.a((Application) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.m.b.a(), "com.byted.broadcast.lite"), Application.class, "com.byted.broadcast.lite"));
        String appName = iHostContext.appName();
        if (appName == null) {
            appName = "";
        }
        commonConfig.a(appName);
        kotlin.jvm.internal.l.b(iHostContext, "hostService");
        String versionCode = iHostContext.getVersionCode();
        kotlin.jvm.internal.l.b(versionCode, "hostService.versionCode");
        commonConfig.b(versionCode);
        String channel = iHostContext.getChannel();
        kotlin.jvm.internal.l.b(channel, "hostService.channel");
        commonConfig.d(channel);
        commonConfig.a(iHostContext.appId());
        String versionName = iHostContext.getVersionName();
        kotlin.jvm.internal.l.b(versionName, "hostService.versionName");
        commonConfig.c(versionName);
        String serverDeviceId = iHostContext.getServerDeviceId();
        if (serverDeviceId == null) {
            serverDeviceId = "1";
        }
        commonConfig.e(serverDeviceId);
        commonConfig.b(iHostContext.isBoe());
        commonConfig.a((CommonParamsProvider) ZeusTransformUtils.preCheckCast(new c(), CommonParamsProvider.class, "com.byted.broadcast.lite"));
        commonConfig.a((DynamicConfigProvider) ZeusTransformUtils.preCheckCast(new d(), DynamicConfigProvider.class, "com.byted.broadcast.lite"));
        return commonConfig;
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0015\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003H\u0016¨\u0006\u0005"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$createCommonConfig$2", "Lcom/bytedance/android/annie/config/CommonParamsProvider;", "provide", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements CommonParamsProvider {
        c() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:92:0x026d, code lost:
        
            if (((java.lang.Boolean) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, java.lang.Boolean.class, "com.byted.broadcast.lite")).booleanValue() != false) goto L117;
         */
        @Override // com.bytedance.android.annie.config.CommonParamsProvider
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public java.util.Map<java.lang.String, java.lang.String> a() {
            /*
                Method dump skipped, instructions count: 638
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.AnnieInitHelper.c.a():java.util.Map");
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$createCommonConfig$3", "Lcom/bytedance/android/annie/config/DynamicConfigProvider;", "provide", "", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements DynamicConfigProvider {
        d() {
        }

        @Override // com.bytedance.android.annie.config.DynamicConfigProvider
        public Map<String, Object> a() {
            com.bytedance.android.livesdk.chatroom.i a2;
            com.bytedance.c.a.r o;
            com.bytedance.android.livesdk.chatroom.widget.f fVar;
            Rect a3;
            Map<String, Object> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Resources resources = an.getResources();
            kotlin.jvm.internal.l.b(resources, "ResUtil.getResources()");
            if (resources.getConfiguration().orientation != 2 && (a2 = i.a.a(com.bytedance.android.livesdk.chatroom.i.b, (com.bytedance.ies.sdk.widgets.a) null, 0L, 3, (Object) null)) != null && (o = a2.o()) != null && (fVar = (com.bytedance.android.livesdk.chatroom.widget.f) ZeusTransformUtils.preCheckCast(o.c(), com.bytedance.android.livesdk.chatroom.widget.f.class, "com.byted.broadcast.lite")) != null && (a3 = fVar.a()) != null) {
                if (!(an.a() - a3.bottom > 300)) {
                    a3 = null;
                }
                if (a3 != null) {
                    map.put("height_behind_player_widget", Integer.valueOf((an.a() - a3.bottom) + an.c()));
                }
            }
            return map;
        }
    }

    private final CompatConfig f() {
        CompatConfig compatConfig = new CompatConfig();
        compatConfig.a(String.valueOf(2114));
        compatConfig.a(com.bytedance.android.uicomponent.a.a.a());
        return compatConfig;
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$createWebConfig$1", "Lcom/bytedance/android/annie/monitor/web/AnnieMonitorWebViewEnv$IAddMonitorContext;", "addContext", "", "webView", "Landroid/webkit/WebView;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class g implements AnnieMonitorWebViewEnv.a {
        g() {
        }
    }

    private final WebConfig a(IH5Service iH5Service) {
        IH5Service iH5Service2 = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        AnnieMonitorWebViewEnv.f1444a.a();
        AnnieMonitorWebViewEnv.f1444a.a((AnnieMonitorWebViewEnv.a) ZeusTransformUtils.preCheckCast(new g(), AnnieMonitorWebViewEnv.a.class, "com.byted.broadcast.lite"));
        WebConfig webConfig = new WebConfig();
        webConfig.a((IWebViewDownloadProvider) ZeusTransformUtils.preCheckCast(new f(iH5Service2), IWebViewDownloadProvider.class, "com.byted.broadcast.lite"));
        return webConfig;
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016¨\u0006\u000f¸\u0006\u0000"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$createWebConfig$2$1", "Lcom/bytedance/android/annie/config/IWebViewDownloadProvider;", "onDownloadStart", "", "activity", "Landroid/app/Activity;", "webView", "Landroid/webkit/WebView;", "url", "", "userAgent", "contentDisposition", "mimeType", "contentLength", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f implements IWebViewDownloadProvider {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IH5Service f2408a;

        f(IH5Service iH5Service) {
            this.f2408a = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.config.IWebViewDownloadProvider
        public void a(Activity activity, WebView webView, String str, String str2, String str3, String str4, long j) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(activity2, "activity");
            kotlin.jvm.internal.l.d(webView, "webView");
            if (str != null) {
                TTLiveSDK.hostService().action().webViewDownload(activity2, webView, str, str2, str3, str4, j, this.f2408a.b(str));
            }
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009f\u0001\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J.\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\r0\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J,\u0010\u0010\u001a\u001e\u0012\u0004\u0012\u00020\u0004\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00120\u00110\u00032\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001fH\u0016J\u000e\u0010 \u001a\b\u0012\u0004\u0012\u00020\"0!H\u0016J\u001c\u0010#\u001a\u0004\u0018\u00010$2\u0006\u0010\u0013\u001a\u00020\u001f2\b\u0010%\u001a\u0004\u0018\u00010&H\u0016J\u0018\u0010'\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020)2\u0006\u0010%\u001a\u00020&H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0004H\u0016J\u0010\u0010/\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u001fH\u0016J\u0016\u00100\u001a\b\u0012\u0004\u0012\u0002010!2\u0006\u00102\u001a\u000203H\u0016¨\u00064"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$1", "Lcom/bytedance/android/annie/service/ability/IAbilityProvider;", "provideDefaultLegacyMethods", "", "", "Lcom/bytedance/ies/web/jsbridge/IJavaMethod;", "jsBridge2", "Lcom/bytedance/ies/web/jsbridge2/JsBridge2;", "registerPolicy", "Lcom/bytedance/android/annie/api/bridge/RegisterPolicy;", "provideDefaultStatefulMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "provideDefaultStatelessMethods", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "provideHostMethods", "", "provideStateFulFragmentMethods", "Lcom/bytedance/android/annie/api/bridge/FragmentStateFulProvider;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "fragment", "Landroidx/fragment/app/Fragment;", "providerCalendarMethod", "Lcom/bytedance/android/annie/bridge/ICalendarProvider;", "context", "Landroid/content/Context;", "providerClipScreenMethod", "view", "Landroid/view/View;", "providerJSBridgeDataConverter", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "providerLoginActionListener", "Lcom/bytedance/android/annie/api/container/HybridFragment;", "providerLynxJSBridgeListeners", "", "Lcom/bytedance/android/annie/monitor/ILynxMethodInvocationListener;", "providerScreenShot", "Lcom/bytedance/android/annie/service/ability/IScreenShotProvider;", "activity", "Landroid/app/Activity;", "providerShareRoom", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "providerStatusData", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "scheme", "providerUserActionListener", "providerWebViewJSBridgeListeners", "Lcom/bytedance/ies/web/jsbridge2/IMethodInvocationListener;", "webView", "Landroid/webkit/WebView;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$k */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class k implements IAbilityProvider {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IJsBridgeService f2410a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ ILynxService f2411b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ IH5Service f2412c;

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public void a(ShareInfo shareInfo, Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(shareInfo, "shareInfo");
            kotlin.jvm.internal.l.d(activity2, "activity");
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "userEvent", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "test"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class d<T> implements Predicate<com.bytedance.android.live.base.model.user.l> {

            /* renamed from: a, reason: collision with root package name */
            public static final d f2418a = new d();

            d() {
            }

            public /* synthetic */ boolean test(Object obj) {
                return a((com.bytedance.android.live.base.model.user.l) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.l.class, "com.byted.broadcast.lite"));
            }

            public final boolean a(com.bytedance.android.live.base.model.user.l lVar) {
                kotlin.jvm.internal.l.d(lVar, "userEvent");
                return lVar.c() == h.a.Login;
            }
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/live/base/model/user/UserEvent;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$e */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class e<T> implements Consumer<com.bytedance.android.live.base.model.user.l> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ HybridFragment f2419a;

            e(HybridFragment hybridFragment) {
                this.f2419a = hybridFragment;
            }

            public /* synthetic */ void accept(Object obj) {
                a((com.bytedance.android.live.base.model.user.l) ZeusTransformUtils.preCheckCast(obj, com.bytedance.android.live.base.model.user.l.class, "com.byted.broadcast.lite"));
            }

            public final void a(com.bytedance.android.live.base.model.user.l lVar) {
                try {
                    o.a aVar = kotlin.o.a;
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("code", "1");
                    jSONObject.put("args", jSONObject2);
                    this.f2419a.a("H5_loginStatus", (String) jSONObject);
                    kotlin.o.f(kotlin.ab.a);
                } catch (Throwable th) {
                    o.a aVar2 = kotlin.o.a;
                    kotlin.o.f(kotlin.p.a(th));
                }
            }
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$f */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class f<T> implements Consumer<Throwable> {

            /* renamed from: a, reason: collision with root package name */
            public static final f f2420a = new f();

            f() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", NotificationCompat.CATEGORY_EVENT, "Lcom/bytedance/android/livesdkapi/depend/model/follow/FollowPair;", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$i */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class i<T> implements Consumer<FollowPair> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ HybridFragment f2424a;

            i(HybridFragment hybridFragment) {
                this.f2424a = hybridFragment;
            }

            public /* synthetic */ void accept(Object obj) {
                a((FollowPair) ZeusTransformUtils.preCheckCast(obj, FollowPair.class, "com.byted.broadcast.lite"));
            }

            public final void a(FollowPair followPair) {
                Object f;
                if (followPair != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        o.a aVar = kotlin.o.a;
                        jSONObject.put("type", "follow");
                        jSONObject2.put("user_id", followPair.getUserId().toString());
                        String secUserId = followPair.getSecUserId();
                        jSONObject2.put("sec_user_id", secUserId != null ? secUserId.toString() : null);
                        jSONObject2.put("follow_status", followPair.getFollowStatus());
                        jSONObject.put("args", jSONObject2);
                        this.f2424a.a("H5_userStatusChange", (String) jSONObject);
                        f = kotlin.o.f(kotlin.ab.a);
                    } catch (Throwable th) {
                        o.a aVar2 = kotlin.o.a;
                        f = kotlin.o.f(kotlin.p.a(th));
                    }
                    kotlin.o.g(f);
                }
            }
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$j */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class j<T> implements Consumer<Throwable> {

            /* renamed from: a, reason: collision with root package name */
            public static final j f2425a = new j();

            j() {
            }

            public final void a(Throwable th) {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }
        }

        k(IJsBridgeService iJsBridgeService, ILynxService iLynxService, IH5Service iH5Service) {
            IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
            ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
            IH5Service iH5Service2 = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
            this.f2410a = iJsBridgeService2;
            this.f2411b = iLynxService2;
            this.f2412c = iH5Service2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public Map<String, e.b> a(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy) {
            kotlin.jvm.internal.l.d(registerPolicy, "registerPolicy");
            Map<String, e.b> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.putAll(IJsBridgeService.a.a(this.f2410a, yVar, null, 2, null));
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getStatefulMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> b(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy) {
            kotlin.jvm.internal.l.d(registerPolicy, "registerPolicy");
            Map<String, com.bytedance.ies.web.jsbridge2.f<?, ?>> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            map.putAll(this.f2410a.a(yVar, registerPolicy));
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getStatelessMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            return map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public Map<String, com.bytedance.ies.web.a.d> c(com.bytedance.ies.web.jsbridge2.y yVar, RegisterPolicy registerPolicy) {
            kotlin.jvm.internal.l.d(registerPolicy, "registerPolicy");
            Map<String, com.bytedance.ies.web.a.d> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(ExternalJsBridgeMethodInjector.INSTANCE.getLegacyMethodsProviders(), Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Iterator it2 = ((Map) ZeusTransformUtils.preCheckCast(((Function0) ZeusTransformUtils.preCheckCast(it.next(), Function0.class, "com.byted.broadcast.lite")).invoke(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it2.next(), Map.Entry.class, "com.byted.broadcast.lite");
                    map.put(entry.getKey(), entry.getValue());
                }
            }
            return map;
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public void a(com.bytedance.ies.web.jsbridge2.y yVar) {
            kotlin.jvm.internal.l.d(yVar, "jsBridge2");
            SettingKey settingKey = LiveConfigSettingKeys.JSB_ENABLE_HOST_METHOD_IMPORT;
            kotlin.jvm.internal.l.b(settingKey, "LiveConfigSettingKeys.JS…ENABLE_HOST_METHOD_IMPORT");
            Object value = settingKey.getValue();
            kotlin.jvm.internal.l.b(value, "LiveConfigSettingKeys.JS…_HOST_METHOD_IMPORT.value");
            if (!((Boolean) ZeusTransformUtils.preCheckCast(value, Boolean.class, "com.byted.broadcast.lite")).booleanValue() || yVar.a() == null) {
                return;
            }
            IHostWebView iHostWebView = (IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite");
            WebView a2 = yVar.a();
            if (a2 == null) {
                kotlin.jvm.internal.l.a();
            }
            kotlin.jvm.internal.l.b(a2, "jsBridge2.webView!!");
            com.bytedance.ies.web.jsbridge2.y yVar2 = (com.bytedance.ies.web.jsbridge2.y) ZeusTransformUtils.preCheckCast(iHostWebView.createJsBridge2((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a2.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), yVar), com.bytedance.ies.web.jsbridge2.y.class, "com.byted.broadcast.lite");
            if (yVar2 != null) {
                yVar.a("host", yVar2);
            }
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public StatusDataProvider a(IJSBridgeManager iJSBridgeManager, String str) {
            IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(iJSBridgeManager2, "jsBridgeManager");
            kotlin.jvm.internal.l.d(str, "scheme");
            return AnnieInitHelper.a(AnnieInitHelper.f2400a, this.f2410a, iJSBridgeManager2, str);
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public Map<String, FragmentStateFulProvider<? extends com.bytedance.ies.web.jsbridge2.e<?, ?>>> a(Fragment fragment) {
            kotlin.jvm.internal.l.d(fragment, "fragment");
            return this.f2410a.a(fragment);
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0002\u001a\u0002H\u0003\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¢\u0006\u0002\u0010\bJ\u001f\u0010\t\u001a\u00020\u0005\"\b\b\u0000\u0010\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u0002H\u0003H\u0016¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$1$providerJSBridgeDataConverter$1", "Lcom/bytedance/ies/web/jsbridge2/IDataConverter;", "fromRawData", "T", "data", "", "type", "Ljava/lang/reflect/Type;", "(Ljava/lang/String;Ljava/lang/reflect/Type;)Ljava/lang/Object;", "toRawData", "", "value", "(Ljava/lang/Object;)Ljava/lang/String;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c implements com.bytedance.ies.web.jsbridge2.o {
            c() {
            }

            public <T> T a(String str, Type type) {
                Type type2 = (Type) ZeusTransformUtils.wrapperContextForParams(type, Type.class, "com.byted.broadcast.lite");
                kotlin.jvm.internal.l.d(str, "data");
                kotlin.jvm.internal.l.d(type2, "type");
                return (T) GsonHelper.get().fromJson(str, type2);
            }

            public <T> String a(T t) {
                String json;
                kotlin.jvm.internal.l.d(t, "value");
                Class<?> cls = t.getClass();
                if (kotlin.jvm.internal.l.a(cls, JsonObject.class) || kotlin.jvm.internal.l.a(cls, JsonArray.class)) {
                    return t.toString();
                }
                if (kotlin.jvm.internal.l.a(cls, String.class)) {
                    return t.toString();
                }
                if (ZeusTransformUtils.instanceOf(t, IResultModel.class)) {
                    GsonBuilder builder = GsonHelper.builder();
                    builder.registerTypeHierarchyAdapter(IResultCode.class, new ResultCodeEnumSerializer());
                    json = builder.create().toJson(t);
                } else {
                    json = GsonHelper.get().toJson(t);
                }
                kotlin.jvm.internal.l.b(json, "if (value is IResultMode…                        }");
                return json;
            }
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public com.bytedance.ies.web.jsbridge2.o a() {
            return (com.bytedance.ies.web.jsbridge2.o) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.ies.web.jsbridge2.o.class, "com.byted.broadcast.lite");
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "provideMethod"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b implements e.b {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ View f2417b;

            b(View view) {
                this.f2417b = view;
            }

            public final com.bytedance.ies.web.jsbridge2.e<?, ?> provideMethod() {
                return k.this.f2410a.a(this.f2417b);
            }
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public e.b a(View view) {
            kotlin.jvm.internal.l.d(view, "view");
            return (e.b) ZeusTransformUtils.preCheckCast(new b(view), e.b.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public ICalendarProvider a(Context context, Fragment fragment) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(fragment, "fragment");
            w.d dVar = new w.d();
            PublishSubject create = PublishSubject.create();
            kotlin.jvm.internal.l.b(create, "PublishSubject.create<UtilPair<Int, IntArray>>()");
            dVar.a = create;
            return (ICalendarProvider) ZeusTransformUtils.preCheckCast(new a(this, context2, dVar, fragment), ICalendarProvider.class, "com.byted.broadcast.lite");
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J-\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\nH\u0016¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$1$providerCalendarMethod$1", "Lcom/bytedance/android/annie/bridge/ICalendarProvider;", "onRequestPermissionsResult", "", "requestCode", "", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "provide", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a implements ICalendarProvider {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ k f2413a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ Context f2414b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ w.d f2415c;
            final /* synthetic */ Fragment d;

            a(k kVar, Context context, w.d dVar, Fragment fragment) {
                Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
                this.f2413a = kVar;
                this.f2414b = ZeusTransformUtils.wrapperContext(context2, "com.byted.broadcast.lite");
                this.f2415c = dVar;
                this.d = fragment;
            }

            @Override // com.bytedance.android.annie.bridge.ICalendarProvider
            public e.b a() {
                return this.f2413a.f2412c.a(this.f2414b, (PublishSubject<Pair<Integer, int[]>>) ZeusTransformUtils.preCheckCast(this.f2415c.a, PublishSubject.class, "com.byted.broadcast.lite"), this.d);
            }

            @Override // com.bytedance.android.annie.bridge.ICalendarProvider
            public void a(int i, String[] strArr, int[] iArr) {
                kotlin.jvm.internal.l.d(strArr, "permissions");
                kotlin.jvm.internal.l.d(iArr, "grantResults");
                ((PublishSubject) ZeusTransformUtils.preCheckCast(this.f2415c.a, PublishSubject.class, "com.byted.broadcast.lite")).onNext(Pair.create(Integer.valueOf(i), iArr));
            }
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public void a(HybridFragment hybridFragment) {
            kotlin.jvm.internal.l.d(hybridFragment, "fragment");
            ((com.bytedance.android.live.core.rxutils.autodispose.y) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().m().as((ObservableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(hybridFragment, Fragment.class, "com.byted.broadcast.lite")), ObservableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.y.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new i(hybridFragment), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(j.f2425a, Consumer.class, "com.byted.broadcast.lite"));
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public void b(HybridFragment hybridFragment) {
            kotlin.jvm.internal.l.d(hybridFragment, "fragment");
            ((com.bytedance.android.live.core.rxutils.autodispose.v) ZeusTransformUtils.preCheckCast(((com.bytedance.android.live.user.b) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.user.b.class), com.bytedance.android.live.user.b.class, "com.byted.broadcast.lite")).user().i().onBackpressureLatest().filter((Predicate) ZeusTransformUtils.preCheckCast(d.f2418a, Predicate.class, "com.byted.broadcast.lite")).as((FlowableConverter) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.core.rxutils.autodispose.d.a((Fragment) ZeusTransformUtils.preCheckCast(hybridFragment, Fragment.class, "com.byted.broadcast.lite")), FlowableConverter.class, "com.byted.broadcast.lite")), com.bytedance.android.live.core.rxutils.autodispose.v.class, "com.byted.broadcast.lite")).a((Consumer) ZeusTransformUtils.preCheckCast(new e(hybridFragment), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(f.f2420a, Consumer.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$1$providerScreenShot$mOnScreenCaptureListener$1", "Lcom/bytedance/android/logsdk/collect/OnScreenCaptureListener;", "onChange", "", "filePath", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$h */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class h implements com.bytedance.android.logsdk.a.b {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ HybridFragment f2423a;

            h(HybridFragment hybridFragment) {
                this.f2423a = hybridFragment;
            }

            public void a(String str) {
                kotlin.jvm.internal.l.d(str, "filePath");
                this.f2423a.a("H5_screenShot", (String) new JSONObject());
            }
        }

        @Override // com.bytedance.android.annie.service.ability.IAbilityProvider
        public IScreenShotProvider a(HybridFragment hybridFragment, Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(hybridFragment, "fragment");
            w.d dVar = new w.d();
            dVar.a = (com.bytedance.android.logsdk.a.b) ZeusTransformUtils.preCheckCast(new h(hybridFragment), com.bytedance.android.logsdk.a.b.class, "com.byted.broadcast.lite");
            return (IScreenShotProvider) ZeusTransformUtils.preCheckCast(new g(activity2, dVar), IScreenShotProvider.class, "com.byted.broadcast.lite");
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$1$providerScreenShot$1", "Lcom/bytedance/android/annie/service/ability/IScreenShotProvider;", "provide", "", "visible", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$k$g */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class g implements IScreenShotProvider {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ Activity f2421a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ w.d f2422b;

            g(Activity activity, w.d dVar) {
                this.f2421a = ZeusTransformUtils.wrapperContext2Activity((Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite"), "com.byted.broadcast.lite");
                this.f2422b = dVar;
            }

            @Override // com.bytedance.android.annie.service.ability.IScreenShotProvider
            public void a(boolean z) {
                Activity activity = this.f2421a;
                if (activity != null) {
                    if (z) {
                        ((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.logsdk.a.c.a, Map.class, "com.byted.broadcast.lite")).put(this.f2421a, (com.bytedance.android.logsdk.a.b) ZeusTransformUtils.preCheckCast(this.f2422b.a, com.bytedance.android.logsdk.a.b.class, "com.byted.broadcast.lite"));
                        com.bytedance.android.logsdk.a.c.b.a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"));
                    } else {
                        ((Map) ZeusTransformUtils.preCheckCast(com.bytedance.android.logsdk.a.c.a, Map.class, "com.byted.broadcast.lite")).put(this.f2421a, null);
                        com.bytedance.android.logsdk.a.c.b.b((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"));
                    }
                }
            }
        }
    }

    private final void a(IJsBridgeService iJsBridgeService, IPrefetchProcessor iPrefetchProcessor, ILynxService iLynxService, IH5Service iH5Service) {
        IJsBridgeService iJsBridgeService2 = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
        ILynxService iLynxService2 = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
        IH5Service iH5Service2 = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        AnnieEnv.f1249c.a(IResourceService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new AnnieResourceServiceImpl(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IAbilityProvider.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new k(iJsBridgeService2, iLynxService2, iH5Service2), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(ILiveParamsService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new n(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IGlobalPropsExtService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new o(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IUserAgentExtService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new p(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(ISchemeHandlerService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new q(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IALogService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new r(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IShareService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new s(), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IXBridgeService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new t(iJsBridgeService2), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieDebugDelegate.f1717a.a(DebugTatPosition.TOP_LEFT, (IDebugProviderService) ZeusTransformUtils.preCheckCast(new u(), IDebugProviderService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IAnnieDebugService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new l(iLynxService2), IAnnieService.class, "com.byted.broadcast.lite"));
        AnnieEnv.f1249c.a(IExpandService.class, (IAnnieService) ZeusTransformUtils.preCheckCast(new m(iH5Service2), IAnnieService.class, "com.byted.broadcast.lite"));
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J6\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$2", "Lcom/bytedance/android/annie/service/params/ILiveParamsService;", "getLiveCommonParams", "", "params", "Lcom/bytedance/android/annie/param/GlobalPropsParams;", "context", "Landroid/content/Context;", "originSchema", "", "checkPermission", "", "url", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$n */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class n implements ILiveParamsService {
        n() {
        }

        @Override // com.bytedance.android.annie.service.params.ILiveParamsService
        public void a(GlobalPropsParams globalPropsParams, Context context, String str, boolean z, String str2) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(globalPropsParams, "params");
            AnnieParamUtil.a(globalPropsParams, context2, str, z, str2);
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0002\u001a\u00020\u00032\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$3", "Lcom/bytedance/android/annie/param/IGlobalPropsExtService;", "addExtData", "", "data", "", "", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$o */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class o implements IGlobalPropsExtService {
        o() {
        }

        @Override // com.bytedance.android.annie.param.IGlobalPropsExtService
        public void a(Map<String, Object> map) {
            Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(map2, "data");
            IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
            map2.put("is_live_saas", true);
            map2.put("webcast_version", String.valueOf(2114));
            if (iHostContext != null) {
                map2.put("saas_webcast_app_id", String.valueOf(BDLiveSdk.getAppInfo().appId()));
                map2.put("ecom_host_appid", iHostContext.ecHostAppId());
                map2.put("fe_param_extra", iHostContext.getFEParamExtra());
            }
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$4", "Lcom/bytedance/android/annie/param/IUserAgentExtService;", "getUserAgentExtParams", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$p */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class p implements IUserAgentExtService {
        p() {
        }

        @Override // com.bytedance.android.annie.param.IUserAgentExtService
        public String a() {
            String str = " WebcastEnv/SaaS.2114 webcast_AppId/" + ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).appId();
            String ecHostAppId = ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).ecHostAppId();
            if (!StringUtils.isEmpty(ecHostAppId)) {
                str = str + " ecom_host_appid/" + ecHostAppId;
            }
            IService a2 = com.bytedance.android.live.m.e.a(IHostContext.class);
            kotlin.jvm.internal.l.b(a2, "ServiceManager.getServic…ss.java\n                )");
            Map fEParamExtra = ((IHostContext) ZeusTransformUtils.preCheckCast(a2, IHostContext.class, "com.byted.broadcast.lite")).getFEParamExtra();
            if (fEParamExtra != null) {
                Iterator it = fEParamExtra.keySet().iterator();
                while (it.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                    String str3 = (String) ZeusTransformUtils.preCheckCast(fEParamExtra.get(str2), String.class, "com.byted.broadcast.lite");
                    if (!StringUtils.isEmpty(str2) && !StringUtils.isEmpty(str3)) {
                        str = str + ' ' + str2 + '/' + str3;
                    }
                }
            }
            return str;
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$5", "Lcom/bytedance/android/annie/service/scheme/ISchemeHandlerService;", "handle", "", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$q */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class q implements ISchemeHandlerService {
        q() {
        }

        @Override // com.bytedance.android.annie.service.scheme.ISchemeHandlerService
        public boolean a(Context context, Uri uri) {
            Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(context2, "context");
            kotlin.jvm.internal.l.d(uri, "uri");
            return ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).actionHandler().handle(context2, uri);
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016J\u001c\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0018\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$6", "Lcom/bytedance/android/annie/service/alog/IALogService;", "e", "", "tag", "", NotificationCompat.CATEGORY_MESSAGE, "throwable", "", "i", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$r */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class r implements IALogService {
        r() {
        }

        @Override // com.bytedance.android.annie.service.alog.IALogService
        public void a(String str, String str2) {
            kotlin.jvm.internal.l.d(str, "tag");
            kotlin.jvm.internal.l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
            com.bytedance.android.live.core.b.a.e(str, str2);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", str);
            LiveHybridMonitor.a("annie", null, null, "AnnieEnv.registerService#e(tag: String, msg: String)", 1, str2, jSONObject, 6, null);
        }

        @Override // com.bytedance.android.annie.service.alog.IALogService
        public void a(String str, Throwable th) {
            String str2;
            com.bytedance.android.live.core.b.a.b(str, th);
            if (th == null || (str2 = th.getMessage()) == null) {
                str2 = "";
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tag", str);
            LiveHybridMonitor.a("annie", null, null, "AnnieEnv.registerService#e(tag: String?, throwable: Throwable?)", 1, str2, jSONObject, 6, null);
        }

        @Override // com.bytedance.android.annie.service.alog.IALogService
        public void b(String str, String str2) {
            kotlin.jvm.internal.l.d(str, "tag");
            kotlin.jvm.internal.l.d(str2, NotificationCompat.CATEGORY_MESSAGE);
            com.bytedance.android.live.core.b.a.c(str, str2);
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$7", "Lcom/bytedance/android/annie/service/share/IShareService;", "share", "", "shareInfo", "Lcom/bytedance/android/annie/api/bridge/ShareInfo;", "activity", "Landroid/app/Activity;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$s */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class s implements IShareService {
        s() {
        }

        @Override // com.bytedance.android.annie.service.share.IShareService
        public void a(ShareInfo shareInfo, Activity activity) {
            Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(shareInfo, "shareInfo");
            kotlin.jvm.internal.l.d(activity2, "activity");
            if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(shareInfo.getF949b(), CharSequence.class, "com.byted.broadcast.lite"))) {
                return;
            }
            ShareParams.Builder buildShareScene = ShareParams.buildShareScene(ShareScene.H5);
            kotlin.jvm.internal.l.b(buildShareScene, "ShareParams.buildShareScene(ShareScene.H5)");
            ((com.bytedance.android.live.room.m) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(com.bytedance.android.live.room.m.class), com.bytedance.android.live.room.m.class, "com.byted.broadcast.lite")).share().a(activity2, buildShareScene.setUrl(AnnieInitHelper.f2400a.a(shareInfo.getF949b())).setDescription(shareInfo.getF950c()).setImageUrl(shareInfo.getD()).setTitle(shareInfo.getF948a()).build(), (IShareCallback) ZeusTransformUtils.preCheckCast(new a(), IShareCallback.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: AnnieInitHelper.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0018\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$7$share$1", "Lcom/bytedance/android/livehostapi/business/depend/share/SimpleShareCallback;", "onFail", "", "throwable", "", "onSuccess", "platform", "", "shareType", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.a$s$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a extends SimpleShareCallback {
            public void onFail(Throwable throwable) {
                kotlin.jvm.internal.l.d(throwable, "throwable");
            }

            public void onSuccess(String platform, String shareType) {
                kotlin.jvm.internal.l.d(platform, "platform");
                kotlin.jvm.internal.l.d(shareType, "shareType");
            }

            a() {
            }
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$8", "Lcom/bytedance/android/annie/service/xbridge/IXBridgeService;", "registerXBridgeMethods", "", "jsBridgeManager", "Lcom/bytedance/android/annie/bridge/JSBridgeManager;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$t */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class t implements IXBridgeService {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IJsBridgeService f2428a;

        t(IJsBridgeService iJsBridgeService) {
            this.f2428a = (IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.xbridge.IXBridgeService
        public void a(JSBridgeManager jSBridgeManager) {
            kotlin.jvm.internal.l.d(jSBridgeManager, "jsBridgeManager");
            this.f2428a.a((IJSBridgeManager) ZeusTransformUtils.preCheckCast(jSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"));
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000C\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\tH\u0016J\u0018\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0012\u0010\u0011\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\"\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u0016J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016¨\u0006\u001b"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$9", "Lcom/bytedance/android/annie/service/debug/IDebugProviderService;", "getTagName", "", "onBridgeCallback", "", "data", "Lorg/json/JSONObject;", "jsbCall", "Lcom/bytedance/ies/web/jsbridge2/Js2JavaCall;", "onBridgeInvoke", NotificationCompat.CATEGORY_CALL, "onClickTag", "context", "Landroid/content/Context;", "annieCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "onCreate", "baseHybridParamVo", "Lcom/bytedance/android/annie/scheme/vo/BaseHybridParamVo;", "onEvaluateJavascript", "cmd", "callback", "Landroid/webkit/ValueCallback;", "onLoadUrl", "url", "onRelease", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$u */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class u implements IDebugProviderService {
        u() {
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0005H\u0016J\u0012\u0010\u0007\u001a\u00020\u00032\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\fH\u0016¨\u0006\r"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$10", "Lcom/bytedance/android/annie/service/qrcode/IAnnieDebugService;", "enableDevToolDebug", "", "enable", "", "isDevToolDebug", "showOldDevTool", "annieCard", "Lcom/bytedance/android/annie/card/AnnieCard;", "startScanQRCode", "context", "Landroid/content/Context;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$l */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class l implements IAnnieDebugService {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ ILynxService f2426a;

        l(ILynxService iLynxService) {
            this.f2426a = (ILynxService) ZeusTransformUtils.wrapperContextForParams(iLynxService, ILynxService.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016¨\u0006\u0004"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$registerService$11", "Lcom/bytedance/android/annie/service/expand/IExpandService;", "provideFragment", "Lcom/bytedance/android/annie/container/fragment/AnnieFragment;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$m */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class m implements IExpandService {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IH5Service f2427a;

        m(IH5Service iH5Service) {
            this.f2427a = (IH5Service) ZeusTransformUtils.wrapperContextForParams(iH5Service, IH5Service.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.expand.IExpandService
        public AnnieFragment a() {
            return this.f2427a.d();
        }
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$convertLiveCallToAnnieCall$1", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "cancel", "", "execute", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ LiveCall f2403a;

        a(LiveCall liveCall) {
            this.f2403a = (LiveCall) ZeusTransformUtils.wrapperContextForParams(liveCall, LiveCall.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.network.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.bytedance.android.annie.service.network.f a() {
            AnnieInitHelper annieInitHelper = AnnieInitHelper.f2400a;
            Object execute = this.f2403a.execute();
            kotlin.jvm.internal.l.b(execute, "liveCall.execute()");
            return annieInitHelper.a((HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite"));
        }
    }

    private final com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> a(LiveCall<HttpResponse> liveCall) {
        LiveCall liveCall2 = (LiveCall) ZeusTransformUtils.wrapperContextForParams(liveCall, LiveCall.class, "com.byted.broadcast.lite");
        if (liveCall2 != null) {
            return (com.bytedance.android.annie.service.network.c) ZeusTransformUtils.preCheckCast(new a(liveCall2), com.bytedance.android.annie.service.network.c.class, "com.byted.broadcast.lite");
        }
        return (com.bytedance.android.annie.service.network.c) ZeusTransformUtils.preCheckCast(new b(), com.bytedance.android.annie.service.network.c.class, "com.byted.broadcast.lite");
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0002H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$convertLiveCallToAnnieCall$2", "Lcom/bytedance/android/annie/service/network/AnnieCall;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "cancel", "", "execute", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements com.bytedance.android.annie.service.network.c<com.bytedance.android.annie.service.network.f> {
        b() {
        }

        @Override // com.bytedance.android.annie.service.network.c
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public com.bytedance.android.annie.service.network.f a() {
            return new com.bytedance.android.annie.service.network.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final com.bytedance.android.annie.service.network.f a(HttpResponse httpResponse) {
        com.bytedance.android.annie.service.network.f fVar = new com.bytedance.android.annie.service.network.f();
        fVar.a(httpResponse.getBody());
        fVar.a(b(httpResponse.getHeaders()));
        fVar.c(httpResponse.getMimeType());
        fVar.a(httpResponse.getReason());
        fVar.a(httpResponse.getStatusCode());
        fVar.a(httpResponse.getStream());
        fVar.d(httpResponse.getUrl());
        return fVar;
    }

    private final List<com.bytedance.android.live.base.model.e> a(List<Pair<String, String>> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        List<com.bytedance.android.live.base.model.e> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
            list3.add(new com.bytedance.android.live.base.model.e((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite")));
        }
        return list3;
    }

    private final List<Pair<String, String>> b(List<? extends com.bytedance.android.live.base.model.e> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        if (list2 == null) {
            return null;
        }
        List<Pair<String, String>> list3 = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
            list3.add(new Pair<>(eVar.a(), eVar.b()));
        }
        return list3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String a(String str) {
        if (kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return str;
        }
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        buildUpon.appendQueryParameter("__live_platform__", "webcast");
        String uri = buildUpon.build().toString();
        kotlin.jvm.internal.l.b(uri, "builder.build().toString()");
        return uri;
    }

    /* compiled from: AnnieInitHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000/\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0003H\u0016J.\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\fH\u0016J\b\u0010\r\u001a\u00020\u0007H\u0016¨\u0006\u000e"}, d2 = {"com/bytedance/android/live/browser/AnnieInitHelper$createStatusDataProvider$1", "Lcom/bytedance/android/annie/service/ability/StatusDataProvider;", "getCurrentStatusData", "", "", "", "observeWith", "", "url", "initialProps", "Lorg/json/JSONArray;", "stateSubscriber", "Lkotlin/Function1;", "release", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements StatusDataProvider {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IStateObservingService.c f2407a;

        @Override // com.bytedance.android.annie.service.ability.StatusDataProvider
        public void a(String str, JSONArray jSONArray, Function1<? super String, kotlin.ab> function1) {
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "url");
            kotlin.jvm.internal.l.d(function12, "stateSubscriber");
        }

        e(IStateObservingService.c cVar) {
            this.f2407a = (IStateObservingService.c) ZeusTransformUtils.wrapperContextForParams(cVar, IStateObservingService.c.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.annie.service.ability.StatusDataProvider
        public Map<String, Object> a() {
            return aa.a(this.f2407a.a());
        }

        @Override // com.bytedance.android.annie.service.ability.StatusDataProvider
        public void b() {
            this.f2407a.b();
        }
    }

    private final StatusDataProvider a(IJsBridgeService iJsBridgeService, IJSBridgeManager iJSBridgeManager, String str) {
        return (StatusDataProvider) ZeusTransformUtils.preCheckCast(new e(((IJsBridgeService) ZeusTransformUtils.wrapperContextForParams(iJsBridgeService, IJsBridgeService.class, "com.byted.broadcast.lite")).a(str, (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite"))), StatusDataProvider.class, "com.byted.broadcast.lite");
    }
}
