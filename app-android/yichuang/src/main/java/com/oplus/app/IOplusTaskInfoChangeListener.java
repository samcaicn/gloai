package com.oplus.app;

import android.app.ActivityManager;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusTaskInfoChangeListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.app.IOplusTaskInfoChangeListener";

    void onVisibleTasksInfoChange(List<ActivityManager.RunningTaskInfo> list) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusTaskInfoChangeListener {
        @Override // com.oplus.app.IOplusTaskInfoChangeListener
        public void onVisibleTasksInfoChange(List<ActivityManager.RunningTaskInfo> tasks) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusTaskInfoChangeListener {
        static final int TRANSACTION_onVisibleTasksInfoChange = 1;

        public Stub() {
            attachInterface(this, IOplusTaskInfoChangeListener.DESCRIPTOR);
        }

        public static IOplusTaskInfoChangeListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusTaskInfoChangeListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusTaskInfoChangeListener)) {
                return (IOplusTaskInfoChangeListener) iin;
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
                    return "onVisibleTasksInfoChange";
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
                data.enforceInterface(IOplusTaskInfoChangeListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusTaskInfoChangeListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    List<ActivityManager.RunningTaskInfo> _arg0 = data.createTypedArrayList(ActivityManager.RunningTaskInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onVisibleTasksInfoChange(_arg0);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusTaskInfoChangeListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusTaskInfoChangeListener.DESCRIPTOR;
            }

            @Override // com.oplus.app.IOplusTaskInfoChangeListener
            public void onVisibleTasksInfoChange(List<ActivityManager.RunningTaskInfo> tasks) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusTaskInfoChangeListener.DESCRIPTOR);
                    _data.writeTypedList(tasks, 0);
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
