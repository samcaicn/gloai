package com.bytedance.android.live.browser;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.IWebViewRecord;
import com.bytedance.android.live.core.utils.ax;
import com.bytedance.android.livesdkapi.jsb.IExternalAnnieLifecycle;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveAnnieComponent;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveHybridComponent;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveLynxCallback;
import com.bytedance.android.livesdkapi.jsb.IExternalLiveWebCallback;
import com.bytedance.ies.web.jsbridge2.e;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.json.JSONObject;

/* compiled from: ExternalBrowserService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J$\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0017J$\u0010\u0013\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0017J\u0018\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J#\u0010\u001b\u001a\u00020\u0017\"\u0004\b\u0000\u0010\u001c2\u0006\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u0002H\u001cH\u0016¢\u0006\u0002\u0010\u001e¨\u0006\u001f"}, d2 = {"Lcom/bytedance/android/live/browser/ExternalBrowserService;", "Lcom/bytedance/android/livesdkapi/jsb/IExternalBrowserService;", "()V", "createHybrideCard", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveAnnieComponent;", "context", "Landroid/content/Context;", "uri", "Landroid/net/Uri;", "lifecycle", "Lcom/bytedance/android/livesdkapi/jsb/IExternalAnnieLifecycle;", "createLynxComponent", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveHybridComponent;", "activity", "Landroid/app/Activity;", "url", "", "lynxCallback", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveLynxCallback;", "createWebViewRecord", "webCallback", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveWebCallback;", "enqueueEvent", "", "eventName", "params", "Lorg/json/JSONObject;", "sendEventToAllJsBridges", "T", NotificationCompat.CATEGORY_EVENT, "(Ljava/lang/String;Ljava/lang/Object;)V", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class ExternalBrowserService implements IExternalBrowserService {
    @Deprecated(message = "新增代码勿用此方法")
    public IExternalLiveHybridComponent createLynxComponent(Activity activity, String url, IExternalLiveLynxCallback lynxCallback) {
        com.bytedance.android.live.lynx.a.a aVar;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IExternalLiveLynxCallback iExternalLiveLynxCallback = (IExternalLiveLynxCallback) ZeusTransformUtils.wrapperContextForParams(lynxCallback, IExternalLiveLynxCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(url, "url");
        try {
            aVar = ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).createLynxComponent(activity2, -1, url, true, LynxThreadStrategy.ALL_ON_UI, (LynxCallback) ZeusTransformUtils.preCheckCast(new b(iExternalLiveLynxCallback), LynxCallback.class, "com.byted.broadcast.lite"));
        } catch (Exception unused) {
            aVar = null;
        }
        if (aVar != null) {
            return (IExternalLiveHybridComponent) ZeusTransformUtils.preCheckCast(new a(aVar), IExternalLiveHybridComponent.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ExternalBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u0007\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0016J\u001a\u0010\r\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H\u0016¨\u0006\u0010"}, d2 = {"com/bytedance/android/live/browser/ExternalBrowserService$createLynxComponent$hybridComponent$1", "Lcom/bytedance/android/live/browser/LynxCallback;", "onFallback", "", "onFirstScreen", "lynxView", "Landroid/view/View;", "onLoadFailed", "errMsg", "", "onLoadSuccess", "onPageStart", "url", "onReceivedError", "info", "onRuntimeReady", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends LynxCallback {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IExternalLiveLynxCallback f2393a;

        b(IExternalLiveLynxCallback iExternalLiveLynxCallback) {
            this.f2393a = (IExternalLiveLynxCallback) ZeusTransformUtils.wrapperContextForParams(iExternalLiveLynxCallback, IExternalLiveLynxCallback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void a(View view) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onFirstScreen(view);
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void a(View view, String str) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onLoadFailed(view, str);
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void b(View view) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onLoadSuccess(view);
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void b(View view, String str) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onPageStart(view, str);
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void c(View view, String str) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onReceivedError(view, str);
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void a() {
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onFallback();
            }
        }

        @Override // com.bytedance.android.live.browser.LynxCallback
        public void c(View view) {
            kotlin.jvm.internal.l.d(view, "lynxView");
            IExternalLiveLynxCallback iExternalLiveLynxCallback = this.f2393a;
            if (iExternalLiveLynxCallback != null) {
                iExternalLiveLynxCallback.onRuntimeReady(view);
            }
        }
    }

    /* compiled from: ExternalBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J0\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0006\u0010\r\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J(\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0016J#\u0010\u001a\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u0002H\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016J0\u0010\u001f\u001a\u00020\u000b2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"com/bytedance/android/live/browser/ExternalBrowserService$createLynxComponent$1", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveHybridComponent;", "hybridView", "Landroid/view/View;", "getHybridView", "()Landroid/view/View;", "url", "", "getUrl", "()Ljava/lang/String;", "loadUrl", "", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "renderTemplate", "m", "", "", "sendJsEvent", "T", NotificationCompat.CATEGORY_EVENT, "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "data", "toTemplate", "", "templateAlias", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a implements IExternalLiveHybridComponent {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ com.bytedance.android.live.lynx.a.a f2390a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2391b;

        /* renamed from: c, reason: collision with root package name */
        private final View f2392c;

        a(com.bytedance.android.live.lynx.a.a aVar) {
            com.bytedance.android.live.lynx.a.a aVar2 = (com.bytedance.android.live.lynx.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.bytedance.android.live.lynx.a.a.class, "com.byted.broadcast.lite");
            this.f2390a = aVar2;
            this.f2391b = aVar2.b();
            this.f2392c = aVar2.c();
        }

        /* renamed from: getUrl, reason: from getter */
        public String getF2391b() {
            return this.f2391b;
        }

        /* renamed from: getHybridView, reason: from getter */
        public View getF2392c() {
            return this.f2392c;
        }

        public void loadUrl(String url) {
            kotlin.jvm.internal.l.d(url, "url");
            this.f2390a.a(url);
        }

        public <P, R> void registerMethod(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
            kotlin.jvm.internal.l.d(str, "name");
            kotlin.jvm.internal.l.d(fVar, "method");
            this.f2390a.a(str, fVar);
        }

        public void registerMethod(String str, e.b bVar) {
            e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "name");
            kotlin.jvm.internal.l.d(bVar2, "provider");
            this.f2390a.a(str, bVar2);
        }

        public void reload() {
            this.f2390a.f();
        }

        public void release() {
            this.f2390a.e();
        }

        public void renderTemplate(String url, Map<String, ? extends Object> m) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(m, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(url, "url");
            this.f2390a.a(url, map);
        }

        public void updateData(Map<String, ? extends Object> data) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(map, "data");
            this.f2390a.a(map);
        }

        public void updateData(Map<String, ? extends Object> data, boolean toTemplate, String templateAlias) {
            Map map = (Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(map, "data");
            this.f2390a.a(map, toTemplate, templateAlias);
        }

        public <T> void sendJsEvent(String event, T params) {
            kotlin.jvm.internal.l.d(event, NotificationCompat.CATEGORY_EVENT);
            this.f2390a.a(event, params);
        }
    }

    @Deprecated(message = "新增代码勿用此方法")
    public IExternalLiveHybridComponent createWebViewRecord(Activity activity, String url, IExternalLiveWebCallback webCallback) {
        IWebViewRecord iWebViewRecord;
        Activity activity2 = (Activity) ZeusTransformUtils.wrapperContextForParams(activity, Activity.class, "com.byted.broadcast.lite");
        IExternalLiveWebCallback iExternalLiveWebCallback = (IExternalLiveWebCallback) ZeusTransformUtils.wrapperContextForParams(webCallback, IExternalLiveWebCallback.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(activity2, "activity");
        kotlin.jvm.internal.l.d(url, "url");
        if (!kotlin.e.n.b(url, "http", false, 2, (Object) null)) {
            Uri parse = Uri.parse(url);
            kotlin.jvm.internal.l.b(parse, "Uri.parse(url)");
            url = ax.a(parse, "url", "");
        }
        try {
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(url, "realUrl");
            iWebViewRecord = iBrowserService.createWebViewRecord(activity2, url, (IBrowserService.d) ZeusTransformUtils.preCheckCast(new d(iExternalLiveWebCallback), IBrowserService.d.class, "com.byted.broadcast.lite"), (IBrowserService.c) ZeusTransformUtils.preCheckCast(new e(iExternalLiveWebCallback), IBrowserService.c.class, "com.byted.broadcast.lite"));
        } catch (Exception unused) {
            iWebViewRecord = null;
        }
        if (iWebViewRecord != null) {
            return (IExternalLiveHybridComponent) ZeusTransformUtils.preCheckCast(new c(iWebViewRecord), IExternalLiveHybridComponent.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    /* compiled from: ExternalBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"com/bytedance/android/live/browser/ExternalBrowserService$createWebViewRecord$hybridComponent$1", "Lcom/bytedance/android/live/browser/IBrowserService$PageFinishedListener;", "onPageFinished", "", "webView", "Landroid/webkit/WebView;", "url", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d implements IBrowserService.d {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IExternalLiveWebCallback f2397a;

        d(IExternalLiveWebCallback iExternalLiveWebCallback) {
            this.f2397a = (IExternalLiveWebCallback) ZeusTransformUtils.wrapperContextForParams(iExternalLiveWebCallback, IExternalLiveWebCallback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.browser.IBrowserService.d
        public void onPageFinished(WebView webView, String url) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, "url");
            IExternalLiveWebCallback iExternalLiveWebCallback = this.f2397a;
            if (iExternalLiveWebCallback != null) {
                iExternalLiveWebCallback.onPageFinished(webView, url);
            }
        }
    }

    /* compiled from: ExternalBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/live/browser/ExternalBrowserService$createWebViewRecord$hybridComponent$2", "Lcom/bytedance/android/live/browser/IBrowserService$PageErrorListener;", "onReceiveError", "", "webView", "Landroid/webkit/WebView;", "url", "", NotificationCompat.CATEGORY_MESSAGE, "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e implements IBrowserService.c {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IExternalLiveWebCallback f2398a;

        e(IExternalLiveWebCallback iExternalLiveWebCallback) {
            this.f2398a = (IExternalLiveWebCallback) ZeusTransformUtils.wrapperContextForParams(iExternalLiveWebCallback, IExternalLiveWebCallback.class, "com.byted.broadcast.lite");
        }

        @Override // com.bytedance.android.live.browser.IBrowserService.c
        public void onReceiveError(WebView webView, String url, String msg) {
            kotlin.jvm.internal.l.d(webView, "webView");
            kotlin.jvm.internal.l.d(url, "url");
            kotlin.jvm.internal.l.d(msg, NotificationCompat.CATEGORY_MESSAGE);
            IExternalLiveWebCallback iExternalLiveWebCallback = this.f2398a;
            if (iExternalLiveWebCallback != null) {
                IExternalLiveWebCallback.DefaultImpls.onReceiveError$default(iExternalLiveWebCallback, webView, url, (String) null, 4, (Object) null);
            }
        }
    }

    /* compiled from: ExternalBrowserService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000G\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J0\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0010\"\u0004\b\u0001\u0010\u00112\u0006\u0010\r\u001a\u00020\u00072\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u00110\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u000bH\u0016J\b\u0010\u0015\u001a\u00020\u000bH\u0016J(\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00072\u0016\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0019\u0018\u00010\u0018H\u0016J#\u0010\u001a\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u001b2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u0002H\u001bH\u0016¢\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u000b2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018H\u0016J0\u0010\u001f\u001a\u00020\u000b2\u0014\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u00182\u0006\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006$"}, d2 = {"com/bytedance/android/live/browser/ExternalBrowserService$createWebViewRecord$1", "Lcom/bytedance/android/livesdkapi/jsb/IExternalLiveHybridComponent;", "hybridView", "Landroid/view/View;", "getHybridView", "()Landroid/view/View;", "url", "", "getUrl", "()Ljava/lang/String;", "loadUrl", "", "registerMethod", "name", "provider", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod$Provider;", "P", "R", "method", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "release", "reload", "renderTemplate", "m", "", "", "sendJsEvent", "T", NotificationCompat.CATEGORY_EVENT, "params", "(Ljava/lang/String;Ljava/lang/Object;)V", "updateData", "data", "toTemplate", "", "templateAlias", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c implements IExternalLiveHybridComponent {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IWebViewRecord f2394a;

        /* renamed from: b, reason: collision with root package name */
        private final String f2395b;

        /* renamed from: c, reason: collision with root package name */
        private final View f2396c;

        public void renderTemplate(String url, Map<String, ? extends Object> m) {
            kotlin.jvm.internal.l.d(url, "url");
        }

        public void updateData(Map<String, ? extends Object> data) {
            kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite"), "data");
        }

        public void updateData(Map<String, ? extends Object> data, boolean toTemplate, String templateAlias) {
            kotlin.jvm.internal.l.d((Map) ZeusTransformUtils.wrapperContextForParams(data, Map.class, "com.byted.broadcast.lite"), "data");
        }

        c(IWebViewRecord iWebViewRecord) {
            IWebViewRecord iWebViewRecord2 = (IWebViewRecord) ZeusTransformUtils.wrapperContextForParams(iWebViewRecord, IWebViewRecord.class, "com.byted.broadcast.lite");
            this.f2394a = iWebViewRecord2;
            this.f2395b = iWebViewRecord2.b();
            this.f2396c = iWebViewRecord2.c();
        }

        /* renamed from: getUrl, reason: from getter */
        public String getF2395b() {
            return this.f2395b;
        }

        /* renamed from: getHybridView, reason: from getter */
        public View getF2396c() {
            return this.f2396c;
        }

        public void loadUrl(String url) {
            kotlin.jvm.internal.l.d(url, "url");
            this.f2394a.a(url);
        }

        public <P, R> void registerMethod(String str, com.bytedance.ies.web.jsbridge2.f<P, R> fVar) {
            kotlin.jvm.internal.l.d(str, "name");
            kotlin.jvm.internal.l.d(fVar, "method");
            this.f2394a.a(str, (com.bytedance.ies.web.jsbridge2.f) fVar);
        }

        public void registerMethod(String str, e.b bVar) {
            e.b bVar2 = (e.b) ZeusTransformUtils.wrapperContextForParams(bVar, e.b.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(str, "name");
            kotlin.jvm.internal.l.d(bVar2, "provider");
            this.f2394a.a(str, bVar2);
        }

        public void reload() {
            this.f2394a.f();
        }

        public void release() {
            this.f2394a.e();
        }

        public <T> void sendJsEvent(String event, T params) {
            kotlin.jvm.internal.l.d(event, NotificationCompat.CATEGORY_EVENT);
            this.f2394a.a(event, (String) params);
        }
    }

    public <T> void sendEventToAllJsBridges(String event, T params) {
        kotlin.jvm.internal.l.d(event, NotificationCompat.CATEGORY_EVENT);
        ((IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite")).sendEventToAllJsBridges(event, params);
    }

    public void enqueueEvent(String eventName, JSONObject params) {
        kotlin.jvm.internal.l.d(eventName, "eventName");
        kotlin.jvm.internal.l.d(params, "params");
        com.bytedance.ies.xbridge.c.b.a(new com.bytedance.ies.xbridge.c.a(eventName, System.currentTimeMillis(), (com.bytedance.ies.xbridge.n) ZeusTransformUtils.preCheckCast(new com.bytedance.ies.xbridge.model.a.a.d(params), com.bytedance.ies.xbridge.n.class, "com.byted.broadcast.lite")));
    }

    public IExternalLiveAnnieComponent createHybrideCard(Context context, Uri uri, IExternalAnnieLifecycle lifecycle) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        IExternalAnnieLifecycle iExternalAnnieLifecycle = (IExternalAnnieLifecycle) ZeusTransformUtils.wrapperContextForParams(lifecycle, IExternalAnnieLifecycle.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.d(context2, "context");
        kotlin.jvm.internal.l.d(uri, "uri");
        kotlin.jvm.internal.l.d(iExternalAnnieLifecycle, "lifecycle");
        IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        HybridCard hybridCard = iBrowserService != null ? iBrowserService.getHybridCard(context2, uri, (CommonLifecycle) ZeusTransformUtils.preCheckCast(new AnnieLifecycleProxy(iExternalAnnieLifecycle), CommonLifecycle.class, "com.byted.broadcast.lite")) : null;
        if (hybridCard != null) {
            return (IExternalLiveAnnieComponent) ZeusTransformUtils.preCheckCast(new ExternalLiveHybridComponentProxy(hybridCard), IExternalLiveAnnieComponent.class, "com.byted.broadcast.lite");
        }
        return null;
    }
}
