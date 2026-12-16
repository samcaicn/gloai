package android.bluetooth.le;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusChreScanCallback extends IInterface {
    public static final String DESCRIPTOR = "android.bluetooth.le.IOplusChreScanCallback";

    void onBatchScanResults(List<ScanResult> list) throws RemoteException;

    void onScanFailed(int i) throws RemoteException;

    void onScanResult(int i, ScanResult scanResult) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusChreScanCallback {
        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onScanResult(int callbackType, ScanResult result) throws RemoteException {
        }

        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onBatchScanResults(List<ScanResult> results) throws RemoteException {
        }

        @Override // android.bluetooth.le.IOplusChreScanCallback
        public void onScanFailed(int errorCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusChreScanCallback {
        static final int TRANSACTION_onBatchScanResults = 2;
        static final int TRANSACTION_onScanFailed = 3;
        static final int TRANSACTION_onScanResult = 1;

        public Stub() {
            attachInterface(this, IOplusChreScanCallback.DESCRIPTOR);
        }

        public static IOplusChreScanCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusChreScanCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusChreScanCallback)) {
                return (IOplusChreScanCallback) iin;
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
                    return "onScanResult";
                case 2:
                    return "onBatchScanResults";
                case 3:
                    return "onScanFailed";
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
                data.enforceInterface(IOplusChreScanCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusChreScanCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    ScanResult _arg1 = (ScanResult) data.readTypedObject(ScanResult.CREATOR);
                    data.enforceNoDataAvail();
                    onScanResult(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    List<ScanResult> _arg02 = data.createTypedArrayList(ScanResult.CREATOR);
                    data.enforceNoDataAvail();
                    onBatchScanResults(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    onScanFailed(_arg03);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusChreScanCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusChreScanCallback.DESCRIPTOR;
            }

            @Override // android.bluetooth.le.IOplusChreScanCallback
            public void onScanResult(int callbackType, ScanResult result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusChreScanCallback.DESCRIPTOR);
                    _data.writeInt(callbackType);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.le.IOplusChreScanCallback
            public void onBatchScanResults(List<ScanResult> results) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusChreScanCallback.DESCRIPTOR);
                    _data.writeTypedList(results, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.bluetooth.le.IOplusChreScanCallback
            public void onScanFailed(int errorCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusChreScanCallback.DESCRIPTOR);
                    _data.writeInt(errorCode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 2;
        }
    }
}
