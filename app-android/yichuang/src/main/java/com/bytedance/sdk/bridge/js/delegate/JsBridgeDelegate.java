package com.bytedance.sdk.bridge.js.delegate;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.BridgeManager;
import com.bytedance.sdk.bridge.BridgeRegistry;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.JsBridgeRegistry;
import com.bytedance.sdk.bridge.js.spec.JsBridgeContext;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.js.webview.WebViewClientWrapper;
import com.bytedance.sdk.bridge.js.webview.WebViewWrapper;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.e.d;
import kotlin.e.n;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.w;
import kotlin.u;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: JsBridgeDelegate.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ \u0010 \u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ$\u0010#\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00162\b\u0010$\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0010\u0010&\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010'\u001a\u00020\u00172\u0006\u0010\u001c\u001a\u00020\u0016J$\u0010(\u001a\u00020!2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0007J\b\u0010)\u001a\u00020!H\u0002J\u0016\u0010*\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0004J \u0010+\u001a\u00020!2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ \u0010+\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ&\u0010+\u001a\u00020\u001b2\u0006\u00100\u001a\u00020\u001d2\f\u00101\u001a\b\u0012\u0004\u0012\u00020-022\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ \u00103\u001a\u0002042\u0006\u00100\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fJ\u0018\u00105\u001a\n\u0012\u0004\u0012\u00020-\u0018\u0001022\u0006\u0010\"\u001a\u00020\u0004H\u0002J(\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u00020\u00042\b\u00108\u001a\u0004\u0018\u0001092\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010:\u001a\u00020!J\u001a\u0010;\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\b\u0010<\u001a\u0004\u0018\u000109H\u0002J\u000e\u0010=\u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0004J \u0010>\u001a\n\u0012\u0004\u0012\u00020-\u0018\u0001022\u0006\u00100\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020\u0004H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006?"}, d2 = {"Lcom/bytedance/sdk/bridge/js/delegate/JsBridgeDelegate;", "", "()V", "DISPATCH_MESSAGE_PATH", "", "GET_URL_OUT_TIME", "", "NEW_JS_NATIVE_PROTOCOL", "RESULT_PATH", "SCHEMA", "STATUS_MSG_GET_WEBVIEW_WRAPPER", "TAG", "TYPE_EVENT", "dispatchMessageUrl", "js2NativeModuleName", "mainHander", "Landroid/os/Handler;", "native2JsModuleName", "resultUrl", "sceneFetchQueue", "webViewWrapperContainer", "Ljava/util/WeakHashMap;", "Landroid/webkit/WebView;", "Lcom/bytedance/sdk/bridge/js/webview/WebViewWrapper;", "getWebViewWrapperContainer", "()Ljava/util/WeakHashMap;", "delegateJavaScriptInterface", "", "webView", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "delegateMessage", "", "url", "delegateWebView", "webViewClient", "Landroid/webkit/WebViewClient;", "fetchQueue", "getWebViewWrapper", "handleSchema", "isMainThread", "loadUrl", "onJsbridgeRequest", "request", "Lcom/bytedance/sdk/bridge/js/delegate/JsBridgeRequest;", "bridgeContext", "Lcom/bytedance/sdk/bridge/js/spec/JsBridgeContext;", "view", "requests", "", "onJsbridgeRequestSync", "Lcom/bytedance/sdk/bridge/model/BridgeResult;", "parseJsbridgeSchema", "sendCallbackMsg", "callback_id", "res", "Lorg/json/JSONObject;", "isEvent", "sendJsMessage", "o", "shouldOverrideUrlLoading", "tryGetJsBridgeRequest", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.a.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsBridgeDelegate {
    private static final String d;
    private static final String e;
    private static final String f;
    private static final Handler g;
    private static final String h;
    private static final WeakHashMap<WebView, WebViewWrapper> i;
    public static final JsBridgeDelegate a = new JsBridgeDelegate();
    private static final String b = b;
    private static final String b = b;
    private static final long c = c;
    private static final long c = c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeDelegate.kt */
    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "s", "", "kotlin.jvm.PlatformType", "onReceiveValue"}, k = 3, mv = {1, 1, 10})
    /* renamed from: com.bytedance.sdk.bridge.js.a.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class a<T> implements ValueCallback<String> {
        public static final a a = new a();

        a() {
        }

        @Override // android.webkit.ValueCallback
        public /* synthetic */ void onReceiveValue(String str) {
            a((String) ZeusTransformUtils.preCheckCast(str, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }

        public final void a(String str) {
            Logger logger = Logger.a;
            l.b(str, "s");
            logger.a(JsBridgeDelegate.b, str);
        }
    }

    static {
        String str;
        StringBuilder sb = new StringBuilder();
        com.bytedance.sdk.bridge.b a2 = BridgeManager.a.a();
        if (a2 == null || (str = a2.b()) == null) {
            str = "nativeapp";
        }
        sb.append(str);
        sb.append("://");
        String sb2 = sb.toString();
        d = sb2;
        e = sb2 + "dispatch_message/";
        f = sb2 + "private/setresult/";
        g = new Handler(Looper.getMainLooper());
        h = "event";
        i = new WeakHashMap<>();
    }

    private JsBridgeDelegate() {
    }

    public final WeakHashMap<WebView, WebViewWrapper> a() {
        return i;
    }

    public final void a(WebView webView, WebViewClient webViewClient, Lifecycle lifecycle) {
        l.d(webView, "webView");
        BridgeRegistry.a.b();
        webView.setWebViewClient((WebViewClient) ZeusTransformUtils.preCheckCast(new WebViewClientWrapper(webViewClient), WebViewClient.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        if (Build.VERSION.SDK_INT >= 17) {
            webView.addJavascriptInterface(new JavaScriptInterfaceModule((IWebView) ZeusTransformUtils.preCheckCast(a(webView), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle), "JS2NativeBridge");
        }
    }

    public final boolean a(IWebView iWebView, String str, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "webView");
        l.d(str, "url");
        BridgeRegistry.a.b();
        return b(iWebView2, str, lifecycle);
    }

    public final void a(IWebView iWebView, String str) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "webView");
        l.d(str, "url");
        boolean z = false;
        if (Build.VERSION.SDK_INT >= 19) {
            try {
                if (ZeusTransformUtils.instanceOf(iWebView2, WebViewWrapper.class)) {
                    iWebView2.a(str, a.a);
                } else {
                    iWebView2.a(str, null);
                }
                z = true;
            } catch (Throwable th) {
                if (!ZeusTransformUtils.instanceOf(th, IllegalStateException.class)) {
                    th.printStackTrace();
                }
            }
        }
        if (z) {
            return;
        }
        try {
            iWebView2.a(str);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public final void a(IWebView iWebView, List<JsBridgeRequest> list, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "view");
        l.d(list2, "requests");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (it.hasNext()) {
            a.a(iWebView2, (JsBridgeRequest) ZeusTransformUtils.preCheckCast(it.next(), JsBridgeRequest.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), lifecycle);
        }
    }

    public final void a(IWebView iWebView, JsBridgeRequest jsBridgeRequest, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "view");
        l.d(jsBridgeRequest, "request");
        if (jsBridgeRequest.getC() != null) {
            Logger.a.a(b, "onJsbridgeRequest - " + jsBridgeRequest.getC());
            JsBridgeRegistry jsBridgeRegistry = JsBridgeRegistry.a;
            String c2 = jsBridgeRequest.getC();
            if (c2 == null) {
                l.a();
            }
            jsBridgeRegistry.call(c2, jsBridgeRequest.getE(), new JsBridgeContext(iWebView2, jsBridgeRequest.getB(), null, 4, null), lifecycle);
        }
    }

    public final BridgeResult b(IWebView iWebView, JsBridgeRequest jsBridgeRequest, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "view");
        l.d(jsBridgeRequest, "request");
        Object obj = new Object();
        if (jsBridgeRequest.getC() != null) {
            w.d dVar = new w.d();
            dVar.a = jsBridgeRequest.getF();
            JsBridgeRegistry.a.a().postAtFrontOfQueue((Runnable) ZeusTransformUtils.preCheckCast(new b(dVar, iWebView2, obj), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            synchronized (obj) {
                obj.wait(c);
                ab abVar = ab.a;
            }
            if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast((String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                return BridgeResult.b.a(BridgeResult.a, "param currentUrl must not be null in sync-call.", (JSONObject) null, 2, (Object) null);
            }
            JsBridgeRegistry jsBridgeRegistry = JsBridgeRegistry.a;
            String c2 = jsBridgeRequest.getC();
            if (c2 == null) {
                l.a();
            }
            JSONObject e2 = jsBridgeRequest.getE();
            String b2 = jsBridgeRequest.getB();
            String str = (String) ZeusTransformUtils.preCheckCast(dVar.a, String.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (str == null) {
                l.a();
            }
            return jsBridgeRegistry.a(c2, e2, new JsBridgeContext(iWebView2, b2, str), lifecycle);
        }
        return BridgeResult.b.a(BridgeResult.a, "param functionName is null.", (JSONObject) null, 2, (Object) null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeDelegate.kt */
    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 10})
    /* renamed from: com.bytedance.sdk.bridge.js.a.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class b implements Runnable {
        final /* synthetic */ w.d a;
        final /* synthetic */ IWebView b;
        final /* synthetic */ Object c;

        b(w.d dVar, IWebView iWebView, Object obj) {
            IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.a = dVar;
            this.b = iWebView2;
            this.c = obj;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.a.a = this.b.a();
            synchronized (this.c) {
                this.c.notify();
                ab abVar = ab.a;
            }
        }
    }

    public final void a(String str, JSONObject jSONObject, IWebView iWebView, boolean z) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(str, "callback_id");
        l.d(iWebView2, "webView");
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (z) {
                jSONObject2.put("__msg_type", "event");
                jSONObject2.put("__event_id", str);
            } else {
                jSONObject2.put("__msg_type", "callback");
            }
            jSONObject2.put("__callback_id", str);
            if (jSONObject != null) {
                jSONObject2.put("__params", jSONObject);
            }
            a(iWebView2, jSONObject2);
        } catch (Exception unused) {
        }
    }

    public static /* synthetic */ boolean a(JsBridgeDelegate jsBridgeDelegate, IWebView iWebView, String str, Lifecycle lifecycle, int i2, Object obj) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if ((i2 & 4) != 0) {
            lifecycle = (Lifecycle) ZeusTransformUtils.preCheckCast((Object) null, Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return jsBridgeDelegate.b(iWebView2, str, lifecycle);
    }

    public final boolean b(IWebView iWebView, String str, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "webView");
        l.d(str, "url");
        Logger.a.a(b, " handleSchema url = " + str);
        try {
            if (!a(str)) {
                return false;
            }
            List<JsBridgeRequest> b2 = b(iWebView2, str);
            if (b2 == null) {
                return true;
            }
            a.a(iWebView2, b2, lifecycle);
            return true;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public final boolean a(String str) {
        l.d(str, "url");
        return n.b(str, e, false, 2, (Object) null) || n.b(str, f, false, 2, (Object) null);
    }

    private final List<JsBridgeRequest> b(IWebView iWebView, String str) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (n.b(str, e, false, 2, (Object) null)) {
            a(iWebView2);
            return null;
        }
        if (n.b(str, f, false, 2, (Object) null)) {
            return b(str);
        }
        return null;
    }

    private final void a(IWebView iWebView) {
        a((IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "javascript:if(window.JSBridge && window.JSBridge._fetchQueue){ JSBridge._fetchQueue()} else {Native2JSBridge._fetchQueue()}");
    }

    private final List<JsBridgeRequest> b(String str) {
        int length = f.length();
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), '&', length, false, 4, (Object) null);
        if (a2 <= 0) {
            return null;
        }
        if (str != null) {
            String substring = str.substring(length, a2);
            l.b(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            int i2 = a2 + 1;
            if (str != null) {
                String substring2 = str.substring(i2);
                l.b(substring2, "(this as java.lang.String).substring(startIndex)");
                if (l.a(substring, "SCENE_FETCHQUEUE") && substring2.length() > 0) {
                    try {
                        byte[] decode = Base64.decode(substring2, 2);
                        l.b(decode, "Base64.decode(msg, Base64.NO_WRAP)");
                        JSONArray jSONArray = new JSONArray(new String(decode, d.b));
                        int length2 = jSONArray.length();
                        List<JsBridgeRequest> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                        for (int i3 = 0; i3 < length2; i3++) {
                            JSONObject jSONObject = jSONArray.getJSONObject(i3);
                            String optString = jSONObject.optString("func");
                            String optString2 = jSONObject.optString("__msg_type");
                            if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString2, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) && !l.a(h, optString2) && !TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(optString, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
                                l.b(jSONObject, "requestInfo");
                                l.b(optString, "func");
                                list.add(new JsBridgeRequest(jSONObject, optString));
                            }
                        }
                        return list;
                    } catch (Exception unused) {
                        Log.w(b, "failed to parse jsbridge msg queue " + substring2);
                    }
                }
                return null;
            }
            throw new u("null cannot be cast to non-null type java.lang.String");
        }
        throw new u("null cannot be cast to non-null type java.lang.String");
    }

    private final void a(IWebView iWebView, JSONObject jSONObject) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (jSONObject == null) {
            return;
        }
        String str = "javascript:if(window.JSBridge && window.JSBridge._handleMessageFromApp){ window.JSBridge && window.JSBridge._handleMessageFromApp(" + jSONObject + ")} else { window.Native2JSBridge && window.Native2JSBridge._handleMessageFromApp(" + jSONObject + ")}";
        if (b()) {
            a(iWebView2, str);
        } else {
            g.post((Runnable) ZeusTransformUtils.preCheckCast(new c(iWebView2, str), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: JsBridgeDelegate.kt */
    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 10})
    /* renamed from: com.bytedance.sdk.bridge.js.a.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static final class c implements Runnable {
        final /* synthetic */ IWebView a;
        final /* synthetic */ String b;

        c(IWebView iWebView, String str) {
            this.a = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            this.b = str;
        }

        @Override // java.lang.Runnable
        public final void run() {
            JsBridgeDelegate.a.a(this.a, this.b);
        }
    }

    private final boolean b() {
        if (l.a(Looper.myLooper(), Looper.getMainLooper())) {
            Looper mainLooper = Looper.getMainLooper();
            l.b(mainLooper, "Looper.getMainLooper()");
            if (l.a(mainLooper.getThread(), Thread.currentThread())) {
                return true;
            }
        }
        return false;
    }

    public final WebViewWrapper a(WebView webView) {
        WebViewWrapper webViewWrapper;
        l.d(webView, "webView");
        try {
            webViewWrapper = (WebViewWrapper) ZeusTransformUtils.preCheckCast(i.get(webView), WebViewWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        } catch (Exception e2) {
            e2.printStackTrace();
            WebViewWrapper webViewWrapper2 = (WebViewWrapper) ZeusTransformUtils.preCheckCast((Object) null, WebViewWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            try {
                StringBuilder sb = new StringBuilder();
                sb.append("getWebViewWrapper exception ");
                e2.printStackTrace();
                sb.append(ab.a);
                jSONObject2.put("error_msg", sb.toString());
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
            BridgeMonitor.a.a(1, "getWebViewWrapper", jSONObject, jSONObject2);
            webViewWrapper = webViewWrapper2;
        }
        if (ZeusTransformUtils.instanceOf(webViewWrapper, WebViewWrapper.class)) {
            Logger.a.a(b, "getWebViewWrapper webViewWrapperContainer contains.");
            return webViewWrapper;
        }
        Logger.a.a(b, "getWebViewWrapper webViewWrapperContainer not contains.");
        WebViewWrapper webViewWrapper3 = new WebViewWrapper(webView);
        ((Map) ZeusTransformUtils.preCheckCast(i, Map.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).put(webView, webViewWrapper3);
        return webViewWrapper3;
    }
}
