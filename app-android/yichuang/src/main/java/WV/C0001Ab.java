package WV;

import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.util.Log;
import org.chromium.base.ThreadUtils;
import org.chromium.device.bluetooth.ChromeBluetoothDevice;
import org.chromium.device.bluetooth.ChromeBluetoothRemoteGattCharacteristic;
import org.chromium.device.bluetooth.wrapper.BluetoothDeviceWrapper;
import org.chromium.device.bluetooth.wrapper.BluetoothGattCharacteristicWrapper;
import org.chromium.device.bluetooth.wrapper.BluetoothGattDescriptorWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Ab, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0001Ab extends BluetoothGattCallback {
    public final C0652Zd a;
    public final BluetoothDeviceWrapper b;

    public C0001Ab(C0652Zd c0652Zd, BluetoothDeviceWrapper bluetoothDeviceWrapper) {
        this.a = c0652Zd;
        this.b = bluetoothDeviceWrapper;
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
        Log.i("cr_Bluetooth", "wrapper onCharacteristicChanged.");
        final BluetoothGattCharacteristicWrapper bluetoothGattCharacteristicWrapper = (BluetoothGattCharacteristicWrapper) this.b.b.get(bluetoothGattCharacteristic);
        final C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        Log.i("cr_Bluetooth", "device onCharacteristicChanged.");
        final byte[] value = bluetoothGattCharacteristicWrapper.a.getValue();
        MU a = MU.a();
        Runnable runnable = new Runnable() { // from class: WV.Vd
            @Override // java.lang.Runnable
            public final void run() {
                ChromeBluetoothRemoteGattCharacteristic chromeBluetoothRemoteGattCharacteristic = (ChromeBluetoothRemoteGattCharacteristic) C0652Zd.this.a.e.get(bluetoothGattCharacteristicWrapper);
                if (chromeBluetoothRemoteGattCharacteristic != null) {
                    Log.i("cr_Bluetooth", "onCharacteristicChanged");
                    long j = chromeBluetoothRemoteGattCharacteristic.a;
                    if (j != 0) {
                        J.N.VJOO(24, j, chromeBluetoothRemoteGattCharacteristic, value);
                    }
                }
            }
        };
        a.getClass();
        ThreadUtils.e(runnable);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        BluetoothGattCharacteristicWrapper bluetoothGattCharacteristicWrapper = (BluetoothGattCharacteristicWrapper) this.b.b.get(bluetoothGattCharacteristic);
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        MU a = MU.a();
        RunnableC0600Xd runnableC0600Xd = new RunnableC0600Xd(c0652Zd, bluetoothGattCharacteristicWrapper, i, 0);
        a.getClass();
        ThreadUtils.e(runnableC0600Xd);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i) {
        BluetoothGattCharacteristicWrapper bluetoothGattCharacteristicWrapper = (BluetoothGattCharacteristicWrapper) this.b.b.get(bluetoothGattCharacteristic);
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        MU a = MU.a();
        RunnableC0600Xd runnableC0600Xd = new RunnableC0600Xd(c0652Zd, bluetoothGattCharacteristicWrapper, i, 1);
        a.getClass();
        ThreadUtils.e(runnableC0600Xd);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onConnectionStateChange(BluetoothGatt bluetoothGatt, final int i, final int i2) {
        String str;
        final C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        if (i2 == 2) {
            str = "Connected";
        } else {
            str = "Disconnected";
        }
        Log.i("cr_Bluetooth", "onConnectionStateChange status:" + i + " newState:" + str);
        MU a = MU.a();
        Runnable runnable = new Runnable() { // from class: WV.Yd
            @Override // java.lang.Runnable
            public final void run() {
                C0027Bb c0027Bb;
                boolean z;
                ChromeBluetoothDevice chromeBluetoothDevice = C0652Zd.this.a;
                int i3 = i2;
                if (i3 == 2) {
                    C0027Bb c0027Bb2 = chromeBluetoothDevice.c;
                    if (!c0027Bb2.a.requestMtu(517)) {
                        c0027Bb2.a.discoverServices();
                    }
                } else if (i3 == 0 && (c0027Bb = chromeBluetoothDevice.c) != null) {
                    c0027Bb.a.close();
                    chromeBluetoothDevice.c = null;
                }
                long j = chromeBluetoothDevice.a;
                if (j != 0) {
                    if (i3 == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    J.N.VIJOZ(3, i, j, chromeBluetoothDevice, z);
                }
            }
        };
        a.getClass();
        ThreadUtils.e(runnable);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorRead(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        BluetoothGattDescriptorWrapper bluetoothGattDescriptorWrapper = (BluetoothGattDescriptorWrapper) this.b.c.get(bluetoothGattDescriptor);
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        MU a = MU.a();
        RunnableC0522Ud runnableC0522Ud = new RunnableC0522Ud(c0652Zd, bluetoothGattDescriptorWrapper, i, 1);
        a.getClass();
        ThreadUtils.e(runnableC0522Ud);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i) {
        BluetoothGattDescriptorWrapper bluetoothGattDescriptorWrapper = (BluetoothGattDescriptorWrapper) this.b.c.get(bluetoothGattDescriptor);
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        MU a = MU.a();
        RunnableC0522Ud runnableC0522Ud = new RunnableC0522Ud(c0652Zd, bluetoothGattDescriptorWrapper, i, 0);
        a.getClass();
        ThreadUtils.e(runnableC0522Ud);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onMtuChanged(BluetoothGatt bluetoothGatt, int i, int i2) {
        String str;
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        if (i2 == 0) {
            str = "OK";
        } else {
            str = "Error";
        }
        Log.i("cr_Bluetooth", "onMtuChanged mtu:" + i + " status:" + i2 + "==" + str);
        MU a = MU.a();
        RunnableC0574Wd runnableC0574Wd = new RunnableC0574Wd(c0652Zd, 1);
        a.getClass();
        ThreadUtils.e(runnableC0574Wd);
    }

    @Override // android.bluetooth.BluetoothGattCallback
    public final void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i) {
        String str;
        C0652Zd c0652Zd = this.a;
        c0652Zd.getClass();
        if (i == 0) {
            str = "OK";
        } else {
            str = "Error";
        }
        Log.i("cr_Bluetooth", "onServicesDiscovered status:" + i + "==" + str);
        MU a = MU.a();
        RunnableC0574Wd runnableC0574Wd = new RunnableC0574Wd(c0652Zd, 0);
        a.getClass();
        ThreadUtils.e(runnableC0574Wd);
    }
}
