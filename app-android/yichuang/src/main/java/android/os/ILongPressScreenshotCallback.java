package android.os;

import android.view.MotionEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ILongPressScreenshotCallback extends IInterface {
    public static final String DESCRIPTOR = "android.os.ILongPressScreenshotCallback";

    void deliverPointers(MotionEvent motionEvent) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ILongPressScreenshotCallback {
        @Override // android.os.ILongPressScreenshotCallback
        public void deliverPointers(MotionEvent event) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ILongPressScreenshotCallback {
        static final int TRANSACTION_deliverPointers = 1;

        public Stub() {
            attachInterface(this, ILongPressScreenshotCallback.DESCRIPTOR);
        }

        public static ILongPressScreenshotCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILongPressScreenshotCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ILongPressScreenshotCallback)) {
                return (ILongPressScreenshotCallback) iin;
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
                    return "deliverPointers";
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
                data.enforceInterface(ILongPressScreenshotCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILongPressScreenshotCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    MotionEvent _arg0 = (MotionEvent) data.readTypedObject(MotionEvent.CREATOR);
                    data.enforceNoDataAvail();
                    deliverPointers(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ILongPressScreenshotCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILongPressScreenshotCallback.DESCRIPTOR;
            }

            @Override // android.os.ILongPressScreenshotCallback
            public void deliverPointers(MotionEvent event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ILongPressScreenshotCallback.DESCRIPTOR);
                    _data.writeTypedObject(event, 0);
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
