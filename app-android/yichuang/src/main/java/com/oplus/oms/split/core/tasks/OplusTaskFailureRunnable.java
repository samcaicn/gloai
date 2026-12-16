package com.oplus.oms.split.core.tasks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class OplusTaskFailureRunnable<T> implements Runnable {
    private final InvokeFailureListener<T> mFailureExecutor;
    private final OplusTask<T> mTask;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OplusTaskFailureRunnable(InvokeFailureListener<T> executor, OplusTask<T> task) {
        this.mFailureExecutor = executor;
        this.mTask = task;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mFailureExecutor.mListener != null) {
            this.mFailureExecutor.mListener.onFailure(this.mTask.getException());
        }
    }
}
