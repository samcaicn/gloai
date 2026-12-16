package android.net.connectivity.android.net.netstats;

import android.net.DataUsageRequest;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IUsageCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.netstats.IUsageCallback";

    void onCallbackReleased(DataUsageRequest dataUsageRequest) throws RemoteException;

    void onThresholdReached(DataUsageRequest dataUsageRequest) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IUsageCallback {
        @Override // android.net.connectivity.android.net.netstats.IUsageCallback
        public void onThresholdReached(DataUsageRequest request) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.netstats.IUsageCallback
        public void onCallbackReleased(DataUsageRequest request) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IUsageCallback {
        static final int TRANSACTION_onCallbackReleased = 2;
        static final int TRANSACTION_onThresholdReached = 1;

        public Stub() {
            attachInterface(this, IUsageCallback.DESCRIPTOR);
        }

        public static IUsageCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IUsageCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IUsageCallback)) {
                return (IUsageCallback) iin;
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
                    return "onThresholdReached";
                case 2:
                    return "onCallbackReleased";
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
                data.enforceInterface(IUsageCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IUsageCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    DataUsageRequest _arg0 = (DataUsageRequest) data.readTypedObject(DataUsageRequest.CREATOR);
                    data.enforceNoDataAvail();
                    onThresholdReached(_arg0);
                    return true;
                case 2:
                    DataUsageRequest _arg02 = (DataUsageRequest) data.readTypedObject(DataUsageRequest.CREATOR);
                    data.enforceNoDataAvail();
                    onCallbackReleased(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IUsageCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IUsageCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.netstats.IUsageCallback
            public void onThresholdReached(DataUsageRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IUsageCallback.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.netstats.IUsageCallback
            public void onCallbackReleased(DataUsageRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IUsageCallback.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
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
