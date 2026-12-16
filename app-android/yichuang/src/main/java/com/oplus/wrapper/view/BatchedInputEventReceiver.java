package com.oplus.wrapper.view;

import android.os.Looper;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class BatchedInputEventReceiver {
    private final android.view.BatchedInputEventReceiver mInputEventReceiver;

    public BatchedInputEventReceiver(InputChannel inputChannel, Looper looper, android.view.Choreographer choreographer) {
        this.mInputEventReceiver = new android.view.BatchedInputEventReceiver(inputChannel.getInputChannel(), looper, choreographer);
    }

    public void onInputEvent(android.view.InputEvent event) {
        this.mInputEventReceiver.onInputEvent(event);
    }

    public void setBatchingEnabled(boolean batchingEnabled) {
        this.mInputEventReceiver.setBatchingEnabled(batchingEnabled);
    }

    public void dispose() {
        this.mInputEventReceiver.dispose();
    }
}
