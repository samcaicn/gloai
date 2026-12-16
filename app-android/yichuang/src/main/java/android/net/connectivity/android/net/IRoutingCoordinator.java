package android.net.connectivity.android.net;

import android.net.RouteInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IRoutingCoordinator extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.IRoutingCoordinator";

    void addInterfaceForward(String str, String str2) throws RemoteException;

    void addInterfaceToNetwork(int i, String str) throws RemoteException;

    void addRoute(int i, RouteInfo routeInfo) throws RemoteException;

    void removeInterfaceForward(String str, String str2) throws RemoteException;

    void removeInterfaceFromNetwork(int i, String str) throws RemoteException;

    void removeRoute(int i, RouteInfo routeInfo) throws RemoteException;

    void updateRoute(int i, RouteInfo routeInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IRoutingCoordinator {
        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void addRoute(int netId, RouteInfo route) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void removeRoute(int netId, RouteInfo route) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void updateRoute(int netId, RouteInfo route) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void addInterfaceToNetwork(int netId, String iface) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void removeInterfaceFromNetwork(int netId, String iface) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void addInterfaceForward(String fromIface, String toIface) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IRoutingCoordinator
        public void removeInterfaceForward(String fromIface, String toIface) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IRoutingCoordinator {
        static final int TRANSACTION_addInterfaceForward = 6;
        static final int TRANSACTION_addInterfaceToNetwork = 4;
        static final int TRANSACTION_addRoute = 1;
        static final int TRANSACTION_removeInterfaceForward = 7;
        static final int TRANSACTION_removeInterfaceFromNetwork = 5;
        static final int TRANSACTION_removeRoute = 2;
        static final int TRANSACTION_updateRoute = 3;

        public Stub() {
            attachInterface(this, IRoutingCoordinator.DESCRIPTOR);
        }

        public static IRoutingCoordinator asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IRoutingCoordinator.DESCRIPTOR);
            if (iin != null && (iin instanceof IRoutingCoordinator)) {
                return (IRoutingCoordinator) iin;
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
                    return "addRoute";
                case 2:
                    return "removeRoute";
                case 3:
                    return "updateRoute";
                case 4:
                    return "addInterfaceToNetwork";
                case 5:
                    return "removeInterfaceFromNetwork";
                case 6:
                    return "addInterfaceForward";
                case 7:
                    return "removeInterfaceForward";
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
                data.enforceInterface(IRoutingCoordinator.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRoutingCoordinator.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    RouteInfo _arg1 = (RouteInfo) data.readTypedObject(RouteInfo.CREATOR);
                    addRoute(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    RouteInfo _arg12 = (RouteInfo) data.readTypedObject(RouteInfo.CREATOR);
                    removeRoute(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    RouteInfo _arg13 = (RouteInfo) data.readTypedObject(RouteInfo.CREATOR);
                    updateRoute(_arg03, _arg13);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    String _arg14 = data.readString();
                    addInterfaceToNetwork(_arg04, _arg14);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    String _arg15 = data.readString();
                    removeInterfaceFromNetwork(_arg05, _arg15);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    String _arg16 = data.readString();
                    addInterfaceForward(_arg06, _arg16);
                    reply.writeNoException();
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    String _arg17 = data.readString();
                    removeInterfaceForward(_arg07, _arg17);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public static class Proxy implements IRoutingCoordinator {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IRoutingCoordinator.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void addRoute(int netId, RouteInfo route) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeTypedObject(route, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void removeRoute(int netId, RouteInfo route) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeTypedObject(route, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void updateRoute(int netId, RouteInfo route) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeTypedObject(route, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void addInterfaceToNetwork(int netId, String iface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeString(iface);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void removeInterfaceFromNetwork(int netId, String iface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeInt(netId);
                    _data.writeString(iface);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void addInterfaceForward(String fromIface, String toIface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeString(fromIface);
                    _data.writeString(toIface);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IRoutingCoordinator
            public void removeInterfaceForward(String fromIface, String toIface) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IRoutingCoordinator.DESCRIPTOR);
                    _data.writeString(fromIface);
                    _data.writeString(toIface);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 6;
        }
    }
}
