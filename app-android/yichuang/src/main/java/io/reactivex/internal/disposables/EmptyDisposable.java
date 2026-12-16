package io.reactivex.internal.disposables;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import io.reactivex.CompletableObserver;
import io.reactivex.MaybeObserver;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.internal.fuseable.QueueDisposable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public enum EmptyDisposable implements QueueDisposable<Object> {
    INSTANCE,
    NEVER;

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public void clear() {
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean isEmpty() {
        return true;
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public Object poll() throws Exception {
        return null;
    }

    @Override // io.reactivex.internal.fuseable.QueueFuseable
    public int requestFusion(int i) {
        return i & 2;
    }

    public static EmptyDisposable valueOf(String str) {
        return (EmptyDisposable) ZeusTransformUtils.preCheckCast(Enum.valueOf(EmptyDisposable.class, str), EmptyDisposable.class, "com.byted.broadcast.lite");
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return this == INSTANCE;
    }

    public static void complete(Observer<?> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        observer2.onSubscribe(INSTANCE);
        observer2.onComplete();
    }

    public static void complete(MaybeObserver<?> maybeObserver) {
        MaybeObserver maybeObserver2 = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
        maybeObserver2.onSubscribe(INSTANCE);
        maybeObserver2.onComplete();
    }

    public static void error(Throwable th, Observer<?> observer) {
        Observer observer2 = (Observer) ZeusTransformUtils.wrapperContextForParams(observer, Observer.class, "com.byted.broadcast.lite");
        observer2.onSubscribe(INSTANCE);
        observer2.onError(th);
    }

    public static void complete(CompletableObserver completableObserver) {
        CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
        completableObserver2.onSubscribe(INSTANCE);
        completableObserver2.onComplete();
    }

    public static void error(Throwable th, CompletableObserver completableObserver) {
        CompletableObserver completableObserver2 = (CompletableObserver) ZeusTransformUtils.wrapperContextForParams(completableObserver, CompletableObserver.class, "com.byted.broadcast.lite");
        completableObserver2.onSubscribe(INSTANCE);
        completableObserver2.onError(th);
    }

    public static void error(Throwable th, SingleObserver<?> singleObserver) {
        SingleObserver singleObserver2 = (SingleObserver) ZeusTransformUtils.wrapperContextForParams(singleObserver, SingleObserver.class, "com.byted.broadcast.lite");
        singleObserver2.onSubscribe(INSTANCE);
        singleObserver2.onError(th);
    }

    public static void error(Throwable th, MaybeObserver<?> maybeObserver) {
        MaybeObserver maybeObserver2 = (MaybeObserver) ZeusTransformUtils.wrapperContextForParams(maybeObserver, MaybeObserver.class, "com.byted.broadcast.lite");
        maybeObserver2.onSubscribe(INSTANCE);
        maybeObserver2.onError(th);
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj) {
        throw new UnsupportedOperationException("Should not be called!");
    }

    @Override // io.reactivex.internal.fuseable.SimpleQueue
    public boolean offer(Object obj, Object obj2) {
        throw new UnsupportedOperationException("Should not be called!");
    }
}
