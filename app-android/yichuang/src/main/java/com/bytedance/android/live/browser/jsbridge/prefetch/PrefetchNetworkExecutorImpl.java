package com.bytedance.android.live.browser.jsbridge.prefetch;

import androidx.core.app.NotificationCompat;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.ies.c.a.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.io.ByteArrayOutputStream;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Callable;
import kotlin.Metadata;
import kotlin.jvm.internal.l;
import org.json.JSONObject;

/* compiled from: PrefetchNetworkExecutorImpl.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0002JJ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0016JZ\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\n2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\rH\u0016J:\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\b2\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0002J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\bH\u0002J*\u0010\u0016\u001a\u00020\u0017*\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bH\u0002¨\u0006\u001a"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl;", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor;", "()V", "get", "", "url", "", "headers", "", "needCommonParams", "", "extras", "callback", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$Callback;", "post", "mimeType", "body", "Lorg/json/JSONObject;", "appendFormatHeader", "toNameValuePairs", "Ljava/util/LinkedList;", "Lcom/bytedance/android/live/base/model/NameValuePair;", "toPrefetchResponse", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "Lcom/bytedance/android/livesdkapi/model/HttpResponse;", "MultiFormatResponse", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.e.f, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class PrefetchNetworkExecutorImpl implements h {
    private final Map<String, String> a(Map<String, String> map, Map<String, String> map2) {
        Map<String, String> map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        return map3;
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class c<T> implements Consumer<h.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f2612a;

        c(h.a aVar) {
            this.f2612a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((h.b) ZeusTransformUtils.preCheckCast(obj, h.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(h.b bVar) {
            h.a aVar = this.f2612a;
            l.b(bVar, "response");
            aVar.a(bVar);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class d<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f2613a;

        d(h.a aVar) {
            this.f2613a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            h.a aVar = this.f2613a;
            l.b(th, "throwable");
            aVar.a(th);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "response", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class f<T> implements Consumer<h.b> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f2617a;

        f(h.a aVar) {
            this.f2617a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((h.b) ZeusTransformUtils.preCheckCast(obj, h.b.class, "com.byted.broadcast.lite"));
        }

        public final void a(h.b bVar) {
            h.a aVar = this.f2617a;
            l.b(bVar, "response");
            aVar.a(bVar);
        }
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "throwable", "", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$g */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class g<T> implements Consumer<Throwable> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ h.a f2618a;

        g(h.a aVar) {
            this.f2618a = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((Throwable) ZeusTransformUtils.preCheckCast(obj, Throwable.class, "com.byted.broadcast.lite"));
        }

        public final void a(Throwable th) {
            h.a aVar = this.f2618a;
            l.b(th, "throwable");
            aVar.a(th);
        }
    }

    public static final /* synthetic */ h.b a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, HttpResponse httpResponse, String str, Map map) {
        return prefetchNetworkExecutorImpl.a(httpResponse, str, (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ LinkedList a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, Map map) {
        return prefetchNetworkExecutorImpl.a((Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"));
    }

    public static final /* synthetic */ Map a(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, Map map, Map map2) {
        return prefetchNetworkExecutorImpl.a((Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite"), (Map<String, String>) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite"));
    }

    public void a(String str, Map<String, String> map, boolean z, Map<String, String> map2, h.a aVar) {
        Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
        h.a aVar2 = (h.a) ZeusTransformUtils.wrapperContextForParams(aVar, h.a.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(map3, "headers");
        l.d(aVar2, "callback");
        Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new b(this, str, map3, map4), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new c(aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new d(aVar2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class b<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PrefetchNetworkExecutorImpl f2609a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2610b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f2611c;
        final /* synthetic */ Map d;

        b(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map map, Map map2) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            this.f2609a = prefetchNetworkExecutorImpl;
            this.f2610b = str;
            this.f2611c = map3;
            this.d = map4;
        }

        @Override // java.util.concurrent.Callable
        public final h.b call() {
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = this.f2609a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            String str = this.f2610b;
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = this.f2609a;
            Object execute = iNetworkService.get(str, (List) ZeusTransformUtils.preCheckCast(PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, this.f2611c, this.d)), List.class, "com.byted.broadcast.lite")).execute();
            l.b(execute, "ServiceManager.getServic…               .execute()");
            return PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl, (HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite"), this.f2610b, this.d);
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
        Observable.fromCallable((Callable) ZeusTransformUtils.preCheckCast(new e(this, str, map3, map4, jSONObject), Callable.class, "com.byted.broadcast.lite")).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(aVar2), Consumer.class, "com.byted.broadcast.lite"), (Consumer) ZeusTransformUtils.preCheckCast(new g(aVar2), Consumer.class, "com.byted.broadcast.lite"));
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", NotificationCompat.CATEGORY_CALL}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    static final class e<V, T> implements Callable<T> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ PrefetchNetworkExecutorImpl f2614a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2615b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Map f2616c;
        final /* synthetic */ Map d;
        final /* synthetic */ JSONObject e;

        e(PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl, String str, Map map, Map map2, JSONObject jSONObject) {
            Map map3 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
            Map map4 = (Map) ZeusTransformUtils.wrapperContextForParams(map2, Map.class, "com.byted.broadcast.lite");
            this.f2614a = prefetchNetworkExecutorImpl;
            this.f2615b = str;
            this.f2616c = map3;
            this.d = map4;
            this.e = jSONObject;
        }

        @Override // java.util.concurrent.Callable
        public final h.b call() {
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl = this.f2614a;
            INetworkService iNetworkService = (INetworkService) ZeusTransformUtils.preCheckCast(com.bytedance.android.live.m.e.a(INetworkService.class), INetworkService.class, "com.byted.broadcast.lite");
            String str = this.f2615b;
            PrefetchNetworkExecutorImpl prefetchNetworkExecutorImpl2 = this.f2614a;
            List list = (List) ZeusTransformUtils.preCheckCast(PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl2, this.f2616c, this.d)), List.class, "com.byted.broadcast.lite");
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            Iterator<String> keys = this.e.keys();
            l.b(keys, "body.keys()");
            while (keys.hasNext()) {
                String str2 = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                String string = this.e.getString(str2);
                if (byteArrayOutputStream.size() > 0) {
                    byteArrayOutputStream.write(38);
                }
                String encode = URLEncoder.encode(str2, "UTF-8");
                l.b(encode, "URLEncoder.encode(key, \"UTF-8\")");
                Charset charset = kotlin.e.d.b;
                Objects.requireNonNull(encode, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes = encode.getBytes(charset);
                l.c(bytes, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes);
                byteArrayOutputStream.write(61);
                String encode2 = URLEncoder.encode(string, "UTF-8");
                l.b(encode2, "URLEncoder.encode(value, \"UTF-8\")");
                Charset charset2 = kotlin.e.d.b;
                Objects.requireNonNull(encode2, "null cannot be cast to non-null type java.lang.String");
                byte[] bytes2 = encode2.getBytes(charset2);
                l.c(bytes2, "(this as java.lang.String).getBytes(charset)");
                byteArrayOutputStream.write(bytes2);
            }
            Object execute = iNetworkService.post(str, list, "application/x-www-form-urlencoded; charset=UTF-8", byteArrayOutputStream.toByteArray()).execute();
            l.b(execute, "ServiceManager.getServic…               .execute()");
            return PrefetchNetworkExecutorImpl.a(prefetchNetworkExecutorImpl, (HttpResponse) ZeusTransformUtils.preCheckCast(execute, HttpResponse.class, "com.byted.broadcast.lite"), this.f2615b, this.d);
        }
    }

    private final h.b a(HttpResponse httpResponse, String str, Map<String, String> map) {
        h.b bVar = new h.b();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = httpResponse.getHeaders().iterator();
        while (it.hasNext()) {
            com.bytedance.android.live.base.model.e eVar = (com.bytedance.android.live.base.model.e) ZeusTransformUtils.preCheckCast(it.next(), com.bytedance.android.live.base.model.e.class, "com.byted.broadcast.lite");
            l.b(eVar, "p");
            linkedHashMap.put(eVar.a(), eVar.b());
        }
        bVar.a((Map) ZeusTransformUtils.preCheckCast(linkedHashMap, Map.class, "com.byted.broadcast.lite"));
        bVar.a(httpResponse.getBody());
        bVar.a(httpResponse.getStatusCode());
        return bVar;
    }

    /* compiled from: PrefetchNetworkExecutorImpl.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0010\u0011\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u001b\u0010\u0005\u001a\u00020\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0012\u0010\n\u001a\u00020\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0001\u0002\u0013\u0014¨\u0006\u0015"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "Lcom/bytedance/ies/tools/prefetch/INetworkExecutor$HttpResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "decoded", "getDecoded", "()Lorg/json/JSONObject;", "decoded$delegate", "Lkotlin/Lazy;", "format", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "toString", "", "Format", "JsonResponse", "ProtobufResponse", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$JsonResponse;", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$ProtobufResponse;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static abstract class a extends h.b {

        /* renamed from: a, reason: collision with root package name */
        private final kotlin.g f2602a;

        /* renamed from: b, reason: collision with root package name */
        private final JSONObject f2603b;

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "", "(Ljava/lang/String;I)V", "JSON", "Protobuf", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public enum EnumC0084a {
            JSON,
            Protobuf;

            public static EnumC0084a valueOf(String str) {
                return (EnumC0084a) ZeusTransformUtils.preCheckCast(Enum.valueOf(EnumC0084a.class, str), EnumC0084a.class, "com.byted.broadcast.lite");
            }
        }

        /* renamed from: a */
        public abstract EnumC0084a getF2608a();

        public final JSONObject b() {
            return (JSONObject) ZeusTransformUtils.preCheckCast(this.f2602a.a(), JSONObject.class, "com.byted.broadcast.lite");
        }

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$JsonResponse;", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "format", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b extends a {

            /* renamed from: a, reason: collision with root package name */
            private final EnumC0084a f2607a;

            @Override // com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.a
            /* renamed from: a, reason: from getter */
            public EnumC0084a getF2608a() {
                return this.f2607a;
            }
        }

        /* compiled from: PrefetchNetworkExecutorImpl.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$ProtobufResponse;", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse;", "raw", "Lorg/json/JSONObject;", "(Lorg/json/JSONObject;)V", "format", "Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "getFormat", "()Lcom/bytedance/android/live/browser/jsbridge/prefetch/PrefetchNetworkExecutorImpl$MultiFormatResponse$Format;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.e.f$a$c */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class c extends a {

            /* renamed from: a, reason: collision with root package name */
            private final EnumC0084a f2608a;

            @Override // com.bytedance.android.live.browser.jsbridge.prefetch.PrefetchNetworkExecutorImpl.a
            /* renamed from: a, reason: from getter */
            public EnumC0084a getF2608a() {
                return this.f2608a;
            }
        }

        public String toString() {
            return "PrefetchResponse: { format: " + getF2608a() + ", status_code: " + c() + ", data: " + this.f2603b + ", cached: " + d() + " }";
        }
    }

    private final LinkedList<com.bytedance.android.live.base.model.e> a(Map<String, String> map) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        LinkedList<com.bytedance.android.live.base.model.e> linkedList = new LinkedList<>();
        Iterator it = map2.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
            linkedList.add(new com.bytedance.android.live.base.model.e((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(entry.getValue(), String.class, "com.byted.broadcast.lite")));
        }
        return linkedList;
    }
}
