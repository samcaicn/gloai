package android.adservices.topics;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IGetTopicsCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.topics.IGetTopicsCallback";

    void onFailure(int i) throws RemoteException;

    void onResult(GetTopicsResult getTopicsResult) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IGetTopicsCallback {
        @Override // android.adservices.topics.IGetTopicsCallback
        public void onResult(GetTopicsResult responseParcel) throws RemoteException {
        }

        @Override // android.adservices.topics.IGetTopicsCallback
        public void onFailure(int resultCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IGetTopicsCallback {
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IGetTopicsCallback.DESCRIPTOR);
        }

        public static IGetTopicsCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IGetTopicsCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IGetTopicsCallback)) {
                return (IGetTopicsCallback) iin;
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
                data.enforceInterface(IGetTopicsCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IGetTopicsCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetTopicsResult _arg0 = (GetTopicsResult) data.readTypedObject(GetTopicsResult.CREATOR);
                    onResult(_arg0);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    onFailure(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IGetTopicsCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IGetTopicsCallback.DESCRIPTOR;
            }

            @Override // android.adservices.topics.IGetTopicsCallback
            public void onResult(GetTopicsResult responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetTopicsCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.topics.IGetTopicsCallback
            public void onFailure(int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IGetTopicsCallback.DESCRIPTOR);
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
