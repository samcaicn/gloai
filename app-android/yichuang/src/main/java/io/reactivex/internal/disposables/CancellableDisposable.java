package io.reactivex.internal.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Cancellable;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class CancellableDisposable extends AtomicReference<Cancellable> implements Disposable {
    private static final long serialVersionUID = 5718521705281392066L;

    public CancellableDisposable(Cancellable cancellable) {
        super((Cancellable) ZeusTransformUtils.wrapperContextForParams(cancellable, Cancellable.class, "com.byted.broadcast.lite"));
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get() == null;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Cancellable cancellable;
        if (get() == null || (cancellable = (Cancellable) ZeusTransformUtils.preCheckCast(getAndSet(null), Cancellable.class, "com.byted.broadcast.lite")) == null) {
            return;
        }
        try {
            cancellable.cancel();
        } catch (Exception e2) {
            Exceptions.throwIfFatal(e2);
            RxJavaPlugins.onError(e2);
        }
    }
}
