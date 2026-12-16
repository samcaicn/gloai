package android.net.connectivity.android.net;

import android.net.EthernetNetworkManagementException;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INetworkInterfaceOutcomeReceiver extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver";

    void onError(EthernetNetworkManagementException ethernetNetworkManagementException) throws RemoteException;

    void onResult(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INetworkInterfaceOutcomeReceiver {
        @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
        public void onResult(String iface) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
        public void onError(EthernetNetworkManagementException e) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INetworkInterfaceOutcomeReceiver {
        static final int TRANSACTION_onError = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
        }

        public static INetworkInterfaceOutcomeReceiver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkInterfaceOutcomeReceiver)) {
                return (INetworkInterfaceOutcomeReceiver) iin;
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
                    return "onResult";
                case 2:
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
                data.enforceInterface(INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onResult(_arg0);
                    return true;
                case 2:
                    EthernetNetworkManagementException _arg02 = (EthernetNetworkManagementException) data.readTypedObject(EthernetNetworkManagementException.CREATOR);
                    data.enforceNoDataAvail();
                    onError(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INetworkInterfaceOutcomeReceiver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkInterfaceOutcomeReceiver.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
            public void onResult(String iface) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
                    _data.writeString(iface);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.INetworkInterfaceOutcomeReceiver
            public void onError(EthernetNetworkManagementException e) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkInterfaceOutcomeReceiver.DESCRIPTOR);
                    _data.writeTypedObject(e, 0);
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
