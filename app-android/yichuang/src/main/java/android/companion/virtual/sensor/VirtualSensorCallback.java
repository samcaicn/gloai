package android.companion.virtual.sensor;

import android.annotation.SystemApi;
import java.time.Duration;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface VirtualSensorCallback {
    void onConfigurationChanged(VirtualSensor virtualSensor, boolean z, Duration duration, Duration duration2);
}
