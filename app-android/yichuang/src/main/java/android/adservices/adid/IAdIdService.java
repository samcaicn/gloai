package android.adservices.adid;

import android.adservices.adid.IGetAdIdCallback;
import android.adservices.common.CallerMetadata;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdIdService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.adid.IAdIdService";

    void getAdId(GetAdIdParam getAdIdParam, CallerMetadata callerMetadata, IGetAdIdCallback iGetAdIdCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdIdService {
        @Override // android.adservices.adid.IAdIdService
        public void getAdId(GetAdIdParam adIdParam, CallerMetadata callerMetadata, IGetAdIdCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdIdService {
        static final int TRANSACTION_getAdId = 1;

        public Stub() {
            attachInterface(this, IAdIdService.DESCRIPTOR);
        }

        public static IAdIdService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdIdService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdIdService)) {
                return (IAdIdService) iin;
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
                    return "getAdId";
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
                data.enforceInterface(IAdIdService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdIdService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetAdIdParam _arg0 = (GetAdIdParam) data.readTypedObject(GetAdIdParam.CREATOR);
                    CallerMetadata _arg1 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IGetAdIdCallback _arg2 = IGetAdIdCallback.Stub.asInterface(data.readStrongBinder());
                    getAdId(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdIdService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdIdService.DESCRIPTOR;
            }

            @Override // android.adservices.adid.IAdIdService
            public void getAdId(GetAdIdParam adIdParam, CallerMetadata callerMetadata, IGetAdIdCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdIdService.DESCRIPTOR);
                    _data.writeTypedObject(adIdParam, 0);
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
