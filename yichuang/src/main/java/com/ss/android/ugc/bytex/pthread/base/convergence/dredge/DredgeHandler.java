package com.ss.android.ugc.bytex.pthread.base.convergence.dredge;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 %2\u00020\u0001:\u0002%&B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0015J\b\u0010\u001e\u001a\u00020\u0004H\u0002J\u0012\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\bH\u0002J\b\u0010!\u001a\u00020\u001cH\u0002J\u0006\u0010\"\u001a\u00020\u001cJ\u000e\u0010#\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020\u0004R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\b@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\u000fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00060\u0019R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006'"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler;", "", "()V", "defaultHandler", "Landroid/os/Handler;", "defaultHandlerThread", "Landroid/os/HandlerThread;", "value", "", "enable", "getEnable", "()Z", "setEnable", "(Z)V", "interval", "", "getInterval", "()J", "setInterval", "(J)V", "mDredgeAbility", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/IDredgeAbility;", "mDredgeState", "Ljava/util/concurrent/atomic/AtomicInteger;", "mDredgeWorker", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler$DredgeWorker;", "mHandler", "bindDredgeAbility", "", "dredgeAbility", "getDefaultHandler", "postDredgeWork", "prepare", "releaseDefaultHandler", "requestDredgePrepare", "setHandler", "handler", "Companion", "DredgeWorker", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class DredgeHandler {
    public static final int STATE_IDLE = 0;
    public static final int STATE_POLLING = 1;
    public static final int STATE_PREPARE = 2;
    private Handler defaultHandler;
    private HandlerThread defaultHandlerThread;
    private volatile boolean enable;
    private IDredgeAbility mDredgeAbility;
    private volatile Handler mHandler;
    private long interval = 100;
    private final DredgeWorker mDredgeWorker = new DredgeWorker();
    private final AtomicInteger mDredgeState = new AtomicInteger();

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler$DredgeWorker;", "Ljava/lang/Runnable;", "(Lcom/ss/android/ugc/bytex/pthread/base/convergence/dredge/DredgeHandler;)V", "run", "", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public final class DredgeWorker implements Runnable {
        public DredgeWorker() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0042, code lost:
        
            if (com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeAbility$p(r4.this$0).dredge() != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:4:0x001a, code lost:
        
            if (com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeAbility$p(r4.this$0).prepare() != false) goto L6;
         */
        /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
        
            com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.postDredgeWork$default(r4.this$0, false, 1, null);
         */
        /* JADX WARN: Code restructure failed: missing block: B:6:0x0045, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
        
            r4.this$0.mDredgeState.set(0);
         */
        /* JADX WARN: Code restructure failed: missing block: B:9:?, code lost:
        
            return;
         */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r4 = this;
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeState$p(r0)
                r1 = 2
                r2 = 1
                boolean r0 = r0.compareAndSet(r1, r2)
                r1 = 0
                r3 = 0
                if (r0 == 0) goto L2c
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeAbility$p(r0)
                boolean r0 = r0.prepare()
                if (r0 == 0) goto L22
            L1c:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.postDredgeWork$default(r0, r3, r2, r1)
                goto L45
            L22:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeState$p(r0)
                r0.set(r3)
                goto L45
            L2c:
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeState$p(r0)
                int r0 = r0.get()
                if (r0 != r2) goto L46
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.IDredgeAbility r0 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeAbility$p(r0)
                boolean r0 = r0.dredge()
                if (r0 == 0) goto L22
                goto L1c
            L45:
                return
            L46:
                java.lang.RuntimeException r0 = new java.lang.RuntimeException
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                r1.<init>()
                java.lang.String r2 = "undesired state: "
                r1.append(r2)
                com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler r2 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.this
                java.util.concurrent.atomic.AtomicInteger r2 = com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.access$getMDredgeState$p(r2)
                r1.append(r2)
                java.lang.String r1 = r1.toString()
                r0.<init>(r1)
                java.lang.Class<java.lang.Throwable> r1 = java.lang.Throwable.class
                java.lang.String r2 = "com.byted.broadcast.lite"
                java.lang.Object r0 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r0, r1, r2)
                java.lang.Throwable r0 = (java.lang.Throwable) r0
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.convergence.dredge.DredgeHandler.DredgeWorker.run():void");
        }
    }

    public static final /* synthetic */ IDredgeAbility access$getMDredgeAbility$p(DredgeHandler dredgeHandler) {
        IDredgeAbility iDredgeAbility = dredgeHandler.mDredgeAbility;
        if (iDredgeAbility == null) {
            l.c("mDredgeAbility");
        }
        return iDredgeAbility;
    }

    private final synchronized Handler getDefaultHandler() {
        Handler handler = this.defaultHandler;
        if (handler != null) {
            return handler;
        }
        HandlerThread handlerThread = new HandlerThread("DredgeHandler");
        this.defaultHandlerThread = handlerThread;
        if (handlerThread == null) {
            l.a();
        }
        handlerThread.start();
        HandlerThread handlerThread2 = this.defaultHandlerThread;
        if (handlerThread2 == null) {
            l.a();
        }
        Handler handler2 = new Handler(handlerThread2.getLooper());
        this.defaultHandler = handler2;
        if (handler2 == null) {
            l.a();
        }
        return handler2;
    }

    private final void postDredgeWork(boolean prepare) {
        Handler handler = this.mHandler;
        if (handler == null) {
            handler = getDefaultHandler();
        }
        handler.postDelayed((Runnable) ZeusTransformUtils.preCheckCast(this.mDredgeWorker, Runnable.class, "com.byted.broadcast.lite"), prepare ? 5 * this.interval : this.interval);
    }

    static /* synthetic */ void postDredgeWork$default(DredgeHandler dredgeHandler, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        dredgeHandler.postDredgeWork(z);
    }

    private final synchronized void releaseDefaultHandler() {
        if (Build.VERSION.SDK_INT >= 18) {
            HandlerThread handlerThread = this.defaultHandlerThread;
            if (handlerThread != null) {
                handlerThread.quitSafely();
            }
        } else {
            HandlerThread handlerThread2 = this.defaultHandlerThread;
            if (handlerThread2 != null) {
                handlerThread2.quit();
            }
        }
        this.defaultHandlerThread = (HandlerThread) ZeusTransformUtils.preCheckCast(null, HandlerThread.class, "com.byted.broadcast.lite");
        this.defaultHandler = (Handler) ZeusTransformUtils.preCheckCast(null, Handler.class, "com.byted.broadcast.lite");
    }

    public final void bindDredgeAbility(IDredgeAbility dredgeAbility) {
        IDredgeAbility dredgeAbility2 = (IDredgeAbility) ZeusTransformUtils.wrapperContextForParams(dredgeAbility, IDredgeAbility.class, "com.byted.broadcast.lite");
        l.d(dredgeAbility2, "dredgeAbility");
        this.mDredgeAbility = dredgeAbility2;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final void requestDredgePrepare() {
        if (this.enable && this.mDredgeState.compareAndSet(0, 2)) {
            postDredgeWork(true);
        }
    }

    public final void setEnable(boolean z) {
        this.enable = z;
        if (z) {
            return;
        }
        releaseDefaultHandler();
    }

    public final void setHandler(Handler handler) {
        l.d(handler, "handler");
        this.mHandler = handler;
        if (!l.a(this.mHandler, this.defaultHandler)) {
            releaseDefaultHandler();
        }
    }

    public final void setInterval(long j) {
        this.interval = j;
    }
}
