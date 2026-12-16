package org.chromium.device.usb;

import J.N;
import WV.AbstractC0721ah;
import WV.AbstractC1252iw;
import WV.C0976ee;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.os.Build;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ChromeUsbService {
    public long a;
    public UsbManager b;
    public C0976ee c;
    public C0976ee d;

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, org.chromium.device.usb.ChromeUsbService] */
    public static ChromeUsbService create(long j) {
        ?? obj = new Object();
        obj.a = j;
        obj.b = (UsbManager) AbstractC0721ah.a.getSystemService("usb");
        obj.c = new C0976ee(obj, 0);
        obj.d = new C0976ee(obj, 1);
        Context context = AbstractC0721ah.a;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("org.chromium.device.ACTION_USB_PERMISSION");
        context.registerReceiver(obj.c, intentFilter, null, null, 4);
        IntentFilter intentFilter2 = new IntentFilter();
        intentFilter2.addAction("android.hardware.usb.action.USB_DEVICE_ATTACHED");
        intentFilter2.addAction("android.hardware.usb.action.USB_DEVICE_DETACHED");
        context.registerReceiver(obj.d, intentFilter2, null, null, 0);
        return obj;
    }

    public final void close() {
        AbstractC0721ah.a.unregisterReceiver(this.d);
        this.d = null;
        AbstractC0721ah.a.unregisterReceiver(this.c);
        this.c = null;
    }

    public final Object[] getDevices() {
        return this.b.getDeviceList().values().toArray();
    }

    public final boolean hasDevicePermission(ChromeUsbDevice chromeUsbDevice) {
        return this.b.hasPermission(chromeUsbDevice.a);
    }

    public final UsbDeviceConnection openDevice(ChromeUsbDevice chromeUsbDevice) {
        return this.b.openDevice(chromeUsbDevice.a);
    }

    public final void requestDevicePermission(ChromeUsbDevice chromeUsbDevice) {
        int i;
        UsbDevice usbDevice = chromeUsbDevice.a;
        UsbManager usbManager = this.b;
        if (usbManager.hasPermission(usbDevice)) {
            N.VIJOZ(4, usbDevice.getDeviceId(), this.a, this, true);
            return;
        }
        Context context = AbstractC0721ah.a;
        Intent intent = new Intent("org.chromium.device.ACTION_USB_PERMISSION");
        intent.setPackage(context.getPackageName());
        AbstractC1252iw.a(intent);
        if (Build.VERSION.SDK_INT >= 31) {
            i = 33554432;
        } else {
            i = 0;
        }
        usbManager.requestPermission(chromeUsbDevice.a, PendingIntent.getBroadcast(context, 0, intent, i));
    }
}
