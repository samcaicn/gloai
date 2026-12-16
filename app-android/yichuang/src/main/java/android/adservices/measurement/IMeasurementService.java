package android.adservices.measurement;

import android.adservices.common.CallerMetadata;
import android.adservices.measurement.IMeasurementApiStatusCallback;
import android.adservices.measurement.IMeasurementCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IMeasurementService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.measurement.IMeasurementService";

    void deleteRegistrations(DeletionParam deletionParam, CallerMetadata callerMetadata, IMeasurementCallback iMeasurementCallback) throws RemoteException;

    void getMeasurementApiStatus(StatusParam statusParam, CallerMetadata callerMetadata, IMeasurementApiStatusCallback iMeasurementApiStatusCallback) throws RemoteException;

    void register(RegistrationRequest registrationRequest, CallerMetadata callerMetadata, IMeasurementCallback iMeasurementCallback) throws RemoteException;

    void registerSource(SourceRegistrationRequestInternal sourceRegistrationRequestInternal, CallerMetadata callerMetadata, IMeasurementCallback iMeasurementCallback) throws RemoteException;

    void registerWebSource(WebSourceRegistrationRequestInternal webSourceRegistrationRequestInternal, CallerMetadata callerMetadata, IMeasurementCallback iMeasurementCallback) throws RemoteException;

    void registerWebTrigger(WebTriggerRegistrationRequestInternal webTriggerRegistrationRequestInternal, CallerMetadata callerMetadata, IMeasurementCallback iMeasurementCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IMeasurementService {
        @Override // android.adservices.measurement.IMeasurementService
        public void register(RegistrationRequest params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementService
        public void registerWebSource(WebSourceRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementService
        public void registerWebTrigger(WebTriggerRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementService
        public void registerSource(SourceRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementService
        public void getMeasurementApiStatus(StatusParam statusParam, CallerMetadata callerMetadata, IMeasurementApiStatusCallback callback) throws RemoteException {
        }

        @Override // android.adservices.measurement.IMeasurementService
        public void deleteRegistrations(DeletionParam params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IMeasurementService {
        static final int TRANSACTION_deleteRegistrations = 6;
        static final int TRANSACTION_getMeasurementApiStatus = 5;
        static final int TRANSACTION_register = 1;
        static final int TRANSACTION_registerSource = 4;
        static final int TRANSACTION_registerWebSource = 2;
        static final int TRANSACTION_registerWebTrigger = 3;

        public Stub() {
            attachInterface(this, IMeasurementService.DESCRIPTOR);
        }

        public static IMeasurementService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMeasurementService.DESCRIPTOR);
            if (iin != null && (iin instanceof IMeasurementService)) {
                return (IMeasurementService) iin;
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
                    return "register";
                case 2:
                    return "registerWebSource";
                case 3:
                    return "registerWebTrigger";
                case 4:
                    return "registerSource";
                case 5:
                    return "getMeasurementApiStatus";
                case 6:
                    return "deleteRegistrations";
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
                data.enforceInterface(IMeasurementService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMeasurementService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    RegistrationRequest _arg0 = (RegistrationRequest) data.readTypedObject(RegistrationRequest.CREATOR);
                    CallerMetadata _arg1 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementCallback _arg2 = IMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    register(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    WebSourceRegistrationRequestInternal _arg02 = (WebSourceRegistrationRequestInternal) data.readTypedObject(WebSourceRegistrationRequestInternal.CREATOR);
                    CallerMetadata _arg12 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementCallback _arg22 = IMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    registerWebSource(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 3:
                    WebTriggerRegistrationRequestInternal _arg03 = (WebTriggerRegistrationRequestInternal) data.readTypedObject(WebTriggerRegistrationRequestInternal.CREATOR);
                    CallerMetadata _arg13 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementCallback _arg23 = IMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    registerWebTrigger(_arg03, _arg13, _arg23);
                    reply.writeNoException();
                    return true;
                case 4:
                    SourceRegistrationRequestInternal _arg04 = (SourceRegistrationRequestInternal) data.readTypedObject(SourceRegistrationRequestInternal.CREATOR);
                    CallerMetadata _arg14 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementCallback _arg24 = IMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    registerSource(_arg04, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 5:
                    StatusParam _arg05 = (StatusParam) data.readTypedObject(StatusParam.CREATOR);
                    CallerMetadata _arg15 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementApiStatusCallback _arg25 = IMeasurementApiStatusCallback.Stub.asInterface(data.readStrongBinder());
                    getMeasurementApiStatus(_arg05, _arg15, _arg25);
                    reply.writeNoException();
                    return true;
                case 6:
                    DeletionParam _arg06 = (DeletionParam) data.readTypedObject(DeletionParam.CREATOR);
                    CallerMetadata _arg16 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IMeasurementCallback _arg26 = IMeasurementCallback.Stub.asInterface(data.readStrongBinder());
                    deleteRegistrations(_arg06, _arg16, _arg26);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IMeasurementService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMeasurementService.DESCRIPTOR;
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void register(RegistrationRequest params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void registerWebSource(WebSourceRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void registerWebTrigger(WebTriggerRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void registerSource(SourceRegistrationRequestInternal params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void getMeasurementApiStatus(StatusParam statusParam, CallerMetadata callerMetadata, IMeasurementApiStatusCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(statusParam, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.measurement.IMeasurementService
            public void deleteRegistrations(DeletionParam params, CallerMetadata callerMetadata, IMeasurementCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMeasurementService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 5;
        }
    }
}
