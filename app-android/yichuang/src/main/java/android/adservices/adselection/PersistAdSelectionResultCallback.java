package android.adservices.adselection;

import android.adservices.common.FledgeErrorResponse;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface PersistAdSelectionResultCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.adselection.PersistAdSelectionResultCallback";

    void onFailure(FledgeErrorResponse fledgeErrorResponse) throws RemoteException;

    void onSuccess(PersistAdSelectionResultResponse persistAdSelectionResultResponse) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements PersistAdSelectionResultCallback {
        @Override // android.adservices.adselection.PersistAdSelectionResultCallback
        public void onSuccess(PersistAdSelectionResultResponse outcomeParcel) throws RemoteException {
        }

        @Override // android.adservices.adselection.PersistAdSelectionResultCallback
        public void onFailure(FledgeErrorResponse responseParcel) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements PersistAdSelectionResultCallback {
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onSuccess = 1;

        public Stub() {
            attachInterface(this, PersistAdSelectionResultCallback.DESCRIPTOR);
        }

        public static PersistAdSelectionResultCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(PersistAdSelectionResultCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof PersistAdSelectionResultCallback)) {
                return (PersistAdSelectionResultCallback) iin;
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
                    return "onFailure";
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
                data.enforceInterface(PersistAdSelectionResultCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(PersistAdSelectionResultCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    PersistAdSelectionResultResponse _arg0 = (PersistAdSelectionResultResponse) data.readTypedObject(PersistAdSelectionResultResponse.CREATOR);
                    onSuccess(_arg0);
                    return true;
                case 2:
                    FledgeErrorResponse _arg02 = (FledgeErrorResponse) data.readTypedObject(FledgeErrorResponse.CREATOR);
                    onFailure(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements PersistAdSelectionResultCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return PersistAdSelectionResultCallback.DESCRIPTOR;
            }

            @Override // android.adservices.adselection.PersistAdSelectionResultCallback
            public void onSuccess(PersistAdSelectionResultResponse outcomeParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(PersistAdSelectionResultCallback.DESCRIPTOR);
                    _data.writeTypedObject(outcomeParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.PersistAdSelectionResultCallback
            public void onFailure(FledgeErrorResponse responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(PersistAdSelectionResultCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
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
