package android.net;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INetworkStatsSession extends IInterface {
    void close() throws RemoteException;

    NetworkStats getDeviceSummaryForNetwork(NetworkTemplate networkTemplate, long j, long j2) throws RemoteException;

    NetworkStatsHistory getHistoryForNetwork(NetworkTemplate networkTemplate, int i) throws RemoteException;

    NetworkStatsHistory getHistoryForUid(NetworkTemplate networkTemplate, int i, int i2, int i3, int i4) throws RemoteException;

    NetworkStatsHistory getHistoryIntervalForNetwork(NetworkTemplate networkTemplate, int i, long j, long j2) throws RemoteException;

    NetworkStatsHistory getHistoryIntervalForUid(NetworkTemplate networkTemplate, int i, int i2, int i3, int i4, long j, long j2) throws RemoteException;

    int[] getRelevantUids() throws RemoteException;

    NetworkStats getSummaryForAllUid(NetworkTemplate networkTemplate, long j, long j2, boolean z) throws RemoteException;

    NetworkStats getSummaryForNetwork(NetworkTemplate networkTemplate, long j, long j2) throws RemoteException;

    NetworkStats getTaggedSummaryForAllUid(NetworkTemplate networkTemplate, long j, long j2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INetworkStatsSession {
        @Override // android.net.INetworkStatsSession
        public NetworkStats getDeviceSummaryForNetwork(NetworkTemplate template, long start, long end) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStats getSummaryForNetwork(NetworkTemplate template, long start, long end) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStatsHistory getHistoryForNetwork(NetworkTemplate template, int fields) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStatsHistory getHistoryIntervalForNetwork(NetworkTemplate template, int fields, long start, long end) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStats getSummaryForAllUid(NetworkTemplate template, long start, long end, boolean includeTags) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStats getTaggedSummaryForAllUid(NetworkTemplate template, long start, long end) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStatsHistory getHistoryForUid(NetworkTemplate template, int uid, int set, int tag, int fields) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public NetworkStatsHistory getHistoryIntervalForUid(NetworkTemplate template, int uid, int set, int tag, int fields, long start, long end) throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public int[] getRelevantUids() throws RemoteException {
            return null;
        }

        @Override // android.net.INetworkStatsSession
        public void close() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INetworkStatsSession {
        public static final String DESCRIPTOR = "android.net.INetworkStatsSession";
        static final int TRANSACTION_close = 10;
        static final int TRANSACTION_getDeviceSummaryForNetwork = 1;
        static final int TRANSACTION_getHistoryForNetwork = 3;
        static final int TRANSACTION_getHistoryForUid = 7;
        static final int TRANSACTION_getHistoryIntervalForNetwork = 4;
        static final int TRANSACTION_getHistoryIntervalForUid = 8;
        static final int TRANSACTION_getRelevantUids = 9;
        static final int TRANSACTION_getSummaryForAllUid = 5;
        static final int TRANSACTION_getSummaryForNetwork = 2;
        static final int TRANSACTION_getTaggedSummaryForAllUid = 6;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static INetworkStatsSession asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkStatsSession)) {
                return (INetworkStatsSession) iin;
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
                    return "getDeviceSummaryForNetwork";
                case 2:
                    return "getSummaryForNetwork";
                case 3:
                    return "getHistoryForNetwork";
                case 4:
                    return "getHistoryIntervalForNetwork";
                case 5:
                    return "getSummaryForAllUid";
                case 6:
                    return "getTaggedSummaryForAllUid";
                case 7:
                    return "getHistoryForUid";
                case 8:
                    return "getHistoryIntervalForUid";
                case 9:
                    return "getRelevantUids";
                case 10:
                    return "close";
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
                    NetworkTemplate _arg0 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    long _arg1 = data.readLong();
                    long _arg2 = data.readLong();
                    data.enforceNoDataAvail();
                    NetworkStats _result = getDeviceSummaryForNetwork(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    NetworkTemplate _arg02 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    long _arg12 = data.readLong();
                    long _arg22 = data.readLong();
                    data.enforceNoDataAvail();
                    NetworkStats _result2 = getSummaryForNetwork(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    NetworkTemplate _arg03 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    NetworkStatsHistory _result3 = getHistoryForNetwork(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    NetworkTemplate _arg04 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    int _arg14 = data.readInt();
                    long _arg23 = data.readLong();
                    long _arg3 = data.readLong();
                    data.enforceNoDataAvail();
                    NetworkStatsHistory _result4 = getHistoryIntervalForNetwork(_arg04, _arg14, _arg23, _arg3);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                case 5:
                    NetworkTemplate _arg05 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    long _arg15 = data.readLong();
                    long _arg24 = data.readLong();
                    boolean _arg32 = data.readBoolean();
                    data.enforceNoDataAvail();
                    NetworkStats _result5 = getSummaryForAllUid(_arg05, _arg15, _arg24, _arg32);
                    reply.writeNoException();
                    reply.writeTypedObject(_result5, 1);
                    return true;
                case 6:
                    NetworkTemplate _arg06 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    long _arg16 = data.readLong();
                    long _arg25 = data.readLong();
                    data.enforceNoDataAvail();
                    NetworkStats _result6 = getTaggedSummaryForAllUid(_arg06, _arg16, _arg25);
                    reply.writeNoException();
                    reply.writeTypedObject(_result6, 1);
                    return true;
                case 7:
                    NetworkTemplate _arg07 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    int _arg17 = data.readInt();
                    int _arg26 = data.readInt();
                    int _arg33 = data.readInt();
                    int _arg4 = data.readInt();
                    data.enforceNoDataAvail();
                    NetworkStatsHistory _result7 = getHistoryForUid(_arg07, _arg17, _arg26, _arg33, _arg4);
                    reply.writeNoException();
                    reply.writeTypedObject(_result7, 1);
                    return true;
                case 8:
                    NetworkTemplate _arg08 = (NetworkTemplate) data.readTypedObject(NetworkTemplate.CREATOR);
                    int _arg18 = data.readInt();
                    int _arg27 = data.readInt();
                    int _arg34 = data.readInt();
                    int _arg42 = data.readInt();
                    long _arg5 = data.readLong();
                    long _arg6 = data.readLong();
                    data.enforceNoDataAvail();
                    NetworkStatsHistory _result8 = getHistoryIntervalForUid(_arg08, _arg18, _arg27, _arg34, _arg42, _arg5, _arg6);
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 9:
                    int[] _result9 = getRelevantUids();
                    reply.writeNoException();
                    reply.writeIntArray(_result9);
                    return true;
                case 10:
                    close();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INetworkStatsSession {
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

            @Override // android.net.INetworkStatsSession
            public NetworkStats getDeviceSummaryForNetwork(NetworkTemplate template, long start, long end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStats getSummaryForNetwork(NetworkTemplate template, long start, long end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStatsHistory getHistoryForNetwork(NetworkTemplate template, int fields) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeInt(fields);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    NetworkStatsHistory _result = (NetworkStatsHistory) _reply.readTypedObject(NetworkStatsHistory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStatsHistory getHistoryIntervalForNetwork(NetworkTemplate template, int fields, long start, long end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeInt(fields);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    NetworkStatsHistory _result = (NetworkStatsHistory) _reply.readTypedObject(NetworkStatsHistory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStats getSummaryForAllUid(NetworkTemplate template, long start, long end, boolean includeTags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    _data.writeBoolean(includeTags);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStats getTaggedSummaryForAllUid(NetworkTemplate template, long start, long end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    NetworkStats _result = (NetworkStats) _reply.readTypedObject(NetworkStats.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStatsHistory getHistoryForUid(NetworkTemplate template, int uid, int set, int tag, int fields) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeInt(uid);
                    _data.writeInt(set);
                    _data.writeInt(tag);
                    _data.writeInt(fields);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    NetworkStatsHistory _result = (NetworkStatsHistory) _reply.readTypedObject(NetworkStatsHistory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public NetworkStatsHistory getHistoryIntervalForUid(NetworkTemplate template, int uid, int set, int tag, int fields, long start, long end) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeTypedObject(template, 0);
                    _data.writeInt(uid);
                    _data.writeInt(set);
                    _data.writeInt(tag);
                    _data.writeInt(fields);
                    _data.writeLong(start);
                    _data.writeLong(end);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    NetworkStatsHistory _result = (NetworkStatsHistory) _reply.readTypedObject(NetworkStatsHistory.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public int[] getRelevantUids() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    int[] _result = _reply.createIntArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkStatsSession
            public void close() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 9;
        }
    }
}
