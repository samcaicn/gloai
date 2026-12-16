package com.bytedance.falconx;

import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebOfflineGlobalMonitor {
    private static IGlobalMonitor sGlobalMonitor;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface IGlobalMonitor {
        void onInterceptRequest(WebView webView, InterceptorModel interceptorModel, boolean z);
    }

    public static void setGlobalMonitor(IGlobalMonitor iGlobalMonitor) {
        sGlobalMonitor = (IGlobalMonitor) ZeusTransformUtils.wrapperContextForParams(iGlobalMonitor, IGlobalMonitor.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public static void onInterceptRequest(WebView webView, InterceptorModel interceptorModel, boolean z) {
        IGlobalMonitor iGlobalMonitor = sGlobalMonitor;
        if (iGlobalMonitor != null) {
            iGlobalMonitor.onInterceptRequest(webView, interceptorModel, z);
        }
    }
}
