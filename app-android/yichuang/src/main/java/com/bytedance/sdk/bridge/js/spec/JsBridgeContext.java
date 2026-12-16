package com.bytedance.sdk.bridge.js.spec;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.js.delegate.JsBridgeDelegate;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.js.webview.WebViewWrapper;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

/* compiled from: JsBridgeContext.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\n\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/bytedance/sdk/bridge/js/spec/JsBridgeContext;", "Lcom/bytedance/sdk/bridge/model/IBridgeContext;", "webView", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", "callBackId", "", "currentUrl", "(Lcom/bytedance/sdk/bridge/js/webview/IWebView;Ljava/lang/String;Ljava/lang/String;)V", "getCallBackId", "()Ljava/lang/String;", "webViewRef", "Ljava/lang/ref/WeakReference;", "callback", "", "bridgeResult", "Lcom/bytedance/sdk/bridge/model/BridgeResult;", "getActivity", "Landroid/app/Activity;", "getIWebView", "getUri", "getWebView", "Landroid/webkit/WebView;", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.spec.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class JsBridgeContext implements IBridgeContext {
    private final WeakReference<IWebView> a;
    private final String b;
    private final String c;

    public JsBridgeContext(IWebView iWebView, String str, String str2) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "webView");
        l.d(str2, "currentUrl");
        this.b = str;
        this.c = str2;
        this.a = new WeakReference<>(iWebView2);
    }

    public /* synthetic */ JsBridgeContext(IWebView iWebView, String str, String str2, int i, g gVar) {
        this((IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), str, (i & 4) != 0 ? "" : str2);
    }

    /* renamed from: d, reason: from getter */
    public final String getB() {
        return this.b;
    }

    public final WebView a() {
        IWebView iWebView = (IWebView) ZeusTransformUtils.preCheckCast(this.a.get(), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (!ZeusTransformUtils.instanceOf(iWebView, WebViewWrapper.class)) {
            iWebView = null;
        }
        WebViewWrapper webViewWrapper = (WebViewWrapper) ZeusTransformUtils.preCheckCast(iWebView, WebViewWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (webViewWrapper != null) {
            return webViewWrapper.b();
        }
        return null;
    }

    public final IWebView b() {
        return (IWebView) ZeusTransformUtils.preCheckCast(this.a.get(), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public final String c() {
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.c, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME))) {
            return this.c;
        }
        IWebView iWebView = (IWebView) ZeusTransformUtils.preCheckCast(this.a.get(), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (iWebView != null) {
            return iWebView.a();
        }
        return null;
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public Activity getActivity() {
        IWebView iWebView = (IWebView) ZeusTransformUtils.preCheckCast(this.a.get(), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        Activity activity = iWebView != null ? (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(iWebView.getActivity(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null;
        if (activity != null) {
            return activity;
        }
        WebView a = a();
        for (Context context = a != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(a.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null; context != null && ZeusTransformUtils.instanceOf(context, ContextWrapper.class); context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (ZeusTransformUtils.instanceOf(context, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        WebView a2 = a();
        ViewParent parent = a2 != null ? a2.getParent() : null;
        while (parent != null) {
            View view = (View) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(parent, View.class) ? null : parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            if (ZeusTransformUtils.instanceOf(view != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null, Activity.class)) {
                break;
            }
            parent = parent.getParent();
        }
        if (!ZeusTransformUtils.instanceOf(parent, View.class)) {
            parent = null;
        }
        View view2 = (View) ZeusTransformUtils.preCheckCast(parent, View.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        for (Context context2 = view2 != null ? (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(view2.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME) : null; context2 != null && ZeusTransformUtils.instanceOf(context2, ContextWrapper.class); context2 = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(((ContextWrapper) ZeusTransformUtils.preCheckCast(context2, ContextWrapper.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).getBaseContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) {
            if (ZeusTransformUtils.instanceOf(context2, Activity.class)) {
                return (Activity) ZeusTransformUtils.preCheckCast(context2, Activity.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.bridge.model.IBridgeContext
    public void a(BridgeResult bridgeResult) {
        l.d(bridgeResult, "bridgeResult");
        IWebView b = b();
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(this.b, CharSequence.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || b == null) {
            return;
        }
        JsBridgeDelegate jsBridgeDelegate = JsBridgeDelegate.a;
        String str = this.b;
        if (str == null) {
            l.a();
        }
        jsBridgeDelegate.a(str, bridgeResult.a(), b, false);
    }
}
