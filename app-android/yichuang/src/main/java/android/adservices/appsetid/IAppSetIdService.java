package android.adservices.appsetid;

import android.adservices.appsetid.IGetAppSetIdCallback;
import android.adservices.common.CallerMetadata;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAppSetIdService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.appsetid.IAppSetIdService";

    void getAppSetId(GetAppSetIdParam getAppSetIdParam, CallerMetadata callerMetadata, IGetAppSetIdCallback iGetAppSetIdCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAppSetIdService {
        @Override // android.adservices.appsetid.IAppSetIdService
        public void getAppSetId(GetAppSetIdParam appSetIdParam, CallerMetadata callerMetadata, IGetAppSetIdCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAppSetIdService {
        static final int TRANSACTION_getAppSetId = 1;

        public Stub() {
            attachInterface(this, IAppSetIdService.DESCRIPTOR);
        }

        public static IAppSetIdService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAppSetIdService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAppSetIdService)) {
                return (IAppSetIdService) iin;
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
                data.enforceInterface(IAppSetIdService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAppSetIdService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAppSetIdParam _arg0 = (GetAppSetIdParam) data.readTypedObject(GetAppSetIdParam.CREATOR);
                    CallerMetadata _arg1 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IGetAppSetIdCallback _arg2 = IGetAppSetIdCallback.Stub.asInterface(data.readStrongBinder());
                    getAppSetId(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAppSetIdService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAppSetIdService.DESCRIPTOR;
            }

            @Override // android.adservices.appsetid.IAppSetIdService
            public void getAppSetId(GetAppSetIdParam appSetIdParam, CallerMetadata callerMetadata, IGetAppSetIdCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAppSetIdService.DESCRIPTOR);
                    _data.writeTypedObject(appSetIdParam, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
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
