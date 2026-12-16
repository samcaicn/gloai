package android.bluetooth;

import android.content.Context;
import android.content.integrity.InstallerAllowedByManifestFormula;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothManager {
    private static final String TAG = BluetoothManager.class.getSimpleName();
    private final BluetoothAdapter mAdapter;
    private final Context mContext;

    public BluetoothManager(Context context) {
        this.mAdapter = BluetoothAdapter.createAdapter(context.getAttributionSource());
        this.mContext = context;
    }

    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    public int getConnectionState(BluetoothDevice device, int profile) {
        List<BluetoothDevice> connectedDevices = getConnectedDevices(profile);
        for (BluetoothDevice connectedDevice : connectedDevices) {
            if (device.equals(connectedDevice)) {
                return 2;
            }
        }
        return 0;
    }

    public List<BluetoothDevice> getConnectedDevices(int profile) {
        return getDevicesMatchingConnectionStates(profile, new int[]{2});
    }

    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int profile, int[] states) {
        if (profile != 7 && profile != 8) {
            throw new IllegalArgumentException("Profile not supported: " + profile);
        }
        List<BluetoothDevice> devices = new ArrayList<>();
        try {
            IBluetoothGatt iGatt = this.mAdapter.getBluetoothGatt();
            return iGatt == null ? devices : Attributable.setAttributionSource(iGatt.getDevicesMatchingConnectionStates(states, this.mContext.getAttributionSource()), this.mContext.getAttributionSource());
        } catch (RemoteException e) {
            Log.e(TAG, InstallerAllowedByManifestFormula.INSTALLER_CERTIFICATE_NOT_EVALUATED, e);
            return devices;
        }
    }

    public BluetoothGattServer openGattServer(Context context, BluetoothGattServerCallback callback) {
        return openGattServer(context, callback, 0);
    }

    public BluetoothGattServer openGattServer(Context context, BluetoothGattServerCallback callback, boolean eattSupport) {
        return openGattServer(context, callback, 0, eattSupport);
    }

    public BluetoothGattServer openGattServer(Context context, BluetoothGattServerCallback callback, int transport) {
        return openGattServer(context, callback, transport, false);
    }

    public BluetoothGattServer openGattServer(Context context, BluetoothGattServerCallback callback, int transport, boolean eattSupport) {
        if (context == null || callback == null) {
            throw new IllegalArgumentException("null parameter: " + context + " " + callback);
        }
        IBluetoothGatt iGatt = this.mAdapter.getBluetoothGatt();
        if (iGatt == null) {
            Log.e(TAG, "Fail to get GATT Server connection");
            return null;
        }
        BluetoothGattServer mGattServer = new BluetoothGattServer(iGatt, transport, this.mAdapter);
        Boolean regStatus = Boolean.valueOf(mGattServer.registerCallback(callback, eattSupport));
        if (regStatus.booleanValue()) {
            return mGattServer;
        }
        return null;
    }
}
