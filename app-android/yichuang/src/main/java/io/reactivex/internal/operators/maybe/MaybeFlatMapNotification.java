package io.reactivex.internal.operators.maybe;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeObserver;
import io.reactivex.MaybeSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MaybeFlatMapNotification<T, R> extends AbstractMaybeWithUpstream<T, R> {
    final Callable<? extends MaybeSource<? extends R>> onCompleteSupplier;
    final Function<? super Throwable, ? extends MaybeSource<? extends R>> onErrorMapper;
    final Function<? super T, ? extends MaybeSource<? extends R>> onSuccessMapper;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaybeFlatMapNotification(io.reactivex.MaybeSource<T> r3, io.reactivex.functions.Function<? super T, ? extends io.reactivex.MaybeSource<? extends R>> r4, io.reactivex.functions.Function<? super java.lang.Throwable, ? extends io.reactivex.MaybeSource<? extends R>> r5, java.util.concurrent.Callable<? extends io.reactivex.MaybeSource<? extends R>> r6) {
        /*
            r2 = this;
            java.lang.Class<io.reactivex.MaybeSource> r0 = io.reactivex.MaybeSource.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            io.reactivex.MaybeSource r3 = (io.reactivex.MaybeSource) r3
            java.lang.Class<io.reactivex.functions.Function> r0 = io.reactivex.functions.Function.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            io.reactivex.functions.Function r4 = (io.reactivex.functions.Function) r4
            java.lang.Class<io.reactivex.functions.Function> r0 = io.reactivex.functions.Function.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            io.reactivex.functions.Function r5 = (io.reactivex.functions.Function) r5
            java.lang.Class<java.util.concurrent.Callable> r0 = java.util.concurrent.Callable.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            java.util.concurrent.Callable r6 = (java.util.concurrent.Callable) r6
            r2.<init>(r3)
            r2.onSuccessMapper = r4
            r2.onErrorMapper = r5
            r2.onCompleteSupplier = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybeFlatMapNotification.<init>(io.reactivex.MaybeSource, io.reactivex.functions.Function, io.reactivex.functions.Function, java.util.concurrent.Callable):void");
    }

    @Override // io.reactivex.Maybe
    public void subscribeActual(MaybeObserver<? super R> maybeObserver) {
        this.source.subscribe(new FlatMapMaybeObserver((MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite"), this.onSuccessMapper, this.onErrorMapper, this.onCompleteSupplier));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class FlatMapMaybeObserver<T, R> extends AtomicReference<Disposable> implements MaybeObserver<T>, Disposable {
        private static final long serialVersionUID = 4375739915521278546L;
        final MaybeObserver<? super R> downstream;
        final Callable<? extends MaybeSource<? extends R>> onCompleteSupplier;
        final Function<? super Throwable, ? extends MaybeSource<? extends R>> onErrorMapper;
        final Function<? super T, ? extends MaybeSource<? extends R>> onSuccessMapper;
        Disposable upstream;

        FlatMapMaybeObserver(MaybeObserver<? super R> maybeObserver, Function<? super T, ? extends MaybeSource<? extends R>> function, Function<? super Throwable, ? extends MaybeSource<? extends R>> function2, Callable<? extends MaybeSource<? extends R>> callable) {
            MaybeObserver<? super R> maybeObserver2 = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
            Function<? super T, ? extends MaybeSource<? extends R>> function3 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
            Function<? super Throwable, ? extends MaybeSource<? extends R>> function4 = (Function) ZeusTransformUtils.wrapperContextForParams(function2, Function.class, "com.byted.broadcast.lite");
            Callable<? extends MaybeSource<? extends R>> callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
            this.downstream = maybeObserver2;
            this.onSuccessMapper = function3;
            this.onErrorMapper = function4;
            this.onCompleteSupplier = callable2;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            DisposableHelper.dispose(this);
            this.upstream.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return DisposableHelper.isDisposed((Disposable) ZeusTransformUtils.preCheckCast(get(), Disposable.class, "com.byted.broadcast.lite"));
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            if (DisposableHelper.validate(this.upstream, disposable2)) {
                this.upstream = disposable2;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSuccess(T t) {
            try {
                ((MaybeSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.onSuccessMapper.apply(t), "The onSuccessMapper returned a null MaybeSource"), MaybeSource.class, "com.byted.broadcast.lite")).subscribe(new InnerObserver());
            } catch (Exception e2) {
                Exceptions.throwIfFatal(e2);
                this.downstream.onError(e2);
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onError(Throwable th) {
            try {
                ((MaybeSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.onErrorMapper.apply(th), "The onErrorMapper returned a null MaybeSource"), MaybeSource.class, "com.byted.broadcast.lite")).subscribe(new InnerObserver());
            } catch (Exception e2) {
                Exceptions.throwIfFatal(e2);
                this.downstream.onError(new CompositeException(th, e2));
            }
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            try {
                ((MaybeSource) ZeusTransformUtils.preCheckCast(ObjectHelper.requireNonNull(this.onCompleteSupplier.call(), "The onCompleteSupplier returned a null MaybeSource"), MaybeSource.class, "com.byted.broadcast.lite")).subscribe(new InnerObserver());
            } catch (Exception e2) {
                Exceptions.throwIfFatal(e2);
                this.downstream.onError(e2);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
        final class InnerObserver implements MaybeObserver<R> {
            InnerObserver() {
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(FlatMapMaybeObserver.this, (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite"));
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onSuccess(R r) {
                FlatMapMaybeObserver.this.downstream.onSuccess(r);
            }

            @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
            public void onError(Throwable th) {
                FlatMapMaybeObserver.this.downstream.onError(th);
            }

            @Override // io.reactivex.MaybeObserver
            public void onComplete() {
                FlatMapMaybeObserver.this.downstream.onComplete();
            }
        }
    }
}
