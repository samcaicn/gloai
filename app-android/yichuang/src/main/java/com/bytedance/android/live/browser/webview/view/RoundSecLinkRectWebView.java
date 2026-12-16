package com.bytedance.android.live.browser.webview.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import com.bytedance.android.live.browser.webview.secLink.LiveSecLinkManager;
import com.bytedance.android.live.core.b.a;
import com.bytedance.e.c.a.c;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class RoundSecLinkRectWebView extends RoundRectWebView {
    private static final String DEFAULT_SCENE = "deeplink";
    private static final String TAG = "RoundSecLinkRectWebView";
    private c mStrategy;

    public RoundSecLinkRectWebView(Context context, String str) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.mStrategy = LiveSecLinkManager.b(this, (TextUtils.isEmpty(str) || "null".equals(str)) ? DEFAULT_SCENE : str);
    }

    public RoundSecLinkRectWebView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
    }

    public RoundSecLinkRectWebView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
    }

    @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView, com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void loadUrl(String str) {
        String a2 = LiveSecLinkManager.a(str, this.mStrategy);
        a.b(TAG, a2);
        super.loadUrl(a2);
    }

    @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView, com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        String a2 = LiveSecLinkManager.a(str, this.mStrategy);
        a.b(TAG, a2);
        super.loadUrl(a2, map2);
    }

    @Override // com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public boolean canGoBack() {
        if (getCurrentStrategy() == null) {
            return super.canGoBack();
        }
        return super.canGoBack() && getCurrentStrategy().a();
    }

    @Override // com.bytedance.android.live.browser.webview.view.RoundRectWebView, com.bytedance.android.live.browser.webview.SSWebView, android.webkit.WebView
    public void goBack() {
        if (getCurrentStrategy() == null) {
            super.goBack();
        } else {
            if (getCurrentStrategy().b()) {
                return;
            }
            super.goBack();
        }
    }

    public c getCurrentStrategy() {
        return this.mStrategy;
    }
}
