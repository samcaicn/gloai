package WV;

import android.util.Log;
import org.chromium.device.bluetooth.ChromeBluetoothRemoteGattCharacteristic;
import org.chromium.device.bluetooth.wrapper.BluetoothGattCharacteristicWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Xd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0600Xd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0652Zd b;
    public final /* synthetic */ BluetoothGattCharacteristicWrapper c;
    public final /* synthetic */ int d;

    public /* synthetic */ RunnableC0600Xd(C0652Zd c0652Zd, BluetoothGattCharacteristicWrapper bluetoothGattCharacteristicWrapper, int i, int i2) {
        this.a = i2;
        this.b = c0652Zd;
        this.c = bluetoothGattCharacteristicWrapper;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        switch (this.a) {
            case 0:
                ChromeBluetoothRemoteGattCharacteristic chromeBluetoothRemoteGattCharacteristic = (ChromeBluetoothRemoteGattCharacteristic) this.b.a.e.get(this.c);
                if (chromeBluetoothRemoteGattCharacteristic != null) {
                    int i = this.d;
                    if (i == 0) {
                        str = "OK";
                    } else {
                        str = "Error";
                    }
                    Log.i("cr_Bluetooth", "onCharacteristicRead status:" + i + "==" + str);
                    long j = chromeBluetoothRemoteGattCharacteristic.a;
                    if (j != 0) {
                        J.N.VIJOO(10, i, j, chromeBluetoothRemoteGattCharacteristic, chromeBluetoothRemoteGattCharacteristic.b.a.getValue());
                        return;
                    }
                    return;
                }
                return;
            default:
                ChromeBluetoothRemoteGattCharacteristic chromeBluetoothRemoteGattCharacteristic2 = (ChromeBluetoothRemoteGattCharacteristic) this.b.a.e.get(this.c);
                if (chromeBluetoothRemoteGattCharacteristic2 != null) {
                    int i2 = this.d;
                    if (i2 == 0) {
                        str2 = "OK";
                    } else {
                        str2 = "Error";
                    }
                    Log.i("cr_Bluetooth", "onCharacteristicWrite status:" + i2 + "==" + str2);
                    long j2 = chromeBluetoothRemoteGattCharacteristic2.a;
                    if (j2 != 0) {
                        J.N.VIJO(21, i2, j2, chromeBluetoothRemoteGattCharacteristic2);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
