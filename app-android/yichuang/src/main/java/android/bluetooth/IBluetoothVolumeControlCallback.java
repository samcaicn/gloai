package android.bluetooth;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothVolumeControlCallback extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.IBluetoothVolumeControlCallback";

    void onDeviceVolumeChanged(BluetoothDevice bluetoothDevice, int i) throws RemoteException;

    void onVolumeOffsetAudioDescriptionChanged(BluetoothDevice bluetoothDevice, int i, String str) throws RemoteException;

    void onVolumeOffsetAudioLocationChanged(BluetoothDevice bluetoothDevice, int i, int i2) throws RemoteException;

    void onVolumeOffsetChanged(BluetoothDevice bluetoothDevice, int i, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetoothVolumeControlCallback {
        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetChanged(BluetoothDevice device, int instanceId, int volumeOffset) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetAudioLocationChanged(BluetoothDevice device, int instanceId, int audioLocation) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onVolumeOffsetAudioDescriptionChanged(BluetoothDevice device, int instanceId, String audioDescription) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothVolumeControlCallback
        public void onDeviceVolumeChanged(BluetoothDevice device, int volume) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothVolumeControlCallback {
        static final int TRANSACTION_onDeviceVolumeChanged = 4;
        static final int TRANSACTION_onVolumeOffsetAudioDescriptionChanged = 3;
        static final int TRANSACTION_onVolumeOffsetAudioLocationChanged = 2;
        static final int TRANSACTION_onVolumeOffsetChanged = 1;

        public Stub() {
            attachInterface(this, IBluetoothVolumeControlCallback.DESCRIPTOR);
        }

        public static IBluetoothVolumeControlCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBluetoothVolumeControlCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothVolumeControlCallback)) {
                return (IBluetoothVolumeControlCallback) iin;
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
                    return "onVolumeOffsetChanged";
                case 2:
                    return "onVolumeOffsetAudioLocationChanged";
                case 3:
                    return "onVolumeOffsetAudioDescriptionChanged";
                case 4:
                    return "onDeviceVolumeChanged";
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
                data.enforceInterface(IBluetoothVolumeControlCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBluetoothVolumeControlCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onVolumeOffsetChanged(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    BluetoothDevice _arg02 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    onVolumeOffsetAudioLocationChanged(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    BluetoothDevice _arg03 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg13 = data.readInt();
                    String _arg23 = data.readString();
                    data.enforceNoDataAvail();
                    onVolumeOffsetAudioDescriptionChanged(_arg03, _arg13, _arg23);
                    return true;
                case 4:
                    BluetoothDevice _arg04 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    onDeviceVolumeChanged(_arg04, _arg14);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        private static class Proxy implements IBluetoothVolumeControlCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBluetoothVolumeControlCallback.DESCRIPTOR;
            }

            @Override // android.bluetooth.IBluetoothVolumeControlCallback
            public void onVolumeOffsetChanged(BluetoothDevice device, int instanceId, int volumeOffset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothVolumeControlCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(instanceId);
                    _data.writeInt(volumeOffset);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothVolumeControlCallback
            public void onVolumeOffsetAudioLocationChanged(BluetoothDevice device, int instanceId, int audioLocation) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothVolumeControlCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(instanceId);
                    _data.writeInt(audioLocation);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothVolumeControlCallback
            public void onVolumeOffsetAudioDescriptionChanged(BluetoothDevice device, int instanceId, String audioDescription) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothVolumeControlCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(instanceId);
                    _data.writeString(audioDescription);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothVolumeControlCallback
            public void onDeviceVolumeChanged(BluetoothDevice device, int volume) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBluetoothVolumeControlCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(volume);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
