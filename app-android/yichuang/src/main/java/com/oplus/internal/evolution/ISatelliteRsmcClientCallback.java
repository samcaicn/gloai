package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISatelliteRsmcClientCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.ISatelliteRsmcClientCallback";

    void onServiceConnect(boolean z) throws RemoteException;

    void onStateChanged(int i) throws RemoteException;

    void queryStateResponse(boolean z) throws RemoteException;

    void readRsmcFileResponse(int i, byte[] bArr) throws RemoteException;

    void sendData(int i, int i2, byte[] bArr) throws RemoteException;

    void writeRsmcFileResponse(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ISatelliteRsmcClientCallback {
        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void onServiceConnect(boolean state) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void onStateChanged(int state) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void queryStateResponse(boolean on) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void sendData(int type, int len, byte[] data) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void writeRsmcFileResponse(int result) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
        public void readRsmcFileResponse(int len, byte[] data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ISatelliteRsmcClientCallback {
        static final int TRANSACTION_onServiceConnect = 1;
        static final int TRANSACTION_onStateChanged = 2;
        static final int TRANSACTION_queryStateResponse = 3;
        static final int TRANSACTION_readRsmcFileResponse = 6;
        static final int TRANSACTION_sendData = 4;
        static final int TRANSACTION_writeRsmcFileResponse = 5;

        public Stub() {
            attachInterface(this, ISatelliteRsmcClientCallback.DESCRIPTOR);
        }

        public static ISatelliteRsmcClientCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISatelliteRsmcClientCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISatelliteRsmcClientCallback)) {
                return (ISatelliteRsmcClientCallback) iin;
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
                    return "onServiceConnect";
                case 2:
                    return "onStateChanged";
                case 3:
                    return "queryStateResponse";
                case 4:
                    return "sendData";
                case 5:
                    return "writeRsmcFileResponse";
                case 6:
                    return "readRsmcFileResponse";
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
                data.enforceInterface(ISatelliteRsmcClientCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISatelliteRsmcClientCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onServiceConnect(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onStateChanged(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    boolean _arg03 = data.readBoolean();
                    data.enforceNoDataAvail();
                    queryStateResponse(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg1 = data.readInt();
                    byte[] _arg2 = data.createByteArray();
                    data.enforceNoDataAvail();
                    sendData(_arg04, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    writeRsmcFileResponse(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    byte[] _arg12 = data.createByteArray();
                    data.enforceNoDataAvail();
                    readRsmcFileResponse(_arg06, _arg12);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISatelliteRsmcClientCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISatelliteRsmcClientCallback.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void onServiceConnect(boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeBoolean(state);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void onStateChanged(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void queryStateResponse(boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeBoolean(on);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void sendData(int type, int len, byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(len);
                    _data.writeByteArray(data);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void writeRsmcFileResponse(int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeInt(result);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteRsmcClientCallback
            public void readRsmcFileResponse(int len, byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteRsmcClientCallback.DESCRIPTOR);
                    _data.writeInt(len);
                    _data.writeByteArray(data);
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
