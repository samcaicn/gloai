package com.ttnet.org.chromium.base;

import android.os.Handler;
import com.ttnet.org.chromium.base.Promise;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class Promise<T> {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private Exception mRejectReason;
    private T mResult;
    private boolean mThrowingRejectionHandler;
    private int mState = 0;
    private final List<Callback<T>> mFulfillCallbacks = new LinkedList();
    private final List<Callback<Exception>> mRejectCallbacks = new LinkedList();
    private final Thread mThread = Thread.currentThread();
    private final Handler mHandler = new Handler();

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface AsyncFunction<A, R> {
        Promise<R> apply(A a);
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface Function<A, R> {
        R apply(A a);
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    private @interface PromiseState {
        public static final int FULFILLED = 1;
        public static final int REJECTED = 2;
        public static final int UNFULFILLED = 0;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static class UnhandledRejectionException extends RuntimeException {
        public UnhandledRejectionException(String str, Throwable th) {
            super(str, th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Callback callback, Object obj) {
        ((Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite")).onResult(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(AsyncFunction asyncFunction, final Promise promise, Object obj) {
        try {
            Promise apply = ((AsyncFunction) ZeusTransformUtils.wrapperContextForParams(asyncFunction, AsyncFunction.class, "com.byted.broadcast.lite")).apply(obj);
            Objects.requireNonNull(promise);
            Callback<T> callback = new Callback() { // from class: com.ttnet.org.chromium.base.-$$Lambda$9Upca4gyXIiOJEcVqy3DvlA5Mhk
                @Override // com.ttnet.org.chromium.base.Callback
                public final void onResult(Object obj2) {
                    Promise.this.fulfill(obj2);
                }
            };
            Objects.requireNonNull(promise);
            apply.then(callback, new $$Lambda$EZnZNrcCA72vS8z3mA_yvnO1EPY(promise));
        } catch (Exception e2) {
            promise.reject(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a(Promise promise, Function function, Object obj) {
        try {
            promise.fulfill(((Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite")).apply(obj));
        } catch (Exception e2) {
            promise.reject(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Exception exc) {
        throw new UnhandledRejectionException("Promise was rejected without a rejection handler.", exc);
    }

    private void checkThread() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void exceptInner(Callback<Exception> callback) {
        Callback<S> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        int i = this.mState;
        if (i == 2) {
            postCallbackToLooper(callback2, this.mRejectReason);
        } else if (i == 0) {
            this.mRejectCallbacks.add(callback2);
        }
    }

    public static <T> Promise<T> fulfilled(T t) {
        Promise<T> promise = new Promise<>();
        promise.fulfill(t);
        return promise;
    }

    private <S> void postCallbackToLooper(Callback<S> callback, final S s) {
        final Callback callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        this.mHandler.post(new Runnable() { // from class: com.ttnet.org.chromium.base.-$$Lambda$Promise$0w0szDAEh5sff9EaxwcPl1AytmI
            @Override // java.lang.Runnable
            public final void run() {
                Promise.a(Callback.this, s);
            }
        });
    }

    private void thenInner(Callback<T> callback) {
        Callback<S> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        int i = this.mState;
        if (i == 1) {
            postCallbackToLooper(callback2, this.mResult);
        } else if (i == 0) {
            this.mFulfillCallbacks.add(callback2);
        }
    }

    public void except(Callback<Exception> callback) {
        Callback<Exception> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        checkThread();
        exceptInner(callback2);
    }

    public void fulfill(T t) {
        checkThread();
        this.mState = 1;
        this.mResult = t;
        Iterator<Callback<T>> it = this.mFulfillCallbacks.iterator();
        while (it.hasNext()) {
            postCallbackToLooper((Callback) ZeusTransformUtils.preCheckCast(it.next(), Callback.class, "com.byted.broadcast.lite"), t);
        }
        this.mFulfillCallbacks.clear();
    }

    public T getResult() {
        return this.mResult;
    }

    public boolean isFulfilled() {
        checkThread();
        return this.mState == 1;
    }

    public boolean isRejected() {
        checkThread();
        return this.mState == 2;
    }

    public void reject() {
        reject(null);
    }

    public void reject(Exception exc) {
        checkThread();
        this.mState = 2;
        this.mRejectReason = exc;
        Iterator<Callback<Exception>> it = this.mRejectCallbacks.iterator();
        while (it.hasNext()) {
            postCallbackToLooper((Callback) ZeusTransformUtils.preCheckCast(it.next(), Callback.class, "com.byted.broadcast.lite"), exc);
        }
        this.mRejectCallbacks.clear();
    }

    public <R> Promise<R> then(AsyncFunction<T, R> asyncFunction) {
        final AsyncFunction asyncFunction2 = (AsyncFunction) ZeusTransformUtils.wrapperContextForParams(asyncFunction, AsyncFunction.class, "com.byted.broadcast.lite");
        checkThread();
        final Promise<R> promise = new Promise<>();
        thenInner(new Callback() { // from class: com.ttnet.org.chromium.base.-$$Lambda$Promise$qxj2rRh7ArYBq04DAj4HjygOkSk
            @Override // com.ttnet.org.chromium.base.Callback
            public final void onResult(Object obj) {
                Promise.a(Promise.AsyncFunction.this, promise, obj);
            }
        });
        exceptInner(new $$Lambda$EZnZNrcCA72vS8z3mA_yvnO1EPY(promise));
        return promise;
    }

    public <R> Promise<R> then(Function<T, R> function) {
        final Function function2 = (Function) ZeusTransformUtils.wrapperContextForParams(function, Function.class, "com.byted.broadcast.lite");
        checkThread();
        final Promise<R> promise = new Promise<>();
        thenInner(new Callback() { // from class: com.ttnet.org.chromium.base.-$$Lambda$Promise$W4OqxUhXC_zSGdaOXZcZH53obmQ
            @Override // com.ttnet.org.chromium.base.Callback
            public final void onResult(Object obj) {
                Promise.a(Promise.this, function2, obj);
            }
        });
        exceptInner(new $$Lambda$EZnZNrcCA72vS8z3mA_yvnO1EPY(promise));
        return promise;
    }

    public void then(Callback<T> callback) {
        Callback<T> callback2 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        checkThread();
        if (this.mThrowingRejectionHandler) {
            thenInner(callback2);
        } else {
            then(callback2, new Callback() { // from class: com.ttnet.org.chromium.base.-$$Lambda$Promise$xOlYeGFXmzWleSb5MHiL9phDsd0
                @Override // com.ttnet.org.chromium.base.Callback
                public final void onResult(Object obj) {
                    Promise.a((Exception) obj);
                }
            });
            this.mThrowingRejectionHandler = true;
        }
    }

    public void then(Callback<T> callback, Callback<Exception> callback2) {
        Callback<T> callback3 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback, Callback.class, "com.byted.broadcast.lite");
        Callback<Exception> callback4 = (Callback) ZeusTransformUtils.wrapperContextForParams(callback2, Callback.class, "com.byted.broadcast.lite");
        checkThread();
        thenInner(callback3);
        exceptInner(callback4);
    }
}
