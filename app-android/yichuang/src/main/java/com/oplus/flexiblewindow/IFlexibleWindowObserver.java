package com.oplus.flexiblewindow;

import android.app.ActivityManager;
import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.SurfaceControl;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IFlexibleWindowObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.flexiblewindow.IFlexibleWindowObserver";

    void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException;

    void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException;

    void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException;

    void onTaskRectOrientationChanged(ActivityManager.RunningTaskInfo runningTaskInfo, Rect rect) throws RemoteException;

    void onTaskReparent(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException;

    void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IFlexibleWindowObserver {
        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
        }

        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
        }

        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
        }

        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
        }

        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onTaskReparent(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
        }

        @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
        public void onTaskRectOrientationChanged(ActivityManager.RunningTaskInfo taskInfo, Rect rect) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IFlexibleWindowObserver {
        static final int TRANSACTION_onBackPressedOnTaskRoot = 2;
        static final int TRANSACTION_onTaskAppeared = 3;
        static final int TRANSACTION_onTaskInfoChanged = 4;
        static final int TRANSACTION_onTaskRectOrientationChanged = 7;
        static final int TRANSACTION_onTaskReparent = 6;
        static final int TRANSACTION_onTaskVanished = 5;

        public Stub() {
            attachInterface(this, IFlexibleWindowObserver.DESCRIPTOR);
        }

        public static IFlexibleWindowObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IFlexibleWindowObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IFlexibleWindowObserver)) {
                return (IFlexibleWindowObserver) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "onBackPressedOnTaskRoot";
                case 3:
                    return "onTaskAppeared";
                case 4:
                    return "onTaskInfoChanged";
                case 5:
                    return "onTaskVanished";
                case 6:
                    return "onTaskReparent";
                case 7:
                    return "onTaskRectOrientationChanged";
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
                data.enforceInterface(IFlexibleWindowObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IFlexibleWindowObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    ActivityManager.RunningTaskInfo _arg0 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onBackPressedOnTaskRoot(_arg0);
                    return true;
                case 3:
                    ActivityManager.RunningTaskInfo _arg02 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    SurfaceControl _arg1 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    onTaskAppeared(_arg02, _arg1);
                    return true;
                case 4:
                    ActivityManager.RunningTaskInfo _arg03 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    SurfaceControl _arg12 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    onTaskInfoChanged(_arg03, _arg12);
                    return true;
                case 5:
                    ActivityManager.RunningTaskInfo _arg04 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onTaskVanished(_arg04);
                    return true;
                case 6:
                    ActivityManager.RunningTaskInfo _arg05 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    SurfaceControl _arg13 = (SurfaceControl) data.readTypedObject(SurfaceControl.CREATOR);
                    data.enforceNoDataAvail();
                    onTaskReparent(_arg05, _arg13);
                    return true;
                case 7:
                    ActivityManager.RunningTaskInfo _arg06 = (ActivityManager.RunningTaskInfo) data.readTypedObject(ActivityManager.RunningTaskInfo.CREATOR);
                    Rect _arg14 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    onTaskRectOrientationChanged(_arg06, _arg14);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IFlexibleWindowObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IFlexibleWindowObserver.DESCRIPTOR;
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onBackPressedOnTaskRoot(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onTaskAppeared(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    _data.writeTypedObject(surfaceControl, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onTaskInfoChanged(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    _data.writeTypedObject(surfaceControl, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onTaskVanished(ActivityManager.RunningTaskInfo runningTaskInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onTaskReparent(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(runningTaskInfo, 0);
                    _data.writeTypedObject(surfaceControl, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.flexiblewindow.IFlexibleWindowObserver
            public void onTaskRectOrientationChanged(ActivityManager.RunningTaskInfo taskInfo, Rect rect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFlexibleWindowObserver.DESCRIPTOR);
                    _data.writeTypedObject(taskInfo, 0);
                    _data.writeTypedObject(rect, 0);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 6;
        }
    }
}
