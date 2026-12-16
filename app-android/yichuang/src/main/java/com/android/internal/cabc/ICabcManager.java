package com.android.internal.cabc;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ICabcManager extends IInterface {
    public static final String DESCRIPTOR = "com.android.internal.cabc.ICabcManager";

    void closeCabc() throws RemoteException;

    void closeCabcForever(boolean z) throws RemoteException;

    int getMode() throws RemoteException;

    void openCabc() throws RemoteException;

    void setMode(int i) throws RemoteException;

    void setRmMode() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ICabcManager {
        @Override // com.android.internal.cabc.ICabcManager
        public void setMode(int mode) throws RemoteException {
        }

        @Override // com.android.internal.cabc.ICabcManager
        public int getMode() throws RemoteException {
            return 0;
        }

        @Override // com.android.internal.cabc.ICabcManager
        public void closeCabc() throws RemoteException {
        }

        @Override // com.android.internal.cabc.ICabcManager
        public void openCabc() throws RemoteException {
        }

        @Override // com.android.internal.cabc.ICabcManager
        public void closeCabcForever(boolean enable) throws RemoteException {
        }

        @Override // com.android.internal.cabc.ICabcManager
        public void setRmMode() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ICabcManager {
        static final int TRANSACTION_closeCabc = 3;
        static final int TRANSACTION_closeCabcForever = 5;
        static final int TRANSACTION_getMode = 2;
        static final int TRANSACTION_openCabc = 4;
        static final int TRANSACTION_setMode = 1;
        static final int TRANSACTION_setRmMode = 6;

        public Stub() {
            attachInterface(this, ICabcManager.DESCRIPTOR);
        }

        public static ICabcManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ICabcManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ICabcManager)) {
                return (ICabcManager) iin;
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
                    return "setMode";
                case 2:
                    return "getMode";
                case 3:
                    return "closeCabc";
                case 4:
                    return "openCabc";
                case 5:
                    return "closeCabcForever";
                case 6:
                    return "setRmMode";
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
                data.enforceInterface(ICabcManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ICabcManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    setMode(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _result = getMode();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    closeCabc();
                    reply.writeNoException();
                    return true;
                case 4:
                    openCabc();
                    reply.writeNoException();
                    return true;
                case 5:
                    boolean _arg02 = data.readBoolean();
                    data.enforceNoDataAvail();
                    closeCabcForever(_arg02);
                    reply.writeNoException();
                    return true;
                case 6:
                    setRmMode();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ICabcManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ICabcManager.DESCRIPTOR;
            }

            @Override // com.android.internal.cabc.ICabcManager
            public void setMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.internal.cabc.ICabcManager
            public int getMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.internal.cabc.ICabcManager
            public void closeCabc() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.internal.cabc.ICabcManager
            public void openCabc() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.internal.cabc.ICabcManager
            public void closeCabcForever(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.android.internal.cabc.ICabcManager
            public void setRmMode() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ICabcManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 5;
        }
    }
}
