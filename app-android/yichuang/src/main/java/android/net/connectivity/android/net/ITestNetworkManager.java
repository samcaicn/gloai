package android.net.connectivity.android.net;

import android.net.LinkAddress;
import android.net.LinkProperties;
import android.net.TestNetworkInterface;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface ITestNetworkManager extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.ITestNetworkManager";

    TestNetworkInterface createInterface(boolean z, boolean z2, boolean z3, boolean z4, LinkAddress[] linkAddressArr, String str) throws RemoteException;

    void setCarrierEnabled(TestNetworkInterface testNetworkInterface, boolean z) throws RemoteException;

    void setupTestNetwork(String str, LinkProperties linkProperties, boolean z, int[] iArr, IBinder iBinder) throws RemoteException;

    void teardownTestNetwork(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements ITestNetworkManager {
        @Override // android.net.connectivity.android.net.ITestNetworkManager
        public TestNetworkInterface createInterface(boolean isTun, boolean hasCarrier, boolean bringUp, boolean disableIpv6ProvisioningDelay, LinkAddress[] addrs, String iface) throws RemoteException {
            return null;
        }

        @Override // android.net.connectivity.android.net.ITestNetworkManager
        public void setCarrierEnabled(TestNetworkInterface iface, boolean enabled) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ITestNetworkManager
        public void setupTestNetwork(String iface, LinkProperties lp, boolean isMetered, int[] administratorUids, IBinder binder) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.ITestNetworkManager
        public void teardownTestNetwork(int netId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements ITestNetworkManager {
        static final int TRANSACTION_createInterface = 1;
        static final int TRANSACTION_setCarrierEnabled = 2;
        static final int TRANSACTION_setupTestNetwork = 3;
        static final int TRANSACTION_teardownTestNetwork = 4;

        public Stub() {
            attachInterface(this, ITestNetworkManager.DESCRIPTOR);
        }

        public static ITestNetworkManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITestNetworkManager.DESCRIPTOR);
            if (iin != null && (iin instanceof ITestNetworkManager)) {
                return (ITestNetworkManager) iin;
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
                    return "createInterface";
                case 2:
                    return "setCarrierEnabled";
                case 3:
                    return "setupTestNetwork";
                case 4:
                    return "teardownTestNetwork";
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
                data.enforceInterface(ITestNetworkManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITestNetworkManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    boolean _arg1 = data.readBoolean();
                    boolean _arg2 = data.readBoolean();
                    boolean _arg3 = data.readBoolean();
                    LinkAddress[] _arg4 = (LinkAddress[]) data.createTypedArray(LinkAddress.CREATOR);
                    String _arg5 = data.readString();
                    TestNetworkInterface _result = createInterface(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    TestNetworkInterface _arg02 = (TestNetworkInterface) data.readTypedObject(TestNetworkInterface.CREATOR);
                    boolean _arg12 = data.readBoolean();
                    setCarrierEnabled(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    LinkProperties _arg13 = (LinkProperties) data.readTypedObject(LinkProperties.CREATOR);
                    boolean _arg22 = data.readBoolean();
                    int[] _arg32 = data.createIntArray();
                    IBinder _arg42 = data.readStrongBinder();
                    setupTestNetwork(_arg03, _arg13, _arg22, _arg32, _arg42);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    teardownTestNetwork(_arg04);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public static class Proxy implements ITestNetworkManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITestNetworkManager.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.ITestNetworkManager
            public TestNetworkInterface createInterface(boolean isTun, boolean hasCarrier, boolean bringUp, boolean disableIpv6ProvisioningDelay, LinkAddress[] addrs, String iface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITestNetworkManager.DESCRIPTOR);
                    _data.writeBoolean(isTun);
                    _data.writeBoolean(hasCarrier);
                    _data.writeBoolean(bringUp);
                    _data.writeBoolean(disableIpv6ProvisioningDelay);
                    _data.writeTypedArray(addrs, 0);
                    _data.writeString(iface);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    TestNetworkInterface _result = (TestNetworkInterface) _reply.readTypedObject(TestNetworkInterface.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ITestNetworkManager
            public void setCarrierEnabled(TestNetworkInterface iface, boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITestNetworkManager.DESCRIPTOR);
                    _data.writeTypedObject(iface, 0);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ITestNetworkManager
            public void setupTestNetwork(String iface, LinkProperties lp, boolean isMetered, int[] administratorUids, IBinder binder) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITestNetworkManager.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeTypedObject(lp, 0);
                    _data.writeBoolean(isMetered);
                    _data.writeIntArray(administratorUids);
                    _data.writeStrongBinder(binder);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.ITestNetworkManager
            public void teardownTestNetwork(int netId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITestNetworkManager.DESCRIPTOR);
                    _data.writeInt(netId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
