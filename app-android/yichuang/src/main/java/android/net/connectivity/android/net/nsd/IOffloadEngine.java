package android.net.connectivity.android.net.nsd;

import android.net.nsd.OffloadServiceInfo;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IOffloadEngine extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.nsd.IOffloadEngine";

    void onOffloadServiceRemoved(OffloadServiceInfo offloadServiceInfo) throws RemoteException;

    void onOffloadServiceUpdated(OffloadServiceInfo offloadServiceInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IOffloadEngine {
        @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
        public void onOffloadServiceUpdated(OffloadServiceInfo info) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
        public void onOffloadServiceRemoved(OffloadServiceInfo info) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IOffloadEngine {
        static final int TRANSACTION_onOffloadServiceRemoved = 2;
        static final int TRANSACTION_onOffloadServiceUpdated = 1;

        public Stub() {
            attachInterface(this, IOffloadEngine.DESCRIPTOR);
        }

        public static IOffloadEngine asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOffloadEngine.DESCRIPTOR);
            if (iin != null && (iin instanceof IOffloadEngine)) {
                return (IOffloadEngine) iin;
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
                    return "onOffloadServiceUpdated";
                case 2:
                    return "onOffloadServiceRemoved";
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
                data.enforceInterface(IOffloadEngine.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOffloadEngine.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    OffloadServiceInfo _arg0 = (OffloadServiceInfo) data.readTypedObject(OffloadServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onOffloadServiceUpdated(_arg0);
                    return true;
                case 2:
                    OffloadServiceInfo _arg02 = (OffloadServiceInfo) data.readTypedObject(OffloadServiceInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onOffloadServiceRemoved(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IOffloadEngine {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOffloadEngine.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
            public void onOffloadServiceUpdated(OffloadServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOffloadEngine.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.nsd.IOffloadEngine
            public void onOffloadServiceRemoved(OffloadServiceInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOffloadEngine.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
