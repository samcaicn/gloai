package com.oplus.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusHansUidFrozenListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.app.IOplusHansUidFrozenListener";

    void onUidFrozenChanged(int i, boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusHansUidFrozenListener {
        @Override // com.oplus.app.IOplusHansUidFrozenListener
        public void onUidFrozenChanged(int uid, boolean frozen) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusHansUidFrozenListener {
        static final int TRANSACTION_onUidFrozenChanged = 1;

        public Stub() {
            attachInterface(this, IOplusHansUidFrozenListener.DESCRIPTOR);
        }

        public static IOplusHansUidFrozenListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusHansUidFrozenListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusHansUidFrozenListener)) {
                return (IOplusHansUidFrozenListener) iin;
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
                    return "onUidFrozenChanged";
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
                data.enforceInterface(IOplusHansUidFrozenListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusHansUidFrozenListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onUidFrozenChanged(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusHansUidFrozenListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusHansUidFrozenListener.DESCRIPTOR;
            }

            @Override // com.oplus.app.IOplusHansUidFrozenListener
            public void onUidFrozenChanged(int uid, boolean frozen) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusHansUidFrozenListener.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeBoolean(frozen);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
