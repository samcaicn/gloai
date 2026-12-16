package android.bluetooth;

import android.annotation.SystemApi;
import android.bluetooth.IBluetoothHearingAid;
import android.content.AttributionSource;
import android.content.Context;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public final class BluetoothHearingAid implements BluetoothProfile {

    @SystemApi
    public static final String ACTION_ACTIVE_DEVICE_CHANGED = "android.bluetooth.hearingaid.profile.action.ACTIVE_DEVICE_CHANGED";
    public static final String ACTION_CONNECTION_STATE_CHANGED = "android.bluetooth.hearingaid.profile.action.CONNECTION_STATE_CHANGED";
    private static final boolean DBG = true;

    @SystemApi
    public static final long HI_SYNC_ID_INVALID = 0;

    @SystemApi
    public static final int MODE_BINAURAL = 1;

    @SystemApi
    public static final int MODE_MONAURAL = 0;

    @SystemApi
    public static final int MODE_UNKNOWN = -1;

    @SystemApi
    public static final int SIDE_LEFT = 0;

    @SystemApi
    public static final int SIDE_RIGHT = 1;

    @SystemApi
    public static final int SIDE_UNKNOWN = -1;
    private static final String TAG = "BluetoothHearingAid";
    private static final boolean VDBG = Log.isLoggable(TAG, 2);
    private final BluetoothAdapter mAdapter;
    private final AttributionSource mAttributionSource;
    private IBluetoothHearingAid mService = null;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface DeviceMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public @interface DeviceSide {
    }

    @SystemApi
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static final class AdvertisementServiceData implements Parcelable {
        public static final Parcelable.Creator<AdvertisementServiceData> CREATOR = new Parcelable.Creator<AdvertisementServiceData>() { // from class: android.bluetooth.BluetoothHearingAid.AdvertisementServiceData.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AdvertisementServiceData createFromParcel(Parcel in) {
                return new AdvertisementServiceData(in);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public AdvertisementServiceData[] newArray(int size) {
                return new AdvertisementServiceData[size];
            }
        };
        private static final String TAG = "AdvertisementData";
        private final int mCapability;
        private final int mTruncatedHiSyncId;

        public AdvertisementServiceData(int capability, int truncatedHiSyncId) {
            Log.d(TAG, "capability:" + capability + " truncatedHiSyncId:" + truncatedHiSyncId);
            this.mCapability = capability;
            this.mTruncatedHiSyncId = truncatedHiSyncId;
        }

        @SystemApi
        public int getDeviceMode() {
            if (BluetoothHearingAid.VDBG) {
                Log.v(TAG, "getDeviceMode()");
            }
            return (this.mCapability >> 1) & 1;
        }

        private AdvertisementServiceData(Parcel in) {
            this.mCapability = in.readInt();
            this.mTruncatedHiSyncId = in.readInt();
        }

        @SystemApi
        public int getDeviceSide() {
            if (BluetoothHearingAid.VDBG) {
                Log.v(TAG, "getDeviceSide()");
            }
            return this.mCapability & 1;
        }

        @SystemApi
        public boolean isCsipSupported() {
            if (BluetoothHearingAid.VDBG) {
                Log.v(TAG, "isCsipSupported()");
            }
            return ((this.mCapability >> 2) & 1) != 0;
        }

        @SystemApi
        public int getTruncatedHiSyncId() {
            if (BluetoothHearingAid.VDBG) {
                Log.v(TAG, "getTruncatedHiSyncId: " + this.mTruncatedHiSyncId);
            }
            return this.mTruncatedHiSyncId;
        }

        @SystemApi
        public boolean isInPairWith(AdvertisementServiceData data) {
            if (BluetoothHearingAid.VDBG) {
                Log.v(TAG, "isInPairWith()");
            }
            if (data == null) {
                return false;
            }
            boolean bothSupportCsip = isCsipSupported() && data.isCsipSupported();
            boolean isDifferentSide = (getDeviceSide() == -1 || data.getDeviceSide() == -1 || getDeviceSide() == data.getDeviceSide()) ? false : true;
            boolean isSameTruncatedHiSyncId = this.mTruncatedHiSyncId == data.mTruncatedHiSyncId;
            return bothSupportCsip && isDifferentSide && isSameTruncatedHiSyncId;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeInt(this.mCapability);
            dest.writeInt(this.mTruncatedHiSyncId);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public BluetoothHearingAid(Context context, BluetoothAdapter adapter) {
        this.mAdapter = adapter;
        this.mAttributionSource = adapter.getAttributionSource();
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceConnected(IBinder service) {
        this.mService = IBluetoothHearingAid.Stub.asInterface(service);
    }

    @Override // android.bluetooth.BluetoothProfile
    public void onServiceDisconnected() {
        this.mService = null;
    }

    private IBluetoothHearingAid getService() {
        return this.mService;
    }

    @Override // android.bluetooth.BluetoothProfile
    public BluetoothAdapter getAdapter() {
        return this.mAdapter;
    }

    public boolean connect(BluetoothDevice device) {
        Log.d(TAG, "connect(" + device + ")");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.connect(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public boolean disconnect(BluetoothDevice device) {
        Log.d(TAG, "disconnect(" + device + ")");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.disconnect(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getConnectedDevices() {
        if (VDBG) {
            Log.v(TAG, "getConnectedDevices()");
        }
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getConnectedDevices(this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states) {
        if (VDBG) {
            Log.v(TAG, "getDevicesMatchingStates()");
        }
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getDevicesMatchingConnectionStates(states, this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    @Override // android.bluetooth.BluetoothProfile
    public int getConnectionState(BluetoothDevice device) {
        if (VDBG) {
            Log.v(TAG, "getState(" + device + ")");
        }
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionState(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    public boolean setActiveDevice(BluetoothDevice device) {
        Log.d(TAG, "setActiveDevice(" + device + ")");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (!isEnabled()) {
            return false;
        }
        if (device == null || isValidDevice(device)) {
            try {
                return service.setActiveDevice(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    public List<BluetoothDevice> getActiveDevices() {
        if (VDBG) {
            Log.v(TAG, "getActiveDevices()");
        }
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                return Attributable.setAttributionSource(service.getActiveDevices(this.mAttributionSource), this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
        return Collections.emptyList();
    }

    @SystemApi
    public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy) {
        Log.d(TAG, "setConnectionPolicy(" + device + ", " + connectionPolicy + ")");
        verifyDeviceNotNull(device, "setConnectionPolicy");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return false;
        }
        if (!isEnabled() || !isValidDevice(device)) {
            return false;
        }
        if (connectionPolicy == 0 || connectionPolicy == 100) {
            try {
                return service.setConnectionPolicy(device, connectionPolicy, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return false;
            }
        }
        return false;
    }

    @SystemApi
    public int getConnectionPolicy(BluetoothDevice device) {
        if (VDBG) {
            Log.v(TAG, "getConnectionPolicy(" + device + ")");
        }
        verifyDeviceNotNull(device, "getConnectionPolicy");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return 0;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getConnectionPolicy(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0;
            }
        }
        return 0;
    }

    public static String stateToString(int state) {
        switch (state) {
            case 0:
                return "disconnected";
            case 1:
                return "connecting";
            case 2:
                return "connected";
            case 3:
                return "disconnecting";
            default:
                return "<unknown state " + state + ">";
        }
    }

    @SystemApi
    public void setVolume(int volume) {
        Log.d(TAG, "setVolume(" + volume + ")");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
        } else if (isEnabled()) {
            try {
                service.setVolume(volume, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            }
        }
    }

    @SystemApi
    public long getHiSyncId(BluetoothDevice device) {
        if (VDBG) {
            Log.v(TAG, "getHiSyncId(" + device + ")");
        }
        verifyDeviceNotNull(device, "getHiSyncId");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return 0L;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getHiSyncId(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return 0L;
            }
        }
        return 0L;
    }

    @SystemApi
    public int getDeviceSide(BluetoothDevice device) {
        if (VDBG) {
            Log.v(TAG, "getDeviceSide(" + device + ")");
        }
        verifyDeviceNotNull(device, "getDeviceSide");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return -1;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getDeviceSide(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return -1;
            }
        }
        return -1;
    }

    @SystemApi
    public int getDeviceMode(BluetoothDevice device) {
        if (VDBG) {
            Log.v(TAG, "getDeviceMode(" + device + ")");
        }
        verifyDeviceNotNull(device, "getDeviceMode");
        IBluetoothHearingAid service = getService();
        if (service == null) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return -1;
        }
        if (isEnabled() && isValidDevice(device)) {
            try {
                return service.getDeviceMode(device, this.mAttributionSource);
            } catch (RemoteException e) {
                Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
                return -1;
            }
        }
        return -1;
    }

    @SystemApi
    public AdvertisementServiceData getAdvertisementServiceData(BluetoothDevice device) {
        Log.d(TAG, "getAdvertisementServiceData()");
        IBluetoothHearingAid service = getService();
        if (service == null || !isEnabled() || !isValidDevice(device)) {
            Log.w(TAG, "Proxy not attached to service");
            Log.d(TAG, Log.getStackTraceString(new Throwable()));
            return null;
        }
        try {
            return service.getAdvertisementServiceData(device, this.mAttributionSource);
        } catch (RemoteException e) {
            Log.e(TAG, e.toString() + "\n" + Log.getStackTraceString(new Throwable()));
            return null;
        }
    }

    private boolean isEnabled() {
        return this.mAdapter.getState() == 12;
    }

    private void verifyDeviceNotNull(BluetoothDevice device, String methodName) {
        if (device == null) {
            Log.e(TAG, methodName + ": device param is null");
            throw new IllegalArgumentException("Device cannot be null");
        }
    }

    private boolean isValidDevice(BluetoothDevice device) {
        return device != null && BluetoothAdapter.checkBluetoothAddress(device.getAddress());
    }
}
