package WV;

import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbInterface;
import android.hardware.usb.UsbManager;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.w4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2094w4 {
    public boolean a;
    public boolean b;
    public C2030v4 c;
    public C2030v4 d;
    public final UsbManager e = (UsbManager) AbstractC0721ah.a.getSystemService("usb");
    public C2030v4 f;
    public final C2222y4 g;

    public C2094w4(C2222y4 c2222y4) {
        this.g = c2222y4;
    }

    public static void a(int i, String str) {
        AbstractC1663pK.h(i, 4, "Media.AudioDeviceConnectionStatus.".concat(str));
    }

    public static boolean d(UsbDevice usbDevice) {
        for (int i = 0; i < usbDevice.getInterfaceCount(); i++) {
            UsbInterface usbInterface = usbDevice.getInterface(i);
            if (usbInterface.getInterfaceClass() == 1 && usbInterface.getInterfaceSubclass() == 2) {
                return true;
            }
        }
        return false;
    }

    public final void b() {
        AbstractC0721ah.a.unregisterReceiver(this.c);
        this.c = null;
        if (this.a) {
            AbstractC0721ah.a.unregisterReceiver(this.d);
            this.d = null;
        }
        AbstractC0721ah.a.unregisterReceiver(this.f);
        this.f = null;
    }

    public final boolean c() {
        try {
            Iterator<UsbDevice> it = this.e.getDeviceList().values().iterator();
            while (it.hasNext()) {
                if (d(it.next())) {
                    return true;
                }
            }
            return false;
        } catch (NullPointerException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(boolean r8) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C2094w4.e(boolean):void");
    }
}
