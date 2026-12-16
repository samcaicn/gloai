package com.bytedance.frameworks.baselib.network.dispatcher;

import android.os.Looper;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.applog.throttle.CongestionController;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.frameworks.baselib.network.dispatcher.IRequest;
import com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class NetThreadPoolManager implements WeakHandler.IHandler {
    private static final int MSG_API_DELAY = 0;
    private static final int MSG_DOWNLOAD_DELAY = 1;
    private ThreadPoolExecutor mExecutorDownload;
    private ThreadPoolExecutor mExecutorImmediate;
    private ThreadPoolExecutor mExecutorLocal;
    private ThreadPoolExecutor mExecutorNormal;
    private WeakHandler mHandler = new WeakHandler(Looper.getMainLooper(), this);
    private static AtomicInteger mSequenceGenerator = new AtomicInteger();
    static NetThreadPoolManager INSTANCE = new NetThreadPoolManager();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public abstract class AbstractLocalRunnable implements Comparable<AbstractLocalRunnable>, Runnable {
        private IApiTask apiTask;

        public AbstractLocalRunnable(IApiTask iApiTask) {
            this.apiTask = iApiTask;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class ApiThreadFactory implements ThreadFactory {
        private final AtomicInteger mCount = new AtomicInteger(1);
        private String mThreadName;

        ApiThreadFactory(String str) {
            this.mThreadName = "ApiExecutor";
            if (TextUtils.isEmpty(str)) {
                return;
            }
            this.mThreadName = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(this, (Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.mThreadName + "#" + this.mCount.getAndIncrement()) { // from class: com.bytedance.frameworks.baselib.network.dispatcher.NetThreadPoolManager.ApiThreadFactory.1
                final /* synthetic */ ApiThreadFactory this$0;

                /* JADX WARN: Illegal instructions before constructor call */
                {
                    /*
                        r2 = this;
                        java.lang.Class<java.lang.Runnable> r0 = java.lang.Runnable.class
                        java.lang.String r1 = "com.byted.broadcast.lite"
                        java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
                        java.lang.Runnable r4 = (java.lang.Runnable) r4
                        r2.this$0 = r3
                        r2.<init>(r4, r5)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.frameworks.baselib.network.dispatcher.NetThreadPoolManager.ApiThreadFactory.AnonymousClass1.<init>(com.bytedance.frameworks.baselib.network.dispatcher.NetThreadPoolManager$ApiThreadFactory, java.lang.Runnable, java.lang.String):void");
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    Process.setThreadPriority(10);
                    super.run();
                }
            };
            thread.setDaemon(false);
            return thread;
        }
    }

    private NetThreadPoolManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ExecutorService executorApiService() {
        if (this.mExecutorNormal == null) {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(getThreadPoolConfig().getCoreApiThreadSize(), getThreadPoolConfig().getMaxApiThreadSize(), getThreadPoolConfig().getApiAliveTime(), TimeUnit.SECONDS, new PriorityBlockingQueue(), new ApiThreadFactory("NetNormal"));
            this.mExecutorNormal = pThreadPoolExecutor;
            pThreadPoolExecutor.allowCoreThreadTimeOut(RequestQueue.getThreadPoolConfig().isDynamicAdjust());
        }
        return this.mExecutorNormal;
    }

    private synchronized ExecutorService executorDownloadService() {
        if (this.mExecutorDownload == null) {
            PThreadPoolExecutor pThreadPoolExecutor = new PThreadPoolExecutor(getThreadPoolConfig().getCoreDownloadThreadSize(), getThreadPoolConfig().getMaxDownloadThreadSize(), getThreadPoolConfig().getDownloadAliveTime(), TimeUnit.SECONDS, new PriorityBlockingQueue(), new ApiThreadFactory("NetDownload"));
            this.mExecutorDownload = pThreadPoolExecutor;
            pThreadPoolExecutor.allowCoreThreadTimeOut(RequestQueue.getThreadPoolConfig().isDynamicAdjust());
        }
        return this.mExecutorDownload;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized ExecutorService executorImmediateService() {
        if (this.mExecutorImmediate == null) {
            ThreadPoolExecutor immediateThreadPool = getThreadPoolConfig().getImmediateThreadPool();
            this.mExecutorImmediate = immediateThreadPool;
            if (immediateThreadPool == null) {
                this.mExecutorImmediate = new PThreadPoolExecutor(0, CongestionController.MAX_REQUEST_FREQUENCY_REALTIME, getThreadPoolConfig().getImmediateAliveTime(), TimeUnit.SECONDS, new SynchronousQueue(), new ApiThreadFactory("NetImmediate"));
            }
        }
        return this.mExecutorImmediate;
    }

    private synchronized ExecutorService executorLocalService() {
        if (this.mExecutorLocal == null) {
            ThreadPoolExecutor localThreadPool = getThreadPoolConfig().getLocalThreadPool();
            this.mExecutorLocal = localThreadPool;
            if (localThreadPool == null) {
                this.mExecutorLocal = new PThreadPoolExecutor(1, 1, getThreadPoolConfig().getImmediateAliveTime(), TimeUnit.SECONDS, new PriorityBlockingQueue(), new ApiThreadFactory("NetLocal"));
            }
        }
        return this.mExecutorLocal;
    }

    private AbstractLocalRunnable getLocalRunnable(final IApiTask iApiTask) {
        return new AbstractLocalRunnable(iApiTask) { // from class: com.bytedance.frameworks.baselib.network.dispatcher.NetThreadPoolManager.1
            /* renamed from: compareTo, reason: avoid collision after fix types in other method */
            public int compareTo2(AbstractLocalRunnable abstractLocalRunnable) {
                IApiTask iApiTask2 = iApiTask;
                if (iApiTask2 != null) {
                    return iApiTask2.compareTo(abstractLocalRunnable.apiTask);
                }
                return 0;
            }

            @Override // java.lang.Comparable
            public /* synthetic */ int compareTo(AbstractLocalRunnable abstractLocalRunnable) {
                return compareTo2((AbstractLocalRunnable) ZeusTransformUtils.preCheckCast(abstractLocalRunnable, AbstractLocalRunnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            }

            @Override // java.lang.Runnable
            public void run() {
                if (iApiTask.run4Local()) {
                    return;
                }
                (iApiTask.getPriority() == IRequest.Priority.IMMEDIATE ? NetThreadPoolManager.this.executorImmediateService() : NetThreadPoolManager.this.executorApiService()).execute(iApiTask);
            }
        };
    }

    private static int getSequenceNumber() {
        return mSequenceGenerator.incrementAndGet();
    }

    private ThreadPoolConfig getThreadPoolConfig() {
        return RequestQueue.getThreadPoolConfig();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void executeApi(IApiTask iApiTask) {
        Runnable runnable;
        ExecutorService executorService;
        if (iApiTask == null || iApiTask.isCanceled()) {
            return;
        }
        iApiTask.setSequence(getSequenceNumber());
        if (iApiTask.needTryLocal()) {
            executorService = executorLocalService();
            runnable = getLocalRunnable(iApiTask);
        } else if (iApiTask.getPriority() == IRequest.Priority.IMMEDIATE) {
            executorService = executorImmediateService();
            runnable = iApiTask;
        } else {
            long delayTime = iApiTask.getDelayTime();
            if (delayTime > 0) {
                Message obtain = Message.obtain();
                obtain.what = 0;
                obtain.obj = iApiTask;
                this.mHandler.sendMessageDelayed(obtain, delayTime);
                return;
            }
            executorService = executorApiService();
            runnable = iApiTask;
        }
        executorService.execute(runnable);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void executeDownload(IApiTask iApiTask) {
        ExecutorService executorDownloadService;
        if (iApiTask == null || iApiTask.isCanceled()) {
            return;
        }
        iApiTask.setSequence(getSequenceNumber());
        if (iApiTask.getPriority() == IRequest.Priority.IMMEDIATE) {
            executorDownloadService = executorImmediateService();
        } else {
            long delayTime = iApiTask.getDelayTime();
            if (delayTime > 0) {
                Message obtain = Message.obtain();
                obtain.what = 1;
                obtain.obj = iApiTask;
                this.mHandler.sendMessageDelayed(obtain, delayTime);
                return;
            }
            executorDownloadService = executorDownloadService();
        }
        executorDownloadService.execute(iApiTask);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        ExecutorService executorApiService;
        Object preCheckCast;
        if (message == null || !ZeusTransformUtils.instanceOf(message.obj, Runnable.class)) {
            return;
        }
        try {
            int i = message.what;
            if (i == 0) {
                executorApiService = executorApiService();
                preCheckCast = ZeusTransformUtils.preCheckCast(message.obj, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            } else {
                if (i != 1) {
                    return;
                }
                executorApiService = executorImmediateService();
                preCheckCast = ZeusTransformUtils.preCheckCast(message.obj, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            }
            executorApiService.execute((Runnable) preCheckCast);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
