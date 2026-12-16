package java.util.concurrent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface CompletionService<V> {
    Future<V> poll();

    Future<V> poll(long j, TimeUnit timeUnit) throws InterruptedException;

    Future<V> submit(Runnable runnable, V v);

    Future<V> submit(Callable<V> callable);

    Future<V> take() throws InterruptedException;
}
