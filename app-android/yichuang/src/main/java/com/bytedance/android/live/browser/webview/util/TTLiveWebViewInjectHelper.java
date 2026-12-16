package com.bytedance.android.live.browser.webview.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.android.live.m.e;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.e.d;
import kotlin.e.n;
import kotlin.jvm.internal.l;

/* compiled from: TTLiveWebViewInjectHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\tH\u0007J\u0012\u0010\u0014\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0002J\u001a\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0018\u001a\u0004\u0018\u00010\u0004H\u0002J\u0010\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0004H\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u0015\u001a\u00020\u0016J\u0010\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J \u0010\u001f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\tX\u0086T¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/bytedance/android/live/browser/webview/util/TTLiveWebViewInjectHelper;", "", "()V", "ANONYMOUS_PRE", "", "ANONYMOUS_SUFFIX", "JSBRIDGE_PRE", "JSBRIDGE_SUFFIX", "URL_TYPE_ASSET", "", "URL_TYPE_LOCAL_FILE", "URL_TYPE_NETWORK", "lastInjectTag", "webViewConfig", "Ljava/util/HashMap;", "buildJs", "context", "Landroid/content/Context;", "jsPath", "type", "createWebViewKey", "view", "Landroid/webkit/WebView;", "getWebViewTag", "pre", "handleJsString", "jsStr", "injectJsScript", "", "readFromUrl", "url", "readLocalFile", "path", "isAsset", "", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.webview.e.b, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class TTLiveWebViewInjectHelper {

    /* renamed from: a, reason: collision with root package name */
    public static final TTLiveWebViewInjectHelper f3229a = new TTLiveWebViewInjectHelper();

    /* renamed from: b, reason: collision with root package name */
    private static final HashMap<String, String> f3230b = new HashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private static String f3231c;

    /* compiled from: TTLiveWebViewInjectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "t", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.e.b$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f3235a = new c();

        c() {
        }

        public final void a(Throwable th) {
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private TTLiveWebViewInjectHelper() {
    }

    public final void a(WebView webView) {
        l.d(webView, "view");
        String url = webView.getUrl();
        if (TextUtils.equals((CharSequence) ZeusTransformUtils.preCheckCast(url, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("about:blank", CharSequence.class, "com.byted.broadcast.lite")) || l.a(a(webView, url), f3231c)) {
            return;
        }
        f3231c = a(webView, url);
        try {
            if (Build.VERSION.SDK_INT >= 19) {
                Observable.create((ObservableOnSubscribe) ZeusTransformUtils.preCheckCast(new a(webView, "https://fex.bytedance.net/ies/webcast/vconsole.min.js"), ObservableOnSubscribe.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(webView), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(c.f3235a, Consumer.class, "com.byted.broadcast.lite"));
            }
        } catch (Exception unused) {
        }
    }

    /* compiled from: TTLiveWebViewInjectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "emitter", "Lio/reactivex/ObservableEmitter;", "", "subscribe"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.e.b$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class a<T> implements ObservableOnSubscribe<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f3232a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3233b;

        a(WebView webView, String str) {
            this.f3232a = webView;
            this.f3233b = str;
        }

        public final void subscribe(ObservableEmitter<Object> observableEmitter) {
            ObservableEmitter observableEmitter2 = (ObservableEmitter) ZeusTransformUtils.wrapperContextForParams(observableEmitter, ObservableEmitter.class, "com.byted.broadcast.lite");
            l.d(observableEmitter2, "emitter");
            TTLiveWebViewInjectHelper tTLiveWebViewInjectHelper = TTLiveWebViewInjectHelper.f3229a;
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f3232a.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            l.b(context, "view.context");
            observableEmitter2.onNext(tTLiveWebViewInjectHelper.a(context, this.f3233b, 2));
        }
    }

    /* compiled from: TTLiveWebViewInjectHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "s", "", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.webview.e.b$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<T> implements Consumer<Object> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ WebView f3234a;

        b(WebView webView) {
            this.f3234a = webView;
        }

        public final void accept(Object obj) {
            if (ZeusTransformUtils.instanceOf(obj, String.class)) {
                this.f3234a.evaluateJavascript((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"), null);
            }
        }
    }

    private final String a(WebView webView, String str) {
        return l.a(str, b(webView));
    }

    private final String b(WebView webView) {
        if (webView == null) {
            return "";
        }
        return String.valueOf(webView.hashCode()) + "";
    }

    public final String a(Context context, String str, int i) {
        String a2;
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        l.d(context2, "context");
        l.d(str, "jsPath");
        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() == 0) {
            a2 = "";
        } else if (i == 2) {
            a2 = b(str);
        } else {
            a2 = a(context2, str, i == 0);
        }
        return " javascript:(  function(){ " + a(a2) + " }  )() ";
    }

    private final String a(String str) {
        if (!n.b(str, "/*", false, 2, (Object) null)) {
            return str;
        }
        int a2 = n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "*/", 0, false, 6, (Object) null);
        if (a2 > 0 && a2 < str.length()) {
            Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
            String substring = str.substring(a2 + 2);
            l.c(substring, "(this as java.lang.String).substring(startIndex)");
            Objects.requireNonNull(substring, "null cannot be cast to non-null type kotlin.CharSequence");
            str = n.b((CharSequence) ZeusTransformUtils.preCheckCast(substring, CharSequence.class, "com.byted.broadcast.lite")).toString();
        }
        if (!n.b(str, "\n", false, 2, (Object) null)) {
            return str;
        }
        Objects.requireNonNull(str, "null cannot be cast to non-null type java.lang.String");
        String substring2 = str.substring(1);
        l.c(substring2, "(this as java.lang.String).substring(startIndex)");
        return substring2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r2 != null) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String a(android.content.Context r5, java.lang.String r6, boolean r7) {
        /*
            r4 = this;
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            android.content.Context r5 = (android.content.Context) r5
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]
            java.lang.Class<java.io.InputStream> r2 = java.io.InputStream.class
            r3 = 0
            java.lang.Object r2 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r2, r1)
            java.io.InputStream r2 = (java.io.InputStream) r2
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            if (r7 == 0) goto L28
            android.content.res.AssetManager r5 = r5.getAssets()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            java.io.InputStream r5 = r5.open(r6)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
        L26:
            r2 = r5
            goto L36
        L28:
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            java.lang.Class<java.io.InputStream> r6 = java.io.InputStream.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r5, r6, r1)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            java.io.InputStream r5 = (java.io.InputStream) r5     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            goto L26
        L36:
            kotlin.jvm.internal.w$b r5 = new kotlin.jvm.internal.w$b     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            r5.<init>()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
        L3b:
            if (r2 != 0) goto L40
            kotlin.jvm.internal.l.a()     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
        L40:
            int r6 = r2.read(r0)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            r5.a = r6     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            r7 = -1
            if (r6 == r7) goto L50
            r6 = 0
            int r7 = r5.a     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            r3.write(r0, r6, r7)     // Catch: java.lang.Throwable -> L54 java.io.IOException -> L5b
            goto L3b
        L50:
            r2.close()     // Catch: java.io.IOException -> L5e
            goto L5e
        L54:
            r5 = move-exception
            if (r2 == 0) goto L5a
            r2.close()     // Catch: java.io.IOException -> L5a
        L5a:
            throw r5
        L5b:
            if (r2 == 0) goto L5e
            goto L50
        L5e:
            java.lang.String r5 = r3.toString()
            java.lang.String r6 = "bos.toString()"
            kotlin.jvm.internal.l.b(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.webview.util.TTLiveWebViewInjectHelper.a(android.content.Context, java.lang.String, boolean):java.lang.String");
    }

    private final String b(String str) {
        HttpResponse httpResponse = (HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).get(str, (List) null).execute(), HttpResponse.class, "com.byted.broadcast.lite");
        l.b(httpResponse, "httpResponse");
        byte[] body = httpResponse.getBody();
        l.b(body, "httpResponse.body");
        return new String(body, d.b);
    }
}
