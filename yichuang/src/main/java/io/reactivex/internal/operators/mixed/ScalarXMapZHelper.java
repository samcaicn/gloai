package io.reactivex.internal.operators.mixed;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.MaybeSource;
import io.reactivex.Observer;
import io.reactivex.SingleSource;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.maybe.MaybeToObservable;
import io.reactivex.internal.operators.single.SingleToObservable;
import java.util.concurrent.Callable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
final class ScalarXMapZHelper {
    private ScalarXMapZHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> boolean tryAsCompletable(Object obj, Function<? super T, ? extends CompletableSource> function, CompletableObserver completableObserver) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(obj, Callable.class)) {
            return false;
        }
        try {
            Object call = ((Callable) ZeusTransformUtils.preCheckCast(obj, Callable.class, "com.byted.broadcast.lite")).call();
            CompletableSource completableSource = call != null ? (CompletableSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(function2.apply(call), "The mapper returned a null CompletableSource"), CompletableSource.class, "com.byted.broadcast.lite") : null;
            if (completableSource == null) {
                EmptyDisposable.complete(completableObserver2);
            } else {
                completableSource.subscribe(completableObserver2);
            }
            return true;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptyDisposable.error(th, completableObserver2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R> boolean tryAsMaybe(Object obj, Function<? super T, ? extends MaybeSource<? extends R>> function, Observer<? super R> observer) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(obj, Callable.class)) {
            return false;
        }
        try {
            Object call = ((Callable) ZeusTransformUtils.preCheckCast(obj, Callable.class, "com.byted.broadcast.lite")).call();
            MaybeSource maybeSource = call != null ? (MaybeSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(function2.apply(call), "The mapper returned a null MaybeSource"), MaybeSource.class, "com.byted.broadcast.lite") : null;
            if (maybeSource == null) {
                EmptyDisposable.complete((Observer<?>) observer2);
            } else {
                maybeSource.subscribe(MaybeToObservable.create(observer2));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptyDisposable.error(th, (Observer<?>) observer2);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T, R> boolean tryAsSingle(Object obj, Function<? super T, ? extends SingleSource<? extends R>> function, Observer<? super R> observer) {
        Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        if (!ZeusTransformUtils.instanceOf(obj, Callable.class)) {
            return false;
        }
        try {
            Object call = ((Callable) ZeusTransformUtils.preCheckCast(obj, Callable.class, "com.byted.broadcast.lite")).call();
            SingleSource singleSource = call != null ? (SingleSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(function2.apply(call), "The mapper returned a null SingleSource"), SingleSource.class, "com.byted.broadcast.lite") : null;
            if (singleSource == null) {
                EmptyDisposable.complete((Observer<?>) observer2);
            } else {
                singleSource.subscribe(SingleToObservable.create(observer2));
            }
            return true;
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            EmptyDisposable.error(th, (Observer<?>) observer2);
            return true;
        }
    }
}
