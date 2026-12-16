package com.bytedance.android.monitorV2.webview;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.dataprocessor.DataProcessorManager;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelperImpl;
import com.bytedance.android.monitorV2.webview.c;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.bytedance.e.b.a;
import com.bytedance.ies.xelement.LynxVideoManagerLite;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.jvm.internal.z;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: WebViewDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0002rsB\u001b\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0018\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\t2\u0006\u00101\u001a\u00020\tH\u0016J\u001a\u00102\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u00010\t2\u0006\u00104\u001a\u00020\u0014H\u0016J\u0016\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020\t2\u0006\u00107\u001a\u00020\tJ\u0010\u00108\u001a\u00020/2\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020/H\u0002J\u0010\u0010<\u001a\u00020/2\u0006\u0010=\u001a\u00020\tH\u0016J\u0006\u0010>\u001a\u00020?J\b\u0010@\u001a\u0004\u0018\u00010AJ\b\u0010B\u001a\u0004\u0018\u00010CJ\u0012\u0010D\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140EJ\b\u0010F\u001a\u0004\u0018\u00010!J\b\u0010G\u001a\u0004\u0018\u00010\u0004J\b\u0010H\u001a\u00020\tH\u0002J\b\u0010I\u001a\u00020/H\u0002J\u001a\u0010J\u001a\u00020/2\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010?H\u0016J\u0010\u0010N\u001a\u00020/2\u0006\u0010O\u001a\u00020PH\u0016J\b\u0010Q\u001a\u00020\u0017H\u0002J\b\u0010R\u001a\u00020\u0017H\u0002J\u0006\u0010S\u001a\u00020\u0017J\u0010\u0010T\u001a\u00020/2\b\u0010M\u001a\u0004\u0018\u00010?J\u0010\u0010U\u001a\u00020/2\u0006\u0010V\u001a\u00020\u0019H\u0002J\u0010\u0010W\u001a\u00020\u00172\u0006\u0010X\u001a\u00020\tH\u0002J\u0018\u0010Y\u001a\u00020/2\u0006\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u001cH\u0002J\b\u0010\\\u001a\u00020/H\u0016J\b\u0010]\u001a\u00020/H\u0002J\b\u0010^\u001a\u00020/H\u0016J\b\u0010_\u001a\u00020/H\u0002J\b\u0010`\u001a\u00020/H\u0016J\u0010\u0010a\u001a\u00020/2\u0006\u0010X\u001a\u00020\tH\u0016J\u0010\u0010b\u001a\u00020/2\u0006\u0010X\u001a\u00020\tH\u0016J\u0010\u0010c\u001a\u00020/2\u0006\u0010K\u001a\u00020LH\u0016J\u0010\u0010d\u001a\u00020/2\u0006\u0010e\u001a\u00020\u0014H\u0016J\b\u0010f\u001a\u00020/H\u0016J\b\u0010g\u001a\u00020/H\u0016J\b\u0010h\u001a\u00020/H\u0002J\u0010\u0010i\u001a\u00020/2\u0006\u0010j\u001a\u00020kH\u0016J(\u0010l\u001a\u00020/2\u0006\u0010m\u001a\u00020\t2\u0006\u0010n\u001a\u00020\t2\u0006\u0010o\u001a\u00020\t2\u0006\u0010p\u001a\u00020\tH\u0016J\u0006\u0010q\u001a\u00020/R\u000e\u0010\b\u001a\u00020\tX\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0018\u00010\u000bR\u00020\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\f\u001a\u0004\u0018\u00010\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0018\u001a\u001e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a0\u0013j\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u001b\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c0\u0013j\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u001c`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u00020#X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001c\u0010(\u001a\u0004\u0018\u00010\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006t"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;", "Lcom/bytedance/android/monitorV2/webview/base/IWebViewLifeCycle;", "webViewRef", "Ljava/lang/ref/WeakReference;", "Landroid/webkit/WebView;", "webViewMonitorHelperImpl", "Lcom/bytedance/android/monitorV2/webview/WebViewMonitorHelperImpl;", "(Ljava/lang/ref/WeakReference;Lcom/bytedance/android/monitorV2/webview/WebViewMonitorHelperImpl;)V", "TAG", "", "autoReportListener", "Lcom/bytedance/android/monitorV2/webview/WebViewDataManager$OnAutoReportListener;", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "getConfig", "()Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "config$delegate", "Lkotlin/Lazy;", "extraEventInfo", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "finalDetected", "", "lifeDateMap", "Lcom/bytedance/android/monitorV2/webview/WebViewLifeState;", "Lcom/bytedance/android/monitorV2/webview/WebViewLifeData;", "loadTimeMap", "", "loadUrlCount", "mainHandler", "Landroid/os/Handler;", "navigationManager", "Lcom/bytedance/android/monitorV2/webview/NavigationDataManager;", "switchConfig", "Lcom/bytedance/android/monitorV2/hybridSetting/entity/SwitchConfig;", "getSwitchConfig", "()Lcom/bytedance/android/monitorV2/hybridSetting/entity/SwitchConfig;", "setSwitchConfig", "(Lcom/bytedance/android/monitorV2/hybridSetting/entity/SwitchConfig;)V", "webViewLifeState", "getWebViewLifeState", "()Lcom/bytedance/android/monitorV2/webview/WebViewLifeState;", "setWebViewLifeState", "(Lcom/bytedance/android/monitorV2/webview/WebViewLifeState;)V", "webViewVersion", "addContext", "", Api.KEY_ENCRYPT_RESP_KEY, "value", "addExtraEventInfo", "type", "state", LynxVideoManagerLite.COVER, "json", "eventType", "customReport", "customEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "finalDetect", "forceReport", "reportType", "generateWebViewNativeBase", "Lorg/json/JSONObject;", "getContainerBase", "Lcom/bytedance/android/monitorV2/entity/ContainerCommon;", "getContainerInfo", "Lcom/bytedance/android/monitorV2/entity/ContainerInfo;", "getExtraEventInfo", "", "getLastNavigationManager", "getWebView", "getWebViewVersion", "handleBlankDetect", "handleNativeInfo", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "jsonObject", "handleRenderProcessGone", "webdetail", "Landroid/webkit/RenderProcessGoneDetail;", "isDestroy", "isReuse", "isTTWebView", "jsReport", "markLifeCycle", "lifeState", "needHandleBlankWhenLoadUrl", "url", "obtainLatestJsCacheData", "isReport", "waitTime", "onAttachedToWindow", "onAttachedToWindowInner", "onDestroy", "onDetachedToWindow", "onGoBack", "onLoadUrl", "onPageFinished", "onPageStarted", "onProgressChanged", "newProgress", "onReload", "onViewCreate", "registerJsInterface", "reportFallbackPage", "fallBackInfo", "Lcom/bytedance/android/monitorV2/entity/FallBackInfo;", "reportGeckoInfo", "resStatus", "resType", "resUrl", "resVersion", "reportTruly", "CheckRunnable", "OnAutoReportListener", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.i, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WebViewDataManager {
    static final /* synthetic */ kotlin.c.h[] a = {(kotlin.c.h) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(WebViewDataManager.class), MetadataParser.ParserState.START_CONFIG, "getConfig()Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;")), kotlin.c.h.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)};
    private final String b;
    private final kotlin.g c;
    private WebViewLifeState d;
    private com.bytedance.android.monitorV2.hybridSetting.entity.e e;
    private HashMap<WebViewLifeState, WebViewLifeData> f;
    private int g;
    private HashMap<String, Long> h;
    private a i;
    private NavigationDataManager j;
    private final Handler k;
    private final HashMap<String, Integer> l;
    private final String m;
    private boolean n;
    private WeakReference<WebView> o;

    public final c.a a() {
        kotlin.g gVar = this.c;
        kotlin.c.h hVar = a[0];
        return (c.a) ZeusTransformUtils.preCheckCast(gVar.a(), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public WebViewDataManager(WeakReference<WebView> weakReference, WebViewMonitorHelperImpl webViewMonitorHelperImpl) {
        kotlin.jvm.internal.l.d(weakReference, "webViewRef");
        kotlin.jvm.internal.l.d(webViewMonitorHelperImpl, "webViewMonitorHelperImpl");
        this.o = weakReference;
        this.b = "WebViewDataManager";
        this.c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new b(webViewMonitorHelperImpl), Function0.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
        kotlin.jvm.internal.l.b(hybridMultiMonitor, "HybridMultiMonitor.getInstance()");
        com.bytedance.android.monitorV2.j.g hybridSettingManager = hybridMultiMonitor.getHybridSettingManager();
        kotlin.jvm.internal.l.b(hybridSettingManager, "HybridMultiMonitor.getIn…ce().hybridSettingManager");
        com.bytedance.android.monitorV2.hybridSetting.entity.e c2 = hybridSettingManager.c();
        kotlin.jvm.internal.l.b(c2, "HybridMultiMonitor.getIn…bridSettingManager.switch");
        this.e = c2;
        this.f = new HashMap<>();
        this.h = new HashMap<>();
        this.k = new Handler(Looper.getMainLooper());
        this.l = new HashMap<>();
        this.m = u();
    }

    /* compiled from: WebViewDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "invoke"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.i$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    static final class b extends kotlin.jvm.internal.m implements Function0<c.a> {
        final /* synthetic */ WebViewMonitorHelperImpl b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(WebViewMonitorHelperImpl webViewMonitorHelperImpl) {
            super(0);
            this.b = webViewMonitorHelperImpl;
        }

        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final c.a invoke() {
            WebViewMonitorHelperImpl.ConfigObj g = this.b.g(WebViewDataManager.this.c());
            com.bytedance.android.monitorV2.l.b.b(WebViewDataManager.this.b, "use config " + String.valueOf(g));
            if (g != null) {
                return g.getConfig();
            }
            return null;
        }
    }

    /* renamed from: b, reason: from getter */
    public final com.bytedance.android.monitorV2.hybridSetting.entity.e getE() {
        return this.e;
    }

    public final WebView c() {
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.o.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView == null) {
            com.bytedance.android.monitorV2.l.b.c(this.b, "get webView from weakRef: null");
        }
        return webView;
    }

    private final void a(WebViewLifeState webViewLifeState) {
        this.d = webViewLifeState;
        ((Map) ZeusTransformUtils.preCheckCast(this.f, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(webViewLifeState, new WebViewLifeData(System.currentTimeMillis()));
    }

    /* renamed from: d, reason: from getter */
    public final NavigationDataManager getJ() {
        return this.j;
    }

    public void e() {
        a(WebViewLifeState.CREATED);
        WebView c2 = c();
        if (c2 != null) {
            if (this.i == null) {
                this.i = new a();
            }
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(c2);
            }
        }
        s();
    }

    public void a(int i) {
        WebView c2 = c();
        if (c2 != null) {
            WebSettings settings = c2.getSettings();
            kotlin.jvm.internal.l.b(settings, "it.settings");
            if (!settings.getJavaScriptEnabled()) {
                WebSettings settings2 = c2.getSettings();
                kotlin.jvm.internal.l.b(settings2, "it.settings");
                settings2.setJavaScriptEnabled(true);
            }
        }
        NavigationDataManager j = getJ();
        if (j != null) {
            j.a(i);
        }
    }

    public void f() {
        if (this.i == null) {
            com.bytedance.android.monitorV2.l.b.c(this.b, "handleViewCreated not work, onAttachedToWindow invoked");
            s();
            n();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void n() {
        a(WebViewLifeState.ATTACHED);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void o() {
        a(WebViewLifeState.DETACHED);
        t();
    }

    public void a(String str) {
        Object obj;
        kotlin.jvm.internal.l.d(str, "url");
        boolean z = true;
        this.g++;
        ((Map) ZeusTransformUtils.preCheckCast(this.h, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(str, Long.valueOf(System.currentTimeMillis()));
        if (c(str)) {
            a(false, 30L);
            r();
        }
        Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        map.put("engine_type", HotsoonAd.AdType.TYPE_WEB);
        map.put("url", str);
        WebView webView = (WebView) ZeusTransformUtils.preCheckCast(this.o.get(), WebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webView != null) {
            ContainerDataCache containerDataCache = ContainerDataCache.a;
            kotlin.jvm.internal.l.b(webView, "it");
            List<String> a2 = containerDataCache.a((View) ZeusTransformUtils.preCheckCast(webView, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (collection != null && !collection.isEmpty()) {
                z = false;
            }
            if (!z && (obj = ContainerDataCache.a.a((String) ZeusTransformUtils.preCheckCast(a2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("container_name")) != null) {
                map.put("container_name", (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        InternalWatcher.a(InternalWatcher.a, null, "url_load", map, null, 8, null);
    }

    private final boolean c(String str) {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !kotlin.jvm.internal.l.a("about:blank", str)) {
            return false;
        }
        NavigationDataManager j = getJ();
        String u = j != null ? j.getU() : null;
        return !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(u, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && (kotlin.jvm.internal.l.a(u, "about:blank") ^ true);
    }

    private final boolean p() {
        return this.g > 1;
    }

    private final boolean q() {
        WebViewLifeState webViewLifeState = this.d;
        if (webViewLifeState == null) {
            webViewLifeState = WebViewLifeState.CREATED;
        }
        return webViewLifeState.ordinal() >= WebViewLifeState.DESTROYED.ordinal();
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x00ab, code lost:
    
        if (((java.lang.Long) com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8.h.remove(r0), java.lang.Long.class, com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.bytedance.android.monitorV2.event.CommonEvent r9) {
        /*
            r8 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.l.d(r9, r0)
            com.bytedance.android.monitorV2.e.f r0 = r9.getD()
            java.lang.String r0 = r0.a
            com.bytedance.android.monitorV2.webview.d r1 = r8.getJ()
            java.lang.String r2 = "url"
            r3 = 0
            java.lang.String r4 = "com.byted.broadcast.lite"
            if (r1 == 0) goto L5e
            r1.h()
            java.lang.Class<java.lang.CharSequence> r5 = java.lang.CharSequence.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r5, r4)
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            java.lang.String r6 = r1.getU()
            java.lang.Class<java.lang.CharSequence> r7 = java.lang.CharSequence.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r7, r4)
            java.lang.CharSequence r6 = (java.lang.CharSequence) r6
            boolean r5 = android.text.TextUtils.equals(r5, r6)
            if (r5 == 0) goto L5e
            boolean r1 = r1.e()
            if (r1 != 0) goto L5e
            java.util.HashMap r9 = new java.util.HashMap
            r9.<init>()
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r4)
            java.util.Map r1 = (java.util.Map) r1
            kotlin.jvm.internal.l.b(r0, r2)
            java.lang.String r2 = "repeat_page_start_url"
            r1.put(r2, r0)
            com.bytedance.android.monitorV2.e r0 = com.bytedance.android.monitorV2.InternalWatcher.a
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r1, r4)
            java.util.Map r9 = (java.util.Map) r9
            java.lang.String r1 = "repeat_page_start"
            r0.a(r3, r1, r9, r3)
            return
        L5e:
            java.lang.String r1 = "about:blank"
            boolean r1 = kotlin.jvm.internal.l.a(r1, r0)
            if (r1 == 0) goto L71
            java.lang.Class<com.bytedance.android.monitorV2.webview.d> r9 = com.bytedance.android.monitorV2.webview.NavigationDataManager.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r9, r4)
            com.bytedance.android.monitorV2.webview.d r9 = (com.bytedance.android.monitorV2.webview.NavigationDataManager) r9
            r8.j = r9
            return
        L71:
            com.bytedance.android.monitorV2.webview.d r1 = new com.bytedance.android.monitorV2.webview.d
            kotlin.jvm.internal.l.b(r0, r2)
            r1.<init>(r8, r0)
            r8.j = r1
            if (r1 == 0) goto Lc2
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = r8.h
            java.lang.Object r2 = r2.get(r0)
            java.lang.Class<java.lang.Long> r3 = java.lang.Long.class
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r2, r3, r4)
            java.lang.Long r2 = (java.lang.Long) r2
            if (r2 == 0) goto Lae
            r3 = 1
            r1.a(r3)
            java.lang.String r3 = "loadTime"
            kotlin.jvm.internal.l.b(r2, r3)
            long r2 = r2.longValue()
            r1.a(r2)
            java.util.HashMap<java.lang.String, java.lang.Long> r2 = r8.h
            java.lang.Object r0 = r2.remove(r0)
            java.lang.Class<java.lang.Long> r2 = java.lang.Long.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r2, r4)
            java.lang.Long r0 = (java.lang.Long) r0
            if (r0 == 0) goto Lae
            goto Lbf
        Lae:
            java.lang.Class<com.bytedance.android.monitorV2.webview.i> r0 = com.bytedance.android.monitorV2.webview.WebViewDataManager.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r8, r0, r4)
            com.bytedance.android.monitorV2.webview.i r0 = (com.bytedance.android.monitorV2.webview.WebViewDataManager) r0
            long r2 = java.lang.System.currentTimeMillis()
            r1.a(r2)
            kotlin.ab r0 = kotlin.ab.a
        Lbf:
            r1.a(r9)
        Lc2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.webview.WebViewDataManager.a(com.bytedance.android.monitorV2.f.a):void");
    }

    public void b(String str) {
        kotlin.jvm.internal.l.d(str, "url");
        NavigationDataManager navigationDataManager = this.j;
        if (navigationDataManager != null) {
            navigationDataManager.f();
        }
    }

    public void g() {
        a aVar;
        t();
        a(WebViewLifeState.DESTROYED);
        WebView c2 = c();
        if (c2 == null || (aVar = this.i) == null) {
            return;
        }
        aVar.b(c2);
    }

    private final void r() {
        com.bytedance.android.monitorV2.webview.a.c cVar;
        CommonEvent commonEvent = new CommonEvent("blank");
        commonEvent.k();
        NavigationDataManager j = getJ();
        if (j != null) {
            InternalWatcher.a(InternalWatcher.a, j.getE().b, "blank_check", null, null, 12, null);
        }
        if (q()) {
            commonEvent.a(HybridEvent.c.INVALID_CASE);
            return;
        }
        WebView c2 = c();
        if (c2 != null) {
            if (c2.getUrl() == null || kotlin.jvm.internal.l.a(c2.getUrl(), "about:blank")) {
                commonEvent.a(HybridEvent.c.INVALID_CASE);
                return;
            }
            if (!this.e.c()) {
                commonEvent.a(HybridEvent.c.SWITCH_OFF);
                return;
            }
            a.C0058a a2 = com.bytedance.e.b.a.a((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            if (a2 != null) {
                JSONObject jSONObject = new JSONObject();
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "event_type", "blank");
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "is_blank", a2.a == 1 ? 1 : 0);
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "detect_type", 0);
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "cost_time", a2.c);
                if (a2.a == 3) {
                    com.bytedance.android.monitorV2.util.f.a(jSONObject, "error_code", a2.d);
                    com.bytedance.android.monitorV2.util.f.a(jSONObject, "error_msg", a2.e);
                }
                c.a a3 = a();
                if (a3 != null && (cVar = a3.h) != null) {
                    cVar.a((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2.c);
                    cVar.a((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2.a);
                }
                com.bytedance.android.monitorV2.util.f.a(jSONObject, "detect_start_time", System.currentTimeMillis() - a2.c);
                NavigationDataManager j2 = getJ();
                if (j2 != null) {
                    j2.a(commonEvent, jSONObject);
                }
                NavigationDataManager j3 = getJ();
                if (j3 != null) {
                    Map map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    int i = a2.a;
                    if (i == 1) {
                        map.put("result", "1");
                        InternalWatcher.a(InternalWatcher.a, j3.getE().b, "blank_result", map, null, 8, null);
                    } else if (i == 2) {
                        map.put("result", Room.USER_FROM_TIMELINE);
                        InternalWatcher.a(InternalWatcher.a, j3.getE().b, "blank_result", map, null, 8, null);
                    } else {
                        map.put("error_error_msg", "code:" + a2.d + ", msg:" + a2.e);
                        map.put("error_desc", "web blank check fail");
                        InternalWatcher.a(InternalWatcher.a, j3.getE().b, "internal_error", map, null, 8, null);
                    }
                }
                com.bytedance.android.monitorV2.l.b.a(this.b, "handleBlankDetect");
            }
        }
    }

    public void h() {
        r();
        a(false, 30L);
    }

    public final void a(String str, String str2) {
        NavigationDataManager j;
        kotlin.jvm.internal.l.d(str, "json");
        kotlin.jvm.internal.l.d(str2, "eventType");
        if (str2.hashCode() == 3437289 && str2.equals("perf") && (j = getJ()) != null) {
            j.c(str);
        }
    }

    public void b(String str, String str2) {
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        kotlin.jvm.internal.l.d(str2, "value");
        NavigationDataManager j = getJ();
        if (j != null) {
            j.a(str, str2);
        }
    }

    public void a(CommonEvent commonEvent, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(commonEvent, Api.KEY_V1);
        NavigationDataManager j = getJ();
        if (j != null) {
            j.a(commonEvent, jSONObject);
        } else {
            commonEvent.a(HybridEvent.c.INVALID_CASE);
        }
    }

    public final boolean i() {
        WebView c2 = c();
        if (c2 != null) {
            return TTUtils.a.a(c2);
        }
        return false;
    }

    public final ContainerCommon j() {
        ContainerCommon b2;
        WebView c2 = c();
        if (c2 != null && (b2 = ContainerDataCache.a.b((View) ZeusTransformUtils.preCheckCast(c2, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) != null) {
            return b2;
        }
        return (ContainerCommon) ZeusTransformUtils.preCheckCast((Object) null, ContainerCommon.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final ContainerInfo k() {
        ContainerInfo c2;
        WebView c3 = c();
        if (c3 != null && (c2 = ContainerDataCache.a.c((View) ZeusTransformUtils.preCheckCast(c3, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) != null) {
            return c2;
        }
        return (ContainerInfo) ZeusTransformUtils.preCheckCast((Object) null, ContainerInfo.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    private final void s() {
        if (Build.VERSION.SDK_INT >= 19) {
            WebViewMonitorJsBridge webViewMonitorJsBridge = new WebViewMonitorJsBridge(this);
            WebView c2 = c();
            if (c2 != null) {
                if (!c2.getSettings().getJavaScriptEnabled()) {
                    c2.getSettings().setJavaScriptEnabled(true);
                }
                com.bytedance.android.monitorV2.l.b.b(this.b, "registerJsInterface");
                c2.addJavascriptInterface(webViewMonitorJsBridge, "iesJsBridgeTransferMonitor");
            }
        }
    }

    public final Map<String, Integer> l() {
        return ak.b((Map) ZeusTransformUtils.preCheckCast(this.l, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
    }

    public final JSONObject m() {
        JSONObject jSONObject = new JSONObject();
        WebViewLifeData webViewLifeData = (WebViewLifeData) ZeusTransformUtils.preCheckCast(this.f.get(WebViewLifeState.ATTACHED), WebViewLifeData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "attach_ts", webViewLifeData != null ? Long.valueOf(webViewLifeData.getA()) : null);
        WebViewLifeData webViewLifeData2 = (WebViewLifeData) ZeusTransformUtils.preCheckCast(this.f.get(WebViewLifeState.DETACHED), WebViewLifeData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "detach_ts", webViewLifeData2 != null ? Long.valueOf(webViewLifeData2.getA()) : null);
        WebViewLifeData webViewLifeData3 = (WebViewLifeData) ZeusTransformUtils.preCheckCast(this.f.get(WebViewLifeState.CREATED), WebViewLifeData.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_init_ts", webViewLifeData3 != null ? Long.valueOf(webViewLifeData3.getA()) : null);
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "container_reuse", (Object) Boolean.valueOf(p()));
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "web_version", this.m);
        return jSONObject;
    }

    public final void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.l.b(jSONObject2, "jsonObject.toString()");
        String c2 = com.bytedance.android.monitorV2.util.f.c(jSONObject, "serviceType");
        if (kotlin.jvm.internal.l.a(c2, "")) {
            NavigationDataManager j = getJ();
            if (j != null) {
                j.b(jSONObject);
                return;
            }
            return;
        }
        if (kotlin.jvm.internal.l.a(c2, "perf")) {
            com.bytedance.android.monitorV2.util.f.c(jSONObject, "url");
            NavigationDataManager j2 = getJ();
            if (j2 != null) {
                j2.c(jSONObject2);
                return;
            }
            return;
        }
        NavigationDataManager j3 = getJ();
        if (j3 != null) {
            j3.b(c2, jSONObject2);
        }
    }

    private final void a(boolean z, long j) {
        WebView c2 = c();
        if (c2 != null) {
            String str = z ? "true" : "false";
            z zVar = z.a;
            String format = String.format(" javascript: (function () {\n                    var target = {}\n                    if (typeof SlardarHybrid !== 'undefined' && typeof jsIESLiveTimingMonitor !== 'undefined'){\n                    var performacess = SlardarHybrid('getLatestPerformance');\n                    var resourcess = SlardarHybrid('getLatestResource');\n                    var cacheData = SlardarHybrid('flushCacheData');\n                    target.performance = performacess;\n                    target.resource = resourcess;\n                    target.cacheData = cacheData;\n                    target.needReport = %s;\n                    jsIESLiveTimingMonitor.reportPageLatestData(target);}\n                })()", Arrays.copyOf(new Object[]{str}, 1));
            kotlin.jvm.internal.l.b(format, "java.lang.String.format(format, *args)");
            if (Build.VERSION.SDK_INT >= 19) {
                c2.evaluateJavascript(format, null);
            }
        }
    }

    public void a(RenderProcessGoneDetail renderProcessGoneDetail) {
        kotlin.jvm.internal.l.d(renderProcessGoneDetail, "webdetail");
        WebView c2 = c();
        if (c2 != null) {
            String url = c2.getUrl();
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return;
            }
            if (this.j == null) {
                kotlin.jvm.internal.l.b(url, "url");
                this.j = new NavigationDataManager(this, url);
            }
            com.bytedance.android.monitorV2.l.b.a(this.b, "handleRenderProcessGone: ");
        }
    }

    private final void t() {
        DataProcessorManager s;
        if (this.n) {
            return;
        }
        this.n = true;
        a(true, 30L);
        r();
        NavigationDataManager j = getJ();
        if (j != null && (s = j.getS()) != null) {
            s.a();
        }
        this.k.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new c(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 150L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WebViewDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.i$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            NavigationDataManager j = WebViewDataManager.this.getJ();
            if (j != null) {
                j.h();
            }
        }
    }

    /* compiled from: WebViewDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tH\u0016J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/WebViewDataManager$OnAutoReportListener;", "Landroid/view/View$OnAttachStateChangeListener;", "(Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;)V", "bindWebView", "", "webView", "Landroid/webkit/WebView;", "onViewAttachedToWindow", "v", "Landroid/view/View;", "onViewDetachedFromWindow", "unbindWebView", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.i$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        public final void a(WebView webView) {
            kotlin.jvm.internal.l.d(webView, "webView");
            webView.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            webView.addOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void b(WebView webView) {
            kotlin.jvm.internal.l.d(webView, "webView");
            webView.removeOnAttachStateChangeListener((View.OnAttachStateChangeListener) ZeusTransformUtils.preCheckCast(this, View.OnAttachStateChangeListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View v) {
            kotlin.jvm.internal.l.d(v, "v");
            com.bytedance.android.monitorV2.l.b.a(WebViewDataManager.this.b, "onViewAttachedToWindow() called with: v = " + v);
            if (ZeusTransformUtils.instanceOf(v, WebView.class)) {
                WebViewDataManager.this.n();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View v) {
            kotlin.jvm.internal.l.d(v, "v");
            com.bytedance.android.monitorV2.l.b.a(WebViewDataManager.this.b, "onViewDetachedFromWindow() called with: v = " + v);
            if (ZeusTransformUtils.instanceOf(v, WebView.class)) {
                WebViewDataManager.this.o();
            }
        }
    }

    private final String u() {
        String str;
        WebSettings settings;
        try {
            WebView c2 = c();
            if (c2 == null || (settings = c2.getSettings()) == null || (str = settings.getUserAgentString()) == null) {
                str = "";
            }
            int a2 = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "Chrome/", 0, false, 6, (Object) null);
            if (a2 != -1) {
                a2 += 7;
            }
            if (str != null) {
                String substring = str.substring(a2);
                kotlin.jvm.internal.l.b(substring, "(this as java.lang.String).substring(startIndex)");
                List b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(substring, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), new String[]{" "}, false, 0, 6, (Object) null);
                return ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).isEmpty() ^ true ? (String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : "";
            }
            throw new u("null cannot be cast to non-null type java.lang.String");
        } catch (Throwable unused) {
            return "";
        }
    }
}
