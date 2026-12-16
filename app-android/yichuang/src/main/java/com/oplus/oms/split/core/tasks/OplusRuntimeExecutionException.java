package com.oplus.oms.split.core.tasks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class OplusRuntimeExecutionException extends RuntimeException {
    /* JADX INFO: Access modifiers changed from: protected */
    public OplusRuntimeExecutionException(Throwable th) {
        super(th);
    }

    protected int getErrorCode() {
        return -100;
    }
}
