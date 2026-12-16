package com.oplus.os;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public class JobResult {
    private boolean handleResult;
    private int reTryTimes;

    public JobResult() {
    }

    public JobResult(int reTryTimes, boolean handleResult) {
        this.reTryTimes = reTryTimes;
        this.handleResult = handleResult;
    }

    public int getReTryTimes() {
        return this.reTryTimes;
    }

    public void setReTryTimes(int reTryTimes) {
        this.reTryTimes = reTryTimes;
    }

    public boolean isHandleResult() {
        return this.handleResult;
    }

    public void setHandleResult(boolean handleResult) {
        this.handleResult = handleResult;
    }

    public String toString() {
        return "JobResult{reTryTimes=" + this.reTryTimes + ", handleResult=" + this.handleResult + '}';
    }
}
