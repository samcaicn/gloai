package android.telephony.satellite;

import android.annotation.SystemApi;
import java.util.function.Consumer;

@SystemApi
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface SatelliteDatagramCallback {
    void onSatelliteDatagramReceived(long j, SatelliteDatagram satelliteDatagram, int i, Consumer<Void> consumer);
}
