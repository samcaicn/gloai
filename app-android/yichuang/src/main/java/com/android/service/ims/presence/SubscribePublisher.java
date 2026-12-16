package com.android.service.ims.presence;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_27_039.dex */
public interface SubscribePublisher {
    int getStackStatusForCapabilityRequest();

    int requestAvailability(String str, int i);

    int requestCapability(String[] strArr, int i);

    void updatePublisherState(int i);
}
