package android.companion.virtual.sensor;

import android.annotation.SystemApi;
import android.os.SharedMemory;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface VirtualSensorDirectChannelCallback {
    void onDirectChannelConfigured(int i, VirtualSensor virtualSensor, int i2, int i3);

    void onDirectChannelCreated(int i, SharedMemory sharedMemory);

    void onDirectChannelDestroyed(int i);
}
