package android.adservices.extdata;

import android.adservices.extdata.IGetAdServicesExtDataCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdServicesExtDataStorageService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.extdata.IAdServicesExtDataStorageService";

    void getAdServicesExtData(IGetAdServicesExtDataCallback iGetAdServicesExtDataCallback) throws RemoteException;

    void putAdServicesExtData(AdServicesExtDataParams adServicesExtDataParams, int[] iArr, IGetAdServicesExtDataCallback iGetAdServicesExtDataCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdServicesExtDataStorageService {
        @Override // android.adservices.extdata.IAdServicesExtDataStorageService
        public void getAdServicesExtData(IGetAdServicesExtDataCallback callback) throws RemoteException {
        }

        @Override // android.adservices.extdata.IAdServicesExtDataStorageService
        public void putAdServicesExtData(AdServicesExtDataParams params, int[] adServicesExtDataFields, IGetAdServicesExtDataCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdServicesExtDataStorageService {
        static final int TRANSACTION_getAdServicesExtData = 1;
        static final int TRANSACTION_putAdServicesExtData = 2;

        public Stub() {
            attachInterface(this, IAdServicesExtDataStorageService.DESCRIPTOR);
        }

        public static IAdServicesExtDataStorageService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdServicesExtDataStorageService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdServicesExtDataStorageService)) {
                return (IAdServicesExtDataStorageService) iin;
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
                    return "getAdServicesExtData";
                case 2:
                    return "putAdServicesExtData";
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
                data.enforceInterface(IAdServicesExtDataStorageService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdServicesExtDataStorageService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IGetAdServicesExtDataCallback _arg0 = IGetAdServicesExtDataCallback.Stub.asInterface(data.readStrongBinder());
                    getAdServicesExtData(_arg0);
                    return true;
                case 2:
                    AdServicesExtDataParams _arg02 = (AdServicesExtDataParams) data.readTypedObject(AdServicesExtDataParams.CREATOR);
                    int[] _arg1 = data.createIntArray();
                    IGetAdServicesExtDataCallback _arg2 = IGetAdServicesExtDataCallback.Stub.asInterface(data.readStrongBinder());
                    putAdServicesExtData(_arg02, _arg1, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdServicesExtDataStorageService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdServicesExtDataStorageService.DESCRIPTOR;
            }

            @Override // android.adservices.extdata.IAdServicesExtDataStorageService
            public void getAdServicesExtData(IGetAdServicesExtDataCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesExtDataStorageService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.extdata.IAdServicesExtDataStorageService
            public void putAdServicesExtData(AdServicesExtDataParams params, int[] adServicesExtDataFields, IGetAdServicesExtDataCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesExtDataStorageService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeIntArray(adServicesExtDataFields);
                    _data.writeStrongInterface(callback);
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
