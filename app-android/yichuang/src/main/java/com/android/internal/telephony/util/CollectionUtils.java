package com.android.internal.telephony.util;

import android.util.ArrayMap;
import android.util.Pair;
import android.util.SparseArray;
import com.android.net.module.annotation.NonNull;
import com.android.net.module.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;
import java.util.function.Predicate;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public final class CollectionUtils {
    private CollectionUtils() {
    }

    public static <T> boolean isEmpty(@Nullable T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    public static <T> boolean isEmpty(@Nullable Collection<T> collection) {
        return collection == null || collection.isEmpty();
    }

    @NonNull
    public static int[] toIntArray(@NonNull Collection<Integer> collection) {
        int[] iArr = new int[collection.size()];
        Iterator<Integer> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = it.next().intValue();
            i++;
        }
        return iArr;
    }

    @NonNull
    public static long[] toLongArray(@NonNull Collection<Long> collection) {
        long[] jArr = new long[collection.size()];
        Iterator<Long> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            jArr[i] = it.next().longValue();
            i++;
        }
        return jArr;
    }

    public static <T> boolean all(@NonNull Collection<T> collection, @NonNull Predicate<T> predicate) {
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            if (!predicate.test(it.next())) {
                return false;
            }
        }
        return true;
    }

    public static <T> boolean any(@NonNull Collection<T> collection, @NonNull Predicate<T> predicate) {
        return indexOf(collection, predicate) >= 0;
    }

    public static <T> int indexOf(@NonNull Collection<T> collection, @NonNull Predicate<? super T> predicate) {
        Iterator<T> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (predicate.test(it.next())) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static <T> boolean any(@NonNull SparseArray<T> sparseArray, @NonNull Predicate<T> predicate) {
        for (int i = 0; i < sparseArray.size(); i++) {
            if (predicate.test(sparseArray.valueAt(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean contains(@Nullable short[] sArr, short s) {
        if (sArr == null) {
            return false;
        }
        for (short s2 : sArr) {
            if (s2 == s) {
                return true;
            }
        }
        return false;
    }

    public static boolean contains(@Nullable int[] iArr, int i) {
        if (iArr == null) {
            return false;
        }
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static <T> boolean contains(@Nullable T[] tArr, @Nullable T t) {
        return indexOf(tArr, t) != -1;
    }

    public static <T> int indexOf(@Nullable T[] tArr, @Nullable T t) {
        if (tArr == null) {
            return -1;
        }
        for (int i = 0; i < tArr.length; i++) {
            if (Objects.equals(tArr[i], t)) {
                return i;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0015, code lost:
    
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int indexOfSubArray(@com.android.net.module.annotation.NonNull byte[] r5, @com.android.net.module.annotation.NonNull byte[] r6) {
        /*
            r0 = 0
            r1 = r0
        L2:
            int r2 = r5.length
            int r3 = r6.length
            int r2 = r2 - r3
            int r2 = r2 + 1
            if (r1 >= r2) goto L1c
            r2 = r0
        La:
            int r3 = r6.length
            if (r2 >= r3) goto L1b
            int r3 = r1 + r2
            r3 = r5[r3]
            r4 = r6[r2]
            if (r3 == r4) goto L18
            int r1 = r1 + 1
            goto L2
        L18:
            int r2 = r2 + 1
            goto La
        L1b:
            return r1
        L1c:
            r5 = -1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.internal.telephony.util.CollectionUtils.indexOfSubArray(byte[], byte[]):int");
    }

    @NonNull
    public static <T> ArrayList<T> filter(@NonNull Collection<T> collection, @NonNull Predicate<T> predicate) {
        ArrayList<T> arrayList = new ArrayList<>();
        for (T t : collection) {
            if (predicate.test(t)) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static long total(@Nullable long[] jArr) {
        long j = 0;
        if (jArr != null) {
            for (long j2 : jArr) {
                j += j2;
            }
        }
        return j;
    }

    public static <T> boolean containsAny(@NonNull Collection<T> collection, @NonNull Collection<? extends T> collection2) {
        Iterator<? extends T> it = collection2.iterator();
        while (it.hasNext()) {
            if (collection.contains(it.next())) {
                return true;
            }
        }
        return false;
    }

    public static <T> boolean containsAll(@NonNull Collection<T> collection, @NonNull Collection<? extends T> collection2) {
        return collection.containsAll(collection2);
    }

    @Nullable
    public static <T> T findFirst(@NonNull Collection<T> collection, @NonNull Predicate<? super T> predicate) {
        for (T t : collection) {
            if (predicate.test(t)) {
                return t;
            }
        }
        return null;
    }

    @Nullable
    public static <T> T findLast(@NonNull List<T> list, @NonNull Predicate<? super T> predicate) {
        for (int size = list.size() - 1; size >= 0; size--) {
            T t = list.get(size);
            if (predicate.test(t)) {
                return t;
            }
        }
        return null;
    }

    public static <T> boolean contains(@NonNull Collection<T> collection, @NonNull Predicate<? super T> predicate) {
        return -1 != indexOf(collection, predicate);
    }

    @NonNull
    public static <T, R> ArrayList<R> map(@NonNull Collection<T> collection, @NonNull Function<? super T, ? extends R> function) {
        ArrayList<R> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(function.apply(it.next()));
        }
        return arrayList;
    }

    @NonNull
    public static <T, R> ArrayList<Pair<T, R>> zip(@NonNull List<T> list, @NonNull List<R> list2) {
        int size = list.size();
        if (size != list2.size()) {
            throw new IllegalArgumentException("zip : collections must be the same size");
        }
        ArrayList<Pair<T, R>> arrayList = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new Pair<>(list.get(i), list2.get(i)));
        }
        return arrayList;
    }

    @NonNull
    public static <T, R> ArrayMap<T, R> assoc(@NonNull List<T> list, @NonNull List<R> list2) {
        int size = list.size();
        if (size != list2.size()) {
            throw new IllegalArgumentException("assoc : collections must be the same size");
        }
        ArrayMap<T, R> arrayMap = new ArrayMap<>(size);
        for (int i = 0; i < size; i++) {
            T t = list.get(i);
            if (arrayMap.containsKey(t)) {
                throw new IllegalArgumentException("assoc : keys may not contain the same value twice");
            }
            arrayMap.put(t, list2.get(i));
        }
        return arrayMap;
    }

    public static <T> int getIndexForValue(SparseArray<T> sparseArray, T t) {
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            T valueAt = sparseArray.valueAt(i);
            if (valueAt == null) {
                if (t == null) {
                    return i;
                }
            } else if (valueAt.equals(t)) {
                return i;
            }
        }
        return -1;
    }
}
