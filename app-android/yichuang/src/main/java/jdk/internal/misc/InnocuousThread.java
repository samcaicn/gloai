package jdk.internal.misc;

import java.lang.Thread;
import java.security.AccessControlContext;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.ProtectionDomain;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_41_039.dex */
public final class InnocuousThread extends Thread {
    private static final AccessControlContext ACC;
    private static final long CONTEXTCLASSLOADER;
    private static final long INHERITABLE_THREAD_LOCALS;
    private static final long INHERITEDACCESSCONTROLCONTEXT;
    private static final ThreadGroup INNOCUOUSTHREADGROUP;
    private static final long THREAD_LOCALS;
    private static final Unsafe UNSAFE;
    private static final AtomicInteger threadNumber = new AtomicInteger(1);
    private volatile boolean hasRun;

    static {
        try {
            ACC = new AccessControlContext(new ProtectionDomain[]{new ProtectionDomain(null, null)});
            UNSAFE = Unsafe.getUnsafe();
            THREAD_LOCALS = UNSAFE.objectFieldOffset(Thread.class, "threadLocals");
            INHERITABLE_THREAD_LOCALS = UNSAFE.objectFieldOffset(Thread.class, "inheritableThreadLocals");
            INHERITEDACCESSCONTROLCONTEXT = UNSAFE.objectFieldOffset(Thread.class, "inheritedAccessControlContext");
            CONTEXTCLASSLOADER = UNSAFE.objectFieldOffset(Thread.class, "contextClassLoader");
            long tg = UNSAFE.objectFieldOffset(Thread.class, "group");
            long gp = UNSAFE.objectFieldOffset(ThreadGroup.class, "parent");
            ThreadGroup group = (ThreadGroup) UNSAFE.getReference(Thread.currentThread(), tg);
            while (group != null) {
                ThreadGroup parent = (ThreadGroup) UNSAFE.getReference(group, gp);
                if (parent == null) {
                    break;
                } else {
                    group = parent;
                }
            }
            final ThreadGroup root = group;
            INNOCUOUSTHREADGROUP = (ThreadGroup) AccessController.doPrivileged(new PrivilegedAction<ThreadGroup>() { // from class: jdk.internal.misc.InnocuousThread.3
                @Override // java.security.PrivilegedAction
                public ThreadGroup run() {
                    return new ThreadGroup(ThreadGroup.this, "InnocuousThreadGroup");
                }
            });
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    private static String newName() {
        return "InnocuousThread-" + threadNumber.getAndIncrement();
    }

    public static Thread newThread(Runnable target) {
        return newThread(newName(), target);
    }

    public static Thread newThread(final String name, final Runnable target) {
        return (Thread) AccessController.doPrivileged(new PrivilegedAction<Thread>() { // from class: jdk.internal.misc.InnocuousThread.1
            @Override // java.security.PrivilegedAction
            public Thread run() {
                return new InnocuousThread(InnocuousThread.INNOCUOUSTHREADGROUP, Runnable.this, name, ClassLoader.getSystemClassLoader());
            }
        });
    }

    public static Thread newSystemThread(Runnable target) {
        return newSystemThread(newName(), target);
    }

    public static Thread newSystemThread(final String name, final Runnable target) {
        return (Thread) AccessController.doPrivileged(new PrivilegedAction<Thread>() { // from class: jdk.internal.misc.InnocuousThread.2
            @Override // java.security.PrivilegedAction
            public Thread run() {
                return new InnocuousThread(InnocuousThread.INNOCUOUSTHREADGROUP, Runnable.this, name, null);
            }
        });
    }

    private InnocuousThread(ThreadGroup group, Runnable target, String name, ClassLoader tccl) {
        super(group, target, name, 0L, false);
        UNSAFE.putReferenceRelease(this, INHERITEDACCESSCONTROLCONTEXT, ACC);
        UNSAFE.putReferenceRelease(this, CONTEXTCLASSLOADER, tccl);
    }

    @Override // java.lang.Thread
    public void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler x) {
    }

    @Override // java.lang.Thread
    public void setContextClassLoader(ClassLoader cl) {
        if (cl == null) {
            super.setContextClassLoader(null);
            return;
        }
        throw new SecurityException("setContextClassLoader");
    }

    public final void eraseThreadLocals() {
        UNSAFE.putReference(this, THREAD_LOCALS, null);
        UNSAFE.putReference(this, INHERITABLE_THREAD_LOCALS, null);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        if (Thread.currentThread() == this && !this.hasRun) {
            this.hasRun = true;
            super.run();
        }
    }
}
