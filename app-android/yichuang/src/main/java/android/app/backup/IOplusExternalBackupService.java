package android.app.backup;

import android.app.backup.IBackupManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusExternalBackupService extends IInterface {
    public static final String DESCRIPTOR = "android.app.backup.IOplusExternalBackupService";

    void backupExternalFile(String str, ParcelFileDescriptor parcelFileDescriptor, int i, IBackupManager iBackupManager) throws RemoteException;

    void preflightExternalFile(String str, int i, IBackupManager iBackupManager) throws RemoteException;

    void restoreExternalFile(String str, ParcelFileDescriptor parcelFileDescriptor, long j, int i, String str2, long j2, long j3, int i2, IBackupManager iBackupManager) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusExternalBackupService {
        @Override // android.app.backup.IOplusExternalBackupService
        public void backupExternalFile(String packageName, ParcelFileDescriptor data, int token, IBackupManager callbackBinder) throws RemoteException {
        }

        @Override // android.app.backup.IOplusExternalBackupService
        public void restoreExternalFile(String pkgName, ParcelFileDescriptor data, long fileSize, int type, String path, long mode, long mtime, int token, IBackupManager callbackBinder) throws RemoteException {
        }

        @Override // android.app.backup.IOplusExternalBackupService
        public void preflightExternalFile(String packageName, int token, IBackupManager callbackBinder) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusExternalBackupService {
        static final int TRANSACTION_backupExternalFile = 1;
        static final int TRANSACTION_preflightExternalFile = 3;
        static final int TRANSACTION_restoreExternalFile = 2;

        public Stub() {
            attachInterface(this, IOplusExternalBackupService.DESCRIPTOR);
        }

        public static IOplusExternalBackupService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusExternalBackupService.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusExternalBackupService)) {
                return (IOplusExternalBackupService) iin;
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
                    return "backupExternalFile";
                case 2:
                    return "restoreExternalFile";
                case 3:
                    return "preflightExternalFile";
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
                data.enforceInterface(IOplusExternalBackupService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusExternalBackupService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    ParcelFileDescriptor _arg1 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    int _arg2 = data.readInt();
                    IBackupManager _arg3 = IBackupManager.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    backupExternalFile(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    ParcelFileDescriptor _arg12 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    long _arg22 = data.readLong();
                    int _arg32 = data.readInt();
                    String _arg4 = data.readString();
                    long _arg5 = data.readLong();
                    long _arg6 = data.readLong();
                    int _arg7 = data.readInt();
                    IBackupManager _arg8 = IBackupManager.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    restoreExternalFile(_arg02, _arg12, _arg22, _arg32, _arg4, _arg5, _arg6, _arg7, _arg8);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    IBackupManager _arg23 = IBackupManager.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    preflightExternalFile(_arg03, _arg13, _arg23);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusExternalBackupService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusExternalBackupService.DESCRIPTOR;
            }

            @Override // android.app.backup.IOplusExternalBackupService
            public void backupExternalFile(String packageName, ParcelFileDescriptor data, int token, IBackupManager callbackBinder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusExternalBackupService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeTypedObject(data, 0);
                    _data.writeInt(token);
                    _data.writeStrongInterface(callbackBinder);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusExternalBackupService
            public void restoreExternalFile(String pkgName, ParcelFileDescriptor data, long fileSize, int type, String path, long mode, long mtime, int token, IBackupManager callbackBinder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusExternalBackupService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeTypedObject(data, 0);
                    try {
                        _data.writeLong(fileSize);
                        try {
                            _data.writeInt(type);
                        } catch (Throwable th) {
                            th = th;
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    _data.writeString(path);
                    try {
                        _data.writeLong(mode);
                        try {
                            _data.writeLong(mtime);
                            try {
                                _data.writeInt(token);
                                try {
                                    _data.writeStrongInterface(callbackBinder);
                                    try {
                                        this.mRemote.transact(2, _data, null, 1);
                                        _data.recycle();
                                    } catch (Throwable th4) {
                                        th = th4;
                                        _data.recycle();
                                        throw th;
                                    }
                                } catch (Throwable th5) {
                                    th = th5;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    _data.recycle();
                    throw th;
                }
            }

            @Override // android.app.backup.IOplusExternalBackupService
            public void preflightExternalFile(String packageName, int token, IBackupManager callbackBinder) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusExternalBackupService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(token);
                    _data.writeStrongInterface(callbackBinder);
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
