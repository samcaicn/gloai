package WV;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.hardware.usb.UsbDevice;
import org.chromium.device.usb.ChromeUsbService;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.ee, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0976ee extends BroadcastReceiver {
    public final /* synthetic */ int a;
    public final /* synthetic */ ChromeUsbService b;

    public /* synthetic */ C0976ee(ChromeUsbService chromeUsbService, int i) {
        this.a = i;
        this.b = chromeUsbService;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PendingIntent pendingIntent;
        boolean equals;
        switch (this.a) {
            case 0:
                if (intent == null || (pendingIntent = (PendingIntent) AbstractC1252iw.c(intent, "trusted_application_code_extra")) == null) {
                    equals = false;
                } else {
                    equals = AbstractC1252iw.b().equals(pendingIntent);
                }
                if (equals) {
                    UsbDevice usbDevice = (UsbDevice) intent.getParcelableExtra("device");
                    ChromeUsbService chromeUsbService = this.b;
                    J.N.VIJOZ(4, usbDevice.getDeviceId(), chromeUsbService.a, chromeUsbService, intent.getBooleanExtra("permission", false));
                    return;
                }
                return;
            default:
                UsbDevice usbDevice2 = (UsbDevice) intent.getParcelableExtra("device");
                boolean equals2 = "android.hardware.usb.action.USB_DEVICE_ATTACHED".equals(intent.getAction());
                ChromeUsbService chromeUsbService2 = this.b;
                if (equals2) {
                    J.N.VJOO(25, chromeUsbService2.a, chromeUsbService2, usbDevice2);
                    return;
                } else {
                    if ("android.hardware.usb.action.USB_DEVICE_DETACHED".equals(intent.getAction())) {
                        J.N.VIJO(23, usbDevice2.getDeviceId(), chromeUsbService2.a, chromeUsbService2);
                        return;
                    }
                    return;
                }
        }
    }
}
