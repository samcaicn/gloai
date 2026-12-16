package io.reactivex.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class FutureDisposable extends AtomicReference<Future<?>> implements Disposable {
    private static final long serialVersionUID = 6545242830671168775L;
    private final boolean allowInterrupt;

    /* JADX INFO: Access modifiers changed from: package-private */
    public FutureDisposable(Future<?> future, boolean z) {
        super((Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite"));
        this.allowInterrupt = z;
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        Future future = (Future) ZeusTransformUtils.preCheckCast(get(), Future.class, "com.byted.broadcast.lite");
        return future == null || future.isDone();
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Future future = (Future) ZeusTransformUtils.preCheckCast(getAndSet(null), Future.class, "com.byted.broadcast.lite");
        if (future != null) {
            future.cancel(this.allowInterrupt);
        }
    }
}
