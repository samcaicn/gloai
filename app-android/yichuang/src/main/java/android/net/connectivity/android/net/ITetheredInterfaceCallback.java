package android.net.connectivity.android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface ITetheredInterfaceCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.ITetheredInterfaceCallback";

    void onAvailable(String str) throws RemoteException;

    void onUnavailable() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements ITetheredInterfaceCallback {
        @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
        public void onAvailable(String iface) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
        public void onUnavailable() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements ITetheredInterfaceCallback {
        static final int TRANSACTION_onAvailable = 1;
        static final int TRANSACTION_onUnavailable = 2;

        public Stub() {
            attachInterface(this, ITetheredInterfaceCallback.DESCRIPTOR);
        }

        public static ITetheredInterfaceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITetheredInterfaceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ITetheredInterfaceCallback)) {
                return (ITetheredInterfaceCallback) iin;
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
                    return "onAvailable";
                case 2:
                    return "onUnavailable";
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
                data.enforceInterface(ITetheredInterfaceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITetheredInterfaceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onAvailable(_arg0);
                    return true;
                case 2:
                    onUnavailable();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements ITetheredInterfaceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITetheredInterfaceCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
            public void onAvailable(String iface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITetheredInterfaceCallback.DESCRIPTOR);
                    _data.writeString(iface);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ITetheredInterfaceCallback
            public void onUnavailable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ITetheredInterfaceCallback.DESCRIPTOR);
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
