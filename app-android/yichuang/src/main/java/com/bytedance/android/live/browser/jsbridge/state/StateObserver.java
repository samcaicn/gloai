package com.bytedance.android.live.browser.jsbridge.state;

import android.net.Uri;
import com.bytedance.android.live.browser.BrowserServiceImpl;
import com.bytedance.android.live.browser.aa;
import com.bytedance.android.live.browser.jsbridge.IJsBridgeManager;
import com.bytedance.android.live.browser.jsbridge.IStateObservingService;
import com.bytedance.ies.web.jsbridge2.f;
import com.bytedance.ies.web.jsbridge2.g;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.collections.s;
import kotlin.e.n;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.o;
import kotlin.p;
import org.json.JSONArray;

/* compiled from: StateObserver.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0016\u001a\u00020\u0004H\u0002J\b\u0010\u0017\u001a\u00020\u0013H\u0002J0\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u001a2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u0014H\u0016J(\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\t2\u0016\u0010\u0011\u001a\u0012\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00130\u0012j\u0002`\u0014H\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\u0014\u0010\u001d\u001a\u00020\u0013*\u00020\n2\u0006\u0010\u001e\u001a\u00020\tH\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001e\u0010\u000b\u001a\u00020\f8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0012j\u0004\u0018\u0001`\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/StateObserver;", "Lcom/bytedance/android/live/browser/jsbridge/IStateObservingService$IStateObserver;", "()V", "currentStates", "Lcom/google/gson/JsonObject;", "getCurrentStates", "()Lcom/google/gson/JsonObject;", "disposableMap", "Ljava/util/concurrent/ConcurrentHashMap;", "", "Lio/reactivex/disposables/Disposable;", "stateObservingService", "Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "getStateObservingService", "()Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;", "setStateObservingService", "(Lcom/bytedance/android/live/browser/jsbridge/state/StateObservingService;)V", "stateSubscriber", "Lkotlin/Function1;", "", "Lcom/bytedance/android/live/browser/jsbridge/StateSubscriber;", "url", "createCurrentStates", "disposeAll", "observeWith", "jsBridgeManager", "Lcom/bytedance/android/live/browser/jsbridge/IJsBridgeManager;", "refreshObservingStates", "release", "register", "key", "UpdateStateObserveMethod", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.live.browser.jsbridge.h.e, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class StateObserver implements IStateObservingService.c {

    /* renamed from: a, reason: collision with root package name */
    @Inject
    public StateObservingService f2689a;

    /* renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, Disposable> f2690b = new ConcurrentHashMap<>();

    /* renamed from: c, reason: collision with root package name */
    private String f2691c = "";
    private Function1<? super String, ab> d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: StateObserver.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$refreshObservingStates$3$2$2$1", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$$special$$inlined$let$lambda$1", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.e$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b<T> implements Consumer<JsonElement> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ IStateObservingService.a f2699a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ StateObserver f2700b;

        /* renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function1 f2701c;

        b(IStateObservingService.a aVar, StateObserver stateObserver, Function1 function1) {
            IStateObservingService.a aVar2 = (IStateObservingService.a) ZeusTransformUtils.wrapperContextForParams(aVar, IStateObservingService.a.class, "com.byted.broadcast.lite");
            Function1 function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
            this.f2699a = aVar2;
            this.f2700b = stateObserver;
            this.f2701c = function12;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
        }

        public final void a(JsonElement jsonElement) {
            Function1 function1 = this.f2701c;
            JsonObject jsonObject = new JsonObject();
            JsonObject jsonObject2 = new JsonObject();
            jsonObject2.add(this.f2699a.a(), jsonElement);
            jsonObject.add("updateProps", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite"));
            function1.invoke(aa.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonObject, JsonElement.class, "com.byted.broadcast.lite")));
        }
    }

    public StateObserver() {
        BrowserServiceImpl.INSTANCE.a().d().a(this);
    }

    public static final /* synthetic */ void a(StateObserver stateObserver, Disposable disposable, String str) {
        stateObserver.a((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"), str);
    }

    public final StateObservingService c() {
        StateObservingService stateObservingService = this.f2689a;
        if (stateObservingService == null) {
            l.c("stateObservingService");
        }
        return stateObservingService;
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.c
    public JsonObject a() {
        return d();
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.c
    public void a(String str, IJsBridgeManager iJsBridgeManager, Function1<? super String, ab> function1) {
        IJsBridgeManager iJsBridgeManager2 = (IJsBridgeManager) ZeusTransformUtils.wrapperContextForParams(iJsBridgeManager, IJsBridgeManager.class, "com.byted.broadcast.lite");
        Function1<? super String, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(str, "url");
        l.d(iJsBridgeManager2, "jsBridgeManager");
        l.d(function12, "stateSubscriber");
        this.f2691c = str;
        e();
        a(str, function12);
        iJsBridgeManager2.a("__updateStateObserve", (f) ZeusTransformUtils.preCheckCast(new a(), f.class, "com.byted.broadcast.lite"));
    }

    @Override // com.bytedance.android.live.browser.jsbridge.IStateObservingService.c
    public void b() {
        e();
    }

    private final void a(String str, Function1<? super String, ab> function1) {
        Object f;
        String queryParameter;
        Object f2;
        Object f3;
        Function1<? super String, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        this.d = function12;
        try {
            o.a aVar = o.a;
            f = o.f(Uri.parse(str));
        } catch (Throwable th) {
            o.a aVar2 = o.a;
            f = o.f(p.a(th));
        }
        if (o.b(f)) {
            f = null;
        }
        Uri uri = (Uri) ZeusTransformUtils.preCheckCast(f, Uri.class, "com.byted.broadcast.lite");
        if (uri == null || (queryParameter = uri.getQueryParameter("initialProps")) == null) {
            return;
        }
        try {
            o.a aVar3 = o.a;
            f2 = o.f(new JSONArray(queryParameter));
        } catch (Throwable th2) {
            o.a aVar4 = o.a;
            f2 = o.f(p.a(th2));
        }
        if (o.b(f2)) {
            f2 = null;
        }
        JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(f2, JSONArray.class, "com.byted.broadcast.lite");
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    o.a aVar5 = o.a;
                    f3 = o.f(jSONArray.getString(i));
                } catch (Throwable th3) {
                    o.a aVar6 = o.a;
                    f3 = o.f(p.a(th3));
                }
                if (o.b(f3)) {
                    f3 = null;
                }
                String str2 = (String) ZeusTransformUtils.preCheckCast(f3, String.class, "com.byted.broadcast.lite");
                if (str2 != null) {
                    StateObservingService stateObservingService = this.f2689a;
                    if (stateObservingService == null) {
                        l.c("stateObservingService");
                    }
                    IStateObservingService.b bVar = (IStateObservingService.b) ZeusTransformUtils.preCheckCast(stateObservingService.a().get(str2), IStateObservingService.b.class, "com.byted.broadcast.lite");
                    if (bVar != null) {
                        if (!ZeusTransformUtils.instanceOf(bVar, IStateObservingService.a.class)) {
                            bVar = null;
                        }
                        IStateObservingService.a aVar7 = (IStateObservingService.a) ZeusTransformUtils.preCheckCast(bVar, IStateObservingService.a.class, "com.byted.broadcast.lite");
                        if (aVar7 != null) {
                            Disposable subscribe = aVar7.a((JsonObject) null).observeOn(AndroidSchedulers.mainThread()).onErrorReturnItem(new JsonObject()).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(aVar7, this, function12), Consumer.class, "com.byted.broadcast.lite"));
                            l.b(subscribe, "state.observe(null)\n    …                        }");
                            a(subscribe, aVar7.a());
                        }
                    }
                }
            }
        }
    }

    private final JsonObject d() {
        Object f;
        String queryParameter;
        Object f2;
        String str = this.f2691c;
        if (!(!n.a((CharSequence) ZeusTransformUtils.preCheckCast(str, CharSequence.class, "com.byted.broadcast.lite")))) {
            str = null;
        }
        if (str != null) {
            try {
                o.a aVar = o.a;
                f = o.f(Uri.parse(str));
            } catch (Throwable th) {
                o.a aVar2 = o.a;
                f = o.f(p.a(th));
            }
            if (o.b(f)) {
                f = null;
            }
            Uri uri = (Uri) ZeusTransformUtils.preCheckCast(f, Uri.class, "com.byted.broadcast.lite");
            if (uri != null && (queryParameter = uri.getQueryParameter("initialProps")) != null) {
                try {
                    o.a aVar3 = o.a;
                    f2 = o.f(new JSONArray(queryParameter));
                } catch (Throwable th2) {
                    o.a aVar4 = o.a;
                    f2 = o.f(p.a(th2));
                }
                JSONArray jSONArray = (JSONArray) ZeusTransformUtils.preCheckCast(o.b(f2) ? null : f2, JSONArray.class, "com.byted.broadcast.lite");
                if (jSONArray != null) {
                    JsonObject jsonObject = new JsonObject();
                    int length = jSONArray.length();
                    for (int i = 0; i < length; i++) {
                        String string = jSONArray.getString(i);
                        l.b(string, "keyStr");
                        List b2 = n.b((CharSequence) ZeusTransformUtils.preCheckCast(string, CharSequence.class, "com.byted.broadcast.lite"), new String[]{":"}, false, 0, 6, (Object) null);
                        String str2 = ((Collection) ZeusTransformUtils.preCheckCast(b2, Collection.class, "com.byted.broadcast.lite")).isEmpty() ^ true ? (String) ZeusTransformUtils.preCheckCast(b2.get(0), String.class, "com.byted.broadcast.lite") : "";
                        JsonArray jsonArray = new JsonArray();
                        if (b2.size() > 1) {
                            int i2 = 0;
                            for (Object obj : (Iterable) ZeusTransformUtils.preCheckCast(b2, Iterable.class, "com.byted.broadcast.lite")) {
                                int i3 = i2 + 1;
                                if (i2 < 0) {
                                    s.b();
                                }
                                String str3 = (String) ZeusTransformUtils.preCheckCast(obj, String.class, "com.byted.broadcast.lite");
                                if (i2 != 0) {
                                    jsonArray.add(str3);
                                }
                                i2 = i3;
                            }
                        }
                        StateObservingService stateObservingService = this.f2689a;
                        if (stateObservingService == null) {
                            l.c("stateObservingService");
                        }
                        IStateObservingService.b bVar = (IStateObservingService.b) ZeusTransformUtils.preCheckCast(stateObservingService.a().get(str2), IStateObservingService.b.class, "com.byted.broadcast.lite");
                        if (bVar != null) {
                            jsonObject.add(bVar.a(), bVar.a((JsonElement) ZeusTransformUtils.preCheckCast(jsonArray, JsonElement.class, "com.byted.broadcast.lite")));
                        }
                    }
                    return jsonObject;
                }
            }
        }
        return new JsonObject();
    }

    private final void a(Disposable disposable, String str) {
        ((Map) ZeusTransformUtils.preCheckCast(this.f2690b, Map.class, "com.byted.broadcast.lite")).put(str, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
    }

    private final void e() {
        synchronized (this) {
            ConcurrentHashMap<String, Disposable> concurrentHashMap = this.f2690b;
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
    /* compiled from: StateObserver.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0082\u0004\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\u0096\u0002¨\u0006\b"}, d2 = {"Lcom/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod;", "Lcom/bytedance/ies/web/jsbridge2/BaseStatelessMethod;", "Lcom/google/gson/JsonObject;", "(Lcom/bytedance/android/live/browser/jsbridge/state/StateObserver;)V", "invoke", "param", "context", "Lcom/bytedance/ies/web/jsbridge2/CallContext;", "livehybrid-impl_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.live.browser.jsbridge.h.e$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public final class a extends f<JsonObject, JsonObject> {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: StateObserver.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$invoke$1$1$1$3", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$$special$$inlined$let$lambda$1", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$$special$$inlined$forEach$lambda$1"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.h.e$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0087a<T> implements Consumer<JsonElement> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f2693a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ a f2694b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ JsonObject f2695c;

            C0087a(String str, a aVar, JsonObject jsonObject) {
                this.f2693a = str;
                this.f2694b = aVar;
                this.f2695c = jsonObject;
            }

            public /* synthetic */ void accept(Object obj) {
                a((JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
            }

            public final void a(JsonElement jsonElement) {
                Function1 function1 = StateObserver.this.d;
                if (function1 != null) {
                    JsonObject jsonObject = new JsonObject();
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.add(this.f2693a, jsonElement);
                    jsonObject.add("updateProps", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite"));
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: StateObserver.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0004\n\u0002\b\u0005\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005¨\u0006\b"}, d2 = {"<anonymous>", "", "it", "Lcom/google/gson/JsonElement;", "kotlin.jvm.PlatformType", "accept", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$invoke$1$2$1$3", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$$special$$inlined$forEach$lambda$2", "com/bytedance/android/live/browser/jsbridge/state/StateObserver$UpdateStateObserveMethod$$special$$inlined$let$lambda$2"}, k = 3, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.live.browser.jsbridge.h.e$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class b<T> implements Consumer<JsonElement> {

            /* renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f2696a;

            /* renamed from: b, reason: collision with root package name */
            final /* synthetic */ JsonObject f2697b;

            /* renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f2698c;
            final /* synthetic */ JsonObject d;

            b(String str, JsonObject jsonObject, a aVar, JsonObject jsonObject2) {
                this.f2696a = str;
                this.f2697b = jsonObject;
                this.f2698c = aVar;
                this.d = jsonObject2;
            }

            public /* synthetic */ void accept(Object obj) {
                a((JsonElement) ZeusTransformUtils.preCheckCast(obj, JsonElement.class, "com.byted.broadcast.lite"));
            }

            public final void a(JsonElement jsonElement) {
                Function1 function1 = StateObserver.this.d;
                if (function1 != null) {
                    JsonObject jsonObject = new JsonObject();
                    JsonObject jsonObject2 = new JsonObject();
                    jsonObject2.add(this.f2696a, jsonElement);
                    jsonObject.add("updateProps", (JsonElement) ZeusTransformUtils.preCheckCast(jsonObject2, JsonElement.class, "com.byted.broadcast.lite"));
                }
            }
        }

        public a() {
        }

        public /* synthetic */ Object invoke(Object obj, g gVar) {
            return a((JsonObject) ZeusTransformUtils.preCheckCast(obj, JsonObject.class, "com.byted.broadcast.lite"), gVar);
        }

        public JsonObject a(JsonObject jsonObject, g gVar) {
            JsonArray asJsonArray;
            Disposable disposable;
            JsonObject asJsonObject;
            Observable<JsonElement> a2;
            Observable observeOn;
            Disposable subscribe;
            JsonArray asJsonArray2;
            IStateObservingService.b bVar;
            Observable<JsonElement> a3;
            Observable observeOn2;
            Disposable subscribe2;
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
                    if (asString != null && (bVar = (IStateObservingService.b) ZeusTransformUtils.preCheckCast(StateObserver.this.c().a().get(asString), IStateObservingService.b.class, "com.byted.broadcast.lite")) != null) {
                        jsonObject2.add(bVar.a(), bVar.a((JsonElement) ZeusTransformUtils.preCheckCast(new JsonArray(), JsonElement.class, "com.byted.broadcast.lite")));
                        if (bVar != null) {
                            if (!ZeusTransformUtils.instanceOf(bVar, IStateObservingService.a.class)) {
                                bVar = null;
                            }
                            IStateObservingService.a aVar = (IStateObservingService.a) ZeusTransformUtils.preCheckCast(bVar, IStateObservingService.a.class, "com.byted.broadcast.lite");
                            if (aVar != null && (a3 = aVar.a((JsonObject) null)) != null && (observeOn2 = a3.observeOn(AndroidSchedulers.mainThread())) != null && (subscribe2 = observeOn2.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new C0087a(asString, this, jsonObject2), Consumer.class, "com.byted.broadcast.lite"))) != null) {
                                StateObserver.a(StateObserver.this, subscribe2, asString);
                            }
                        }
                    }
                }
            }
            JsonElement jsonElement3 = jsonObject.get("registerWithParams");
            if (jsonElement3 != null && (asJsonObject = jsonElement3.getAsJsonObject()) != null) {
                Set keySet = asJsonObject.keySet();
                l.b(keySet, "job.keySet()");
                Iterator it2 = ((Iterable) ZeusTransformUtils.preCheckCast(keySet, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it2.hasNext()) {
                    String str = (String) ZeusTransformUtils.preCheckCast(it2.next(), String.class, "com.byted.broadcast.lite");
                    IStateObservingService.b bVar2 = (IStateObservingService.b) ZeusTransformUtils.preCheckCast(StateObserver.this.c().a().get(str), IStateObservingService.b.class, "com.byted.broadcast.lite");
                    if (bVar2 != null) {
                        jsonObject2.add(bVar2.a(), bVar2.a((JsonElement) ZeusTransformUtils.preCheckCast(new JsonArray(), JsonElement.class, "com.byted.broadcast.lite")));
                        if (bVar2 != null) {
                            if (!ZeusTransformUtils.instanceOf(bVar2, IStateObservingService.a.class)) {
                                bVar2 = null;
                            }
                            IStateObservingService.a aVar2 = (IStateObservingService.a) ZeusTransformUtils.preCheckCast(bVar2, IStateObservingService.a.class, "com.byted.broadcast.lite");
                            if (aVar2 != null && (a2 = aVar2.a(asJsonObject.getAsJsonObject(str))) != null && (observeOn = a2.observeOn(AndroidSchedulers.mainThread())) != null && (subscribe = observeOn.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new b(str, asJsonObject, this, jsonObject2), Consumer.class, "com.byted.broadcast.lite"))) != null) {
                                StateObserver stateObserver = StateObserver.this;
                                l.b(str, "key");
                                StateObserver.a(stateObserver, subscribe, str);
                            }
                        }
                    }
                }
            }
            JsonElement jsonElement4 = jsonObject.get("unregister");
            if (jsonElement4 != null && (asJsonArray = jsonElement4.getAsJsonArray()) != null) {
                Iterator it3 = ((Iterable) ZeusTransformUtils.preCheckCast(asJsonArray, Iterable.class, "com.byted.broadcast.lite")).iterator();
                while (it3.hasNext()) {
                    JsonElement jsonElement5 = (JsonElement) ZeusTransformUtils.preCheckCast(it3.next(), JsonElement.class, "com.byted.broadcast.lite");
                    l.b(jsonElement5, "keyElement");
                    String asString2 = jsonElement5.getAsString();
                    if (asString2 != null && (disposable = (Disposable) ZeusTransformUtils.preCheckCast(StateObserver.this.f2690b.get(asString2), Disposable.class, "com.byted.broadcast.lite")) != null) {
                        disposable.dispose();
                    }
                }
            }
            return jsonObject2;
        }
    }
}
