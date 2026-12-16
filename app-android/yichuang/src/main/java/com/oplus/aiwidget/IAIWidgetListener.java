package com.oplus.aiwidget;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAIWidgetListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiwidget.IAIWidgetListener";

    void onShareWindowShow(int i) throws RemoteException;

    void onViewTouchEvent(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IAIWidgetListener {
        @Override // com.oplus.aiwidget.IAIWidgetListener
        public void onViewTouchEvent(int viewId) throws RemoteException {
        }

        @Override // com.oplus.aiwidget.IAIWidgetListener
        public void onShareWindowShow(int viewId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IAIWidgetListener {
        static final int TRANSACTION_onShareWindowShow = 2;
        static final int TRANSACTION_onViewTouchEvent = 1;

        public Stub() {
            attachInterface(this, IAIWidgetListener.DESCRIPTOR);
        }

        public static IAIWidgetListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAIWidgetListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IAIWidgetListener)) {
                return (IAIWidgetListener) iin;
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
                    return "onViewTouchEvent";
                case 2:
                    return "onShareWindowShow";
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
                data.enforceInterface(IAIWidgetListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAIWidgetListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onViewTouchEvent(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onShareWindowShow(_arg02);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IAIWidgetListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAIWidgetListener.DESCRIPTOR;
            }

            @Override // com.oplus.aiwidget.IAIWidgetListener
            public void onViewTouchEvent(int viewId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetListener.DESCRIPTOR);
                    _data.writeInt(viewId);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.aiwidget.IAIWidgetListener
            public void onShareWindowShow(int viewId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetListener.DESCRIPTOR);
                    _data.writeInt(viewId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
