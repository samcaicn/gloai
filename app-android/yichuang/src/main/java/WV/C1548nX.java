package WV;

import android.hardware.usb.UsbEndpoint;
import android.hardware.usb.UsbRequest;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.chromium.midi.UsbMidiDeviceAndroid;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.nX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1548nX extends Thread {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ UsbMidiDeviceAndroid b;

    public C1548nX(UsbMidiDeviceAndroid usbMidiDeviceAndroid, HashMap hashMap) {
        this.a = hashMap;
        this.b = usbMidiDeviceAndroid;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        while (true) {
            UsbMidiDeviceAndroid usbMidiDeviceAndroid = this.b;
            UsbRequest requestWait = usbMidiDeviceAndroid.a.requestWait();
            if (requestWait == null) {
                return;
            }
            UsbEndpoint endpoint = requestWait.getEndpoint();
            if (endpoint.getDirection() == 128) {
                ByteBuffer byteBuffer = (ByteBuffer) this.a.get(endpoint);
                int position = byteBuffer.position();
                int i = 0;
                while (true) {
                    if (i >= position) {
                        break;
                    }
                    if (byteBuffer.get(i) == 0) {
                        position = i;
                        break;
                    }
                    i += 4;
                }
                if (position > 0) {
                    byteBuffer.rewind();
                    byte[] bArr = new byte[position];
                    byteBuffer.get(bArr, 0, position);
                    usbMidiDeviceAndroid.d.post(new RunnableC1612oX(usbMidiDeviceAndroid, endpoint.getEndpointNumber(), bArr));
                }
                byteBuffer.rewind();
                requestWait.queue(byteBuffer, byteBuffer.capacity());
            }
        }
    }
}
