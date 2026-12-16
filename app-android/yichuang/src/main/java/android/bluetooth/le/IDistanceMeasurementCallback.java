package android.bluetooth.le;

import android.bluetooth.BluetoothDevice;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IDistanceMeasurementCallback extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.le.IDistanceMeasurementCallback";

    void onResult(BluetoothDevice bluetoothDevice, DistanceMeasurementResult distanceMeasurementResult) throws RemoteException;

    void onStartFail(BluetoothDevice bluetoothDevice, int i) throws RemoteException;

    void onStarted(BluetoothDevice bluetoothDevice) throws RemoteException;

    void onStopped(BluetoothDevice bluetoothDevice, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IDistanceMeasurementCallback {
        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStarted(BluetoothDevice device) throws RemoteException {
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStartFail(BluetoothDevice device, int reason) throws RemoteException {
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onStopped(BluetoothDevice device, int reason) throws RemoteException {
        }

        @Override // android.bluetooth.le.IDistanceMeasurementCallback
        public void onResult(BluetoothDevice device, DistanceMeasurementResult result) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IDistanceMeasurementCallback {
        static final int TRANSACTION_onResult = 4;
        static final int TRANSACTION_onStartFail = 2;
        static final int TRANSACTION_onStarted = 1;
        static final int TRANSACTION_onStopped = 3;

        public Stub() {
            attachInterface(this, IDistanceMeasurementCallback.DESCRIPTOR);
        }

        public static IDistanceMeasurementCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IDistanceMeasurementCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IDistanceMeasurementCallback)) {
                return (IDistanceMeasurementCallback) iin;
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
                    return "onStarted";
                case 2:
                    return "onStartFail";
                case 3:
                    return "onStopped";
                case 4:
                    return "onResult";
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
                data.enforceInterface(IDistanceMeasurementCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IDistanceMeasurementCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    BluetoothDevice _arg0 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    data.enforceNoDataAvail();
                    onStarted(_arg0);
                    return true;
                case 2:
                    BluetoothDevice _arg02 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onStartFail(_arg02, _arg1);
                    return true;
                case 3:
                    BluetoothDevice _arg03 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopped(_arg03, _arg12);
                    return true;
                case 4:
                    BluetoothDevice _arg04 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    DistanceMeasurementResult _arg13 = (DistanceMeasurementResult) data.readTypedObject(DistanceMeasurementResult.CREATOR);
                    data.enforceNoDataAvail();
                    onResult(_arg04, _arg13);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IDistanceMeasurementCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IDistanceMeasurementCallback.DESCRIPTOR;
            }

            @Override // android.bluetooth.le.IDistanceMeasurementCallback
            public void onStarted(BluetoothDevice device) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDistanceMeasurementCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.le.IDistanceMeasurementCallback
            public void onStartFail(BluetoothDevice device, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDistanceMeasurementCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(reason);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.le.IDistanceMeasurementCallback
            public void onStopped(BluetoothDevice device, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDistanceMeasurementCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeInt(reason);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.le.IDistanceMeasurementCallback
            public void onResult(BluetoothDevice device, DistanceMeasurementResult result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IDistanceMeasurementCallback.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(result, 0);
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
