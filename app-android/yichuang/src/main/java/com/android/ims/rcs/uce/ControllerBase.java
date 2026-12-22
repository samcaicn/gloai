package com.android.ims.rcs.uce;

import com.android.ims.RcsFeatureManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface ControllerBase {
    void onCarrierConfigChanged();

    void onDestroy();

    void onRcsConnected(RcsFeatureManager rcsFeatureManager);

    void onRcsDisconnected();
}
