package android.net.connectivity.android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface ISocketKeepaliveCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.ISocketKeepaliveCallback";

    void onDataReceived() throws RemoteException;

    void onError(int i) throws RemoteException;

    void onPaused() throws RemoteException;

    void onResumed() throws RemoteException;

    void onStarted() throws RemoteException;

    void onStopped() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements ISocketKeepaliveCallback {
        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onStarted() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onStopped() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onError(int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onDataReceived() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onPaused() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
        public void onResumed() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements ISocketKeepaliveCallback {
        static final int TRANSACTION_onDataReceived = 4;
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onPaused = 5;
        static final int TRANSACTION_onResumed = 6;
        static final int TRANSACTION_onStarted = 1;
        static final int TRANSACTION_onStopped = 2;

        public Stub() {
            attachInterface(this, ISocketKeepaliveCallback.DESCRIPTOR);
        }

        public static ISocketKeepaliveCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISocketKeepaliveCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISocketKeepaliveCallback)) {
                return (ISocketKeepaliveCallback) iin;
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
                    return "onStarted";
                case 2:
                    return "onStopped";
                case 3:
                    return "onError";
                case 4:
                    return "onDataReceived";
                case 5:
                    return "onPaused";
                case 6:
                    return "onResumed";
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
                data.enforceInterface(ISocketKeepaliveCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISocketKeepaliveCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onStarted();
                    return true;
                case 2:
                    onStopped();
                    return true;
                case 3:
                    int _arg0 = data.readInt();
                    onError(_arg0);
                    return true;
                case 4:
                    onDataReceived();
                    return true;
                case 5:
                    onPaused();
                    return true;
                case 6:
                    onResumed();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements ISocketKeepaliveCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISocketKeepaliveCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onStarted() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onStopped() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onError(int error) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    _data.writeInt(error);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onDataReceived() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onPaused() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ISocketKeepaliveCallback
            public void onResumed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISocketKeepaliveCallback.DESCRIPTOR);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 5;
        }
    }
}
