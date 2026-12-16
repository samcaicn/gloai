package com.ss.android.ugc.bytex.pthread.base.convergence;

import com.ss.android.ugc.bytex.pthread.base.convergence.executor.DefaultThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.executor.IExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.ThreadLifecycleObserver;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 J\u000e\u0010!\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0004J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001a\u0010\u000e\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001a\u0010\u0011\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006'"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/SuperThreadPool;", "", "()V", "ENABLE_HANDLER_THREAD", "", "ENABLE_SCHEDULED_THREAD", "ENABLE_THREAD", "ENABLE_THREAD_POOL", "allowAllCoreThreadTimeOut", "", "getAllowAllCoreThreadTimeOut", "()Z", "setAllowAllCoreThreadTimeOut", "(Z)V", "enableBlockFetchTask", "getEnableBlockFetchTask", "setEnableBlockFetchTask", "enablePriority", "getEnablePriority", "setEnablePriority", "mEnable", "mExecutor", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/executor/IExecutor;", "threadLifecycleObserver", "Lcom/ss/android/ugc/bytex/pthread/base/convergence/external/ThreadLifecycleObserver;", "getThreadLifecycleObserver", "()Lcom/ss/android/ugc/bytex/pthread/base/convergence/external/ThreadLifecycleObserver;", "setThreadLifecycleObserver", "(Lcom/ss/android/ugc/bytex/pthread/base/convergence/external/ThreadLifecycleObserver;)V", "execute", "", "runnable", "Ljava/lang/Runnable;", "isEnable", "enableType", "setEnableType", "enable", "setExecutor", "executor", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class SuperThreadPool {
    public static final int ENABLE_HANDLER_THREAD = 4;
    public static final int ENABLE_SCHEDULED_THREAD = 8;
    public static final int ENABLE_THREAD = 1;
    public static final int ENABLE_THREAD_POOL = 2;
    private static volatile int mEnable;
    private static ThreadLifecycleObserver threadLifecycleObserver;
    public static final SuperThreadPool INSTANCE = new SuperThreadPool();
    private static IExecutor mExecutor = (IExecutor) ZeusTransformUtils.preCheckCast(new DefaultThreadPoolExecutor(), IExecutor.class, "com.byted.broadcast.lite");
    private static boolean enableBlockFetchTask = true;
    private static boolean allowAllCoreThreadTimeOut = true;
    private static boolean enablePriority = true;

    private SuperThreadPool() {
    }

    public final void execute(Runnable runnable) {
        Runnable runnable2 = (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, "com.byted.broadcast.lite");
        l.d(runnable2, "runnable");
        mExecutor.execute(runnable2);
    }

    public final boolean getAllowAllCoreThreadTimeOut() {
        return allowAllCoreThreadTimeOut;
    }

    public final boolean getEnableBlockFetchTask() {
        return enableBlockFetchTask;
    }

    public final boolean getEnablePriority() {
        return enablePriority;
    }

    public final ThreadLifecycleObserver getThreadLifecycleObserver() {
        return threadLifecycleObserver;
    }

    public final boolean isEnable(int enableType) {
        return (mEnable & enableType) == enableType;
    }

    public final void setAllowAllCoreThreadTimeOut(boolean z) {
        allowAllCoreThreadTimeOut = z;
    }

    public final void setEnableBlockFetchTask(boolean z) {
        enableBlockFetchTask = z;
    }

    public final void setEnablePriority(boolean z) {
        enablePriority = z;
    }

    public final void setEnableType(int enable) {
        mEnable = enable;
    }

    public final void setExecutor(IExecutor executor) {
        IExecutor executor2 = (IExecutor) ZeusTransformUtils.wrapperContextForParams(executor, IExecutor.class, "com.byted.broadcast.lite");
        l.d(executor2, "executor");
        mExecutor = executor2;
    }

    public final void setThreadLifecycleObserver(ThreadLifecycleObserver threadLifecycleObserver2) {
        threadLifecycleObserver = (ThreadLifecycleObserver) ZeusTransformUtils.wrapperContextForParams(threadLifecycleObserver2, ThreadLifecycleObserver.class, "com.byted.broadcast.lite");
    }
}
