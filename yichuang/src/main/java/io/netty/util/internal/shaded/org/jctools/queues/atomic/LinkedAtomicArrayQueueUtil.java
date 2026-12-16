package io.netty.util.internal.shaded.org.jctools.queues.atomic;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class LinkedAtomicArrayQueueUtil {
    private LinkedAtomicArrayQueueUtil() {
    }

    public static <E> AtomicReferenceArray<E> allocate(int i2) {
        return new AtomicReferenceArray<>(i2);
    }

    public static int calcElementOffset(long j2, long j3) {
        return (int) (j2 & j3);
    }

    public static int length(AtomicReferenceArray<?> atomicReferenceArray) {
        return atomicReferenceArray.length();
    }

    public static <E> E lpElement(AtomicReferenceArray<E> atomicReferenceArray, int i2) {
        return (E) AtomicReferenceArrayQueue.lpElement(atomicReferenceArray, i2);
    }

    public static <E> E lvElement(AtomicReferenceArray<E> atomicReferenceArray, int i2) {
        return (E) AtomicReferenceArrayQueue.lvElement(atomicReferenceArray, i2);
    }

    public static int modifiedCalcElementOffset(long j2, long j3) {
        return ((int) (j2 & j3)) >> 1;
    }

    public static int nextArrayOffset(AtomicReferenceArray<?> atomicReferenceArray) {
        return length(atomicReferenceArray) - 1;
    }

    public static <E> void soElement(AtomicReferenceArray atomicReferenceArray, int i2, Object obj) {
        atomicReferenceArray.lazySet(i2, obj);
    }

    public static <E> void spElement(AtomicReferenceArray<E> atomicReferenceArray, int i2, E e2) {
        AtomicReferenceArrayQueue.spElement(atomicReferenceArray, i2, e2);
    }

    public static <E> void svElement(AtomicReferenceArray<E> atomicReferenceArray, int i2, E e2) {
        AtomicReferenceArrayQueue.svElement(atomicReferenceArray, i2, e2);
    }
}
