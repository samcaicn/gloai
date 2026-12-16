package com.oplus.hardware.usb;

import android.hardware.usb.UsbDevice;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusUsbManager extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.hardware.usb.IOplusUsbManager";

    String getUsbCurrentEyeDiagram(int i) throws RemoteException;

    void grantPermission(UsbDevice usbDevice, String str) throws RemoteException;

    void setCurrentFunctions(long j) throws RemoteException;

    int setUsbEyeDiagram(int i, String str, boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusUsbManager {
        @Override // com.oplus.hardware.usb.IOplusUsbManager
        public void setCurrentFunctions(long functions) throws RemoteException {
        }

        @Override // com.oplus.hardware.usb.IOplusUsbManager
        public void grantPermission(UsbDevice device, String packageName) throws RemoteException {
        }

        @Override // com.oplus.hardware.usb.IOplusUsbManager
        public String getUsbCurrentEyeDiagram(int model) throws RemoteException {
            return null;
        }

        @Override // com.oplus.hardware.usb.IOplusUsbManager
        public int setUsbEyeDiagram(int model, String eyeDiagram, boolean isDefaultEyeDiagram) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusUsbManager {
        static final int TRANSACTION_getUsbCurrentEyeDiagram = 3;
        static final int TRANSACTION_grantPermission = 2;
        static final int TRANSACTION_setCurrentFunctions = 1;
        static final int TRANSACTION_setUsbEyeDiagram = 4;

        public Stub() {
            attachInterface(this, IOplusUsbManager.DESCRIPTOR);
        }

        public static IOplusUsbManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusUsbManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusUsbManager)) {
                return (IOplusUsbManager) iin;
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
                    return "setCurrentFunctions";
                case 2:
                    return "grantPermission";
                case 3:
                    return "getUsbCurrentEyeDiagram";
                case 4:
                    return "setUsbEyeDiagram";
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
                data.enforceInterface(IOplusUsbManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusUsbManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    long _arg0 = data.readLong();
                    data.enforceNoDataAvail();
                    setCurrentFunctions(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    UsbDevice _arg02 = (UsbDevice) data.readTypedObject(UsbDevice.CREATOR);
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    grantPermission(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result = getUsbCurrentEyeDiagram(_arg03);
                    reply.writeNoException();
                    reply.writeString(_result);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    String _arg12 = data.readString();
                    boolean _arg2 = data.readBoolean();
                    data.enforceNoDataAvail();
                    int _result2 = setUsbEyeDiagram(_arg04, _arg12, _arg2);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusUsbManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusUsbManager.DESCRIPTOR;
            }

            @Override // com.oplus.hardware.usb.IOplusUsbManager
            public void setCurrentFunctions(long functions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusUsbManager.DESCRIPTOR);
                    _data.writeLong(functions);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hardware.usb.IOplusUsbManager
            public void grantPermission(UsbDevice device, String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusUsbManager.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeString(packageName);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hardware.usb.IOplusUsbManager
            public String getUsbCurrentEyeDiagram(int model) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusUsbManager.DESCRIPTOR);
                    _data.writeInt(model);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hardware.usb.IOplusUsbManager
            public int setUsbEyeDiagram(int model, String eyeDiagram, boolean isDefaultEyeDiagram) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusUsbManager.DESCRIPTOR);
                    _data.writeInt(model);
                    _data.writeString(eyeDiagram);
                    _data.writeBoolean(isDefaultEyeDiagram);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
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
