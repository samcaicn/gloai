package com.oplus.os;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.android.internal.widget.LockscreenCredential;
import com.android.internal.widget.VerifyCredentialResponse;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusLockPatternUtils extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.os.IOplusLockPatternUtils";

    byte[] cryptoEngCommand(byte[] bArr) throws RemoteException;

    byte[] generateDerivedPassword(byte[] bArr, byte[] bArr2, byte[] bArr3) throws RemoteException;

    Map getDerivedPasswordInfo(byte[] bArr, byte[] bArr2) throws RemoteException;

    int getFailedAttempts(int i) throws RemoteException;

    byte[] getGateKeeperAuthToken() throws RemoteException;

    int getKeyguardStoredPasswordQuality(int i) throws RemoteException;

    int getLockPasswordMinLength(int i, int i2) throws RemoteException;

    byte[] getPublicKey() throws RemoteException;

    byte[] getVersionInfo() throws RemoteException;

    boolean isLockPasswordEnabled(int i) throws RemoteException;

    boolean isLockPatternEnabled(int i) throws RemoteException;

    boolean isLockScreenDisabled(int i) throws RemoteException;

    boolean isSecure(int i) throws RemoteException;

    void notifySrpLockVerify(byte[] bArr) throws RemoteException;

    void registSrpCredential() throws RemoteException;

    boolean setLockCredentialOplus(LockscreenCredential lockscreenCredential, LockscreenCredential lockscreenCredential2, int i) throws RemoteException;

    void setLockScreenDisabled(boolean z, int i) throws RemoteException;

    void triggerChannelOpen() throws RemoteException;

    void unRegistSrpCredential() throws RemoteException;

    boolean unlockUserWithToken(long j, byte[] bArr, int i) throws RemoteException;

    VerifyCredentialResponse verifyCredential(LockscreenCredential lockscreenCredential, int i, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusLockPatternUtils {
        @Override // com.oplus.os.IOplusLockPatternUtils
        public byte[] getVersionInfo() throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public void notifySrpLockVerify(byte[] eSalt) throws RemoteException {
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public void registSrpCredential() throws RemoteException {
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public void unRegistSrpCredential() throws RemoteException {
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public Map getDerivedPasswordInfo(byte[] pubkeyForPassword, byte[] pubkeyForSalt) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public byte[] getPublicKey() throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public byte[] generateDerivedPassword(byte[] pubKey, byte[] ePassword, byte[] eSalt) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public void triggerChannelOpen() throws RemoteException {
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public byte[] getGateKeeperAuthToken() throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public int getLockPasswordMinLength(int def, int userHandle) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean isSecure(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean setLockCredentialOplus(LockscreenCredential credential, LockscreenCredential savedCredential, int userHandle) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public VerifyCredentialResponse verifyCredential(LockscreenCredential credential, int userId, int flags) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public int getKeyguardStoredPasswordQuality(int userHandle) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean isLockScreenDisabled(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean isLockPatternEnabled(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean isLockPasswordEnabled(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public void setLockScreenDisabled(boolean disable, int userId) throws RemoteException {
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public boolean unlockUserWithToken(long tokenHandle, byte[] token, int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public byte[] cryptoEngCommand(byte[] params) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusLockPatternUtils
        public int getFailedAttempts(int userId) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusLockPatternUtils {
        static final int TRANSACTION_cryptoEngCommand = 20;
        static final int TRANSACTION_generateDerivedPassword = 7;
        static final int TRANSACTION_getDerivedPasswordInfo = 5;
        static final int TRANSACTION_getFailedAttempts = 21;
        static final int TRANSACTION_getGateKeeperAuthToken = 9;
        static final int TRANSACTION_getKeyguardStoredPasswordQuality = 14;
        static final int TRANSACTION_getLockPasswordMinLength = 10;
        static final int TRANSACTION_getPublicKey = 6;
        static final int TRANSACTION_getVersionInfo = 1;
        static final int TRANSACTION_isLockPasswordEnabled = 17;
        static final int TRANSACTION_isLockPatternEnabled = 16;
        static final int TRANSACTION_isLockScreenDisabled = 15;
        static final int TRANSACTION_isSecure = 11;
        static final int TRANSACTION_notifySrpLockVerify = 2;
        static final int TRANSACTION_registSrpCredential = 3;
        static final int TRANSACTION_setLockCredentialOplus = 12;
        static final int TRANSACTION_setLockScreenDisabled = 18;
        static final int TRANSACTION_triggerChannelOpen = 8;
        static final int TRANSACTION_unRegistSrpCredential = 4;
        static final int TRANSACTION_unlockUserWithToken = 19;
        static final int TRANSACTION_verifyCredential = 13;

        public Stub() {
            attachInterface(this, IOplusLockPatternUtils.DESCRIPTOR);
        }

        public static IOplusLockPatternUtils asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusLockPatternUtils.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusLockPatternUtils)) {
                return (IOplusLockPatternUtils) iin;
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
                    return "getVersionInfo";
                case 2:
                    return "notifySrpLockVerify";
                case 3:
                    return "registSrpCredential";
                case 4:
                    return "unRegistSrpCredential";
                case 5:
                    return "getDerivedPasswordInfo";
                case 6:
                    return "getPublicKey";
                case 7:
                    return "generateDerivedPassword";
                case 8:
                    return "triggerChannelOpen";
                case 9:
                    return "getGateKeeperAuthToken";
                case 10:
                    return "getLockPasswordMinLength";
                case 11:
                    return "isSecure";
                case 12:
                    return "setLockCredentialOplus";
                case 13:
                    return "verifyCredential";
                case 14:
                    return "getKeyguardStoredPasswordQuality";
                case 15:
                    return "isLockScreenDisabled";
                case 16:
                    return "isLockPatternEnabled";
                case 17:
                    return "isLockPasswordEnabled";
                case 18:
                    return "setLockScreenDisabled";
                case 19:
                    return "unlockUserWithToken";
                case 20:
                    return "cryptoEngCommand";
                case 21:
                    return "getFailedAttempts";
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
                data.enforceInterface(IOplusLockPatternUtils.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusLockPatternUtils.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    byte[] _result = getVersionInfo();
                    reply.writeNoException();
                    reply.writeByteArray(_result);
                    return true;
                case 2:
                    byte[] _arg0 = data.createByteArray();
                    data.enforceNoDataAvail();
                    notifySrpLockVerify(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    registSrpCredential();
                    return true;
                case 4:
                    unRegistSrpCredential();
                    return true;
                case 5:
                    byte[] _arg02 = data.createByteArray();
                    byte[] _arg1 = data.createByteArray();
                    data.enforceNoDataAvail();
                    Map _result2 = getDerivedPasswordInfo(_arg02, _arg1);
                    reply.writeNoException();
                    reply.writeMap(_result2);
                    return true;
                case 6:
                    byte[] _result3 = getPublicKey();
                    reply.writeNoException();
                    reply.writeByteArray(_result3);
                    return true;
                case 7:
                    byte[] _arg03 = data.createByteArray();
                    byte[] _arg12 = data.createByteArray();
                    byte[] _arg2 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result4 = generateDerivedPassword(_arg03, _arg12, _arg2);
                    reply.writeNoException();
                    reply.writeByteArray(_result4);
                    return true;
                case 8:
                    triggerChannelOpen();
                    reply.writeNoException();
                    return true;
                case 9:
                    byte[] _result5 = getGateKeeperAuthToken();
                    reply.writeNoException();
                    reply.writeByteArray(_result5);
                    return true;
                case 10:
                    int _arg04 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result6 = getLockPasswordMinLength(_arg04, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 11:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = isSecure(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 12:
                    LockscreenCredential _arg06 = (LockscreenCredential) data.readTypedObject(LockscreenCredential.CREATOR);
                    LockscreenCredential _arg14 = (LockscreenCredential) data.readTypedObject(LockscreenCredential.CREATOR);
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = setLockCredentialOplus(_arg06, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 13:
                    LockscreenCredential _arg07 = (LockscreenCredential) data.readTypedObject(LockscreenCredential.CREATOR);
                    int _arg15 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    VerifyCredentialResponse _result9 = verifyCredential(_arg07, _arg15, _arg23);
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 14:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = getKeyguardStoredPasswordQuality(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 15:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result11 = isLockScreenDisabled(_arg09);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 16:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = isLockPatternEnabled(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 17:
                    int _arg011 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result13 = isLockPasswordEnabled(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 18:
                    boolean _arg012 = data.readBoolean();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    setLockScreenDisabled(_arg012, _arg16);
                    reply.writeNoException();
                    return true;
                case 19:
                    long _arg013 = data.readLong();
                    byte[] _arg17 = data.createByteArray();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result14 = unlockUserWithToken(_arg013, _arg17, _arg24);
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 20:
                    byte[] _arg014 = data.createByteArray();
                    data.enforceNoDataAvail();
                    byte[] _result15 = cryptoEngCommand(_arg014);
                    reply.writeNoException();
                    reply.writeByteArray(_result15);
                    return true;
                case 21:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result16 = getFailedAttempts(_arg015);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusLockPatternUtils {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusLockPatternUtils.DESCRIPTOR;
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public byte[] getVersionInfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public void notifySrpLockVerify(byte[] eSalt) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeByteArray(eSalt);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public void registSrpCredential() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public void unRegistSrpCredential() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public Map getDerivedPasswordInfo(byte[] pubkeyForPassword, byte[] pubkeyForSalt) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeByteArray(pubkeyForPassword);
                    _data.writeByteArray(pubkeyForSalt);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public byte[] getPublicKey() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public byte[] generateDerivedPassword(byte[] pubKey, byte[] ePassword, byte[] eSalt) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeByteArray(pubKey);
                    _data.writeByteArray(ePassword);
                    _data.writeByteArray(eSalt);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public void triggerChannelOpen() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public byte[] getGateKeeperAuthToken() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public int getLockPasswordMinLength(int def, int userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(def);
                    _data.writeInt(userHandle);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean isSecure(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean setLockCredentialOplus(LockscreenCredential credential, LockscreenCredential savedCredential, int userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeTypedObject(credential, 0);
                    _data.writeTypedObject(savedCredential, 0);
                    _data.writeInt(userHandle);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public VerifyCredentialResponse verifyCredential(LockscreenCredential credential, int userId, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeTypedObject(credential, 0);
                    _data.writeInt(userId);
                    _data.writeInt(flags);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    VerifyCredentialResponse _result = (VerifyCredentialResponse) _reply.readTypedObject(VerifyCredentialResponse.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public int getKeyguardStoredPasswordQuality(int userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userHandle);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean isLockScreenDisabled(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean isLockPatternEnabled(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean isLockPasswordEnabled(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public void setLockScreenDisabled(boolean disable, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeBoolean(disable);
                    _data.writeInt(userId);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public boolean unlockUserWithToken(long tokenHandle, byte[] token, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeLong(tokenHandle);
                    _data.writeByteArray(token);
                    _data.writeInt(userId);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public byte[] cryptoEngCommand(byte[] params) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeByteArray(params);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusLockPatternUtils
            public int getFailedAttempts(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusLockPatternUtils.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 20;
        }
    }
}
