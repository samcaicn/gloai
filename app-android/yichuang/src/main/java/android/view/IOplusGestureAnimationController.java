package android.view;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
public interface IOplusGestureAnimationController extends IInterface {
    public static final String DESCRIPTOR = "android.view.IOplusGestureAnimationController";

    void finishGestureAnimation(Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static class Default implements IOplusGestureAnimationController {
        @Override // android.view.IOplusGestureAnimationController
        public void finishGestureAnimation(Bundle bOptions) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
    public static abstract class Stub extends Binder implements IOplusGestureAnimationController {
        static final int TRANSACTION_finishGestureAnimation = 1;

        public Stub() {
            attachInterface(this, IOplusGestureAnimationController.DESCRIPTOR);
        }

        public static IOplusGestureAnimationController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusGestureAnimationController.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusGestureAnimationController)) {
                return (IOplusGestureAnimationController) iin;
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
                    return "finishGestureAnimation";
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
                data.enforceInterface(IOplusGestureAnimationController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusGestureAnimationController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    Bundle _arg0 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    finishGestureAnimation(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_31_039.dex */
        private static class Proxy implements IOplusGestureAnimationController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusGestureAnimationController.DESCRIPTOR;
            }

            @Override // android.view.IOplusGestureAnimationController
            public void finishGestureAnimation(Bundle bOptions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusGestureAnimationController.DESCRIPTOR);
                    _data.writeTypedObject(bOptions, 0);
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
