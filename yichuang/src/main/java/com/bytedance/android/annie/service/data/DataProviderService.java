package com.bytedance.android.annie.service.data;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import com.bytedance.android.annie.AnnieEnv;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.annie.api.d.subscribe.BaseDataObsProviderForMoreObs;
import com.bytedance.android.annie.api.d.subscribe.IDataObservableProvider;
import com.bytedance.android.annie.api.d.subscribe.IDataProvider;
import com.bytedance.android.annie.param.r;
import com.bytedance.android.annie.service.AnnieServiceCenter;
import com.bytedance.android.annie.service.monitor.hybrid.IHybridMonitor;
import com.bytedance.android.live.base.api.push.model.PushUIConfigWrapper;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.d.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.o;
import kotlin.p;
import kotlin.ranges.RangesKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: DataProviderService.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 #2\u00020\u0001:\u0003#$%B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0016\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00100\u000fH\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0003J6\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00052\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000bH\u0016J&\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0018\u0018\u00010\u000f2\b\u0010\u0019\u001a\u0004\u0018\u00010\bH\u0002J\u001e\u0010\u001a\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0002J\b\u0010\u001d\u001a\u00020\fH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J\u0014\u0010\u001f\u001a\u00020\f*\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0005H\u0002J0\u0010 \u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0018\u0018\u00010\u000f*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\"0!R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/bytedance/android/annie/service/data/DataProviderService;", "Lcom/bytedance/android/annie/service/data/IDataProviderService;", "()V", "disposableMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lio/reactivex/disposables/Disposable;", "initialProps", "Lorg/json/JSONArray;", "path", "stateSubscriber", "Lkotlin/Function1;", "", "disposeAll", "getCurrentStatusData", "", "", "monitorSubscriber", "key", "observeWith", "url", "jsBridgeManager", "Lcom/bytedance/android/annie/api/bridge/IJSBridgeManager;", "preDealProps", "", "jsonArray", "refreshObservingStates", "result", "Lcom/google/gson/JsonObject;", "release", "unregister", "register", "toMap", "Lkotlin/sequences/Sequence;", "Lkotlin/Pair;", "Companion", "ImitateRedisEngine", "UpdateStateObserveMethod", "annie_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.annie.service.d.a, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class DataProviderService {

    /* renamed from: a, reason: collision with root package name */
    public static final a f1697a = new a(null);
    private static final b f = new b();

    /* renamed from: c, reason: collision with root package name */
    private JSONArray f1699c;
    private Function1<? super String, ab> e;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, Disposable> f1698b = new ConcurrentHashMap<>();
    private String d = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "kotlin.jvm.PlatformType", "it", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d extends m implements Function1<Integer, String> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ JSONArray f1707a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(JSONArray jSONArray) {
            super(1);
            this.f1707a = jSONArray;
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a(((Number) ZeusTransformUtils.preCheckCast(obj, Number.class, "com.byted.broadcast.lite")).intValue());
        }

        public final String a(int i) {
            return this.f1707a.optString(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "", "it", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e extends m implements Function1<String, n<? extends String, ? extends String>> {

        /* renamed from: a, reason: collision with root package name */
        public static final e f1708a = new e();

        e() {
            super(1);
        }

        public /* synthetic */ Object invoke(Object obj) {
            return a((String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite"));
        }

        public final n<String, String> a(String str) {
            l.d(str, "it");
            return DataProviderService.f1697a.a(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/annie/service/data/DataProviderService$refreshObservingStates$1$3$1$1", "com/bytedance/android/annie/service/data/DataProviderService$$special$$inlined$forEach$lambda$1", "com/bytedance/android/annie/service/data/DataProviderService$$special$$inlined$let$lambda$1"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$f */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class f<T> implements Consumer<JsonElement> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IDataObservableProvider f1709a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ Map.Entry f1710b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ String f1711c;
        final /* synthetic */ DataProviderService d;
        final /* synthetic */ JsonObject e;

        f(IDataObservableProvider iDataObservableProvider, Map.Entry entry, String str, DataProviderService dataProviderService, JsonObject jsonObject) {
            IDataObservableProvider iDataObservableProvider2 = (IDataObservableProvider) ZeusTransformUtils.wrapperContextForParams(iDataObservableProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
            Map.Entry entry2 = (Map.Entry) ZeusTransformUtils.wrapperContextForParams(entry, Map.Entry.class, "com.byted.broadcast.lite");
            this.f1709a = iDataObservableProvider2;
            this.f1710b = entry2;
            this.f1711c = str;
            this.d = dataProviderService;
            this.e = jsonObject;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
        }

        public final void a(JsonElement jsonElement) {
            this.d.b(this.f1711c);
            Function1 function1 = this.d.e;
            if (function1 != null) {
                JsonObject jsonObject = new JsonObject();
                String c_ = this.f1709a.c_();
                IDataObservableProvider iDataObservableProvider = this.f1709a;
                if (!ZeusTransformUtils.instanceOf(iDataObservableProvider, BaseDataObsProviderForMoreObs.class)) {
                    iDataObservableProvider = null;
                }
                BaseDataObsProviderForMoreObs baseDataObsProviderForMoreObs = (BaseDataObsProviderForMoreObs) ZeusTransformUtils.preCheckCast(iDataObservableProvider, BaseDataObsProviderForMoreObs.class, "com.byted.broadcast.lite");
                if (baseDataObsProviderForMoreObs == null || !baseDataObsProviderForMoreObs.getF959b()) {
                    if (((List) ZeusTransformUtils.preCheckCast(this.f1710b.getValue(), List.class, "com.byted.broadcast.lite")).size() == 1) {
                        jsonElement = this.f1709a.b((String) ZeusTransformUtils.preCheckCast(s.k((List) ZeusTransformUtils.preCheckCast(this.f1710b.getValue(), List.class, "com.byted.broadcast.lite")), String.class, "com.byted.broadcast.lite"));
                    } else {
                        JsonObject jsonObject2 = new JsonObject();
                        Iterator<T> it = ((Iterable) ZeusTransformUtils.preCheckCast(this.f1710b.getValue(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it.hasNext()) {
                            JsonElement b2 = this.f1709a.b((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"));
                            if (!ZeusTransformUtils.instanceOf(b2, JsonObject.class)) {
                                b2 = null;
                            }
                            JsonObject jsonObject3 = (JsonObject) ZeusTransformUtils.preCheckCast(b2, JsonObject.class, "com.byted.broadcast.lite");
                            if (jsonObject3 != null) {
                                DataProviderService.f1697a.a(jsonObject3, jsonObject2);
                            }
                        }
                        jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite");
                    }
                }
                jsonObject.add(c_, jsonElement);
            }
        }
    }

    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u0004J\u0014\u0010\u000b\u001a\u00020\f*\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0007\u0010\u0002¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/annie/service/data/DataProviderService$Companion;", "", "()V", "HYBRID_STATE_OBSERVE_MONITOR", "", "IMITATE_REDIS_ENGINE", "Lcom/bytedance/android/annie/service/data/DataProviderService$ImitateRedisEngine;", "IMITATE_REDIS_ENGINE$annotations", "parseInitialPropsKey", "Lkotlin/Pair;", "keyParam", "mergeInto", "Lcom/google/gson/JsonObject;", "target", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final n<String, String> a(String str) {
            l.d(str, "keyParam");
            Iterator<Map.Entry<Character, Integer>> it = DataShareRegisterCenter.f1712a.b().entrySet().iterator();
            while (it.hasNext()) {
                List a2 = kotlin.e.n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite"), new char[]{((Character) ZeusTransformUtils.preCheckCast(((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite")).getKey(), Character.class, "com.byted.broadcast.lite")).charValue()}, false, 2, 2, (Object) null);
                if (DataShareRegisterCenter.f1712a.a().containsKey(a2.get(0))) {
                    if (a2.size() == 1) {
                        return new n<>(a2.get(0), "");
                    }
                    return new n<>(a2.get(0), a2.get(1));
                }
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final JsonObject a(JsonObject jsonObject, JsonObject jsonObject2) {
            Set keySet = jsonObject.keySet();
            l.b(keySet, "keySet()");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite");
                JsonElement jsonElement = jsonObject.get(str);
                JsonElement jsonElement2 = jsonObject2.get(str);
                if (ZeusTransformUtils.instanceOf(jsonElement, JsonObject.class)) {
                    if (ZeusTransformUtils.instanceOf(jsonElement2, JsonObject.class)) {
                        jsonObject2.add(str, (JsonElement) ZeusTransformUtils.preCheckCast(DataProviderService.f1697a.a((JsonObject) ZeusTransformUtils.preCheckCast(jsonElement, JsonObject.class, "com.byted.broadcast.lite"), (JsonObject) ZeusTransformUtils.preCheckCast(jsonElement2, JsonObject.class, "com.byted.broadcast.lite")), JsonElement.class, "com.byted.broadcast.lite"));
                    } else {
                        jsonObject2.add(str, jsonElement);
                    }
                } else if (ZeusTransformUtils.instanceOf(jsonElement, JsonArray.class)) {
                    if (ZeusTransformUtils.instanceOf(jsonElement2, JsonArray.class)) {
                        JsonArray jsonArray = new JsonArray();
                        jsonArray.addAll((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement2, JsonArray.class, "com.byted.broadcast.lite"));
                        jsonArray.addAll((JsonArray) ZeusTransformUtils.preCheckCast(jsonElement, JsonArray.class, "com.byted.broadcast.lite"));
                        jsonObject2.add(str, (JsonElement) ZeusTransformUtils.preCheckCast(jsonArray, JsonElement.class, "com.byted.broadcast.lite"));
                    } else {
                        jsonObject2.add(str, jsonElement);
                    }
                } else {
                    jsonObject2.add(str, jsonElement);
                }
            }
            return jsonObject2;
        }
    }

    public Map<String, Object> a() {
        JsonElement jsonElement;
        JsonObject jsonObject = new JsonObject();
        Map<String, List<String>> a2 = a(this.f1699c);
        if (a2 != null) {
            Iterator<Map.Entry<String, List<String>>> it = a2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                AnnieEnv.f1249c.g().a("DataProviderService getCurrentStatusData one param, pair:(" + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + ',' + ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")) + ')');
                if (DataShareRegisterCenter.f1712a.a().containsKey(entry.getKey())) {
                    IDataProvider<?> iDataProvider = DataShareRegisterCenter.f1712a.a().get(entry.getKey());
                    if (iDataProvider == null) {
                        l.a();
                    }
                    IDataProvider c2 = ((IDataProvider) ZeusTransformUtils.preCheckCast(iDataProvider, IDataProvider.class, "com.byted.broadcast.lite")).c();
                    if (((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")).size() == 1) {
                        jsonElement = c2.b((String) ZeusTransformUtils.preCheckCast(s.k((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")), String.class, "com.byted.broadcast.lite"));
                    } else {
                        JsonObject jsonObject2 = new JsonObject();
                        Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(entry.getValue(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                        while (it2.hasNext()) {
                            JsonElement b2 = c2.b((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
                            if (!ZeusTransformUtils.instanceOf(b2, JsonObject.class)) {
                                b2 = null;
                            }
                            JsonObject jsonObject3 = (JsonObject) ZeusTransformUtils.preCheckCast(b2, JsonObject.class, "com.byted.broadcast.lite");
                            if (jsonObject3 != null) {
                                f1697a.a(jsonObject3, jsonObject2);
                            }
                        }
                        jsonElement = (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite");
                    }
                    AnnieEnv.f1249c.g().a("DataProviderService getCurrentStatusData one return, key:{" + c2.c_() + ", value:" + jsonElement + '}');
                    jsonObject.add(c2.c_(), jsonElement);
                }
            }
        }
        return r.a(jsonObject);
    }

    private final Map<String, List<String>> a(JSONArray jSONArray) {
        if (jSONArray != null) {
            return a(h.d(h.c(h.d(h.c(s.r((Iterable) ZeusTransformUtils.preCheckCast(RangesKt.until(0, jSONArray.length()), Iterable.class, "com.byted.broadcast.lite")), (Function1) ZeusTransformUtils.preCheckCast(new d(jSONArray), Function1.class, "com.byted.broadcast.lite"))), (Function1) ZeusTransformUtils.preCheckCast(e.f1708a, Function1.class, "com.byted.broadcast.lite"))));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Map<String, List<String>> a(kotlin.d.e<n<String, String>> eVar) {
        kotlin.d.e eVar2 = (kotlin.d.e) ZeusTransformUtils.wrapperContextForParams(eVar, kotlin.d.e.class, "com.byted.broadcast.lite");
        l.d(eVar2, "$this$toMap");
        if (!eVar2.a().hasNext()) {
            return null;
        }
        Map<String, List<String>> map = (Map) ZeusTransformUtils.preCheckCast(new LinkedHashMap(), Map.class, "com.byted.broadcast.lite");
        Iterator a2 = eVar2.a();
        while (a2.hasNext()) {
            n nVar = (n) ZeusTransformUtils.preCheckCast(a2.next(), n.class, "com.byted.broadcast.lite");
            if (map.containsKey(nVar.a())) {
                Object obj = map.get(nVar.a());
                if (obj == null) {
                    l.a();
                }
                Iterator it = ((List) ZeusTransformUtils.preCheckCast(obj, List.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    if (kotlin.e.n.b((String) ZeusTransformUtils.preCheckCast(it.next(), String.class, "com.byted.broadcast.lite"), (String) ZeusTransformUtils.preCheckCast(nVar.b(), String.class, "com.byted.broadcast.lite"), false, 2, (Object) null)) {
                        it.remove();
                    }
                }
            } else {
                map.put(nVar.a(), s.c(new String[]{(String) ZeusTransformUtils.preCheckCast(nVar.b(), String.class, "com.byted.broadcast.lite")}));
            }
        }
        return map;
    }

    public void a(String str, JSONArray jSONArray, IJSBridgeManager iJSBridgeManager, Function1<? super String, ab> function1) {
        Object f2;
        IJSBridgeManager iJSBridgeManager2 = (IJSBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJSBridgeManager, IJSBridgeManager.class, "com.byted.broadcast.lite");
        Function1<? super String, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(iJSBridgeManager2, "jsBridgeManager");
        l.d(function12, "stateSubscriber");
        try {
            o.a aVar = o.a;
            Uri parse = Uri.parse(str);
            l.b(parse, "Uri.parse(url)");
            f2 = o.f(parse.getPath());
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f2 = o.f(p.a(th));
        }
        if (o.b(f2)) {
            f2 = "unknown path";
        }
        l.b(f2, "kotlin.runCatching {\n   …OrDefault(\"unknown path\")");
        this.d = (String) ZeusTransformUtils.preCheckCast(f2, String.class, "com.byted.broadcast.lite");
        this.f1699c = jSONArray;
        this.e = function12;
        AnnieEnv.f1249c.g().a("DataProviderService observeWith, url:" + this.d + ", initialProps:" + jSONArray);
        c();
        a(this, jSONArray, null, 2, null);
        iJSBridgeManager2.a("__updateStateObserve", (com.bytedance.ies.web.jsbridge2.f) ZeusTransformUtils.preCheckCast(new c(), com.bytedance.ies.web.jsbridge2.f.class, "com.byted.broadcast.lite"));
    }

    public void b() {
        c();
    }

    static /* synthetic */ void a(DataProviderService dataProviderService, JSONArray jSONArray, JsonObject jsonObject, int i, Object obj) {
        if ((i & 2) != 0) {
            jsonObject = (JsonObject) ZeusTransformUtils.preCheckCast((Object) null, JsonObject.class, "com.byted.broadcast.lite");
        }
        dataProviderService.a(jSONArray, jsonObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(JSONArray jSONArray, JsonObject jsonObject) {
        Disposable subscribe;
        JsonObject jsonObject2 = jsonObject;
        Map<String, List<String>> a2 = a(jSONArray);
        if (a2 != null) {
            Iterator<Map.Entry<String, List<String>>> it = a2.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                AnnieEnv.f1249c.g().a("DataProviderService refreshObservingStates, pair:(" + ((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite")) + ',' + ((List) ZeusTransformUtils.preCheckCast(entry.getValue(), List.class, "com.byted.broadcast.lite")) + ')');
                String str = (String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite");
                IDataProvider iDataProvider = (IDataProvider) ZeusTransformUtils.preCheckCast(DataShareRegisterCenter.f1712a.a().get(str), IDataProvider.class, "com.byted.broadcast.lite");
                if (iDataProvider != null) {
                    if (jsonObject2 != null) {
                        jsonObject2.addProperty(iDataProvider.c_(), (Number) ZeusTransformUtils.preCheckCast(1, Number.class, "com.byted.broadcast.lite"));
                    }
                    if (iDataProvider != null) {
                        if (!ZeusTransformUtils.instanceOf(iDataProvider, IDataObservableProvider.class)) {
                            iDataProvider = null;
                        }
                        IDataObservableProvider iDataObservableProvider = (IDataObservableProvider) ZeusTransformUtils.preCheckCast(iDataProvider, IDataObservableProvider.class, "com.byted.broadcast.lite");
                        if (iDataObservableProvider != null) {
                            Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(entry.getValue(), Iterable.class, "com.byted.broadcast.lite")).iterator();
                            while (it2.hasNext()) {
                                n<String, Observable<JsonElement>> a3 = iDataObservableProvider.a((String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite"));
                                if (!this.f1698b.containsKey(a3.a()) && (subscribe = ((Observable) ZeusTransformUtils.preCheckCast(a3.b(), Observable.class, "com.byted.broadcast.lite")).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new f(iDataObservableProvider, entry, str, this, jsonObject), Consumer.class, "com.byted.broadcast.lite"))) != null) {
                                    a(subscribe, (String) ZeusTransformUtils.preCheckCast(a3.a(), String.class, "com.byted.broadcast.lite"));
                                }
                            }
                        }
                    }
                }
                jsonObject2 = jsonObject;
            }
        }
    }

    private final void a(Disposable disposable, String str) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        a(str);
        ((Map) ZeusTransformUtils.preCheckCast(this.f1698b, Map.class, "com.byted.broadcast.lite")).put(str, disposable2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(String str) {
        Disposable disposable = (Disposable) ZeusTransformUtils.preCheckCast(this.f1698b.get(str), Disposable.class, "com.byted.broadcast.lite");
        if (disposable != null) {
            disposable.dispose();
        }
    }

    private final void c() {
        synchronized (this) {
            ConcurrentHashMap<String, Disposable> concurrentHashMap = this.f1698b;
            Collection<Disposable> values = concurrentHashMap.values();
            l.b(values, "values");
            Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(values, Iterable.class, "com.byted.broadcast.lite")).iterator();
            while (it.hasNext()) {
                ((Disposable) ZeusTransformUtils.preCheckCast(it.next(), Disposable.class, "com.byted.broadcast.lite")).dispose();
            }
            concurrentHashMap.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(String str) {
        b bVar = f;
        int a2 = b.a(bVar, this.d + ':' + str, 0L, 2, null);
        com.bytedance.android.annie.service.setting.d<Integer> dVar = com.bytedance.android.annie.service.setting.a.p;
        l.b(dVar, "AnnieConfigSettingKeys.L…SEND_SUBSCRIBER_THRESHOLD");
        Integer a3 = dVar.a();
        l.b(a3, "AnnieConfigSettingKeys.L…UBSCRIBER_THRESHOLD.value");
        if (l.a(a2, ((Number) ZeusTransformUtils.preCheckCast(a3, Number.class, "com.byted.broadcast.lite")).intValue()) > 0) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("total_count", a2);
            Iterator it = ((Map) ZeusTransformUtils.preCheckCast(bVar.d(), Map.class, "com.byted.broadcast.lite")).entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite");
                if (((AtomicInteger) ZeusTransformUtils.preCheckCast(entry.getValue(), AtomicInteger.class, "com.byted.broadcast.lite")).get() > 0) {
                    jSONObject.put((String) ZeusTransformUtils.preCheckCast(entry.getKey(), String.class, "com.byted.broadcast.lite"), ((AtomicInteger) ZeusTransformUtils.preCheckCast(entry.getValue(), AtomicInteger.class, "com.byted.broadcast.lite")).get());
                }
            }
            ((IHybridMonitor) ZeusTransformUtils.preCheckCast(AnnieServiceCenter.f1689a.a(IHybridMonitor.class), IHybridMonitor.class, "com.byted.broadcast.lite")).a(null, "hybrid_state_observe_monitor", this.d, null, null, jSONObject, null, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/annie/service/data/DataProviderService$UpdateStateObserveMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/google/gson/JsonObject;", "(Lcom/bytedance/android/annie/service/data/DataProviderService;)V", "invoke", "param", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class c extends com.bytedance.ies.web.jsbridge2.f<JsonObject, JsonObject> {
        public c() {
        }

        public /* synthetic */ Object invoke(Object obj, com.bytedance.ies.web.jsbridge2.g gVar) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public JsonObject a(JsonObject jsonObject, com.bytedance.ies.web.jsbridge2.g gVar) {
            JsonArray asJsonArray;
            JsonArray asJsonArray2;
            l.d(jsonObject, "param");
            l.d(gVar, "context");
            JsonObject jsonObject2 = new JsonObject();
            JsonElement jsonElement = jsonObject.get("register");
            if (jsonElement != null && (asJsonArray2 = jsonElement.getAsJsonArray()) != null) {
                Iterator it = ((Iterable) ZeusTransformUtils.preCheckCast(asJsonArray2, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it.hasNext()) {
                    JsonElement jsonElement2 = (JsonElement) ZeusTransformUtils.preCheckCast(it.next(), JsonElement.class, "com.byted.broadcast.lite");
                    l.b(jsonElement2, "keyElement");
                    String asString = jsonElement2.getAsString();
                    if (asString != null) {
                        DataProviderService dataProviderService = DataProviderService.this;
                        JSONArray jSONArray = new JSONArray();
                        jSONArray.put(asString);
                        dataProviderService.a(jSONArray, jsonObject2);
                    }
                }
            }
            JsonElement jsonElement3 = jsonObject.get("unregister");
            if (jsonElement3 != null && (asJsonArray = jsonElement3.getAsJsonArray()) != null) {
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(asJsonArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    JsonElement jsonElement4 = (JsonElement) ZeusTransformUtils.preCheckCast(it2.next(), JsonElement.class, "com.byted.broadcast.lite");
                    l.b(jsonElement4, "keyElement");
                    String asString2 = jsonElement4.getAsString();
                    if (asString2 != null) {
                        DataProviderService.this.a(asString2);
                    }
                }
            }
            return jsonObject2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DataProviderService.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0014\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0007J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0007R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, d2 = {"Lcom/bytedance/android/annie/service/data/DataProviderService$ImitateRedisEngine;", "", "()V", "mainExecutor", "Landroid/os/Handler;", "getMainExecutor", "()Landroid/os/Handler;", "mainExecutor$delegate", "Lkotlin/Lazy;", "subscriberMonitor", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Ljava/util/concurrent/atomic/AtomicInteger;", "getSubscriberMonitor", "()Ljava/util/concurrent/ConcurrentHashMap;", "totalCount", "getTotalCount", "()Ljava/util/concurrent/atomic/AtomicInteger;", "members", "set", "", "key", "timeToLive", "", "annie_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.annie.service.d.a$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private final ConcurrentHashMap<String, AtomicInteger> f1700a = new ConcurrentHashMap<>();

        /* renamed from: b, reason: collision with root package name */
        private final AtomicInteger f1701b = new AtomicInteger();

        /* renamed from: c, reason: collision with root package name */
        private final kotlin.g f1702c = kotlin.h.a((Function0) ZeusTransformUtils.preCheckCast(a.f1703a, Function0.class, "com.byted.broadcast.lite"));

        public final Handler c() {
            return (Handler) ZeusTransformUtils.preCheckCast(this.f1702c.a(), Handler.class, "com.byted.broadcast.lite");
        }

        public final ConcurrentHashMap<String, AtomicInteger> a() {
            return this.f1700a;
        }

        /* renamed from: b, reason: from getter */
        public final AtomicInteger getF1701b() {
            return this.f1701b;
        }

        /* compiled from: DataProviderService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Landroid/os/Handler;", "invoke"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.d.a$b$a */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class a extends m implements Function0<Handler> {

            /* renamed from: a, reason: collision with root package name */
            public static final a f1703a = new a();

            a() {
                super(0);
            }

            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Handler invoke() {
                return new Handler(Looper.getMainLooper());
            }
        }

        public static /* synthetic */ int a(b bVar, String str, long j, int i, Object obj) {
            if ((i & 2) != 0) {
                j = PushUIConfigWrapper.dismissTime;
            }
            return bVar.a(str, j);
        }

        public final int a(String str, long j) {
            l.d(str, "key");
            this.f1700a.putIfAbsent(str, new AtomicInteger());
            AtomicInteger atomicInteger = (AtomicInteger) ZeusTransformUtils.preCheckCast(this.f1700a.get(str), AtomicInteger.class, "com.byted.broadcast.lite");
            if (atomicInteger == null) {
                atomicInteger = new AtomicInteger();
                ((Map) ZeusTransformUtils.preCheckCast(this.f1700a, Map.class, "com.byted.broadcast.lite")).put(str, atomicInteger);
            }
            atomicInteger.incrementAndGet();
            c().postDelayed((Runnable) ZeusTransformUtils.preCheckCast(new RunnableC0063b(str), Runnable.class, "com.byted.broadcast.lite"), j);
            return this.f1701b.incrementAndGet();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: DataProviderService.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "run"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.annie.service.d.a$b$b, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class RunnableC0063b implements Runnable {

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ String f1705b;

            RunnableC0063b(String str) {
                this.f1705b = str;
            }

            @Override // java.lang.Runnable
            public final void run() {
                b.this.getF1701b().decrementAndGet();
                AtomicInteger atomicInteger = (AtomicInteger) ZeusTransformUtils.preCheckCast(b.this.a().get(this.f1705b), AtomicInteger.class, "com.byted.broadcast.lite");
                if (atomicInteger != null) {
                    atomicInteger.decrementAndGet();
                }
            }
        }

        public final ConcurrentHashMap<String, AtomicInteger> d() {
            return this.f1700a;
        }
    }
}
