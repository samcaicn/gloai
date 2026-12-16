package com.oplus.wrapper.view;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InputMonitor {
    private final android.view.InputMonitor mInputMonitor;

    public InputMonitor(android.view.InputMonitor inputMonitor) {
        this.mInputMonitor = inputMonitor;
    }

    public void dispose() {
        this.mInputMonitor.dispose();
    }

    public InputChannel getInputChannel() {
        return new InputChannel(this.mInputMonitor.getInputChannel());
    }
}
