package io.reactivex.internal.operators.observable;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ObservableOnErrorNext<T> extends AbstractObservableWithUpstream<T, T> {
    final boolean allowFatal;
    final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public ObservableOnErrorNext(io.reactivex.ObservableSource<T> r3, io.reactivex.functions.Function<? super java.lang.Throwable, ? extends io.reactivex.ObservableSource<? extends T>> r4, boolean r5) {
        /*
            r2 = this;
            java.lang.Class<io.reactivex.ObservableSource> r0 = io.reactivex.ObservableSource.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            io.reactivex.ObservableSource r3 = (io.reactivex.ObservableSource) r3
            java.lang.Class<io.reactivex.functions.Function> r0 = io.reactivex.functions.Function.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            io.reactivex.functions.Function r4 = (io.reactivex.functions.Function) r4
            r2.<init>(r3)
            r2.nextSupplier = r4
            r2.allowFatal = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableOnErrorNext.<init>(io.reactivex.ObservableSource, io.reactivex.functions.Function, boolean):void");
    }

    @Override // io.reactivex.Observable
    public void subscribeActual(Observer<? super T> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        OnErrorNextObserver onErrorNextObserver = new OnErrorNextObserver(observer2, this.nextSupplier, this.allowFatal);
        observer2.onSubscribe(onErrorNextObserver.arbiter);
        this.source.subscribe(onErrorNextObserver);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class OnErrorNextObserver<T> implements Observer<T> {
        final boolean allowFatal;
        final SequentialDisposable arbiter;
        boolean done;
        final Observer<? super T> downstream;
        final Function<? super Throwable, ? extends ObservableSource<? extends T>> nextSupplier;
        boolean once;

        OnErrorNextObserver(Observer<? super T> observer, Function<? super Throwable, ? extends ObservableSource<? extends T>> function, boolean z) {
            Observer<? super T> observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
            Function<? super Throwable, ? extends ObservableSource<? extends T>> function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
            this.downstream = observer2;
            this.nextSupplier = function2;
            this.allowFatal = z;
            this.arbiter = new SequentialDisposable();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            this.arbiter.replace((Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
        }

        @Override // io.reactivex.Observer
        public void onNext(T t) {
            if (this.done) {
                return;
            }
            this.downstream.onNext(t);
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.once) {
                if (this.done) {
                    RxJavaPlugins.onError(th);
                    return;
                } else {
                    this.downstream.onError(th);
                    return;
                }
            }
            this.once = true;
            if (this.allowFatal && !ZeusTransformUtils.instanceOf(th, Exception.class)) {
                this.downstream.onError(th);
                return;
            }
            try {
                ObservableSource observableSource = (ObservableSource) ZeusTransformUtils.preCheckCast(this.nextSupplier.apply(th), ObservableSource.class, "com.byted.broadcast.lite");
                if (observableSource == null) {
                    NullPointerException nullPointerException = new NullPointerException("Observable is null");
                    nullPointerException.initCause(th);
                    this.downstream.onError(nullPointerException);
                    return;
                }
                observableSource.subscribe(this);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                this.downstream.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            this.once = true;
            this.downstream.onComplete();
        }
    }
}
