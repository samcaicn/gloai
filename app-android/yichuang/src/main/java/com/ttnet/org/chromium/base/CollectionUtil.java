package com.ttnet.org.chromium.base;

import android.util.Pair;
import com.ss.videoarch.strategy.inferenceEngine.c.a;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.internal.operators.observable.ObservableReplay;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CollectionUtil {
    private CollectionUtil() {
    }

    public static boolean[] booleanListToBooleanArray(List<Boolean> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        boolean[] zArr = new boolean[list2.size()];
        for (int i = 0; i < list2.size(); i++) {
            zArr[i] = ((Boolean) ZeusTransformUtils.preCheckCast(list2.get(i), Boolean.class, "com.byted.broadcast.lite")).booleanValue();
        }
        return zArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void forEach(Collection<? extends T> collection, Callback<T> callback) {
        Collection collection2 = (Collection) ZeusTransformUtils.wrapperContextForParams(collection, Collection.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            callback2.onResult(it.next());
        }
    }

    public static <K, V> void forEach(Map<? extends K, ? extends V> map, Callback<Map.Entry<K, V>> callback) {
        Map map2 = (Map) ZeusTransformUtils.wrapperContextForParams(map, Map.class, "com.byted.broadcast.lite");
        Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        Iterator<Map.Entry<K, V>> it = map2.entrySet().iterator();
        while (it.hasNext()) {
            callback2.onResult((Map.Entry) ZeusTransformUtils.preCheckCast(it.next(), Map.Entry.class, "com.byted.broadcast.lite"));
        }
    }

    public static int[] integerListToIntArray(List<Integer> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        int[] iArr = new int[list2.size()];
        for (int i = 0; i < list2.size(); i++) {
            iArr[i] = ((Integer) ZeusTransformUtils.preCheckCast(list2.get(i), Integer.class, "com.byted.broadcast.lite")).intValue();
        }
        return iArr;
    }

    public static long[] longListToLongArray(List<Long> list) {
        List list2 = (List) ZeusTransformUtils.wrapperContextForParams(list, List.class, "com.byted.broadcast.lite");
        long[] jArr = new long[list2.size()];
        for (int i = 0; i < list2.size(); i++) {
            jArr[i] = ((Long) ZeusTransformUtils.preCheckCast(list2.get(i), Long.class, "com.byted.broadcast.lite")).longValue();
        }
        return jArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <E> ArrayList<E> newArrayList(Iterable<E> iterable) {
        Iterable iterable2 = (Iterable) ZeusTransformUtils.wrapperContextForParams(iterable, Iterable.class, "com.byted.broadcast.lite");
        ObservableReplay.UnboundedReplayBuffer unboundedReplayBuffer = (ArrayList<E>) new ArrayList();
        Iterator it = iterable2.iterator();
        while (it.hasNext()) {
            unboundedReplayBuffer.add(it.next());
        }
        return unboundedReplayBuffer;
    }

    @SafeVarargs
    public static <E> ArrayList<E> newArrayList(E... eArr) {
        ArrayList<E> arrayList = new ArrayList<>(eArr.length);
        Collections.addAll(arrayList, eArr);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SafeVarargs
    public static <K, V> HashMap<K, V> newHashMap(Pair<? extends K, ? extends V>... pairArr) {
        a.AnonymousClass1 anonymousClass1 = (HashMap<K, V>) new HashMap();
        for (Pair<? extends K, ? extends V> pair : pairArr) {
            anonymousClass1.put(pair.first, pair.second);
        }
        return anonymousClass1;
    }

    @SafeVarargs
    public static <E> HashSet<E> newHashSet(E... eArr) {
        HashSet<E> hashSet = new HashSet<>(eArr.length);
        Collections.addAll(hashSet, eArr);
        return hashSet;
    }
}
