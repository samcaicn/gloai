package com.oplus.osense.task;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IBgRunningCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.osense.task.IBgRunningCallback";

    void cancelRunningTaskInfo(int i, int i2) throws RemoteException;

    void requestRunningTaskInfo(int i, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IBgRunningCallback {
        @Override // com.oplus.osense.task.IBgRunningCallback
        public void requestRunningTaskInfo(int requestId, int resultCode) throws RemoteException {
        }

        @Override // com.oplus.osense.task.IBgRunningCallback
        public void cancelRunningTaskInfo(int requestId, int resultCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IBgRunningCallback {
        static final int TRANSACTION_cancelRunningTaskInfo = 2;
        static final int TRANSACTION_requestRunningTaskInfo = 1;

        public Stub() {
            attachInterface(this, IBgRunningCallback.DESCRIPTOR);
        }

        public static IBgRunningCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBgRunningCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IBgRunningCallback)) {
                return (IBgRunningCallback) iin;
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
                    return "requestRunningTaskInfo";
                case 2:
                    return "cancelRunningTaskInfo";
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
                data.enforceInterface(IBgRunningCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBgRunningCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    requestRunningTaskInfo(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    cancelRunningTaskInfo(_arg02, _arg12);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IBgRunningCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBgRunningCallback.DESCRIPTOR;
            }

            @Override // com.oplus.osense.task.IBgRunningCallback
            public void requestRunningTaskInfo(int requestId, int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBgRunningCallback.DESCRIPTOR);
                    _data.writeInt(requestId);
                    _data.writeInt(resultCode);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.task.IBgRunningCallback
            public void cancelRunningTaskInfo(int requestId, int resultCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IBgRunningCallback.DESCRIPTOR);
                    _data.writeInt(requestId);
                    _data.writeInt(resultCode);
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
