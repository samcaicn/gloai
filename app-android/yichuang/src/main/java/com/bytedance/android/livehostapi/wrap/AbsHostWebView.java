package com.bytedance.android.livehostapi.wrap;

import android.content.Context;
import android.webkit.WebResourceResponse;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class AbsHostWebView implements IHostWebView {
    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public Object createJsBridge2(Context context, Object obj) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public String getFileProvider() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public String getGeckoChannel(boolean z) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public String getHostGeckoCacheDir() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public String getOfflineCacheDir() {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public void initXBridge() {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public WebResourceResponse interceptRequest(String str) {
        return null;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public boolean isSafeDomain(String str) {
        return false;
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public void setCachePrefix(List<Pattern> list) {
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public List<String> getShareCookie(String str) {
        return Collections.emptyList();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public Map<String, String> getHeaderMap(String str) {
        return Collections.emptyMap();
    }

    @Override // com.bytedance.android.livehostapi.platform.IHostWebView
    public List<String> getSafeJsbHostList() {
        return Collections.emptyList();
    }
}
