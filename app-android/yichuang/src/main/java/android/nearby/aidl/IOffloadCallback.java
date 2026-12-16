package android.nearby.aidl;

import android.nearby.OffloadCapability;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IOffloadCallback extends IInterface {
    public static final String DESCRIPTOR = "android.nearby.aidl.IOffloadCallback";

    void onQueryComplete(OffloadCapability offloadCapability) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IOffloadCallback {
        @Override // android.nearby.aidl.IOffloadCallback
        public void onQueryComplete(OffloadCapability capability) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IOffloadCallback {
        static final int TRANSACTION_onQueryComplete = 1;

        public Stub() {
            attachInterface(this, IOffloadCallback.DESCRIPTOR);
        }

        public static IOffloadCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOffloadCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IOffloadCallback)) {
                return (IOffloadCallback) iin;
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
                    return "onQueryComplete";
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
                data.enforceInterface(IOffloadCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOffloadCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    OffloadCapability _arg0 = (OffloadCapability) data.readTypedObject(OffloadCapability.CREATOR);
                    data.enforceNoDataAvail();
                    onQueryComplete(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IOffloadCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOffloadCallback.DESCRIPTOR;
            }

            @Override // android.nearby.aidl.IOffloadCallback
            public void onQueryComplete(OffloadCapability capability) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOffloadCallback.DESCRIPTOR);
                    _data.writeTypedObject(capability, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
