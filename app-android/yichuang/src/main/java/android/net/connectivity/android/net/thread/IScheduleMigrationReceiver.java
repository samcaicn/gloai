package android.net.connectivity.android.net.thread;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IScheduleMigrationReceiver extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IScheduleMigrationReceiver";

    void onError(int i, String str) throws RemoteException;

    void onMigrated() throws RemoteException;

    void onScheduled(long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IScheduleMigrationReceiver {
        @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
        public void onScheduled(long delayTimerMillis) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
        public void onMigrated() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
        public void onError(int errorCode, String errorMessage) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IScheduleMigrationReceiver {
        static final int TRANSACTION_onError = 3;
        static final int TRANSACTION_onMigrated = 2;
        static final int TRANSACTION_onScheduled = 1;

        public Stub() {
            attachInterface(this, IScheduleMigrationReceiver.DESCRIPTOR);
        }

        public static IScheduleMigrationReceiver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IScheduleMigrationReceiver.DESCRIPTOR);
            if (iin != null && (iin instanceof IScheduleMigrationReceiver)) {
                return (IScheduleMigrationReceiver) iin;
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
                    return "onScheduled";
                case 2:
                    return "onMigrated";
                case 3:
                    return "onError";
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
                data.enforceInterface(IScheduleMigrationReceiver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IScheduleMigrationReceiver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    long _arg0 = data.readLong();
                    data.enforceNoDataAvail();
                    onScheduled(_arg0);
                    return true;
                case 2:
                    onMigrated();
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onError(_arg02, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IScheduleMigrationReceiver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IScheduleMigrationReceiver.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
            public void onScheduled(long delayTimerMillis) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScheduleMigrationReceiver.DESCRIPTOR);
                    _data.writeLong(delayTimerMillis);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
            public void onMigrated() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScheduleMigrationReceiver.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IScheduleMigrationReceiver
            public void onError(int errorCode, String errorMessage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScheduleMigrationReceiver.DESCRIPTOR);
                    _data.writeInt(errorCode);
                    _data.writeString(errorMessage);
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
