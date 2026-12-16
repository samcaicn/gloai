package com.bytedance.android.live.browser.jsbridge.newmethods;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.webkit.WebView;
import com.byted.broadcast.lite.R;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.browser.webview.monitor.ILiveWebViewMonitorHelperWrapper;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.wallet.IWalletService;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.w;

/* compiled from: FetchV2Method.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 .2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001.B\u0011\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0002J\u0012\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0014H\u0002J \u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0002H\u0002J(\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0002H\u0002J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0002H\u0002J\u0019\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00022\u0006\u0010 \u001a\u00020!H\u0094\u0002J\b\u0010\"\u001a\u00020\u001cH\u0014J*\u0010#\u001a\u00020\u001c2\b\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00032\u0006\u0010(\u001a\u00020)H\u0002J\u0014\u0010*\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001f\u001a\u00020\u0002H\u0002J\u0012\u0010+\u001a\b\u0012\u0004\u0012\u00020-0,*\u00020\u0002H\u0002R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006/"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV2Method;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/google/gson/JsonObject;", "", "webView", "Landroid/webkit/WebView;", "(Landroid/webkit/WebView;)V", "disposable", "Lio/reactivex/disposables/Disposable;", "mContext", "Landroid/content/Context;", "numToString", "", "getWebView", "()Landroid/webkit/WebView;", "appendFeExtraFlag", "jsonParam", "appendJsbFlag", "getResultJson", "httpResponse", "Lcom/bytedance/android/livesdkapi/model/HttpResponse;", "handleGet", "rawUrl", "headerMap", "requestParams", "handlePost", "postData", "handleStatusCodeInterception", "", "result", "invoke", "params", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "reportJsbError", "view", "Landroid/view/View;", "url", "method", "error", "", "addParameters", "toNameValuePairs", "", "Lcom/bytedance/android/live/base/model/NameValuePair;", "Companion", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.z, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FetchV2Method extends com.bytedance.ies.web.jsbridge2.e<JsonObject, String> {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final a f3058a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Context f3059b;

    /* renamed from: c, reason: collision with root package name */
    private Disposable f3060c;
    private boolean d;
    private final WebView e;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FetchV2Method() {
        /*
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV2Method.<init>():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonObject;", "it", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.z$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T, R> implements Function<T, R> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f3062b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JsonObject f3063c;
        final /* synthetic */ w.d d;
        final /* synthetic */ JsonObject e;

        b(String str, JsonObject jsonObject, w.d dVar, JsonObject jsonObject2) {
            this.f3062b = str;
            this.f3063c = jsonObject;
            this.d = dVar;
            this.e = jsonObject2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final JsonObject a(String str) {
            kotlin.jvm.internal.l.d(str, "it");
            a unused = FetchV2Method.f3058a;
            return kotlin.jvm.internal.l.a(str, "post") ? FetchV2Method.this.a(this.f3062b, this.f3063c, (JsonObject) ZeusTransformUtils.preCheckCast(this.d.a, JsonObject.class, "com.byted.broadcast.lite"), this.e) : FetchV2Method.this.a(this.f3062b, this.f3063c, (JsonObject) ZeusTransformUtils.preCheckCast(this.d.a, JsonObject.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "result", "Lcom/google/gson/JsonObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.z$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<JsonObject> {
        c() {
        }

        public /* synthetic */ void accept(Object obj) {
            a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JsonObject jsonObject) {
            String jsonObject2;
            FetchV2Method fetchV2Method = FetchV2Method.this;
            kotlin.jvm.internal.l.b(jsonObject, "result");
            fetchV2Method.c(jsonObject);
            FetchV2Method fetchV2Method2 = FetchV2Method.this;
            if (fetchV2Method2.d) {
                jsonObject2 = com.bytedance.android.live.browser.aa.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite"));
            } else {
                jsonObject2 = jsonObject.toString();
                kotlin.jvm.internal.l.b(jsonObject2, "it.toString()");
            }
            fetchV2Method2.finishWithResult(jsonObject2);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.z$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f3066b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f3067c;
        final /* synthetic */ String d;

        d(com.bytedance.ies.web.jsbridge2.g gVar, String str, String str2) {
            this.f3066b = gVar;
            this.f3067c = str;
            this.d = str2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            FetchV2Method.this.finishWithFailure(th);
            FetchV2Method fetchV2Method = FetchV2Method.this;
            View b2 = this.f3066b.b();
            String str = this.f3067c;
            String str2 = this.d;
            kotlin.jvm.internal.l.b(th, "it");
            fetchV2Method.a(b2, str, str2, th);
        }
    }

    public FetchV2Method(WebView webView) {
        this.e = webView;
    }

    public /* synthetic */ FetchV2Method(WebView webView, int i, kotlin.jvm.internal.g gVar) {
        this((i & 1) != 0 ? (WebView) ZeusTransformUtils.preCheckCast((Object) null, WebView.class, "com.byted.broadcast.lite") : webView);
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x005c, code lost:
    
        if (r4 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.google.gson.JsonObject r12, com.bytedance.ies.web.jsbridge2.g r13) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.FetchV2Method.a(com.google.gson.JsonObject, com.bytedance.ies.web.jsbridge2.g):void");
    }

    public void onTerminate() {
        Disposable disposable = this.f3060c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject a(String str, JsonObject jsonObject, JsonObject jsonObject2, JsonObject jsonObject3) {
        byte[] byteArray;
        String str2;
        String str3;
        JsonElement jsonElement = jsonObject.get("Content-Type");
        if (kotlin.jvm.internal.l.a(jsonElement != null ? jsonElement.getAsString() : null, "application/json")) {
            String jsonObject4 = jsonObject3.toString();
            kotlin.jvm.internal.l.b(jsonObject4, "postData.toString()");
            Charset charset = kotlin.e.d.b;
            Objects.requireNonNull(jsonObject4, "null cannot be cast to non-null type java.lang.String");
            byteArray = jsonObject4.getBytes(charset);
            kotlin.jvm.internal.l.c(byteArray, "(this as java.lang.String).getBytes(charset)");
            str2 = "application/json; charset=UTF-8";
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Set entrySet = jsonObject3.entrySet();
            kotlin.jvm.internal.l.b(entrySet, "postData.entrySet()");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String encode = URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), "UTF-8");
                JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
                if (jsonElement2 == null || (str3 = jsonElement2.getAsString()) == null) {
                    str3 = "";
                }
                String encode2 = URLEncoder.encode(str3, "UTF-8");
                kotlin.jvm.internal.l.b(encode, "name");
                Charset forName = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName, "Charset.forName(\"UTF-8\")");
                Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = encode.getBytes(forName);
                kotlin.jvm.internal.l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                kotlin.jvm.internal.l.b(encode2, "value");
                Charset forName2 = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName2, "Charset.forName(\"UTF-8\")");
                Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes2 = encode2.getBytes(forName2);
                kotlin.jvm.internal.l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
            }
            byteArray = byteArrayOutputStream.toByteArray();
            kotlin.jvm.internal.l.b(byteArray, "ByteArrayOutputStream()\n…          }.toByteArray()");
            str2 = "application/x-www-form-urlencoded; charset=UTF-8";
        }
        HttpResponse httpResponse = (HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).post(com.bytedance.android.live.browser.jsbridge.b.a(a(str, jsonObject2)), d(jsonObject), str2, byteArray).execute(), HttpResponse.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(httpResponse, "it");
        return a(httpResponse);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject a(String str, JsonObject jsonObject, JsonObject jsonObject2) {
        HttpResponse httpResponse = (HttpResponse) ZeusTransformUtils.preCheckCast(((INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite")).get(com.bytedance.android.live.browser.jsbridge.b.a(a(str, jsonObject2)), d(jsonObject)).execute(), HttpResponse.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(httpResponse, "it");
        return a(httpResponse);
    }

    private final JsonObject a(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject != null ? jsonObject : new JsonObject();
        if (jsonObject != null) {
            jsonObject.addProperty("live_request_from_jsb", (Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
        }
        return jsonObject2;
    }

    private final JsonObject b(JsonObject jsonObject) {
        Map fEParamExtra;
        Set entrySet;
        String str;
        if (jsonObject == null) {
            jsonObject = new JsonObject();
        }
        IHostContext iHostContext = (IHostContext) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IHostContext.class), IHostContext.class, "com.byted.broadcast.lite");
        if (iHostContext != null && (fEParamExtra = iHostContext.getFEParamExtra()) != null && (entrySet = fEParamExtra.entrySet()) != null) {
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    if ((((CharSequence) ZeusTransformUtils.preCheckCast(str2, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) && (str = (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")) != null) {
                        if (((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")).length() > 0) {
                            jsonObject.addProperty((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite"));
                        }
                    }
                }
            }
        }
        return jsonObject;
    }

    private final JsonObject a(HttpResponse httpResponse) {
        JsonObject jsonObject = new JsonObject();
        JsonParser parser = GsonHelper.parser();
        byte[] body = httpResponse.getBody();
        kotlin.jvm.internal.l.b(body, "httpResponse.body");
        JsonElement parse = parser.parse(new String(body, kotlin.e.d.b));
        kotlin.jvm.internal.l.b(parse, "GsonHelper.parser().pars…tring(httpResponse.body))");
        jsonObject.add("raw", (JsonElement) ZeusTransformUtils.preCheckCast(parse.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject2 = new JsonObject();
        String header = httpResponse.header("x-tt-logid");
        if (header == null) {
            header = "";
        }
        jsonObject2.addProperty("x-tt-logid", header);
        jsonObject.add("header", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        return jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(JsonObject jsonObject) {
        JsonObject asJsonObject;
        JsonElement jsonElement;
        Activity activity;
        JsonElement jsonElement2 = jsonObject.get("raw");
        if (jsonElement2 == null || (asJsonObject = jsonElement2.getAsJsonObject()) == null || (jsonElement = asJsonObject.get("status_code")) == null) {
            return;
        }
        int asInt = jsonElement.getAsInt();
        RequestError requestError = new RequestError();
        IWalletService iWalletService = (IWalletService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IWalletService.class), IWalletService.class, "com.byted.broadcast.lite");
        if (iWalletService != null) {
            iWalletService.minorIntercept((Activity) null, asInt, "live_detail", requestError, (IWalletService.b) null);
        }
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(requestError.alert, CharSequence.class, "com.byted.broadcast.lite");
        if (!(!(charSequence == null || charSequence.length() == 0))) {
            requestError = null;
        }
        if (requestError == null || (activity = (Activity) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(com.bytedance.android.live.core.utils.i.a(this.f3059b), "com.byted.broadcast.lite"), Activity.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        com.bytedance.android.live.core.utils.o.a((Context) ZeusTransformUtils.preCheckCast(activity, Context.class, "com.byted.broadcast.lite"), requestError.alert, com.bytedance.android.live.core.utils.an.a(ZeusTransformUtils.mapRes(R.string.ttlive_core_i_have_known, "string", "ttlive_core_i_have_known")));
    }

    private final String a(String str, JsonObject jsonObject) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        Set entrySet = jsonObject.entrySet();
        kotlin.jvm.internal.l.b(entrySet, "params.entrySet()");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            String str3 = null;
            try {
                JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
                if (jsonElement != null) {
                    str3 = jsonElement.getAsString();
                }
            } catch (UnsupportedOperationException unused) {
                JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
                if (jsonElement2 != null) {
                    str3 = jsonElement2.toString();
                }
            }
            if (str3 == null) {
                str3 = "";
            }
            buildUpon.appendQueryParameter(str2, str3);
        }
        String builder = buildUpon.toString();
        kotlin.jvm.internal.l.b(builder, "Uri.parse(this).buildUpo…             }.toString()");
        return builder;
    }

    private final List<com.bytedance.android.live.base.model.e> d(JsonObject jsonObject) {
        String str;
        List<com.bytedance.android.live.base.model.e> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Set entrySet = jsonObject.entrySet();
        kotlin.jvm.internal.l.b(entrySet, "entrySet()");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            String str2 = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
            JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
            if (jsonElement == null || (str = jsonElement.getAsString()) == null) {
                str = "";
            }
            list.add(new com.bytedance.android.live.base.model.e(str2, str));
        }
        return list;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(View view, String str, String str2, Throwable th) {
        ILiveWebViewMonitorHelperWrapper webViewMonitorHelper;
        com.bytedance.android.live.base.model.e.a aVar = (com.bytedance.android.live.base.model.e.a) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(th, com.bytedance.android.live.base.model.e.a.class) ? null : th, com.bytedance.android.live.base.model.e.a.class, "com.byted.broadcast.lite");
        int i = aVar != null ? aVar.f2184a : -1;
        if (view == null) {
            return;
        }
        if (ZeusTransformUtils.instanceOf(view, WebView.class)) {
            IBrowserService iBrowserService = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
            if (iBrowserService == null || (webViewMonitorHelper = iBrowserService.webViewMonitorHelper()) == null) {
                return;
            }
            webViewMonitorHelper.a((WebView) ZeusTransformUtils.preCheckCast(view, WebView.class, "com.byted.broadcast.lite"), str, str2, i, th.getMessage());
            return;
        }
        IBrowserService iBrowserService2 = (IBrowserService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(IBrowserService.class), IBrowserService.class, "com.byted.broadcast.lite");
        if (iBrowserService2 != null) {
            iBrowserService2.reportLynxFetchJsbError(view, str, str2, i, th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/newmethods/FetchV2Method$Companion;", "", "()V", "HTTP_CODE_UNKNOWN", "", "METHOD_GET", "", "METHOD_POST", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.newmethods.z$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
