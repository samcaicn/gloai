package io.reactivex.internal.operators.maybe;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class MaybePeek<T> extends AbstractMaybeWithUpstream<T, T> {
    final Action onAfterTerminate;
    final Action onCompleteCall;
    final Action onDisposeCall;
    final Consumer<? super Throwable> onErrorCall;
    final Consumer<? super Disposable> onSubscribeCall;
    final Consumer<? super T> onSuccessCall;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MaybePeek(io.reactivex.MaybeSource<T> r3, io.reactivex.functions.Consumer<? super io.reactivex.disposables.Disposable> r4, io.reactivex.functions.Consumer<? super T> r5, io.reactivex.functions.Consumer<? super java.lang.Throwable> r6, io.reactivex.functions.Action r7, io.reactivex.functions.Action r8, io.reactivex.functions.Action r9) {
        /*
            r2 = this;
            java.lang.Class<io.reactivex.MaybeSource> r0 = io.reactivex.MaybeSource.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            io.reactivex.MaybeSource r3 = (io.reactivex.MaybeSource) r3
            java.lang.Class<io.reactivex.functions.Consumer> r0 = io.reactivex.functions.Consumer.class
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            io.reactivex.functions.Consumer r4 = (io.reactivex.functions.Consumer) r4
            java.lang.Class<io.reactivex.functions.Consumer> r0 = io.reactivex.functions.Consumer.class
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            io.reactivex.functions.Consumer r5 = (io.reactivex.functions.Consumer) r5
            java.lang.Class<io.reactivex.functions.Consumer> r0 = io.reactivex.functions.Consumer.class
            java.lang.Object r6 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r6, r0, r1)
            io.reactivex.functions.Consumer r6 = (io.reactivex.functions.Consumer) r6
            java.lang.Class<io.reactivex.functions.Action> r0 = io.reactivex.functions.Action.class
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            io.reactivex.functions.Action r7 = (io.reactivex.functions.Action) r7
            java.lang.Class<io.reactivex.functions.Action> r0 = io.reactivex.functions.Action.class
            java.lang.Object r8 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r8, r0, r1)
            io.reactivex.functions.Action r8 = (io.reactivex.functions.Action) r8
            java.lang.Class<io.reactivex.functions.Action> r0 = io.reactivex.functions.Action.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r9, r0, r1)
            io.reactivex.functions.Action r9 = (io.reactivex.functions.Action) r9
            r2.<init>(r3)
            r2.onSubscribeCall = r4
            r2.onSuccessCall = r5
            r2.onErrorCall = r6
            r2.onCompleteCall = r7
            r2.onAfterTerminate = r8
            r2.onDisposeCall = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.maybe.MaybePeek.<init>(io.reactivex.MaybeSource, io.reactivex.functions.Consumer, io.reactivex.functions.Consumer, io.reactivex.functions.Consumer, io.reactivex.functions.Action, io.reactivex.functions.Action, io.reactivex.functions.Action):void");
    }

    @Override // io.reactivex.Maybe
    public void subscribeActual(MaybeObserver<? super T> maybeObserver) {
        this.source.subscribe(new MaybePeekObserver((MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite"), this));
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    static final class MaybePeekObserver<T> implements MaybeObserver<T>, Disposable {
        final MaybeObserver<? super T> downstream;
        final MaybePeek<T> parent;
        Disposable upstream;

        MaybePeekObserver(MaybeObserver<? super T> maybeObserver, MaybePeek<T> maybePeek) {
            this.downstream = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
            this.parent = maybePeek;
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            try {
                this.parent.onDisposeCall.run();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(th);
            }
            this.upstream.dispose();
            this.upstream = DisposableHelper.DISPOSED;
        }

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.upstream.isDisposed();
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSubscribe(Disposable disposable) {
            Disposable disposable2 = (Disposable) ZeusTransformUtils.wrapperContextForParams(disposable, Disposable.class, "com.byted.broadcast.lite");
            if (DisposableHelper.validate(this.upstream, disposable2)) {
                try {
                    this.parent.onSubscribeCall.accept(disposable2);
                    this.upstream = disposable2;
                    this.downstream.onSubscribe(this);
                } catch (Throwable th) {
                    Exceptions.throwIfFatal(th);
                    disposable2.dispose();
                    this.upstream = DisposableHelper.DISPOSED;
                    EmptyDisposable.error(th, this.downstream);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onSuccess(T t) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.parent.onSuccessCall.accept(t);
                this.upstream = DisposableHelper.DISPOSED;
                this.downstream.onSuccess(t);
                onAfterTerminate();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                onErrorInner(th);
            }
        }

        @Override // io.reactivex.MaybeObserver, io.reactivex.SingleObserver
        public void onError(Throwable th) {
            if (this.upstream == DisposableHelper.DISPOSED) {
                RxJavaPlugins.onError(th);
            } else {
                onErrorInner(th);
            }
        }

        void onErrorInner(Throwable th) {
            try {
                this.parent.onErrorCall.accept(th);
            } catch (Throwable th2) {
                Exceptions.throwIfFatal(th2);
                th = new CompositeException(th, th2);
            }
            this.upstream = DisposableHelper.DISPOSED;
            this.downstream.onError(th);
            onAfterTerminate();
        }

        @Override // io.reactivex.MaybeObserver
        public void onComplete() {
            if (this.upstream == DisposableHelper.DISPOSED) {
                return;
            }
            try {
                this.parent.onCompleteCall.run();
                this.upstream = DisposableHelper.DISPOSED;
                this.downstream.onComplete();
                onAfterTerminate();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                onErrorInner(th);
            }
        }

        void onAfterTerminate() {
            try {
                this.parent.onAfterTerminate.run();
            } catch (Throwable th) {
                Exceptions.throwIfFatal(th);
                RxJavaPlugins.onError(th);
            }
        }
    }
}
