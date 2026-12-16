package android.net;

import android.net.ConnectivityDiagnosticsManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IConnectivityDiagnosticsCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.IConnectivityDiagnosticsCallback";

    void onConnectivityReportAvailable(ConnectivityDiagnosticsManager.ConnectivityReport connectivityReport) throws RemoteException;

    void onDataStallSuspected(ConnectivityDiagnosticsManager.DataStallReport dataStallReport) throws RemoteException;

    void onNetworkConnectivityReported(Network network, boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IConnectivityDiagnosticsCallback {
        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onConnectivityReportAvailable(ConnectivityDiagnosticsManager.ConnectivityReport report) throws RemoteException {
        }

        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onDataStallSuspected(ConnectivityDiagnosticsManager.DataStallReport report) throws RemoteException {
        }

        @Override // android.net.IConnectivityDiagnosticsCallback
        public void onNetworkConnectivityReported(Network n, boolean hasConnectivity) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IConnectivityDiagnosticsCallback {
        static final int TRANSACTION_onConnectivityReportAvailable = 1;
        static final int TRANSACTION_onDataStallSuspected = 2;
        static final int TRANSACTION_onNetworkConnectivityReported = 3;

        public Stub() {
            attachInterface(this, IConnectivityDiagnosticsCallback.DESCRIPTOR);
        }

        public static IConnectivityDiagnosticsCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IConnectivityDiagnosticsCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IConnectivityDiagnosticsCallback)) {
                return (IConnectivityDiagnosticsCallback) iin;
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
                    return "onConnectivityReportAvailable";
                case 2:
                    return "onDataStallSuspected";
                case 3:
                    return "onNetworkConnectivityReported";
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
                data.enforceInterface(IConnectivityDiagnosticsCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IConnectivityDiagnosticsCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ConnectivityDiagnosticsManager.ConnectivityReport _arg0 = (ConnectivityDiagnosticsManager.ConnectivityReport) data.readTypedObject(ConnectivityDiagnosticsManager.ConnectivityReport.CREATOR);
                    onConnectivityReportAvailable(_arg0);
                    return true;
                case 2:
                    ConnectivityDiagnosticsManager.DataStallReport _arg02 = (ConnectivityDiagnosticsManager.DataStallReport) data.readTypedObject(ConnectivityDiagnosticsManager.DataStallReport.CREATOR);
                    onDataStallSuspected(_arg02);
                    return true;
                case 3:
                    Network _arg03 = (Network) data.readTypedObject(Network.CREATOR);
                    boolean _arg1 = data.readBoolean();
                    onNetworkConnectivityReported(_arg03, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements IConnectivityDiagnosticsCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IConnectivityDiagnosticsCallback.DESCRIPTOR;
            }

            @Override // android.net.IConnectivityDiagnosticsCallback
            public void onConnectivityReportAvailable(ConnectivityDiagnosticsManager.ConnectivityReport report) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConnectivityDiagnosticsCallback.DESCRIPTOR);
                    _data.writeTypedObject(report, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityDiagnosticsCallback
            public void onDataStallSuspected(ConnectivityDiagnosticsManager.DataStallReport report) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConnectivityDiagnosticsCallback.DESCRIPTOR);
                    _data.writeTypedObject(report, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.IConnectivityDiagnosticsCallback
            public void onNetworkConnectivityReported(Network n, boolean hasConnectivity) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IConnectivityDiagnosticsCallback.DESCRIPTOR);
                    _data.writeTypedObject(n, 0);
                    _data.writeBoolean(hasConnectivity);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 2;
        }
    }
}
