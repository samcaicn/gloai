package java.nio.channels;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public interface CompletionHandler<V, A> {
    void completed(V v, A a);

    void failed(Throwable th, A a);
}
