package com.oplus.flexiblewindow;

import android.app.ActivityManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IFlexibleTaskListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flexiblewindow.IFlexibleTaskListener";

    void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IFlexibleTaskListener {
        @Override // com.oplus.flexiblewindow.IFlexibleTaskListener
        public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int event) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IFlexibleTaskListener {
        static final int TRANSACTION_notifySystemEvent = 1;

        public Stub() {
            attachInterface(this, IFlexibleTaskListener.DESCRIPTOR);
        }

        public static IFlexibleTaskListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IFlexibleTaskListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IFlexibleTaskListener)) {
                return (IFlexibleTaskListener) iin;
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
                    return "notifySystemEvent";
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
                data.enforceInterface(IFlexibleTaskListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IFlexibleTaskListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ActivityManager.RunningTaskInfo _arg0 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    notifySystemEvent(_arg0, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IFlexibleTaskListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IFlexibleTaskListener.DESCRIPTOR;
            }

            @Override // com.oplus.flexiblewindow.IFlexibleTaskListener
            public void notifySystemEvent(ActivityManager.RunningTaskInfo runningTaskInfo, int event) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleTaskListener.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    _data.writeInt(event);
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
