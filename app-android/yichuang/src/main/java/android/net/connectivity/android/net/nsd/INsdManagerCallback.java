package android.net.connectivity.android.net.nsd;

import android.net.nsd.DiscoveryRequest;
import android.net.nsd.NsdServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INsdManagerCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.nsd.INsdManagerCallback";

    void onDiscoverServicesFailed(int i, int i2) throws RemoteException;

    void onDiscoverServicesStarted(int i, DiscoveryRequest discoveryRequest) throws RemoteException;

    void onRegisterServiceFailed(int i, int i2) throws RemoteException;

    void onRegisterServiceSucceeded(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void onResolveServiceFailed(int i, int i2) throws RemoteException;

    void onResolveServiceSucceeded(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void onServiceFound(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void onServiceInfoCallbackRegistrationFailed(int i, int i2) throws RemoteException;

    void onServiceInfoCallbackUnregistered(int i) throws RemoteException;

    void onServiceLost(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void onServiceUpdated(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void onServiceUpdatedLost(int i) throws RemoteException;

    void onStopDiscoveryFailed(int i, int i2) throws RemoteException;

    void onStopDiscoverySucceeded(int i) throws RemoteException;

    void onStopResolutionFailed(int i, int i2) throws RemoteException;

    void onStopResolutionSucceeded(int i) throws RemoteException;

    void onUnregisterServiceFailed(int i, int i2) throws RemoteException;

    void onUnregisterServiceSucceeded(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INsdManagerCallback {
        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onDiscoverServicesStarted(int listenerKey, DiscoveryRequest discoveryRequest) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onDiscoverServicesFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceFound(int listenerKey, NsdServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceLost(int listenerKey, NsdServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopDiscoveryFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopDiscoverySucceeded(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onRegisterServiceFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onRegisterServiceSucceeded(int listenerKey, NsdServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onUnregisterServiceFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onUnregisterServiceSucceeded(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onResolveServiceFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onResolveServiceSucceeded(int listenerKey, NsdServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopResolutionFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onStopResolutionSucceeded(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceInfoCallbackRegistrationFailed(int listenerKey, int error) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceUpdated(int listenerKey, NsdServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceUpdatedLost(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
        public void onServiceInfoCallbackUnregistered(int listenerKey) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INsdManagerCallback {
        static final int TRANSACTION_onDiscoverServicesFailed = 2;
        static final int TRANSACTION_onDiscoverServicesStarted = 1;
        static final int TRANSACTION_onRegisterServiceFailed = 7;
        static final int TRANSACTION_onRegisterServiceSucceeded = 8;
        static final int TRANSACTION_onResolveServiceFailed = 11;
        static final int TRANSACTION_onResolveServiceSucceeded = 12;
        static final int TRANSACTION_onServiceFound = 3;
        static final int TRANSACTION_onServiceInfoCallbackRegistrationFailed = 15;
        static final int TRANSACTION_onServiceInfoCallbackUnregistered = 18;
        static final int TRANSACTION_onServiceLost = 4;
        static final int TRANSACTION_onServiceUpdated = 16;
        static final int TRANSACTION_onServiceUpdatedLost = 17;
        static final int TRANSACTION_onStopDiscoveryFailed = 5;
        static final int TRANSACTION_onStopDiscoverySucceeded = 6;
        static final int TRANSACTION_onStopResolutionFailed = 13;
        static final int TRANSACTION_onStopResolutionSucceeded = 14;
        static final int TRANSACTION_onUnregisterServiceFailed = 9;
        static final int TRANSACTION_onUnregisterServiceSucceeded = 10;

        public Stub() {
            attachInterface(this, INsdManagerCallback.DESCRIPTOR);
        }

        public static INsdManagerCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INsdManagerCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INsdManagerCallback)) {
                return (INsdManagerCallback) iin;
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
                    return "onDiscoverServicesStarted";
                case 2:
                    return "onDiscoverServicesFailed";
                case 3:
                    return "onServiceFound";
                case 4:
                    return "onServiceLost";
                case 5:
                    return "onStopDiscoveryFailed";
                case 6:
                    return "onStopDiscoverySucceeded";
                case 7:
                    return "onRegisterServiceFailed";
                case 8:
                    return "onRegisterServiceSucceeded";
                case 9:
                    return "onUnregisterServiceFailed";
                case 10:
                    return "onUnregisterServiceSucceeded";
                case 11:
                    return "onResolveServiceFailed";
                case 12:
                    return "onResolveServiceSucceeded";
                case 13:
                    return "onStopResolutionFailed";
                case 14:
                    return "onStopResolutionSucceeded";
                case 15:
                    return "onServiceInfoCallbackRegistrationFailed";
                case 16:
                    return "onServiceUpdated";
                case 17:
                    return "onServiceUpdatedLost";
                case 18:
                    return "onServiceInfoCallbackUnregistered";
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
                data.enforceInterface(INsdManagerCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INsdManagerCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    DiscoveryRequest _arg1 = (DiscoveryRequest) data.readTypedObject(DiscoveryRequest.CREATOR);
                    data.enforceNoDataAvail();
                    onDiscoverServicesStarted(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onDiscoverServicesFailed(_arg02, _arg12);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    NsdServiceInfo _arg13 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onServiceFound(_arg03, _arg13);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    NsdServiceInfo _arg14 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onServiceLost(_arg04, _arg14);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopDiscoveryFailed(_arg05, _arg15);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopDiscoverySucceeded(_arg06);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    onRegisterServiceFailed(_arg07, _arg16);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    NsdServiceInfo _arg17 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onRegisterServiceSucceeded(_arg08, _arg17);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg18 = data.readInt();
                    data.enforceNoDataAvail();
                    onUnregisterServiceFailed(_arg09, _arg18);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    onUnregisterServiceSucceeded(_arg010);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    int _arg19 = data.readInt();
                    data.enforceNoDataAvail();
                    onResolveServiceFailed(_arg011, _arg19);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    NsdServiceInfo _arg110 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onResolveServiceSucceeded(_arg012, _arg110);
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    int _arg111 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopResolutionFailed(_arg013, _arg111);
                    return true;
                case 14:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopResolutionSucceeded(_arg014);
                    return true;
                case 15:
                    int _arg015 = data.readInt();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    onServiceInfoCallbackRegistrationFailed(_arg015, _arg112);
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    NsdServiceInfo _arg113 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onServiceUpdated(_arg016, _arg113);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    onServiceUpdatedLost(_arg017);
                    return true;
                case 18:
                    int _arg018 = data.readInt();
                    data.enforceNoDataAvail();
                    onServiceInfoCallbackUnregistered(_arg018);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INsdManagerCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INsdManagerCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onDiscoverServicesStarted(int listenerKey, DiscoveryRequest discoveryRequest) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(discoveryRequest, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onDiscoverServicesFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceFound(int listenerKey, NsdServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceLost(int listenerKey, NsdServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onStopDiscoveryFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onStopDiscoverySucceeded(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onRegisterServiceFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onRegisterServiceSucceeded(int listenerKey, NsdServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onUnregisterServiceFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onUnregisterServiceSucceeded(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onResolveServiceFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onResolveServiceSucceeded(int listenerKey, NsdServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onStopResolutionFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onStopResolutionSucceeded(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceInfoCallbackRegistrationFailed(int listenerKey, int error) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeInt(error);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceUpdated(int listenerKey, NsdServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceUpdatedLost(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdManagerCallback
            public void onServiceInfoCallbackUnregistered(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INsdManagerCallback.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(18, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 17;
        }
    }
}
