package android.net.connectivity.android.net.thread;

import android.net.connectivity.android.net.thread.IThreadNetworkController;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;
import java.util.function.Function;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IThreadNetworkManager extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IThreadNetworkManager";

    List<IThreadNetworkController> getAllThreadNetworkControllers() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IThreadNetworkManager {
        @Override // android.net.connectivity.android.net.thread.IThreadNetworkManager
        public List<IThreadNetworkController> getAllThreadNetworkControllers() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IThreadNetworkManager {
        static final int TRANSACTION_getAllThreadNetworkControllers = 1;

        public Stub() {
            attachInterface(this, IThreadNetworkManager.DESCRIPTOR);
        }

        public static IThreadNetworkManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IThreadNetworkManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IThreadNetworkManager)) {
                return (IThreadNetworkManager) iin;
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
                    return "getAllThreadNetworkControllers";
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
                data.enforceInterface(IThreadNetworkManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IThreadNetworkManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    List<IThreadNetworkController> _result = getAllThreadNetworkControllers();
                    reply.writeNoException();
                    reply.writeInterfaceList(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IThreadNetworkManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IThreadNetworkManager.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkManager
            public List<IThreadNetworkController> getAllThreadNetworkControllers() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    List<IThreadNetworkController> _result = _reply.createInterfaceArrayList(new Function() { // from class: android.net.connectivity.android.net.thread.IThreadNetworkManager$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return IThreadNetworkController.Stub.asInterface((IBinder) obj);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
