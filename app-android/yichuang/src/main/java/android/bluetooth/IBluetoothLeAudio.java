package android.bluetooth;

import android.bluetooth.IBluetoothLeAudioCallback;
import android.bluetooth.IBluetoothLeBroadcastCallback;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothLeAudio extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.IBluetoothLeAudio";
    public static final int GROUP_NODE_ADDED = 1;
    public static final int GROUP_NODE_REMOVED = 2;
    public static final int GROUP_STATUS_ACTIVE = 1;
    public static final int GROUP_STATUS_INACTIVE = 0;
    public static final int GROUP_STATUS_TURNED_IDLE_DURING_CALL = 2;
    public static final int GROUP_STREAM_STATUS_IDLE = 0;
    public static final int GROUP_STREAM_STATUS_STREAMING = 1;
    public static final int LE_AUDIO_GROUP_ID_INVALID = -1;

    boolean connect(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean disconnect(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getActiveDevices(AttributionSource attributionSource) throws RemoteException;

    List<BluetoothLeBroadcastMetadata> getAllBroadcastMetadata(AttributionSource attributionSource) throws RemoteException;

    int getAudioLocation(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getAudioLocationOfSrc(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    BluetoothLeAudioCodecStatus getCodecStatus(int i, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getConnectedDevices(AttributionSource attributionSource) throws RemoteException;

    BluetoothDevice getConnectedGroupLeadDevice(int i, AttributionSource attributionSource) throws RemoteException;

    int getConnectionPolicy(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getConnectionState(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] iArr, AttributionSource attributionSource) throws RemoteException;

    int getGroupId(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    int getMaximumNumberOfBroadcasts(AttributionSource attributionSource) throws RemoteException;

    int getMaximumStreamsPerBroadcast(AttributionSource attributionSource) throws RemoteException;

    int getMaximumSubgroupsPerBroadcast(AttributionSource attributionSource) throws RemoteException;

    boolean groupAddNode(int i, BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean groupRemoveNode(int i, BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void inactiveUnicastProfile(AttributionSource attributionSource) throws RemoteException;

    boolean isBroadcastActive(AttributionSource attributionSource) throws RemoteException;

    boolean isBroadcastEnable(AttributionSource attributionSource) throws RemoteException;

    boolean isFallbackDeviceUsable(AttributionSource attributionSource) throws RemoteException;

    boolean isInbandRingtoneEnabled(AttributionSource attributionSource, int i) throws RemoteException;

    boolean isPlaying(int i, AttributionSource attributionSource) throws RemoteException;

    boolean isPreventUnicastProfile(AttributionSource attributionSource) throws RemoteException;

    void pauseBroadcastAndActiveUnicast(AttributionSource attributionSource) throws RemoteException;

    void registerCallback(IBluetoothLeAudioCallback iBluetoothLeAudioCallback, AttributionSource attributionSource) throws RemoteException;

    void registerLeBroadcastCallback(IBluetoothLeBroadcastCallback iBluetoothLeBroadcastCallback, AttributionSource attributionSource) throws RemoteException;

    boolean setActiveDevice(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void setCallState(boolean z, AttributionSource attributionSource) throws RemoteException;

    void setCcidInformation(ParcelUuid parcelUuid, int i, int i2, AttributionSource attributionSource) throws RemoteException;

    void setCodecConfigPreference(int i, BluetoothLeAudioCodecConfig bluetoothLeAudioCodecConfig, BluetoothLeAudioCodecConfig bluetoothLeAudioCodecConfig2, AttributionSource attributionSource) throws RemoteException;

    boolean setConnectionPolicy(BluetoothDevice bluetoothDevice, int i, AttributionSource attributionSource) throws RemoteException;

    void setInCall(boolean z, AttributionSource attributionSource) throws RemoteException;

    void setInactiveForHfpHandover(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void setVolume(int i, AttributionSource attributionSource) throws RemoteException;

    void startBroadcast(BluetoothLeBroadcastSettings bluetoothLeBroadcastSettings, AttributionSource attributionSource) throws RemoteException;

    void stopBroadcast(int i, AttributionSource attributionSource) throws RemoteException;

    void unregisterCallback(IBluetoothLeAudioCallback iBluetoothLeAudioCallback, AttributionSource attributionSource) throws RemoteException;

    void unregisterLeBroadcastCallback(IBluetoothLeBroadcastCallback iBluetoothLeBroadcastCallback, AttributionSource attributionSource) throws RemoteException;

    void updateBroadcast(int i, BluetoothLeBroadcastSettings bluetoothLeBroadcastSettings, AttributionSource attributionSource) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetoothLeAudio {
        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean connect(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean disconnect(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public List<BluetoothDevice> getConnectedDevices(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getConnectionState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean setActiveDevice(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public List<BluetoothDevice> getActiveDevices(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getConnectionPolicy(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public BluetoothDevice getConnectedGroupLeadDevice(int groupId, AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public BluetoothLeAudioCodecStatus getCodecStatus(int groupId, AttributionSource source) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setCodecConfigPreference(int groupId, BluetoothLeAudioCodecConfig inputCodecConfig, BluetoothLeAudioCodecConfig outputCodecConfig, AttributionSource source) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void registerCallback(IBluetoothLeAudioCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void unregisterCallback(IBluetoothLeAudioCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setCcidInformation(ParcelUuid userUuid, int ccid, int contextType, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setInCall(boolean inCall, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setInactiveForHfpHandover(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isFallbackDeviceUsable(AttributionSource source) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getGroupId(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setVolume(int volume, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean groupAddNode(int group_id, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean groupRemoveNode(int group_id, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getAudioLocation(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getAudioLocationOfSrc(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isInbandRingtoneEnabled(AttributionSource attributionSource, int groupId) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void registerLeBroadcastCallback(IBluetoothLeBroadcastCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void unregisterLeBroadcastCallback(IBluetoothLeBroadcastCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void startBroadcast(BluetoothLeBroadcastSettings broadcastSettings, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void stopBroadcast(int broadcastId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void updateBroadcast(int broadcastId, BluetoothLeBroadcastSettings broadcastSettings, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isPlaying(int broadcastId, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public List<BluetoothLeBroadcastMetadata> getAllBroadcastMetadata(AttributionSource attributionSource) throws RemoteException {
            return null;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getMaximumNumberOfBroadcasts(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getMaximumStreamsPerBroadcast(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public int getMaximumSubgroupsPerBroadcast(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isBroadcastEnable(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isPreventUnicastProfile(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void pauseBroadcastAndActiveUnicast(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void inactiveUnicastProfile(AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public void setCallState(boolean isCalling, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothLeAudio
        public boolean isBroadcastActive(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothLeAudio {
        static final int TRANSACTION_connect = 1;
        static final int TRANSACTION_disconnect = 2;
        static final int TRANSACTION_getActiveDevices = 7;
        static final int TRANSACTION_getAllBroadcastMetadata = 32;
        static final int TRANSACTION_getAudioLocation = 23;
        static final int TRANSACTION_getAudioLocationOfSrc = 24;
        static final int TRANSACTION_getCodecStatus = 11;
        static final int TRANSACTION_getConnectedDevices = 3;
        static final int TRANSACTION_getConnectedGroupLeadDevice = 10;
        static final int TRANSACTION_getConnectionPolicy = 9;
        static final int TRANSACTION_getConnectionState = 5;
        static final int TRANSACTION_getDevicesMatchingConnectionStates = 4;
        static final int TRANSACTION_getGroupId = 19;
        static final int TRANSACTION_getMaximumNumberOfBroadcasts = 33;
        static final int TRANSACTION_getMaximumStreamsPerBroadcast = 34;
        static final int TRANSACTION_getMaximumSubgroupsPerBroadcast = 35;
        static final int TRANSACTION_groupAddNode = 21;
        static final int TRANSACTION_groupRemoveNode = 22;
        static final int TRANSACTION_inactiveUnicastProfile = 39;
        static final int TRANSACTION_isBroadcastActive = 41;
        static final int TRANSACTION_isBroadcastEnable = 36;
        static final int TRANSACTION_isFallbackDeviceUsable = 18;
        static final int TRANSACTION_isInbandRingtoneEnabled = 25;
        static final int TRANSACTION_isPlaying = 31;
        static final int TRANSACTION_isPreventUnicastProfile = 37;
        static final int TRANSACTION_pauseBroadcastAndActiveUnicast = 38;
        static final int TRANSACTION_registerCallback = 13;
        static final int TRANSACTION_registerLeBroadcastCallback = 26;
        static final int TRANSACTION_setActiveDevice = 6;
        static final int TRANSACTION_setCallState = 40;
        static final int TRANSACTION_setCcidInformation = 15;
        static final int TRANSACTION_setCodecConfigPreference = 12;
        static final int TRANSACTION_setConnectionPolicy = 8;
        static final int TRANSACTION_setInCall = 16;
        static final int TRANSACTION_setInactiveForHfpHandover = 17;
        static final int TRANSACTION_setVolume = 20;
        static final int TRANSACTION_startBroadcast = 28;
        static final int TRANSACTION_stopBroadcast = 29;
        static final int TRANSACTION_unregisterCallback = 14;
        static final int TRANSACTION_unregisterLeBroadcastCallback = 27;
        static final int TRANSACTION_updateBroadcast = 30;

        public Stub() {
            attachInterface(this, IBluetoothLeAudio.DESCRIPTOR);
        }

        public static IBluetoothLeAudio asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBluetoothLeAudio.DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothLeAudio)) {
                return (IBluetoothLeAudio) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "connect";
                case 2:
                    return "disconnect";
                case 3:
                    return "getConnectedDevices";
                case 4:
                    return "getDevicesMatchingConnectionStates";
                case 5:
                    return "getConnectionState";
                case 6:
                    return "setActiveDevice";
                case 7:
                    return "getActiveDevices";
                case 8:
                    return "setConnectionPolicy";
                case 9:
                    return "getConnectionPolicy";
                case 10:
                    return "getConnectedGroupLeadDevice";
                case 11:
                    return "getCodecStatus";
                case 12:
                    return "setCodecConfigPreference";
                case 13:
                    return "registerCallback";
                case 14:
                    return "unregisterCallback";
                case 15:
                    return "setCcidInformation";
                case 16:
                    return "setInCall";
                case 17:
                    return "setInactiveForHfpHandover";
                case 18:
                    return "isFallbackDeviceUsable";
                case 19:
                    return "getGroupId";
                case 20:
                    return "setVolume";
                case 21:
                    return "groupAddNode";
                case 22:
                    return "groupRemoveNode";
                case 23:
                    return "getAudioLocation";
                case 24:
                    return "getAudioLocationOfSrc";
                case 25:
                    return "isInbandRingtoneEnabled";
                case 26:
                    return "registerLeBroadcastCallback";
                case 27:
                    return "unregisterLeBroadcastCallback";
                case 28:
                    return "startBroadcast";
                case 29:
                    return "stopBroadcast";
                case 30:
                    return "updateBroadcast";
                case 31:
                    return "isPlaying";
                case 32:
                    return "getAllBroadcastMetadata";
                case 33:
                    return "getMaximumNumberOfBroadcasts";
                case 34:
                    return "getMaximumStreamsPerBroadcast";
                case 35:
                    return "getMaximumSubgroupsPerBroadcast";
                case 36:
                    return "isBroadcastEnable";
                case 37:
                    return "isPreventUnicastProfile";
                case 38:
                    return "pauseBroadcastAndActiveUnicast";
                case 39:
                    return "inactiveUnicastProfile";
                case 40:
                    return "setCallState";
                case 41:
                    return "isBroadcastActive";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IBluetoothLeAudio.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBluetoothLeAudio.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg1 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result = connect(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    BluetoothDevice _arg02 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg12 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result2 = disconnect(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    AttributionSource _arg03 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result3 = getConnectedDevices(_arg03);
                    reply.writeNoException();
                    reply.writeTypedList(_result3, 1);
                    return true;
                case 4:
                    int[] _arg04 = data.createIntArray();
                    AttributionSource _arg13 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result4 = getDevicesMatchingConnectionStates(_arg04, _arg13);
                    reply.writeNoException();
                    reply.writeTypedList(_result4, 1);
                    return true;
                case 5:
                    BluetoothDevice _arg05 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg14 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result5 = getConnectionState(_arg05, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    BluetoothDevice _arg06 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg15 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result6 = setActiveDevice(_arg06, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    AttributionSource _arg07 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothDevice> _result7 = getActiveDevices(_arg07);
                    reply.writeNoException();
                    reply.writeTypedList(_result7, 1);
                    return true;
                case 8:
                    BluetoothDevice _arg08 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg16 = data.readInt();
                    AttributionSource _arg2 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result8 = setConnectionPolicy(_arg08, _arg16, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 9:
                    BluetoothDevice _arg09 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg17 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result9 = getConnectionPolicy(_arg09, _arg17);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    AttributionSource _arg18 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    BluetoothDevice _result10 = getConnectedGroupLeadDevice(_arg010, _arg18);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    AttributionSource _arg19 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    BluetoothLeAudioCodecStatus _result11 = getCodecStatus(_arg011, _arg19);
                    reply.writeNoException();
                    reply.writeTypedObject(_result11, 1);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    BluetoothLeAudioCodecConfig _arg110 = (BluetoothLeAudioCodecConfig) data.readTypedObject(BluetoothLeAudioCodecConfig.CREATOR);
                    BluetoothLeAudioCodecConfig _arg22 = (BluetoothLeAudioCodecConfig) data.readTypedObject(BluetoothLeAudioCodecConfig.CREATOR);
                    AttributionSource _arg3 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setCodecConfigPreference(_arg012, _arg110, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 13:
                    IBluetoothLeAudioCallback _arg013 = IBluetoothLeAudioCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg111 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerCallback(_arg013, _arg111);
                    reply.writeNoException();
                    return true;
                case 14:
                    IBluetoothLeAudioCallback _arg014 = IBluetoothLeAudioCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg112 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterCallback(_arg014, _arg112);
                    reply.writeNoException();
                    return true;
                case 15:
                    ParcelUuid _arg015 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    int _arg113 = data.readInt();
                    int _arg23 = data.readInt();
                    AttributionSource _arg32 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setCcidInformation(_arg015, _arg113, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                case 16:
                    boolean _arg016 = data.readBoolean();
                    AttributionSource _arg114 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setInCall(_arg016, _arg114);
                    reply.writeNoException();
                    return true;
                case 17:
                    BluetoothDevice _arg017 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg115 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setInactiveForHfpHandover(_arg017, _arg115);
                    reply.writeNoException();
                    return true;
                case 18:
                    AttributionSource _arg018 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result12 = isFallbackDeviceUsable(_arg018);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 19:
                    BluetoothDevice _arg019 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg116 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result13 = getGroupId(_arg019, _arg116);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 20:
                    int _arg020 = data.readInt();
                    AttributionSource _arg117 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setVolume(_arg020, _arg117);
                    return true;
                case 21:
                    int _arg021 = data.readInt();
                    BluetoothDevice _arg118 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg24 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result14 = groupAddNode(_arg021, _arg118, _arg24);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 22:
                    int _arg022 = data.readInt();
                    BluetoothDevice _arg119 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg25 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result15 = groupRemoveNode(_arg022, _arg119, _arg25);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 23:
                    BluetoothDevice _arg023 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg120 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result16 = getAudioLocation(_arg023, _arg120);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 24:
                    BluetoothDevice _arg024 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg121 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result17 = getAudioLocationOfSrc(_arg024, _arg121);
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 25:
                    AttributionSource _arg025 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    int _arg122 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result18 = isInbandRingtoneEnabled(_arg025, _arg122);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 26:
                    IBluetoothLeBroadcastCallback _arg026 = IBluetoothLeBroadcastCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg123 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerLeBroadcastCallback(_arg026, _arg123);
                    reply.writeNoException();
                    return true;
                case 27:
                    IBluetoothLeBroadcastCallback _arg027 = IBluetoothLeBroadcastCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg124 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterLeBroadcastCallback(_arg027, _arg124);
                    reply.writeNoException();
                    return true;
                case 28:
                    BluetoothLeBroadcastSettings _arg028 = (BluetoothLeBroadcastSettings) data.readTypedObject(BluetoothLeBroadcastSettings.CREATOR);
                    AttributionSource _arg125 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startBroadcast(_arg028, _arg125);
                    reply.writeNoException();
                    return true;
                case 29:
                    int _arg029 = data.readInt();
                    AttributionSource _arg126 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopBroadcast(_arg029, _arg126);
                    reply.writeNoException();
                    return true;
                case 30:
                    int _arg030 = data.readInt();
                    BluetoothLeBroadcastSettings _arg127 = (BluetoothLeBroadcastSettings) data.readTypedObject(BluetoothLeBroadcastSettings.CREATOR);
                    AttributionSource _arg26 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    updateBroadcast(_arg030, _arg127, _arg26);
                    reply.writeNoException();
                    return true;
                case 31:
                    int _arg031 = data.readInt();
                    AttributionSource _arg128 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result19 = isPlaying(_arg031, _arg128);
                    reply.writeNoException();
                    reply.writeBoolean(_result19);
                    return true;
                case 32:
                    AttributionSource _arg032 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    List<BluetoothLeBroadcastMetadata> _result20 = getAllBroadcastMetadata(_arg032);
                    reply.writeNoException();
                    reply.writeTypedList(_result20, 1);
                    return true;
                case 33:
                    AttributionSource _arg033 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result21 = getMaximumNumberOfBroadcasts(_arg033);
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 34:
                    AttributionSource _arg034 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result22 = getMaximumStreamsPerBroadcast(_arg034);
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 35:
                    AttributionSource _arg035 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result23 = getMaximumSubgroupsPerBroadcast(_arg035);
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 36:
                    AttributionSource _arg036 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result24 = isBroadcastEnable(_arg036);
                    reply.writeNoException();
                    reply.writeBoolean(_result24);
                    return true;
                case 37:
                    AttributionSource _arg037 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result25 = isPreventUnicastProfile(_arg037);
                    reply.writeNoException();
                    reply.writeBoolean(_result25);
                    return true;
                case 38:
                    AttributionSource _arg038 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    pauseBroadcastAndActiveUnicast(_arg038);
                    reply.writeNoException();
                    return true;
                case 39:
                    AttributionSource _arg039 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    inactiveUnicastProfile(_arg039);
                    reply.writeNoException();
                    return true;
                case 40:
                    boolean _arg040 = data.readBoolean();
                    AttributionSource _arg129 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    setCallState(_arg040, _arg129);
                    reply.writeNoException();
                    return true;
                case 41:
                    AttributionSource _arg041 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result26 = isBroadcastActive(_arg041);
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        private static class Proxy implements IBluetoothLeAudio {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBluetoothLeAudio.DESCRIPTOR;
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean connect(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean disconnect(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public List<BluetoothDevice> getConnectedDevices(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public List<BluetoothDevice> getDevicesMatchingConnectionStates(int[] states, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeIntArray(states);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getConnectionState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean setActiveDevice(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public List<BluetoothDevice> getActiveDevices(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothDevice> _result = _reply.createTypedArrayList(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean setConnectionPolicy(BluetoothDevice device, int connectionPolicy, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(connectionPolicy);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getConnectionPolicy(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public BluetoothDevice getConnectedGroupLeadDevice(int groupId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    BluetoothDevice _result = (BluetoothDevice) _reply.readTypedObject(BluetoothDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public BluetoothLeAudioCodecStatus getCodecStatus(int groupId, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    BluetoothLeAudioCodecStatus _result = (BluetoothLeAudioCodecStatus) _reply.readTypedObject(BluetoothLeAudioCodecStatus.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setCodecConfigPreference(int groupId, BluetoothLeAudioCodecConfig inputCodecConfig, BluetoothLeAudioCodecConfig outputCodecConfig, AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(groupId);
                    _data.writeTypedObject(inputCodecConfig, 0);
                    _data.writeTypedObject(outputCodecConfig, 0);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void registerCallback(IBluetoothLeAudioCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void unregisterCallback(IBluetoothLeAudioCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setCcidInformation(ParcelUuid userUuid, int ccid, int contextType, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(userUuid, 0);
                    _data.writeInt(ccid);
                    _data.writeInt(contextType);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setInCall(boolean inCall, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeBoolean(inCall);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setInactiveForHfpHandover(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isFallbackDeviceUsable(AttributionSource source) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(source, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getGroupId(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setVolume(int volume, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(volume);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(20, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean groupAddNode(int group_id, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(group_id);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean groupRemoveNode(int group_id, BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(group_id);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getAudioLocation(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getAudioLocationOfSrc(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isInbandRingtoneEnabled(AttributionSource attributionSource, int groupId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    _data.writeInt(groupId);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void registerLeBroadcastCallback(IBluetoothLeBroadcastCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void unregisterLeBroadcastCallback(IBluetoothLeBroadcastCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void startBroadcast(BluetoothLeBroadcastSettings broadcastSettings, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(broadcastSettings, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void stopBroadcast(int broadcastId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(broadcastId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void updateBroadcast(int broadcastId, BluetoothLeBroadcastSettings broadcastSettings, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(broadcastId);
                    _data.writeTypedObject(broadcastSettings, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isPlaying(int broadcastId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeInt(broadcastId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public List<BluetoothLeBroadcastMetadata> getAllBroadcastMetadata(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    List<BluetoothLeBroadcastMetadata> _result = _reply.createTypedArrayList(BluetoothLeBroadcastMetadata.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getMaximumNumberOfBroadcasts(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getMaximumStreamsPerBroadcast(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public int getMaximumSubgroupsPerBroadcast(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isBroadcastEnable(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isPreventUnicastProfile(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void pauseBroadcastAndActiveUnicast(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void inactiveUnicastProfile(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public void setCallState(boolean isCalling, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeBoolean(isCalling);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothLeAudio
            public boolean isBroadcastActive(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeAudio.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 40;
        }
    }
}
