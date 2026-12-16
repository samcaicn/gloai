package android.nearby;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IScanListener extends IInterface {
    public static final String DESCRIPTOR = "android.nearby.IScanListener";

    void onDiscovered(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException;

    void onError(int i) throws RemoteException;

    void onLost(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException;

    void onUpdated(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IScanListener {
        @Override // android.nearby.IScanListener
        public void onDiscovered(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
        }

        @Override // android.nearby.IScanListener
        public void onUpdated(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
        }

        @Override // android.nearby.IScanListener
        public void onLost(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
        }

        @Override // android.nearby.IScanListener
        public void onError(int errorCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IScanListener {
        static final int TRANSACTION_onDiscovered = 1;
        static final int TRANSACTION_onError = 4;
        static final int TRANSACTION_onLost = 3;
        static final int TRANSACTION_onUpdated = 2;

        public Stub() {
            attachInterface(this, IScanListener.DESCRIPTOR);
        }

        public static IScanListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IScanListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IScanListener)) {
                return (IScanListener) iin;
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
                    return "onDiscovered";
                case 2:
                    return "onUpdated";
                case 3:
                    return "onLost";
                case 4:
                    return "onError";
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
                data.enforceInterface(IScanListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IScanListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    NearbyDeviceParcelable _arg0 = (NearbyDeviceParcelable) data.readTypedObject(NearbyDeviceParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    onDiscovered(_arg0);
                    return true;
                case 2:
                    NearbyDeviceParcelable _arg02 = (NearbyDeviceParcelable) data.readTypedObject(NearbyDeviceParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    onUpdated(_arg02);
                    return true;
                case 3:
                    NearbyDeviceParcelable _arg03 = (NearbyDeviceParcelable) data.readTypedObject(NearbyDeviceParcelable.CREATOR);
                    data.enforceNoDataAvail();
                    onLost(_arg03);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    onError(_arg04);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IScanListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IScanListener.DESCRIPTOR;
            }

            @Override // android.nearby.IScanListener
            public void onDiscovered(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScanListener.DESCRIPTOR);
                    _data.writeTypedObject(nearbyDeviceParcelable, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.nearby.IScanListener
            public void onUpdated(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScanListener.DESCRIPTOR);
                    _data.writeTypedObject(nearbyDeviceParcelable, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.nearby.IScanListener
            public void onLost(NearbyDeviceParcelable nearbyDeviceParcelable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScanListener.DESCRIPTOR);
                    _data.writeTypedObject(nearbyDeviceParcelable, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.nearby.IScanListener
            public void onError(int errorCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IScanListener.DESCRIPTOR);
                    _data.writeInt(errorCode);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
