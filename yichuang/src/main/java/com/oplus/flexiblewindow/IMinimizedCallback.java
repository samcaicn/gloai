package com.oplus.flexiblewindow;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IMinimizedCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flexiblewindow.IMinimizedCallback";

    void hasShowMask(Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IMinimizedCallback {
        @Override // com.oplus.flexiblewindow.IMinimizedCallback
        public void hasShowMask(Bundle bundle) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IMinimizedCallback {
        static final int TRANSACTION_hasShowMask = 2;

        public Stub() {
            attachInterface(this, IMinimizedCallback.DESCRIPTOR);
        }

        public static IMinimizedCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMinimizedCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IMinimizedCallback)) {
                return (IMinimizedCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "hasShowMask";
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
                data.enforceInterface(IMinimizedCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMinimizedCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    Bundle _arg0 = new Bundle();
                    data.enforceNoDataAvail();
                    hasShowMask(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg0, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IMinimizedCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMinimizedCallback.DESCRIPTOR;
            }

            @Override // com.oplus.flexiblewindow.IMinimizedCallback
            public void hasShowMask(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMinimizedCallback.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        bundle.readFromParcel(_reply);
                    }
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
