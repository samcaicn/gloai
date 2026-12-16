package android.net.connectivity.android.net;

import android.net.QosSession;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.telephony.data.EpsBearerQosSessionAttributes;
import android.telephony.data.NrQosSessionAttributes;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface IQosCallback extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.IQosCallback";

    void onError(int i) throws RemoteException;

    void onNrQosSessionAvailable(QosSession qosSession, NrQosSessionAttributes nrQosSessionAttributes) throws RemoteException;

    void onQosEpsBearerSessionAvailable(QosSession qosSession, EpsBearerQosSessionAttributes epsBearerQosSessionAttributes) throws RemoteException;

    void onQosSessionLost(QosSession qosSession) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements IQosCallback {
        @Override // android.net.connectivity.android.net.IQosCallback
        public void onQosEpsBearerSessionAvailable(QosSession session, EpsBearerQosSessionAttributes attributes) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IQosCallback
        public void onNrQosSessionAvailable(QosSession session, NrQosSessionAttributes attributes) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IQosCallback
        public void onQosSessionLost(QosSession session) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.IQosCallback
        public void onError(int type) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements IQosCallback {
        static final int TRANSACTION_onError = 4;
        static final int TRANSACTION_onNrQosSessionAvailable = 2;
        static final int TRANSACTION_onQosEpsBearerSessionAvailable = 1;
        static final int TRANSACTION_onQosSessionLost = 3;

        public Stub() {
            attachInterface(this, IQosCallback.DESCRIPTOR);
        }

        public static IQosCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IQosCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IQosCallback)) {
                return (IQosCallback) iin;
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
                    return "onQosEpsBearerSessionAvailable";
                case 2:
                    return "onNrQosSessionAvailable";
                case 3:
                    return "onQosSessionLost";
                case 4:
                    return "onError";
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
                data.enforceInterface(IQosCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IQosCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    QosSession _arg0 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    EpsBearerQosSessionAttributes _arg1 = (EpsBearerQosSessionAttributes) data.readTypedObject(EpsBearerQosSessionAttributes.CREATOR);
                    onQosEpsBearerSessionAvailable(_arg0, _arg1);
                    return true;
                case 2:
                    QosSession _arg02 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    NrQosSessionAttributes _arg12 = (NrQosSessionAttributes) data.readTypedObject(NrQosSessionAttributes.CREATOR);
                    onNrQosSessionAvailable(_arg02, _arg12);
                    return true;
                case 3:
                    QosSession _arg03 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    onQosSessionLost(_arg03);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    onError(_arg04);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements IQosCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IQosCallback.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.IQosCallback
            public void onQosEpsBearerSessionAvailable(QosSession session, EpsBearerQosSessionAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IQosCallback.DESCRIPTOR);
                    _data.writeTypedObject(session, 0);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IQosCallback
            public void onNrQosSessionAvailable(QosSession session, NrQosSessionAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IQosCallback.DESCRIPTOR);
                    _data.writeTypedObject(session, 0);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IQosCallback
            public void onQosSessionLost(QosSession session) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IQosCallback.DESCRIPTOR);
                    _data.writeTypedObject(session, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.IQosCallback
            public void onError(int type) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IQosCallback.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
