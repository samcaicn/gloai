package com.airbnb.lottie;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.airbnb.lottie.opt.OptConfig;
import com.ss.android.ugc.bytex.pthread.base.PThreadExecutorsUtils;
import com.ss.android.ugc.bytex.thread_rename.base.DefaultThreadFactory;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class LottieTask<T> {
    public static Executor EXECUTOR = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("ie/LottieTask"));
    private final Set<LottieListener<Throwable>> failureListeners;
    private final Handler handler;
    private volatile LottieResult<T> result;
    private final Set<LottieListener<T>> successListeners;
    private FutureTask<LottieResult<T>> task;
    private Thread taskObserver;

    public LottieTask(Callable<LottieResult<T>> callable) {
        this((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite"), false);
    }

    LottieTask(Callable<LottieResult<T>> callable, boolean z) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, "com.byted.broadcast.lite");
        this.successListeners = new LinkedHashSet(1);
        this.failureListeners = new LinkedHashSet(1);
        this.handler = new Handler(Looper.getMainLooper());
        this.result = null;
        if (z) {
            try {
                setResult((LottieResult) ZeusTransformUtils.preCheckCast(callable2.call(), LottieResult.class, "com.byted.broadcast.lite"));
                return;
            } catch (Throwable th) {
                setResult(new LottieResult<>(th));
                return;
            }
        }
        if (OptConfig.AB.optSwitch) {
            if (OptConfig.AB.optSafeMode) {
                try {
                    EXECUTOR.execute(new LottieFutureTask(this, callable2));
                    return;
                } catch (Throwable th2) {
                    if (OptConfig.DEBUG) {
                        throw th2;
                    }
                    Log.e(L.TAG, "LottieTask init error:", th2);
                    return;
                }
            }
            EXECUTOR.execute(new LottieFutureTask(this, callable2));
            return;
        }
        FutureTask<LottieResult<T>> futureTask = new FutureTask<>(callable2);
        this.task = futureTask;
        EXECUTOR.execute(futureTask);
        startTaskObserverIfNeeded();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(LottieResult<T> lottieResult) {
        if (this.result != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.result = lottieResult;
        notifyListeners();
    }

    public synchronized LottieTask<T> addListener(LottieListener<T> lottieListener) {
        LottieListener lottieListener2 = (LottieListener) ZeusTransformUtils.wrapperContextForParams(lottieListener, LottieListener.class, "com.byted.broadcast.lite");
        if (this.result != null && this.result.getValue() != null) {
            lottieListener2.onResult(this.result.getValue());
        }
        this.successListeners.add(lottieListener2);
        if (!OptConfig.AB.optSwitch && this.task != null) {
            startTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized LottieTask<T> removeListener(LottieListener<T> lottieListener) {
        this.successListeners.remove((LottieListener) ZeusTransformUtils.wrapperContextForParams(lottieListener, LottieListener.class, "com.byted.broadcast.lite"));
        if (!OptConfig.AB.optSwitch && this.task != null) {
            stopTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized LottieTask<T> addFailureListener(LottieListener<Throwable> lottieListener) {
        LottieListener<Throwable> lottieListener2 = (LottieListener) ZeusTransformUtils.wrapperContextForParams(lottieListener, LottieListener.class, "com.byted.broadcast.lite");
        if (this.result != null && this.result.getException() != null) {
            lottieListener2.onResult(this.result.getException());
        }
        this.failureListeners.add(lottieListener2);
        if (!OptConfig.AB.optSwitch && this.task != null) {
            startTaskObserverIfNeeded();
        }
        return this;
    }

    public synchronized LottieTask<T> removeFailureListener(LottieListener<Throwable> lottieListener) {
        this.failureListeners.remove((LottieListener) ZeusTransformUtils.wrapperContextForParams(lottieListener, LottieListener.class, "com.byted.broadcast.lite"));
        if (!OptConfig.AB.optSwitch && this.task != null) {
            stopTaskObserverIfNeeded();
        }
        return this;
    }

    private void notifyListeners() {
        this.handler.post(new Runnable() { // from class: com.airbnb.lottie.LottieTask.1
            @Override // java.lang.Runnable
            public void run() {
                if (LottieTask.this.result != null) {
                    if (OptConfig.AB.optSwitch || LottieTask.this.task == null || !LottieTask.this.task.isCancelled()) {
                        LottieResult lottieResult = LottieTask.this.result;
                        if (lottieResult.getValue() != null) {
                            LottieTask.this.notifySuccessListeners(lottieResult.getValue());
                        } else {
                            LottieTask.this.notifyFailureListeners(lottieResult.getException());
                        }
                    }
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifySuccessListeners(T t) {
        Iterator it = new ArrayList(this.successListeners).iterator();
        while (it.hasNext()) {
            ((LottieListener) ZeusTransformUtils.preCheckCast(it.next(), LottieListener.class, "com.byted.broadcast.lite")).onResult(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void notifyFailureListeners(Throwable th) {
        ArrayList arrayList = new ArrayList(this.failureListeners);
        if (arrayList.isEmpty()) {
            Log.w(L.TAG, "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) ZeusTransformUtils.preCheckCast(it.next(), LottieListener.class, "com.byted.broadcast.lite")).onResult(th);
        }
    }

    private synchronized void startTaskObserverIfNeeded() {
        if (!taskObserverAlive() && this.result == null) {
            Thread thread = new Thread("LottieTaskObserver") { // from class: com.airbnb.lottie.LottieTask.2
                private boolean taskComplete = false;

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    while (!isInterrupted() && !this.taskComplete) {
                        if (LottieTask.this.task.isDone()) {
                            try {
                                LottieTask lottieTask = LottieTask.this;
                                lottieTask.setResult((LottieResult) ZeusTransformUtils.preCheckCast(lottieTask.task.get(), LottieResult.class, "com.byted.broadcast.lite"));
                            } catch (InterruptedException | ExecutionException e) {
                                LottieTask.this.setResult(new LottieResult(e));
                            }
                            this.taskComplete = true;
                            LottieTask.this.stopTaskObserverIfNeeded();
                        }
                    }
                }
            };
            this.taskObserver = thread;
            thread.start();
            L.debug("Starting TaskObserver thread");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void stopTaskObserverIfNeeded() {
        if (taskObserverAlive()) {
            if (this.successListeners.isEmpty() || this.result != null) {
                this.taskObserver.interrupt();
                this.taskObserver = null;
                L.debug("Stopping TaskObserver thread");
            }
        }
    }

    private boolean taskObserverAlive() {
        Thread thread = this.taskObserver;
        return thread != null && thread.isAlive();
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
    private class LottieFutureTask extends FutureTask<LottieResult<T>> {
        final /* synthetic */ LottieTask this$0;

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        LottieFutureTask(com.airbnb.lottie.LottieTask r3, java.util.concurrent.Callable<com.airbnb.lottie.LottieResult<T>> r4) {
            /*
                r2 = this;
                java.lang.Class<java.util.concurrent.Callable> r0 = java.util.concurrent.Callable.class
                java.lang.String r1 = "com.byted.broadcast.lite"
                java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                java.util.concurrent.Callable r4 = (java.util.concurrent.Callable) r4
                r2.this$0 = r3
                r2.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.LottieTask.LottieFutureTask.<init>(com.airbnb.lottie.LottieTask, java.util.concurrent.Callable):void");
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (isCancelled()) {
                return;
            }
            try {
                this.this$0.setResult((LottieResult) ZeusTransformUtils.preCheckCast(get(), LottieResult.class, "com.byted.broadcast.lite"));
            } catch (InterruptedException | ExecutionException e) {
                this.this$0.setResult(new LottieResult(e));
            }
        }
    }
}
