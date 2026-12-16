package com.bytedance.android.monitorV2.webview;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.android.livesdkapi.depend.model.live.HotsoonAd;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.dataprocessor.DataProcessorManager;
import com.bytedance.android.monitorV2.dataprocessor.IDataProcessor;
import com.bytedance.android.monitorV2.entity.ContainerCommon;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.entity.c;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.webview.c;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.u;
import org.json.JSONObject;

/* compiled from: NavigationDataManager.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0016\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020\u00052\u0006\u0010G\u001a\u00020\u0005J\u001a\u0010H\u001a\u00020E2\b\u0010I\u001a\u0004\u0018\u00010\u00052\u0006\u0010J\u001a\u00020KH\u0002J\b\u0010L\u001a\u00020EH\u0002J\b\u0010M\u001a\u00020EH\u0002J\u0010\u0010N\u001a\u00020\u00162\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0006\u0010P\u001a\u00020EJ\u0010\u0010Q\u001a\u00020E2\b\u0010R\u001a\u0004\u0018\u00010\u0005J\u000e\u0010S\u001a\u00020E2\u0006\u0010T\u001a\u00020\u001fJ\u0010\u0010U\u001a\u00020\b2\u0006\u0010T\u001a\u00020\u001fH\u0002J\b\u0010V\u001a\u000200H\u0002J\b\u0010W\u001a\u000202H\u0002J\u0006\u0010X\u001a\u00020EJ\u0006\u0010Y\u001a\u00020EJ\u000e\u0010Z\u001a\u00020E2\u0006\u0010[\u001a\u00020\u0016J\u0010\u0010\\\u001a\u00020E2\u0006\u0010]\u001a\u000202H\u0002J\u0018\u0010^\u001a\u00020E2\u0006\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020\bH\u0002J\u0012\u0010b\u001a\u00020E2\b\u0010_\u001a\u0004\u0018\u00010`H\u0002J\u0006\u0010c\u001a\u00020\u0016J\u0010\u0010d\u001a\u00020\u00162\u0006\u0010e\u001a\u00020`H\u0002J\u000e\u0010f\u001a\u00020E2\u0006\u0010[\u001a\u00020\u0016J\u000e\u0010g\u001a\u00020E2\u0006\u0010h\u001a\u00020%J\u000e\u0010i\u001a\u00020E2\u0006\u0010$\u001a\u00020%J\u0010\u0010j\u001a\u00020E2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\b\u0010k\u001a\u00020EH\u0016J\u0010\u0010l\u001a\u00020E2\u0006\u0010]\u001a\u000202H\u0016J\u0010\u0010m\u001a\u00020E2\u0006\u0010a\u001a\u00020\bH\u0016J\u000e\u0010n\u001a\u00020E2\u0006\u0010o\u001a\u00020pJ\u000e\u0010q\u001a\u00020E2\u0006\u0010T\u001a\u00020\u001fJ\u001a\u0010r\u001a\u00020E2\b\u0010O\u001a\u0004\u0018\u00010\u00052\b\u0010R\u001a\u0004\u0018\u00010\u0005J&\u0010s\u001a\u00020E2\b\u0010O\u001a\u0004\u0018\u00010\u00052\b\u0010t\u001a\u0004\u0018\u00010\u001f2\b\u0010u\u001a\u0004\u0018\u00010)H\u0007J\u0018\u0010v\u001a\u00020E2\u0006\u0010]\u001a\u0002022\b\u0010t\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010w\u001a\u00020E2\u0006\u0010O\u001a\u00020\u0005H\u0002J\u0010\u0010x\u001a\u00020E2\b\u0010R\u001a\u0004\u0018\u00010\u0005J\b\u0010y\u001a\u00020EH\u0002R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0011\u001a\u00020\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001a\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001a\u0010\u001c\u001a\u00020\u0016X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R\u001a\u0010\u001e\u001a\u00020\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010*\u001a\u0004\u0018\u00010\u001fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010!\"\u0004\b,\u0010#R\u0016\u0010-\u001a\n .*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000102X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\f\"\u0004\b6\u0010\u000eR\u001a\u00107\u001a\u000208X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010A\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\f\"\u0004\bC\u0010\u000e¨\u0006z"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/NavigationDataManager;", "Lcom/bytedance/android/monitorV2/webview/base/IWebNavigationLifeCycle;", "webViewDataManager", "Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;", "url", "", "(Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;Ljava/lang/String;)V", "PROGRESS_LIMIT", "", "TAG", "bid", "getBid", "()Ljava/lang/String;", "setBid", "(Ljava/lang/String;)V", "containerType", "getContainerType", "dataProcessorManager", "Lcom/bytedance/android/monitorV2/dataprocessor/DataProcessorManager;", "getDataProcessorManager", "()Lcom/bytedance/android/monitorV2/dataprocessor/DataProcessorManager;", "isClear", "", "()Z", "setClear", "(Z)V", "isFirstPageStarted", "setFirstPageStarted", "isInjectJs", "setInjectJs", "jsConfig", "Lorg/json/JSONObject;", "getJsConfig", "()Lorg/json/JSONObject;", "setJsConfig", "(Lorg/json/JSONObject;)V", "loadTime", "", "mContainerBase", "Lcom/bytedance/android/monitorV2/entity/ContainerCommon;", "mContainerInfo", "Lcom/bytedance/android/monitorV2/entity/ContainerInfo;", "mContext", "getMContext", "setMContext", "navigationId", "kotlin.jvm.PlatformType", "perfReportData", "Lcom/bytedance/android/monitorV2/webview/cache/impl/WebPerfReportData;", "perfReportEvent", "Lcom/bytedance/android/monitorV2/event/CommonEvent;", "reportCheckHandler", "Lcom/bytedance/android/monitorV2/handler/NavigationReportChecker;", "getUrl", "setUrl", "webNativeCommon", "Lcom/bytedance/android/monitorV2/webview/cache/impl/WebNativeCommon;", "getWebNativeCommon", "()Lcom/bytedance/android/monitorV2/webview/cache/impl/WebNativeCommon;", "setWebNativeCommon", "(Lcom/bytedance/android/monitorV2/webview/cache/impl/WebNativeCommon;)V", "getWebViewDataManager", "()Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;", "setWebViewDataManager", "(Lcom/bytedance/android/monitorV2/webview/WebViewDataManager;)V", "webViewType", "getWebViewType", "setWebViewType", "addContext", "", Api.KEY_ENCRYPT_RESP_KEY, "value", "addExtraEventInfo", "type", "state", "", "addMonitorContext", "buildNewNavigation", "checkHasReport", "eventType", "clearNavigationData", "coverPerfData", "json", "coverPerfEvent", "jsonObject", "getCanSample", "getWebPerfData", "getWebPerfEvent", "handlePageEnter", "handlePageExit", "handlePageStart", "isFirstPageStart", "handlePv", Api.KEY_V1, "initJsMonitor", "view", "Landroid/webkit/WebView;", "progress", "injectJsScript", "isPageStartValidate", "isUseTTWebDelegate", "webView", "markFirstPageStart", "markInjectJS", "injectTime", "markLoadUrl", "mergeJsConfig", "onPageFinished", "onPageStarted", "onProgressChanged", "postCustomEvent", "customEvent", "Lcom/bytedance/android/monitorV2/event/CustomEvent;", "postCustomInfo", "postJsData", "postNativeData", "dataJSON", "containerInfo", "postNativeEvent", "setHasReport", "updateMonitorInitTimeData", "updateNativeBase", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class NavigationDataManager {
    private final String a;
    private long b;
    private String c;
    private JSONObject d;
    private com.bytedance.android.monitorV2.webview.b.b.b e;
    private ContainerCommon f;
    private ContainerInfo g;
    private com.bytedance.android.monitorV2.webview.b.b.c h;
    private CommonEvent i;
    private final String j;
    private String k;
    private JSONObject l;
    private boolean m;
    private boolean n;
    private volatile boolean o;
    private final String p;
    private com.bytedance.android.monitorV2.i.a q;
    private final int r;
    private final DataProcessorManager s;
    private WebViewDataManager t;
    private String u;

    public NavigationDataManager(WebViewDataManager webViewDataManager, String str) {
        kotlin.jvm.internal.l.d(webViewDataManager, "webViewDataManager");
        kotlin.jvm.internal.l.d(str, "url");
        this.t = webViewDataManager;
        this.u = str;
        this.a = "NavigationDataManager";
        this.c = "";
        this.d = new JSONObject();
        this.e = new com.bytedance.android.monitorV2.webview.b.b.b();
        this.j = HotsoonAd.AdType.TYPE_WEB;
        this.k = HotsoonAd.AdType.TYPE_WEB;
        this.l = new JSONObject();
        this.p = com.bytedance.android.monitorV2.util.h.a();
        this.q = new com.bytedance.android.monitorV2.i.a();
        this.r = 15;
        DataProcessorManager dataProcessorManager = new DataProcessorManager();
        this.s = dataProcessorManager;
        dataProcessorManager.a(DataProcessorManager.a.WEB_VIEW, (IDataProcessor) ZeusTransformUtils.preCheckCast(new WebNativeDataProcessor(this), IDataProcessor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        c.a a2 = this.t.a();
        JSONObject jSONObject = a2 != null ? a2.i : null;
        if (jSONObject != null) {
            this.l = jSONObject;
        }
        l();
    }

    /* renamed from: j, reason: from getter */
    public final WebViewDataManager getT() {
        return this.t;
    }

    /* renamed from: k, reason: from getter */
    public final String getU() {
        return this.u;
    }

    /* renamed from: a, reason: from getter */
    public final String getC() {
        return this.c;
    }

    public final void a(String str) {
        kotlin.jvm.internal.l.d(str, "<set-?>");
        this.c = str;
    }

    /* renamed from: b, reason: from getter */
    public final JSONObject getD() {
        return this.d;
    }

    /* renamed from: c, reason: from getter */
    public final com.bytedance.android.monitorV2.webview.b.b.b getE() {
        return this.e;
    }

    /* renamed from: d, reason: from getter */
    public final DataProcessorManager getS() {
        return this.s;
    }

    public final void a(JSONObject jSONObject) {
        JSONObject c = com.bytedance.android.monitorV2.util.f.c(this.d, jSONObject);
        kotlin.jvm.internal.l.b(c, "mergedObj");
        this.d = c;
    }

    public final void a(long j) {
        this.b = j;
    }

    public final void a(boolean z) {
        this.m = z;
    }

    public final void a(String str, String str2) {
        kotlin.jvm.internal.l.d(str, Api.KEY_ENCRYPT_RESP_KEY);
        kotlin.jvm.internal.l.d(str2, "value");
        this.e.a(str, str2);
    }

    private final void a(String str, Object obj) {
        this.e.b(str, obj);
    }

    public final boolean e() {
        com.bytedance.android.monitorV2.webview.b.b.b bVar = this.e;
        return bVar == null || bVar.b() != com.bytedance.android.monitorV2.util.l.a();
    }

    public void a(CommonEvent commonEvent) {
        Object obj;
        kotlin.jvm.internal.l.d(commonEvent, Api.KEY_V1);
        if (kotlin.jvm.internal.l.a(this.u, "about:blank")) {
            return;
        }
        o();
        commonEvent.a((com.bytedance.android.monitorV2.entity.f) ZeusTransformUtils.preCheckCast(this.e, com.bytedance.android.monitorV2.entity.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        g();
        b(this.m);
        b(commonEvent);
        InternalWatcher internalWatcher = InternalWatcher.a;
        String str = this.e.b;
        kotlin.jvm.internal.l.b(str, "webNativeCommon.navigationId");
        internalWatcher.a(str, "engine_type", this.j);
        InternalWatcher internalWatcher2 = InternalWatcher.a;
        String str2 = this.e.b;
        kotlin.jvm.internal.l.b(str2, "webNativeCommon.navigationId");
        internalWatcher2.a(str2, "url", this.u);
        WebView c = this.t.c();
        if (c != null) {
            List<String> a2 = ContainerDataCache.a.a((View) ZeusTransformUtils.preCheckCast(c, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            Collection collection = (Collection) ZeusTransformUtils.preCheckCast(a2, Collection.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (!(collection == null || collection.isEmpty()) && (obj = ContainerDataCache.a.a((String) ZeusTransformUtils.preCheckCast(a2.get(0), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).get("container_name")) != null) {
                InternalWatcher internalWatcher3 = InternalWatcher.a;
                String str3 = this.e.b;
                kotlin.jvm.internal.l.b(str3, "webNativeCommon.navigationId");
                internalWatcher3.a(str3, "container_name", (String) ZeusTransformUtils.preCheckCast(obj, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }
        }
        InternalWatcher.a(InternalWatcher.a, this.e.b, "page_start", null, null, 12, null);
        com.bytedance.android.monitorV2.l.b.a(this.a, "handlePageStart: url : " + this.u);
    }

    private final void l() {
        com.bytedance.android.monitorV2.l.b.a(this.a, "buildNewNavigation cache new url : " + this.u);
        if (this.t.i()) {
            this.k = "ttweb";
        }
        Map<String, Integer> l = this.t.l();
        Iterator<String> it = l.keySet().iterator();
        while (it.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            Integer num = (Integer) ZeusTransformUtils.preCheckCast(l.get(str), Integer.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (num != null) {
                a(str, Integer.valueOf(((Number) ZeusTransformUtils.preCheckCast(num, Number.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).intValue()));
            }
        }
        o();
        this.f = this.t.j();
        this.g = this.t.k();
    }

    public void a(int i) {
        WebView c = this.t.c();
        if (c != null) {
            a(c, i);
        }
        m().a(i);
    }

    private final void a(WebView webView, int i) {
        if (i < this.r) {
            return;
        }
        WebSettings settings = webView.getSettings();
        kotlin.jvm.internal.l.b(settings, "view.settings");
        if (!settings.getJavaScriptEnabled()) {
            WebSettings settings2 = webView.getSettings();
            kotlin.jvm.internal.l.b(settings2, "view.settings");
            settings2.setJavaScriptEnabled(true);
        }
        a(webView);
    }

    private final void a(WebView webView) {
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                if (webView == null) {
                    kotlin.jvm.internal.l.a();
                }
                String url = webView.getUrl();
                if ((url != null && kotlin.jvm.internal.l.a(url, "about:blank")) || TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || this.n) {
                    return;
                }
                c.a a2 = this.t.a();
                webView.evaluateJavascript(com.bytedance.android.monitorV2.webview.util.b.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webView.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), a2 == null ? "" : a2.k, a2 == null ? l.a() : a2.j, this.t.getE().e()), null);
                b(System.currentTimeMillis());
                com.bytedance.android.monitorV2.l.b.a(this.a, "injectJsScript : " + url);
                InternalWatcher.a(InternalWatcher.a, this.e.b, "jssdk_load", null, null, 12, null);
            }
        } catch (Exception e) {
            com.bytedance.android.monitorV2.util.c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public void f() {
        m().b();
    }

    public final void g() {
        m().c();
    }

    public final void h() {
        if (this.o) {
            return;
        }
        this.o = true;
        m().d();
        i();
        this.s.a();
    }

    public final void b(boolean z) {
        m().a(z);
    }

    public final void b(String str) {
        m().a(str);
    }

    public final void b(long j) {
        this.n = true;
        m().a(j);
    }

    private final com.bytedance.android.monitorV2.webview.b.b.c m() {
        if (this.h == null) {
            this.h = new com.bytedance.android.monitorV2.webview.b.b.c(this.e, "perf");
        }
        n();
        com.bytedance.android.monitorV2.webview.b.b.c cVar = this.h;
        if (cVar != null) {
            return cVar;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.monitorV2.webview.cache.impl.WebPerfReportData");
    }

    private final CommonEvent n() {
        if (this.i == null) {
            CommonEvent commonEvent = new CommonEvent("perf");
            this.i = commonEvent;
            if (commonEvent == null) {
                kotlin.jvm.internal.l.a();
            }
            commonEvent.k();
        }
        CommonEvent commonEvent2 = this.i;
        if (commonEvent2 != null) {
            return commonEvent2;
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.monitorV2.event.CommonEvent");
    }

    private final void b(CommonEvent commonEvent) {
        JSONObject jSONObject = new JSONObject();
        com.bytedance.android.monitorV2.util.f.a(jSONObject, "invoke_ts", System.currentTimeMillis());
        a(commonEvent, jSONObject);
        com.bytedance.android.monitorV2.l.b.a(this.a, "handlePv");
    }

    public final void a(CustomEvent customEvent) {
        kotlin.jvm.internal.l.d(customEvent, "customEvent");
        this.s.a(DataProcessorManager.a.WEB_VIEW, customEvent);
    }

    public final void b(JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(jSONObject, "jsonObject");
        JSONObject a2 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(jSONObject, Api.COL_CAT));
        JSONObject a3 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(jSONObject, "metrics"));
        JSONObject a4 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(jSONObject, "timing"));
        JSONObject a5 = com.bytedance.android.monitorV2.util.f.a(com.bytedance.android.monitorV2.util.f.c(jSONObject, "extra"));
        String c = com.bytedance.android.monitorV2.util.f.c(jSONObject, "bid");
        com.bytedance.android.monitorV2.entity.c a6 = new c.a(com.bytedance.android.monitorV2.util.f.c(jSONObject, "eventName")).a(a2).c(a5).e(a4).b(a3).a(d(jSONObject)).a();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(c, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            kotlin.jvm.internal.l.b(a6, "customInfo");
            a6.b(c);
        }
        CustomEvent customEvent = new CustomEvent();
        customEvent.a(a6);
        Map<String, Object> f = customEvent.f();
        c.a a7 = this.t.a();
        f.put("config_bid", a7 != null ? a7.f : null);
        customEvent.f().put("jsb_bid", this.c);
        customEvent.k();
        a(customEvent);
    }

    public final void b(String str, String str2) {
        if (str != null) {
            CommonEvent commonEvent = new CommonEvent(str);
            commonEvent.k();
            Map<String, Object> f = commonEvent.f();
            c.a a2 = this.t.a();
            f.put("config_bid", a2 != null ? a2.f : null);
            commonEvent.a(this.f);
            commonEvent.a((com.bytedance.android.monitorV2.entity.f) ZeusTransformUtils.preCheckCast(this.e, com.bytedance.android.monitorV2.entity.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            commonEvent.a(com.bytedance.android.monitorV2.util.f.a(str2).optJSONObject("jsInfo"));
            commonEvent.b(com.bytedance.android.monitorV2.util.f.a(str2).optJSONObject("jsBase"));
            this.s.a(DataProcessorManager.a.WEB_VIEW, commonEvent);
        }
        m().b(str);
    }

    public final void a(CommonEvent commonEvent, JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(commonEvent, Api.KEY_V1);
        if (kotlin.jvm.internal.l.a("blank", commonEvent.getEventType())) {
            com.bytedance.android.monitorV2.util.f.a(jSONObject, "enter_page_time", m().e());
        }
        String n = commonEvent.getEventType();
        if (n.hashCode() == -1898518694 && n.equals("falconPerf")) {
            ((com.bytedance.android.monitorV2.webview.b.a.a) ZeusTransformUtils.preCheckCast(new com.bytedance.android.monitorV2.webview.b.b.a(this.e), com.bytedance.android.monitorV2.webview.b.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b(jSONObject);
        }
        commonEvent.a((com.bytedance.android.monitorV2.entity.f) ZeusTransformUtils.preCheckCast(this.e, com.bytedance.android.monitorV2.entity.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        commonEvent.a(this.f);
        commonEvent.a((com.bytedance.android.monitorV2.a.b) ZeusTransformUtils.preCheckCast(jSONObject == null ? null : new b(jSONObject, commonEvent, commonEvent.getEventType()), com.bytedance.android.monitorV2.a.b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        this.s.a(DataProcessorManager.a.WEB_VIEW, commonEvent);
        m().b(commonEvent.getEventType());
    }

    /* compiled from: NavigationDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0016J\n\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/monitorV2/webview/NavigationDataManager$postNativeEvent$1", "Lcom/bytedance/android/monitorV2/webview/cache/base/WebBaseReportData;", "getContainerInfo", "Lcom/bytedance/android/monitorV2/base/IMonitorData;", "getNativeInfo", "Lcom/bytedance/android/monitorV2/base/BaseNativeInfo;", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a extends com.bytedance.android.monitorV2.webview.b.a.a {
        final /* synthetic */ CommonEvent b;
        final /* synthetic */ JSONObject c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(CommonEvent commonEvent, JSONObject jSONObject, com.bytedance.android.monitorV2.webview.b.b.b bVar, String str, String str2) {
            super(bVar, str, str2);
            this.b = commonEvent;
            this.c = jSONObject;
        }
    }

    /* compiled from: NavigationDataManager.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016¨\u0006\u0006"}, d2 = {"com/bytedance/android/monitorV2/webview/NavigationDataManager$postNativeEvent$nativeInfo$1", "Lcom/bytedance/android/monitorV2/base/BaseNativeInfo;", "fillInJsonObject", "", "jsonObject", "Lorg/json/JSONObject;", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
    /* renamed from: com.bytedance.android.monitorV2.webview.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b extends com.bytedance.android.monitorV2.a.b {
        final /* synthetic */ JSONObject b;
        final /* synthetic */ CommonEvent c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(JSONObject jSONObject, CommonEvent commonEvent, String str) {
            super(str);
            this.b = jSONObject;
            this.c = commonEvent;
        }

        @Override // com.bytedance.android.monitorV2.a.a
        public void a(JSONObject jSONObject) {
            kotlin.jvm.internal.l.d(jSONObject, "jsonObject");
            com.bytedance.android.monitorV2.util.f.a(jSONObject, this.b);
        }
    }

    private final void o() {
        this.e.c(this.t.m());
        this.e.a(this.j);
        this.e.b(this.k);
        this.e.c(this.u);
        this.e.a(com.bytedance.android.monitorV2.util.l.a());
        this.e.b(this.b);
        this.e.d(this.p);
        p();
        this.e.b(this.l);
        com.bytedance.android.monitorV2.webview.b.b.b bVar = this.e;
        c.a a2 = this.t.a();
        bVar.e = a2 != null ? a2.g : null;
        WebView c = this.t.c();
        if (c != null) {
            this.e.a((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(c.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    public final void c(String str) {
        m().a(com.bytedance.android.monitorV2.util.f.a(str));
        JSONObject a2 = com.bytedance.android.monitorV2.util.f.a(str);
        kotlin.jvm.internal.l.b(a2, "JsonUtils.safeToJsonOb(json)");
        c(a2);
    }

    public final void c(JSONObject jSONObject) {
        kotlin.jvm.internal.l.d(jSONObject, "jsonObject");
        if (this.o) {
            return;
        }
        n().b(jSONObject.optJSONObject("jsBase"));
        n().a(jSONObject.optJSONObject("jsInfo"));
        com.bytedance.android.monitorV2.l.b.b(this.a, "coverPerf " + n().hashCode());
    }

    public final void i() {
        com.bytedance.android.monitorV2.l.b.b(this.a, "clearNavigationData");
        o();
        m().a(this.f);
        m().a(this.g);
        n().a(this.f);
        n().a(this.g);
        n().a((com.bytedance.android.monitorV2.entity.f) ZeusTransformUtils.preCheckCast(this.e, com.bytedance.android.monitorV2.entity.f.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        n().a(m().a());
        this.s.a(DataProcessorManager.a.WEB_VIEW, n());
    }

    private final int d(JSONObject jSONObject) {
        return jSONObject.has("level") ? com.bytedance.android.monitorV2.util.f.a(jSONObject, "level") : (!jSONObject.has("canSample") || (com.bytedance.android.monitorV2.util.f.a(jSONObject, "canSample") != 0 && com.bytedance.android.monitorV2.util.f.a(jSONObject, "canSample", (Boolean) true))) ? 2 : 0;
    }

    private final void p() {
        WebView c = this.t.c();
        if (c != null) {
            com.bytedance.android.monitorV2.util.f.a(this.l, "use_ttweb", (Object) Boolean.valueOf(b(c)));
        }
    }

    private final boolean b(WebView webView) {
        c a2 = m.a();
        if (a2 != null) {
            return ((m) ZeusTransformUtils.preCheckCast(a2, m.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).b() && TTUtils.a.b(webView);
        }
        throw new u("null cannot be cast to non-null type com.bytedance.android.monitorV2.webview.WebViewMonitorHelper");
    }
}
