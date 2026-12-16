package org.chromium.device.bluetooth;

import WV.AbstractC0721ah;
import WV.C0001Ab;
import WV.C0027Bb;
import WV.C0652Zd;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.os.ParcelUuid;
import android.util.Log;
import java.util.HashMap;
import org.chromium.device.bluetooth.wrapper.BluetoothDeviceWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ChromeBluetoothDevice {
    public long a;
    public final BluetoothDeviceWrapper b;
    public C0027Bb c;
    public final C0652Zd d = new C0652Zd(this);
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();

    public ChromeBluetoothDevice(long j, BluetoothDeviceWrapper bluetoothDeviceWrapper) {
        this.a = j;
        this.b = bluetoothDeviceWrapper;
    }

    public static ChromeBluetoothDevice create(long j, BluetoothDeviceWrapper bluetoothDeviceWrapper) {
        return new ChromeBluetoothDevice(j, bluetoothDeviceWrapper);
    }

    public final void createGattConnectionImpl() {
        Log.i("cr_Bluetooth", "connectGatt");
        C0027Bb c0027Bb = this.c;
        if (c0027Bb != null) {
            c0027Bb.a.close();
        }
        Context context = AbstractC0721ah.a;
        BluetoothDeviceWrapper bluetoothDeviceWrapper = this.b;
        bluetoothDeviceWrapper.getClass();
        this.c = new C0027Bb(bluetoothDeviceWrapper.a.connectGatt(context, false, new C0001Ab(this.d, bluetoothDeviceWrapper), 2), bluetoothDeviceWrapper);
    }

    public final void disconnectGatt() {
        Log.i("cr_Bluetooth", "BluetoothGatt.disconnect");
        C0027Bb c0027Bb = this.c;
        if (c0027Bb != null) {
            c0027Bb.a.disconnect();
        }
    }

    public final String getAddress() {
        return this.b.a.getAddress();
    }

    public final int getBluetoothClass() {
        BluetoothDevice bluetoothDevice = this.b.a;
        if (bluetoothDevice != null && bluetoothDevice.getBluetoothClass() != null) {
            return bluetoothDevice.getBluetoothClass().getDeviceClass();
        }
        return 7936;
    }

    public final String getName() {
        return this.b.a.getName();
    }

    public final int getType() {
        return this.b.a.getType();
    }

    public final String[] getUuids() {
        ParcelUuid[] uuids = this.b.a.getUuids();
        if (uuids == null) {
            return new String[0];
        }
        String[] strArr = new String[uuids.length];
        for (int i = 0; i < uuids.length; i++) {
            strArr[i] = uuids[i].toString();
        }
        return strArr;
    }

    public final boolean isPaired() {
        if (this.b.a.getBondState() == 12) {
            return true;
        }
        return false;
    }

    public final void onBluetoothDeviceAndroidDestruction() {
        C0027Bb c0027Bb = this.c;
        if (c0027Bb != null) {
            c0027Bb.a.close();
            this.c = null;
        }
        this.a = 0L;
    }
}
