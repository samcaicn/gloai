package org.chromium.device.bluetooth.wrapper;

import WV.AbstractC0721ah;
import WV.C0079Db;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import android.util.Log;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class BluetoothAdapterWrapper {
    public final BluetoothAdapter a;
    public final Context b;
    public final boolean c;
    public final boolean d;
    public C0079Db e;

    public BluetoothAdapterWrapper(BluetoothAdapter bluetoothAdapter, Context context, boolean z, boolean z2) {
        this.a = bluetoothAdapter;
        this.b = context;
        this.c = z;
        this.d = z2;
    }

    public static BluetoothAdapterWrapper createWithDefaultAdapter(boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT < 31 && (AbstractC0721ah.a.checkCallingOrSelfPermission("android.permission.BLUETOOTH") != 0 || AbstractC0721ah.a.checkCallingOrSelfPermission("android.permission.BLUETOOTH_ADMIN") != 0)) {
            Log.w("cr_Bluetooth", "BluetoothAdapterWrapper.create failed: Lacking Bluetooth permissions.");
            return null;
        }
        boolean hasSystemFeature = AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
        if (z && AbstractC0721ah.a.getPackageManager().hasSystemFeature("android.hardware.bluetooth")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && !hasSystemFeature) {
            Log.e("cr_Bluetooth", "BluetoothAdapterWrapper.create failed: No Bluetooth support.");
            return null;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            Log.i("cr_Bluetooth", "BluetoothAdapterWrapper.create failed: Default adapter not found.");
            return null;
        }
        return new BluetoothAdapterWrapper(defaultAdapter, AbstractC0721ah.a, z2, hasSystemFeature);
    }
}
