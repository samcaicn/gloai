package android.net.connectivity.android.net.thread;

import android.net.thread.ActiveOperationalDataset;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IActiveOperationalDatasetReceiver extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver";

    void onError(int i, String str) throws RemoteException;

    void onSuccess(ActiveOperationalDataset activeOperationalDataset) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IActiveOperationalDatasetReceiver {
        @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
        public void onSuccess(ActiveOperationalDataset dataset) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
        public void onError(int errorCode, String errorMessage) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IActiveOperationalDatasetReceiver {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onSuccess = 1;

        public Stub() {
            attachInterface(this, IActiveOperationalDatasetReceiver.DESCRIPTOR);
        }

        public static IActiveOperationalDatasetReceiver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IActiveOperationalDatasetReceiver.DESCRIPTOR);
            if (iin != null && (iin instanceof IActiveOperationalDatasetReceiver)) {
                return (IActiveOperationalDatasetReceiver) iin;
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
                    return "onSuccess";
                case 2:
                    return "onError";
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
                data.enforceInterface(IActiveOperationalDatasetReceiver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IActiveOperationalDatasetReceiver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ActiveOperationalDataset _arg0 = (ActiveOperationalDataset) data.readTypedObject(ActiveOperationalDataset.CREATOR);
                    data.enforceNoDataAvail();
                    onSuccess(_arg0);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onError(_arg02, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IActiveOperationalDatasetReceiver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IActiveOperationalDatasetReceiver.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
            public void onSuccess(ActiveOperationalDataset dataset) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IActiveOperationalDatasetReceiver.DESCRIPTOR);
                    _data.writeTypedObject(dataset, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver
            public void onError(int errorCode, String errorMessage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IActiveOperationalDatasetReceiver.DESCRIPTOR);
                    _data.writeInt(errorCode);
                    _data.writeString(errorMessage);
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
