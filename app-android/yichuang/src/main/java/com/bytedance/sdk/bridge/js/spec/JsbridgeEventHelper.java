package com.bytedance.sdk.bridge.js.spec;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.server.Api;
import com.bytedance.sdk.bridge.Logger;
import com.bytedance.sdk.bridge.js.JsBridgeRegistry;
import com.bytedance.sdk.bridge.js.delegate.JsBridgeDelegate;
import com.bytedance.sdk.bridge.js.webview.IWebView;
import com.bytedance.sdk.bridge.model.BridgeResult;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: JsbridgeEventHelper.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000eB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\fJ \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000b\u001a\u00020\rR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/bytedance/sdk/bridge/js/spec/JsbridgeEventHelper;", "", "()V", "TAG", "", "sendEvent", "", Api.KEY_V1, "Lcom/bytedance/sdk/bridge/js/spec/JsbridgeEventHelper$Event;", "data", "Lorg/json/JSONObject;", "webView", "Landroid/webkit/WebView;", "Lcom/bytedance/sdk/bridge/js/webview/IWebView;", "Event", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.spec.JsbridgeEventHelper, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JsbridgeEventHelper {
    public static final JsbridgeEventHelper a = new JsbridgeEventHelper();
    private static final String b = b;
    private static final String b = b;

    private JsbridgeEventHelper() {
    }

    public final boolean a(String str, JSONObject jSONObject, WebView webView) {
        l.d(str, Api.KEY_V1);
        l.d(webView, "webView");
        Logger.a.a(b, "sendEvent " + str + ' ' + String.valueOf(jSONObject));
        if (!JsBridgeRegistry.a.a(webView.getUrl(), str, webView)) {
            return false;
        }
        JsBridgeDelegate.a.a(str, BridgeResult.a.a(jSONObject, (String) null).a(), (IWebView) ZeusTransformUtils.preCheckCast(JsBridgeDelegate.a.a(webView), IWebView.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), true);
        return true;
    }
}
