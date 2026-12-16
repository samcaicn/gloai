package android.app.backup;

import android.app.backup.IBackupServiceStateObserver;
import android.app.backup.IInstallObserver;
import android.app.backup.IOplusBmsCallbackController;
import android.content.pm.StringParceledListSlice;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import com.oplus.app.backup.OplusBackupParams;
import com.oplus.app.backup.OplusFileDetectResult;
import com.oplus.app.backup.OplusHashDetectResult;
import com.oplus.app.backup.OplusSnapshotParams;
import com.oplus.util.OplusPackageFreezeData;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusBackupManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.backup.IOplusBackupManager";

    int acquireService(IBinder iBinder, IBackupServiceStateObserver iBackupServiceStateObserver) throws RemoteException;

    OplusHashDetectResult calculateFileFingerprint(String str, List<String> list, String str2, String str3, int i) throws RemoteException;

    int cancelCurrentTask(String str) throws RemoteException;

    OplusFileDetectResult detectAppFileContent(String str, String str2, String str3, int i) throws RemoteException;

    StringParceledListSlice getBackupFilterRule(String str) throws RemoteException;

    List<OplusPackageFreezeData> getBackupProcessList() throws RemoteException;

    String getSnapshotSpecialCode(String str) throws RemoteException;

    void handleBackupSchemeFieldError(String str) throws RemoteException;

    int releaseService(IBackupServiceStateObserver iBackupServiceStateObserver) throws RemoteException;

    void restoreApk(String str, String str2, IInstallObserver iInstallObserver, String str3, int i) throws RemoteException;

    int startBackupTask(OplusBackupParams oplusBackupParams, ParcelFileDescriptor parcelFileDescriptor, IOplusBmsCallbackController iOplusBmsCallbackController) throws RemoteException;

    int startOperateSnapshotTask(OplusSnapshotParams oplusSnapshotParams, IOplusBmsCallbackController iOplusBmsCallbackController) throws RemoteException;

    int startRestoreTask(String str, int i, ParcelFileDescriptor parcelFileDescriptor, IOplusBmsCallbackController iOplusBmsCallbackController, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusBackupManager {
        @Override // android.app.backup.IOplusBackupManager
        public int startBackupTask(OplusBackupParams params, ParcelFileDescriptor fd, IOplusBmsCallbackController observer) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public int startRestoreTask(String packageName, int userId, ParcelFileDescriptor fd, IOplusBmsCallbackController observer, int restoreType) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public int acquireService(IBinder binder, IBackupServiceStateObserver observer) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public int releaseService(IBackupServiceStateObserver observer) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public int cancelCurrentTask(String reason) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public OplusFileDetectResult detectAppFileContent(String packageName, String path, String retFile, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.backup.IOplusBackupManager
        public StringParceledListSlice getBackupFilterRule(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.app.backup.IOplusBackupManager
        public void handleBackupSchemeFieldError(String packageName) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBackupManager
        public int startOperateSnapshotTask(OplusSnapshotParams params, IOplusBmsCallbackController observer) throws RemoteException {
            return 0;
        }

        @Override // android.app.backup.IOplusBackupManager
        public List<OplusPackageFreezeData> getBackupProcessList() throws RemoteException {
            return null;
        }

        @Override // android.app.backup.IOplusBackupManager
        public OplusHashDetectResult calculateFileFingerprint(String packageName, List<String> paths, String inFile, String outFile, int flags) throws RemoteException {
            return null;
        }

        @Override // android.app.backup.IOplusBackupManager
        public void restoreApk(String packageName, String path, IInstallObserver observer, String signature, int flags) throws RemoteException {
        }

        @Override // android.app.backup.IOplusBackupManager
        public String getSnapshotSpecialCode(String packageName) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusBackupManager {
        static final int TRANSACTION_acquireService = 3;
        static final int TRANSACTION_calculateFileFingerprint = 11;
        static final int TRANSACTION_cancelCurrentTask = 5;
        static final int TRANSACTION_detectAppFileContent = 6;
        static final int TRANSACTION_getBackupFilterRule = 7;
        static final int TRANSACTION_getBackupProcessList = 10;
        static final int TRANSACTION_getSnapshotSpecialCode = 13;
        static final int TRANSACTION_handleBackupSchemeFieldError = 8;
        static final int TRANSACTION_releaseService = 4;
        static final int TRANSACTION_restoreApk = 12;
        static final int TRANSACTION_startBackupTask = 1;
        static final int TRANSACTION_startOperateSnapshotTask = 9;
        static final int TRANSACTION_startRestoreTask = 2;

        public Stub() {
            attachInterface(this, IOplusBackupManager.DESCRIPTOR);
        }

        public static IOplusBackupManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusBackupManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusBackupManager)) {
                return (IOplusBackupManager) iin;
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
                    return "startBackupTask";
                case 2:
                    return "startRestoreTask";
                case 3:
                    return "acquireService";
                case 4:
                    return "releaseService";
                case 5:
                    return "cancelCurrentTask";
                case 6:
                    return "detectAppFileContent";
                case 7:
                    return "getBackupFilterRule";
                case 8:
                    return "handleBackupSchemeFieldError";
                case 9:
                    return "startOperateSnapshotTask";
                case 10:
                    return "getBackupProcessList";
                case 11:
                    return "calculateFileFingerprint";
                case 12:
                    return "restoreApk";
                case 13:
                    return "getSnapshotSpecialCode";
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
                data.enforceInterface(IOplusBackupManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusBackupManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    OplusBackupParams _arg0 = (OplusBackupParams) data.readTypedObject(OplusBackupParams.CREATOR);
                    ParcelFileDescriptor _arg1 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    IOplusBmsCallbackController _arg2 = IOplusBmsCallbackController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result = startBackupTask(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    int _arg12 = data.readInt();
                    ParcelFileDescriptor _arg22 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    IOplusBmsCallbackController _arg3 = IOplusBmsCallbackController.Stub.asInterface(data.readStrongBinder());
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result2 = startRestoreTask(_arg02, _arg12, _arg22, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    IBinder _arg03 = data.readStrongBinder();
                    IBackupServiceStateObserver _arg13 = IBackupServiceStateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result3 = acquireService(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    IBackupServiceStateObserver _arg04 = IBackupServiceStateObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result4 = releaseService(_arg04);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    int _result5 = cancelCurrentTask(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    String _arg14 = data.readString();
                    String _arg23 = data.readString();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    OplusFileDetectResult _result6 = detectAppFileContent(_arg06, _arg14, _arg23, _arg32);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    StringParceledListSlice _result7 = getBackupFilterRule(_arg07);
                    reply.writeNoException();
                    reply.writeTypedObject(_result7, 1);
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    handleBackupSchemeFieldError(_arg08);
                    reply.writeNoException();
                    return true;
                case 9:
                    OplusSnapshotParams _arg09 = (OplusSnapshotParams) data.readTypedObject(OplusSnapshotParams.CREATOR);
                    IOplusBmsCallbackController _arg15 = IOplusBmsCallbackController.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result8 = startOperateSnapshotTask(_arg09, _arg15);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 10:
                    List<OplusPackageFreezeData> _result9 = getBackupProcessList();
                    reply.writeNoException();
                    reply.writeTypedList(_result9, 1);
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    List<String> _arg16 = data.createStringArrayList();
                    String _arg24 = data.readString();
                    String _arg33 = data.readString();
                    int _arg42 = data.readInt();
                    data.enforceNoDataAvail();
                    OplusHashDetectResult _result10 = calculateFileFingerprint(_arg010, _arg16, _arg24, _arg33, _arg42);
                    reply.writeNoException();
                    reply.writeTypedObject(_result10, 1);
                    return true;
                case 12:
                    String _arg011 = data.readString();
                    String _arg17 = data.readString();
                    IInstallObserver _arg25 = IInstallObserver.Stub.asInterface(data.readStrongBinder());
                    String _arg34 = data.readString();
                    int _arg43 = data.readInt();
                    data.enforceNoDataAvail();
                    restoreApk(_arg011, _arg17, _arg25, _arg34, _arg43);
                    reply.writeNoException();
                    return true;
                case 13:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    String _result11 = getSnapshotSpecialCode(_arg012);
                    reply.writeNoException();
                    reply.writeString(_result11);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusBackupManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusBackupManager.DESCRIPTOR;
            }

            @Override // android.app.backup.IOplusBackupManager
            public int startBackupTask(OplusBackupParams params, ParcelFileDescriptor fd, IOplusBmsCallbackController observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(fd, 0);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public int startRestoreTask(String packageName, int userId, ParcelFileDescriptor fd, IOplusBmsCallbackController observer, int restoreType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(userId);
                    _data.writeTypedObject(fd, 0);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(restoreType);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public int acquireService(IBinder binder, IBackupServiceStateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeStrongBinder(binder);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public int releaseService(IBackupServiceStateObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public int cancelCurrentTask(String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(reason);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public OplusFileDetectResult detectAppFileContent(String packageName, String path, String retFile, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(path);
                    _data.writeString(retFile);
                    _data.writeInt(flags);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    OplusFileDetectResult _result = (OplusFileDetectResult) _reply.readTypedObject(OplusFileDetectResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public StringParceledListSlice getBackupFilterRule(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    StringParceledListSlice _result = (StringParceledListSlice) _reply.readTypedObject(StringParceledListSlice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public void handleBackupSchemeFieldError(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public int startOperateSnapshotTask(OplusSnapshotParams params, IOplusBmsCallbackController observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public List<OplusPackageFreezeData> getBackupProcessList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    List<OplusPackageFreezeData> _result = _reply.createTypedArrayList(OplusPackageFreezeData.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public OplusHashDetectResult calculateFileFingerprint(String packageName, List<String> paths, String inFile, String outFile, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStringList(paths);
                    _data.writeString(inFile);
                    _data.writeString(outFile);
                    _data.writeInt(flags);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    OplusHashDetectResult _result = (OplusHashDetectResult) _reply.readTypedObject(OplusHashDetectResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public void restoreApk(String packageName, String path, IInstallObserver observer, String signature, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeString(path);
                    _data.writeStrongInterface(observer);
                    _data.writeString(signature);
                    _data.writeInt(flags);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.backup.IOplusBackupManager
            public String getSnapshotSpecialCode(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBackupManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 12;
        }
    }
}
