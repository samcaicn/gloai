package WV;

import android.bluetooth.le.BluetoothLeScanner;
import java.util.function.Supplier;
import org.chromium.device.bluetooth.wrapper.BluetoothAdapterWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Rd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C0444Rd implements Supplier {
    public final /* synthetic */ BluetoothAdapterWrapper a;

    @Override // java.util.function.Supplier
    public final Object get() {
        BluetoothLeScanner bluetoothLeScanner;
        BluetoothAdapterWrapper bluetoothAdapterWrapper = this.a;
        if (!bluetoothAdapterWrapper.d || (bluetoothLeScanner = bluetoothAdapterWrapper.a.getBluetoothLeScanner()) == null) {
            return null;
        }
        if (bluetoothAdapterWrapper.e == null) {
            bluetoothAdapterWrapper.e = new C0079Db(bluetoothLeScanner);
        }
        return bluetoothAdapterWrapper.e;
    }
}
