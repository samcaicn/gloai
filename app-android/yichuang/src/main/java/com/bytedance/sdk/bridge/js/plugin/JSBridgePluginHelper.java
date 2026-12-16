package com.bytedance.sdk.bridge.js.plugin;

import android.graphics.Bitmap;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* compiled from: JSBridgePluginHelper.kt */
@Metadata(bv = {1, 0, 2}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b¨\u0006\r"}, d2 = {"Lcom/bytedance/sdk/bridge/js/plugin/JSBridgePluginHelper;", "", "()V", "iterateOnPageStarted", "", "view", "Landroid/webkit/WebView;", "url", "", "favicon", "Landroid/graphics/Bitmap;", "iterateshouldOverrideUrlLoading", "", "js-bridge_release"}, k = 1, mv = {1, 1, 10})
/* renamed from: com.bytedance.sdk.bridge.js.b.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class JSBridgePluginHelper {
    public static final JSBridgePluginHelper a = new JSBridgePluginHelper();

    private JSBridgePluginHelper() {
    }

    public final boolean a(WebView webView, String str) {
        boolean z;
        l.d(webView, "view");
        l.d(str, "url");
        if (!JSBridgePluginManager.a.a()) {
            return false;
        }
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JSBridgePluginManager.a.b(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
        while (true) {
            while (it.hasNext()) {
                z = z || ((WebViewClientPlugin) ZeusTransformUtils.preCheckCast(it.next(), WebViewClientPlugin.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(webView, str);
            }
            return z;
        }
    }

    public final void a(WebView webView, String str, Bitmap bitmap) {
        if (JSBridgePluginManager.a.a()) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(JSBridgePluginManager.a.b(), Iterable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).iterator();
            while (it.hasNext()) {
                ((WebViewClientPlugin) ZeusTransformUtils.preCheckCast(it.next(), WebViewClientPlugin.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).a(webView, str, bitmap);
            }
        }
    }
}
