package com.oplus.osense.task;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IFreezeDelayCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.osense.task.IFreezeDelayCallback";

    void cancelInfo(int i, int i2) throws RemoteException;

    void delayInfo(int i, long j, int i2) throws RemoteException;

    void pendingFreeze(int i, long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IFreezeDelayCallback {
        @Override // com.oplus.osense.task.IFreezeDelayCallback
        public void delayInfo(int requestId, long delayTime, int resultCode) throws RemoteException {
        }

        @Override // com.oplus.osense.task.IFreezeDelayCallback
        public void cancelInfo(int requestId, int resultCode) throws RemoteException {
        }

        @Override // com.oplus.osense.task.IFreezeDelayCallback
        public void pendingFreeze(int requestId, long timeout) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IFreezeDelayCallback {
        static final int TRANSACTION_cancelInfo = 2;
        static final int TRANSACTION_delayInfo = 1;
        static final int TRANSACTION_pendingFreeze = 3;

        public Stub() {
            attachInterface(this, IFreezeDelayCallback.DESCRIPTOR);
        }

        public static IFreezeDelayCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IFreezeDelayCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IFreezeDelayCallback)) {
                return (IFreezeDelayCallback) iin;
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
                    return "delayInfo";
                case 2:
                    return "cancelInfo";
                case 3:
                    return "pendingFreeze";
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
                data.enforceInterface(IFreezeDelayCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IFreezeDelayCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    long _arg1 = data.readLong();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    delayInfo(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelInfo(_arg02, _arg12);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    long _arg13 = data.readLong();
                    data.enforceNoDataAvail();
                    pendingFreeze(_arg03, _arg13);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IFreezeDelayCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IFreezeDelayCallback.DESCRIPTOR;
            }

            @Override // com.oplus.osense.task.IFreezeDelayCallback
            public void delayInfo(int requestId, long delayTime, int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFreezeDelayCallback.DESCRIPTOR);
                    _data.writeInt(requestId);
                    _data.writeLong(delayTime);
                    _data.writeInt(resultCode);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.task.IFreezeDelayCallback
            public void cancelInfo(int requestId, int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFreezeDelayCallback.DESCRIPTOR);
                    _data.writeInt(requestId);
                    _data.writeInt(resultCode);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.task.IFreezeDelayCallback
            public void pendingFreeze(int requestId, long timeout) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFreezeDelayCallback.DESCRIPTOR);
                    _data.writeInt(requestId);
                    _data.writeLong(timeout);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 2;
        }
    }
}
