package android.os;

import com.oplus.os.IOplusOnVibratorStateChangedListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusVibratorManager extends IInterface {
    public static final String DESCRIPTOR = "android.os.IOplusVibratorManager";

    void addVibratorStateListener(IOplusOnVibratorStateChangedListener iOplusOnVibratorStateChangedListener) throws RemoteException;

    boolean blockVibration(String str, boolean z, IBinder iBinder) throws RemoteException;

    boolean isVibrating() throws RemoteException;

    void removeVibratorStateListener(IOplusOnVibratorStateChangedListener iOplusOnVibratorStateChangedListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusVibratorManager {
        @Override // android.os.IOplusVibratorManager
        public void addVibratorStateListener(IOplusOnVibratorStateChangedListener listener) throws RemoteException {
        }

        @Override // android.os.IOplusVibratorManager
        public void removeVibratorStateListener(IOplusOnVibratorStateChangedListener listener) throws RemoteException {
        }

        @Override // android.os.IOplusVibratorManager
        public boolean isVibrating() throws RemoteException {
            return false;
        }

        @Override // android.os.IOplusVibratorManager
        public boolean blockVibration(String opPkg, boolean block, IBinder token) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusVibratorManager {
        static final int TRANSACTION_addVibratorStateListener = 1;
        static final int TRANSACTION_blockVibration = 4;
        static final int TRANSACTION_isVibrating = 3;
        static final int TRANSACTION_removeVibratorStateListener = 2;

        public Stub() {
            attachInterface(this, IOplusVibratorManager.DESCRIPTOR);
        }

        public static IOplusVibratorManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusVibratorManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusVibratorManager)) {
                return (IOplusVibratorManager) iin;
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
                    return "addVibratorStateListener";
                case 2:
                    return "removeVibratorStateListener";
                case 3:
                    return "isVibrating";
                case 4:
                    return "blockVibration";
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
                data.enforceInterface(IOplusVibratorManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusVibratorManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IOplusOnVibratorStateChangedListener _arg0 = IOplusOnVibratorStateChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    addVibratorStateListener(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    IOplusOnVibratorStateChangedListener _arg02 = IOplusOnVibratorStateChangedListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    removeVibratorStateListener(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    boolean _result = isVibrating();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    boolean _arg1 = data.readBoolean();
                    IBinder _arg2 = data.readStrongBinder();
                    data.enforceNoDataAvail();
                    boolean _result2 = blockVibration(_arg03, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusVibratorManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusVibratorManager.DESCRIPTOR;
            }

            @Override // android.os.IOplusVibratorManager
            public void addVibratorStateListener(IOplusOnVibratorStateChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusVibratorManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IOplusVibratorManager
            public void removeVibratorStateListener(IOplusOnVibratorStateChangedListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusVibratorManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IOplusVibratorManager
            public boolean isVibrating() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusVibratorManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.os.IOplusVibratorManager
            public boolean blockVibration(String opPkg, boolean block, IBinder token) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusVibratorManager.DESCRIPTOR);
                    _data.writeString(opPkg);
                    _data.writeBoolean(block);
                    _data.writeStrongBinder(token);
                    this.mRemote.transact(4, _data, _reply, 0);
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
            return 3;
        }
    }
}
