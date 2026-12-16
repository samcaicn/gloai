package android.adservices.cobalt;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdServicesCobaltUploadService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.cobalt.IAdServicesCobaltUploadService";

    void uploadEncryptedCobaltEnvelope(EncryptedCobaltEnvelopeParams encryptedCobaltEnvelopeParams) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdServicesCobaltUploadService {
        @Override // android.adservices.cobalt.IAdServicesCobaltUploadService
        public void uploadEncryptedCobaltEnvelope(EncryptedCobaltEnvelopeParams params) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdServicesCobaltUploadService {
        static final int TRANSACTION_uploadEncryptedCobaltEnvelope = 1;

        public Stub() {
            attachInterface(this, IAdServicesCobaltUploadService.DESCRIPTOR);
        }

        public static IAdServicesCobaltUploadService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdServicesCobaltUploadService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdServicesCobaltUploadService)) {
                return (IAdServicesCobaltUploadService) iin;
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
                    return "uploadEncryptedCobaltEnvelope";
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
                data.enforceInterface(IAdServicesCobaltUploadService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdServicesCobaltUploadService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    EncryptedCobaltEnvelopeParams _arg0 = (EncryptedCobaltEnvelopeParams) data.readTypedObject(EncryptedCobaltEnvelopeParams.CREATOR);
                    uploadEncryptedCobaltEnvelope(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdServicesCobaltUploadService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdServicesCobaltUploadService.DESCRIPTOR;
            }

            @Override // android.adservices.cobalt.IAdServicesCobaltUploadService
            public void uploadEncryptedCobaltEnvelope(EncryptedCobaltEnvelopeParams params) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCobaltUploadService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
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
