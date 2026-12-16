package com.bytedance.android.monitorV2.webview;

import android.os.Handler;
import android.os.Looper;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomPlayFragment;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.webview.c;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.android.sodecompress.parser.MetadataParser;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: WebViewMonitorHelperImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001[B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\rJ \u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u0006H\u0016J\"\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u00062\u0006\u0010!\u001a\u00020\"H\u0016J\u0010\u0010#\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0002J\u0012\u0010$\u001a\u00020\u00062\b\u0010%\u001a\u0004\u0018\u00010\u001cH\u0002J\u0018\u0010&\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020(H\u0016J\u0018\u0010)\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u0006H\u0016J\u0012\u0010+\u001a\u0004\u0018\u00010,2\b\u0010%\u001a\u0004\u0018\u00010\u001cJ\n\u0010-\u001a\u0004\u0018\u00010\u0006H\u0002J\u0010\u0010.\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0006H\u0002J\u001f\u00100\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u0001012\u0006\u0010/\u001a\u00020\u0006H\u0002¢\u0006\u0002\u00102J\u0010\u00103\u001a\u00020\u00162\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J \u00104\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000208H\u0016J\u0018\u00109\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010:\u001a\u00020;H\u0016J\u0018\u0010<\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006H\u0002J\u0010\u0010?\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010\u001cJ\u000e\u0010@\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001cJ\u0016\u0010A\u001a\b\u0012\u0002\b\u0003\u0018\u00010B2\u0006\u0010C\u001a\u00020\u0006H\u0002J\u0010\u0010D\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010E\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0018\u0010F\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u0006H\u0016J\u0018\u0010H\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010G\u001a\u00020\u0006H\u0016J\u0018\u0010I\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00105\u001a\u000206H\u0016J\u0018\u0010J\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010K\u001a\u00020\"H\u0016J\u0010\u0010L\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010M\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J#\u0010N\u001a\u00020\u00182\u0016\u0010O\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u000601\"\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010PJ\u0018\u0010Q\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010R\u001a\u00020SH\u0016J0\u0010T\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010U\u001a\u00020\u00062\u0006\u0010V\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\u0006\u0010X\u001a\u00020\u0006H\u0016J\u0010\u0010Y\u001a\u00020\u00182\b\u0010Z\u001a\u0004\u0018\u00010\bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\n0\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\\"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/WebViewMonitorHelperImpl;", "Lcom/bytedance/android/monitorV2/webview/IMonitorHelperNew;", "()V", "DELAY_LOAD", "", "TAG", "", "geckoClient", "Lcom/bytedance/android/monitorV2/webview/gecko/IHybridMonitorGeckoClient;", "isNeedMonitorOldTmp", "", "mWebViewClasses", "Ljava/util/HashMap;", "Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "mWebViewMissClasses", "Ljava/util/HashSet;", "mWebViewObjs", "mainHandler", "Landroid/os/Handler;", "webViewHookMap", "Ljava/util/WeakHashMap;", "webViewManagerMap", "Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;", "addConfig", "", MetadataParser.ParserState.START_CONFIG, "addContext", "webView", "Landroid/webkit/WebView;", Api.KEY_ENCRYPT_RESP_KEY, "value", "addExtraEventInfo", "type", "state", "", "copyConfig", "createWebViewKey", "view", "customReport", "customEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "forceReport", "reportEvent", "getConfig", "Lcom/bytedance/android/monitorV2/webview/WebViewMonitorHelperImpl$ConfigObj;", "getGeckoSlardarJs", "getIsNeedMonitor", "json", "getWebViewClass", "", "(Ljava/lang/String;)[Ljava/lang/String;", "getWebViewManager", "handleNativeInfo", Api.KEY_V1, "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "jsonObject", "Lorg/json/JSONObject;", "handleRenderProcessGone", "detail", "Landroid/webkit/RenderProcessGoneDetail;", "isAssignedFrom", "compareA", "compareB", "isNeedMonitor", "isTTWebHookSuccess", "loadClass", "Ljava/lang/Class;", "clazzName", "onAttachedToWindow", "onGoBack", "onLoadUrl", "url", "onPageFinished", "onPageStarted", "onProgressChanged", "newProgress", "onWebViewCreated", "onWebViewDestroyed", "removeConfig", "webViewClassesNames", "([Ljava/lang/String;)V", "reportFallbackPage", "fallBackInfo", "Lcom/bytedance/android/monitorV2/entity/FallBackInfo;", "reportGeckoInfo", "resStatus", "resType", "resUrl", "resVersion", "setGeckoClient", "client", "ConfigObj", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.n, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class WebViewMonitorHelperImpl {
    private final String a = "WebViewMonitorHelperImp";
    private final HashMap<String, c.a> b = new HashMap<>();
    private final HashMap<String, c.a> c = new HashMap<>();
    private final HashSet<String> d = new HashSet<>();
    private final long e = 20000;
    private final Handler f = new Handler(Looper.getMainLooper());
    private final HashMap<String, WebViewDataManager> g = new HashMap<>();
    private final WeakHashMap<String, Boolean> h = new WeakHashMap<>();
    private boolean i;

    private final WebViewDataManager h(WebView webView) {
        String i = i(webView);
        if (!this.g.containsKey(i)) {
            ((Map) ZeusTransformUtils.preCheckCast(this.g, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(i, new WebViewDataManager(new WeakReference(webView), this));
        }
        WebViewDataManager webViewDataManager = this.g.get(i);
        if (webViewDataManager == null) {
            kotlin.jvm.internal.l.a();
        }
        return (WebViewDataManager) ZeusTransformUtils.preCheckCast(webViewDataManager, WebViewDataManager.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public void a(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        h(webView).e();
    }

    public void b(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        h(webView).f();
    }

    public void a(WebView webView, String str) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(str, "url");
        h(webView).a(str);
    }

    public void a(WebView webView, CommonEvent commonEvent) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(commonEvent, Api.KEY_V1);
        h(webView).a(commonEvent);
    }

    public void b(WebView webView, String str) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(str, "url");
        h(webView).b(str);
    }

    public void a(WebView webView, int i) {
        kotlin.jvm.internal.l.d(webView, "webView");
        h(webView).a(i);
    }

    public void c(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        h(webView).h();
    }

    public void d(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        h(webView).g();
        String i = i(webView);
        this.g.remove(i);
        this.h.remove(i);
        this.c.remove(i);
    }

    public void a(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(renderProcessGoneDetail, "detail");
        h(webView).a(renderProcessGoneDetail);
        this.g.remove(i(webView));
        this.h.remove(i(webView));
    }

    public void a(WebView webView, String str, String str2) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        kotlin.jvm.internal.l.d(str2, "value");
        h(webView).b(str, str2);
    }

    public void a(WebView webView, CommonEvent commonEvent, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(webView, "webView");
        kotlin.jvm.internal.l.d(commonEvent, Api.KEY_V1);
        kotlin.jvm.internal.l.d(jSONObject, "jsonObject");
        h(webView).a(commonEvent, jSONObject);
    }

    private final String i(WebView webView) {
        if (webView == null) {
            return "";
        }
        return String.valueOf(webView.hashCode()) + "";
    }

    public final boolean e(WebView webView) {
        boolean z;
        c.a config;
        try {
            ConfigObj g = g(webView);
            z = (g == null || (config = g.getConfig()) == null) ? true : config.e;
        } catch (Exception e) {
            com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            z = false;
        }
        if (this.i != z) {
            com.bytedance.android.monitorV2.l.b.b(this.a, "isNeedMonitor: " + z);
            this.i = z;
        }
        return z;
    }

    public final boolean f(WebView webView) {
        kotlin.jvm.internal.l.d(webView, "webView");
        String i = i(webView);
        if (!this.h.containsKey(i)) {
            ((Map) ZeusTransformUtils.preCheckCast(this.h, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(i, Boolean.valueOf(TTUtils.a.b(webView)));
        }
        Boolean bool = (Boolean) ZeusTransformUtils.preCheckCast(this.h.get(i), Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public final ConfigObj g(WebView webView) {
        c.a aVar;
        if (webView == null) {
            return null;
        }
        String i = i(webView);
        String name = webView.getClass().getName();
        c.a aVar2 = (c.a) ZeusTransformUtils.preCheckCast(this.c.get(i), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar2 != null) {
            return new ConfigObj("mWebViewObjs:" + i + " viewClass:" + name, aVar2);
        }
        c.a aVar3 = (c.a) ZeusTransformUtils.preCheckCast(this.b.get(name), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (aVar3 != null) {
            return new ConfigObj("mWebViewClasses:" + name, aVar3);
        }
        if (this.d.contains(name)) {
            return null;
        }
        Iterator it = ((Set) ZeusTransformUtils.preCheckCast(new HashSet((Collection) ZeusTransformUtils.preCheckCast(this.b.keySet(), Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)), Set.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            kotlin.jvm.internal.l.b(name, "webViewClazz");
            if (a(name, str) && (aVar = (c.a) ZeusTransformUtils.preCheckCast(this.b.get(str), c.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) != null) {
                ((Map) ZeusTransformUtils.preCheckCast(this.b, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(name, aVar);
                return new ConfigObj(name + " isAssignedFrom:" + str, aVar);
            }
        }
        this.d.add(name);
        return null;
    }

    private final boolean a(String str, String str2) {
        Class<?> a = a(str);
        Class<?> a2 = a(str2);
        if (a == null || a2 == null) {
            return false;
        }
        return a2.isAssignableFrom(a);
    }

    private final Class<?> a(String str) {
        try {
            return ZeusTransformUtils.forName(str, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Throwable th) {
            com.bytedance.android.monitorV2.util.c.a(th);
            return null;
        }
    }

    /* compiled from: WebViewMonitorHelperImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\b\u0010\u0017\u001a\u00020\u0003H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/WebViewMonitorHelperImpl$ConfigObj;", "", ILiveRoomPlayFragment.EXTRA_ENTER_LIVE_MODULE, "", MetadataParser.ParserState.START_CONFIG, "Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "(Ljava/lang/String;Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;)V", "getConfig", "()Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;", "setConfig", "(Lcom/bytedance/android/monitorV2/webview/IWebViewMonitorHelper$Config;)V", "getSource", "()Ljava/lang/String;", "setSource", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.n$a, reason: from toString */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final /* data */ class ConfigObj {

        /* renamed from: a, reason: from toString */
        private String source;

        /* renamed from: b, reason: from toString */
        private c.a config;

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!ZeusTransformUtils.instanceOf(other, ConfigObj.class)) {
                return false;
            }
            ConfigObj configObj = (ConfigObj) ZeusTransformUtils.preCheckCast(other, ConfigObj.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return kotlin.jvm.internal.l.a(this.source, configObj.source) && kotlin.jvm.internal.l.a(this.config, configObj.config);
        }

        public int hashCode() {
            String str = this.source;
            int hashCode = (str != null ? str.hashCode() : 0) * 31;
            c.a aVar = this.config;
            return hashCode + (aVar != null ? aVar.hashCode() : 0);
        }

        public ConfigObj(String str, c.a aVar) {
            this.source = str;
            this.config = aVar;
        }

        /* renamed from: a, reason: from getter */
        public final c.a getConfig() {
            return this.config;
        }

        public String toString() {
            return "ConfigObj(source=" + this.source + ", config=" + this.config + ')';
        }
    }
}
