package com.ss.android.ugc.bytex.pthread.base.proxy;

import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.h;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.l;
import kotlin.jvm.internal.v;
import kotlin.jvm.internal.x;
import kotlin.reflect.KProperty;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u0011\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006B\u000f\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB\u001b\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\rB\u0019\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000eB\u0019\b\u0016\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u000fB#\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\u0010B+\b\u0016\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\u0011\u001a\u00020\u0012¢\u0006\u0002\u0010\u0013J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0016R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/proxy/PthreadThread;", "Ljava/lang/Thread;", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxyProvider;", "()V", "runnable", "Ljava/lang/Runnable;", "(Ljava/lang/Runnable;)V", "name", "", "(Ljava/lang/String;)V", "group", "Ljava/lang/ThreadGroup;", "target", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;)V", "(Ljava/lang/ThreadGroup;Ljava/lang/String;)V", "(Ljava/lang/Runnable;Ljava/lang/String;)V", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;)V", "stackSize", "", "(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;J)V", "mThreadProxy", "getMThreadProxy", "()Ljava/lang/Thread;", "mThreadProxy$delegate", "Lkotlin/Lazy;", "getProxy", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxy;", "interrupt", "", "isInterrupted", "", "start", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class PthreadThread extends Thread implements IThreadProxyProvider {
    static final /* synthetic */ KProperty[] $$delegatedProperties = {(KProperty) ZeusTransformUtils.preCheckCast(x.a(new v(x.b(PthreadThread.class), "mThreadProxy", "getMThreadProxy()Ljava/lang/Thread;")), KProperty.class, "com.byted.broadcast.lite")};
    private final Lazy mThreadProxy$delegate;

    public PthreadThread() {
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    public PthreadThread(Runnable runnable) {
        super((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PthreadThread(java.lang.Runnable r3, java.lang.String r4) {
        /*
            r2 = this;
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r3, r0, r1)
            java.lang.Runnable r3 = (java.lang.Runnable) r3
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.d(r4, r0)
            r2.<init>(r3, r4)
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2 r3 = new com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2
            r3.<init>(r2)
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.mThreadProxy$delegate = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread.<init>(java.lang.Runnable, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PthreadThread(String name) {
        super(name);
        l.d(name, "name");
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    public PthreadThread(ThreadGroup threadGroup, Runnable runnable) {
        super(threadGroup, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite"));
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PthreadThread(java.lang.ThreadGroup r3, java.lang.Runnable r4, java.lang.String r5) {
        /*
            r2 = this;
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            java.lang.String r0 = "name"
            kotlin.jvm.internal.l.d(r5, r0)
            r2.<init>(r3, r4, r5)
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2 r3 = new com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2
            r3.<init>(r2)
            java.lang.Class<kotlin.jvm.functions.Function0> r4 = kotlin.jvm.functions.Function0.class
            java.lang.Object r3 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r3, r4, r1)
            kotlin.jvm.functions.Function0 r3 = (kotlin.jvm.functions.Function0) r3
            kotlin.g r3 = kotlin.h.a(r3)
            r2.mThreadProxy$delegate = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread.<init>(java.lang.ThreadGroup, java.lang.Runnable, java.lang.String):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PthreadThread(java.lang.ThreadGroup r9, java.lang.Runnable r10, java.lang.String r11, long r12) {
        /*
            r8 = this;
            java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r10 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r10, r0, r1)
            r4 = r10
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            java.lang.String r10 = "name"
            kotlin.jvm.internal.l.d(r11, r10)
            r2 = r8
            r3 = r9
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6)
            com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2 r9 = new com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread$mThreadProxy$2
            r9.<init>(r8)
            java.lang.Class<kotlin.jvm.functions.Function0> r10 = kotlin.jvm.functions.Function0.class
            java.lang.Object r9 = com.volcengine.zeus.transform.ZeusTransformUtils.preCheckCast(r9, r10, r1)
            kotlin.jvm.functions.Function0 r9 = (kotlin.jvm.functions.Function0) r9
            kotlin.g r9 = kotlin.h.a(r9)
            r8.mThreadProxy$delegate = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThread.<init>(java.lang.ThreadGroup, java.lang.Runnable, java.lang.String, long):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PthreadThread(ThreadGroup threadGroup, String name) {
        super(threadGroup, name);
        l.d(name, "name");
        this.mThreadProxy$delegate = h.a((Function0) ZeusTransformUtils.preCheckCast(new PthreadThread$mThreadProxy$2(this), Function0.class, "com.byted.broadcast.lite"));
    }

    private final Thread getMThreadProxy() {
        Lazy lazy = this.mThreadProxy$delegate;
        KProperty kProperty = $$delegatedProperties[0];
        return (Thread) ZeusTransformUtils.preCheckCast(lazy.a(), Thread.class, "com.byted.broadcast.lite");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.hook.IThreadProxyProvider
    public IThreadProxy getProxy() {
        Thread mThreadProxy = getMThreadProxy();
        if (!ZeusTransformUtils.instanceOf(mThreadProxy, IThreadProxy.class)) {
            mThreadProxy = null;
        }
        return (IThreadProxy) ZeusTransformUtils.preCheckCast(mThreadProxy, IThreadProxy.class, "com.byted.broadcast.lite");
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
