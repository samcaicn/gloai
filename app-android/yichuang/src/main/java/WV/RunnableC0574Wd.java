package WV;

import android.bluetooth.BluetoothGattService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.chromium.device.bluetooth.ChromeBluetoothDevice;
import org.chromium.device.bluetooth.wrapper.BluetoothGattServiceWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Wd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class RunnableC0574Wd implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ C0652Zd b;

    public /* synthetic */ RunnableC0574Wd(C0652Zd c0652Zd, int i) {
        this.a = i;
        this.b = c0652Zd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0027Bb c0027Bb;
        C0027Bb c0027Bb2;
        switch (this.a) {
            case 0:
                ChromeBluetoothDevice chromeBluetoothDevice = this.b.a;
                if (chromeBluetoothDevice.a != 0 && (c0027Bb = chromeBluetoothDevice.c) != null) {
                    List<BluetoothGattService> services = c0027Bb.a.getServices();
                    ArrayList arrayList = new ArrayList(services.size());
                    Iterator<BluetoothGattService> it = services.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new BluetoothGattServiceWrapper(it.next(), c0027Bb.b));
                    }
                    int size = arrayList.size();
                    int i = 0;
                    while (i < size) {
                        int i2 = i + 1;
                        BluetoothGattServiceWrapper bluetoothGattServiceWrapper = (BluetoothGattServiceWrapper) arrayList.get(i);
                        J.N.VJOOO(8, chromeBluetoothDevice.a, chromeBluetoothDevice, chromeBluetoothDevice.getAddress() + "/" + bluetoothGattServiceWrapper.a.getUuid().toString() + "," + bluetoothGattServiceWrapper.a.getInstanceId(), bluetoothGattServiceWrapper);
                        i = i2;
                    }
                    J.N.VJO(116, chromeBluetoothDevice.a, chromeBluetoothDevice);
                    return;
                }
                return;
            default:
                ChromeBluetoothDevice chromeBluetoothDevice2 = this.b.a;
                if (chromeBluetoothDevice2.a != 0 && (c0027Bb2 = chromeBluetoothDevice2.c) != null) {
                    c0027Bb2.a.discoverServices();
                    return;
                }
                return;
        }
    }
}
