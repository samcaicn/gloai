package android.adservices.appsetid;

import android.adservices.appsetid.IGetAppSetIdProviderCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAppSetIdProviderService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.appsetid.IAppSetIdProviderService";

    void getAppSetId(int i, String str, IGetAppSetIdProviderCallback iGetAppSetIdProviderCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAppSetIdProviderService {
        @Override // android.adservices.appsetid.IAppSetIdProviderService
        public void getAppSetId(int clientUid, String clientPackageName, IGetAppSetIdProviderCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAppSetIdProviderService {
        static final int TRANSACTION_getAppSetId = 1;

        public Stub() {
            attachInterface(this, IAppSetIdProviderService.DESCRIPTOR);
        }

        public static IAppSetIdProviderService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppSetIdProviderService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppSetIdProviderService)) {
                return (IAppSetIdProviderService) iin;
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
                    return "getAppSetId";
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
                data.enforceInterface(IAppSetIdProviderService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppSetIdProviderService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    IGetAppSetIdProviderCallback _arg2 = IGetAppSetIdProviderCallback.Stub.asInterface(data.readStrongBinder());
                    getAppSetId(_arg0, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAppSetIdProviderService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppSetIdProviderService.DESCRIPTOR;
            }

            @Override // android.adservices.appsetid.IAppSetIdProviderService
            public void getAppSetId(int clientUid, String clientPackageName, IGetAppSetIdProviderCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppSetIdProviderService.DESCRIPTOR);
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
