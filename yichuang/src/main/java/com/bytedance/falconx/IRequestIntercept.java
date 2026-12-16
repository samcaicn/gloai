package com.bytedance.falconx;

import android.webkit.WebResourceResponse;
import android.webkit.WebView;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public interface IRequestIntercept {
    WebResourceResponse shouldInterceptRequest(WebView webView, String str);
}
