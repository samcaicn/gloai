package android.bluetooth;

import android.app.PendingIntent;
import android.bluetooth.le.IPeriodicAdvertisingCallback;
import android.bluetooth.le.IScannerCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.WorkSource;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
public interface IBluetoothScan extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.IBluetoothScan";

    void flushPendingBatchResults(int i, AttributionSource attributionSource) throws RemoteException;

    int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException;

    void registerScanner(IScannerCallback iScannerCallback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException;

    void registerSync(ScanResult scanResult, int i, int i2, IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    void startScan(int i, ScanSettings scanSettings, List<ScanFilter> list, AttributionSource attributionSource) throws RemoteException;

    void startScanForIntent(PendingIntent pendingIntent, ScanSettings scanSettings, List<ScanFilter> list, AttributionSource attributionSource) throws RemoteException;

    void stopScan(int i, AttributionSource attributionSource) throws RemoteException;

    void stopScanForIntent(PendingIntent pendingIntent, AttributionSource attributionSource) throws RemoteException;

    void transferSetInfo(BluetoothDevice bluetoothDevice, int i, int i2, IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    void transferSync(BluetoothDevice bluetoothDevice, int i, int i2, AttributionSource attributionSource) throws RemoteException;

    void unregisterScanner(int i, AttributionSource attributionSource) throws RemoteException;

    void unregisterSync(IPeriodicAdvertisingCallback iPeriodicAdvertisingCallback, AttributionSource attributionSource) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static class Default implements IBluetoothScan {
        @Override // android.bluetooth.IBluetoothScan
        public void registerScanner(IScannerCallback callback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void unregisterScanner(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void startScan(int scannerId, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void startScanForIntent(PendingIntent intent, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void stopScan(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void stopScanForIntent(PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void flushPendingBatchResults(int scannerId, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void registerSync(ScanResult scanResult, int skip, int timeout, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void unregisterSync(IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void transferSync(BluetoothDevice bda, int serviceData, int syncHandle, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public void transferSetInfo(BluetoothDevice bda, int serviceData, int advertisingHandle, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // android.bluetooth.IBluetoothScan
        public int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothScan {
        static final int TRANSACTION_flushPendingBatchResults = 7;
        static final int TRANSACTION_numHwTrackFiltersAvailable = 12;
        static final int TRANSACTION_registerScanner = 1;
        static final int TRANSACTION_registerSync = 8;
        static final int TRANSACTION_startScan = 3;
        static final int TRANSACTION_startScanForIntent = 4;
        static final int TRANSACTION_stopScan = 5;
        static final int TRANSACTION_stopScanForIntent = 6;
        static final int TRANSACTION_transferSetInfo = 11;
        static final int TRANSACTION_transferSync = 10;
        static final int TRANSACTION_unregisterScanner = 2;
        static final int TRANSACTION_unregisterSync = 9;

        public Stub() {
            attachInterface(this, IBluetoothScan.DESCRIPTOR);
        }

        public static IBluetoothScan asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBluetoothScan.DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothScan)) {
                return (IBluetoothScan) iin;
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
                    return "registerScanner";
                case 2:
                    return "unregisterScanner";
                case 3:
                    return "startScan";
                case 4:
                    return "startScanForIntent";
                case 5:
                    return "stopScan";
                case 6:
                    return "stopScanForIntent";
                case 7:
                    return "flushPendingBatchResults";
                case 8:
                    return "registerSync";
                case 9:
                    return "unregisterSync";
                case 10:
                    return "transferSync";
                case 11:
                    return "transferSetInfo";
                case 12:
                    return "numHwTrackFiltersAvailable";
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
                data.enforceInterface(IBluetoothScan.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBluetoothScan.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IScannerCallback _arg0 = IScannerCallback.Stub.asInterface(data.readStrongBinder());
                    WorkSource _arg1 = (WorkSource) data.readTypedObject(WorkSource.CREATOR);
                    AttributionSource _arg2 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerScanner(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    AttributionSource _arg12 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterScanner(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    ScanSettings _arg13 = (ScanSettings) data.readTypedObject(ScanSettings.CREATOR);
                    List<ScanFilter> _arg22 = data.createTypedArrayList(ScanFilter.CREATOR);
                    AttributionSource _arg3 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startScan(_arg03, _arg13, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 4:
                    PendingIntent _arg04 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    ScanSettings _arg14 = (ScanSettings) data.readTypedObject(ScanSettings.CREATOR);
                    List<ScanFilter> _arg23 = data.createTypedArrayList(ScanFilter.CREATOR);
                    AttributionSource _arg32 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    startScanForIntent(_arg04, _arg14, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    AttributionSource _arg15 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopScan(_arg05, _arg15);
                    reply.writeNoException();
                    return true;
                case 6:
                    PendingIntent _arg06 = (PendingIntent) data.readTypedObject(PendingIntent.CREATOR);
                    AttributionSource _arg16 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    stopScanForIntent(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    AttributionSource _arg17 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    flushPendingBatchResults(_arg07, _arg17);
                    reply.writeNoException();
                    return true;
                case 8:
                    ScanResult _arg08 = (ScanResult) data.readTypedObject(ScanResult.CREATOR);
                    int _arg18 = data.readInt();
                    int _arg24 = data.readInt();
                    IPeriodicAdvertisingCallback _arg33 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg4 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerSync(_arg08, _arg18, _arg24, _arg33, _arg4);
                    reply.writeNoException();
                    return true;
                case 9:
                    IPeriodicAdvertisingCallback _arg09 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg19 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterSync(_arg09, _arg19);
                    reply.writeNoException();
                    return true;
                case 10:
                    BluetoothDevice _arg010 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg110 = data.readInt();
                    int _arg25 = data.readInt();
                    AttributionSource _arg34 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    transferSync(_arg010, _arg110, _arg25, _arg34);
                    reply.writeNoException();
                    return true;
                case 11:
                    BluetoothDevice _arg011 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    int _arg111 = data.readInt();
                    int _arg26 = data.readInt();
                    IPeriodicAdvertisingCallback _arg35 = IPeriodicAdvertisingCallback.Stub.asInterface(data.readStrongBinder());
                    AttributionSource _arg42 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    transferSetInfo(_arg011, _arg111, _arg26, _arg35, _arg42);
                    reply.writeNoException();
                    return true;
                case 12:
                    AttributionSource _arg012 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result = numHwTrackFiltersAvailable(_arg012);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_37_039.dex */
        public static class Proxy implements IBluetoothScan {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBluetoothScan.DESCRIPTOR;
            }

            @Override // android.bluetooth.IBluetoothScan
            public void registerScanner(IScannerCallback callback, WorkSource workSource, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(workSource, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void unregisterScanner(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void startScan(int scannerId, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(settings, 0);
                    _data.writeTypedList(filters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void startScanForIntent(PendingIntent intent, ScanSettings settings, List<ScanFilter> filters, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(settings, 0);
                    _data.writeTypedList(filters, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void stopScan(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void stopScanForIntent(PendingIntent intent, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(intent, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void flushPendingBatchResults(int scannerId, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeInt(scannerId);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void registerSync(ScanResult scanResult, int skip, int timeout, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(scanResult, 0);
                    _data.writeInt(skip);
                    _data.writeInt(timeout);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void unregisterSync(IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void transferSync(BluetoothDevice bda, int serviceData, int syncHandle, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(bda, 0);
                    _data.writeInt(serviceData);
                    _data.writeInt(syncHandle);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public void transferSetInfo(BluetoothDevice bda, int serviceData, int advertisingHandle, IPeriodicAdvertisingCallback callback, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(bda, 0);
                    _data.writeInt(serviceData);
                    _data.writeInt(advertisingHandle);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.IBluetoothScan
            public int numHwTrackFiltersAvailable(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothScan.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 11;
        }
    }
}
