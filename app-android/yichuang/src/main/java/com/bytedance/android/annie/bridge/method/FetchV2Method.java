package com.bytedance.android.annie.bridge.method;

import android.content.Context;
import android.net.Uri;
import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.bridge.BridgePiperDataOptimization;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.annie.service.network.AnnieNetworkDelegate;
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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 %2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001%B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010\r\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002H\u0002J\u0010\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J \u0010\u0012\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u0002H\u0002J(\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u0002H\u0002J\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\u0019\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001fH\u0094\u0002J\b\u0010 \u001a\u00020\u0019H\u0014J\u0014\u0010!\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u0002H\u0002J\u001e\u0010\"\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030$0#*\u00020\u0002H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/FetchV2Method;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatefulMethod;", "Lcom/google/gson/JsonObject;", "", "()V", "disposable", "Lio/reactivex/disposables/Disposable;", "numToString", "", NotificationCompat.CATEGORY_SERVICE, "Lcom/bytedance/android/annie/service/network/AnnieNetworkDelegate;", "timingSession", "Lcom/bytedance/android/annie/bridge/FetchTimingSession;", "appendJsbFlag", "jsonParam", "getResultJson", "httpResponse", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "handleGet", "rawUrl", "headerMap", "requestParams", "handlePost", "postData", "handleStatusCodeInterception", "", "result", "context", "Landroid/content/Context;", "invoke", "params", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "onTerminate", "addParameters", "toNameValuePairs", "", "Landroid/util/Pair;", "Companion", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class FetchV2Method extends com.bytedance.ies.web.jsbridge2.e<JsonObject, String> {

    /* renamed from: a, reason: collision with root package name */
    @Deprecated
    public static final a f1162a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private Disposable f1163b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1164c;
    private final AnnieNetworkDelegate d = AnnieNetworkDelegate.f1829a;
    private FetchTimingSession e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/google/gson/JsonObject;", "it", "", "apply"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T, R> implements Function<T, R> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1166b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JsonObject f1167c;
        final /* synthetic */ w.d d;
        final /* synthetic */ JsonObject e;

        b(String str, JsonObject jsonObject, w.d dVar, JsonObject jsonObject2) {
            this.f1166b = str;
            this.f1167c = jsonObject;
            this.d = dVar;
            this.e = jsonObject2;
        }

        public /* synthetic */ Object apply(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final JsonObject a(String str) {
            kotlin.jvm.internal.l.d(str, "it");
            FetchTimingSession fetchTimingSession = FetchV2Method.this.e;
            if (fetchTimingSession != null) {
                fetchTimingSession.b();
            }
            a unused = FetchV2Method.f1162a;
            JsonObject a2 = kotlin.jvm.internal.l.a(str, "post") ? FetchV2Method.this.a(this.f1166b, this.f1167c, (JsonObject) ZeusTransformUtils.preCheckCast(this.d.a, JsonObject.class, "com.byted.broadcast.lite"), this.e) : FetchV2Method.this.a(this.f1166b, this.f1167c, (JsonObject) ZeusTransformUtils.preCheckCast(this.d.a, JsonObject.class, "com.byted.broadcast.lite"));
            FetchTimingSession fetchTimingSession2 = FetchV2Method.this.e;
            if (fetchTimingSession2 != null) {
                fetchTimingSession2.c();
            }
            return a2;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "result", "Lcom/google/gson/JsonObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c<T> implements Consumer<JsonObject> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f1169b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ JsonObject f1170c;

        c(com.bytedance.ies.web.jsbridge2.g gVar, JsonObject jsonObject) {
            this.f1169b = gVar;
            this.f1170c = jsonObject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JsonObject jsonObject) {
            String jsonObject2;
            FetchV2Method fetchV2Method = FetchV2Method.this;
            kotlin.jvm.internal.l.b(jsonObject, "result");
            Context context = (Context) ZeusTransformUtils.preCheckCast(ZeusTransformUtils.wrapperContext(this.f1169b.getContext(), "com.byted.broadcast.lite"), Context.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.b(context, "context.context");
            FetchV2Method.a(fetchV2Method, jsonObject, context);
            FetchTimingSession fetchTimingSession = FetchV2Method.this.e;
            if (fetchTimingSession != null) {
                fetchTimingSession.a(jsonObject);
            }
            BridgePiperDataOptimization.f991a.a(this.f1170c, jsonObject);
            FetchV2Method fetchV2Method2 = FetchV2Method.this;
            if (fetchV2Method2.f1164c) {
                jsonObject2 = com.bytedance.android.annie.param.r.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite"));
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
    /* renamed from: com.bytedance.android.annie.bridge.method.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<Throwable> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ com.bytedance.ies.web.jsbridge2.g f1172b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1173c;
        final /* synthetic */ String d;

        d(com.bytedance.ies.web.jsbridge2.g gVar, String str, String str2) {
            this.f1172b = gVar;
            this.f1173c = str;
            this.d = str2;
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            FetchV2Method.this.finishWithFailure(th);
            FetchV2Method.this.d.handleFetchError(this.f1172b.b(), this.f1173c, this.d, th);
        }
    }

    public static final /* synthetic */ void a(FetchV2Method fetchV2Method, JsonObject jsonObject, Context context) {
        fetchV2Method.a(jsonObject, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
    }

    public /* synthetic */ void invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
        a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x004c, code lost:
    
        if (r3 != null) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.google.gson.JsonObject r12, com.bytedance.ies.web.jsbridge2.g r13) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.bridge.method.FetchV2Method.a(com.google.gson.JsonObject, com.bytedance.ies.web.jsbridge2.g):void");
    }

    public void onTerminate() {
        FetchTimingSession fetchTimingSession = this.e;
        if (fetchTimingSession != null) {
            fetchTimingSession.clear();
        }
        Disposable disposable = this.f1163b;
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
        com.bytedance.android.annie.service.network.f fVar = (com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(this.d.post(a(str, jsonObject2), b(jsonObject), str2, byteArray).a(), com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(fVar, "it");
        return a(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final JsonObject a(String str, JsonObject jsonObject, JsonObject jsonObject2) {
        com.bytedance.android.annie.service.network.f fVar = (com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(this.d.get(a(str, jsonObject2), b(jsonObject)).a(), com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite");
        kotlin.jvm.internal.l.b(fVar, "it");
        return a(fVar);
    }

    private final JsonObject a(JsonObject jsonObject) {
        JsonObject jsonObject2 = jsonObject != null ? jsonObject : new JsonObject();
        if (jsonObject != null) {
            jsonObject.addProperty("live_request_from_jsb", (Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
        }
        return jsonObject2;
    }

    private final void a(JsonObject jsonObject, Context context) {
        this.d.handleStatusCodeInterception(jsonObject, (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite"));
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

    private final List<Pair<String, String>> b(JsonObject jsonObject) {
        String str;
        List<Pair<String, String>> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Set entrySet = jsonObject.entrySet();
        kotlin.jvm.internal.l.b(entrySet, "entrySet()");
        Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(entrySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            Object key = entry.getKey();
            JsonElement jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite");
            if (jsonElement == null || (str = jsonElement.getAsString()) == null) {
                str = "";
            }
            list.add(new Pair<>(key, str));
        }
        return list;
    }

    private final JsonObject a(com.bytedance.android.annie.service.network.f fVar) {
        JsonObject jsonObject = new JsonObject();
        JsonParser jsonParser = new JsonParser();
        byte[] d2 = fVar.d();
        kotlin.jvm.internal.l.b(d2, "httpResponse.body");
        JsonElement parse = jsonParser.parse(new String(d2, kotlin.e.d.b));
        kotlin.jvm.internal.l.b(parse, "JsonParser().parse(String(httpResponse.body))");
        jsonObject.add("raw", (JsonElement) ZeusTransformUtils.preCheckCast(parse.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        JsonObject jsonObject2 = new JsonObject();
        String b2 = fVar.b("x-tt-logid");
        if (b2 == null) {
            b2 = "";
        }
        jsonObject2.addProperty("x-tt-logid", b2);
        jsonObject.add("header", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2.getAsJsonObject(), JsonElement.class, "com.byted.broadcast.lite"));
        return jsonObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FetchV2Method.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/FetchV2Method$Companion;", "", "()V", "METHOD_GET", "", "METHOD_POST", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.g gVar) {
            this();
        }
    }
}
