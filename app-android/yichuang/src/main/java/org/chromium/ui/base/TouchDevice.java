package org.chromium.ui.base;

import WV.AW;
import WV.AbstractC0721ah;
import android.view.InputDevice;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class TouchDevice {
    public static boolean a(int i, int i2) {
        if ((i & i2) == i2) {
            return true;
        }
        return false;
    }

    public static int[] availablePointerAndHoverTypes() {
        InputDevice inputDevice;
        int[] deviceIds = InputDevice.getDeviceIds();
        int length = deviceIds.length;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            try {
                inputDevice = InputDevice.getDevice(deviceIds[i]);
            } catch (RuntimeException unused) {
                inputDevice = null;
            }
            if (inputDevice != null) {
                int sources = inputDevice.getSources();
                if (!a(sources, 8194) && !a(sources, 16386) && !a(sources, 1048584) && !a(sources, 65540)) {
                    z = false;
                }
                if (z) {
                    i2 |= 4;
                }
                if (a(sources, 4098) && (AW.b.b("ReportAllAvailablePointerTypes") || !z)) {
                    i2 |= 2;
                }
                if (a(sources, 8194) || a(sources, 1048584) || a(sources, 65540)) {
                    i3 = 2;
                }
            }
            i++;
        }
        if (i2 == 0) {
            i2 = 1;
        }
        if (i3 == 0) {
            i3 = 1;
        }
        return new int[]{i2, i3};
    }

    public static int maxTouchPoints() {
        if (AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.jazzhand")) {
            return 5;
        }
        if (AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch.distinct") || AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.touchscreen.multitouch")) {
            return 2;
        }
        if (AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.touchscreen")) {
            return 1;
        }
        return 0;
    }
}
