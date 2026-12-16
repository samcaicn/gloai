package android.net;

import android.net.INetworkStatsSession;
import android.net.connectivity.android.net.netstats.IUsageCallback;
import android.net.netstats.provider.INetworkStatsProvider;
import android.net.netstats.provider.INetworkStatsProviderCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INetworkStatsService extends IInterface {
    void advisePersistThreshold(long j) throws RemoteException;

    void clearTrafficStatsRateLimitCaches() throws RemoteException;

    void forceUpdate() throws RemoteException;

    NetworkStats getDataLayerSnapshotForUid(int i) throws RemoteException;

    long getIfaceStats(String str, int i) throws RemoteException;

    String[] getMobileIfaces() throws RemoteException;

    long getTotalStats(int i) throws RemoteException;

    long getUidStats(int i, int i2) throws RemoteException;

    NetworkStats getUidStatsForTransport(int i) throws RemoteException;

    void incrementOperationCount(int i, int i2, int i3) throws RemoteException;

    void noteUidForeground(int i, boolean z) throws RemoteException;

    void notifyNetworkStatus(Network[] networkArr, NetworkStateSnapshot[] networkStateSnapshotArr, String str, UnderlyingNetworkInfo[] underlyingNetworkInfoArr) throws RemoteException;

    INetworkStatsSession openSession() throws RemoteException;

    INetworkStatsSession openSessionForUsageStats(int i, String str) throws RemoteException;

    INetworkStatsProviderCallback registerNetworkStatsProvider(String str, INetworkStatsProvider iNetworkStatsProvider) throws RemoteException;

    DataUsageRequest registerUsageCallback(String str, DataUsageRequest dataUsageRequest, IUsageCallback iUsageCallback) throws RemoteException;

    void setStatsProviderWarningAndLimitAsync(String str, long j, long j2) throws RemoteException;

    void unregisterUsageRequest(DataUsageRequest dataUsageRequest) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INetworkStatsService {
        @Override // android.net.INetworkStatsService
        public INetworkStatsSession openSession() throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public INetworkStatsSession openSessionForUsageStats(int flags, String callingPackage) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public NetworkStats getDataLayerSnapshotForUid(int uid) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public NetworkStats getUidStatsForTransport(int transport) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public String[] getMobileIfaces() throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public void incrementOperationCount(int uid, int tag, int operationCount) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public void notifyNetworkStatus(Network[] defaultNetworks, NetworkStateSnapshot[] snapshots, String activeIface, UnderlyingNetworkInfo[] underlyingNetworkInfos) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public void forceUpdate() throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public DataUsageRequest registerUsageCallback(String callingPackage, DataUsageRequest request, IUsageCallback callback) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public void unregisterUsageRequest(DataUsageRequest request) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public long getUidStats(int uid, int type) throws RemoteException {
            return 0L;
        }

        @Override // android.net.INetworkStatsService
        public long getIfaceStats(String iface, int type) throws RemoteException {
            return 0L;
        }

        @Override // android.net.INetworkStatsService
        public long getTotalStats(int type) throws RemoteException {
            return 0L;
        }

        @Override // android.net.INetworkStatsService
        public INetworkStatsProviderCallback registerNetworkStatsProvider(String tag, INetworkStatsProvider provider) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsService
        public void noteUidForeground(int uid, boolean uidForeground) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public void advisePersistThreshold(long thresholdBytes) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public void setStatsProviderWarningAndLimitAsync(String iface, long warning, long limit) throws RemoteException {
        }

        @Override // android.net.INetworkStatsService
        public void clearTrafficStatsRateLimitCaches() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INetworkStatsService {
        public static final String DESCRIPTOR = "android.net.INetworkStatsService";
        static final int TRANSACTION_advisePersistThreshold = 16;
        static final int TRANSACTION_clearTrafficStatsRateLimitCaches = 18;
        static final int TRANSACTION_forceUpdate = 8;
        static final int TRANSACTION_getDataLayerSnapshotForUid = 3;
        static final int TRANSACTION_getIfaceStats = 12;
        static final int TRANSACTION_getMobileIfaces = 5;
        static final int TRANSACTION_getTotalStats = 13;
        static final int TRANSACTION_getUidStats = 11;
        static final int TRANSACTION_getUidStatsForTransport = 4;
        static final int TRANSACTION_incrementOperationCount = 6;
        static final int TRANSACTION_noteUidForeground = 15;
        static final int TRANSACTION_notifyNetworkStatus = 7;
        static final int TRANSACTION_openSession = 1;
        static final int TRANSACTION_openSessionForUsageStats = 2;
        static final int TRANSACTION_registerNetworkStatsProvider = 14;
        static final int TRANSACTION_registerUsageCallback = 9;
        static final int TRANSACTION_setStatsProviderWarningAndLimitAsync = 17;
        static final int TRANSACTION_unregisterUsageRequest = 10;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static INetworkStatsService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkStatsService)) {
                return (INetworkStatsService) iin;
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
                    return "openSession";
                case 2:
                    return "openSessionForUsageStats";
                case 3:
                    return "getDataLayerSnapshotForUid";
                case 4:
                    return "getUidStatsForTransport";
                case 5:
                    return "getMobileIfaces";
                case 6:
                    return "incrementOperationCount";
                case 7:
                    return "notifyNetworkStatus";
                case 8:
                    return "forceUpdate";
                case 9:
                    return "registerUsageCallback";
                case 10:
                    return "unregisterUsageRequest";
                case 11:
                    return "getUidStats";
                case 12:
                    return "getIfaceStats";
                case 13:
                    return "getTotalStats";
                case 14:
                    return "registerNetworkStatsProvider";
                case 15:
                    return "noteUidForeground";
                case 16:
                    return "advisePersistThreshold";
                case 17:
                    return "setStatsProviderWarningAndLimitAsync";
                case 18:
                    return "clearTrafficStatsRateLimitCaches";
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
                data.enforceInterface(DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    INetworkStatsSession _result = openSession();
                    reply.writeNoException();
                    reply.writeStrongInterface(_result);
                    return true;
                case 2:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    INetworkStatsSession _result2 = openSessionForUsageStats(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result2);
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    NetworkStats _result3 = getDataLayerSnapshotForUid(_arg02);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    NetworkStats _result4 = getUidStatsForTransport(_arg03);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    String[] _result5 = getMobileIfaces();
                    reply.writeNoException();
                    reply.writeStringArray(_result5);
                    return true;
                case 6:
                    int _arg04 = data.readInt();
                    int _arg12 = data.readInt();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    incrementOperationCount(_arg04, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 7:
                    Network[] _arg05 = (Network[]) data.createTypedArray(Network.CREATOR);
                    NetworkStateSnapshot[] _arg13 = (NetworkStateSnapshot[]) data.createTypedArray(NetworkStateSnapshot.CREATOR);
                    String _arg22 = data.readString();
                    UnderlyingNetworkInfo[] _arg3 = (UnderlyingNetworkInfo[]) data.createTypedArray(UnderlyingNetworkInfo.CREATOR);
                    data.enforceNoDataAvail();
                    notifyNetworkStatus(_arg05, _arg13, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 8:
                    forceUpdate();
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg06 = data.readString();
                    DataUsageRequest _arg14 = (DataUsageRequest) data.readTypedObject(DataUsageRequest.CREATOR);
                    IUsageCallback _arg23 = IUsageCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    DataUsageRequest _result6 = registerUsageCallback(_arg06, _arg14, _arg23);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 10:
                    DataUsageRequest _arg07 = (DataUsageRequest) data.readTypedObject(DataUsageRequest.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterUsageRequest(_arg07);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg08 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result7 = getUidStats(_arg08, _arg15);
                    reply.writeNoException();
                    reply.writeLong(_result7);
                    return true;
                case 12:
                    String _arg09 = data.readString();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result8 = getIfaceStats(_arg09, _arg16);
                    reply.writeNoException();
                    reply.writeLong(_result8);
                    return true;
                case 13:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result9 = getTotalStats(_arg010);
                    reply.writeNoException();
                    reply.writeLong(_result9);
                    return true;
                case 14:
                    String _arg011 = data.readString();
                    INetworkStatsProvider _arg17 = INetworkStatsProvider.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    INetworkStatsProviderCallback _result10 = registerNetworkStatsProvider(_arg011, _arg17);
                    reply.writeNoException();
                    reply.writeStrongInterface(_result10);
                    return true;
                case 15:
                    int _arg012 = data.readInt();
                    boolean _arg18 = data.readBoolean();
                    data.enforceNoDataAvail();
                    noteUidForeground(_arg012, _arg18);
                    reply.writeNoException();
                    return true;
                case 16:
                    long _arg013 = data.readLong();
                    data.enforceNoDataAvail();
                    advisePersistThreshold(_arg013);
                    reply.writeNoException();
                    return true;
                case 17:
                    String _arg014 = data.readString();
                    long _arg19 = data.readLong();
                    long _arg24 = data.readLong();
                    data.enforceNoDataAvail();
                    setStatsProviderWarningAndLimitAsync(_arg014, _arg19, _arg24);
                    reply.writeNoException();
                    return true;
                case 18:
                    clearTrafficStatsRateLimitCaches();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INetworkStatsService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return Stub.DESCRIPTOR;
            }

            @Override // android.net.INetworkStatsService
            public INetworkStatsSession openSession() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    INetworkStatsSession _result = INetworkStatsSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public INetworkStatsSession openSessionForUsageStats(int flags, String callingPackage) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(flags);
                    _data.writeString(callingPackage);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    INetworkStatsSession _result = INetworkStatsSession.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public NetworkStats getDataLayerSnapshotForUid(int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public NetworkStats getUidStatsForTransport(int transport) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(transport);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public String[] getMobileIfaces() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void incrementOperationCount(int uid, int tag, int operationCount) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(tag);
                    _data.writeInt(operationCount);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void notifyNetworkStatus(Network[] defaultNetworks, NetworkStateSnapshot[] snapshots, String activeIface, UnderlyingNetworkInfo[] underlyingNetworkInfos) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedArray(defaultNetworks, 0);
                    _data.writeTypedArray(snapshots, 0);
                    _data.writeString(activeIface);
                    _data.writeTypedArray(underlyingNetworkInfos, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void forceUpdate() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public DataUsageRequest registerUsageCallback(String callingPackage, DataUsageRequest request, IUsageCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(callingPackage);
                    _data.writeTypedObject(request, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    DataUsageRequest _result = (DataUsageRequest) _reply.readTypedObject(DataUsageRequest.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void unregisterUsageRequest(DataUsageRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public long getUidStats(int uid, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeInt(type);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public long getIfaceStats(String iface, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeInt(type);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public long getTotalStats(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public INetworkStatsProviderCallback registerNetworkStatsProvider(String tag, INetworkStatsProvider provider) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(tag);
                    _data.writeStrongInterface(provider);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    INetworkStatsProviderCallback _result = INetworkStatsProviderCallback.Stub.asInterface(_reply.readStrongBinder());
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void noteUidForeground(int uid, boolean uidForeground) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeInt(uid);
                    _data.writeBoolean(uidForeground);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void advisePersistThreshold(long thresholdBytes) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeLong(thresholdBytes);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void setStatsProviderWarningAndLimitAsync(String iface, long warning, long limit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeLong(warning);
                    _data.writeLong(limit);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsService
            public void clearTrafficStatsRateLimitCaches() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 17;
        }
    }
}
