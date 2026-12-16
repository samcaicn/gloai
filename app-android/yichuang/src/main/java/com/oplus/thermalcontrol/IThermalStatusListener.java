package com.oplus.thermalcontrol;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IThermalStatusListener extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.thermalcontrol.IThermalStatusListener";

    void empty1() throws RemoteException;

    void empty2() throws RemoteException;

    void notifyThermalBroadCast(int i, int i2) throws RemoteException;

    void notifyThermalSource(int i, int i2, String str) throws RemoteException;

    void notifyThermalStatus(int i) throws RemoteException;

    void notifyTsensorTemp(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IThermalStatusListener {
        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void empty1() throws RemoteException {
        }

        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void empty2() throws RemoteException {
        }

        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void notifyThermalStatus(int status) throws RemoteException {
        }

        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void notifyThermalBroadCast(int level, int temp) throws RemoteException {
        }

        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void notifyThermalSource(int level, int temp, String heatInfo) throws RemoteException {
        }

        @Override // com.oplus.thermalcontrol.IThermalStatusListener
        public void notifyTsensorTemp(int temp) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IThermalStatusListener {
        static final int TRANSACTION_empty1 = 1;
        static final int TRANSACTION_empty2 = 2;
        static final int TRANSACTION_notifyThermalBroadCast = 4;
        static final int TRANSACTION_notifyThermalSource = 5;
        static final int TRANSACTION_notifyThermalStatus = 3;
        static final int TRANSACTION_notifyTsensorTemp = 6;

        public Stub() {
            attachInterface(this, IThermalStatusListener.DESCRIPTOR);
        }

        public static IThermalStatusListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IThermalStatusListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IThermalStatusListener)) {
                return (IThermalStatusListener) iin;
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
                    return "empty1";
                case 2:
                    return "empty2";
                case 3:
                    return "notifyThermalStatus";
                case 4:
                    return "notifyThermalBroadCast";
                case 5:
                    return "notifyThermalSource";
                case 6:
                    return "notifyTsensorTemp";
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
                data.enforceInterface(IThermalStatusListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IThermalStatusListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    empty1();
                    reply.writeNoException();
                    return true;
                case 2:
                    empty2();
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyThermalStatus(_arg0);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyThermalBroadCast(_arg02, _arg1);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg03 = data.readInt();
                    int _arg12 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    notifyThermalSource(_arg03, _arg12, _arg2);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyTsensorTemp(_arg04);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IThermalStatusListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IThermalStatusListener.DESCRIPTOR;
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void empty1() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void empty2() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void notifyThermalStatus(int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    _data.writeInt(status);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void notifyThermalBroadCast(int level, int temp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    _data.writeInt(level);
                    _data.writeInt(temp);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void notifyThermalSource(int level, int temp, String heatInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    _data.writeInt(level);
                    _data.writeInt(temp);
                    _data.writeString(heatInfo);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.thermalcontrol.IThermalStatusListener
            public void notifyTsensorTemp(int temp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IThermalStatusListener.DESCRIPTOR);
                    _data.writeInt(temp);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 5;
        }
    }
}
