package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver;
import com.ss.texturerender.TextureRenderKeys;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\bH\u0016R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/helper/ThreadWorker;", "Ljava/lang/Runnable;", "delegate", "Ljava/lang/Thread;", "skipSetPriority", "", TextureRenderKeys.KEY_IS_CALLBACK, "Lkotlin/Function1;", "", "(Ljava/lang/Thread;ZLkotlin/jvm/functions/Function1;)V", "run", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ThreadWorker implements Runnable {
    private final Function1<Thread, ab> callback;
    private final Thread delegate;
    private final boolean skipSetPriority;

    public ThreadWorker(Thread delegate, boolean z, Function1<? super Thread, ab> function1) {
        Function1<Thread, ab> callback = (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite");
        l.d(delegate, "delegate");
        l.d(callback, "callback");
        this.delegate = delegate;
        this.skipSetPriority = z;
        this.callback = callback;
    }

    public /* synthetic */ ThreadWorker(Thread thread, boolean z, Function1 function1, int i, g gVar) {
        this(thread, (i & 2) != 0 ? false : z, (Function1) ZeusTransformUtils.wrapperContextForParams(function1, Function1.class, "com.byted.broadcast.lite"));
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadLifecycleObserver threadLifecycleObserver = SuperThreadPool.INSTANCE.getThreadLifecycleObserver();
        Thread thread = Thread.currentThread();
        int priority = this.delegate.getPriority();
        try {
            l.b(thread, "thread");
            thread.setName(this.delegate.getName());
            if (!this.skipSetPriority && SuperThreadPool.INSTANCE.getEnablePriority() && thread.getPriority() != priority) {
                thread.setPriority(priority);
            }
            if (threadLifecycleObserver != null) {
                threadLifecycleObserver.onAttach(thread, this.delegate);
            }
            this.callback.invoke(thread);
            LooperHelper.INSTANCE.clearLooper();
            if (threadLifecycleObserver != null) {
                threadLifecycleObserver.onDetach(thread, this.delegate);
            }
        } catch (Throwable th) {
            LooperHelper.INSTANCE.clearLooper();
            if (threadLifecycleObserver != null) {
                l.b(thread, "thread");
                threadLifecycleObserver.onDetach(thread, this.delegate);
            }
            throw th;
        }
    }
}
