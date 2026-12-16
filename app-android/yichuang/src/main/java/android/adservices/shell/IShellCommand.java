package android.adservices.shell;

import android.adservices.shell.IShellCommandCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
public interface IShellCommand extends IInterface {
    public static final String DESCRIPTOR = "android.adservices.shell.IShellCommand";

    void runShellCommand(ShellCommandParam shellCommandParam, IShellCommandCallback iShellCommandCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static class Default implements IShellCommand {
        @Override // android.adservices.shell.IShellCommand
        public void runShellCommand(ShellCommandParam request, IShellCommandCallback callback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
    public static abstract class Stub extends Binder implements IShellCommand {
        static final int TRANSACTION_runShellCommand = 1;

        public Stub() {
            attachInterface(this, IShellCommand.DESCRIPTOR);
        }

        public static IShellCommand asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IShellCommand.DESCRIPTOR);
            if (iin != null && (iin instanceof IShellCommand)) {
                return (IShellCommand) iin;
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
                    return "runShellCommand";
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
                data.enforceInterface(IShellCommand.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IShellCommand.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ShellCommandParam _arg0 = (ShellCommandParam) data.readTypedObject(ShellCommandParam.CREATOR);
                    IShellCommandCallback _arg1 = IShellCommandCallback.Stub.asInterface(data.readStrongBinder());
                    runShellCommand(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_43_039.dex */
        private static class Proxy implements IShellCommand {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IShellCommand.DESCRIPTOR;
            }

            @Override // android.adservices.shell.IShellCommand
            public void runShellCommand(ShellCommandParam request, IShellCommandCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IShellCommand.DESCRIPTOR);
                    _data.writeTypedObject(request, 0);
                    _data.writeStrongInterface(callback);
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
