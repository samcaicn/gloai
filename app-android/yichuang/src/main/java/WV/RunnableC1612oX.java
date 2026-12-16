package WV;

import org.chromium.midi.UsbMidiDeviceAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.oX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class RunnableC1612oX implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ byte[] b;
    public final /* synthetic */ UsbMidiDeviceAndroid c;

    public RunnableC1612oX(UsbMidiDeviceAndroid usbMidiDeviceAndroid, int i, byte[] bArr) {
        this.a = i;
        this.b = bArr;
        this.c = usbMidiDeviceAndroid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        UsbMidiDeviceAndroid usbMidiDeviceAndroid = this.c;
        if (usbMidiDeviceAndroid.e) {
            return;
        }
        J.N.VIJO(26, this.a, usbMidiDeviceAndroid.g, this.b);
    }
}
