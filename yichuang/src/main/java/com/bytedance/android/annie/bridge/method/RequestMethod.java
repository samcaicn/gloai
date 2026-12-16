package com.bytedance.android.annie.bridge.method;

import android.net.Uri;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.bridge.method.RequestResponse;
import com.bytedance.android.annie.bridge.method.abs.AbsRequestMethod;
import com.bytedance.android.annie.bridge.method.abs.RequestParamModel;
import com.bytedance.android.annie.bridge.method.abs.RequestResultModel;
import com.bytedance.android.annie.service.network.AnnieNetworkError;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.o;

/* compiled from: RequestMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0004\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00182\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001\u0018B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0019\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0010H\u0094\u0002J\b\u0010\u0011\u001a\u00020\fH\u0014J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0002H\u0002J\u0012\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\nH\u0002J\u0016\u0010\u0016\u001a\u00020\n*\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\u0017H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/AbsRequestMethod;", "Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "()V", "request", "Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestResult;", "checkContentType", "", "contentType", "", "checkParams", "", "params", "invoke", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "preInvoke", "tryGetErrorCodeFromMessage", "", NotificationCompat.CATEGORY_MESSAGE, "addParams", "Lcom/google/gson/JsonObject;", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.v, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RequestMethod extends AbsRequestMethod<RequestParamModel, RequestResultModel> {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1215a = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final List<String> f1216c = kotlin.collections.s.b(new String[]{"get", "post"});
    private static final List<String> d = kotlin.collections.s.b(new String[]{"json", "text"});
    private static final List<String> e = kotlin.collections.s.b(new String[]{"application/x-www-form-urlencoded", "application/json"});

    /* renamed from: b, reason: collision with root package name */
    private RequestResponse.d f1217b;

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((RequestParamModel) ZeusTransformUtils.preCheckCast(obj, RequestParamModel.class, "com.byted.broadcast.lite"), gVar);
    }

    public void a(RequestParamModel requestParamModel, com.bytedance.ies.web.jsbridge2.g gVar) {
        Object f;
        kotlin.jvm.internal.l.d(requestParamModel, "params");
        kotlin.jvm.internal.l.d(gVar, "context");
        a(requestParamModel);
        try {
            o.a aVar = kotlin.o.a;
            b(requestParamModel);
            f = kotlin.o.f(kotlin.ab.a);
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            f = kotlin.o.f(kotlin.p.a(th));
        }
        Throwable c2 = kotlin.o.c(f);
        if (c2 != null) {
            RequestResultModel requestResultModel = new RequestResultModel();
            requestResultModel.a(RequestResultModel.a.InvalidParam);
            requestResultModel.a(c2.getMessage());
            finishWithResult(requestResultModel);
            return;
        }
        b bVar = new b();
        if (kotlin.jvm.internal.l.a(requestParamModel.getG(), true)) {
            RequestResultModel requestResultModel2 = new RequestResultModel();
            requestResultModel2.a("prefetch not impl");
            requestResultModel2.a(RequestResultModel.a.InvalidParam);
            finishWithResult(requestResultModel2);
            return;
        }
        String f1103a = requestParamModel.getF1103a();
        if (f1103a == null) {
            kotlin.jvm.internal.l.a();
        }
        requestParamModel.a(a(f1103a, requestParamModel.getF()));
        RequestResponse.b bVar2 = new RequestResponse.b(requestParamModel, (RequestResponse.c) ZeusTransformUtils.preCheckCast(bVar, RequestResponse.c.class, "com.byted.broadcast.lite"), gVar);
        bVar2.b();
        this.f1217b = (RequestResponse.d) ZeusTransformUtils.preCheckCast(bVar2, RequestResponse.d.class, "com.byted.broadcast.lite");
    }

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t"}, d2 = {"com/bytedance/android/annie/bridge/method/RequestMethod$invoke$callback$1", "Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestCallback;", "onFail", "", "throwable", "", "onSuccess", "response", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.v$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b implements RequestResponse.c {
        b() {
        }

        @Override // com.bytedance.android.annie.bridge.method.RequestResponse.c
        public void a(RequestResultModel requestResultModel) {
            kotlin.jvm.internal.l.d(requestResultModel, "response");
            RequestMethod.this.finishWithResult(requestResultModel);
        }

        @Override // com.bytedance.android.annie.bridge.method.RequestResponse.c
        public void a(Throwable th) {
            kotlin.jvm.internal.l.d(th, "throwable");
            RequestMethod requestMethod = RequestMethod.this;
            RequestResultModel requestResultModel = new RequestResultModel();
            requestResultModel.a(RequestResultModel.a.Failed);
            requestResultModel.a(RequestMethod.this.b(th.getMessage()));
            AnnieNetworkError annieNetworkError = (AnnieNetworkError) ZeusTransformUtils.preCheckCast(!ZeusTransformUtils.instanceOf(th, AnnieNetworkError.class) ? null : th, AnnieNetworkError.class, "com.byted.broadcast.lite");
            requestResultModel.b((Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(annieNetworkError != null ? annieNetworkError.getF1831a() : 0), Number.class, "com.byted.broadcast.lite"));
            requestResultModel.a(th.getMessage());
            requestMethod.finishWithResult(requestResultModel);
        }
    }

    private final String a(String str, JsonObject jsonObject) {
        if (jsonObject == null) {
            return str;
        }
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
        kotlin.jvm.internal.l.b(builder, "Uri.parse(this).buildUpo…\n            }.toString()");
        return builder;
    }

    @Override // com.bytedance.android.annie.bridge.method.abs.AbsRequestMethod
    public void onTerminate() {
        RequestResponse.d dVar = this.f1217b;
        if (dVar != null) {
            dVar.a();
        }
        this.f1217b = (RequestResponse.d) ZeusTransformUtils.preCheckCast((Object) null, RequestResponse.d.class, "com.byted.broadcast.lite");
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x001d, code lost:
    
        if (r0 != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void a(com.bytedance.android.annie.bridge.method.abs.RequestParamModel r4) {
        /*
            r3 = this;
            java.lang.String r0 = r4.getF1104b()
            if (r0 == 0) goto L20
            java.util.Locale r1 = java.util.Locale.getDefault()
            java.lang.String r2 = "Locale.getDefault()"
            kotlin.jvm.internal.l.b(r1, r2)
            java.lang.String r2 = "null cannot be cast to non-null type java.lang.String"
            java.util.Objects.requireNonNull(r0, r2)
            java.lang.String r0 = r0.toLowerCase(r1)
            java.lang.String r1 = "(this as java.lang.String).toLowerCase(locale)"
            kotlin.jvm.internal.l.c(r0, r1)
            if (r0 == 0) goto L20
            goto L22
        L20:
            java.lang.String r0 = "get"
        L22:
            r4.b(r0)
            java.lang.Boolean r0 = r4.getH()
            if (r0 == 0) goto L30
            boolean r0 = r0.booleanValue()
            goto L31
        L30:
            r0 = 1
        L31:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            r4.a(r0)
            java.lang.String r0 = r4.getE()
            if (r0 == 0) goto L3f
            goto L41
        L3f:
            java.lang.String r0 = "json"
        L41:
            r4.c(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.RequestMethod.a(com.bytedance.android.annie.bridge.method.abs.y):void");
    }

    private final void b(RequestParamModel requestParamModel) {
        CharSequence charSequence = (CharSequence) ZeusTransformUtils.preCheckCast(requestParamModel.getF1103a(), CharSequence.class, "com.byted.broadcast.lite");
        if (!(!(charSequence == null || kotlin.e.n.a(charSequence)))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(" invalid url ".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        List<String> list = f1216c;
        String f1104b = requestParamModel.getF1104b();
        if (f1104b == null) {
            kotlin.jvm.internal.l.a();
        }
        if (!list.contains(f1104b)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(" invalid method ".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        if (!a(f1215a.a(requestParamModel.getF1105c()))) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException(" invalid content-type ".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
        List<String> list2 = d;
        String e2 = requestParamModel.getE();
        if (e2 == null) {
            kotlin.jvm.internal.l.a();
        }
        if (!list2.contains(e2)) {
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("invalid response type".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    private final boolean a(String str) {
        Iterator<String> it = e.iterator();
        while (it.hasNext()) {
            if (kotlin.e.n.b(str, (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Number b(String str) {
        if (str == null) {
            return (Number) ZeusTransformUtils.preCheckCast(r1, Number.class, "com.byted.broadcast.lite");
        }
        try {
            o.a aVar = kotlin.o.a;
            int b2 = kotlin.e.n.b((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), "InternalErrorCode=", 0, false, 6, (Object) null);
            String substring = str.substring(b2 + 18, kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), ',', b2, false, 4, (Object) null));
            kotlin.jvm.internal.l.c(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return (Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(Integer.parseInt(substring)), Number.class, "com.byted.broadcast.lite");
        } catch (Throwable th) {
            o.a aVar2 = kotlin.o.a;
            Object f = kotlin.o.f(kotlin.p.a(th));
            return (Number) ZeusTransformUtils.preCheckCast(kotlin.o.b(f) ? 0 : f, Number.class, "com.byted.broadcast.lite");
        }
    }

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0018\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013¨\u0006\u001b"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestMethod$Companion;", "", "()V", "CONTENT_TYPE", "", "CONTENT_TYPE_CHARSET_NAME", "CONTENT_TYPE_JSON", "CONTENT_TYPE_LOW_CASE", "CONTENT_TYPE_URLENCODED", "DEFAULT_CHARSET", "GET_METHOD", "INTERNAL_ERROR_CODE_NAME", "METHOD_NAME", "POST_METHOD", "RESPONSE_TYPE_JSON", "RESPONSE_TYPE_TEXT", "VALID_CONTENT_TYPE", "", "getVALID_CONTENT_TYPE", "()Ljava/util/List;", "VALID_METHODS", "getVALID_METHODS", "VALID_RESPONSE_TYPE", "getVALID_RESPONSE_TYPE", "getContentType", "header", "Lcom/google/gson/JsonObject;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.v$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }

        @JvmStatic
        public final String a(JsonObject jsonObject) {
            String asString;
            if (jsonObject == null) {
                return "application/x-www-form-urlencoded";
            }
            JsonElement jsonElement = jsonObject.get("Content-Type");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                JsonElement jsonElement2 = jsonObject.get("content-type");
                asString = jsonElement2 != null ? jsonElement2.getAsString() : null;
            }
            return asString != null ? asString : "application/x-www-form-urlencoded";
        }
    }
}
