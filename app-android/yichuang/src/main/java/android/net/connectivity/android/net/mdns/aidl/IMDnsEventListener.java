package android.net.connectivity.android.net.mdns.aidl;

import android.net.ProxyInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IMDnsEventListener extends IInterface {
    public static final String DESCRIPTOR = "android$net$mdns$aidl$IMDnsEventListener".replace('$', '.');
    public static final String HASH = "ae4cfe565d66acc7d816aabd0dfab991e64031ab";
    public static final int SERVICE_DISCOVERY_FAILED = 602;
    public static final int SERVICE_FOUND = 603;
    public static final int SERVICE_GET_ADDR_FAILED = 611;
    public static final int SERVICE_GET_ADDR_SUCCESS = 612;
    public static final int SERVICE_LOST = 604;
    public static final int SERVICE_REGISTERED = 606;
    public static final int SERVICE_REGISTRATION_FAILED = 605;
    public static final int SERVICE_RESOLUTION_FAILED = 607;
    public static final int SERVICE_RESOLVED = 608;
    public static final int VERSION = 1;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    void onGettingServiceAddressStatus(GetAddressInfo getAddressInfo) throws RemoteException;

    void onServiceDiscoveryStatus(DiscoveryInfo discoveryInfo) throws RemoteException;

    void onServiceRegistrationStatus(RegistrationInfo registrationInfo) throws RemoteException;

    void onServiceResolutionStatus(ResolutionInfo resolutionInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IMDnsEventListener {
        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public void onServiceRegistrationStatus(RegistrationInfo status) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public void onServiceDiscoveryStatus(DiscoveryInfo status) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public void onServiceResolutionStatus(ResolutionInfo status) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public void onGettingServiceAddressStatus(GetAddressInfo status) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
        public String getInterfaceHash() {
            return ProxyInfo.LOCAL_EXCL_LIST;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IMDnsEventListener {
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_onGettingServiceAddressStatus = 4;
        static final int TRANSACTION_onServiceDiscoveryStatus = 2;
        static final int TRANSACTION_onServiceRegistrationStatus = 1;
        static final int TRANSACTION_onServiceResolutionStatus = 3;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IMDnsEventListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IMDnsEventListener)) {
                return (IMDnsEventListener) iin;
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
                    RegistrationInfo _arg0 = (RegistrationInfo) data.readTypedObject(RegistrationInfo.CREATOR);
                    onServiceRegistrationStatus(_arg0);
                    return true;
                case 2:
                    DiscoveryInfo _arg02 = (DiscoveryInfo) data.readTypedObject(DiscoveryInfo.CREATOR);
                    onServiceDiscoveryStatus(_arg02);
                    return true;
                case 3:
                    ResolutionInfo _arg03 = (ResolutionInfo) data.readTypedObject(ResolutionInfo.CREATOR);
                    onServiceResolutionStatus(_arg03);
                    return true;
                case 4:
                    GetAddressInfo _arg04 = (GetAddressInfo) data.readTypedObject(GetAddressInfo.CREATOR);
                    onGettingServiceAddressStatus(_arg04);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements IMDnsEventListener {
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

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
            public void onServiceRegistrationStatus(RegistrationInfo status) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(status, 0);
                    boolean _status = this.mRemote.transact(1, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method onServiceRegistrationStatus is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
            public void onServiceDiscoveryStatus(DiscoveryInfo status) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(status, 0);
                    boolean _status = this.mRemote.transact(2, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method onServiceDiscoveryStatus is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
            public void onServiceResolutionStatus(ResolutionInfo status) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(status, 0);
                    boolean _status = this.mRemote.transact(3, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method onServiceResolutionStatus is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
            public void onGettingServiceAddressStatus(GetAddressInfo status) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(status, 0);
                    boolean _status = this.mRemote.transact(4, _data, null, 1);
                    if (!_status) {
                        throw new RemoteException("Method onGettingServiceAddressStatus is unimplemented.");
                    }
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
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

            @Override // android.net.connectivity.android.net.mdns.aidl.IMDnsEventListener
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
