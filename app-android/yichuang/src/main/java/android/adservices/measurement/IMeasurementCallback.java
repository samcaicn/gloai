package android.adservices.measurement;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IMeasurementCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.measurement.IMeasurementCallback";

    void onFailure(MeasurementErrorResponse measurementErrorResponse) throws RemoteException;

    void onResult() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IMeasurementCallback {
        @Override // android.adservices.measurement.IMeasurementCallback
        public void onResult() throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementCallback
        public void onFailure(MeasurementErrorResponse responseParcel) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IMeasurementCallback {
        static final int TRANSACTION_onFailure = 2;
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IMeasurementCallback.DESCRIPTOR);
        }

        public static IMeasurementCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMeasurementCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IMeasurementCallback)) {
                return (IMeasurementCallback) iin;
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
                    return "onFailure";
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
                data.enforceInterface(IMeasurementCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMeasurementCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    onResult();
                    return true;
                case 2:
                    MeasurementErrorResponse _arg0 = (MeasurementErrorResponse) data.readTypedObject(MeasurementErrorResponse.CREATOR);
                    onFailure(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IMeasurementCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMeasurementCallback.DESCRIPTOR;
            }

            @Override // android.adservices.measurement.IMeasurementCallback
            public void onResult() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementCallback.DESCRIPTOR);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementCallback
            public void onFailure(MeasurementErrorResponse responseParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementCallback.DESCRIPTOR);
                    _data.writeTypedObject(responseParcel, 0);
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
