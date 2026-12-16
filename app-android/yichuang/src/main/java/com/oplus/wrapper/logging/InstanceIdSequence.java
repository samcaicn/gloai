package com.oplus.wrapper.logging;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InstanceIdSequence {
    private final com.android.internal.logging.InstanceIdSequence mTarget;

    public InstanceIdSequence(int instanceIdMax) {
        this.mTarget = new com.android.internal.logging.InstanceIdSequence(instanceIdMax);
    }

    public InstanceId newInstanceId() {
        return new InstanceId(this.mTarget.newInstanceId());
    }
}
