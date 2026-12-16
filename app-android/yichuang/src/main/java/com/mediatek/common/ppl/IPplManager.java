package com.mediatek.common.ppl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IPplManager extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.ppl.IPplManager";

    void lock() throws RemoteException;

    int needLock() throws RemoteException;

    void resetPassword() throws RemoteException;

    boolean unlock(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IPplManager {
        @Override // com.mediatek.common.ppl.IPplManager
        public void resetPassword() throws RemoteException {
        }

        @Override // com.mediatek.common.ppl.IPplManager
        public int needLock() throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.common.ppl.IPplManager
        public void lock() throws RemoteException {
        }

        @Override // com.mediatek.common.ppl.IPplManager
        public boolean unlock(String password) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IPplManager {
        static final int TRANSACTION_lock = 3;
        static final int TRANSACTION_needLock = 2;
        static final int TRANSACTION_resetPassword = 1;
        static final int TRANSACTION_unlock = 4;

        public Stub() {
            attachInterface(this, IPplManager.DESCRIPTOR);
        }

        public static IPplManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPplManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IPplManager)) {
                return (IPplManager) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IPplManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPplManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    resetPassword();
                    reply.writeNoException();
                    return true;
                case 2:
                    int _result = needLock();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 3:
                    lock();
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result2 = unlock(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IPplManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPplManager.DESCRIPTOR;
            }

            @Override // com.mediatek.common.ppl.IPplManager
            public void resetPassword() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPplManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.ppl.IPplManager
            public int needLock() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPplManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.ppl.IPplManager
            public void lock() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPplManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.ppl.IPplManager
            public boolean unlock(String password) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IPplManager.DESCRIPTOR);
                    _data.writeString(password);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
