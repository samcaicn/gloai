package android.bluetooth;

import android.content.AttributionSource;
import android.os.RemoteException;
import android.os.SystemProperties;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public final class BluetoothDeviceSocExtImpl implements IBluetoothDeviceSocExt {
    private static final boolean DBG;
    public static final String TAG = "BluetoothDeviceSocExtImpl";

    static {
        DBG = !SystemProperties.getBoolean("ro.build.release_type", false) || SystemProperties.getBoolean("persist.sys.assert.panic", false);
    }

    public BluetoothDeviceSocExtImpl(Object base) {
    }

    public void setBondingInitiatedLocally(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device, boolean localInitiated) {
        Log.w(TAG, "mtk not support api setBondingInitiatedLocally");
    }

    public int getDeviceType(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device) {
        Log.w(TAG, "mtk not support api getDeviceType");
        return -1;
    }

    public boolean setLeAudioStatus(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device, int value) {
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,setLeAudioStatus failed");
            return false;
        }
        try {
            return service.setLeAudioStatus(device, value, attributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public int getLeAudioStatus(IBluetooth service, AttributionSource attributionSource, BluetoothDevice device) {
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,getLeAudioStatus failed");
            if (DBG) {
                Log.e(TAG, Log.getStackTraceString(new Throwable()));
                return 0;
            }
            return 0;
        }
        try {
            return service.getLeAudioStatus(device, attributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return 0;
        }
    }

    public boolean isLeAudioDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled,isLeAudioDevice failed");
            return false;
        }
        try {
            return service.isLeAudioDevice(addr, attributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public boolean isConnectableDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "BT not enabled,isConnectableDevice failed");
            return false;
        }
        try {
            return service.isConnectableDevice(addr, attributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return false;
        }
    }

    public BluetoothDevice findBrDevice(IBluetooth service, AttributionSource attributionSource, String addr) {
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,findBrDevice failed");
            if (DBG) {
                Log.e(TAG, Log.getStackTraceString(new Throwable()));
            }
        } else {
            try {
                return service.findBrDevice(addr, attributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return null;
    }

    public List<BluetoothDevice> findLeAudioDevices(IBluetooth service, AttributionSource attributionSource, String addr) {
        List<BluetoothDevice> defaultValue = new ArrayList<>();
        if (service == null || !isBluetoothEnabled()) {
            Log.w(TAG, "Bluetooth disabled,findLeAudioDevices failed");
            if (DBG) {
                Log.e(TAG, Log.getStackTraceString(new Throwable()));
            }
        } else {
            try {
                return service.findLeAudioDevices(addr, attributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return defaultValue;
    }

    private boolean isBluetoothEnabled() {
        BluetoothAdapter adapter = BluetoothAdapter.getDefaultAdapter();
        if (adapter == null || !adapter.isEnabled()) {
            return false;
        }
        return true;
    }
}
