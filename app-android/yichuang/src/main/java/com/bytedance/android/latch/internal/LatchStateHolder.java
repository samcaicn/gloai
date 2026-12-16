package com.bytedance.android.latch.internal;

import com.bytedance.android.latch.internal.LatchProcessImpl;
import com.bytedance.android.latch.internal.jsb.MethodListenerStore;
import com.bytedance.android.latch.internal.util.DisposableWrapper;
import com.bytedance.android.latch.internal.util.LatchException;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.Maybe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.j;
import kotlin.d.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import kotlin.t;
import org.json.JSONObject;

/* compiled from: LatchStateHolder.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u00019BK\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005¢\u0006\u0002\u0010\rJ\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001a0&J\b\u0010'\u001a\u00020\u0006H\u0014J\u0010\u0010(\u001a\u00020\u00062\u0006\u0010)\u001a\u00020*H\u0002J\u0010\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u001aH\u0002J\u0014\u0010-\u001a\u00020\u00062\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005J\u000e\u0010-\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u001aJ\u0016\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u0002022\u0006\u00103\u001a\u00020\"J\u0018\u00104\u001a\u0002052\u0006\u00106\u001a\u00020\u00102\u0006\u00107\u001a\u00020\u001aH\u0002J\f\u00108\u001a\u000205*\u00020\u001aH\u0002R2\u0010\u000e\u001a&\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010 \u0011*\u0012\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u0010\u0018\u00010\u00120\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00128F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001a0\u001a0\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001f\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u001a0\u001a0\u001e¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0018\u0010!\u001a\u00020\"*\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006:"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchStateHolder;", "Lcom/bytedance/android/latch/internal/util/DisposableWrapper;", "methodListenerStore", "Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;", "jsEvaluationFinishCallback", "Lkotlin/Function0;", "", "allFinishCallback", "errorCallback", "Lkotlin/Function1;", "Lcom/bytedance/android/latch/internal/util/LatchException;", "currentState", "Lcom/bytedance/android/latch/internal/LatchProcessImpl$State;", "(Lcom/bytedance/android/latch/internal/jsb/MethodListenerStore;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "_jsbPaths", "", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "kotlin.jvm.PlatformType", "", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "jsbPaths", "getJsbPaths", "()Ljava/util/Set;", "jsonValueSubject", "Lio/reactivex/subjects/BehaviorSubject;", "Lorg/json/JSONObject;", "unresolvedPromiseCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "valueUpdateBus", "Lio/reactivex/subjects/PublishSubject;", "getValueUpdateBus", "()Lio/reactivex/subjects/PublishSubject;", "jsbCallbackId", "", "getJsbCallbackId", "(Lorg/json/JSONObject;)Ljava/lang/String;", "currentJsonValue", "Lio/reactivex/Maybe;", "disposeActual", "handleFlatResult", "flatValue", "", "handleStructResult", "struct", "jsFunctionReturned", "action", "returnValue", "onJsError", "code", "", "message", "tryRegisterMethodListener", "", "jsonPath", "jsonObject", "isJsbPromise", "JsonPath", "lib_release"}, k = 1, mv = {1, 1, 16})
/* renamed from: com.bytedance.android.latch.internal.d, reason: from Kotlin metadata */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class LatchStateHolder extends DisposableWrapper {

    /* renamed from: a, reason: collision with root package name */
    private final CompositeDisposable f2095a;

    /* renamed from: b, reason: collision with root package name */
    private final BehaviorSubject<JSONObject> f2096b;

    /* renamed from: c, reason: collision with root package name */
    private final AtomicInteger f2097c;
    private final PublishSubject<JSONObject> d;
    private final Set<a> e;
    private final MethodListenerStore f;
    private final Function0<ab> g;
    private final Function0<ab> h;
    private final Function1<LatchException, ab> i;
    private final Function0<LatchProcessImpl.b> j;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchStateHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006H\n¢\u0006\u0002\b\b"}, d2 = {"walk", "", "Lorg/json/JSONObject;", "parentPath", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "consume", "Lkotlin/Function2;", "", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.d$b */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class b extends m implements Function3<JSONObject, a, Function2<? super a, ? super JSONObject, ? extends Boolean>, ab> {

        /* renamed from: a, reason: collision with root package name */
        public static final b f2104a = new b();

        b() {
            super(3);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"), (a) ZeusTransformUtils.preCheckCast(obj2, a.class, "com.byted.broadcast.lite"), (Function2) ZeusTransformUtils.preCheckCast(obj3, Function2.class, "com.byted.broadcast.lite"));
            return ab.a;
        }

        public final void a(JSONObject jSONObject, a aVar, Function2<? super a, ? super JSONObject, Boolean> function2) {
            Function2<? super a, ? super JSONObject, Boolean> function22 = (Function2) ZeusTransformUtils.wrapperContextForParams(function2, Function2.class, "com.byted.broadcast.lite");
            l.d(jSONObject, "$this$walk");
            l.d(aVar, "parentPath");
            l.d(function22, "consume");
            Iterator<String> keys = jSONObject.keys();
            l.b(keys, "this.keys()");
            while (keys.hasNext()) {
                String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
                Object obj = jSONObject.get(str);
                if (!ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                    obj = null;
                }
                JSONObject jSONObject2 = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
                if (jSONObject2 != null) {
                    l.b(str, "key");
                    a aVar2 = new a(str, aVar);
                    if (!((Boolean) ZeusTransformUtils.preCheckCast(function22.invoke(aVar2, jSONObject2), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
                        a(jSONObject2, aVar2, function22);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchStateHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\n¢\u0006\u0002\b\u0006"}, d2 = {"<anonymous>", "", "jsonPath", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "jsonObject", "Lorg/json/JSONObject;", "invoke"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.d$c */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class c extends m implements Function2<a, JSONObject, Boolean> {
        c() {
            super(2);
        }

        public /* synthetic */ Object invoke(Object obj, Object obj2) {
            return Boolean.valueOf(a((a) ZeusTransformUtils.preCheckCast(obj, a.class, "com.byted.broadcast.lite"), (JSONObject) ZeusTransformUtils.preCheckCast(obj2, JSONObject.class, "com.byted.broadcast.lite")));
        }

        public final boolean a(a aVar, JSONObject jSONObject) {
            l.d(aVar, "jsonPath");
            l.d(jSONObject, "jsonObject");
            return LatchStateHolder.this.a(aVar, jSONObject);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchStateHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "it", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.d$d */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class d<T> implements Consumer<JSONObject> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function0 f2106a;

        d(Function0 function0) {
            this.f2106a = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            this.f2106a.invoke();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LatchStateHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "jsbResult", "Lorg/json/JSONObject;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.d$e */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class e<T> implements Consumer<JSONObject> {

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ a f2108b;

        e(a aVar) {
            this.f2108b = aVar;
        }

        public /* synthetic */ void accept(Object obj) {
            a((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }

        public final void a(JSONObject jSONObject) {
            a aVar = this.f2108b;
            while (!l.a(aVar, a.f2098a.a())) {
                jSONObject = com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a(aVar.getF2099b(), jSONObject)});
                aVar = aVar.getF2100c();
                if (aVar == null) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
            }
            JSONObject a2 = com.bytedance.android.latch.internal.util.b.a((n<String, ? extends Object>[]) new n[]{t.a("data", jSONObject)});
            BehaviorSubject behaviorSubject = LatchStateHolder.this.f2096b;
            Object value = LatchStateHolder.this.f2096b.getValue();
            if (value != null) {
                behaviorSubject.onNext(com.bytedance.android.latch.internal.util.b.a((JSONObject) ZeusTransformUtils.preCheckCast(value, JSONObject.class, "com.byted.broadcast.lite"), a2));
                LatchStateHolder.this.a().onNext(a2);
                if (LatchStateHolder.this.f2097c.decrementAndGet() == 0) {
                    LatchStateHolder.this.h.invoke();
                    return;
                }
                return;
            }
            throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalArgumentException("Required value was null.".toString()), Throwable.class, "com.byted.broadcast.lite"));
        }
    }

    public LatchStateHolder(MethodListenerStore methodListenerStore, Function0<ab> function0, Function0<ab> function02, Function1<? super LatchException, ab> function1, Function0<? extends LatchProcessImpl.b> function03) {
        Function0<ab> function04 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        Function0<ab> function05 = (Function0) ZeusTransformUtils.wrapperContextForParams(function02, Function0.class, "com.byted.broadcast.lite");
        Function1<LatchException, ab> function12 = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        Function0<LatchProcessImpl.b> function06 = (Function0) ZeusTransformUtils.wrapperContextForParams(function03, Function0.class, "com.byted.broadcast.lite");
        l.d(methodListenerStore, "methodListenerStore");
        l.d(function04, "jsEvaluationFinishCallback");
        l.d(function05, "allFinishCallback");
        l.d(function12, "errorCallback");
        l.d(function06, "currentState");
        this.f = methodListenerStore;
        this.g = function04;
        this.h = function05;
        this.i = function12;
        this.j = function06;
        this.f2095a = new CompositeDisposable();
        BehaviorSubject<JSONObject> create = BehaviorSubject.create();
        l.b(create, "BehaviorSubject.create<JSONObject>()");
        this.f2096b = create;
        this.f2097c = new AtomicInteger(0);
        PublishSubject<JSONObject> create2 = PublishSubject.create();
        l.b(create2, "PublishSubject.create<JSONObject>()");
        this.d = create2;
        this.e = Collections.newSetFromMap((Map) ZeusTransformUtils.preCheckCast(new ConcurrentHashMap(), Map.class, "com.byted.broadcast.lite"));
    }

    public final PublishSubject<JSONObject> a() {
        return this.d;
    }

    public final Set<a> c() {
        Set<a> set = this.e;
        l.b(set, "_jsbPaths");
        return set;
    }

    @Override // com.bytedance.android.latch.internal.util.DisposableWrapper
    public void b() {
        this.f2095a.dispose();
    }

    public final Maybe<JSONObject> d() {
        LatchProcessImpl.b bVar = (LatchProcessImpl.b) ZeusTransformUtils.preCheckCast(this.j.invoke(), LatchProcessImpl.b.class, "com.byted.broadcast.lite");
        if (ZeusTransformUtils.instanceOf(bVar, LatchProcessImpl.b.c.class)) {
            Maybe<JSONObject> error = Maybe.error((Throwable) ZeusTransformUtils.preCheckCast(new LatchException(-1003, "Script content still loading", null, 4, null), Throwable.class, "com.byted.broadcast.lite"));
            l.b(error, "Maybe.error(\n           …\"\n            )\n        )");
            return error;
        }
        if (ZeusTransformUtils.instanceOf(bVar, LatchProcessImpl.b.C0073b.class)) {
            Maybe<JSONObject> error2 = Maybe.error((Throwable) ZeusTransformUtils.preCheckCast(((LatchProcessImpl.b.C0073b) ZeusTransformUtils.preCheckCast(bVar, LatchProcessImpl.b.C0073b.class, "com.byted.broadcast.lite")).getF2082a(), Throwable.class, "com.byted.broadcast.lite"));
            l.b(error2, "Maybe.error(state.exception)");
            return error2;
        }
        Maybe<JSONObject> firstElement = this.f2096b.firstElement();
        l.b(firstElement, "jsonValueSubject.firstElement()");
        return firstElement;
    }

    public final void a(JSONObject jSONObject) {
        l.d(jSONObject, "returnValue");
        if (jSONObject.has("data")) {
            Object obj = jSONObject.get("data");
            if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                if (d((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"))) {
                    a(obj);
                } else {
                    b((JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
                }
            } else {
                l.b(obj, "result");
                a(obj);
            }
        }
        this.f2096b.onNext(jSONObject);
        this.g.invoke();
        if (this.f2097c.get() == 0) {
            this.h.invoke();
        }
    }

    public final void a(Function0<ab> function0) {
        Function0 function02 = (Function0) ZeusTransformUtils.wrapperContextForParams(function0, Function0.class, "com.byted.broadcast.lite");
        l.d(function02, "action");
        com.bytedance.android.latch.internal.util.b.a(this.f2096b.subscribe((Consumer) ZeusTransformUtils.preCheckCast(new d(function02), Consumer.class, "com.byted.broadcast.lite")), this.f2095a);
    }

    public final void a(int i, String str) {
        l.d(str, "message");
        this.i.invoke(new LatchException(-i, str, null, 4, null));
    }

    private final void b(JSONObject jSONObject) {
        b.f2104a.a(jSONObject, a.f2098a.a(), (Function2) ZeusTransformUtils.preCheckCast(new c(), Function2.class, "com.byted.broadcast.lite"));
    }

    private final void a(Object obj) {
        if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
            a(a.f2098a.a(), (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean a(a aVar, JSONObject jSONObject) {
        if (!d(jSONObject)) {
            return false;
        }
        this.f2097c.incrementAndGet();
        this.e.add(aVar);
        com.bytedance.android.latch.internal.util.b.a(this.f.a(c(jSONObject)).subscribe((Consumer) ZeusTransformUtils.preCheckCast(new e(aVar), Consumer.class, "com.byted.broadcast.lite")), this.f2095a);
        return true;
    }

    private final String c(JSONObject jSONObject) {
        String string = jSONObject.getString("__callback_id");
        l.b(string, "this.getString(\"__callback_id\")");
        return string;
    }

    private final boolean d(JSONObject jSONObject) {
        return l.a(jSONObject.optString("__type"), "jsb");
    }

    /* compiled from: LatchStateHolder.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\u0002\u0010\u0005J\t\u0010\n\u001a\u00020\u0000H\u0086\bJ\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00000\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0000¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u000e"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "", "key", "", "parent", "(Ljava/lang/String;Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;)V", "getKey", "()Ljava/lang/String;", "getParent", "()Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "requireParent", "walkBottomUp", "Lkotlin/sequences/Sequence;", "Companion", "lib_release"}, k = 1, mv = {1, 1, 16})
    /* renamed from: com.bytedance.android.latch.internal.d$a */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static final C0074a f2098a;
        private static final a d;

        /* renamed from: b, reason: collision with root package name */
        private final String f2099b;

        /* renamed from: c, reason: collision with root package name */
        private final a f2100c;

        public a(String str, a aVar) {
            l.d(str, "key");
            this.f2099b = str;
            this.f2100c = aVar;
        }

        /* renamed from: b, reason: from getter */
        public final String getF2099b() {
            return this.f2099b;
        }

        public /* synthetic */ a(String str, a aVar, int i, g gVar) {
            this(str, (i & 2) != 0 ? (a) ZeusTransformUtils.preCheckCast((Object) null, a.class, "com.byted.broadcast.lite") : aVar);
        }

        /* renamed from: c, reason: from getter */
        public final a getF2100c() {
            return this.f2100c;
        }

        /* compiled from: LatchStateHolder.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "Lkotlin/sequences/SequenceScope;", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 1, 16})
        @DebugMetadata(c = "com.bytedance.android.latch.internal.LatchStateHolder$JsonPath$walkBottomUp$1", f = "LatchStateHolder.kt", i = {0, 0}, l = {135}, m = "invokeSuspend", n = {"$this$sequence", "current"}, s = {"L$0", "L$1"})
        /* renamed from: com.bytedance.android.latch.internal.d$a$b */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        static final class b extends j implements Function2<kotlin.d.g<? super a>, kotlin.coroutines.d<? super ab>, Object> {

            /* renamed from: a, reason: collision with root package name */
            Object f2101a;

            /* renamed from: b, reason: collision with root package name */
            Object f2102b;

            /* renamed from: c, reason: collision with root package name */
            int f2103c;
            final /* synthetic */ a d;
            private kotlin.d.g e;

            /* JADX WARN: Illegal instructions before constructor call */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            b(com.bytedance.android.latch.internal.LatchStateHolder.a r3, kotlin.coroutines.d r4) {
                /*
                    r2 = this;
                    java.lang.Class<kotlin.coroutines.d> r0 = kotlin.coroutines.d.class
                    java.lang.String r1 = "com.byted.broadcast.lite"
                    java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                    kotlin.coroutines.d r4 = (kotlin.coroutines.d) r4
                    r2.d = r3
                    r3 = 2
                    r2.<init>(r3, r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.LatchStateHolder.a.b.<init>(com.bytedance.android.latch.internal.d$a, kotlin.coroutines.d):void");
            }

            public final kotlin.coroutines.d<ab> create(Object obj, kotlin.coroutines.d<?> dVar) {
                kotlin.coroutines.d dVar2 = (kotlin.coroutines.d) ZeusTransformUtils.wrapperContextForParams(dVar, kotlin.coroutines.d.class, "com.byted.broadcast.lite");
                l.d(dVar2, "completion");
                b bVar = new b(this.d, dVar2);
                bVar.e = (kotlin.d.g) ZeusTransformUtils.preCheckCast(obj, kotlin.d.g.class, "com.byted.broadcast.lite");
                return bVar;
            }

            public final Object invoke(Object obj, Object obj2) {
                return ((b) ZeusTransformUtils.preCheckCast(create(obj, (kotlin.coroutines.d) ZeusTransformUtils.preCheckCast(obj2, kotlin.coroutines.d.class, "com.byted.broadcast.lite")), b.class, "com.byted.broadcast.lite")).invokeSuspend(ab.a);
            }

            /* JADX WARN: Removed duplicated region for block: B:7:0x0039  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0050 -> B:5:0x0053). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r7) {
                /*
                    r6 = this;
                    java.lang.Object r0 = kotlin.coroutines.a.b.a()
                    int r1 = r6.f2103c
                    r2 = 1
                    if (r1 == 0) goto L2e
                    if (r1 != r2) goto L26
                    java.lang.Object r1 = r6.f2102b
                    java.lang.Class<com.bytedance.android.latch.internal.d$a> r3 = com.bytedance.android.latch.internal.LatchStateHolder.a.class
                    java.lang.String r4 = "com.byted.broadcast.lite"
                    java.lang.Object r1 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r1, r3, r4)
                    com.bytedance.android.latch.internal.d$a r1 = (com.bytedance.android.latch.internal.LatchStateHolder.a) r1
                    java.lang.Object r3 = r6.f2101a
                    java.lang.Class<kotlin.d.g> r5 = kotlin.d.g.class
                    java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r5, r4)
                    kotlin.d.g r3 = (kotlin.d.g) r3
                    kotlin.p.a(r7)
                    r7 = r6
                    goto L53
                L26:
                    java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r7.<init>(r0)
                    throw r7
                L2e:
                    kotlin.p.a(r7)
                    kotlin.d.g r7 = r6.e
                    com.bytedance.android.latch.internal.d$a r1 = r6.d
                    r3 = r7
                    r7 = r6
                L37:
                    if (r1 == 0) goto L58
                    com.bytedance.android.latch.internal.d$a$a r4 = com.bytedance.android.latch.internal.LatchStateHolder.a.f2098a
                    com.bytedance.android.latch.internal.d$a r4 = r4.a()
                    boolean r4 = kotlin.jvm.internal.l.a(r1, r4)
                    r4 = r4 ^ r2
                    if (r4 == 0) goto L58
                    r7.f2101a = r3
                    r7.f2102b = r1
                    r7.f2103c = r2
                    java.lang.Object r4 = r3.a(r1, r7)
                    if (r4 != r0) goto L53
                    return r0
                L53:
                    com.bytedance.android.latch.internal.d$a r1 = r1.getF2100c()
                    goto L37
                L58:
                    kotlin.ab r7 = kotlin.ab.a
                    return r7
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.latch.internal.LatchStateHolder.a.b.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public final kotlin.d.e<a> a() {
            return h.a((Function2) ZeusTransformUtils.preCheckCast(new b(this, null), Function2.class, "com.byted.broadcast.lite"));
        }

        /* compiled from: LatchStateHolder.kt */
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath$Companion;", "", "()V", "Root", "Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "getRoot", "()Lcom/bytedance/android/latch/internal/LatchStateHolder$JsonPath;", "lib_release"}, k = 1, mv = {1, 1, 16})
        /* renamed from: com.bytedance.android.latch.internal.d$a$a, reason: collision with other inner class name */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
        public static final class C0074a {
            private C0074a() {
            }

            public /* synthetic */ C0074a(g gVar) {
                this();
            }

            public final a a() {
                return a.d;
            }
        }

        static {
            g gVar = null;
            f2098a = new C0074a(gVar);
            d = new a("__root", gVar, 2, gVar);
        }
    }
}
