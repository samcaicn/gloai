package com.android.internal.telephony.imsphone;

import com.android.ims.RcsFeatureManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_29_039.dex */
public interface ImsRcsStatusListener {
    void onRcsConnected(int i, RcsFeatureManager rcsFeatureManager);

    void onRcsDisconnected(int i);
}
