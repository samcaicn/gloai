package com.oplus.oms.split.core.tasks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
final class OplusTaskCompleteRunnable<T> implements Runnable {
    private final InvokeCompleteListener<T> mInvokeCompleteListener;
    private final OplusTask<T> mTask;

    /* JADX INFO: Access modifiers changed from: package-private */
    public OplusTaskCompleteRunnable(InvokeCompleteListener<T> invokeListener, OplusTask<T> task) {
        this.mInvokeCompleteListener = invokeListener;
        this.mTask = task;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mInvokeCompleteListener.mListener != null) {
            this.mInvokeCompleteListener.mListener.onComplete(this.mTask);
        }
    }
}
