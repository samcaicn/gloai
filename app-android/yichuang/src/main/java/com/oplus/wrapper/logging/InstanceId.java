package com.oplus.wrapper.logging;

import android.os.Parcelable;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class InstanceId {
    private final com.android.internal.logging.InstanceId mTarget;

    public InstanceId(com.android.internal.logging.InstanceId instanceId) {
        this.mTarget = instanceId;
    }

    public int getId() {
        return this.mTarget.getId();
    }

    public Parcelable getParcelable() {
        return this.mTarget;
    }
}
