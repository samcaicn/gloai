package io.reactivex.internal.subscribers;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class BlockingLastSubscriber<T> extends BlockingBaseSubscriber<T> {
    @Override // org.a.c
    public void onNext(T t) {
        this.value = t;
    }

    @Override // org.a.c
    public void onError(Throwable th) {
        this.value = null;
        this.error = th;
        countDown();
    }
}
