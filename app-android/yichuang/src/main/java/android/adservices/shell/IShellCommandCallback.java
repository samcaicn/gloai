package android.adservices.shell;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IShellCommandCallback extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.shell.IShellCommandCallback";

    void onResult(ShellCommandResult shellCommandResult) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IShellCommandCallback {
        @Override // android.adservices.shell.IShellCommandCallback
        public void onResult(ShellCommandResult result) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IShellCommandCallback {
        static final int TRANSACTION_onResult = 1;

        public Stub() {
            attachInterface(this, IShellCommandCallback.DESCRIPTOR);
        }

        public static IShellCommandCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IShellCommandCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IShellCommandCallback)) {
                return (IShellCommandCallback) iin;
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
                    return "onResult";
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
                data.enforceInterface(IShellCommandCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IShellCommandCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ShellCommandResult _arg0 = (ShellCommandResult) data.readTypedObject(ShellCommandResult.CREATOR);
                    onResult(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IShellCommandCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IShellCommandCallback.DESCRIPTOR;
            }

            @Override // android.adservices.shell.IShellCommandCallback
            public void onResult(ShellCommandResult result) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellCommandCallback.DESCRIPTOR);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 0;
        }
    }
}
