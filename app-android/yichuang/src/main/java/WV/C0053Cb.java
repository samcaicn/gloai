package WV;

import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.os.ParcelUuid;
import android.util.Log;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.chromium.device.bluetooth.ChromeBluetoothAdapter;
import org.chromium.device.bluetooth.wrapper.BluetoothDeviceWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Cb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0053Cb extends ScanCallback {
    public final C0718ae a;

    public C0053Cb(C0718ae c0718ae) {
        this.a = c0718ae;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new Object());
        }
        this.a.getClass();
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i) {
        C0718ae c0718ae = this.a;
        C0783be c0783be = c0718ae.a;
        if (c0783be.e != c0718ae) {
            return;
        }
        c0783be.c = 0;
        c0783be.e = null;
        c0783be.d = null;
        C0496Td c0496Td = c0783be.b;
        Log.w("cr_Bluetooth", "onScanFailed: " + i);
        ChromeBluetoothAdapter chromeBluetoothAdapter = c0496Td.a;
        J.N.VJO(115, chromeBluetoothAdapter.a, chromeBluetoothAdapter);
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i, ScanResult scanResult) {
        String[] strArr;
        String[] strArr2;
        byte[][] bArr;
        int[] iArr;
        byte[][] bArr2;
        C0496Td c0496Td = this.a.a.b;
        c0496Td.getClass();
        new BluetoothDeviceWrapper(scanResult.getDevice()).a.getAddress();
        new BluetoothDeviceWrapper(scanResult.getDevice()).a.getName();
        List<ParcelUuid> serviceUuids = scanResult.getScanRecord().getServiceUuids();
        if (serviceUuids == null) {
            strArr = new String[0];
        } else {
            String[] strArr3 = new String[serviceUuids.size()];
            for (int i2 = 0; i2 < serviceUuids.size(); i2++) {
                strArr3[i2] = serviceUuids.get(i2).toString();
            }
            strArr = strArr3;
        }
        Map<ParcelUuid, byte[]> serviceData = scanResult.getScanRecord().getServiceData();
        if (serviceData == null) {
            strArr2 = new String[0];
            bArr = new byte[0];
        } else {
            String[] strArr4 = new String[serviceData.size()];
            byte[][] bArr3 = new byte[serviceData.size()];
            int i3 = 0;
            for (Map.Entry<ParcelUuid, byte[]> entry : serviceData.entrySet()) {
                strArr4[i3] = entry.getKey().toString();
                bArr3[i3] = entry.getValue();
                i3++;
            }
            strArr2 = strArr4;
            bArr = bArr3;
        }
        SparseArray<byte[]> manufacturerSpecificData = scanResult.getScanRecord().getManufacturerSpecificData();
        if (manufacturerSpecificData == null) {
            iArr = new int[0];
            bArr2 = new byte[0];
        } else {
            int[] iArr2 = new int[manufacturerSpecificData.size()];
            byte[][] bArr4 = new byte[manufacturerSpecificData.size()];
            for (int i4 = 0; i4 < manufacturerSpecificData.size(); i4++) {
                iArr2[i4] = manufacturerSpecificData.keyAt(i4);
                bArr4[i4] = manufacturerSpecificData.valueAt(i4);
            }
            iArr = iArr2;
            bArr2 = bArr4;
        }
        ChromeBluetoothAdapter chromeBluetoothAdapter = c0496Td.a;
        long j = chromeBluetoothAdapter.a;
        if (j != 0) {
            J.N.VIIIJOOOOOOOOO(0, scanResult.getRssi(), scanResult.getScanRecord().getTxPowerLevel(), scanResult.getScanRecord().getAdvertiseFlags(), j, chromeBluetoothAdapter, new BluetoothDeviceWrapper(scanResult.getDevice()).a.getAddress(), new BluetoothDeviceWrapper(scanResult.getDevice()), scanResult.getScanRecord().getDeviceName(), strArr, strArr2, bArr, iArr, bArr2);
        }
    }
}
