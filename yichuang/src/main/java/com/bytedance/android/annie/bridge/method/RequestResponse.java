package com.bytedance.android.annie.bridge.method;

import android.util.Pair;
import com.bytedance.android.annie.api.d.subscribe.GsonUtil;
import com.bytedance.android.annie.bridge.method.abs.RequestParamModel;
import com.bytedance.android.annie.bridge.method.abs.RequestResultModel;
import com.bytedance.android.annie.service.network.AnnieNetworkDelegate;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.schedulers.Schedulers;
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
import kotlin.o;

/* compiled from: RequestMethod.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0000\u0018\u00002\u00020\u0001:\u0005\u001f !\"#B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR.\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\f\"\u0004\b\u001e\u0010\u000e¨\u0006$"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestResponse;", "", "()V", "body", "", "getBody", "()[B", "setBody", "([B)V", "clientCode", "", "getClientCode", "()I", "setClientCode", "(I)V", "headers", "", "Landroid/util/Pair;", "", "getHeaders", "()Ljava/util/List;", "setHeaders", "(Ljava/util/List;)V", "reason", "getReason", "()Ljava/lang/String;", "setReason", "(Ljava/lang/String;)V", "statusCode", "getStatusCode", "setStatusCode", "AbsRequestHandler", "FetchHandler", "IRequestCallback", "IRequestResult", "PrefetchResult", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.bridge.method.w, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class RequestResponse {

    /* renamed from: a, reason: collision with root package name */
    private int f1219a;

    /* renamed from: b, reason: collision with root package name */
    private List<? extends Pair<String, String>> f1220b;

    /* renamed from: c, reason: collision with root package name */
    private byte[] f1221c;
    private String d;
    private int e;

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH&¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestCallback;", "", "onFail", "", "throwable", "", "onSuccess", "response", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.w$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface c {
        void a(RequestResultModel requestResultModel);

        void a(Throwable th);
    }

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestResult;", "", "cancel", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.w$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public interface d {
        void a();
    }

    /* renamed from: a, reason: from getter */
    public final int getF1219a() {
        return this.f1219a;
    }

    public final void a(int i) {
        this.f1219a = i;
    }

    public final void a(List<? extends Pair<String, String>> list) {
        this.f1220b = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public final List<Pair<String, String>> b() {
        return this.f1220b;
    }

    public final void a(byte[] bArr) {
        this.f1221c = bArr;
    }

    /* renamed from: c, reason: from getter */
    public final byte[] getF1221c() {
        return this.f1221c;
    }

    public final void a(String str) {
        this.d = str;
    }

    public final void b(int i) {
        this.e = i;
    }

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H&J\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00012\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0002J\u001e\u0010\f\u001a\u00020\r*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t0\u000f0\u000eH\u0002J\f\u0010\u0010\u001a\u00020\u0011*\u00020\u0012H\u0004R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestResponse$AbsRequestHandler;", "", "params", "Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;", "(Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;)V", "request", "", "transformResponse", "type", "", "body", "", "toJson", "Lcom/google/gson/JsonObject;", "", "Landroid/util/Pair;", "toRequestResultModel", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "Lcom/bytedance/android/annie/bridge/method/RequestResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.w$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a {

        /* renamed from: a, reason: collision with root package name */
        private final RequestParamModel f1222a;

        public a(RequestParamModel requestParamModel) {
            kotlin.jvm.internal.l.d(requestParamModel, "params");
            this.f1222a = requestParamModel;
        }

        private final Object a(String str, byte[] bArr) {
            if (!kotlin.jvm.internal.l.a(str, "json")) {
                if (bArr == null) {
                    kotlin.jvm.internal.l.a();
                }
                return new String(bArr, kotlin.e.d.b);
            }
            JsonParser jsonParser = new JsonParser();
            if (bArr == null) {
                kotlin.jvm.internal.l.a();
            }
            JsonElement parse = jsonParser.parse(new String(bArr, kotlin.e.d.b));
            kotlin.jvm.internal.l.b(parse, "JsonParser().parse(String(body!!))");
            return parse.getAsJsonObject();
        }

        public final RequestResultModel a(RequestResponse requestResponse) {
            kotlin.jvm.internal.l.d(requestResponse, "$this$toRequestResultModel");
            RequestResultModel requestResultModel = new RequestResultModel();
            requestResultModel.a(RequestResultModel.a.Success);
            String e = this.f1222a.getE();
            if (e == null) {
                kotlin.jvm.internal.l.a();
            }
            requestResultModel.a(a(e, requestResponse.getF1221c()));
            requestResultModel.b((Number) ZeusTransformUtils.preCheckCast(Integer.valueOf(requestResponse.getF1219a()), Number.class, "com.byted.broadcast.lite"));
            requestResultModel.b(this.f1222a.getE());
            List<Pair<String, String>> b2 = requestResponse.b();
            requestResultModel.a(b2 != null ? a(b2) : null);
            return requestResultModel;
        }

        private final JsonObject a(List<? extends Pair<String, String>> list) {
            List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
            JsonObject jsonObject = new JsonObject();
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(list2, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) ZeusTransformUtils.preCheckCast(it.next(), Pair.class, "com.byted.broadcast.lite");
                jsonObject.addProperty((String) ZeusTransformUtils.preCheckCast(pair.first, String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(pair.second, String.class, "com.byted.broadcast.lite"));
            }
            return jsonObject;
        }
    }

    /* compiled from: RequestMethod.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\b\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u000fH\u0002J\u0012\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0019\u001a\u00020\rH\u0017J \u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u001c0\u001b*\u0004\u0018\u00010\u001dH\u0002J\f\u0010\u001e\u001a\u00020\u0017*\u00020\u001fH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/annie/bridge/method/RequestResponse$FetchHandler;", "Lcom/bytedance/android/annie/bridge/method/RequestResponse$AbsRequestHandler;", "Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestResult;", "params", "Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;", "callback", "Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestCallback;", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "(Lcom/bytedance/android/annie/bridge/method/abs/RequestParamModel;Lcom/bytedance/android/annie/bridge/method/RequestResponse$IRequestCallback;Lcom/bytedance/ies/web/jsbridge2/CallContext;)V", "dispose", "Lio/reactivex/disposables/Disposable;", "cancel", "", "getContentType", "", "getPostData", "", "contentType", "getStringData", "value", "Lcom/google/gson/JsonElement;", "handleGet", "Lcom/bytedance/android/annie/bridge/method/RequestResponse;", "handlePost", "request", "toNameValuePairs", "", "Landroid/util/Pair;", "Lcom/google/gson/JsonObject;", "toRequestResponse", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.bridge.method.w$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends a implements d {

        /* renamed from: a, reason: collision with root package name */
        private Disposable f1223a;

        /* renamed from: b, reason: collision with root package name */
        private final RequestParamModel f1224b;

        /* renamed from: c, reason: collision with root package name */
        private final c f1225c;
        private final com.bytedance.ies.web.jsbridge2.g d;

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RequestMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "it", "", "apply"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.w$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class a<T, R> implements Function<T, R> {
            a() {
            }

            public /* synthetic */ Object apply(Object obj) {
                return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
            }

            public final RequestResultModel a(String str) {
                kotlin.jvm.internal.l.d(str, "it");
                if (kotlin.jvm.internal.l.a(str, "get")) {
                    b bVar = b.this;
                    return bVar.a(bVar.a(bVar.f1224b));
                }
                b bVar2 = b.this;
                return bVar2.a(bVar2.c(bVar2.f1224b));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RequestMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lcom/bytedance/android/annie/bridge/method/abs/RequestResultModel;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.w$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0056b<T> implements Consumer<RequestResultModel> {
            C0056b() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((RequestResultModel) ZeusTransformUtils.preCheckCast(obj, RequestResultModel.class, "com.byted.broadcast.lite"));
            }

            public final void a(RequestResultModel requestResultModel) {
                c cVar = b.this.f1225c;
                kotlin.jvm.internal.l.b(requestResultModel, "it");
                cVar.a(requestResultModel);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: RequestMethod.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.bridge.method.w$b$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c<T> implements Consumer<Throwable> {
            c() {
            }

            public /* synthetic */ void accept(Object obj) {
                a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
            }

            public final void a(Throwable th) {
                c cVar = b.this.f1225c;
                kotlin.jvm.internal.l.b(th, "it");
                cVar.a(th);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(RequestParamModel requestParamModel, c cVar, com.bytedance.ies.web.jsbridge2.g gVar) {
            super(requestParamModel);
            c cVar2 = (c) ZeusTransformUtils.wrapperContextForParams(cVar, c.class, "com.byted.broadcast.lite");
            kotlin.jvm.internal.l.d(requestParamModel, "params");
            kotlin.jvm.internal.l.d(cVar2, "callback");
            kotlin.jvm.internal.l.d(gVar, "context");
            this.f1224b = requestParamModel;
            this.f1225c = cVar2;
            this.d = gVar;
        }

        @Override // com.bytedance.android.annie.bridge.method.RequestResponse.d
        public void a() {
            Disposable disposable = this.f1223a;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f1223a = (Disposable) ZeusTransformUtils.preCheckCast((Object) null, Disposable.class, "com.byted.broadcast.lite");
        }

        private final RequestResponse a(com.bytedance.android.annie.service.network.f fVar) {
            RequestResponse requestResponse = new RequestResponse();
            requestResponse.b(fVar.f());
            requestResponse.a(fVar.b());
            requestResponse.a(fVar.c());
            requestResponse.a(fVar.d());
            requestResponse.a(fVar.a());
            return requestResponse;
        }

        private final List<Pair<String, String>> a(JsonObject jsonObject) {
            String str;
            if (jsonObject != null) {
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
            return kotlin.collections.s.a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RequestResponse a(RequestParamModel requestParamModel) {
            AnnieNetworkDelegate annieNetworkDelegate = AnnieNetworkDelegate.f1829a;
            String f1103a = requestParamModel.getF1103a();
            if (f1103a == null) {
                kotlin.jvm.internal.l.a();
            }
            List<Pair<String, String>> a2 = a(requestParamModel.getF1105c());
            Boolean h = requestParamModel.getH();
            if (h == null) {
                kotlin.jvm.internal.l.a();
            }
            com.bytedance.android.annie.service.network.f a3 = annieNetworkDelegate.get(f1103a, a2, h).a();
            kotlin.jvm.internal.l.b(a3, "AnnieNetworkDelegate.get…CommonParams!!).execute()");
            return a((com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite"));
        }

        private final String b(RequestParamModel requestParamModel) {
            String a2 = RequestMethod.f1215a.a(requestParamModel.getF1105c());
            if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(a2, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("charset", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                return a2;
            }
            return a2 + "; charset=UTF-8";
        }

        private final byte[] a(RequestParamModel requestParamModel, String str) {
            JsonElement d = requestParamModel.getD();
            if (d == null) {
                return null;
            }
            if (kotlin.e.n.c((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), (CharSequence) ZeusTransformUtils.preCheckCast("application/json", CharSequence.class, "com.byted.broadcast.lite"), false, 2, (Object) null) || ZeusTransformUtils.instanceOf(d, JsonArray.class)) {
                String a2 = a(d);
                Charset charset = kotlin.e.d.b;
                Objects.requireNonNull(a2, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = a2.getBytes(charset);
                kotlin.jvm.internal.l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                return bytes;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator it = ((JsonObject) ZeusTransformUtils.preCheckCast(d, JsonObject.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String encode = URLEncoder.encode((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), "UTF-8");
                String encode2 = URLEncoder.encode(a((JsonElement) ZeusTransformUtils.preCheckCast(entry.getValue(), JsonElement.class, "com.byted.broadcast.lite")), "UTF-8");
                kotlin.jvm.internal.l.b(encode, "name");
                Charset forName = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName, "Charset.forName(RequestMethod.DEFAULT_CHARSET)");
                Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes2 = encode.getBytes(forName);
                kotlin.jvm.internal.l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
                byteArrayOutputStream.write(61);
                kotlin.jvm.internal.l.b(encode2, "value");
                Charset forName2 = Charset.forName("UTF-8");
                kotlin.jvm.internal.l.b(forName2, "Charset.forName(RequestMethod.DEFAULT_CHARSET)");
                Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes3 = encode2.getBytes(forName2);
                kotlin.jvm.internal.l.c(bytes3, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes3);
            }
            return byteArrayOutputStream.toByteArray();
        }

        private final String a(JsonElement jsonElement) {
            Object f;
            if (jsonElement == null) {
                return "";
            }
            try {
                o.a aVar = kotlin.o.a;
                f = kotlin.o.f(jsonElement.getAsString());
            } catch (Throwable th) {
                o.a aVar2 = kotlin.o.a;
                f = kotlin.o.f(kotlin.p.a(th));
            }
            if (kotlin.o.b(f)) {
                f = null;
            }
            String str = (String) ZeusTransformUtils.preCheckCast(f, String.class, "com.byted.broadcast.lite");
            return str != null ? str : GsonUtil.f962a.b(jsonElement);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final RequestResponse c(RequestParamModel requestParamModel) {
            String b2 = b(requestParamModel);
            AnnieNetworkDelegate annieNetworkDelegate = AnnieNetworkDelegate.f1829a;
            String f1103a = requestParamModel.getF1103a();
            if (f1103a == null) {
                kotlin.jvm.internal.l.a();
            }
            List<Pair<String, String>> a2 = a(requestParamModel.getF1105c());
            byte[] a3 = a(requestParamModel, b2);
            Boolean h = requestParamModel.getH();
            if (h == null) {
                kotlin.jvm.internal.l.a();
            }
            com.bytedance.android.annie.service.network.f a4 = annieNetworkDelegate.post(f1103a, a2, b2, a3, h).a();
            kotlin.jvm.internal.l.b(a4, "AnnieNetworkDelegate.pos…CommonParams!!).execute()");
            return a((com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(a4, com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite"));
        }

        public void b() {
            String f1104b = this.f1224b.getF1104b();
            if (f1104b == null) {
                kotlin.jvm.internal.l.a();
            }
            Observable.just(f1104b).subscribeOn(Schedulers.io()).map((Function) ZeusTransformUtils.preCheckCast(new a(), Function.class, "com.byted.broadcast.lite")).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new C0056b(), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new c(), Consumer.class, "com.byted.broadcast.lite"));
        }
    }
}
