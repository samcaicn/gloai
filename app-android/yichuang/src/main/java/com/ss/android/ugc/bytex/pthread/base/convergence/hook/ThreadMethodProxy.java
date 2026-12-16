package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.lang.Thread;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001d\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¢\u0006\u0002\u0010\nJ\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J \u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0007J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0016H\u0007J\u0018\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0004H\u0007J\u000e\u0010\u0019\u001a\u0004\u0018\u00010\u001a*\u00020\u0006H\u0002¨\u0006\u001b"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadMethodProxy;", "", "()V", "countStackFrames", "", "thread", "Ljava/lang/Thread;", "getStackTrace", "", "Ljava/lang/StackTraceElement;", "(Ljava/lang/Thread;)[Ljava/lang/StackTraceElement;", "getState", "Ljava/lang/Thread$State;", "isAlive", "", "join", "", "millis", "", "nanos", "setName", "name", "", "setPriority", "newPriority", "getProxy", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/IThreadProxy;", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ThreadMethodProxy {
    public static final ThreadMethodProxy INSTANCE = new ThreadMethodProxy();

    private ThreadMethodProxy() {
    }

    @JvmStatic
    public static final int countStackFrames(Thread thread) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        return thread.countStackFrames();
    }

    private final IThreadProxy getProxy(Thread thread) {
        if (ZeusTransformUtils.instanceOf(thread, IThreadProxyProvider.class)) {
            return ((IThreadProxyProvider) ZeusTransformUtils.preCheckCast(thread, IThreadProxyProvider.class, "com.byted.broadcast.lite")).getProxy();
        }
        if (ZeusTransformUtils.instanceOf(thread, IThreadProxy.class)) {
            return (IThreadProxy) ZeusTransformUtils.preCheckCast(thread, IThreadProxy.class, "com.byted.broadcast.lite");
        }
        return null;
    }

    @JvmStatic
    public static final StackTraceElement[] getStackTrace(Thread thread) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        StackTraceElement[] stackTrace = thread.getStackTrace();
        l.b(stackTrace, "(thread.getProxy()?.getA…d() ?: thread).stackTrace");
        return stackTrace;
    }

    @JvmStatic
    public static final Thread.State getState(Thread thread) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        Thread.State state = thread.getState();
        l.b(state, "(thread.getProxy()?.getA…Thread() ?: thread).state");
        return state;
    }

    @JvmStatic
    public static final boolean isAlive(Thread thread) {
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        return proxy != null ? proxy.isRealAlive() : thread.isAlive();
    }

    @JvmStatic
    public static final void join(Thread thread) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        thread.join();
    }

    @JvmStatic
    public static final void join(Thread thread, long millis) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        thread.join(millis);
    }

    @JvmStatic
    public static final void join(Thread thread, long millis, int nanos) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            thread = attachThread;
        }
        thread.join(millis, nanos);
    }

    @JvmStatic
    public static final void setName(Thread thread, String name) {
        Thread attachThread;
        l.d(thread, "thread");
        l.d(name, "name");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            attachThread.setName(name);
        }
        thread.setName(name);
    }

    @JvmStatic
    public static final void setPriority(Thread thread, int newPriority) {
        Thread attachThread;
        l.d(thread, "thread");
        IThreadProxy proxy = INSTANCE.getProxy(thread);
        if (proxy != null && (attachThread = proxy.getAttachThread()) != null) {
            attachThread.setPriority(newPriority);
        }
        thread.setPriority(newPriority);
    }
}
