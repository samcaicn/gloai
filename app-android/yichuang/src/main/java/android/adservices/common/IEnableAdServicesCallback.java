package android.adservices.common;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IEnableAdServicesCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.common.IEnableAdServicesCallback";

    void onFailure(int i) throws RemoteException;

    void onResult(EnableAdServicesResponse enableAdServicesResponse) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IEnableAdServicesCallback {
        @Override // android.adservices.common.IEnableAdServicesCallback
        public void onResult(EnableAdServicesResponse responseParcel) throws RemoteException {
        }

        @Override // android.adservices.common.IEnableAdServicesCallback
        public void onFailure(int statusCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IEnableAdServicesCallback {
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IEnableAdServicesCallback.DESCRIPTOR);
        }

        public static IEnableAdServicesCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IEnableAdServicesCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IEnableAdServicesCallback)) {
                return (IEnableAdServicesCallback) iin;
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
                data.enforceInterface(IEnableAdServicesCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IEnableAdServicesCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    EnableAdServicesResponse _arg0 = (EnableAdServicesResponse) data.readTypedObject(EnableAdServicesResponse.CREATOR);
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
        private static class Proxy implements IEnableAdServicesCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEnableAdServicesCallback.DESCRIPTOR;
            }

            @Override // android.adservices.common.IEnableAdServicesCallback
            public void onResult(EnableAdServicesResponse responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEnableAdServicesCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.common.IEnableAdServicesCallback
            public void onFailure(int statusCode) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEnableAdServicesCallback.DESCRIPTOR);
                    _data.writeInt(statusCode);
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
