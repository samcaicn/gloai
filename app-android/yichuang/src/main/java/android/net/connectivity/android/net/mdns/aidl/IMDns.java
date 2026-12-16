package android.net.connectivity.android.net.mdns.aidl;

import android.net.ProxyInfo;
import android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IMDns extends IInterface {
    public static final String DESCRIPTOR = "android$net$mdns$aidl$IMDns".replace('$', '.');
    public static final String HASH = "ae4cfe565d66acc7d816aabd0dfab991e64031ab";
    public static final int VERSION = 1;

    void discover(DiscoveryInfo discoveryInfo) throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    void getServiceAddress(GetAddressInfo getAddressInfo) throws RemoteException;

    void registerEventListener(IMDnsEventListener iMDnsEventListener) throws RemoteException;

    void registerService(RegistrationInfo registrationInfo) throws RemoteException;

    void resolve(ResolutionInfo resolutionInfo) throws RemoteException;

    void startDaemon() throws RemoteException;

    void stopDaemon() throws RemoteException;

    void stopOperation(int i) throws RemoteException;

    void unregisterEventListener(IMDnsEventListener iMDnsEventListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IMDns {
        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void startDaemon() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void stopDaemon() throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void registerService(RegistrationInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void discover(DiscoveryInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void resolve(ResolutionInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void getServiceAddress(GetAddressInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void stopOperation(int id) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void registerEventListener(IMDnsEventListener listener) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public void unregisterEventListener(IMDnsEventListener listener) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
        public String getInterfaceHash() {
            return ProxyInfo.LOCAL_EXCL_LIST;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IMDns {
        static final int TRANSACTION_discover = 4;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_getServiceAddress = 6;
        static final int TRANSACTION_registerEventListener = 8;
        static final int TRANSACTION_registerService = 3;
        static final int TRANSACTION_resolve = 5;
        static final int TRANSACTION_startDaemon = 1;
        static final int TRANSACTION_stopDaemon = 2;
        static final int TRANSACTION_stopOperation = 7;
        static final int TRANSACTION_unregisterEventListener = 9;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IMDns asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IMDns)) {
                return (IMDns) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String descriptor = DESCRIPTOR;
            if (code >= 1 && code <= TRANSACTION_getInterfaceVersion) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == TRANSACTION_getInterfaceVersion) {
                reply.writeNoException();
                reply.writeInt(getInterfaceVersion());
                return true;
            }
            if (code == TRANSACTION_getInterfaceHash) {
                reply.writeNoException();
                reply.writeString(getInterfaceHash());
                return true;
            }
            switch (code) {
                case 1:
                    startDaemon();
                    reply.writeNoException();
                    return true;
                case 2:
                    stopDaemon();
                    reply.writeNoException();
                    return true;
                case 3:
                    RegistrationInfo _arg0 = (RegistrationInfo) data.readTypedObject(RegistrationInfo.CREATOR);
                    registerService(_arg0);
                    reply.writeNoException();
                    return true;
                case 4:
                    DiscoveryInfo _arg02 = (DiscoveryInfo) data.readTypedObject(DiscoveryInfo.CREATOR);
                    discover(_arg02);
                    reply.writeNoException();
                    return true;
                case 5:
                    ResolutionInfo _arg03 = (ResolutionInfo) data.readTypedObject(ResolutionInfo.CREATOR);
                    resolve(_arg03);
                    reply.writeNoException();
                    return true;
                case 6:
                    GetAddressInfo _arg04 = (GetAddressInfo) data.readTypedObject(GetAddressInfo.CREATOR);
                    getServiceAddress(_arg04);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    stopOperation(_arg05);
                    reply.writeNoException();
                    return true;
                case 8:
                    IMDnsEventListener _arg06 = IMDnsEventListener.Stub.asInterface(data.readStrongBinder());
                    registerEventListener(_arg06);
                    reply.writeNoException();
                    return true;
                case 9:
                    IMDnsEventListener _arg07 = IMDnsEventListener.Stub.asInterface(data.readStrongBinder());
                    unregisterEventListener(_arg07);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements IMDns {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void startDaemon() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method startDaemon is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void stopDaemon() throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method stopDaemon is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void registerService(RegistrationInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method registerService is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void discover(DiscoveryInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method discover is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void resolve(ResolutionInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method resolve is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void getServiceAddress(GetAddressInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getServiceAddress is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void stopOperation(int id) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(id);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method stopOperation is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void registerEventListener(IMDnsEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method registerEventListener is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public void unregisterEventListener(IMDnsEventListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method unregisterEventListener is unimplemented.");
                    }
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain();
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceVersion, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDns
            public synchronized String getInterfaceHash() throws RemoteException {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel data = Parcel.obtain();
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, data, reply, 0);
                        reply.readException();
                        this.mCachedHash = reply.readString();
                        reply.recycle();
                        data.recycle();
                    } catch (Throwable th) {
                        reply.recycle();
                        data.recycle();
                        throw th;
                    }
                }
                return this.mCachedHash;
            }
        }
    }
}
