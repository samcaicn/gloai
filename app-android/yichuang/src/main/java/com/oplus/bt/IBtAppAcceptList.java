package com.oplus.bt;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IBtAppAcceptList extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.bt.IBtAppAcceptList";

    void updateAppList() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IBtAppAcceptList {
        @Override // com.oplus.bt.IBtAppAcceptList
        public void updateAppList() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IBtAppAcceptList {
        static final int TRANSACTION_updateAppList = 1;

        public Stub() {
            attachInterface(this, IBtAppAcceptList.DESCRIPTOR);
        }

        public static IBtAppAcceptList asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBtAppAcceptList.DESCRIPTOR);
            if (iin != null && (iin instanceof IBtAppAcceptList)) {
                return (IBtAppAcceptList) iin;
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
                    return "updateAppList";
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
                data.enforceInterface(IBtAppAcceptList.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBtAppAcceptList.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    updateAppList();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IBtAppAcceptList {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBtAppAcceptList.DESCRIPTOR;
            }

            @Override // com.oplus.bt.IBtAppAcceptList
            public void updateAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBtAppAcceptList.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
