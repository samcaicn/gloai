package android.adservices.appsetid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IGetAppSetIdCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.appsetid.IGetAppSetIdCallback";

    void onError(int i) throws RemoteException;

    void onResult(GetAppSetIdResult getAppSetIdResult) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IGetAppSetIdCallback {
        @Override // android.adservices.appsetid.IGetAppSetIdCallback
        public void onResult(GetAppSetIdResult responseParcel) throws RemoteException {
        }

        @Override // android.adservices.appsetid.IGetAppSetIdCallback
        public void onError(int resultCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IGetAppSetIdCallback {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IGetAppSetIdCallback.DESCRIPTOR);
        }

        public static IGetAppSetIdCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IGetAppSetIdCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IGetAppSetIdCallback)) {
                return (IGetAppSetIdCallback) iin;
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
                data.enforceInterface(IGetAppSetIdCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetAppSetIdCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAppSetIdResult _arg0 = (GetAppSetIdResult) data.readTypedObject(GetAppSetIdResult.CREATOR);
                    onResult(_arg0);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    onError(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IGetAppSetIdCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGetAppSetIdCallback.DESCRIPTOR;
            }

            @Override // android.adservices.appsetid.IGetAppSetIdCallback
            public void onResult(GetAppSetIdResult responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetAppSetIdCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.appsetid.IGetAppSetIdCallback
            public void onError(int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetAppSetIdCallback.DESCRIPTOR);
                    _data.writeInt(resultCode);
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
