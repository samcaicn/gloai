package com.mediatek.common.operamax;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.common.operamax.ILoaderStateListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface ILoaderService extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.operamax.ILoaderService";

    void addDirectedApp(String str) throws RemoteException;

    void addDirectedHeaderField(String str, String str2) throws RemoteException;

    void addDirectedHost(String str) throws RemoteException;

    int getCompressLevel() throws RemoteException;

    String[] getDirectedAppList() throws RemoteException;

    String[] getDirectedHeaderFieldList() throws RemoteException;

    String[] getDirectedHostList() throws RemoteException;

    int getSavingState() throws RemoteException;

    int getTunnelState() throws RemoteException;

    boolean isAppDirected(String str) throws RemoteException;

    boolean isHeaderFieldDirected(String str, String str2) throws RemoteException;

    boolean isHostDirected(String str) throws RemoteException;

    void launchOperaMAX() throws RemoteException;

    void registerStateListener(ILoaderStateListener iLoaderStateListener) throws RemoteException;

    void removeAllDirectedApps() throws RemoteException;

    void removeAllDirectedHeaderFields() throws RemoteException;

    void removeAllDirectedHosts() throws RemoteException;

    void removeDirectedApp(String str) throws RemoteException;

    void removeDirectedHeaderField(String str, String str2) throws RemoteException;

    void removeDirectedHost(String str) throws RemoteException;

    void setCompressLevel(int i) throws RemoteException;

    void startSaving() throws RemoteException;

    void stopSaving() throws RemoteException;

    void unregisterStateListener(ILoaderStateListener iLoaderStateListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements ILoaderService {
        @Override // com.mediatek.common.operamax.ILoaderService
        public void startSaving() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void stopSaving() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public int getTunnelState() throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public int getSavingState() throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void registerStateListener(ILoaderStateListener listener) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void unregisterStateListener(ILoaderStateListener listener) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void launchOperaMAX() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void addDirectedApp(String packageName) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeDirectedApp(String packageName) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeAllDirectedApps() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public boolean isAppDirected(String packageName) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public String[] getDirectedAppList() throws RemoteException {
            return null;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void addDirectedHost(String host) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeDirectedHost(String host) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeAllDirectedHosts() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public boolean isHostDirected(String host) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public String[] getDirectedHostList() throws RemoteException {
            return null;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void addDirectedHeaderField(String key, String value) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeDirectedHeaderField(String key, String value) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void removeAllDirectedHeaderFields() throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public boolean isHeaderFieldDirected(String key, String value) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public String[] getDirectedHeaderFieldList() throws RemoteException {
            return null;
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public void setCompressLevel(int level) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderService
        public int getCompressLevel() throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements ILoaderService {
        static final int TRANSACTION_addDirectedApp = 8;
        static final int TRANSACTION_addDirectedHeaderField = 18;
        static final int TRANSACTION_addDirectedHost = 13;
        static final int TRANSACTION_getCompressLevel = 24;
        static final int TRANSACTION_getDirectedAppList = 12;
        static final int TRANSACTION_getDirectedHeaderFieldList = 22;
        static final int TRANSACTION_getDirectedHostList = 17;
        static final int TRANSACTION_getSavingState = 4;
        static final int TRANSACTION_getTunnelState = 3;
        static final int TRANSACTION_isAppDirected = 11;
        static final int TRANSACTION_isHeaderFieldDirected = 21;
        static final int TRANSACTION_isHostDirected = 16;
        static final int TRANSACTION_launchOperaMAX = 7;
        static final int TRANSACTION_registerStateListener = 5;
        static final int TRANSACTION_removeAllDirectedApps = 10;
        static final int TRANSACTION_removeAllDirectedHeaderFields = 20;
        static final int TRANSACTION_removeAllDirectedHosts = 15;
        static final int TRANSACTION_removeDirectedApp = 9;
        static final int TRANSACTION_removeDirectedHeaderField = 19;
        static final int TRANSACTION_removeDirectedHost = 14;
        static final int TRANSACTION_setCompressLevel = 23;
        static final int TRANSACTION_startSaving = 1;
        static final int TRANSACTION_stopSaving = 2;
        static final int TRANSACTION_unregisterStateListener = 6;

        public Stub() {
            attachInterface(this, ILoaderService.DESCRIPTOR);
        }

        public static ILoaderService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILoaderService.DESCRIPTOR);
            if (iin != null && (iin instanceof ILoaderService)) {
                return (ILoaderService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ILoaderService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILoaderService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    startSaving();
                    reply.writeNoException();
                    return true;
                case 2:
                    stopSaving();
                    reply.writeNoException();
                    return true;
                case 3:
                    int _result = getTunnelState();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 4:
                    int _result2 = getSavingState();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 5:
                    ILoaderStateListener _arg0 = ILoaderStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStateListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 6:
                    ILoaderStateListener _arg02 = ILoaderStateListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStateListener(_arg02);
                    reply.writeNoException();
                    return true;
                case 7:
                    launchOperaMAX();
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    addDirectedApp(_arg03);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    removeDirectedApp(_arg04);
                    reply.writeNoException();
                    return true;
                case 10:
                    removeAllDirectedApps();
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = isAppDirected(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 12:
                    String[] _result4 = getDirectedAppList();
                    reply.writeNoException();
                    reply.writeStringArray(_result4);
                    return true;
                case 13:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    addDirectedHost(_arg06);
                    reply.writeNoException();
                    return true;
                case 14:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    removeDirectedHost(_arg07);
                    reply.writeNoException();
                    return true;
                case 15:
                    removeAllDirectedHosts();
                    reply.writeNoException();
                    return true;
                case 16:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result5 = isHostDirected(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 17:
                    String[] _result6 = getDirectedHostList();
                    reply.writeNoException();
                    reply.writeStringArray(_result6);
                    return true;
                case 18:
                    String _arg09 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    addDirectedHeaderField(_arg09, _arg1);
                    reply.writeNoException();
                    return true;
                case 19:
                    String _arg010 = data.readString();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    removeDirectedHeaderField(_arg010, _arg12);
                    reply.writeNoException();
                    return true;
                case 20:
                    removeAllDirectedHeaderFields();
                    reply.writeNoException();
                    return true;
                case 21:
                    String _arg011 = data.readString();
                    String _arg13 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = isHeaderFieldDirected(_arg011, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 22:
                    String[] _result8 = getDirectedHeaderFieldList();
                    reply.writeNoException();
                    reply.writeStringArray(_result8);
                    return true;
                case 23:
                    int _arg012 = data.readInt();
                    data.enforceNoDataAvail();
                    setCompressLevel(_arg012);
                    reply.writeNoException();
                    return true;
                case TRANSACTION_getCompressLevel /* 24 */:
                    int _result9 = getCompressLevel();
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements ILoaderService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILoaderService.DESCRIPTOR;
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void startSaving() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void stopSaving() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public int getTunnelState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public int getSavingState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void registerStateListener(ILoaderStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void unregisterStateListener(ILoaderStateListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void launchOperaMAX() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void addDirectedApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeDirectedApp(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeAllDirectedApps() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public boolean isAppDirected(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public String[] getDirectedAppList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void addDirectedHost(String host) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(host);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeDirectedHost(String host) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(host);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeAllDirectedHosts() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public boolean isHostDirected(String host) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(host);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public String[] getDirectedHostList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void addDirectedHeaderField(String key, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(value);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeDirectedHeaderField(String key, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(value);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void removeAllDirectedHeaderFields() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public boolean isHeaderFieldDirected(String key, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeString(key);
                    _data.writeString(value);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public String[] getDirectedHeaderFieldList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public void setCompressLevel(int level) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    _data.writeInt(level);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderService
            public int getCompressLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ILoaderService.DESCRIPTOR);
                    this.mRemote.transact(Stub.TRANSACTION_getCompressLevel, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
