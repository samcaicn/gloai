package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputEvent {
    private final android.view.InputEvent mTarget;

    public InputEvent(android.view.InputEvent inputEvent) {
        this.mTarget = inputEvent;
    }

    public int getSequenceNumber() {
        return this.mTarget.getSequenceNumber();
    }

    public void recycleIfNeededAfterDispatch() {
        this.mTarget.recycleIfNeededAfterDispatch();
    }

    public void setDisplayId(int displayId) {
        this.mTarget.setDisplayId(displayId);
    }
}
