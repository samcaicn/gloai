package java.util.concurrent;

import java.util.Collection;
import java.util.Queue;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface BlockingQueue<E> extends Queue<E> {
    @Override // java.util.Queue, java.util.Collection
    boolean add(E e);

    @Override // java.util.Collection, java.util.Set
    boolean contains(Object obj);

    int drainTo(Collection<? super E> collection);

    int drainTo(Collection<? super E> collection, int i);

    @Override // java.util.Queue
    boolean offer(E e);

    boolean offer(E e, long j, TimeUnit timeUnit) throws InterruptedException;

    E poll(long j, TimeUnit timeUnit) throws InterruptedException;

    void put(E e) throws InterruptedException;

    int remainingCapacity();

    @Override // java.util.Collection, java.util.Set
    boolean remove(Object obj);

    E take() throws InterruptedException;
}
