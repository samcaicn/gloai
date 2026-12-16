package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.ss.android.ugc.bytex.pthread.base.convergence.helper.ThreadWorker;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u00102\u00020\u00012\u00020\u0002:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\n\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\b\u0010\r\u001a\u00020\u0005H\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\b\u0010\u000f\u001a\u00020\fH\u0016R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0001X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadProxy;", "Ljava/lang/Thread;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxy;", "mDelegate", "mSkipSetPriority", "", "(Ljava/lang/Thread;Z)V", "mAttachThread", "mRunState", "Ljava/util/concurrent/atomic/AtomicInteger;", "getAttachThread", "interrupt", "", "isInterrupted", "isRealAlive", "start", "Companion", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ThreadProxy extends Thread implements IThreadProxy {
    private static final int STATE_IDLE = 0;
    private static final int STATE_READY = 1;
    private static final int STATE_RUNNING = 2;
    private static final int STATE_TERMINATION = -1;
    private volatile Thread mAttachThread;
    private final Thread mDelegate;
    private final AtomicInteger mRunState;
    private final boolean mSkipSetPriority;

    public ThreadProxy(Thread mDelegate, boolean z) {
        l.d(mDelegate, "mDelegate");
        this.mDelegate = mDelegate;
        this.mSkipSetPriority = z;
        this.mRunState = new AtomicInteger(0);
    }

    public /* synthetic */ ThreadProxy(Thread thread, boolean z, int i, g gVar) {
        this(thread, (i & 2) != 0 ? false : z);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    /* renamed from: getAttachThread, reason: from getter */
    public Thread getMAttachThread() {
        return this.mAttachThread;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        Thread thread = this.mAttachThread;
        if (thread != null) {
            thread.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        Thread thread = this.mAttachThread;
        if (thread != null) {
            return thread.isInterrupted();
        }
        return false;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy
    public boolean isRealAlive() {
        return this.mRunState.get() > 0;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        if (this.mRunState.compareAndSet(0, 1)) {
            SuperThreadPool.INSTANCE.execute((Runnable) ZeusTransformUtils.preCheckCast(new ThreadWorker(this.mDelegate, this.mSkipSetPriority, (Function1) ZeusTransformUtils.preCheckCast(new ThreadProxy$start$1(this), Function1.class, "com.byted.broadcast.lite")), Runnable.class, "com.byted.broadcast.lite"));
        }
    }
}
