package WV;

import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import java.util.HashMap;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Db, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0079Db {
    public final BluetoothLeScanner a;
    public final HashMap b = new HashMap();

    public C0079Db(BluetoothLeScanner bluetoothLeScanner) {
        this.a = bluetoothLeScanner;
    }

    public final void a(List list, C0718ae c0718ae) {
        ScanSettings build = new ScanSettings.Builder().setScanMode(2).build();
        C0053Cb c0053Cb = new C0053Cb(c0718ae);
        this.b.put(c0718ae, c0053Cb);
        this.a.startScan((List<ScanFilter>) list, build, c0053Cb);
    }
}
