package com.oplus.os;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusPreOdex extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.os.IOplusPreOdex";

    void cleanup(String str) throws RemoteException;

    void dexoptNextPackage(String str) throws RemoteException;

    String dump(String str) throws RemoteException;

    void getOdrefreshStatus() throws RemoteException;

    float getProgress(String str) throws RemoteException;

    void interruptOtaDexopt() throws RemoteException;

    boolean isDone(String str) throws RemoteException;

    String nextDexoptCommand(String str) throws RemoteException;

    void prepare(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOplusPreOdex {
        @Override // com.oplus.os.IOplusPreOdex
        public void prepare(String type) throws RemoteException {
        }

        @Override // com.oplus.os.IOplusPreOdex
        public void cleanup(String type) throws RemoteException {
        }

        @Override // com.oplus.os.IOplusPreOdex
        public boolean isDone(String type) throws RemoteException {
            return false;
        }

        @Override // com.oplus.os.IOplusPreOdex
        public float getProgress(String type) throws RemoteException {
            return 0.0f;
        }

        @Override // com.oplus.os.IOplusPreOdex
        public void dexoptNextPackage(String type) throws RemoteException {
        }

        @Override // com.oplus.os.IOplusPreOdex
        public String nextDexoptCommand(String type) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusPreOdex
        public String dump(String type) throws RemoteException {
            return null;
        }

        @Override // com.oplus.os.IOplusPreOdex
        public void interruptOtaDexopt() throws RemoteException {
        }

        @Override // com.oplus.os.IOplusPreOdex
        public void getOdrefreshStatus() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOplusPreOdex {
        static final int TRANSACTION_cleanup = 2;
        static final int TRANSACTION_dexoptNextPackage = 5;
        static final int TRANSACTION_dump = 7;
        static final int TRANSACTION_getOdrefreshStatus = 9;
        static final int TRANSACTION_getProgress = 4;
        static final int TRANSACTION_interruptOtaDexopt = 8;
        static final int TRANSACTION_isDone = 3;
        static final int TRANSACTION_nextDexoptCommand = 6;
        static final int TRANSACTION_prepare = 1;

        public Stub() {
            attachInterface(this, IOplusPreOdex.DESCRIPTOR);
        }

        public static IOplusPreOdex asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusPreOdex.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusPreOdex)) {
                return (IOplusPreOdex) iin;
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
                    return "prepare";
                case 2:
                    return "cleanup";
                case 3:
                    return "isDone";
                case 4:
                    return "getProgress";
                case 5:
                    return "dexoptNextPackage";
                case 6:
                    return "nextDexoptCommand";
                case 7:
                    return "dump";
                case 8:
                    return "interruptOtaDexopt";
                case 9:
                    return "getOdrefreshStatus";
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
                data.enforceInterface(IOplusPreOdex.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusPreOdex.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    prepare(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    cleanup(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = isDone(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    float _result2 = getProgress(_arg04);
                    reply.writeNoException();
                    reply.writeFloat(_result2);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    dexoptNextPackage(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    String _result3 = nextDexoptCommand(_arg06);
                    reply.writeNoException();
                    reply.writeString(_result3);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    String _result4 = dump(_arg07);
                    reply.writeNoException();
                    reply.writeString(_result4);
                    return true;
                case 8:
                    interruptOtaDexopt();
                    reply.writeNoException();
                    return true;
                case 9:
                    getOdrefreshStatus();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IOplusPreOdex {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusPreOdex.DESCRIPTOR;
            }

            @Override // com.oplus.os.IOplusPreOdex
            public void prepare(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public void cleanup(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public boolean isDone(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public float getProgress(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public void dexoptNextPackage(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public String nextDexoptCommand(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public String dump(String type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    _data.writeString(type);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public void interruptOtaDexopt() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.os.IOplusPreOdex
            public void getOdrefreshStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusPreOdex.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 8;
        }
    }
}
