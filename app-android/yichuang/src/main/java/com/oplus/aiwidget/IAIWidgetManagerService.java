package com.oplus.aiwidget;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.aiwidget.IAIWidgetListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAIWidgetManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.aiwidget.IAIWidgetManagerService";

    void handleShareWindowShow(String str, String str2, int i) throws RemoteException;

    void handleViewTouchEvent(String str, String str2, String str3, int i) throws RemoteException;

    void registerAIWidgetListener(AIWidgetListenerConfig aIWidgetListenerConfig, IAIWidgetListener iAIWidgetListener) throws RemoteException;

    boolean unregisterAIWidgetListener(String str, IAIWidgetListener iAIWidgetListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IAIWidgetManagerService {
        @Override // com.oplus.aiwidget.IAIWidgetManagerService
        public void registerAIWidgetListener(AIWidgetListenerConfig config, IAIWidgetListener listener) throws RemoteException {
        }

        @Override // com.oplus.aiwidget.IAIWidgetManagerService
        public boolean unregisterAIWidgetListener(String packageName, IAIWidgetListener listener) throws RemoteException {
            return false;
        }

        @Override // com.oplus.aiwidget.IAIWidgetManagerService
        public void handleViewTouchEvent(String invokePackageName, String invokeActivityName, String keyword, int viewId) throws RemoteException {
        }

        @Override // com.oplus.aiwidget.IAIWidgetManagerService
        public void handleShareWindowShow(String invokePackageName, String invokeActivityName, int viewId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IAIWidgetManagerService {
        static final int TRANSACTION_handleShareWindowShow = 4;
        static final int TRANSACTION_handleViewTouchEvent = 3;
        static final int TRANSACTION_registerAIWidgetListener = 1;
        static final int TRANSACTION_unregisterAIWidgetListener = 2;

        public Stub() {
            attachInterface(this, IAIWidgetManagerService.DESCRIPTOR);
        }

        public static IAIWidgetManagerService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IAIWidgetManagerService.DESCRIPTOR);
            if (iin != null && (iin instanceof IAIWidgetManagerService)) {
                return (IAIWidgetManagerService) iin;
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
                    return "registerAIWidgetListener";
                case 2:
                    return "unregisterAIWidgetListener";
                case 3:
                    return "handleViewTouchEvent";
                case 4:
                    return "handleShareWindowShow";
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
                data.enforceInterface(IAIWidgetManagerService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IAIWidgetManagerService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    AIWidgetListenerConfig _arg0 = (AIWidgetListenerConfig) data.readTypedObject(AIWidgetListenerConfig.CREATOR);
                    IAIWidgetListener _arg1 = IAIWidgetListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerAIWidgetListener(_arg0, _arg1);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    IAIWidgetListener _arg12 = IAIWidgetListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = unregisterAIWidgetListener(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    String _arg13 = data.readString();
                    String _arg2 = data.readString();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    handleViewTouchEvent(_arg03, _arg13, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    String _arg14 = data.readString();
                    int _arg22 = data.readInt();
                    data.enforceNoDataAvail();
                    handleShareWindowShow(_arg04, _arg14, _arg22);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IAIWidgetManagerService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IAIWidgetManagerService.DESCRIPTOR;
            }

            @Override // com.oplus.aiwidget.IAIWidgetManagerService
            public void registerAIWidgetListener(AIWidgetListenerConfig config, IAIWidgetListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetManagerService.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.aiwidget.IAIWidgetManagerService
            public boolean unregisterAIWidgetListener(String packageName, IAIWidgetListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetManagerService.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.aiwidget.IAIWidgetManagerService
            public void handleViewTouchEvent(String invokePackageName, String invokeActivityName, String keyword, int viewId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetManagerService.DESCRIPTOR);
                    _data.writeString(invokePackageName);
                    _data.writeString(invokeActivityName);
                    _data.writeString(keyword);
                    _data.writeInt(viewId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.aiwidget.IAIWidgetManagerService
            public void handleShareWindowShow(String invokePackageName, String invokeActivityName, int viewId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IAIWidgetManagerService.DESCRIPTOR);
                    _data.writeString(invokePackageName);
                    _data.writeString(invokeActivityName);
                    _data.writeInt(viewId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
