package com.oplus.vrr;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOPlusInfoMonitorListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.vrr.IOPlusInfoMonitorListener";

    boolean match(IOPlusInfoMonitorListener iOPlusInfoMonitorListener) throws RemoteException;

    void onEvent(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOPlusInfoMonitorListener {
        @Override // com.oplus.vrr.IOPlusInfoMonitorListener
        public void onEvent(String status) throws RemoteException {
        }

        @Override // com.oplus.vrr.IOPlusInfoMonitorListener
        public boolean match(IOPlusInfoMonitorListener obj) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOPlusInfoMonitorListener {
        static final int TRANSACTION_match = 2;
        static final int TRANSACTION_onEvent = 1;

        public Stub() {
            attachInterface(this, IOPlusInfoMonitorListener.DESCRIPTOR);
        }

        public static IOPlusInfoMonitorListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOPlusInfoMonitorListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IOPlusInfoMonitorListener)) {
                return (IOPlusInfoMonitorListener) iin;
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
                    return "onEvent";
                case 2:
                    return "match";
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
                data.enforceInterface(IOPlusInfoMonitorListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOPlusInfoMonitorListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    onEvent(_arg0);
                    return true;
                case 2:
                    IOPlusInfoMonitorListener _arg02 = asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = match(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        public static class Proxy implements IOPlusInfoMonitorListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOPlusInfoMonitorListener.DESCRIPTOR;
            }

            @Override // com.oplus.vrr.IOPlusInfoMonitorListener
            public void onEvent(String status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOPlusInfoMonitorListener.DESCRIPTOR);
                    _data.writeString(status);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.vrr.IOPlusInfoMonitorListener
            public boolean match(IOPlusInfoMonitorListener obj) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOPlusInfoMonitorListener.DESCRIPTOR);
                    _data.writeStrongInterface(obj);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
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
