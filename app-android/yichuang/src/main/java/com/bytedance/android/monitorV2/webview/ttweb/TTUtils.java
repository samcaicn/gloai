package com.bytedance.android.monitorV2.webview.ttweb;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.util.c;
import com.bytedance.android.monitorV2.util.j;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import kotlin.u;

/* compiled from: TTUtils.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/bytedance/android/monitorV2/webview/ttweb/TTUtils;", "", "()V", "getTTWebHookState", "", "webView", "Landroid/webkit/WebView;", "isTTWebView", "com.bytedance.android.hybrid.monitor.webview"}, k = 1, mv = {1, 1, 15})
/* renamed from: com.bytedance.android.monitorV2.webview.c.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class TTUtils {
    public static final TTUtils a = new TTUtils();

    private TTUtils() {
    }

    public final boolean a(WebView webView) {
        try {
            Object invoke = ZeusTransformUtils.forName("com.bytedance.lynx.webview.TTWebSdk", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME).getDeclaredMethod("isTTWebView", WebView.class).invoke(null, webView);
            if (invoke != null) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(invoke, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
            }
            throw new u("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Exception e) {
            c.a((Throwable) ZeusTransformUtils.preCheckCast(e, Throwable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            return false;
        }
    }

    public final boolean b(WebView webView) {
        l.d(webView, "webView");
        try {
            Method a2 = j.a((Class<?>) ZeusTransformUtils.forName("com.bytedance.lynx.webview.TTWebSdk", BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), "isWebViewSupportInterceptor", (Class<?>[]) new Class[]{WebView.class});
            l.b(a2, "isHookSuccessMethod");
            a2.setAccessible(true);
            Object invoke = a2.invoke(null, webView);
            if (invoke != null) {
                return ((Boolean) ZeusTransformUtils.preCheckCast(invoke, Boolean.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).booleanValue();
            }
            throw new u("null cannot be cast to non-null type kotlin.Boolean");
        } catch (Throwable th) {
            c.a(th);
            return false;
        }
    }
}
