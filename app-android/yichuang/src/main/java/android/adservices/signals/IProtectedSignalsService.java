package android.adservices.signals;

import android.adservices.signals.UpdateSignalsCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IProtectedSignalsService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.signals.IProtectedSignalsService";

    void updateSignals(UpdateSignalsInput updateSignalsInput, UpdateSignalsCallback updateSignalsCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IProtectedSignalsService {
        @Override // android.adservices.signals.IProtectedSignalsService
        public void updateSignals(UpdateSignalsInput input, UpdateSignalsCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IProtectedSignalsService {
        static final int TRANSACTION_updateSignals = 1;

        public Stub() {
            attachInterface(this, IProtectedSignalsService.DESCRIPTOR);
        }

        public static IProtectedSignalsService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IProtectedSignalsService.DESCRIPTOR);
            if (iin != null && (iin instanceof IProtectedSignalsService)) {
                return (IProtectedSignalsService) iin;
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
                    return "updateSignals";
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
                data.enforceInterface(IProtectedSignalsService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IProtectedSignalsService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    UpdateSignalsInput _arg0 = (UpdateSignalsInput) data.readTypedObject(UpdateSignalsInput.CREATOR);
                    UpdateSignalsCallback _arg1 = UpdateSignalsCallback.Stub.asInterface(data.readStrongBinder());
                    updateSignals(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IProtectedSignalsService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IProtectedSignalsService.DESCRIPTOR;
            }

            @Override // android.adservices.signals.IProtectedSignalsService
            public void updateSignals(UpdateSignalsInput input, UpdateSignalsCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IProtectedSignalsService.DESCRIPTOR);
                    _data.writeTypedObject(input, 0);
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
