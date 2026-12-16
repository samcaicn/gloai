package com.bytedance.ies.xelement.bytedlottie.xutil;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieResult;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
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

/* compiled from: TaskManager.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class b<T> {
    public Executor a;
    private Thread b;
    private final Set<LottieListener<T>> c;
    private final Set<LottieListener<Throwable>> d;
    private final Handler e;
    private final FutureTask<LottieResult<T>> f;
    private volatile LottieResult<T> g;

    public b(Callable<LottieResult<T>> callable) {
        this((Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), false);
    }

    b(Callable<LottieResult<T>> callable, boolean z) {
        Callable callable2 = (Callable) ZeusTransformUtils.wrapperContextForParams(callable, Callable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = PThreadExecutorsUtils.newCachedThreadPool(new DefaultThreadFactory("l/TaskManager"));
        this.c = new LinkedHashSet(1);
        this.d = new LinkedHashSet(1);
        this.e = new Handler(Looper.getMainLooper());
        this.g = null;
        FutureTask<LottieResult<T>> futureTask = new FutureTask<>(callable2);
        this.f = futureTask;
        if (z) {
            try {
                setResult((LottieResult) ZeusTransformUtils.preCheckCast(callable2.call(), LottieResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                return;
            } catch (Throwable th) {
                setResult(new LottieResult<>(th));
                return;
            }
        }
        this.a.execute(futureTask);
        b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setResult(LottieResult<T> lottieResult) {
        if (this.g != null) {
            throw new IllegalStateException("A task may only be set once.");
        }
        this.g = lottieResult;
        a();
    }

    private void a() {
        this.e.post(new Runnable() { // from class: com.bytedance.ies.xelement.bytedlottie.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                if (b.this.g == null || b.this.f.isCancelled()) {
                    return;
                }
                LottieResult lottieResult = b.this.g;
                if (lottieResult.getValue() != null) {
                    b.this.a((b) lottieResult.getValue());
                } else {
                    b.this.a(lottieResult.getException());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(T t) {
        Iterator it = new ArrayList(this.c).iterator();
        while (it.hasNext()) {
            ((LottieListener) ZeusTransformUtils.preCheckCast(it.next(), LottieListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onResult(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Throwable th) {
        ArrayList arrayList = new ArrayList(this.d);
        if (arrayList.isEmpty()) {
            Log.w("LOTTIE", "Lottie encountered an error but no failure listener was added.", th);
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((LottieListener) ZeusTransformUtils.preCheckCast(it.next(), LottieListener.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).onResult(th);
        }
    }

    private synchronized void b() {
        if (!d() && this.g == null) {
            Thread thread = new Thread("LynxLottieTaskObserver") { // from class: com.bytedance.ies.xelement.bytedlottie.a.b.2
                private boolean b = false;

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    while (!isInterrupted() && !this.b) {
                        if (b.this.f.isDone()) {
                            try {
                                b bVar = b.this;
                                bVar.setResult((LottieResult) ZeusTransformUtils.preCheckCast(bVar.f.get(), LottieResult.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
                            } catch (InterruptedException | ExecutionException e) {
                                b.this.setResult(new LottieResult(e));
                            }
                            this.b = true;
                            b.this.c();
                        }
                    }
                }
            };
            this.b = thread;
            thread.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void c() {
        if (d()) {
            if (this.c.isEmpty() || this.g != null) {
                this.b.interrupt();
                this.b = null;
            }
        }
    }

    private boolean d() {
        Thread thread = this.b;
        return thread != null && thread.isAlive();
    }
}
