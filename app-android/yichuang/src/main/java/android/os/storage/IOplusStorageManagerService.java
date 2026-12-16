package android.os.storage;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
public interface IOplusStorageManagerService extends IInterface {
    public static final String DESCRIPTOR = "android.os.storage.IOplusStorageManagerService";

    void addAuthResultInfo(int i, int i2, int i3, String str) throws RemoteException;

    int clearSDLockPassword() throws RemoteException;

    int configDfsFuse(String str, int i, int i2) throws RemoteException;

    byte[] decryptDek(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) throws RemoteException;

    Map encryptDek(byte[] bArr, int i, byte[] bArr2, byte[] bArr3, byte[] bArr4) throws RemoteException;

    void eraseSDLock() throws RemoteException;

    String getSDCardId() throws RemoteException;

    int getSDLockState() throws RemoteException;

    int getStorageData() throws RemoteException;

    long getUnlockSdcardDeadline() throws RemoteException;

    Map initAeKek() throws RemoteException;

    Map initBeKek() throws RemoteException;

    ParcelFileDescriptor mountDfsFuse(String str, String str2) throws RemoteException;

    int mountTmpStor(String str, int i, int i2) throws RemoteException;

    int setSDLockPassword(String str) throws RemoteException;

    int umountDfsFuse(String str) throws RemoteException;

    int unlockSDCard(String str) throws RemoteException;

    boolean unmountTmpStor(String str, int i) throws RemoteException;

