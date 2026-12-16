package com.android.service.ims.presence;

import android.telephony.ims.RcsContactUceCapability;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface PresencePublisher {
    int getPublisherState();

    int requestPublication(RcsContactUceCapability rcsContactUceCapability, String str, int i);

    void updatePublisherState(int i);
}
