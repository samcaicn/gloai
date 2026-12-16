package com.oplus.eventhub.sdk;

import com.oplus.eventhub.sdk.aidl.DeviceEventResult;
import com.oplus.eventhub.sdk.aidl.IEventCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public abstract class EventCallback extends IEventCallback.Stub {
    @Override // com.oplus.eventhub.sdk.aidl.IEventCallback
    public abstract void onEventStateChanged(DeviceEventResult deviceEventResult);
}
