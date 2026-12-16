package com.bytedance.sdk.bridge.js.delegate;

import android.webkit.JavascriptInterface;
import androidx.lifecycle.Lifecycle;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.bytedance.sdk.bridge.monitor.BridgeMonitor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: JavaScriptInterfaceModule.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0007J\u001e\u0010\r\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0007J\u001e\u0010\u000f\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\b2\b\u0010\f\u001a\u0004\u0018\u00010\bH\u0007R\u000e\u0010\u0007\u001a\u00020\bX\u0082D¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/bytedance/sdk/bridge/js/delegate/JavaScriptInterfaceModule;", "", "webView", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", "lifecycle", "Landroidx/lifecycle/Lifecycle;", "(Lcom/bytedance/sdk/bridge/js/webview/IWebView;Landroid/arch/lifecycle/Lifecycle;)V", "TAG", "", "getLifecycle", "()Landroid/arch/lifecycle/Lifecycle;", "_invokeMethod", "message", "call", "bridgeName", "callSync", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.a.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JavaScriptInterfaceModule {
    private final String a;
    private final IWebView b;
    private final Lifecycle c;

    public JavaScriptInterfaceModule(IWebView iWebView, Lifecycle lifecycle) {
        IWebView iWebView2 = (IWebView) ZeusTransformUtils.wrapperContextForParams(iWebView, IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        l.d(iWebView2, "webView");
        this.b = iWebView2;
        this.c = lifecycle;
        this.a = "JavaScriptModule";
    }

    @JavascriptInterface
    public final String call(String bridgeName, String message) {
        Logger.a.a(this.a, "call - " + bridgeName + ' ' + message);
        JSONObject jSONObject = new JSONObject(message);
        try {
            if (bridgeName == null) {
                l.a();
            }
            JsBridgeDelegate.a.a(this.b, new JsBridgeRequest(jSONObject, bridgeName), this.c);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append("call error ");
            e.printStackTrace();
            sb.append(ab.a);
            jSONObject2.put("error_msg", sb.toString());
            BridgeMonitor.a.a(1, "jsCall", new JSONObject(), jSONObject2);
            return null;
        }
    }

    @JavascriptInterface
    public final String callSync(String bridgeName, String message) {
        Logger.a.a(this.a, "callSync - " + bridgeName + ' ' + message);
        JSONObject jSONObject = new JSONObject(message);
        try {
            if (bridgeName == null) {
                l.a();
            }
            BridgeResult b = JsBridgeDelegate.a.b(this.b, new JsBridgeRequest(jSONObject, bridgeName), this.c);
            return (b != null ? b.a() : null).toString();
        } catch (Exception e) {
            e.printStackTrace();
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append("callSync error ");
            e.printStackTrace();
            sb.append(ab.a);
            jSONObject2.put("error_msg", sb.toString());
            BridgeMonitor.a.a(1, "jsCallSync", new JSONObject(), jSONObject2);
            return null;
        }
    }

    @JavascriptInterface
    public final String _invokeMethod(String message) {
        Logger.a.a(this.a, "_invokeMethod - " + message);
        JSONObject jSONObject = new JSONObject(message);
        try {
            String optString = jSONObject.optString("func", "");
            l.b(optString, "bridgeName");
            JsBridgeDelegate.a.a(this.b, new JsBridgeRequest(jSONObject, optString), this.c);
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            JSONObject jSONObject2 = new JSONObject();
            StringBuilder sb = new StringBuilder();
            sb.append("call error ");
            e.printStackTrace();
            sb.append(ab.a);
            jSONObject2.put("error_msg", sb.toString());
            BridgeMonitor.a.a(1, "jsCall", new JSONObject(), jSONObject2);
            return null;
        }
    }
}
