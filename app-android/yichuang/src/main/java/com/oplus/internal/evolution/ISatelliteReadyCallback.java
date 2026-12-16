package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.evolution.SatelliteReadyInfo;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISatelliteReadyCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.ISatelliteReadyCallback";

    void onSatelliteReady(int i, SatelliteReadyInfo satelliteReadyInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ISatelliteReadyCallback {
        @Override // com.oplus.internal.evolution.ISatelliteReadyCallback
        public void onSatelliteReady(int code, SatelliteReadyInfo info) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ISatelliteReadyCallback {
        static final int TRANSACTION_onSatelliteReady = 2;

        public Stub() {
            attachInterface(this, ISatelliteReadyCallback.DESCRIPTOR);
        }

        public static ISatelliteReadyCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISatelliteReadyCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISatelliteReadyCallback)) {
                return (ISatelliteReadyCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "onSatelliteReady";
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
                data.enforceInterface(ISatelliteReadyCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISatelliteReadyCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    int _arg0 = data.readInt();
                    SatelliteReadyInfo _arg1 = (SatelliteReadyInfo) data.readTypedObject(SatelliteReadyInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onSatelliteReady(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISatelliteReadyCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISatelliteReadyCallback.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.ISatelliteReadyCallback
            public void onSatelliteReady(int code, SatelliteReadyInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteReadyCallback.DESCRIPTOR);
                    _data.writeInt(code);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
