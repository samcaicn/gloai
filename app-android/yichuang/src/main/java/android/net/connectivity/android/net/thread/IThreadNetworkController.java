package android.net.connectivity.android.net.thread;

import android.net.connectivity.android.net.thread.IActiveOperationalDatasetReceiver;
import android.net.connectivity.android.net.thread.IOperationReceiver;
import android.net.connectivity.android.net.thread.IOperationalDatasetCallback;
import android.net.connectivity.android.net.thread.IStateCallback;
import android.net.thread.ActiveOperationalDataset;
import android.net.thread.PendingOperationalDataset;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface IThreadNetworkController extends IInterface {
    public static final String DESCRIPTOR = "android.net.connectivity.android.net.thread.IThreadNetworkController";

    void createRandomizedDataset(String str, IActiveOperationalDatasetReceiver iActiveOperationalDatasetReceiver) throws RemoteException;

    int getThreadVersion() throws RemoteException;

    void join(ActiveOperationalDataset activeOperationalDataset, IOperationReceiver iOperationReceiver) throws RemoteException;

    void leave(IOperationReceiver iOperationReceiver) throws RemoteException;

    void registerOperationalDatasetCallback(IOperationalDatasetCallback iOperationalDatasetCallback) throws RemoteException;

    void registerStateCallback(IStateCallback iStateCallback) throws RemoteException;

    void scheduleMigration(PendingOperationalDataset pendingOperationalDataset, IOperationReceiver iOperationReceiver) throws RemoteException;

    void setChannelMaxPowers(ChannelMaxPower[] channelMaxPowerArr, IOperationReceiver iOperationReceiver) throws RemoteException;

    void setEnabled(boolean z, IOperationReceiver iOperationReceiver) throws RemoteException;

    void setTestNetworkAsUpstream(String str, IOperationReceiver iOperationReceiver) throws RemoteException;

    void unregisterOperationalDatasetCallback(IOperationalDatasetCallback iOperationalDatasetCallback) throws RemoteException;

    void unregisterStateCallback(IStateCallback iStateCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements IThreadNetworkController {
        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void registerStateCallback(IStateCallback callback) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void unregisterStateCallback(IStateCallback callback) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void registerOperationalDatasetCallback(IOperationalDatasetCallback callback) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void unregisterOperationalDatasetCallback(IOperationalDatasetCallback callback) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void join(ActiveOperationalDataset activeOpDataset, IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void scheduleMigration(PendingOperationalDataset pendingOpDataset, IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void leave(IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void setTestNetworkAsUpstream(String testNetworkInterfaceName, IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void setChannelMaxPowers(ChannelMaxPower[] channelMaxPowers, IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public int getThreadVersion() throws RemoteException {
            return 0;
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void createRandomizedDataset(String networkName, IActiveOperationalDatasetReceiver receiver) throws RemoteException {
        }

        @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
        public void setEnabled(boolean enabled, IOperationReceiver receiver) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements IThreadNetworkController {
        static final int TRANSACTION_createRandomizedDataset = 11;
        static final int TRANSACTION_getThreadVersion = 10;
        static final int TRANSACTION_join = 5;
        static final int TRANSACTION_leave = 7;
        static final int TRANSACTION_registerOperationalDatasetCallback = 3;
        static final int TRANSACTION_registerStateCallback = 1;
        static final int TRANSACTION_scheduleMigration = 6;
        static final int TRANSACTION_setChannelMaxPowers = 9;
        static final int TRANSACTION_setEnabled = 12;
        static final int TRANSACTION_setTestNetworkAsUpstream = 8;
        static final int TRANSACTION_unregisterOperationalDatasetCallback = 4;
        static final int TRANSACTION_unregisterStateCallback = 2;

        public Stub() {
            attachInterface(this, IThreadNetworkController.DESCRIPTOR);
        }

        public static IThreadNetworkController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IThreadNetworkController.DESCRIPTOR);
            if (iin != null && (iin instanceof IThreadNetworkController)) {
                return (IThreadNetworkController) iin;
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
                    return "registerStateCallback";
                case 2:
                    return "unregisterStateCallback";
                case 3:
                    return "registerOperationalDatasetCallback";
                case 4:
                    return "unregisterOperationalDatasetCallback";
                case 5:
                    return "join";
                case 6:
                    return "scheduleMigration";
                case 7:
                    return "leave";
                case 8:
                    return "setTestNetworkAsUpstream";
                case 9:
                    return "setChannelMaxPowers";
                case 10:
                    return "getThreadVersion";
                case 11:
                    return "createRandomizedDataset";
                case 12:
                    return "setEnabled";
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
                data.enforceInterface(IThreadNetworkController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IThreadNetworkController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IStateCallback _arg0 = IStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerStateCallback(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    IStateCallback _arg02 = IStateCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterStateCallback(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    IOperationalDatasetCallback _arg03 = IOperationalDatasetCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerOperationalDatasetCallback(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    IOperationalDatasetCallback _arg04 = IOperationalDatasetCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    unregisterOperationalDatasetCallback(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    ActiveOperationalDataset _arg05 = (ActiveOperationalDataset) data.readTypedObject(ActiveOperationalDataset.CREATOR);
                    IOperationReceiver _arg1 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    join(_arg05, _arg1);
                    reply.writeNoException();
                    return true;
                case 6:
                    PendingOperationalDataset _arg06 = (PendingOperationalDataset) data.readTypedObject(PendingOperationalDataset.CREATOR);
                    IOperationReceiver _arg12 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    scheduleMigration(_arg06, _arg12);
                    reply.writeNoException();
                    return true;
                case 7:
                    IOperationReceiver _arg07 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    leave(_arg07);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    IOperationReceiver _arg13 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setTestNetworkAsUpstream(_arg08, _arg13);
                    reply.writeNoException();
                    return true;
                case 9:
                    ChannelMaxPower[] _arg09 = (ChannelMaxPower[]) data.createTypedArray(ChannelMaxPower.CREATOR);
                    IOperationReceiver _arg14 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setChannelMaxPowers(_arg09, _arg14);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _result = getThreadVersion();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    IActiveOperationalDatasetReceiver _arg15 = IActiveOperationalDatasetReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    createRandomizedDataset(_arg010, _arg15);
                    reply.writeNoException();
                    return true;
                case 12:
                    boolean _arg011 = data.readBoolean();
                    IOperationReceiver _arg16 = IOperationReceiver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    setEnabled(_arg011, _arg16);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements IThreadNetworkController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IThreadNetworkController.DESCRIPTOR;
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void registerStateCallback(IStateCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void unregisterStateCallback(IStateCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void registerOperationalDatasetCallback(IOperationalDatasetCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void unregisterOperationalDatasetCallback(IOperationalDatasetCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void join(ActiveOperationalDataset activeOpDataset, IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeTypedObject(activeOpDataset, 0);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void scheduleMigration(PendingOperationalDataset pendingOpDataset, IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeTypedObject(pendingOpDataset, 0);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void leave(IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void setTestNetworkAsUpstream(String testNetworkInterfaceName, IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeString(testNetworkInterfaceName);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void setChannelMaxPowers(ChannelMaxPower[] channelMaxPowers, IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeTypedArray(channelMaxPowers, 0);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public int getThreadVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void createRandomizedDataset(String networkName, IActiveOperationalDatasetReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeString(networkName);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.net.connectivity.android.net.thread.IThreadNetworkController
            public void setEnabled(boolean enabled, IOperationReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThreadNetworkController.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    _data.writeStrongInterface(receiver);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 11;
        }
    }
}
