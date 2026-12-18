package com.bytedance.android.live.core.a_;

import android.util.Pair;
import com.bytedance.android.live.core.rxutils.j;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function3;
import io.reactivex.subjects.Subject;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: MemoryCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class e<K, V> implements a<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final Function<K, Integer> f3289a;

    /* renamed from: b, reason: collision with root package name */
    private final BiFunction<K, V, Boolean> f3290b;

    /* renamed from: c, reason: collision with root package name */
    private final Function3<K, V, Long, Boolean> f3291c;
    private final BiFunction<V, V, V> d;
    private final Map<Integer, Pair<V, Long>> e;
    private final ConcurrentMap<Integer, Subject<V>> f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Object b(Object obj, Object obj2) throws Exception {
        return obj2;
    }

    public e() {
        this(Long.MAX_VALUE);
    }

    public e(long j) {
        this(new BiFunction() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$e$G6FOQKRWvYme61dE0HTWCd940-o
            public final Object apply(Object obj, Object obj2) {
                Boolean c2;
                c2 = e.c(obj, obj2);
                return c2;
            }
        }, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean c(Object obj, Object obj2) throws Exception {
        return false;
    }

    public e(BiFunction<K, V, Boolean> biFunction, final long j) {
        this($$Lambda$xBoVn13SZCoHoSge6MbRGOW0ytw.INSTANCE, (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite"), new Function3() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$e$VqBvZb3gkvFOQ0eAnRhCq2Pg3-A
            public final Object apply(Object obj, Object obj2, Object obj3) {
                Boolean a2;
                a2 = e.a(j, obj, obj2, (Long) obj3);
                return a2;
            }
        }, new BiFunction() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$e$4MlEzI6wtuJs5IWRGNl_aJWD_no
            public final Object apply(Object obj, Object obj2) {
                Object b2;
                b2 = e.b(obj, obj2);
                return b2;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(long j, Object obj, Object obj2, Long l) throws Exception {
        return Boolean.valueOf(System.currentTimeMillis() - l.longValue() > j || System.currentTimeMillis() < l.longValue());
    }

    public e(Function<K, Integer> function, BiFunction<K, V, Boolean> biFunction, Function3<K, V, Long, Boolean> function3, BiFunction<V, V, V> biFunction2) {
        Function<K, Integer> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        BiFunction<K, V, Boolean> biFunction3 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        Function3<K, V, Long, Boolean> function32 = (Function3) ZeusTransformUtils.wrapperContextForParams(function3, Function3.class, "com.byted.broadcast.lite");
        BiFunction<V, V, V> biFunction4 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction2, BiFunction.class, "com.byted.broadcast.lite");
        this.e = new ConcurrentHashMap();
        this.f = new ConcurrentHashMap(20, 0.75f, 4);
        this.f3289a = function2;
        this.f3290b = biFunction3;
        this.f3291c = function32;
        this.d = biFunction4;
    }

    @Override // com.bytedance.android.live.core.a_.a
    public void a(K k, V v) {
        Object obj;
        if (((Boolean) ZeusTransformUtils.preCheckCast(j.a(this.f3290b, k, v), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return;
        }
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3289a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        boolean z = false;
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(intValue)), Pair.class, "com.byted.broadcast.lite");
        if (pair != null && !((Boolean) ZeusTransformUtils.preCheckCast(j.a(this.f3291c, k, pair.first, pair.second), Boolean.class, "com.byted.broadcast.lite")).booleanValue() && !(z = v.equals((obj = ((Pair) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(intValue)), Pair.class, "com.byted.broadcast.lite")).first)))) {
            v = (V) j.a(this.d, obj, v);
            z = v.equals(obj);
        }
        if (z) {
            return;
        }
        this.e.put(Integer.valueOf(intValue), new Pair<>(v, Long.valueOf(System.currentTimeMillis())));
        if (this.f.containsKey(Integer.valueOf(intValue))) {
            ((Subject) ZeusTransformUtils.preCheckCast(this.f.get(Integer.valueOf(intValue)), Subject.class, "com.byted.broadcast.lite")).onNext(v);
        }
    }

    @Override // com.bytedance.android.live.core.a_.a
    public void delete(K k) {
        this.e.remove(j.a((Function<K, R>) this.f3289a, k));
    }

    @Override // com.bytedance.android.live.core.a_.a
    public V a(K k) {
        Pair pair = (Pair) ZeusTransformUtils.preCheckCast(this.e.get(j.a((Function<K, R>) this.f3289a, k)), Pair.class, "com.byted.broadcast.lite");
        if (pair == null || ((Boolean) ZeusTransformUtils.preCheckCast(j.a(this.f3291c, k, pair.first, pair.second), Boolean.class, "com.byted.broadcast.lite")).booleanValue()) {
            return null;
        }
        return (V) pair.first;
    }
}
