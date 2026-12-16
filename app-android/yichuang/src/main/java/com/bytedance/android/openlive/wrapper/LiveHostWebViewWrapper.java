package com.bytedance.android.openlive.wrapper;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bytedance.android.live.base.api.ILiveHostWebViewParam;
import com.bytedance.android.livehostapi.wrap.AbsHostWebView;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveHostWebViewWrapper extends AbsHostWebView {
    ILiveHostWebViewParam webViewParam;

    public LiveHostWebViewWrapper(ILiveHostWebViewParam iLiveHostWebViewParam) {
        this.webViewParam = (ILiveHostWebViewParam) ZeusTransformUtils.wrapperContextForParams(iLiveHostWebViewParam, ILiveHostWebViewParam.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
    }

    public List<String> getShareCookie(String str) {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.getShareCookie(str);
        }
        return Collections.emptyList();
    }

    public Map<String, String> getHeaderMap(String str) {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            iLiveHostWebViewParam.getHeaderMap(str);
        }
        return Collections.emptyMap();
    }

    public WebResourceResponse interceptRequest(String str) {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.interceptRequest(str);
        }
        return null;
    }

    public List<String> getSafeJsbHostList() {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.getSafeJsbHostList();
        }
        return Collections.emptyList();
    }

    public boolean isSafeDomain(String str) {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.isSafeDomain(str);
        }
        return false;
    }

    public void setCachePrefix(List<Pattern> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            iLiveHostWebViewParam.setCachePrefix(list2);
        }
    }

    public String getOfflineCacheDir() {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.getOfflineCacheDir();
        }
        return null;
    }

    public Object createJsBridge2(Context context, Object obj) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.createJsBridge2(context2, obj);
        }
        return null;
    }

    public String getGeckoChannel(boolean z) {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.getGeckoChannel(z);
        }
        return null;
    }

    public String getFileProvider() {
        ILiveHostWebViewParam iLiveHostWebViewParam = this.webViewParam;
        if (iLiveHostWebViewParam != null) {
            return iLiveHostWebViewParam.getFileProvider();
        }
        return null;
    }
}
