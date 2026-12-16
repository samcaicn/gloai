package android.adservices.extdata;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IGetAdServicesExtDataCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.extdata.IGetAdServicesExtDataCallback";

    void onError(String str) throws RemoteException;

    void onResult(GetAdServicesExtDataResult getAdServicesExtDataResult) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IGetAdServicesExtDataCallback {
        @Override // android.adservices.extdata.IGetAdServicesExtDataCallback
        public void onResult(GetAdServicesExtDataResult responseParcel) throws RemoteException {
        }

        @Override // android.adservices.extdata.IGetAdServicesExtDataCallback
        public void onError(String errorMessage) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IGetAdServicesExtDataCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IGetAdServicesExtDataCallback.DESCRIPTOR);
        }

        public static IGetAdServicesExtDataCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IGetAdServicesExtDataCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IGetAdServicesExtDataCallback)) {
                return (IGetAdServicesExtDataCallback) iin;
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
                    return "onResult";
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
                data.enforceInterface(IGetAdServicesExtDataCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetAdServicesExtDataCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAdServicesExtDataResult _arg0 = (GetAdServicesExtDataResult) data.readTypedObject(GetAdServicesExtDataResult.CREATOR);
                    onResult(_arg0);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    onError(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IGetAdServicesExtDataCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGetAdServicesExtDataCallback.DESCRIPTOR;
            }

            @Override // android.adservices.extdata.IGetAdServicesExtDataCallback
            public void onResult(GetAdServicesExtDataResult responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetAdServicesExtDataCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.extdata.IGetAdServicesExtDataCallback
            public void onError(String errorMessage) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetAdServicesExtDataCallback.DESCRIPTOR);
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
