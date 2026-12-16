package com.bytedance.android.live.browser.webview;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.IJsBridgeService;
import com.bytedance.android.live.browser.debug.HybridJsbTools;
import com.bytedance.android.live.browser.webview.config.LiveHybridSettingKeys;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostWebView;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.bytedance.ies.web.jsbridge2.u;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import javax.inject.Inject;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class SSWebView extends WebView implements u {
    private static final String TAG = "SSWebView";
    private List<Pattern> boeUrlPatternWhiteList;

    @Inject
    IJsBridgeService jsBridgeService;
    private String pageStartUrl;

    public SSWebView(Context context) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
        this.pageStartUrl = null;
        this.boeUrlPatternWhiteList = null;
        init();
    }

    public SSWebView(Context context, AttributeSet attributeSet) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"));
        this.pageStartUrl = null;
        this.boeUrlPatternWhiteList = null;
        init();
    }

    public SSWebView(Context context, AttributeSet attributeSet, int i) {
        super((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"), (AttributeSet) ZeusTransformUtils.wrapperContextForParams(attributeSet, AttributeSet.class, "com.byted.broadcast.lite"), i);
        this.pageStartUrl = null;
        this.boeUrlPatternWhiteList = null;
        init();
    }

    public void init() {
        BrowserServiceImpl.INSTANCE.a().c().a(this);
    }

    @Override // android.webkit.WebView
    public void setNetworkAvailable(boolean z) {
        try {
            super.setNetworkAvailable(z);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        try {
            String filterUrl = filterUrl(str);
            super.loadUrl(filterUrl, requestHeader(filterUrl, map2));
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void loadUrl(String str) {
        try {
            String filterUrl = filterUrl(str);
            super.loadUrl(filterUrl, requestHeader(filterUrl, null));
            HybridJsbTools.b(filterUrl);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void postUrl(String str, byte[] bArr) {
        try {
            super.postUrl(filterUrl(str), bArr);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void loadData(String str, String str2, String str3) {
        try {
            super.loadData(str, str2, str3);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        try {
            super.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void stopLoading() {
        try {
            super.stopLoading();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void reload() {
        try {
            super.reload();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoBack() {
        try {
            return super.canGoBack();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public void goBack() {
        try {
            super.goBack();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoForward() {
        try {
            return super.canGoForward();
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public void goForward() {
        try {
            super.goForward();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public boolean canGoBackOrForward(int i) {
        try {
            return super.canGoBackOrForward(i);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // android.webkit.WebView
    public void goBackOrForward(int i) {
        try {
            super.goBackOrForward(i);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public String getUrl() {
        try {
            return super.getUrl();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.webkit.WebView
    public String getOriginalUrl() {
        try {
            return super.getOriginalUrl();
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // android.webkit.WebView
    public int getProgress() {
        try {
            return super.getProgress();
        } catch (Exception unused) {
            return 100;
        }
    }

    @Override // android.webkit.WebView
    public int getContentHeight() {
        try {
            return super.getContentHeight();
        } catch (Exception unused) {
            return 1;
        }
    }

    @Override // android.webkit.WebView
    public void clearCache(boolean z) {
        try {
            super.clearCache(z);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void clearFormData() {
        try {
            super.clearFormData();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void clearHistory() {
        try {
            super.clearHistory();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        try {
            super.setWebViewClient(webViewClient);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void setDownloadListener(DownloadListener downloadListener) {
        try {
            super.setDownloadListener((DownloadListener) ZeusTransformUtils.wrapperContextForParams(downloadListener, DownloadListener.class, "com.byted.broadcast.lite"));
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        try {
            super.setWebChromeClient(webChromeClient);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void setBackgroundColor(int i) {
        try {
            super.setBackgroundColor(i);
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        try {
            super.computeScroll();
        } catch (Exception unused) {
        }
    }

    @Override // android.webkit.WebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        try {
            super.evaluateJavascript(str, (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite"));
            HybridJsbTools.b(str);
        } catch (Exception unused) {
        }
    }

    private boolean isDouyinBoe() {
        return ((IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite")).isBoe();
    }

    private String filterUrl(String str) {
        Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
        boolean z = true;
        try {
            z = true ^ TextUtils.equals(Uri.parse(str).getQueryParameter("keep_origin_url"), "1");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (context != null && com.bytedance.android.livesdk.utils.d.a(str) && z) {
            str = com.bytedance.android.livesdk.utils.d.a(context, str);
        }
        if (((Boolean) ZeusTransformUtils.preCheckCast(LiveHybridSettingKeys.ENABLE_BOE_URL_REPLACE.getValue(), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && isReplaceUrlToBoe().booleanValue()) {
            str = tryReplaceUrlToBoe(str);
        }
        syncCookie(str);
        return str;
    }

    public String getConfigFromAssets(Context context, String str) {
        InputStream inputStream = null;
        try {
            inputStream = ((Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite")).getAssets().open(str);
            byte[] bArr = new byte[inputStream.available()];
            inputStream.read(bArr);
            String str2 = new String(bArr, "UTF-8");
            if (inputStream == null) {
                return str2;
            }
            try {
                inputStream.close();
                return str2;
            } catch (IOException e) {
                e.printStackTrace();
                return str2;
            }
        } catch (Throwable unused) {
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e2) {
                    e2.printStackTrace();
                }
            }
            return "";
        }
    }

    private Boolean isReplaceUrlToBoe() {
        Boolean bool = false;
        try {
            if (com.bytedance.android.livesdk.utils.k.a() && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getAssets() != null && ((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getAssets().list("") != null && (isDouyinBoe() || Arrays.asList(((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite")).getAssets().list("")).contains("ttnet_config.json"))) {
                String configFromAssets = getConfigFromAssets((Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite"), "ttnet_config.json");
                if (!TextUtils.isEmpty(configFromAssets)) {
                    try {
                        try {
                            if (new JSONObject(configFromAssets).optBoolean("boe_proxy_enabled", false)) {
                                bool = true;
                            }
                        } catch (Throwable th) {
                            com.bytedance.android.live.core.b.a.b(TAG, th);
                        }
                    } catch (JSONException e) {
                        com.bytedance.android.live.core.b.a.b(TAG, e);
                    }
                } else if (isDouyinBoe()) {
                    bool = true;
                }
            }
        } catch (Exception e2) {
            com.bytedance.android.live.core.b.a.b(TAG, e2);
        }
        return bool;
    }

    private String tryReplaceUrlToBoe(String str) {
        if (str == null) {
            return str;
        }
        try {
            URI create = URI.create(str);
            String host = create.getHost();
            String scheme = create.getScheme();
            if ("https".equals(scheme)) {
                scheme = "http";
            }
            String[] strArr = (String[]) LiveConfigSettingKeys.LIVE_WEBVIEW_DEBUG_BOE_ALLOW_LIST.getValue();
            int length = strArr.length;
            boolean z = false;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = true;
                    break;
                }
                if (host.endsWith(strArr[i])) {
                    break;
                }
                i++;
            }
            if (!host.endsWith(CJPayConstant.BOE_SUFFIX) && z) {
                host = host + CJPayConstant.BOE_SUFFIX;
            }
            if (!StringUtils.isEmpty(host)) {
                return URIUtils.createURI(scheme, host, create.getPort(), create.getRawPath(), create.getRawQuery(), create.getRawFragment()).toString();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return str;
    }

    private void syncCookie(String str) {
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        List shareCookie = ((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).getShareCookie(str);
        Logger.d("Cookie_Share", "url:" + str);
        Uri parse = Uri.parse(str);
        String host = parse != null ? parse.getHost() : "";
        if (shareCookie == null || host == null) {
            return;
        }
        for (int i = 0; i < shareCookie.size(); i++) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(shareCookie.get(i), String.class, "com.byted.broadcast.lite");
            for (String str3 : str2.split(";")) {
                String replace = str3.replace(" ", "");
                cookieManager.setCookie(host, replace);
                Logger.d("Cookie_Share", "set cookie:" + replace);
            }
            Logger.d("Cookie_Share", "cookies:" + str2);
        }
    }

    private Map<String, String> requestHeader(String str, Map<String, String> map) {
        Map<String, String> map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map<String, String> headerMap = isInSafeHostList(str) ? ((IHostWebView) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostWebView.class), IHostWebView.class, "com.byted.broadcast.lite")).getHeaderMap(str) : null;
        if (headerMap == null || headerMap.isEmpty()) {
            return map2;
        }
        if (map2 == null || map2.isEmpty()) {
            return headerMap;
        }
        HashMap hashMap = new HashMap(map2);
        Iterator<Map.Entry<String, String>> it = headerMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            hashMap.put(entry.getKey(), entry.getValue());
        }
        return hashMap;
    }

    @Override // android.webkit.WebView, android.view.View
    public void setOverScrollMode(int i) {
        try {
            super.setOverScrollMode(i);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isInSafeHostList(String str) {
        String host = Uri.parse(str).getHost();
        if (TextUtils.isEmpty(host)) {
            return false;
        }
        Iterator<String> it = this.jsBridgeService.a().iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            if (host != null) {
                if (host.equals(str2)) {
                    return true;
                }
                if (host.endsWith("." + str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String getSafeUrl() {
        return this.pageStartUrl;
    }

    public void setPageStartUrl(String str) {
        this.pageStartUrl = str;
    }
}
