package android.adservices.adid;

import android.adservices.adid.IGetAdIdProviderCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdIdProviderService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.adid.IAdIdProviderService";

    void getAdIdProvider(int i, String str, IGetAdIdProviderCallback iGetAdIdProviderCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdIdProviderService {
        @Override // android.adservices.adid.IAdIdProviderService
        public void getAdIdProvider(int clientUid, String clientPackageName, IGetAdIdProviderCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdIdProviderService {
        static final int TRANSACTION_getAdIdProvider = 1;

        public Stub() {
            attachInterface(this, IAdIdProviderService.DESCRIPTOR);
        }

        public static IAdIdProviderService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdIdProviderService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdIdProviderService)) {
                return (IAdIdProviderService) iin;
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
                    return "getAdIdProvider";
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
                data.enforceInterface(IAdIdProviderService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdIdProviderService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    IGetAdIdProviderCallback _arg2 = IGetAdIdProviderCallback.Stub.asInterface(data.readStrongBinder());
                    getAdIdProvider(_arg0, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdIdProviderService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdIdProviderService.DESCRIPTOR;
            }

            @Override // android.adservices.adid.IAdIdProviderService
            public void getAdIdProvider(int clientUid, String clientPackageName, IGetAdIdProviderCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdIdProviderService.DESCRIPTOR);
                    _data.writeInt(clientUid);
                    _data.writeString(clientPackageName);
                    _data.writeStrongInterface(callback);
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
