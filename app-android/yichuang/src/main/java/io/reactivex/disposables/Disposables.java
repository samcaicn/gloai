package io.reactivex.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Future;
import org.a.d;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class Disposables {
    private Disposables() {
        throw new IllegalStateException("No instances!");
    }

    public static Disposable fromRunnable(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(runnable2, "run is null");
        return new RunnableDisposable(runnable2);
    }

    public static Disposable fromAction(Action action) {
        Action action2 = (Action) ZeusTransformUtils.wrapperContextForParams(action, Action.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(action2, "run is null");
        return new ActionDisposable(action2);
    }

    public static Disposable fromFuture(Future<?> future) {
        Future future2 = (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(future2, "future is null");
        return fromFuture(future2, true);
    }

    public static Disposable fromFuture(Future<?> future, boolean z) {
        Future future2 = (Future) ZeusTransformUtils.wrapperContextForParams(future, Future.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(future2, "future is null");
        return new FutureDisposable(future2, z);
    }

    public static Disposable fromSubscription(d dVar) {
        d dVar2 = (d) ZeusTransformUtils.wrapperContextForParams(dVar, d.class, "com.byted.broadcast.lite");
        ObjectHelper.requireNonNull(dVar2, "subscription is null");
        return new SubscriptionDisposable(dVar2);
    }

    public static Disposable empty() {
        return fromRunnable(Functions.EMPTY_RUNNABLE);
    }

    public static Disposable disposed() {
        return EmptyDisposable.INSTANCE;
    }
}
