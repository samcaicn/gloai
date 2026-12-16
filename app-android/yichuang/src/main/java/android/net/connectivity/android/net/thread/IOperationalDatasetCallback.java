package android.net.connectivity.android.net.thread;

import android.net.thread.ActiveOperationalDataset;
import android.net.thread.PendingOperationalDataset;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IOperationalDatasetCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IOperationalDatasetCallback";

    void onActiveOperationalDatasetChanged(ActiveOperationalDataset activeOperationalDataset) throws RemoteException;

    void onPendingOperationalDatasetChanged(PendingOperationalDataset pendingOperationalDataset) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IOperationalDatasetCallback {
        @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
        public void onActiveOperationalDatasetChanged(ActiveOperationalDataset activeOpDataset) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
        public void onPendingOperationalDatasetChanged(PendingOperationalDataset pendingOpDataset) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IOperationalDatasetCallback {
        static final int TRANSACTION_onActiveOperationalDatasetChanged = 1;
        static final int TRANSACTION_onPendingOperationalDatasetChanged = 2;

        public Stub() {
            attachInterface(this, IOperationalDatasetCallback.DESCRIPTOR);
        }

        public static IOperationalDatasetCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOperationalDatasetCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IOperationalDatasetCallback)) {
                return (IOperationalDatasetCallback) iin;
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
                    return "onActiveOperationalDatasetChanged";
                case 2:
                    return "onPendingOperationalDatasetChanged";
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
                data.enforceInterface(IOperationalDatasetCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOperationalDatasetCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ActiveOperationalDataset _arg0 = (ActiveOperationalDataset) data.readTypedObject(ActiveOperationalDataset.CREATOR);
                    data.enforceNoDataAvail();
                    onActiveOperationalDatasetChanged(_arg0);
                    return true;
                case 2:
                    PendingOperationalDataset _arg02 = (PendingOperationalDataset) data.readTypedObject(PendingOperationalDataset.CREATOR);
                    data.enforceNoDataAvail();
                    onPendingOperationalDatasetChanged(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IOperationalDatasetCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOperationalDatasetCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
            public void onActiveOperationalDatasetChanged(ActiveOperationalDataset activeOpDataset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOperationalDatasetCallback.DESCRIPTOR);
                    _data.writeTypedObject(activeOpDataset, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IOperationalDatasetCallback
            public void onPendingOperationalDatasetChanged(PendingOperationalDataset pendingOpDataset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOperationalDatasetCallback.DESCRIPTOR);
                    _data.writeTypedObject(pendingOpDataset, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
