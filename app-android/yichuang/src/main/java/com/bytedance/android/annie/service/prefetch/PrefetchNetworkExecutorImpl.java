package com.bytedance.android.annie.service.prefetch;

import android.util.Pair;
import androidx.core.app.NotificationCompat;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.network.IAnnieNetworkService;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufService;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.collections.ak;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: PrefetchNetworkExecutorImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001cB\u0005¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0016JZ\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0016JB\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\u0013\u001a\u00020\nH\u0002J*\u0010\u0014\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00160\u0015*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0002J2\u0010\u0017\u001a\u00020\u0018*\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002¨\u0006\u001d"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl;", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;", "()V", "get", "", "url", "", "headers", "", "needCommonParams", "", "extras", "callback", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$Callback;", "post", "mimeType", "body", "Lorg/json/JSONObject;", "appendFormatHeader", "forceJson", "toList", "", "Landroid/util/Pair;", "toPrefetchResponse", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "Lcom/bytedance/android/annie/service/network/AnnieResponse;", "decoder", "Lcom/bytedance/android/annie/service/protobuf/IExternalProtobufDecoder;", "MultiFormatResponse", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.l.k, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PrefetchNetworkExecutorImpl implements h {

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<h.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f1790a;

        c(h.a aVar) {
            this.f1790a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((h.b) ZeusTransformUtils.preCheckCast(obj, h.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(h.b bVar) {
            h.a aVar = this.f1790a;
            l.b(bVar, "response");
            aVar.a(bVar);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f1791a;

        d(h.a aVar) {
            this.f1791a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            h.a aVar = this.f1791a;
            l.b(th, "throwable");
            aVar.a(th);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<h.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f1795a;

        f(h.a aVar) {
            this.f1795a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((h.b) ZeusTransformUtils.preCheckCast(obj, h.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(h.b bVar) {
            h.a aVar = this.f1795a;
            l.b(bVar, "response");
            aVar.a(bVar);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f1796a;

        g(h.a aVar) {
            this.f1796a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            h.a aVar = this.f1796a;
            l.b(th, "throwable");
            aVar.a(th);
        }
    }

    public static final /* synthetic */ h.b a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, com.bytedance.android.annie.service.network.f fVar, String str, Map map, IExternalProtobufDecoder iExternalProtobufDecoder) {
        return prefetchNetworkExecutorImpl.a(fVar, str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (IExternalProtobufDecoder) ZeusTransformUtils.wrapperContextForParams(iExternalProtobufDecoder, IExternalProtobufDecoder.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ List a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, Map map) {
        return prefetchNetworkExecutorImpl.a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Map a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, Map map, Map map2, boolean z) {
        return prefetchNetworkExecutorImpl.a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"), z);
    }

    public void a(String str, Map<String, String> map, boolean z, Map<String, String> map2, h.a aVar) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        h.a aVar2 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(map3, "headers");
        l.d(aVar2, "callback");
        if (map4 == null) {
            map4 = ak.a();
        }
        Map map5 = map4;
        Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new b(this, str, map3, map5, ((IExternalProtobufService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IExternalProtobufService.class), IExternalProtobufService.class, "com.byted.broadcast.lite")).a((String) ZeusTransformUtils.preCheckCast(map5.get("channel"), String.class, "com.byted.broadcast.lite"))), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(aVar2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PrefetchNetworkExecutorImpl f1787a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1788b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f1789c;
        final /* synthetic */ Map d;
        final /* synthetic */ IExternalProtobufDecoder e;

        b(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map map, Map map2, IExternalProtobufDecoder iExternalProtobufDecoder) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            IExternalProtobufDecoder iExternalProtobufDecoder2 = (IExternalProtobufDecoder) ZeusTransformUtils.wrapperContextForParams(iExternalProtobufDecoder, IExternalProtobufDecoder.class, "com.byted.broadcast.lite");
            this.f1787a = prefetchNetworkExecutorImpl;
            this.f1788b = str;
            this.f1789c = map3;
            this.d = map4;
            this.e = iExternalProtobufDecoder2;
        }

        @Override // java.util.concurrent.Callable
        public final h.b call() {
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = this.f1787a;
            IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite");
            String str = this.f1788b;
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = this.f1787a;
            com.bytedance.android.annie.service.network.f a2 = iAnnieNetworkService.get(str, PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, this.f1789c, this.d, this.e == null))).a();
            l.b(a2, "AnnieServiceCenter.getSe…               .execute()");
            return PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl, (com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(a2, com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite"), this.f1788b, this.d, this.e);
        }
    }

    public void a(String str, Map<String, String> map, String str2, JSONObject jSONObject, boolean z, Map<String, String> map2, h.a aVar) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        h.a aVar2 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(map3, "headers");
        l.d(str2, "mimeType");
        l.d(jSONObject, "body");
        l.d(aVar2, "callback");
        if (map4 == null) {
            map4 = ak.a();
        }
        Map map5 = map4;
        Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new e(this, str, map3, map5, ((IExternalProtobufService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IExternalProtobufService.class), IExternalProtobufService.class, "com.byted.broadcast.lite")).a((String) ZeusTransformUtils.preCheckCast(map5.get("channel"), String.class, "com.byted.broadcast.lite")), jSONObject), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(aVar2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PrefetchNetworkExecutorImpl f1792a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1793b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f1794c;
        final /* synthetic */ Map d;
        final /* synthetic */ IExternalProtobufDecoder e;
        final /* synthetic */ JSONObject f;

        e(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map map, Map map2, IExternalProtobufDecoder iExternalProtobufDecoder, JSONObject jSONObject) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            IExternalProtobufDecoder iExternalProtobufDecoder2 = (IExternalProtobufDecoder) ZeusTransformUtils.wrapperContextForParams(iExternalProtobufDecoder, IExternalProtobufDecoder.class, "com.byted.broadcast.lite");
            this.f1792a = prefetchNetworkExecutorImpl;
            this.f1793b = str;
            this.f1794c = map3;
            this.d = map4;
            this.e = iExternalProtobufDecoder2;
            this.f = jSONObject;
        }

        @Override // java.util.concurrent.Callable
        public final h.b call() {
            byte[] byteArray;
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = this.f1792a;
            IAnnieNetworkService iAnnieNetworkService = (IAnnieNetworkService) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IAnnieNetworkService.class), IAnnieNetworkService.class, "com.byted.broadcast.lite");
            String str = this.f1793b;
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = this.f1792a;
            List<Pair<String, String>> a2 = PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, this.f1794c, this.d, this.e == null));
            if (l.a((String) ZeusTransformUtils.preCheckCast(this.f1794c.get("Content-Type"), String.class, "com.byted.broadcast.lite"), "application/json")) {
                String jSONObject = this.f.toString();
                l.b(jSONObject, "body.toString()");
                Charset charset = kotlin.e.d.b;
                Objects.requireNonNull(jSONObject, "null cannot be cast to non-null type java.lang.String");
                byteArray = jSONObject.getBytes(charset);
                l.c(byteArray, "(this as java.lang.String).getBytes(charset)");
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Iterator<String> keys = this.f.keys();
                l.b(keys, "body.keys()");
                while (keys.hasNext()) {
                    String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                    String string = this.f.getString(str2);
                    if (byteArrayOutputStream.size() > 0) {
                        byteArrayOutputStream.write(38);
                    }
                    String encode = URLEncoder.encode(str2, "UTF-8");
                    l.b(encode, "URLEncoder.encode(key, \"UTF-8\")");
                    Charset charset2 = kotlin.e.d.b;
                    Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                    byte[] bytes = encode.getBytes(charset2);
                    l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream.write(bytes);
                    byteArrayOutputStream.write(61);
                    String encode2 = URLEncoder.encode(string, "UTF-8");
                    l.b(encode2, "URLEncoder.encode(value, \"UTF-8\")");
                    Charset charset3 = kotlin.e.d.b;
                    Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                    byte[] bytes2 = encode2.getBytes(charset3);
                    l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                    byteArrayOutputStream.write(bytes2);
                }
                byteArray = byteArrayOutputStream.toByteArray();
            }
            com.bytedance.android.annie.service.network.f a3 = iAnnieNetworkService.post(str, a2, "application/x-www-form-urlencoded; charset=UTF-8", byteArray).a();
            l.b(a3, "AnnieServiceCenter.getSe…               .execute()");
            return PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl, (com.bytedance.android.annie.service.network.f) ZeusTransformUtils.preCheckCast(a3, com.bytedance.android.annie.service.network.f.class, "com.byted.broadcast.lite"), this.f1793b, this.d, this.e);
        }
    }

    private final Map<String, String> a(Map<String, String> map, Map<String, String> map2, boolean z) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        if (z) {
            return map3;
        }
        if (!l.a(map4 != null ? (String) ZeusTransformUtils.preCheckCast(map4.get("response-format"), String.class, "com.byted.broadcast.lite") : null, "protobuf")) {
            return map3;
        }
        com.bytedance.android.annie.service.setting.d<Boolean> dVar = com.bytedance.android.annie.service.setting.a.t;
        l.b(dVar, "AnnieConfigSettingKeys.ENABLE_PB_PREFETCH");
        Boolean a2 = dVar.a();
        l.b(a2, "AnnieConfigSettingKeys.ENABLE_PB_PREFETCH.value");
        return ((Boolean) ZeusTransformUtils.preCheckCast(a2, Boolean.class, "com.byted.broadcast.lite")).booleanValue() ? ak.a(map3, t.a("response-format", "protobuf")) : map3;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00af A[EDGE_INSN: B:38:0x00af->B:6:0x00af BREAK  A[LOOP:0: B:29:0x0042->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[LOOP:0: B:29:0x0042->B:39:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.bytedance.ies.tools.prefetch.INetworkExecutor.b a(com.bytedance.android.annie.service.network.f r11, java.lang.String r12, java.util.Map<java.lang.String, java.lang.String> r13, com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder r14) {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl.a(com.bytedance.android.annie.service.network.f, java.lang.String, java.util.Map, com.bytedance.android.annie.service.m.b):com.bytedance.ies.c.a.h$b");
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u001b\u0010\u0005\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "decoded", "getDecoded", "()Lorg/json/JSONObject;", "decoded$delegate", "Lkotlin/Lazy;", "format", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "toString", "", "Format", "JsonResponse", "ProtobufResponse", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$JsonResponse;", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$ProtobufResponse;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.l.k$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends h.b {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.g f1779a;

        /* renamed from: b, reason: collision with root package name */
        private final JSONObject f1780b;

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "", "(Ljava/lang/String;I)V", "JSON", "Protobuf", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.k$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public enum EnumC0067a {
            JSON,
            Protobuf;

            public static EnumC0067a valueOf(String str) {
                return (EnumC0067a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0067a.class, str), EnumC0067a.class, "com.byted.broadcast.lite");
            }
        }

        /* renamed from: a */
        public abstract EnumC0067a getF1785a();

        public final JSONObject b() {
            return (JSONObject) ZeusTransformUtils.preCheckCast(this.f1779a.a(), JSONObject.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ a(JSONObject jSONObject, kotlin.jvm.internal.g gVar) {
            this(jSONObject);
        }

        private a(JSONObject jSONObject) {
            this.f1780b = jSONObject;
            this.f1779a = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(new d(), Function0.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.k$a$d */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class d extends m implements Function0<JSONObject> {
            d() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final JSONObject invoke() {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("raw", a.this.f1780b);
                jSONObject.put("cached", a.this.d());
                jSONObject.put("status_code", a.this.c());
                return jSONObject;
            }
        }

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$JsonResponse;", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "format", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.k$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b extends a {

            /* renamed from: a, reason: collision with root package name */
            private final EnumC0067a f1784a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(JSONObject jSONObject) {
                super(jSONObject, null);
                l.d(jSONObject, "raw");
                this.f1784a = EnumC0067a.JSON;
            }

            @Override // com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl.a
            /* renamed from: a, reason: from getter */
            public EnumC0067a getF1785a() {
                return this.f1784a;
            }
        }

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$ProtobufResponse;", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "format", "Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/annie/service/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "annie_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.l.k$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c extends a {

            /* renamed from: a, reason: collision with root package name */
            private final EnumC0067a f1785a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(JSONObject jSONObject) {
                super(jSONObject, null);
                l.d(jSONObject, "raw");
                this.f1785a = EnumC0067a.Protobuf;
            }

            @Override // com.bytedance.android.annie.service.prefetch.PrefetchNetworkExecutorImpl.a
            /* renamed from: a, reason: from getter */
            public EnumC0067a getF1785a() {
                return this.f1785a;
            }
        }

        public String toString() {
            return "PrefetchResponse: { format: " + getF1785a() + ", status_code: " + c() + ", data: " + this.f1780b + ", cached: " + d() + " }";
        }
    }

    private final List<Pair<String, String>> a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        List<Pair<String, String>> list = (List) ZeusTransformUtils.preCheckCast(new ArrayList(), List.class, "com.byted.broadcast.lite");
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            list.add(new Pair<>(entry.getKey(), entry.getValue()));
        }
        return list;
    }
}
