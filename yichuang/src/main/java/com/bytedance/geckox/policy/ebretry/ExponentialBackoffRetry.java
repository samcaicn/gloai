package com.bytedance.geckox.policy.ebretry;

import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.bytedance.geckox.task.HandlerTask;
import com.bytedance.geckox.task.HandlerTimerTaskManager;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class ExponentialBackoffRetry {
    private static final int DEFAULT_RETRY_INTERVAL = 5;
    private static final int MAX_RETRY_COUNT = 8;
    private static final int MAX_RETRY_DURATION = 5115;
    private static final long TIME_UNIT = 1000;
    private AtomicBoolean mIsRetrying;
    private int mRetryCount;
    private IEBRetryTask mTask;
    private int mTotalRetryDuration;

    public ExponentialBackoffRetry(IEBRetryTask iEBRetryTask) {
        IEBRetryTask iEBRetryTask2 = (IEBRetryTask) ZeusTransformUtils.wrapperContextForParams(iEBRetryTask, IEBRetryTask.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.mRetryCount = 0;
        this.mTotalRetryDuration = 0;
        this.mIsRetrying = new AtomicBoolean(false);
        this.mTask = iEBRetryTask2;
    }

    public void retry() {
        if (this.mIsRetrying.compareAndSet(false, true)) {
            sendRetryMessage();
        }
    }

    public boolean isRetrying() {
        return this.mIsRetrying.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRetryMessage() {
        int i = this.mRetryCount + 1;
        this.mRetryCount = i;
        long retryDelay = getRetryDelay(i);
        int i2 = (int) (this.mTotalRetryDuration + retryDelay);
        this.mTotalRetryDuration = i2;
        if (i2 > MAX_RETRY_DURATION) {
            stopRetry();
        } else {
            HandlerTimerTaskManager.inst().schedule(new EBRTimerTask(), retryDelay * 1000);
        }
    }

    public void stopRetry() {
        if (isRetrying()) {
            this.mRetryCount = 0;
            HandlerTimerTaskManager.inst().cancel(2);
            this.mIsRetrying.set(false);
        }
    }

    private long getRetryDelay(int i) {
        return (long) Math.floor((Math.random() + 0.5d) * Math.pow(2.0d, Math.min(i - 2, 8)) * 5.0d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public class EBRTimerTask extends HandlerTask {
        @Override // com.bytedance.geckox.task.HandlerTask
        public int taskType() {
            return 2;
        }

        private EBRTimerTask() {
        }

        @Override // com.bytedance.geckox.task.HandlerTask
        public void execute() {
            ExponentialBackoffRetry.this.mTask.execute();
            ExponentialBackoffRetry.this.sendRetryMessage();
        }
    }
}
