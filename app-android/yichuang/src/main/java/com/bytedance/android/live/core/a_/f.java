package com.bytedance.android.live.core.a_;

import android.util.Pair;
import com.bytedance.android.live.core.a_.b;
import com.bytedance.android.live.core.rxutils.j;
import com.bytedance.common.utility.Lists;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.BiFunction;
import io.reactivex.functions.Function;
import io.reactivex.functions.Function4;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: MemoryListCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class f<K, V> implements b<K, V> {

    /* renamed from: a, reason: collision with root package name */
    private final Function<K, Integer> f3292a;

    /* renamed from: b, reason: collision with root package name */
    private final BiFunction<K, List<V>, List<V>> f3293b;

    /* renamed from: c, reason: collision with root package name */
    private final Function4<K, List<V>, Integer, List<V>, List<V>> f3294c;
    private final Map<Integer, List<V>> d;
    private final ConcurrentMap<Integer, PublishSubject<b.a>> e;
    private final PublishSubject<Pair<K, b.a>> f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List a(Object obj, List list, Integer num, List list2) throws Exception {
        return (List) ZeusTransformUtils.wrapperContextForParams(list2, List.class, "com.byted.broadcast.lite");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ List b(Object obj, List list) throws Exception {
        return (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
    }

    public f() {
        this($$Lambda$xBoVn13SZCoHoSge6MbRGOW0ytw.INSTANCE);
    }

    public f(Function<K, Integer> function) {
        this((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite"), new Function4() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$f$k16s6jctSOdnkhsra4MW6gd7gkU
            public final Object apply(Object obj, Object obj2, Object obj3, Object obj4) {
                List a2;
                a2 = glide.a(obj, (List) obj2, (Integer) obj3, (List) obj4);
                return a2;
            }
        }, new BiFunction() { // from class: com.bytedance.android.live.core.a_.-$$Lambda$f$xPoUpNiigUxxfXpwVusXWbpo7sM
            public final Object apply(Object obj, Object obj2) {
                List b2;
                b2 = glide.b(obj, (List) obj2);
                return b2;
            }
        });
    }

    public f(Function<K, Integer> function, Function4<K, List<V>, Integer, List<V>, List<V>> function4, BiFunction<K, List<V>, List<V>> biFunction) {
        Function<K, Integer> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        Function4<K, List<V>, Integer, List<V>, List<V>> function42 = (Function4) ZeusTransformUtils.wrapperContextForParams(function4, Function4.class, "com.byted.broadcast.lite");
        BiFunction<K, List<V>, List<V>> biFunction2 = (BiFunction) ZeusTransformUtils.wrapperContextForParams(biFunction, BiFunction.class, "com.byted.broadcast.lite");
        this.d = new ConcurrentHashMap();
        this.e = new ConcurrentHashMap(20, 0.75f, 4);
        this.f = PublishSubject.create();
        this.f3292a = function2;
        this.f3294c = function42;
        this.f3293b = biFunction2;
    }

    @Override // com.bytedance.android.live.core.a_.b
    public List<V> a(K k, List<V> list) {
        List<V> list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        return insert((f<K, V>) k, ((List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite")).size(), (List) list2);
    }

    @Override // com.bytedance.android.live.core.a_.b
    public List<V> insert(K k, int i, V v) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v);
        return insert((f<K, V>) k, i, (List) arrayList);
    }

    @Override // com.bytedance.android.live.core.a_.b
    public synchronized List<V> insert(K k, int i, List<V> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        List list3 = (List) ZeusTransformUtils.preCheckCast(j.a(this.f3293b, k, list2), List.class, "com.byted.broadcast.lite");
        List<V> list4 = (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite");
        List<V> list5 = (List) ZeusTransformUtils.preCheckCast(j.a(this.f3294c, k, list4, Integer.valueOf(i), list3), List.class, "com.byted.broadcast.lite");
        if (Lists.isEmpty(list5)) {
            return list5;
        }
        int min = Math.min(i, list4.size());
        list4.addAll(min, list5);
        this.d.put(Integer.valueOf(intValue), list4);
        b.a aVar = new b.a(1, min, list5);
        if (this.e.containsKey(Integer.valueOf(intValue))) {
            ((PublishSubject) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(intValue)), PublishSubject.class, "com.byted.broadcast.lite")).onNext(aVar);
        }
        this.f.onNext(Pair.create(k, aVar));
        return list5;
    }

    @Override // com.bytedance.android.live.core.a_.b
    public void delete(K k, int i) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite");
        if (i < 0 || i > list.size()) {
            return;
        }
        Object remove = list.remove(i);
        if (this.e.containsKey(Integer.valueOf(intValue))) {
            ((PublishSubject) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(intValue)), PublishSubject.class, "com.byted.broadcast.lite")).onNext(new b.a(2, i, Collections.singletonList(remove)));
        }
    }

    @Override // com.bytedance.android.live.core.a_.b
    public void delete(K k, V v) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite");
        int indexOf = list.indexOf(v);
        if (list.remove(v)) {
            b.a aVar = new b.a(2, indexOf, Collections.singletonList(v));
            if (this.e.containsKey(Integer.valueOf(intValue))) {
                ((PublishSubject) ZeusTransformUtils.preCheckCast(this.e.get(Integer.valueOf(intValue)), PublishSubject.class, "com.byted.broadcast.lite")).onNext(aVar);
            }
            this.f.onNext(Pair.create(k, aVar));
        }
    }

    @Override // com.bytedance.android.live.core.a_.b
    public V a(K k, g<V> gVar) {
        g gVar2 = (g) ZeusTransformUtils.wrapperContextForParams(gVar, g.class, "com.byted.broadcast.lite");
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        for (V v : (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite")) {
            try {
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (gVar2.test(v)) {
                return v;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.live.core.a_.b
    public List<V> a(K k) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        return (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite");
    }

    @Override // com.bytedance.android.live.core.a_.b
    public V a(K k, int i) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        List list = (List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite");
        if (i < 0 || i > list.size()) {
            return null;
        }
        return (V) list.get(i);
    }

    @Override // com.bytedance.android.live.core.a_.b
    public int a(K k, V v) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        return ((List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite")).indexOf(v);
    }

    @Override // com.bytedance.android.live.core.a_.b
    public int b(K k) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        return ((List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite")).size();
    }

    @Override // com.bytedance.android.live.core.a_.b
    public void c(K k) {
        int intValue = ((Integer) ZeusTransformUtils.preCheckCast(j.a((Function<K, R>) this.f3292a, k), Integer.class, "com.byted.broadcast.lite")).intValue();
        if (!this.d.containsKey(Integer.valueOf(intValue))) {
            this.d.put(Integer.valueOf(intValue), new ArrayList());
        }
        ((List) ZeusTransformUtils.preCheckCast(this.d.get(Integer.valueOf(intValue)), List.class, "com.byted.broadcast.lite")).clear();
    }

    @Override // com.bytedance.android.live.core.a_.b
    public void a() {
        this.d.clear();
    }
}
