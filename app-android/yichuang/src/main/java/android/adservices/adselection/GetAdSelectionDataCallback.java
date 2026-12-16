package android.adservices.adselection;

import android.adservices.common.FledgeErrorResponse;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface GetAdSelectionDataCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.adselection.GetAdSelectionDataCallback";

    void onFailure(FledgeErrorResponse fledgeErrorResponse) throws RemoteException;

    void onSuccess(GetAdSelectionDataResponse getAdSelectionDataResponse) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements GetAdSelectionDataCallback {
        @Override // android.adservices.adselection.GetAdSelectionDataCallback
        public void onSuccess(GetAdSelectionDataResponse outcomeParcel) throws RemoteException {
        }

        @Override // android.adservices.adselection.GetAdSelectionDataCallback
        public void onFailure(FledgeErrorResponse responseParcel) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements GetAdSelectionDataCallback {
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onSuccess = 1;

        public Stub() {
            attachInterface(this, GetAdSelectionDataCallback.DESCRIPTOR);
        }

        public static GetAdSelectionDataCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(GetAdSelectionDataCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof GetAdSelectionDataCallback)) {
                return (GetAdSelectionDataCallback) iin;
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
                data.enforceInterface(GetAdSelectionDataCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(GetAdSelectionDataCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAdSelectionDataResponse _arg0 = (GetAdSelectionDataResponse) data.readTypedObject(GetAdSelectionDataResponse.CREATOR);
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
        private static class Proxy implements GetAdSelectionDataCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return GetAdSelectionDataCallback.DESCRIPTOR;
            }

            @Override // android.adservices.adselection.GetAdSelectionDataCallback
            public void onSuccess(GetAdSelectionDataResponse outcomeParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(GetAdSelectionDataCallback.DESCRIPTOR);
                    _data.writeTypedObject(outcomeParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.adselection.GetAdSelectionDataCallback
            public void onFailure(FledgeErrorResponse responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(GetAdSelectionDataCallback.DESCRIPTOR);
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
