package io.reactivex.internal.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ArrayCompositeDisposable extends AtomicReferenceArray<Disposable> implements Disposable {
    private static final long serialVersionUID = 2746389416410565408L;

    public ArrayCompositeDisposable(int i) {
        super(i);
    }

    public boolean setResource(int i, Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        do {
            disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(get(i), Disposable.class, "com.byted.broadcast.lite");
            if (disposable2 == DisposableHelper.DISPOSED) {
                disposable3.dispose();
                return false;
            }
        } while (!compareAndSet(i, disposable2, disposable3));
        if (disposable2 == null) {
            return true;
        }
        disposable2.dispose();
        return true;
    }

    public Disposable replaceResource(int i, Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        do {
            disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(get(i), Disposable.class, "com.byted.broadcast.lite");
            if (disposable2 == DisposableHelper.DISPOSED) {
                disposable3.dispose();
                return null;
            }
        } while (!compareAndSet(i, disposable2, disposable3));
        return disposable2;
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Disposable disposable;
        if (get(0) != DisposableHelper.DISPOSED) {
            int length = length();
            for (int i = 0; i < length; i++) {
                if (((Disposable) ZeusTransformUtils.preCheckCast(get(i), Disposable.class, "com.byted.broadcast.lite")) != DisposableHelper.DISPOSED && (disposable = (Disposable) ZeusTransformUtils.preCheckCast(getAndSet(i, DisposableHelper.DISPOSED), Disposable.class, "com.byted.broadcast.lite")) != DisposableHelper.DISPOSED && disposable != null) {
                    disposable.dispose();
                }
            }
        }
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return get(0) == DisposableHelper.DISPOSED;
    }
}
