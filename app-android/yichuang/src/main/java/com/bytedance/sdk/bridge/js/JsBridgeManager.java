package com.bytedance.sdk.bridge.js;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.news.common.service.manager.d;
import com.bytedance.sdk.bridge.IBridgeAuthenticator;
import com.bytedance.sdk.bridge.annotation.BridgePrivilege;
import com.bytedance.sdk.bridge.api.BridgeService;
import com.bytedance.sdk.bridge.js.delegate.JsBridgeDelegate;
import com.bytedance.sdk.bridge.js.spec.IFlutterInterceptorListener;
import com.bytedance.sdk.bridge.js.spec.IJsBridgeMessageHandler;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;

/* compiled from: JsBridgeManager.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\\JsBridgeManager\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\u0005\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\u0005\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\u0005\n\u0002\u0010\u000b\n\u0002\\JsBridgeManager\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\u0002\n\u0002\u0018\u0002\n\u0002\\JsBridgeManager\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\\JsBridgeManager\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0004J\u001c\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u001c\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\"2\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J$\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u00042\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J$\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\"2\u0006\u0010\u001b\u001a\u00020\u00042\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J$\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J&\u0010)\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\\JsBridgeManager\u0010*\u001a\u0004\u0018\u00010+2\n\\JsBridgeManager\u0002\u0010 \u001a\u0004\u0018\u00010!H\u0007J\u0016\u0010,\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010 \u001a\u00020!J\u0016\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001fJ\u0016\u0010.\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\"J\u0018\u0010/\u001a\u00020\u001d2\u0006\u00100\u001a\u00020\u00042\\JsBridgeManager\\JsBridgeManager\u0001\u00101\u001a\u00020\u0004J\u000e\u00102\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u0001J\u000e\u00103\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\"J\u0016\u00103\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001fJ\u0018\u00103\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\"H\u0007J\u0016\u00104\u001a\u00020\u001d2\u0006\u0010-\u001a\u00020\u00012\u0006\u0010\u001e\u001a\u00020\u001fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\JsBridgeManager\t\u0010\n\"\u0004\\JsBridgeManager\u000b\u0010\fR\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\JsBridgeManager\u000f\u0010\u0010\"\u0004\\JsBridgeManager\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\\JsBridgeManager\u0015\u0010\u0016\"\u0004\\JsBridgeManager\u0017\u0010\u0018¨\u00065"}, d2 = {"Lcom/bytedance/sdk/bridge/js/JsBridgeManager;", "", "()V", "TAG", "", "bridgeService", "Lcom/bytedance/sdk/bridge/api/BridgeService;", "flutterInterceptorListener", "Lcom/bytedance/sdk/bridge/js/spec/IFlutterInterceptorListener;", "getFlutterInterceptorListener", "()Lcom/bytedance/sdk/bridge/js/spec/IFlutterInterceptorListener;", "setFlutterInterceptorListener", "(Lcom/bytedance/sdk/bridge/js/spec/IFlutterInterceptorListener;)V", "jsBridgeAuthenticator", "Lcom/bytedance/sdk/bridge/IBridgeAuthenticator;", "getJsBridgeAuthenticator", "()Lcom/bytedance/sdk/bridge/IBridgeAuthenticator;", "setJsBridgeAuthenticator", "(Lcom/bytedance/sdk/bridge/IBridgeAuthenticator;)V", "jsBridgeMessageHandler", "Lcom/bytedance/sdk/bridge/js/spec/IJsBridgeMessageHandler;", "getJsBridgeMessageHandler", "()Lcom/bytedance/sdk/bridge/js/spec/IJsBridgeMessageHandler;", "setJsBridgeMessageHandler", "(Lcom/bytedance/sdk/bridge/js/spec/IJsBridgeMessageHandler;)V", "canHandleUrl", "", "url", "delegateJavaScriptInterface", "", "webView", "Landroid/webkit/WebView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", "delegateMessage", "delegateRequest", "request", "Lcom/bytedance/sdk/bridge/js/delegate/JsBridgeRequest;", "bridgeContext", "Lcom/bytedance/sdk/bridge/js/spec/JsBridgeContext;", "delegateWebView", "webViewClient", "Landroid/webkit/WebViewClient;", "registerJsBridgeWithLifeCycle", "bridgeModule", "registerJsBridgeWithWebView", "registerJsEvent", Api.KEY_V1, "privilege", "registerJsGlobalBridge", "unregisterJsBridgeWithWebView", "unregisterSingleBridgeModuleWithWebView", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.JsBridgeManager, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsBridgeManager {
    private static IBridgeAuthenticator<String> JsBridgeManager;
    private static IJsBridgeMessageHandler c;
    private static IFlutterInterceptorListener e;
    public static final JsBridgeManager a = new JsBridgeManager();
    private static final BridgeService d = (BridgeService) ZeusTransformUtils.preCheckCast(d.a(BridgeService.class), BridgeService.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);

    public final void a(WebView webView, WebViewClient webViewClient) {
        a(this, webView, webViewClient, (Lifecycle) null, 4, (Object) null);
    }

    public final boolean a(WebView webView, String str) {
        return a(this, webView, str, (Lifecycle) null, 4, (Object) null);
    }

    private JsBridgeManager() {
    }

    public final IBridgeAuthenticator<String> a() {
        return JsBridgeManager;
    }

    public final IJsBridgeMessageHandler JsBridgeManager() {
        return c;
    }

    public final IFlutterInterceptorListener c() {
        return e;
    }

    public final void a(Object obj, WebView webView) {
        l.d(obj, "bridgeModule");
        l.d(webView, "webView");
        JsBridgeRegistry.a.a(obj, webView);
    }

    public final void JsBridgeManager(Object obj, WebView webView) {
        l.d(obj, "bridgeModule");
        l.d(webView, "webView");
        JsBridgeRegistry.a.JsBridgeManager(obj, webView);
    }

    public final void a(String str, @BridgePrivilege String str2) {
        l.d(str, Api.KEY_V1);
        l.d(str2, "privilege");
        JsBridgeRegistry.a.a(str, str2);
    }

    public static /* synthetic */ void a(JsBridgeManager jsBridgeManager, WebView webView, WebViewClient webViewClient, Lifecycle lifecycle, int i, Object obj) {
        if ((i & 4) != 0) {
            lifecycle = (Lifecycle) ZeusTransformUtils.preCheckCast((Object) null, Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        jsBridgeManager.a(webView, webViewClient, lifecycle);
    }

    public final void a(WebView webView, WebViewClient webViewClient, Lifecycle lifecycle) {
        l.d(webView, "webView");
        try {
            JsBridgeDelegate.a.a(webView, webViewClient, lifecycle);
        } catch (Exception e2) {
            e2.printStackTrace();
            BridgeService bridgeService = d;
            if (bridgeService != null) {
                StringBuilder sb = new StringBuilder();
                sb.append("delegateWebView ");
                e2.printStackTrace();
                sb.append(ab.a.toString());
                bridgeService.reportErrorInfo("JsBridgeManager", sb.toString());
            }
        }
    }

    public static /* synthetic */ boolean a(JsBridgeManager jsBridgeManager, WebView webView, String str, Lifecycle lifecycle, int i, Object obj) {
        if ((i & 4) != 0) {
            lifecycle = (Lifecycle) ZeusTransformUtils.preCheckCast((Object) null, Lifecycle.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
        return jsBridgeManager.a(webView, str, lifecycle);
    }

    public final boolean a(WebView webView, String str, Lifecycle lifecycle) {
        l.d(webView, "webView");
        l.d(str, "url");
        try {
            return JsBridgeDelegate.a.a((IWebView) ZeusTransformUtils.preCheckCast(JsBridgeDelegate.a.a(webView), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, lifecycle);
        } catch (Exception e2) {
            e2.printStackTrace();
            BridgeService bridgeService = d;
            if (bridgeService == null) {
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("delegateMessage ");
            e2.printStackTrace();
            sb.append(ab.a.toString());
            bridgeService.reportErrorInfo("JsBridgeManager", sb.toString());
            return false;
        }
    }

    public final boolean a(String str) {
        l.d(str, "url");
        return JsBridgeDelegate.a.a(str);
    }
}
