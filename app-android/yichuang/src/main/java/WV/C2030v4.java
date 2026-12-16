package WV;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.v4, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C2030v4 extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ C2094w4 b;

    public /* synthetic */ C2030v4(C2094w4 c2094w4, int i) {
        this.a = i;
        this.b = c2094w4;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        int i;
        switch (this.a) {
            case 0:
                int i2 = 0;
                int intExtra = intent.getIntExtra("state", 0);
                C2094w4 c2094w4 = this.b;
                if (intExtra != 0) {
                    if (intExtra == 1) {
                        c2094w4.g.a(1, true);
                        i2 = 2;
                    }
                } else {
                    c2094w4.g.a(1, false);
                }
                c2094w4.g.c.f();
                C2094w4.a(i2, "Wired");
                return;
            case 1:
                int i3 = 0;
                int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
                C2094w4 c2094w42 = this.b;
                if (intExtra2 != 0) {
                    if (intExtra2 != 1) {
                        if (intExtra2 != 2) {
                            if (intExtra2 == 3) {
                                i3 = 3;
                            }
                        } else {
                            c2094w42.g.a(3, true);
                            c2094w42.g.c.f();
                            i3 = 2;
                        }
                    } else {
                        i3 = 1;
                    }
                } else {
                    c2094w42.g.a(3, false);
                    c2094w42.g.c.f();
                }
                C2094w4.a(i3, "Bluetooth");
                return;
            default:
                UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                C2094w4 c2094w43 = this.b;
                c2094w43.getClass();
                if (C2094w4.d(usbDevice)) {
                    boolean equals = "android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(intent.getAction());
                    C2222y4 c2222y4 = c2094w43.g;
                    if (equals) {
                        c2222y4.a(4, true);
                        i = 2;
                    } else {
                        if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(intent.getAction()) && !c2094w43.c()) {
                            c2222y4.a(4, false);
                        }
                        i = 0;
                    }
                    c2222y4.c.f();
                    C2094w4.a(i, "USB");
                    return;
                }
                return;
        }
    }
}
