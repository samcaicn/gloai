package com.oplus.hardware.camera2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusCameraDeviceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.hardware.camera2.IOplusCameraDeviceCallback";
    public static final int ERROR_CAMERA_INVALID_ERROR = -1;
    public static final int ERROR_CAMERA_STATELLITE_CONFLICT = 0;

    void onDeviceOpened(int i, String str) throws RemoteException;

    void onDisconnected(int i, String str) throws RemoteException;

    void onInterceptOpen(int i, String str, int i2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusCameraDeviceCallback {
        @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
        public void onDeviceOpened(int cameraId, String packageName) throws RemoteException {
        }

        @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
        public void onDisconnected(int cameraId, String packageName) throws RemoteException {
        }

        @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
        public void onInterceptOpen(int cameraId, String packageName, int errorCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusCameraDeviceCallback {
        static final int TRANSACTION_onDeviceOpened = 1;
        static final int TRANSACTION_onDisconnected = 2;
        static final int TRANSACTION_onInterceptOpen = 3;

        public Stub() {
            attachInterface(this, IOplusCameraDeviceCallback.DESCRIPTOR);
        }

        public static IOplusCameraDeviceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusCameraDeviceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusCameraDeviceCallback)) {
                return (IOplusCameraDeviceCallback) iin;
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
                    return "onDeviceOpened";
                case 2:
                    return "onDisconnected";
                case 3:
                    return "onInterceptOpen";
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
                data.enforceInterface(IOplusCameraDeviceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusCameraDeviceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    onDeviceOpened(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    String _arg12 = data.readString();
                    data.enforceNoDataAvail();
                    onDisconnected(_arg02, _arg12);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    String _arg13 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    onInterceptOpen(_arg03, _arg13, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusCameraDeviceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusCameraDeviceCallback.DESCRIPTOR;
            }

            @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
            public void onDeviceOpened(int cameraId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusCameraDeviceCallback.DESCRIPTOR);
                    _data.writeInt(cameraId);
                    _data.writeString(packageName);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
            public void onDisconnected(int cameraId, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusCameraDeviceCallback.DESCRIPTOR);
                    _data.writeInt(cameraId);
                    _data.writeString(packageName);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.hardware.camera2.IOplusCameraDeviceCallback
            public void onInterceptOpen(int cameraId, String packageName, int errorCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusCameraDeviceCallback.DESCRIPTOR);
                    _data.writeInt(cameraId);
                    _data.writeString(packageName);
                    _data.writeInt(errorCode);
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
