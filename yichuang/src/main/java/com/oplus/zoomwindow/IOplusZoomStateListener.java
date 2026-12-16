package com.oplus.zoomwindow;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusZoomStateListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.zoomwindow.IOplusZoomStateListener";

    void onZoomStateChanged(OplusZoomWindowInfo oplusZoomWindowInfo) throws RemoteException;

    void onZoomWindowHide(OplusZoomWindowInfo oplusZoomWindowInfo) throws RemoteException;

    void onZoomWindowShow(OplusZoomWindowInfo oplusZoomWindowInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusZoomStateListener {
        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomWindowShow(OplusZoomWindowInfo info) throws RemoteException {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomStateChanged(OplusZoomWindowInfo info) throws RemoteException {
        }

        @Override // com.oplus.zoomwindow.IOplusZoomStateListener
        public void onZoomWindowHide(OplusZoomWindowInfo info) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusZoomStateListener {
        static final int TRANSACTION_onZoomStateChanged = 2;
        static final int TRANSACTION_onZoomWindowHide = 3;
        static final int TRANSACTION_onZoomWindowShow = 1;

        public Stub() {
            attachInterface(this, IOplusZoomStateListener.DESCRIPTOR);
        }

        public static IOplusZoomStateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusZoomStateListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusZoomStateListener)) {
                return (IOplusZoomStateListener) iin;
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
                    return "onZoomWindowShow";
                case 2:
                    return "onZoomStateChanged";
                case 3:
                    return "onZoomWindowHide";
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
                data.enforceInterface(IOplusZoomStateListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusZoomStateListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    OplusZoomWindowInfo _arg0 = (OplusZoomWindowInfo) data.readTypedObject(OplusZoomWindowInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onZoomWindowShow(_arg0);
                    return true;
                case 2:
                    OplusZoomWindowInfo _arg02 = (OplusZoomWindowInfo) data.readTypedObject(OplusZoomWindowInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onZoomStateChanged(_arg02);
                    return true;
                case 3:
                    OplusZoomWindowInfo _arg03 = (OplusZoomWindowInfo) data.readTypedObject(OplusZoomWindowInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onZoomWindowHide(_arg03);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusZoomStateListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusZoomStateListener.DESCRIPTOR;
            }

            @Override // com.oplus.zoomwindow.IOplusZoomStateListener
            public void onZoomWindowShow(OplusZoomWindowInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusZoomStateListener.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomStateListener
            public void onZoomStateChanged(OplusZoomWindowInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusZoomStateListener.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.zoomwindow.IOplusZoomStateListener
            public void onZoomWindowHide(OplusZoomWindowInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusZoomStateListener.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 2;
        }
    }
}
