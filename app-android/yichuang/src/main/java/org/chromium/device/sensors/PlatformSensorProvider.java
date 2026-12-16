package org.chromium.device.sensors;

import WV.AbstractC0721ah;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Handler;
import android.os.HandlerThread;
import java.util.HashSet;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class PlatformSensorProvider {
    public SensorManager a;
    public HandlerThread b;
    public Handler c;
    public final HashSet d = new HashSet();

    public PlatformSensorProvider(Context context) {
        this.a = (SensorManager) context.getSystemService("sensor");
    }

    public static PlatformSensorProvider create() {
        return new PlatformSensorProvider(AbstractC0721ah.a);
    }

    public final boolean hasSensorType(int i) {
        if (this.a == null) {
            return false;
        }
        int i2 = 5;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 7) {
                                    if (i != 9) {
                                        return false;
                                    }
                                    i2 = 15;
                                } else {
                                    i2 = 11;
                                }
                            } else {
                                i2 = 2;
                            }
                        } else {
                            i2 = 4;
                        }
                    } else {
                        i2 = 9;
                    }
                } else {
                    i2 = 10;
                }
            } else {
                i2 = 1;
            }
        }
        return !r6.getSensorList(i2).isEmpty();
    }

    public final void setSensorManagerToNullForTesting() {
        this.a = null;
    }
}
