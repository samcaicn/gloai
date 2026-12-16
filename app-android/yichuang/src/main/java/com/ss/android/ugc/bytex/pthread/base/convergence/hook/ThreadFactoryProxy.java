package com.ss.android.ugc.bytex.pthread.base.convergence.hook;

import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.ugc.bytex.pthread.base.convergence.SuperThreadPool;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ThreadFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0012\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadFactoryProxy;", "Ljava/util/concurrent/ThreadFactory;", "mDelegate", "mEnableType", "", "(Ljava/util/concurrent/ThreadFactory;I)V", "newThread", "Ljava/lang/Thread;", DownloadFileUtils.MODE_READ, "Ljava/lang/Runnable;", "Companion", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class ThreadFactoryProxy implements ThreadFactory {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ThreadFactory mDelegate;
    private final int mEnableType;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lcom/ss/android/ugc/bytex/pthread/base/convergence/hook/ThreadFactoryProxy$Companion;", "", "()V", "proxy", "Ljava/util/concurrent/ThreadFactory;", "delegate", "enableType", "", "threadpool-plugin-base_release"}, k = 1, mv = {1, 1, 13})
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final ThreadFactory proxy(ThreadFactory delegate, int enableType) {
            ThreadFactory threadFactory = (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(delegate, ThreadFactory.class, "com.byted.broadcast.lite");
            return (threadFactory == null || ZeusTransformUtils.instanceOf(threadFactory, ThreadFactoryProxy.class)) ? threadFactory : (ThreadFactory) ZeusTransformUtils.preCheckCast(new ThreadFactoryProxy(threadFactory, enableType), ThreadFactory.class, "com.byted.broadcast.lite");
        }
    }

    public ThreadFactoryProxy(ThreadFactory threadFactory, int i) {
        ThreadFactory mDelegate = (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, "com.byted.broadcast.lite");
        l.d(mDelegate, "mDelegate");
        this.mDelegate = mDelegate;
        this.mEnableType = i;
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable r) {
        Thread thread = this.mDelegate.newThread((Runnable) ZeusTransformUtils.wrapperContextForParams(r, Runnable.class, "com.byted.broadcast.lite"));
        if (SuperThreadPool.INSTANCE.isEnable(this.mEnableType)) {
            l.b(thread, "thread");
            return (Thread) ZeusTransformUtils.preCheckCast(new ThreadProxy(thread, false, 2, null), Thread.class, "com.byted.broadcast.lite");
        }
        l.b(thread, "thread");
        return thread;
    }
}
