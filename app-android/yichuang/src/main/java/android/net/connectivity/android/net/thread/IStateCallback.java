package android.net.connectivity.android.net.thread;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IStateCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IStateCallback";

    void onDeviceRoleChanged(int i) throws RemoteException;

    void onPartitionIdChanged(long j) throws RemoteException;

    void onThreadEnableStateChanged(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IStateCallback {
        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onDeviceRoleChanged(int deviceRole) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onPartitionIdChanged(long partitionId) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IStateCallback
        public void onThreadEnableStateChanged(int enabledState) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IStateCallback {
        static final int TRANSACTION_onDeviceRoleChanged = 1;
        static final int TRANSACTION_onPartitionIdChanged = 2;
        static final int TRANSACTION_onThreadEnableStateChanged = 3;

        public Stub() {
            attachInterface(this, IStateCallback.DESCRIPTOR);
        }

        public static IStateCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IStateCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IStateCallback)) {
                return (IStateCallback) iin;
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
                    return "onDeviceRoleChanged";
                case 2:
                    return "onPartitionIdChanged";
                case 3:
                    return "onThreadEnableStateChanged";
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
                data.enforceInterface(IStateCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IStateCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onDeviceRoleChanged(_arg0);
                    return true;
                case 2:
                    long _arg02 = data.readLong();
                    data.enforceNoDataAvail();
                    onPartitionIdChanged(_arg02);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    onThreadEnableStateChanged(_arg03);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IStateCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IStateCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IStateCallback
            public void onDeviceRoleChanged(int deviceRole) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IStateCallback.DESCRIPTOR);
                    _data.writeInt(deviceRole);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IStateCallback
            public void onPartitionIdChanged(long partitionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IStateCallback.DESCRIPTOR);
                    _data.writeLong(partitionId);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IStateCallback
            public void onThreadEnableStateChanged(int enabledState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IStateCallback.DESCRIPTOR);
                    _data.writeInt(enabledState);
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
