package android.net;

import android.net.IEthernetServiceListener;
import android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver;
import android.net.connectivity.android.net.ITetheredInterfaceCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IEthernetManager extends IInterface {
    void addListener(IEthernetServiceListener iEthernetServiceListener) throws RemoteException;

    void disableInterface(String str, INetworkInterfaceOutcomeReceiver iNetworkInterfaceOutcomeReceiver) throws RemoteException;

    void enableInterface(String str, INetworkInterfaceOutcomeReceiver iNetworkInterfaceOutcomeReceiver) throws RemoteException;

    String[] getAvailableInterfaces() throws RemoteException;

    IpConfiguration getConfiguration(String str) throws RemoteException;

    List<String> getInterfaceList() throws RemoteException;

    boolean isAvailable(String str) throws RemoteException;

    void releaseTetheredInterface(ITetheredInterfaceCallback iTetheredInterfaceCallback) throws RemoteException;

    void removeListener(IEthernetServiceListener iEthernetServiceListener) throws RemoteException;

    void requestTetheredInterface(ITetheredInterfaceCallback iTetheredInterfaceCallback) throws RemoteException;

    void setConfiguration(String str, IpConfiguration ipConfiguration) throws RemoteException;

    void setEthernetEnabled(boolean z) throws RemoteException;

    void setIncludeTestInterfaces(boolean z) throws RemoteException;

    void updateConfiguration(String str, EthernetNetworkUpdateRequest ethernetNetworkUpdateRequest, INetworkInterfaceOutcomeReceiver iNetworkInterfaceOutcomeReceiver) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IEthernetManager {
        @Override // android.net.IEthernetManager
        public String[] getAvailableInterfaces() throws RemoteException {
            return null;
        }

        @Override // android.net.IEthernetManager
        public IpConfiguration getConfiguration(String iface) throws RemoteException {
            return null;
        }

        @Override // android.net.IEthernetManager
        public void setConfiguration(String iface, IpConfiguration config) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public boolean isAvailable(String iface) throws RemoteException {
            return false;
        }

        @Override // android.net.IEthernetManager
        public void addListener(IEthernetServiceListener listener) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void removeListener(IEthernetServiceListener listener) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void setIncludeTestInterfaces(boolean include) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void requestTetheredInterface(ITetheredInterfaceCallback callback) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void releaseTetheredInterface(ITetheredInterfaceCallback callback) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void updateConfiguration(String iface, EthernetNetworkUpdateRequest request, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void enableInterface(String iface, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void disableInterface(String iface, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public void setEthernetEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.net.IEthernetManager
        public List<String> getInterfaceList() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IEthernetManager {
        public static final String DESCRIPTOR = "android.net.IEthernetManager";
        static final int TRANSACTION_addListener = 5;
        static final int TRANSACTION_disableInterface = 12;
        static final int TRANSACTION_enableInterface = 11;
        static final int TRANSACTION_getAvailableInterfaces = 1;
        static final int TRANSACTION_getConfiguration = 2;
        static final int TRANSACTION_getInterfaceList = 14;
        static final int TRANSACTION_isAvailable = 4;
        static final int TRANSACTION_releaseTetheredInterface = 9;
        static final int TRANSACTION_removeListener = 6;
        static final int TRANSACTION_requestTetheredInterface = 8;
        static final int TRANSACTION_setConfiguration = 3;
        static final int TRANSACTION_setEthernetEnabled = 13;
        static final int TRANSACTION_setIncludeTestInterfaces = 7;
        static final int TRANSACTION_updateConfiguration = 10;

        public Stub() {
            attachInterface(this, DESCRIPTOR);
        }

        public static IEthernetManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IEthernetManager)) {
                return (IEthernetManager) iin;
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
                    return "getAvailableInterfaces";
                case 2:
                    return "getConfiguration";
                case 3:
                    return "setConfiguration";
                case 4:
                    return "isAvailable";
                case 5:
                    return "addListener";
                case 6:
                    return "removeListener";
                case 7:
                    return "setIncludeTestInterfaces";
                case 8:
                    return "requestTetheredInterface";
                case 9:
                    return "releaseTetheredInterface";
                case 10:
                    return "updateConfiguration";
                case 11:
                    return "enableInterface";
                case 12:
                    return "disableInterface";
                case 13:
                    return "setEthernetEnabled";
                case 14:
                    return "getInterfaceList";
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
                    String[] _result = getAvailableInterfaces();
                    reply.writeNoException();
                    reply.writeStringArray(_result);
                    return true;
                case 2:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    IpConfiguration _result2 = getConfiguration(_arg0);
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    IpConfiguration _arg1 = (IpConfiguration) data.readTypedObject(IpConfiguration.CREATOR);
                    data.enforceNoDataAvail();
                    setConfiguration(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result3 = isAvailable(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 5:
                    IEthernetServiceListener _arg04 = IEthernetServiceListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addListener(_arg04);
                    reply.writeNoException();
                    return true;
                case 6:
                    IEthernetServiceListener _arg05 = IEthernetServiceListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeListener(_arg05);
                    reply.writeNoException();
                    return true;
                case 7:
                    boolean _arg06 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setIncludeTestInterfaces(_arg06);
                    reply.writeNoException();
                    return true;
                case 8:
                    ITetheredInterfaceCallback _arg07 = ITetheredInterfaceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    requestTetheredInterface(_arg07);
                    reply.writeNoException();
                    return true;
                case 9:
                    ITetheredInterfaceCallback _arg08 = ITetheredInterfaceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    releaseTetheredInterface(_arg08);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg09 = data.readString();
                    EthernetNetworkUpdateRequest _arg12 = (EthernetNetworkUpdateRequest) data.readTypedObject(EthernetNetworkUpdateRequest.CREATOR);
                    INetworkInterfaceOutcomeReceiver _arg2 = INetworkInterfaceOutcomeReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    updateConfiguration(_arg09, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    INetworkInterfaceOutcomeReceiver _arg13 = INetworkInterfaceOutcomeReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    enableInterface(_arg010, _arg13);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg011 = data.readString();
                    INetworkInterfaceOutcomeReceiver _arg14 = INetworkInterfaceOutcomeReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    disableInterface(_arg011, _arg14);
                    reply.writeNoException();
                    return true;
                case 13:
                    boolean _arg012 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setEthernetEnabled(_arg012);
                    reply.writeNoException();
                    return true;
                case 14:
                    List<String> _result4 = getInterfaceList();
                    reply.writeNoException();
                    reply.writeStringList(_result4);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IEthernetManager {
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

            @Override // android.net.IEthernetManager
            public String[] getAvailableInterfaces() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    String[] _result = _reply.createStringArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public IpConfiguration getConfiguration(String iface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    IpConfiguration _result = (IpConfiguration) _reply.readTypedObject(IpConfiguration.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void setConfiguration(String iface, IpConfiguration config) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public boolean isAvailable(String iface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void addListener(IEthernetServiceListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void removeListener(IEthernetServiceListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void setIncludeTestInterfaces(boolean include) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(include);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void requestTetheredInterface(ITetheredInterfaceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void releaseTetheredInterface(ITetheredInterfaceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void updateConfiguration(String iface, EthernetNetworkUpdateRequest request, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeTypedObject(request, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void enableInterface(String iface, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void disableInterface(String iface, INetworkInterfaceOutcomeReceiver listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeString(iface);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public void setEthernetEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.IEthernetManager
            public List<String> getInterfaceList() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(Stub.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    List<String> _result = _reply.createStringArrayList();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 13;
        }
    }
}
