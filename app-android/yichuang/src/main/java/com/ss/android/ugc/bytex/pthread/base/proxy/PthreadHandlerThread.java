package com.ss.android.ugc.bytex.pthread.base.proxy;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.ab;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005B\u0017\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\b\u0010\u001d\u001a\u00020\fH\u0016J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020\"H\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0018\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/proxy/PthreadHandlerThread;", "Landroid/os/HandlerThread;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxyProvider;", "name", "", "(Ljava/lang/String;)V", "priority", "", "(Ljava/lang/String;I)V", "mLock", "Ljava/lang/Object;", "mLooper", "Landroid/os/Looper;", "getMLooper", "()Landroid/os/Looper;", "setMLooper", "(Landroid/os/Looper;)V", "mPriority", "mThreadProxy", "Ljava/lang/Thread;", "getMThreadProxy", "()Ljava/lang/Thread;", "mThreadProxy$delegate", "Lkotlin/Lazy;", "mTid", "getMTid", "()I", "setMTid", "(I)V", "getLooper", "getProxy", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxy;", "getThreadId", "interrupt", "", "isInterrupted", "", "run", "start", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PthreadHandlerThread extends HandlerThread implements IThreadProxyProvider {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PthreadHandlerThread.class), "mThreadProxy", "getMThreadProxy()Ljava/lang/Thread;")), KProperty.class, "com.byted.broadcast.lite")};
    private final Object mLock;
    private Looper mLooper;
    private int mPriority;
    private final Lazy mThreadProxy$delegate;
    private int mTid;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PthreadHandlerThread(String name) {
        super(name);
        l.d(name, "name");
        this.mTid = -1;
        this.mLock = new Object();
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadHandlerThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PthreadHandlerThread(String name, int i) {
        super(name, i);
        l.d(name, "name");
        this.mTid = -1;
        this.mLock = new Object();
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadHandlerThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    private final Thread getMThreadProxy() {
        Lazy lazy = this.mThreadProxy$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (Thread) ZeusTransformUtils.preCheckCast(lazy.a(), Thread.class, "com.byted.broadcast.lite");
    }

    @Override // android.os.HandlerThread
    public Looper getLooper() {
        Looper looper = this.mLooper;
        if (looper != null) {
            return looper;
        }
        synchronized (this.mLock) {
            if (this.mLooper == null) {
                this.mLock.wait();
                ab abVar = ab.a;
            }
        }
        Looper looper2 = this.mLooper;
        if (looper2 == null) {
            l.a();
        }
        return looper2;
    }

    public final Looper getMLooper() {
        return this.mLooper;
    }

    public final int getMTid() {
        return this.mTid;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public IThreadProxy getProxy() {
        Thread mThreadProxy = getMThreadProxy();
        if (!ZeusTransformUtils.instanceOf(mThreadProxy, IThreadProxy.class)) {
            mThreadProxy = null;
        }
        return (IThreadProxy) ZeusTransformUtils.preCheckCast(mThreadProxy, IThreadProxy.class, "com.byted.broadcast.lite");
    }

    @Override // android.os.HandlerThread
    public int getThreadId() {
        return this.mTid;
    }

    @Override // java.lang.Thread
    public void interrupt() {
        Thread mThreadProxy = getMThreadProxy();
        if (mThreadProxy != null) {
            mThreadProxy.interrupt();
        } else {
            super.interrupt();
        }
    }

    @Override // java.lang.Thread
    public boolean isInterrupted() {
        Thread mThreadProxy = getMThreadProxy();
        return mThreadProxy != null ? mThreadProxy.isInterrupted() : super.isInterrupted();
    }

    @Override // android.os.HandlerThread, java.lang.Thread, java.lang.Runnable
    public void run() {
        this.mTid = Process.myTid();
        Looper.prepare();
        synchronized (this.mLock) {
            this.mLooper = Looper.myLooper();
            this.mLock.notifyAll();
            ab abVar = ab.a;
        }
        Process.setThreadPriority(this.mPriority);
        onLooperPrepared();
        Looper.loop();
        this.mTid = -1;
    }

    public final void setMLooper(Looper looper) {
        this.mLooper = looper;
    }

    public final void setMTid(int i) {
        this.mTid = i;
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        Thread mThreadProxy = getMThreadProxy();
        if (mThreadProxy != null) {
            mThreadProxy.start();
        } else {
            super.start();
        }
    }
}
