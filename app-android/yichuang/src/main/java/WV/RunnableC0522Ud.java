package WV;

import android.util.Log;
import org.chromium.device.bluetooth.ChromeBluetoothRemoteGattDescriptor;
import org.chromium.device.bluetooth.wrapper.BluetoothGattDescriptorWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ud, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0522Ud implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0652Zd b;
    public final /* synthetic */ BluetoothGattDescriptorWrapper c;
    public final /* synthetic */ int d;

    public /* synthetic */ RunnableC0522Ud(C0652Zd c0652Zd, BluetoothGattDescriptorWrapper bluetoothGattDescriptorWrapper, int i, int i2) {
        this.a = i2;
        this.b = c0652Zd;
        this.c = bluetoothGattDescriptorWrapper;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        switch (this.a) {
            case 0:
                ChromeBluetoothRemoteGattDescriptor chromeBluetoothRemoteGattDescriptor = (ChromeBluetoothRemoteGattDescriptor) this.b.a.f.get(this.c);
                if (chromeBluetoothRemoteGattDescriptor != null) {
                    int i = this.d;
                    if (i == 0) {
                        str = "OK";
                    } else {
                        str = "Error";
                    }
                    Log.i("cr_Bluetooth", "onDescriptorWrite status:" + i + "==" + str);
                    long j = chromeBluetoothRemoteGattDescriptor.a;
                    if (j != 0) {
                        J.N.VIJO(22, i, j, chromeBluetoothRemoteGattDescriptor);
                        return;
                    }
                    return;
                }
                return;
            default:
                ChromeBluetoothRemoteGattDescriptor chromeBluetoothRemoteGattDescriptor2 = (ChromeBluetoothRemoteGattDescriptor) this.b.a.f.get(this.c);
                if (chromeBluetoothRemoteGattDescriptor2 != null) {
                    int i2 = this.d;
                    if (i2 == 0) {
                        str2 = "OK";
                    } else {
                        str2 = "Error";
                    }
                    Log.i("cr_Bluetooth", "onDescriptorRead status:" + i2 + "==" + str2);
                    long j2 = chromeBluetoothRemoteGattDescriptor2.a;
                    if (j2 != 0) {
                        J.N.VIJOO(11, i2, j2, chromeBluetoothRemoteGattDescriptor2, chromeBluetoothRemoteGattDescriptor2.b.a.getValue());
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
