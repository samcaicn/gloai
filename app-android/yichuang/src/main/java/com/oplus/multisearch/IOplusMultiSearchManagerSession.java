package com.oplus.multisearch;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.multisearch.IOplusMultiSearchListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusMultiSearchManagerSession extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.multisearch.IOplusMultiSearchManagerSession";

    void registerListener(IOplusMultiSearchListener iOplusMultiSearchListener) throws RemoteException;

    void unregisterListener(IOplusMultiSearchListener iOplusMultiSearchListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOplusMultiSearchManagerSession {
        @Override // com.oplus.multisearch.IOplusMultiSearchManagerSession
        public void registerListener(IOplusMultiSearchListener listener) throws RemoteException {
        }

        @Override // com.oplus.multisearch.IOplusMultiSearchManagerSession
        public void unregisterListener(IOplusMultiSearchListener listener) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOplusMultiSearchManagerSession {
        static final int TRANSACTION_registerListener = 1;
        static final int TRANSACTION_unregisterListener = 2;

        public Stub() {
            attachInterface(this, IOplusMultiSearchManagerSession.DESCRIPTOR);
        }

        public static IOplusMultiSearchManagerSession asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusMultiSearchManagerSession.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusMultiSearchManagerSession)) {
                return (IOplusMultiSearchManagerSession) iin;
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
                    return "registerListener";
                case 2:
                    return "unregisterListener";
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
                data.enforceInterface(IOplusMultiSearchManagerSession.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusMultiSearchManagerSession.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IOplusMultiSearchListener _arg0 = IOplusMultiSearchListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    IOplusMultiSearchListener _arg02 = IOplusMultiSearchListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterListener(_arg02);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IOplusMultiSearchManagerSession {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusMultiSearchManagerSession.DESCRIPTOR;
            }

            @Override // com.oplus.multisearch.IOplusMultiSearchManagerSession
            public void registerListener(IOplusMultiSearchListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiSearchManagerSession.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multisearch.IOplusMultiSearchManagerSession
            public void unregisterListener(IOplusMultiSearchListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiSearchManagerSession.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