    void voldTBExt() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static class Default implements IOplusStorageManagerService {
        @Override // android.os.storage.IOplusStorageManagerService
        public int getStorageData() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int setSDLockPassword(String pw) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int clearSDLockPassword() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int unlockSDCard(String pw) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public long getUnlockSdcardDeadline() throws RemoteException {
            return 0L;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public String getSDCardId() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int getSDLockState() throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public void eraseSDLock() throws RemoteException {
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public void voldTBExt() throws RemoteException {
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public Map initAeKek() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public Map initBeKek() throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public Map encryptDek(byte[] dek, int protectType, byte[] protectedKek, byte[] deviceNonce, byte[] kekID) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public byte[] decryptDek(byte[] protectedDek, int protectType, byte[] protectedKek, byte[] deviceNonce, byte[] kekID, byte[] appNonce) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public void addAuthResultInfo(int uid, int pid, int permBits, String packageName) throws RemoteException {
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public ParcelFileDescriptor mountDfsFuse(String path, String opts) throws RemoteException {
            return null;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int umountDfsFuse(String path) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int configDfsFuse(String path, int readAheadBlocks, int maxDirtyRatio) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public int mountTmpStor(String mountPoint, int maxSize, int connectid) throws RemoteException {
            return 0;
        }

        @Override // android.os.storage.IOplusStorageManagerService
        public boolean unmountTmpStor(String mountPoint, int connectid) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
    public static abstract class Stub extends Binder implements IOplusStorageManagerService {
        static final int TRANSACTION_addAuthResultInfo = 14;
        static final int TRANSACTION_clearSDLockPassword = 3;
        static final int TRANSACTION_configDfsFuse = 17;
        static final int TRANSACTION_decryptDek = 13;
        static final int TRANSACTION_encryptDek = 12;
        static final int TRANSACTION_eraseSDLock = 8;
        static final int TRANSACTION_getSDCardId = 6;
        static final int TRANSACTION_getSDLockState = 7;
        static final int TRANSACTION_getStorageData = 1;
        static final int TRANSACTION_getUnlockSdcardDeadline = 5;
        static final int TRANSACTION_initAeKek = 10;
        static final int TRANSACTION_initBeKek = 11;
        static final int TRANSACTION_mountDfsFuse = 15;
        static final int TRANSACTION_mountTmpStor = 18;
        static final int TRANSACTION_setSDLockPassword = 2;
        static final int TRANSACTION_umountDfsFuse = 16;
        static final int TRANSACTION_unlockSDCard = 4;
        static final int TRANSACTION_unmountTmpStor = 19;
        static final int TRANSACTION_voldTBExt = 9;

        public Stub() {
            attachInterface(this, IOplusStorageManagerService.DESCRIPTOR);
        }

        public static IOplusStorageManagerService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusStorageManagerService.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusStorageManagerService)) {
                return (IOplusStorageManagerService) iin;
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
                    return "getStorageData";
                case 2:
                    return "setSDLockPassword";
                case 3:
                    return "clearSDLockPassword";
                case 4:
                    return "unlockSDCard";
                case 5:
                    return "getUnlockSdcardDeadline";
                case 6:
                    return "getSDCardId";
                case 7:
                    return "getSDLockState";
                case 8:
                    return "eraseSDLock";
                case 9:
                    return "voldTBExt";
                case 10:
                    return "initAeKek";
                case 11:
                    return "initBeKek";
                case 12:
                    return "encryptDek";
                case 13:
                    return "decryptDek";
                case 14:
                    return "addAuthResultInfo";
                case 15:
                    return "mountDfsFuse";
                case 16:
                    return "umountDfsFuse";
                case 17:
                    return "configDfsFuse";
                case 18:
                    return "mountTmpStor";
                case 19:
                    return "unmountTmpStor";
                default:
                    return null;
            }
        }

        @Override // android.os.Binder
        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusStorageManagerService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusStorageManagerService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _result = getStorageData();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    int _result2 = setSDLockPassword(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    int _result3 = clearSDLockPassword();
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    int _result4 = unlockSDCard(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    long _result5 = getUnlockSdcardDeadline();
                    reply.writeNoException();
                    reply.writeLong(_result5);
                    return true;
                case 6:
                    String _result6 = getSDCardId();
                    reply.writeNoException();
                    reply.writeString(_result6);
                    return true;
                case 7:
                    int _result7 = getSDLockState();
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    eraseSDLock();
                    reply.writeNoException();
                    return true;
                case 9:
                    voldTBExt();
                    reply.writeNoException();
                    return true;
                case 10:
                    Map _result8 = initAeKek();
                    reply.writeNoException();
                    reply.writeMap(_result8);
                    return true;
                case 11:
                    Map _result9 = initBeKek();
                    reply.writeNoException();
                    reply.writeMap(_result9);
                    return true;
                case 12:
                    byte[] _arg03 = data.createByteArray();
                    int _arg1 = data.readInt();
                    byte[] _arg2 = data.createByteArray();
                    byte[] _arg3 = data.createByteArray();
                    byte[] _arg4 = data.createByteArray();
                    data.enforceNoDataAvail();
                    Map _result10 = encryptDek(_arg03, _arg1, _arg2, _arg3, _arg4);
                    reply.writeNoException();
                    reply.writeMap(_result10);
                    return true;
                case 13:
                    byte[] _arg04 = data.createByteArray();
                    int _arg12 = data.readInt();
                    byte[] _arg22 = data.createByteArray();
                    byte[] _arg32 = data.createByteArray();
                    byte[] _arg42 = data.createByteArray();
                    byte[] _arg5 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result11 = decryptDek(_arg04, _arg12, _arg22, _arg32, _arg42, _arg5);
                    reply.writeNoException();
                    reply.writeByteArray(_result11);
                    return true;
                case 14:
                    int _arg05 = data.readInt();
                    int _arg13 = data.readInt();
                    int _arg23 = data.readInt();
                    String _arg33 = data.readString();
                    data.enforceNoDataAvail();
                    addAuthResultInfo(_arg05, _arg13, _arg23, _arg33);
                    reply.writeNoException();
                    return true;
                case 15:
                    String _arg06 = data.readString();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    ParcelFileDescriptor _result12 = mountDfsFuse(_arg06, _arg14);
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 16:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    int _result13 = umountDfsFuse(_arg07);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 17:
                    String _arg08 = data.readString();
                    int _arg15 = data.readInt();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result14 = configDfsFuse(_arg08, _arg15, _arg24);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 18:
                    String _arg09 = data.readString();
                    int _arg16 = data.readInt();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result15 = mountTmpStor(_arg09, _arg16, _arg25);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 19:
                    String _arg010 = data.readString();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result16 = unmountTmpStor(_arg010, _arg17);
                    reply.writeNoException();
                    reply.writeBoolean(_result16);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_33_039.dex */
        private static class Proxy implements IOplusStorageManagerService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusStorageManagerService.DESCRIPTOR;
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int getStorageData() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int setSDLockPassword(String pw) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(pw);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int clearSDLockPassword() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int unlockSDCard(String pw) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(pw);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public long getUnlockSdcardDeadline() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public String getSDCardId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int getSDLockState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public void eraseSDLock() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public void voldTBExt() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public Map initAeKek() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public Map initBeKek() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public Map encryptDek(byte[] dek, int protectType, byte[] protectedKek, byte[] deviceNonce, byte[] kekID) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeByteArray(dek);
                    _data.writeInt(protectType);
                    _data.writeByteArray(protectedKek);
                    _data.writeByteArray(deviceNonce);
                    _data.writeByteArray(kekID);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public byte[] decryptDek(byte[] protectedDek, int protectType, byte[] protectedKek, byte[] deviceNonce, byte[] kekID, byte[] appNonce) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeByteArray(protectedDek);
                    _data.writeInt(protectType);
                    _data.writeByteArray(protectedKek);
                    _data.writeByteArray(deviceNonce);
                    _data.writeByteArray(kekID);
                    _data.writeByteArray(appNonce);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public void addAuthResultInfo(int uid, int pid, int permBits, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeInt(permBits);
                    _data.writeString(packageName);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public ParcelFileDescriptor mountDfsFuse(String path, String opts) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeString(opts);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    ParcelFileDescriptor _result = (ParcelFileDescriptor) _reply.readTypedObject(ParcelFileDescriptor.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int umountDfsFuse(String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(path);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int configDfsFuse(String path, int readAheadBlocks, int maxDirtyRatio) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(path);
                    _data.writeInt(readAheadBlocks);
                    _data.writeInt(maxDirtyRatio);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public int mountTmpStor(String mountPoint, int maxSize, int connectid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(mountPoint);
                    _data.writeInt(maxSize);
                    _data.writeInt(connectid);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.storage.IOplusStorageManagerService
            public boolean unmountTmpStor(String mountPoint, int connectid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusStorageManagerService.DESCRIPTOR);
                    _data.writeString(mountPoint);
                    _data.writeInt(connectid);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public int getMaxTransactionId() {
            return 18;
        }
    }
}
