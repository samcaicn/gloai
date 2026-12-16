package android.net.connectivity.android.net;

import android.net.NetworkRequest;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface INetworkOfferCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.INetworkOfferCallback";

    void onNetworkNeeded(NetworkRequest networkRequest) throws RemoteException;

    void onNetworkUnneeded(NetworkRequest networkRequest) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements INetworkOfferCallback {
        @Override // android.net.connectivity.android.net.INetworkOfferCallback
        public void onNetworkNeeded(NetworkRequest networkRequest) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.INetworkOfferCallback
        public void onNetworkUnneeded(NetworkRequest networkRequest) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements INetworkOfferCallback {
        static final int TRANSACTION_onNetworkNeeded = 1;
        static final int TRANSACTION_onNetworkUnneeded = 2;

        public Stub() {
            attachInterface(this, INetworkOfferCallback.DESCRIPTOR);
        }

        public static INetworkOfferCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkOfferCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkOfferCallback)) {
                return (INetworkOfferCallback) iin;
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
                    return "onNetworkNeeded";
                case 2:
                    return "onNetworkUnneeded";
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
                data.enforceInterface(INetworkOfferCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkOfferCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    NetworkRequest _arg0 = (NetworkRequest) data.readTypedObject(NetworkRequest.CREATOR);
                    onNetworkNeeded(_arg0);
                    return true;
                case 2:
                    NetworkRequest _arg02 = (NetworkRequest) data.readTypedObject(NetworkRequest.CREATOR);
                    onNetworkUnneeded(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements INetworkOfferCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkOfferCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.INetworkOfferCallback
            public void onNetworkNeeded(NetworkRequest networkRequest) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkOfferCallback.DESCRIPTOR);
                    _data.writeTypedObject(networkRequest, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.INetworkOfferCallback
            public void onNetworkUnneeded(NetworkRequest networkRequest) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkOfferCallback.DESCRIPTOR);
                    _data.writeTypedObject(networkRequest, 0);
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
