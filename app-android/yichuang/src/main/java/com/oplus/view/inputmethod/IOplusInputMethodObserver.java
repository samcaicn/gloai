package com.oplus.view.inputmethod;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusInputMethodObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.view.inputmethod.IOplusInputMethodObserver";
    public static final int FLAG_VISIBILITY = 1;

    void onVisibilityChanged(boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusInputMethodObserver {
        @Override // com.oplus.view.inputmethod.IOplusInputMethodObserver
        public void onVisibilityChanged(boolean isVisible) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusInputMethodObserver {
        static final int TRANSACTION_onVisibilityChanged = 1;

        public Stub() {
            attachInterface(this, IOplusInputMethodObserver.DESCRIPTOR);
        }

        public static IOplusInputMethodObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusInputMethodObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusInputMethodObserver)) {
                return (IOplusInputMethodObserver) iin;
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
                    return "onVisibilityChanged";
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
                data.enforceInterface(IOplusInputMethodObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusInputMethodObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onVisibilityChanged(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusInputMethodObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusInputMethodObserver.DESCRIPTOR;
            }

            @Override // com.oplus.view.inputmethod.IOplusInputMethodObserver
            public void onVisibilityChanged(boolean isVisible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodObserver.DESCRIPTOR);
                    _data.writeBoolean(isVisible);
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
