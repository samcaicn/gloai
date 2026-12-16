package android.app.backup;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusBmsCallbackController extends IInterface {
    public static final String DESCRIPTOR = "android.app.backup.IOplusBmsCallbackController";

    void onBackupPackage(String str) throws RemoteException;

    void onBackupUpdate(String str, long j, long j2) throws RemoteException;

    void onEndBackup() throws RemoteException;

    void onEndRestore() throws RemoteException;

    void onError(String str, int i, String str2) throws RemoteException;

    void onLaunchIntercept(String str) throws RemoteException;

    void onRestorePackage(String str) throws RemoteException;

    void onRestoreUpdate(String str, long j) throws RemoteException;

    void onStartBackup() throws RemoteException;

    void onStartRestore() throws RemoteException;

    void onSucceed(String str) throws RemoteException;

    void onTimeout() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusBmsCallbackController {
        @Override // android.app.backup.IOplusBmsCallbackController
        public void onStartBackup() throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onBackupPackage(String var1) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onBackupUpdate(String var1, long var2, long var3) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onEndBackup() throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onStartRestore() throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onRestorePackage(String var1) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onRestoreUpdate(String var1, long var2) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onEndRestore() throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onTimeout() throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onSucceed(String packageName) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onError(String var1, int var2, String var3) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBmsCallbackController
        public void onLaunchIntercept(String packageName) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusBmsCallbackController {
        static final int TRANSACTION_onBackupPackage = 2;
        static final int TRANSACTION_onBackupUpdate = 3;
        static final int TRANSACTION_onEndBackup = 4;
        static final int TRANSACTION_onEndRestore = 8;
        static final int TRANSACTION_onError = 11;
        static final int TRANSACTION_onLaunchIntercept = 12;
        static final int TRANSACTION_onRestorePackage = 6;
        static final int TRANSACTION_onRestoreUpdate = 7;
        static final int TRANSACTION_onStartBackup = 1;
        static final int TRANSACTION_onStartRestore = 5;
        static final int TRANSACTION_onSucceed = 10;
        static final int TRANSACTION_onTimeout = 9;

        public Stub() {
            attachInterface(this, IOplusBmsCallbackController.DESCRIPTOR);
        }

        public static IOplusBmsCallbackController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusBmsCallbackController.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusBmsCallbackController)) {
                return (IOplusBmsCallbackController) iin;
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
                    return "onStartBackup";
                case 2:
                    return "onBackupPackage";
                case 3:
                    return "onBackupUpdate";
                case 4:
                    return "onEndBackup";
                case 5:
                    return "onStartRestore";
                case 6:
                    return "onRestorePackage";
                case 7:
                    return "onRestoreUpdate";
                case 8:
                    return "onEndRestore";
                case 9:
                    return "onTimeout";
                case 10:
                    return "onSucceed";
                case 11:
                    return "onError";
                case 12:
                    return "onLaunchIntercept";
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
                data.enforceInterface(IOplusBmsCallbackController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusBmsCallbackController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onStartBackup();
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onBackupPackage(_arg0);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    long _arg1 = data.readLong();
                    long _arg2 = data.readLong();
                    data.enforceNoDataAvail();
                    onBackupUpdate(_arg02, _arg1, _arg2);
                    return true;
                case 4:
                    onEndBackup();
                    return true;
                case 5:
                    onStartRestore();
                    return true;
                case 6:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    onRestorePackage(_arg03);
                    return true;
                case 7:
                    String _arg04 = data.readString();
                    long _arg12 = data.readLong();
                    data.enforceNoDataAvail();
                    onRestoreUpdate(_arg04, _arg12);
                    return true;
                case 8:
                    onEndRestore();
                    return true;
                case 9:
                    onTimeout();
                    return true;
                case 10:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    onSucceed(_arg05);
                    return true;
                case 11:
                    String _arg06 = data.readString();
                    int _arg13 = data.readInt();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    onError(_arg06, _arg13, _arg22);
                    return true;
                case 12:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    onLaunchIntercept(_arg07);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusBmsCallbackController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusBmsCallbackController.DESCRIPTOR;
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onStartBackup() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onBackupPackage(String var1) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(var1);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onBackupUpdate(String var1, long var2, long var3) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(var1);
                    _data.writeLong(var2);
                    _data.writeLong(var3);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onEndBackup() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onStartRestore() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onRestorePackage(String var1) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(var1);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onRestoreUpdate(String var1, long var2) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(var1);
                    _data.writeLong(var2);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onEndRestore() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onTimeout() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onSucceed(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onError(String var1, int var2, String var3) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(var1);
                    _data.writeInt(var2);
                    _data.writeString(var3);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBmsCallbackController
            public void onLaunchIntercept(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBmsCallbackController.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 11;
        }
    }
}
