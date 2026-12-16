package android.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.PackageTagsList;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusAppOpsResourcesManager extends IInterface {
    public static final String DESCRIPTOR = "android.app.IOplusAppOpsResourcesManager";

    List readCustomizedAppOps(int i) throws RemoteException;

    void setMode(int i, int i2, String str, int i3) throws RemoteException;

    void setUidMode(String str, int i, int i2) throws RemoteException;

    void setUserRestriction(int i, boolean z, IBinder iBinder, PackageTagsList packageTagsList) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusAppOpsResourcesManager {
        @Override // android.app.IOplusAppOpsResourcesManager
        public List readCustomizedAppOps(int opcode) throws RemoteException {
            return null;
        }

        @Override // android.app.IOplusAppOpsResourcesManager
        public void setUserRestriction(int code, boolean restricted, IBinder binder, PackageTagsList exceptionPackages) throws RemoteException {
        }

        @Override // android.app.IOplusAppOpsResourcesManager
        public void setUidMode(String appOp, int uid, int mode) throws RemoteException {
        }

        @Override // android.app.IOplusAppOpsResourcesManager
        public void setMode(int code, int uid, String packageName, int mode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusAppOpsResourcesManager {
        static final int TRANSACTION_readCustomizedAppOps = 1;
        static final int TRANSACTION_setMode = 4;
        static final int TRANSACTION_setUidMode = 3;
        static final int TRANSACTION_setUserRestriction = 2;

        public Stub() {
            attachInterface(this, IOplusAppOpsResourcesManager.DESCRIPTOR);
        }

        public static IOplusAppOpsResourcesManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusAppOpsResourcesManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusAppOpsResourcesManager)) {
                return (IOplusAppOpsResourcesManager) iin;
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
                    return "readCustomizedAppOps";
                case 2:
                    return "setUserRestriction";
                case 3:
                    return "setUidMode";
                case 4:
                    return "setMode";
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
                data.enforceInterface(IOplusAppOpsResourcesManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusAppOpsResourcesManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    List _result = readCustomizedAppOps(_arg0);
                    reply.writeNoException();
                    reply.writeList(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    IBinder _arg2 = data.readStrongBinder();
                    PackageTagsList _arg3 = (PackageTagsList) data.readTypedObject(PackageTagsList.CREATOR);
                    data.enforceNoDataAvail();
                    setUserRestriction(_arg02, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg12 = data.readInt();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    setUidMode(_arg03, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg13 = data.readInt();
                    String _arg23 = data.readString();
                    int _arg32 = data.readInt();
                    data.enforceNoDataAvail();
                    setMode(_arg04, _arg13, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusAppOpsResourcesManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusAppOpsResourcesManager.DESCRIPTOR;
            }

            @Override // android.app.IOplusAppOpsResourcesManager
            public List readCustomizedAppOps(int opcode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusAppOpsResourcesManager.DESCRIPTOR);
                    _data.writeInt(opcode);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusAppOpsResourcesManager
            public void setUserRestriction(int code, boolean restricted, IBinder binder, PackageTagsList exceptionPackages) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusAppOpsResourcesManager.DESCRIPTOR);
                    _data.writeInt(code);
                    _data.writeBoolean(restricted);
                    _data.writeStrongBinder(binder);
                    _data.writeTypedObject(exceptionPackages, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusAppOpsResourcesManager
            public void setUidMode(String appOp, int uid, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusAppOpsResourcesManager.DESCRIPTOR);
                    _data.writeString(appOp);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.app.IOplusAppOpsResourcesManager
            public void setMode(int code, int uid, String packageName, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusAppOpsResourcesManager.DESCRIPTOR);
                    _data.writeInt(code);
                    _data.writeInt(uid);
                    _data.writeString(packageName);
                    _data.writeInt(mode);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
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
