package org.chromium.device.bluetooth;

import J.N;
import WV.AbstractC0657Zi;
import WV.AbstractC0721ah;
import WV.AbstractC2269yp;
import WV.C0053Cb;
import WV.C0079Db;
import WV.C0444Rd;
import WV.C0496Td;
import WV.C0718ae;
import WV.C0783be;
import WV.C0817cA;
import WV.C1879sj;
import WV.MU;
import android.bluetooth.BluetoothDevice;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.util.ArraySet;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.base.ThreadUtils;
import org.chromium.device.bluetooth.ChromeBluetoothAdapter;
import org.chromium.device.bluetooth.wrapper.BluetoothAdapterWrapper;
import org.chromium.device.bluetooth.wrapper.BluetoothDeviceWrapper;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class ChromeBluetoothAdapter extends BroadcastReceiver {
    public static final /* synthetic */ int e = 0;
    public long a;
    public final BluetoothAdapterWrapper b;
    public final C0783be c;
    public C1879sj d;

    public ChromeBluetoothAdapter(long j, BluetoothAdapterWrapper bluetoothAdapterWrapper) {
        this.a = j;
        this.b = bluetoothAdapterWrapper;
        if (bluetoothAdapterWrapper != null) {
            this.c = new C0783be(new C0444Rd(bluetoothAdapterWrapper), new C0496Td(this));
        } else {
            this.c = null;
        }
        if (bluetoothAdapterWrapper != null) {
            AbstractC0721ah.c(bluetoothAdapterWrapper.b, this, new IntentFilter("android.bluetooth.adapter.action.STATE_CHANGED"));
        }
        if (bluetoothAdapterWrapper == null) {
            Log.i("cr_Bluetooth", "ChromeBluetoothAdapter created with no adapterWrapper.");
        } else {
            Log.i("cr_Bluetooth", "ChromeBluetoothAdapter created with provided adapterWrapper.");
        }
    }

    public static ChromeBluetoothAdapter create(long j, BluetoothAdapterWrapper bluetoothAdapterWrapper) {
        return new ChromeBluetoothAdapter(j, bluetoothAdapterWrapper);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [java.lang.Object, WV.cA] */
    public final boolean a() {
        int i = Build.VERSION.SDK_INT;
        BluetoothAdapterWrapper bluetoothAdapterWrapper = this.b;
        if (i >= 31) {
            Context context = bluetoothAdapterWrapper.b;
            if (context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_SCAN") == 0 && context.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                return true;
            }
            return false;
        }
        if (C0817cA.a == null) {
            C0817cA.a = new Object();
        }
        C0817cA.a.getClass();
        if (C0817cA.a() && bluetoothAdapterWrapper.b.checkCallingOrSelfPermission("android.permission.ACCESS_FINE_LOCATION") == 0) {
            return true;
        }
        return false;
    }

    public final String getAddress() {
        if (isPresent()) {
            return this.b.a.getAddress();
        }
        return "";
    }

    public final String getName() {
        if (isPresent()) {
            return this.b.a.getName();
        }
        return "";
    }

    public final int getOsPermissionStatus() {
        if (!isPresent() || !a()) {
            return 1;
        }
        return 2;
    }

    public final boolean isDiscoverable() {
        if (isPresent() && this.b.a.getScanMode() == 23) {
            return true;
        }
        return false;
    }

    public final boolean isDiscovering() {
        if (isPresent()) {
            if (this.b.a.isDiscovering() || this.c.c == 1) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isPowered() {
        if (isPresent() && this.b.a.isEnabled()) {
            return true;
        }
        return false;
    }

    public final boolean isPresent() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final void onBluetoothAdapterAndroidDestruction() {
        stopScan();
        this.a = 0L;
        BluetoothAdapterWrapper bluetoothAdapterWrapper = this.b;
        if (bluetoothAdapterWrapper != null) {
            bluetoothAdapterWrapper.b.unregisterReceiver(this);
        }
        C1879sj c1879sj = this.d;
        if (c1879sj != null && bluetoothAdapterWrapper != null) {
            bluetoothAdapterWrapper.b.unregisterReceiver(c1879sj);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        String action = intent.getAction();
        if (isPresent() && "android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", Integer.MIN_VALUE);
            switch (intExtra) {
                case 10:
                    str = "STATE_OFF";
                    break;
                case 11:
                    str = "STATE_TURNING_ON";
                    break;
                case 12:
                    str = "STATE_ON";
                    break;
                case 13:
                    str = "STATE_TURNING_OFF";
                    break;
                default:
                    str = AbstractC0657Zi.a(intExtra, "illegal state: ");
                    break;
            }
            AbstractC2269yp.a("onReceive: BluetoothAdapter.ACTION_STATE_CHANGED: ", str, "cr_Bluetooth");
            if (intExtra != 10) {
                if (intExtra == 12) {
                    N.VJOZ(19, this.a, this, true);
                    return;
                }
                return;
            }
            N.VJOZ(19, this.a, this, false);
        }
    }

    public final boolean setPowered(boolean z) {
        BluetoothAdapterWrapper bluetoothAdapterWrapper = this.b;
        if (z) {
            if (!isPresent() || !bluetoothAdapterWrapper.a.enable()) {
                return false;
            }
            return true;
        }
        if (!isPresent() || !bluetoothAdapterWrapper.a.disable()) {
            return false;
        }
        return true;
    }

    public final boolean startListingPairedDevices() {
        if (isPresent()) {
            BluetoothAdapterWrapper bluetoothAdapterWrapper = this.b;
            if (bluetoothAdapterWrapper.c) {
                if (Build.VERSION.SDK_INT >= 31 && bluetoothAdapterWrapper.b.checkCallingOrSelfPermission("android.permission.BLUETOOTH_CONNECT") != 0) {
                    return false;
                }
                Set<BluetoothDevice> bondedDevices = bluetoothAdapterWrapper.a.getBondedDevices();
                final ArraySet arraySet = new ArraySet(bondedDevices.size());
                Iterator<BluetoothDevice> it = bondedDevices.iterator();
                while (it.hasNext()) {
                    arraySet.add(new BluetoothDeviceWrapper(it.next()));
                }
                MU a = MU.a();
                Runnable runnable = new Runnable() { // from class: WV.Sd
                    /* JADX WARN: Type inference failed for: r1v0, types: [WV.sj, android.content.BroadcastReceiver] */
                    @Override // java.lang.Runnable
                    public final void run() {
                        int i = ChromeBluetoothAdapter.e;
                        ChromeBluetoothAdapter chromeBluetoothAdapter = ChromeBluetoothAdapter.this;
                        Iterator it2 = arraySet.iterator();
                        while (it2.hasNext()) {
                            BluetoothDeviceWrapper bluetoothDeviceWrapper = (BluetoothDeviceWrapper) it2.next();
                            J.N.VJOOO(7, chromeBluetoothAdapter.a, chromeBluetoothAdapter, bluetoothDeviceWrapper.a.getAddress(), bluetoothDeviceWrapper);
                        }
                        if (chromeBluetoothAdapter.d != null) {
                            return;
                        }
                        C0496Td c0496Td = new C0496Td(chromeBluetoothAdapter);
                        BluetoothAdapterWrapper bluetoothAdapterWrapper2 = chromeBluetoothAdapter.b;
                        bluetoothAdapterWrapper2.getClass();
                        ?? broadcastReceiver = new BroadcastReceiver();
                        broadcastReceiver.a = c0496Td;
                        chromeBluetoothAdapter.d = broadcastReceiver;
                        AbstractC0721ah.c(bluetoothAdapterWrapper2.b, broadcastReceiver, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
                    }
                };
                a.getClass();
                ThreadUtils.d(runnable);
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean startScan(List list) {
        if (isPresent() && a()) {
            C0783be c0783be = this.c;
            c0783be.getClass();
            c0783be.e = new C0718ae(c0783be);
            c0783be.d = list;
            C0079Db c0079Db = (C0079Db) c0783be.a.get();
            if (c0079Db == null) {
                c0783be.e = null;
                c0783be.d = null;
                return false;
            }
            try {
                c0079Db.a(c0783be.d, c0783be.e);
                c0783be.c = 1;
                return true;
            } catch (IllegalArgumentException e2) {
                Log.e("cr_Bluetooth", "Cannot start scan: ".concat(String.valueOf(e2)));
                c0783be.e = null;
                c0783be.d = null;
                return false;
            } catch (IllegalStateException e3) {
                Log.e("cr_Bluetooth", "Adapter is off. Cannot start scan: ".concat(String.valueOf(e3)));
                c0783be.e = null;
                c0783be.d = null;
                return false;
            }
        }
        return false;
    }

    public final boolean stopScan() {
        C0783be c0783be;
        int i;
        if (!isPresent() || (i = (c0783be = this.c).c) == 0) {
            return false;
        }
        if (i == 1) {
            try {
                C0079Db c0079Db = (C0079Db) c0783be.a.get();
                if (c0079Db != null) {
                    c0079Db.a.stopScan((C0053Cb) c0079Db.b.remove(c0783be.e));
                }
            } catch (IllegalArgumentException e2) {
                Log.e("cr_Bluetooth", "Cannot stop scan: ".concat(String.valueOf(e2)));
            } catch (IllegalStateException e3) {
                Log.e("cr_Bluetooth", "Adapter is off. Cannot stop scan: ".concat(String.valueOf(e3)));
            }
        }
        c0783be.c = 0;
        c0783be.e = null;
        c0783be.d = null;
        return true;
    }
}
