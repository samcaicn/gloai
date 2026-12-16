package android.adservices.common;

import android.adservices.common.IAdServicesCommonCallback;
import android.adservices.common.IAdServicesCommonStatesCallback;
import android.adservices.common.IEnableAdServicesCallback;
import android.adservices.common.IUpdateAdIdCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IAdServicesCommonService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.common.IAdServicesCommonService";

    void enableAdServices(AdServicesStates adServicesStates, IEnableAdServicesCallback iEnableAdServicesCallback) throws RemoteException;

    void getAdServicesCommonStates(GetAdServicesCommonStatesParams getAdServicesCommonStatesParams, CallerMetadata callerMetadata, IAdServicesCommonStatesCallback iAdServicesCommonStatesCallback) throws RemoteException;

    void isAdServicesEnabled(IAdServicesCommonCallback iAdServicesCommonCallback) throws RemoteException;

    void setAdServicesEnabled(boolean z, boolean z2) throws RemoteException;

    void updateAdIdCache(UpdateAdIdRequest updateAdIdRequest, IUpdateAdIdCallback iUpdateAdIdCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IAdServicesCommonService {
        @Override // android.adservices.common.IAdServicesCommonService
        public void isAdServicesEnabled(IAdServicesCommonCallback callback) throws RemoteException {
        }

        @Override // android.adservices.common.IAdServicesCommonService
        public void setAdServicesEnabled(boolean adServicesEntryPointEnabled, boolean adIdEnabled) throws RemoteException {
        }

        @Override // android.adservices.common.IAdServicesCommonService
        public void enableAdServices(AdServicesStates adServicesStates, IEnableAdServicesCallback callback) throws RemoteException {
        }

        @Override // android.adservices.common.IAdServicesCommonService
        public void updateAdIdCache(UpdateAdIdRequest adIdUpdateRequest, IUpdateAdIdCallback callback) throws RemoteException {
        }

        @Override // android.adservices.common.IAdServicesCommonService
        public void getAdServicesCommonStates(GetAdServicesCommonStatesParams params, CallerMetadata callerMetadata, IAdServicesCommonStatesCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IAdServicesCommonService {
        static final int TRANSACTION_enableAdServices = 3;
        static final int TRANSACTION_getAdServicesCommonStates = 5;
        static final int TRANSACTION_isAdServicesEnabled = 1;
        static final int TRANSACTION_setAdServicesEnabled = 2;
        static final int TRANSACTION_updateAdIdCache = 4;

        public Stub() {
            attachInterface(this, IAdServicesCommonService.DESCRIPTOR);
        }

        public static IAdServicesCommonService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAdServicesCommonService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAdServicesCommonService)) {
                return (IAdServicesCommonService) iin;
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
                    return "isAdServicesEnabled";
                case 2:
                    return "setAdServicesEnabled";
                case 3:
                    return "enableAdServices";
                case 4:
                    return "updateAdIdCache";
                case 5:
                    return "getAdServicesCommonStates";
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
                data.enforceInterface(IAdServicesCommonService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAdServicesCommonService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IAdServicesCommonCallback _arg0 = IAdServicesCommonCallback.Stub.asInterface(data.readStrongBinder());
                    isAdServicesEnabled(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    boolean _arg1 = data.readBoolean();
                    setAdServicesEnabled(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    AdServicesStates _arg03 = (AdServicesStates) data.readTypedObject(AdServicesStates.CREATOR);
                    IEnableAdServicesCallback _arg12 = IEnableAdServicesCallback.Stub.asInterface(data.readStrongBinder());
                    enableAdServices(_arg03, _arg12);
                    reply.writeNoException();
                    return true;
                case 4:
                    UpdateAdIdRequest _arg04 = (UpdateAdIdRequest) data.readTypedObject(UpdateAdIdRequest.CREATOR);
                    IUpdateAdIdCallback _arg13 = IUpdateAdIdCallback.Stub.asInterface(data.readStrongBinder());
                    updateAdIdCache(_arg04, _arg13);
                    reply.writeNoException();
                    return true;
                case 5:
                    GetAdServicesCommonStatesParams _arg05 = (GetAdServicesCommonStatesParams) data.readTypedObject(GetAdServicesCommonStatesParams.CREATOR);
                    CallerMetadata _arg14 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IAdServicesCommonStatesCallback _arg2 = IAdServicesCommonStatesCallback.Stub.asInterface(data.readStrongBinder());
                    getAdServicesCommonStates(_arg05, _arg14, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IAdServicesCommonService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAdServicesCommonService.DESCRIPTOR;
            }

            @Override // android.adservices.common.IAdServicesCommonService
            public void isAdServicesEnabled(IAdServicesCommonCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCommonService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.common.IAdServicesCommonService
            public void setAdServicesEnabled(boolean adServicesEntryPointEnabled, boolean adIdEnabled) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCommonService.DESCRIPTOR);
                    _data.writeBoolean(adServicesEntryPointEnabled);
                    _data.writeBoolean(adIdEnabled);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.common.IAdServicesCommonService
            public void enableAdServices(AdServicesStates adServicesStates, IEnableAdServicesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCommonService.DESCRIPTOR);
                    _data.writeTypedObject(adServicesStates, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.common.IAdServicesCommonService
            public void updateAdIdCache(UpdateAdIdRequest adIdUpdateRequest, IUpdateAdIdCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCommonService.DESCRIPTOR);
                    _data.writeTypedObject(adIdUpdateRequest, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.adservices.common.IAdServicesCommonService
            public void getAdServicesCommonStates(GetAdServicesCommonStatesParams params, CallerMetadata callerMetadata, IAdServicesCommonStatesCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAdServicesCommonService.DESCRIPTOR);
                    _data.writeTypedObject(params, 0);
                    _data.writeTypedObject(callerMetadata, 0);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 4;
        }
    }
}
