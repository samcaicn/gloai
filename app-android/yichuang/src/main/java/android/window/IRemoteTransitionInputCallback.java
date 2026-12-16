package android.window;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IRemoteTransitionInputCallback extends IInterface {
    public static final String DESCRIPTOR = "android.window.IRemoteTransitionInputCallback";

    void notifyInterceptKeyEvent(KeyEvent keyEvent) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IRemoteTransitionInputCallback {
        @Override // android.window.IRemoteTransitionInputCallback
        public void notifyInterceptKeyEvent(KeyEvent ev) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IRemoteTransitionInputCallback {
        static final int TRANSACTION_notifyInterceptKeyEvent = 1;

        public Stub() {
            attachInterface(this, IRemoteTransitionInputCallback.DESCRIPTOR);
        }

        public static IRemoteTransitionInputCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IRemoteTransitionInputCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IRemoteTransitionInputCallback)) {
                return (IRemoteTransitionInputCallback) iin;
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
                    return "notifyInterceptKeyEvent";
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
                data.enforceInterface(IRemoteTransitionInputCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IRemoteTransitionInputCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    KeyEvent _arg0 = (KeyEvent) data.readTypedObject(KeyEvent.CREATOR);
                    data.enforceNoDataAvail();
                    notifyInterceptKeyEvent(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IRemoteTransitionInputCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IRemoteTransitionInputCallback.DESCRIPTOR;
            }

            @Override // android.window.IRemoteTransitionInputCallback
            public void notifyInterceptKeyEvent(KeyEvent ev) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IRemoteTransitionInputCallback.DESCRIPTOR);
                    _data.writeTypedObject(ev, 0);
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
