package com.bytedance.falconx;

import android.content.Context;
import android.os.SystemClock;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.falconx.debug.WebOfflineAnalyze;
import com.bytedance.falconx.statistic.InterceptorModel;
import com.bytedance.falconx.statistic.StatisticThread;
import com.bytedance.geckox.logger.GeckoLogger;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class WebOffline {
    public static final String TAG = "WebOffline-falcon";
    private boolean isEnable = true;
    private WebOfflineConfig mConfig;
    private FalconRequestIntercept mFalconRequestIntercept;

    public WebOffline(WebOfflineConfig webOfflineConfig) {
        if (webOfflineConfig == null) {
            throw new IllegalArgumentException("config == null");
        }
        this.mConfig = webOfflineConfig;
        StatisticThread.getInstance((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(webOfflineConfig.getContext(), BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).setWebOfflineConfig(this.mConfig);
        this.mFalconRequestIntercept = new FalconRequestIntercept(this.mConfig);
        WebOfflineAnalyze.addOfflineCache(this.mConfig);
    }

    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (!isEnable()) {
            return null;
        }
        try {
            List<IRequestIntercept> requestIntercepts = this.mConfig.getRequestIntercepts();
            if (requestIntercepts != null && !requestIntercepts.isEmpty()) {
                InterceptorModel interceptorModel = new InterceptorModel();
                Iterator<IRequestIntercept> it = requestIntercepts.iterator();
                while (it.hasNext()) {
                    IRequestIntercept iRequestIntercept = (IRequestIntercept) ZeusTransformUtils.preCheckCast(it.next(), IRequestIntercept.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
                    interceptorModel.startTime = Long.valueOf(SystemClock.uptimeMillis());
                    WebResourceResponse shouldInterceptRequest = iRequestIntercept.shouldInterceptRequest(webView, str);
                    if (shouldInterceptRequest != null) {
                        interceptorModel.loadFinish(true);
                        interceptorModel.url = str;
                        interceptorModel.mimeType = shouldInterceptRequest.getMimeType();
                        WebOfflineGlobalMonitor.onInterceptRequest(webView, interceptorModel, false);
                        return shouldInterceptRequest;
                    }
                }
            }
            return this.mFalconRequestIntercept.shouldInterceptRequest(webView, str);
        } catch (Throwable th) {
            GeckoLogger.w(TAG, "shouldInterceptRequest:", th);
            return null;
        }
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public void setEnable(boolean z) {
        this.isEnable = z;
    }

    public void release() throws Throwable {
        this.mFalconRequestIntercept.release();
        WebOfflineAnalyze.release();
    }
}
