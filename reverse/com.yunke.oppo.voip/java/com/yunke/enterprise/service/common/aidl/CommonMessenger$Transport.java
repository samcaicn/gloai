package com.yunke.enterprise.service.common.aidl;
final class CommonMessenger$Transport {
    private final android.os.Messenger messenger;

    static bridge synthetic android.os.Messenger -$$Nest$fgetmessenger(com.yunke.enterprise.service.common.aidl.CommonMessenger$Transport p0)
    {
        return p0.messenger;
    }

    CommonMessenger$Transport(com.yunke.enterprise.service.common.aidl.CommonMessenger p2)
    {
        this.messenger = new android.os.Messenger(com.yunke.enterprise.service.common.aidl.CommonMessenger.-$$Nest$fgetmHandler(p2));
        return;
    }
}
