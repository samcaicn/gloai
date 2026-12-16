package android.net.connectivity.android.net.nsd;

import android.net.connectivity.android.net.nsd.IOffloadEngine;
import android.net.nsd.DiscoveryRequest;
import android.net.nsd.NsdServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INsdServiceConnector extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.nsd.INsdServiceConnector";

    void discoverServices(int i, DiscoveryRequest discoveryRequest) throws RemoteException;

    void registerOffloadEngine(String str, IOffloadEngine iOffloadEngine, long j, long j2) throws RemoteException;

    void registerService(int i, AdvertisingRequest advertisingRequest) throws RemoteException;

    void registerServiceInfoCallback(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void resolveService(int i, NsdServiceInfo nsdServiceInfo) throws RemoteException;

    void startDaemon() throws RemoteException;

    void stopDiscovery(int i) throws RemoteException;

    void stopResolution(int i) throws RemoteException;

    void unregisterOffloadEngine(IOffloadEngine iOffloadEngine) throws RemoteException;

    void unregisterService(int i) throws RemoteException;

    void unregisterServiceInfoCallback(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INsdServiceConnector {
        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void registerService(int listenerKey, AdvertisingRequest advertisingRequest) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void unregisterService(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void discoverServices(int listenerKey, DiscoveryRequest discoveryRequest) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void stopDiscovery(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void resolveService(int listenerKey, NsdServiceInfo serviceInfo) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void startDaemon() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void stopResolution(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void registerServiceInfoCallback(int listenerKey, NsdServiceInfo serviceInfo) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void unregisterServiceInfoCallback(int listenerKey) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void registerOffloadEngine(String ifaceName, IOffloadEngine cb, long offloadCapabilities, long offloadType) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
        public void unregisterOffloadEngine(IOffloadEngine cb) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INsdServiceConnector {
        static final int TRANSACTION_discoverServices = 3;
        static final int TRANSACTION_registerOffloadEngine = 10;
        static final int TRANSACTION_registerService = 1;
        static final int TRANSACTION_registerServiceInfoCallback = 8;
        static final int TRANSACTION_resolveService = 5;
        static final int TRANSACTION_startDaemon = 6;
        static final int TRANSACTION_stopDiscovery = 4;
        static final int TRANSACTION_stopResolution = 7;
        static final int TRANSACTION_unregisterOffloadEngine = 11;
        static final int TRANSACTION_unregisterService = 2;
        static final int TRANSACTION_unregisterServiceInfoCallback = 9;

        public Stub() {
            attachInterface(this, INsdServiceConnector.DESCRIPTOR);
        }

        public static INsdServiceConnector asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INsdServiceConnector.DESCRIPTOR);
            if (iin != null && (iin instanceof INsdServiceConnector)) {
                return (INsdServiceConnector) iin;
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
                    return "registerService";
                case 2:
                    return "unregisterService";
                case 3:
                    return "discoverServices";
                case 4:
                    return "stopDiscovery";
                case 5:
                    return "resolveService";
                case 6:
                    return "startDaemon";
                case 7:
                    return "stopResolution";
                case 8:
                    return "registerServiceInfoCallback";
                case 9:
                    return "unregisterServiceInfoCallback";
                case 10:
                    return "registerOffloadEngine";
                case 11:
                    return "unregisterOffloadEngine";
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
                data.enforceInterface(INsdServiceConnector.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INsdServiceConnector.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    AdvertisingRequest _arg1 = (AdvertisingRequest) data.readTypedObject(AdvertisingRequest.CREATOR);
                    data.enforceNoDataAvail();
                    registerService(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterService(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    DiscoveryRequest _arg12 = (DiscoveryRequest) data.readTypedObject(DiscoveryRequest.CREATOR);
                    data.enforceNoDataAvail();
                    discoverServices(_arg03, _arg12);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    stopDiscovery(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    NsdServiceInfo _arg13 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    resolveService(_arg05, _arg13);
                    reply.writeNoException();
                    return true;
                case 6:
                    startDaemon();
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    stopResolution(_arg06);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg07 = data.readInt();
                    NsdServiceInfo _arg14 = (NsdServiceInfo) data.readTypedObject(NsdServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    registerServiceInfoCallback(_arg07, _arg14);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    unregisterServiceInfoCallback(_arg08);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg09 = data.readString();
                    IOffloadEngine _arg15 = IOffloadEngine.Stub.asInterface(data.readStrongBinder());
                    long _arg2 = data.readLong();
                    long _arg3 = data.readLong();
                    data.enforceNoDataAvail();
                    registerOffloadEngine(_arg09, _arg15, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 11:
                    IOffloadEngine _arg010 = IOffloadEngine.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterOffloadEngine(_arg010);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INsdServiceConnector {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INsdServiceConnector.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void registerService(int listenerKey, AdvertisingRequest advertisingRequest) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(advertisingRequest, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void unregisterService(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void discoverServices(int listenerKey, DiscoveryRequest discoveryRequest) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(discoveryRequest, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void stopDiscovery(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void resolveService(int listenerKey, NsdServiceInfo serviceInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(serviceInfo, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void startDaemon() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void stopResolution(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void registerServiceInfoCallback(int listenerKey, NsdServiceInfo serviceInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    _data.writeTypedObject(serviceInfo, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void unregisterServiceInfoCallback(int listenerKey) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeInt(listenerKey);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void registerOffloadEngine(String ifaceName, IOffloadEngine cb, long offloadCapabilities, long offloadType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeString(ifaceName);
                    _data.writeStrongInterface(cb);
                    _data.writeLong(offloadCapabilities);
                    _data.writeLong(offloadType);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.INsdServiceConnector
            public void unregisterOffloadEngine(IOffloadEngine cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INsdServiceConnector.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 10;
        }
    }
}
