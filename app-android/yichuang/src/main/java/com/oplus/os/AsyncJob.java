package com.oplus.os;

import android.os.Message;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public abstract class AsyncJob {
    private int maxRetryTimes = 1;
    private long delayTimer = 0;

    public abstract boolean onResult(Message message);

    public abstract void onRun();

    public int getMaxRetryTimes() {
        return this.maxRetryTimes;
    }

    public void setMaxRetryTimes(int maxRetryTimes) {
        this.maxRetryTimes = maxRetryTimes;
    }

    public long getDelayTimer() {
        return this.delayTimer;
    }

    public void setDelayTimer(long delayTimer) {
        this.delayTimer = delayTimer;
    }
}
