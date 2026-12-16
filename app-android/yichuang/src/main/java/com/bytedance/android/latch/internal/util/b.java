package com.bytedance.android.latch.internal.util;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.d.e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.m;
import kotlin.n;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: ext.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000l\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u001a9\u0010\u0000\u001a\u00020\u00012*\u0010\u0002\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00040\u0003\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0000¢\u0006\u0002\u0010\u0007\u001aP\u0010\b\u001a\u00020\t\"\b\b\u0000\u0010\n*\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\f2-\u0010\r\u001a)\u0012\u001f\u0012\u001d\u0012\u0004\u0012\u0002H\n\u0012\u0004\u0012\u00020\t0\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\t0\u000eH\u0080\b\u001a\u0013\u0010\u0012\u001a\u00020\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u0005H\u0080\b\u001a6\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00162\u0018\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00050\u00040\u0018H\u0080\b\u0082\u0002\b\n\u0006\b\u0000\u001a\u0002\u0010\u0001\u001a\u0014\u0010\u001a\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u0001H\u0000\u001a#\u0010\u001c\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u001d*\u0002H\n2\u0006\u0010\u001e\u001a\u00020\u001fH\u0000¢\u0006\u0002\u0010 \u001a\"\u0010!\u001a\u0002H\n\"\b\b\u0000\u0010\n*\u00020\u0006*\b\u0012\u0004\u0012\u0002H\n0\"H\u0080\b¢\u0006\u0002\u0010#\u001a\u0018\u0010$\u001a\u00020%\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0&H\u0000\u001a\u0018\u0010$\u001a\u00020%\"\u0004\b\u0000\u0010\n*\b\u0012\u0004\u0012\u0002H\n0'H\u0000¨\u0006("}, d2 = {"JSONObject", "Lorg/json/JSONObject;", "pairs", "", "Lkotlin/Pair;", "", "", "([Lkotlin/Pair;)Lorg/json/JSONObject;", "asyncWithEmitter", "", "T", "emitter", "Lio/reactivex/SingleEmitter;", "action", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "onSuccess", "js", "script", "latchCheck", "condition", "", "getMessage", "Lkotlin/Function0;", "", "merge", "other", "registerTo", "Lio/reactivex/disposables/Disposable;", "compositeDisposable", "Lio/reactivex/disposables/CompositeDisposable;", "(Lio/reactivex/disposables/Disposable;Lio/reactivex/disposables/CompositeDisposable;)Lio/reactivex/disposables/Disposable;", "requireValue", "Lio/reactivex/subjects/BehaviorSubject;", "(Lio/reactivex/subjects/BehaviorSubject;)Ljava/lang/Object;", "toJSONArray", "Lorg/json/JSONArray;", "", "Lkotlin/sequences/Sequence;", "lib_release"}, k = 2, mv = {1, 1, 16})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class b {
    public static final <T extends Disposable> T a(T t, CompositeDisposable compositeDisposable) {
        T t2 = (T) ZeusTransformUtils.wrapperContextForParams(t, Disposable.class, "com.byted.broadcast.lite");
        l.d(t2, "$this$registerTo");
        l.d(compositeDisposable, "compositeDisposable");
        compositeDisposable.add(t2);
        return t2;
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* compiled from: ext.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"<anonymous>", "", "T", "", "it", "invoke", "(Ljava/lang/Object;)V"}, k = 3, mv = {1, 1, 16})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    public static final class a<T> extends m implements Function1<T, ab> {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ SingleEmitter f2066a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SingleEmitter singleEmitter) {
            super(1);
            this.f2066a = (SingleEmitter) ZeusTransformUtils.wrapperContextForParams(singleEmitter, SingleEmitter.class, "com.byted.broadcast.lite");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ Object invoke(Object obj) {
            a(obj);
            return ab.a;
        }

        public final void a(T t) {
            l.d(t, "it");
            this.f2066a.onSuccess(t);
        }
    }

    public static final JSONObject a(n<String, ? extends Object>... nVarArr) {
        l.d(nVarArr, "pairs");
        JSONObject jSONObject = new JSONObject();
        for (n<String, ? extends Object> nVar : nVarArr) {
            jSONObject.put((String) ZeusTransformUtils.preCheckCast(nVar.a(), String.class, "com.byted.broadcast.lite"), nVar.b());
        }
        return jSONObject;
    }

    public static final <T> JSONArray a(List<? extends T> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        l.d(list2, "$this$toJSONArray");
        return new JSONArray((Collection) ZeusTransformUtils.preCheckCast(list2, Collection.class, "com.byted.broadcast.lite"));
    }

    public static final <T> JSONArray a(e<? extends T> eVar) {
        e eVar2 = (e) ZeusTransformUtils.wrapperContextForParams(eVar, e.class, "com.byted.broadcast.lite");
        l.d(eVar2, "$this$toJSONArray");
        JSONArray jSONArray = new JSONArray();
        Iterator a2 = eVar2.a();
        while (a2.hasNext()) {
            jSONArray.put(a2.next());
        }
        return jSONArray;
    }

    public static final JSONObject a(JSONObject jSONObject, JSONObject jSONObject2) {
        l.d(jSONObject, "$this$merge");
        l.d(jSONObject2, "other");
        Iterator<String> keys = jSONObject2.keys();
        l.b(keys, "other.keys()");
        while (keys.hasNext()) {
            String str = (String) ZeusTransformUtils.preCheckCast(keys.next(), String.class, "com.byted.broadcast.lite");
            if (jSONObject.has(str)) {
                Object obj = jSONObject.get(str);
                if (ZeusTransformUtils.instanceOf(obj, JSONObject.class)) {
                    JSONObject jSONObject3 = (JSONObject) ZeusTransformUtils.preCheckCast(obj, JSONObject.class, "com.byted.broadcast.lite");
                    JSONObject jSONObject4 = jSONObject2.getJSONObject(str);
                    l.b(jSONObject4, "other.getJSONObject(key)");
                    a(jSONObject3, jSONObject4);
                } else if (ZeusTransformUtils.instanceOf(obj, JSONArray.class)) {
                    throw ((Throwable) ZeusTransformUtils.preCheckCast(new IllegalStateException("merging operation to JSONArray is not supported".toString()), Throwable.class, "com.byted.broadcast.lite"));
                }
            } else {
                jSONObject.put(str, jSONObject2.get(str));
            }
        }
        return jSONObject;
    }
}
