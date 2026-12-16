package com.bytedance.android.annie.card.web.base;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.android.ttcjpaysdk.base.CJPayConstant;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.base.HybridDomainUtils;
import com.bytedance.android.annie.config.CommonParamsProvider;
import com.bytedance.android.annie.service.params.AnnieParamsService;
import com.bytedance.android.annie.service.params.UrlParamsProvider;
import com.bytedance.android.annie.service.setting.a;
import com.bytedance.android.annie.service.setting.d;
import com.bytedance.common.util.JellyBeanMR1V17Compat;
import com.bytedance.frameworks.baselib.network.http.util.URIUtils;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.net.URI;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.e.n;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

/* compiled from: WebViewUtil.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J4\u0010\u0003\u001a\u00020\u00042\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0003J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0007H\u0002J\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J,\u0010\u0015\u001a\u00020\u00042\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00072\u0010\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\r\u001a\u00020\u0007H\u0007J\u0012\u0010\u001c\u001a\u00020\u001b2\b\u0010\r\u001a\u0004\u0018\u00010\u0007H\u0007J\u001a\u0010\u001d\u001a\u00020\u001b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001f\u001a\u00020\u0007H\u0002J8\u0010 \u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u00142\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\"2\b\u0010#\u001a\u0004\u0018\u00010\u0007H\u0007¨\u0006$"}, d2 = {"Lcom/bytedance/android/annie/card/web/base/WebViewUtil;", "", "()V", "addKeySafe", "", "map", "", "", "nowQuery", "", "builder", "Landroid/net/Uri$Builder;", "appendQuery", "url", "deleteBoeResourceSuffix", "originUrl", "getWebViewDefaultUserAgent", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "insertJavaScript", "webview", "cmd", "callback", "Landroid/webkit/ValueCallback;", "isHttpUrl", "", "isSafeDomain", "isSubDomain", "host", "safeHost", "loadUrl", "headers", "", "referer", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.card.web.a.g, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class WebViewUtil {

    /* renamed from: a, reason: collision with root package name */
    public static final WebViewUtil f1388a = new WebViewUtil();

    private WebViewUtil() {
    }

    @JvmStatic
    public static final String a(Context context, WebView webView) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(webView, "webView");
        WebSettings settings = webView.getSettings();
        l.b(settings, "webView.settings");
        String userAgentString = settings.getUserAgentString();
        if (!TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(userAgentString, CharSequence.class, "com.byted.broadcast.lite"))) {
            l.b(userAgentString, "defaultUA");
            return userAgentString;
        }
        String webViewDefaultUserAgent = JellyBeanMR1V17Compat.getWebViewDefaultUserAgent(context2);
        return webViewDefaultUserAgent != null ? webViewDefaultUserAgent : "";
    }

    @JvmStatic
    public static final boolean a(String str) {
        l.d(str, "url");
        if (TextUtils.isEmpty((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"))) {
            return false;
        }
        return n.b(str, "http://", false, 2, (Object) null) || n.b(str, "https://", false, 2, (Object) null);
    }

    @JvmStatic
    public static final void a(WebView webView, String str, ValueCallback<String> valueCallback) {
        ValueCallback<String> valueCallback2 = (ValueCallback) ZeusTransformUtils.wrapperContextForParams(valueCallback, ValueCallback.class, "com.byted.broadcast.lite");
        l.d(str, "cmd");
        if (Build.VERSION.SDK_INT >= 19) {
            if (webView != null) {
                webView.evaluateJavascript("ttwebview:/*" + str + "*/;", valueCallback2);
                return;
            }
            return;
        }
        if (webView != null) {
            webView.loadUrl("ttwebview:/*" + str + "*/;");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void a(java.lang.String r6, android.webkit.WebView r7, java.util.Map<java.lang.String, java.lang.String> r8, java.lang.String r9) {
        /*
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            java.util.Map r8 = (java.util.Map) r8
            java.lang.String r0 = "url"
            kotlin.jvm.internal.l.d(r6, r0)
            java.lang.String r0 = "headers"
            kotlin.jvm.internal.l.d(r8, r0)
            if (r7 == 0) goto Lba
            java.lang.Class<java.lang.CharSequence> r0 = java.lang.CharSequence.class
            java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r6, r0, r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L27
            goto Lba
        L27:
            boolean r0 = a(r6)
            r2 = 1
            android.net.Uri r3 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = "keep_origin_url"
            java.lang.String r3 = r3.getQueryParameter(r4)     // Catch: java.lang.Exception -> L50
            java.lang.Class<java.lang.CharSequence> r4 = java.lang.CharSequence.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)     // Catch: java.lang.Exception -> L50
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3     // Catch: java.lang.Exception -> L50
            java.lang.String r4 = "1"
            java.lang.Class<java.lang.CharSequence> r5 = java.lang.CharSequence.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)     // Catch: java.lang.Exception -> L50
            java.lang.CharSequence r4 = (java.lang.CharSequence) r4     // Catch: java.lang.Exception -> L50
            boolean r3 = android.text.TextUtils.equals(r3, r4)     // Catch: java.lang.Exception -> L50
            if (r3 == 0) goto L50
            r3 = 0
            goto L51
        L50:
            r3 = 1
        L51:
            com.bytedance.android.annie.c r4 = com.bytedance.android.annie.AnnieEnv.f1249c
            com.bytedance.android.annie.b.a r4 = r4.a()
            boolean r4 = r4.getF978c()
            if (r4 == 0) goto L63
            com.bytedance.android.annie.card.web.a.g r4 = com.bytedance.android.annie.card.web.base.WebViewUtil.f1388a
            java.lang.String r6 = r4.d(r6)
        L63:
            android.content.Context r4 = r7.getContext()
            android.content.Context r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContext(r4, r1)
            java.lang.Class<android.content.Context> r5 = android.content.Context.class
            java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r4, r5, r1)
            android.content.Context r1 = (android.content.Context) r1
            if (r1 == 0) goto L86
            if (r3 == 0) goto L86
            if (r0 == 0) goto L86
            com.bytedance.ttnet.config.AppConfig r0 = com.bytedance.ttnet.config.AppConfig.getInstance(r1)
            java.lang.String r6 = r0.filterUrlOnUIThread(r6)
            java.lang.String r0 = "AppConfig.getInstance(it…rUrlOnUIThread(originUrl)"
            kotlin.jvm.internal.l.b(r6, r0)
        L86:
            if (r9 == 0) goto L89
            goto L8b
        L89:
            java.lang.String r9 = "https://nativeapp.toutiao.com"
        L8b:
            java.lang.String r0 = "Referer"
            r8.put(r0, r9)
            java.lang.String r6 = c(r6)
            boolean r9 = r8.isEmpty()
            r9 = r9 ^ r2
            if (r9 == 0) goto L9f
            r7.loadUrl(r6, r8)
            goto La2
        L9f:
            r7.loadUrl(r6)
        La2:
            com.bytedance.android.annie.service.b.a r7 = com.bytedance.android.annie.service.alog.ALogger.f1693a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "realUrl: "
            r8.append(r9)
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            java.lang.String r8 = "Annie_Common"
            r7.a(r8, r6)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.card.web.base.WebViewUtil.a(java.lang.String, android.webkit.WebView, java.util.Map, java.lang.String):void");
    }

    @JvmStatic
    public static final boolean b(String str) {
        if (PermissionUtil.f1373a.a()) {
            return true;
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (charSequence == null || n.a(charSequence)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        Iterator<String> it = HybridDomainUtils.f1354a.a().iterator();
        while (it.hasNext()) {
            String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
            WebViewUtil webViewUtil = f1388a;
            l.b(parse, "uri");
            if (webViewUtil.a(parse.getHost(), str2)) {
                return true;
            }
        }
        return false;
    }

    private final boolean a(String str, String str2) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite");
        if (!(charSequence == null || n.a(charSequence))) {
            CharSequence charSequence2 = (CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence2 == null || n.a(charSequence2)) && str.length() >= str2.length() && n.c(str, str2, false, 2, (Object) null)) {
                if (l.a(str2, str)) {
                    return true;
                }
                StringBuilder sb = new StringBuilder();
                sb.append('.');
                sb.append(str2);
                return n.c(str, sb.toString(), false, 2, (Object) null);
            }
        }
        return false;
    }

    @JvmStatic
    private static final String c(String str) {
        Map<String, String> a2;
        if (!b(str)) {
            return str;
        }
        Uri parse = Uri.parse(str);
        l.b(parse, "uri");
        Set<String> queryParameterNames = parse.getQueryParameterNames();
        Uri.Builder buildUpon = parse.buildUpon();
        CommonParamsProvider m = AnnieEnv.f1249c.a().getM();
        if (m == null || (a2 = m.a()) == null) {
            a2 = ak.a();
        }
        WebViewUtil webViewUtil = f1388a;
        l.b(queryParameterNames, "nowQuery");
        l.b(buildUpon, "uriBuilder");
        webViewUtil.a(a2, queryParameterNames, buildUpon);
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(AnnieParamsService.f1730a.a(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            f1388a.a(((UrlParamsProvider) ZeusTransformUtils.preCheckCast(it.next(), UrlParamsProvider.class, "com.byted.broadcast.lite")).a(str, IHybridComponent.b.H5), queryParameterNames, buildUpon);
        }
        String uri = buildUpon.build().toString();
        l.b(uri, "uriBuilder.build().toString()");
        return uri;
    }

    private final void a(Map<String, String> map, Set<String> set, Uri.Builder builder) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Set set2 = (Set) ZeusTransformUtils.wrapperContextForParams(set, Set.class, "com.byted.broadcast.lite");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(map2.entrySet(), Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(entry.getValue(), CharSequence.class, "com.byted.broadcast.lite");
            if (!(charSequence == null || n.a(charSequence)) && !set2.contains(entry.getKey())) {
                builder.appendQueryParameter((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
            }
        }
    }

    private final String d(String str) {
        URI create = URI.create(str);
        l.b(create, "originUri");
        String host = create.getHost();
        if (host == null) {
            return str;
        }
        if (!n.c(host, CJPayConstant.BOE_SUFFIX, false, 2, (Object) null)) {
            return str;
        }
        d<List<String>> dVar = a.g;
        l.b(dVar, "AnnieConfigSettingKeys.L…VIEW_DEBUG_BOE_ALLOW_LIST");
        List list = (List) ZeusTransformUtils.preCheckCast(dVar.a(), List.class, "com.byted.broadcast.lite");
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String str2 = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                if (host != null) {
                    l.b(str2, "safeHost");
                    if (n.b(host, str2, false, 2, (Object) null)) {
                        host = host != null ? n.a(host, CJPayConstant.BOE_SUFFIX, "", false, 4, (Object) null) : null;
                    }
                }
            }
        }
        String uri = URIUtils.createURI(create.getScheme(), host, create.getPort(), create.getRawPath(), create.getRawQuery(), create.getRawFragment()).toString();
        l.b(uri, "URIUtils.createURI(\n    …\n            ).toString()");
        return uri;
    }
}
