package com.oplus.multiuser;

import android.content.pm.UserInfo;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.UserHandle;
import com.oplus.multiapp.MultiAppInfo;
import com.oplus.multiapp.OplusMultiAppConfig;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusMultiUserManager extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.multiuser.IOplusMultiUserManager";

    boolean canAddMoreUsers() throws RemoteException;

    UserInfo createUser(String str, int i) throws RemoteException;

    boolean getIsSupportMultiApp() throws RemoteException;

    int getMultiAppAccessMode(String str) throws RemoteException;

    String getMultiAppAlias(String str) throws RemoteException;

    void getMultiAppAllAccessMode(Bundle bundle) throws RemoteException;

    OplusMultiAppConfig getMultiAppConfig() throws RemoteException;

    List<MultiAppInfo> getMultiAppInfos(int i) throws RemoteException;

    List<String> getMultiAppList(int i) throws RemoteException;

    int getMultiAppMaxCreateNum() throws RemoteException;

    int getMultiSystemUserIdNoCheck() throws RemoteException;

    UserInfo getUserInfo(int i) throws RemoteException;

    boolean isGuestUser(int i) throws RemoteException;

    boolean isMultiApp(int i, String str) throws RemoteException;

    boolean isUserUnlockingOrUnlocked(UserHandle userHandle) throws RemoteException;

    boolean removeUser(int i) throws RemoteException;

    void scanFileIfNeed(int i, String str) throws RemoteException;

    int setMultiAppAccessMode(String str, int i) throws RemoteException;

    int setMultiAppAlias(String str, String str2) throws RemoteException;

    int setMultiAppConfig(OplusMultiAppConfig oplusMultiAppConfig) throws RemoteException;

    int setMultiAppStatus(String str, int i) throws RemoteException;

    boolean switchUserForSystemClone(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusMultiUserManager {
        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int getMultiSystemUserIdNoCheck() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean canAddMoreUsers() throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public UserInfo createUser(String name, int flags) throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public UserInfo getUserInfo(int userId) throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean isGuestUser(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean isUserUnlockingOrUnlocked(UserHandle userHandle) throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean removeUser(int userId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public void scanFileIfNeed(int userId, String path) throws RemoteException {
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean getIsSupportMultiApp() throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int getMultiAppMaxCreateNum() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int setMultiAppStatus(String pkgName, int status) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public List<String> getMultiAppList(int type) throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public OplusMultiAppConfig getMultiAppConfig() throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int setMultiAppConfig(OplusMultiAppConfig config) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public String getMultiAppAlias(String pkgName) throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int setMultiAppAlias(String pkgName, String alias) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public void getMultiAppAllAccessMode(Bundle outBundle) throws RemoteException {
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int getMultiAppAccessMode(String pkgName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public int setMultiAppAccessMode(String pkgName, int accessMode) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean isMultiApp(int userId, String pkgName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public List<MultiAppInfo> getMultiAppInfos(int type) throws RemoteException {
            return null;
        }

        @Override // com.oplus.multiuser.IOplusMultiUserManager
        public boolean switchUserForSystemClone(int userId) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusMultiUserManager {
        static final int TRANSACTION_canAddMoreUsers = 2;
        static final int TRANSACTION_createUser = 3;
        static final int TRANSACTION_getIsSupportMultiApp = 9;
        static final int TRANSACTION_getMultiAppAccessMode = 18;
        static final int TRANSACTION_getMultiAppAlias = 15;
        static final int TRANSACTION_getMultiAppAllAccessMode = 17;
        static final int TRANSACTION_getMultiAppConfig = 13;
        static final int TRANSACTION_getMultiAppInfos = 21;
        static final int TRANSACTION_getMultiAppList = 12;
        static final int TRANSACTION_getMultiAppMaxCreateNum = 10;
        static final int TRANSACTION_getMultiSystemUserIdNoCheck = 1;
        static final int TRANSACTION_getUserInfo = 4;
        static final int TRANSACTION_isGuestUser = 5;
        static final int TRANSACTION_isMultiApp = 20;
        static final int TRANSACTION_isUserUnlockingOrUnlocked = 6;
        static final int TRANSACTION_removeUser = 7;
        static final int TRANSACTION_scanFileIfNeed = 8;
        static final int TRANSACTION_setMultiAppAccessMode = 19;
        static final int TRANSACTION_setMultiAppAlias = 16;
        static final int TRANSACTION_setMultiAppConfig = 14;
        static final int TRANSACTION_setMultiAppStatus = 11;
        static final int TRANSACTION_switchUserForSystemClone = 22;

        public Stub() {
            attachInterface(this, IOplusMultiUserManager.DESCRIPTOR);
        }

        public static IOplusMultiUserManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusMultiUserManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusMultiUserManager)) {
                return (IOplusMultiUserManager) iin;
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
                    return "getMultiSystemUserIdNoCheck";
                case 2:
                    return "canAddMoreUsers";
                case 3:
                    return "createUser";
                case 4:
                    return "getUserInfo";
                case 5:
                    return "isGuestUser";
                case 6:
                    return "isUserUnlockingOrUnlocked";
                case 7:
                    return "removeUser";
                case 8:
                    return "scanFileIfNeed";
                case 9:
                    return "getIsSupportMultiApp";
                case 10:
                    return "getMultiAppMaxCreateNum";
                case 11:
                    return "setMultiAppStatus";
                case 12:
                    return "getMultiAppList";
                case 13:
                    return "getMultiAppConfig";
                case 14:
                    return "setMultiAppConfig";
                case 15:
                    return "getMultiAppAlias";
                case 16:
                    return "setMultiAppAlias";
                case 17:
                    return "getMultiAppAllAccessMode";
                case 18:
                    return "getMultiAppAccessMode";
                case 19:
                    return "setMultiAppAccessMode";
                case 20:
                    return "isMultiApp";
                case 21:
                    return "getMultiAppInfos";
                case 22:
                    return "switchUserForSystemClone";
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
                data.enforceInterface(IOplusMultiUserManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusMultiUserManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _result = getMultiSystemUserIdNoCheck();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    boolean _result2 = canAddMoreUsers();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    String _arg0 = data.readString();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result3 = createUser(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    UserInfo _result4 = getUserInfo(_arg02);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result5 = isGuestUser(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    UserHandle _arg04 = (UserHandle) data.readTypedObject(UserHandle.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result6 = isUserUnlockingOrUnlocked(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result7 = removeUser(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 8:
                    int _arg06 = data.readInt();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    scanFileIfNeed(_arg06, _arg12);
                    reply.writeNoException();
                    return true;
                case 9:
                    boolean _result8 = getIsSupportMultiApp();
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 10:
                    int _result9 = getMultiAppMaxCreateNum();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 11:
                    String _arg07 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result10 = setMultiAppStatus(_arg07, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 12:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    List<String> _result11 = getMultiAppList(_arg08);
                    reply.writeNoException();
                    reply.writeStringList(_result11);
                    return true;
                case 13:
                    OplusMultiAppConfig _result12 = getMultiAppConfig();
                    reply.writeNoException();
                    reply.writeTypedObject(_result12, 1);
                    return true;
                case 14:
                    OplusMultiAppConfig _arg09 = (OplusMultiAppConfig) data.readTypedObject(OplusMultiAppConfig.CREATOR);
                    data.enforceNoDataAvail();
                    int _result13 = setMultiAppConfig(_arg09);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 15:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    String _result14 = getMultiAppAlias(_arg010);
                    reply.writeNoException();
                    reply.writeString(_result14);
                    return true;
                case 16:
                    String _arg011 = data.readString();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    int _result15 = setMultiAppAlias(_arg011, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 17:
                    Bundle _arg012 = new Bundle();
                    data.enforceNoDataAvail();
                    getMultiAppAllAccessMode(_arg012);
                    reply.writeNoException();
                    reply.writeTypedObject(_arg012, 1);
                    return true;
                case 18:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    int _result16 = getMultiAppAccessMode(_arg013);
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 19:
                    String _arg014 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result17 = setMultiAppAccessMode(_arg014, _arg15);
                    reply.writeNoException();
                    reply.writeInt(_result17);
                    return true;
                case 20:
                    int _arg015 = data.readInt();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result18 = isMultiApp(_arg015, _arg16);
                    reply.writeNoException();
                    reply.writeBoolean(_result18);
                    return true;
                case 21:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    List<MultiAppInfo> _result19 = getMultiAppInfos(_arg016);
                    reply.writeNoException();
                    reply.writeTypedList(_result19, 1);
                    return true;
                case 22:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result20 = switchUserForSystemClone(_arg017);
                    reply.writeNoException();
                    reply.writeBoolean(_result20);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusMultiUserManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusMultiUserManager.DESCRIPTOR;
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int getMultiSystemUserIdNoCheck() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean canAddMoreUsers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public UserInfo createUser(String name, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeInt(flags);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public UserInfo getUserInfo(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    UserInfo _result = (UserInfo) _reply.readTypedObject(UserInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean isGuestUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean isUserUnlockingOrUnlocked(UserHandle userHandle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeTypedObject(userHandle, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean removeUser(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public void scanFileIfNeed(int userId, String path) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(path);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean getIsSupportMultiApp() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int getMultiAppMaxCreateNum() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int setMultiAppStatus(String pkgName, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(status);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public List<String> getMultiAppList(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public OplusMultiAppConfig getMultiAppConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    OplusMultiAppConfig _result = (OplusMultiAppConfig) _reply.readTypedObject(OplusMultiAppConfig.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int setMultiAppConfig(OplusMultiAppConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public String getMultiAppAlias(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int setMultiAppAlias(String pkgName, String alias) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeString(alias);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public void getMultiAppAllAccessMode(Bundle outBundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    if (_reply.readInt() != 0) {
                        outBundle.readFromParcel(_reply);
                    }
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int getMultiAppAccessMode(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public int setMultiAppAccessMode(String pkgName, int accessMode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(accessMode);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean isMultiApp(int userId, String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    _data.writeString(pkgName);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public List<MultiAppInfo> getMultiAppInfos(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    List<MultiAppInfo> _result = _reply.createTypedArrayList(MultiAppInfo.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.multiuser.IOplusMultiUserManager
            public boolean switchUserForSystemClone(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusMultiUserManager.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 21;
        }
    }
}
