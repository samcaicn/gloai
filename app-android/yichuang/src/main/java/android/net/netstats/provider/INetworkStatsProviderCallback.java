package android.net.netstats.provider;

import android.net.NetworkStats;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INetworkStatsProviderCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.netstats.provider.INetworkStatsProviderCallback";

    void notifyAlertReached() throws RemoteException;

    void notifyLimitReached() throws RemoteException;

    void notifyStatsUpdated(int i, NetworkStats networkStats, NetworkStats networkStats2) throws RemoteException;

    void notifyWarningReached() throws RemoteException;

    void unregister() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INetworkStatsProviderCallback {
        @Override // android.net.netstats.provider.INetworkStatsProviderCallback
        public void notifyStatsUpdated(int token, NetworkStats ifaceStats, NetworkStats uidStats) throws RemoteException {
        }

        @Override // android.net.netstats.provider.INetworkStatsProviderCallback
        public void notifyAlertReached() throws RemoteException {
        }

        @Override // android.net.netstats.provider.INetworkStatsProviderCallback
        public void notifyWarningReached() throws RemoteException {
        }

        @Override // android.net.netstats.provider.INetworkStatsProviderCallback
        public void notifyLimitReached() throws RemoteException {
        }

        @Override // android.net.netstats.provider.INetworkStatsProviderCallback
        public void unregister() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INetworkStatsProviderCallback {
        static final int TRANSACTION_notifyAlertReached = 2;
        static final int TRANSACTION_notifyLimitReached = 4;
        static final int TRANSACTION_notifyStatsUpdated = 1;
        static final int TRANSACTION_notifyWarningReached = 3;
        static final int TRANSACTION_unregister = 5;

        public Stub() {
            attachInterface(this, INetworkStatsProviderCallback.DESCRIPTOR);
        }

        public static INetworkStatsProviderCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkStatsProviderCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkStatsProviderCallback)) {
                return (INetworkStatsProviderCallback) iin;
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
                    return "notifyStatsUpdated";
                case 2:
                    return "notifyAlertReached";
                case 3:
                    return "notifyWarningReached";
                case 4:
                    return "notifyLimitReached";
                case 5:
                    return "unregister";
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
                data.enforceInterface(INetworkStatsProviderCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkStatsProviderCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    NetworkStats _arg1 = (NetworkStats) data.readTypedObject(NetworkStats.CREATOR);
                    NetworkStats _arg2 = (NetworkStats) data.readTypedObject(NetworkStats.CREATOR);
                    data.enforceNoDataAvail();
                    notifyStatsUpdated(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    notifyAlertReached();
                    return true;
                case 3:
                    notifyWarningReached();
                    return true;
                case 4:
                    notifyLimitReached();
                    return true;
                case 5:
                    unregister();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INetworkStatsProviderCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkStatsProviderCallback.DESCRIPTOR;
            }

            @Override // android.net.netstats.provider.INetworkStatsProviderCallback
            public void notifyStatsUpdated(int token, NetworkStats ifaceStats, NetworkStats uidStats) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkStatsProviderCallback.DESCRIPTOR);
                    _data.writeInt(token);
                    _data.writeTypedObject(ifaceStats, 0);
                    _data.writeTypedObject(uidStats, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.netstats.provider.INetworkStatsProviderCallback
            public void notifyAlertReached() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkStatsProviderCallback.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.netstats.provider.INetworkStatsProviderCallback
            public void notifyWarningReached() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkStatsProviderCallback.DESCRIPTOR);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.netstats.provider.INetworkStatsProviderCallback
            public void notifyLimitReached() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkStatsProviderCallback.DESCRIPTOR);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.netstats.provider.INetworkStatsProviderCallback
            public void unregister() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkStatsProviderCallback.DESCRIPTOR);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 4;
        }
    }
}
