package com.bytedance.android.livesdkapi.depend.log;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.common.utility.Logger;
import com.bytedance.geckox.Constants;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class LiveSingleExecutor implements Executor {
    private static final String TAG = "LiveSingleExecutor";
    private Execution mExecution;
    private RejectionHandler mRejectionHandler;
    private ArrayBlockingQueue<Runnable> mTaskQueue;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface RejectionHandler {
        void onRejected();
    }

    private LiveSingleExecutor(int i, ThreadFactory threadFactory, RejectionHandler rejectionHandler) {
        ThreadFactory threadFactory2 = (ThreadFactory) ZeusTransformUtils.wrapperContextForParams(threadFactory, ThreadFactory.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        RejectionHandler rejectionHandler2 = (RejectionHandler) ZeusTransformUtils.wrapperContextForParams(rejectionHandler, RejectionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        ArrayBlockingQueue<Runnable> arrayBlockingQueue = new ArrayBlockingQueue<>(i);
        this.mTaskQueue = arrayBlockingQueue;
        Execution execution = new Execution(arrayBlockingQueue);
        this.mExecution = execution;
        threadFactory2.newThread(execution).start();
        this.mRejectionHandler = rejectionHandler2;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        RejectionHandler rejectionHandler;
        if (this.mTaskQueue.offer((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)) || (rejectionHandler = this.mRejectionHandler) == null) {
            return;
        }
        rejectionHandler.onRejected();
    }

    public void exit() {
        this.mExecution.exit = true;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Execution implements Runnable {
        private boolean exit;
        private ArrayBlockingQueue<Runnable> mTaskQueue;

        private Execution(ArrayBlockingQueue<Runnable> arrayBlockingQueue) {
            this.mTaskQueue = arrayBlockingQueue;
        }

        @Override // java.lang.Runnable
        public void run() {
            while (!this.exit) {
                try {
                    ((Runnable) ZeusTransformUtils.preCheckCast(this.mTaskQueue.take(), Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME)).run();
                } catch (InterruptedException e) {
                    Logger.e(LiveSingleExecutor.TAG, e.getMessage());
                }
            }
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    private static class SimpleThreadFactory implements ThreadFactory {
        private String threadName;
        private AtomicInteger threadSeq;

        private SimpleThreadFactory(String str) {
            this.threadSeq = new AtomicInteger();
            this.threadName = str;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread((Runnable) ZeusTransformUtils.wrapperContextForParams(runnable, Runnable.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), this.threadName + Constants.KEY_SEPARATOR + this.threadSeq.incrementAndGet());
            if (thread.isDaemon()) {
                thread.setDaemon(false);
            }
            if (thread.getPriority() != 1) {
                thread.setPriority(1);
            }
            return thread;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static class Builder {
        private int mCapacity;
        private RejectionHandler mRejectionHandler;
        private String mThreadName;

        public Builder setCapacity(int i) {
            this.mCapacity = i;
            return this;
        }

        public Builder setRejectionHandler(RejectionHandler rejectionHandler) {
            this.mRejectionHandler = (RejectionHandler) ZeusTransformUtils.wrapperContextForParams(rejectionHandler, RejectionHandler.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
            return this;
        }

        public Builder setThreadName(String str) {
            this.mThreadName = str;
            return this;
        }

        public LiveSingleExecutor build() {
            return new LiveSingleExecutor(this.mCapacity, new SimpleThreadFactory(this.mThreadName), this.mRejectionHandler);
        }
    }
}
