package android.adservices.topics;

import android.adservices.common.CallerMetadata;
import android.adservices.topics.IGetTopicsCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface ITopicsService extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.topics.ITopicsService";

    void getTopics(GetTopicsParam getTopicsParam, CallerMetadata callerMetadata, IGetTopicsCallback iGetTopicsCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements ITopicsService {
        @Override // android.adservices.topics.ITopicsService
        public void getTopics(GetTopicsParam param, CallerMetadata callerMetadata, IGetTopicsCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements ITopicsService {
        static final int TRANSACTION_getTopics = 1;

        public Stub() {
            attachInterface(this, ITopicsService.DESCRIPTOR);
        }

        public static ITopicsService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ITopicsService.DESCRIPTOR);
            if (iin != null && (iin instanceof ITopicsService)) {
                return (ITopicsService) iin;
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
                    return "getTopics";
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
                data.enforceInterface(ITopicsService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ITopicsService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    GetTopicsParam _arg0 = (GetTopicsParam) data.readTypedObject(GetTopicsParam.CREATOR);
                    CallerMetadata _arg1 = (CallerMetadata) data.readTypedObject(CallerMetadata.CREATOR);
                    IGetTopicsCallback _arg2 = IGetTopicsCallback.Stub.asInterface(data.readStrongBinder());
                    getTopics(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements ITopicsService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITopicsService.DESCRIPTOR;
            }

            @Override // android.adservices.topics.ITopicsService
            public void getTopics(GetTopicsParam param, CallerMetadata callerMetadata, IGetTopicsCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ITopicsService.DESCRIPTOR);
                    _data.writeTypedObject(param, 0);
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
