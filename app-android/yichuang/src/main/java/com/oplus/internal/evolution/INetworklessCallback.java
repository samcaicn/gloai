package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.evolution.NetworklessDevice;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface INetworklessCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.INetworklessCallback";

    void onCallStateChanged(int i) throws RemoteException;

    void onDeviceDiscoveryFinished(List<NetworklessDevice> list) throws RemoteException;

    void onDeviceSupportChanged(boolean z) throws RemoteException;

    void onNearDevicesChanges(int i, List<NetworklessDevice> list) throws RemoteException;

    void onOperatingStateChanged(int i) throws RemoteException;

    void onSwitchStateChanged(boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements INetworklessCallback {
        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onNearDevicesChanges(int code, List<NetworklessDevice> devices) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onCallStateChanged(int newState) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onSwitchStateChanged(boolean newState) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onOperatingStateChanged(int newState) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onDeviceSupportChanged(boolean support) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.INetworklessCallback
        public void onDeviceDiscoveryFinished(List<NetworklessDevice> devices) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements INetworklessCallback {
        static final int TRANSACTION_onCallStateChanged = 3;
        static final int TRANSACTION_onDeviceDiscoveryFinished = 7;
        static final int TRANSACTION_onDeviceSupportChanged = 6;
        static final int TRANSACTION_onNearDevicesChanges = 2;
        static final int TRANSACTION_onOperatingStateChanged = 5;
        static final int TRANSACTION_onSwitchStateChanged = 4;

        public Stub() {
            attachInterface(this, INetworklessCallback.DESCRIPTOR);
        }

        public static INetworklessCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworklessCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworklessCallback)) {
                return (INetworklessCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "onNearDevicesChanges";
                case 3:
                    return "onCallStateChanged";
                case 4:
                    return "onSwitchStateChanged";
                case 5:
                    return "onOperatingStateChanged";
                case 6:
                    return "onDeviceSupportChanged";
                case 7:
                    return "onDeviceDiscoveryFinished";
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
                data.enforceInterface(INetworklessCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworklessCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    int _arg0 = data.readInt();
                    List<NetworklessDevice> _arg1 = data.createTypedArrayList(NetworklessDevice.CREATOR);
                    data.enforceNoDataAvail();
                    onNearDevicesChanges(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallStateChanged(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    boolean _arg03 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onSwitchStateChanged(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    onOperatingStateChanged(_arg04);
                    reply.writeNoException();
                    return true;
                case 6:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onDeviceSupportChanged(_arg05);
                    reply.writeNoException();
                    return true;
                case 7:
                    List<NetworklessDevice> _arg06 = data.createTypedArrayList(NetworklessDevice.CREATOR);
                    data.enforceNoDataAvail();
                    onDeviceDiscoveryFinished(_arg06);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements INetworklessCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworklessCallback.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onNearDevicesChanges(int code, List<NetworklessDevice> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeInt(code);
                    _data.writeTypedList(devices, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onCallStateChanged(int newState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeInt(newState);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onSwitchStateChanged(boolean newState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeBoolean(newState);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onOperatingStateChanged(int newState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeInt(newState);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onDeviceSupportChanged(boolean support) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeBoolean(support);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworklessCallback
            public void onDeviceDiscoveryFinished(List<NetworklessDevice> devices) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworklessCallback.DESCRIPTOR);
                    _data.writeTypedList(devices, 0);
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
