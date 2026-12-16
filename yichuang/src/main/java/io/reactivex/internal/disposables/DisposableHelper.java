package io.reactivex.internal.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum DisposableHelper implements Disposable {
    DISPOSED;

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    public static DisposableHelper valueOf(String str) {
        return (DisposableHelper) ZeusTransformUtils.preCheckCast(Enum.valueOf(DisposableHelper.class, str), DisposableHelper.class, "com.byted.broadcast.lite");
    }

    public static boolean isDisposed(Disposable disposable) {
        return ((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite")) == DISPOSED;
    }

    public static boolean set(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        do {
            disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Disposable.class, "com.byted.broadcast.lite");
            if (disposable2 == DISPOSED) {
                if (disposable3 == null) {
                    return false;
                }
                disposable3.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(disposable2, disposable3));
        if (disposable2 == null) {
            return true;
        }
        disposable2.dispose();
        return true;
    }

    public static boolean setOnce(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(disposable2, "d is null");
        if (atomicReference.compareAndSet(null, disposable2)) {
            return true;
        }
        disposable2.dispose();
        if (atomicReference.get() == DISPOSED) {
            return false;
        }
        reportDisposableSet();
        return false;
    }

    public static boolean replace(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2;
        Disposable disposable3 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        do {
            disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Disposable.class, "com.byted.broadcast.lite");
            if (disposable2 == DISPOSED) {
                if (disposable3 == null) {
                    return false;
                }
                disposable3.dispose();
                return false;
            }
        } while (!atomicReference.compareAndSet(disposable2, disposable3));
        return true;
    }

    public static boolean dispose(AtomicReference<Disposable> atomicReference) {
        Disposable disposable;
        Disposable disposable2 = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.get(), Disposable.class, "com.byted.broadcast.lite");
        DisposableHelper disposableHelper = DISPOSED;
        if (disposable2 == disposableHelper || (disposable = (Disposable) ZeusTransformUtils.preCheckCast(atomicReference.getAndSet(disposableHelper), Disposable.class, "com.byted.broadcast.lite")) == disposableHelper) {
            return false;
        }
        if (disposable == null) {
            return true;
        }
        disposable.dispose();
        return true;
    }

    public static boolean validate(Disposable disposable, Disposable disposable2) {
        Disposable disposable3 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        Disposable disposable4 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable2, Disposable.class, "com.byted.broadcast.lite");
        if (disposable4 == null) {
            RxJavaPlugins.onError(new NullPointerException("next is null"));
            return false;
        }
        if (disposable3 == null) {
            return true;
        }
        disposable4.dispose();
        reportDisposableSet();
        return false;
    }

    public static void reportDisposableSet() {
        RxJavaPlugins.onError(new ProtocolViolationException("Disposable already set!"));
    }

    public static boolean trySet(AtomicReference<Disposable> atomicReference, Disposable disposable) {
        Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
        if (atomicReference.compareAndSet(null, disposable2)) {
            return true;
        }
        if (atomicReference.get() != DISPOSED) {
            return false;
        }
        disposable2.dispose();
        return false;
    }
}
