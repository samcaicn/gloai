package vendor.oplus.hardware.power.powermonitor;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IPowerMonitor extends IInterface {
    public static final String DESCRIPTOR = "vendor$oplus$hardware$power$powermonitor$IPowerMonitor".replace('$', '.');
    public static final String HASH = "1d894c44b8a34c4a2a13e7690e5e378913160833";
    public static final int VERSION = 1;

    int disableEdTask() throws RemoteException;

    int enableEdTask() throws RemoteException;

    String getAtdEnable() throws RemoteException;

    String getAtdLevel() throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    String readAtdTask() throws RemoteException;

    String readEdTaskEnabled() throws RemoteException;

    int setAtdEnable(int i) throws RemoteException;

    int setAtdLevel(int i) throws RemoteException;

    int writeHoraeQmi(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IPowerMonitor {
        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int disableEdTask() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int enableEdTask() throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public String getAtdEnable() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public String getAtdLevel() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public String readAtdTask() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public String readEdTaskEnabled() throws RemoteException {
            return null;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int setAtdEnable(int type) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int setAtdLevel(int type) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int writeHoraeQmi(String buffer) throws RemoteException {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IPowerMonitor {
        static final int TRANSACTION_disableEdTask = 1;
        static final int TRANSACTION_enableEdTask = 2;
        static final int TRANSACTION_getAtdEnable = 3;
        static final int TRANSACTION_getAtdLevel = 4;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_readAtdTask = 5;
        static final int TRANSACTION_readEdTaskEnabled = 6;
        static final int TRANSACTION_setAtdEnable = 7;
        static final int TRANSACTION_setAtdLevel = 8;
        static final int TRANSACTION_writeHoraeQmi = 9;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static IPowerMonitor asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IPowerMonitor)) {
                return (IPowerMonitor) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            String descriptor = DESCRIPTOR;
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == 16777215) {
                reply.writeNoException();
                reply.writeInt(getInterfaceVersion());
                return true;
            }
            if (code == TRANSACTION_getInterfaceHash) {
                reply.writeNoException();
                reply.writeString(getInterfaceHash());
                return true;
            }
            switch (code) {
                case 1:
                    int _result = disableEdTask();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    int _result2 = enableEdTask();
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    String _result3 = getAtdEnable();
                    reply.writeNoException();
                    reply.writeString(_result3);
                    return true;
                case 4:
                    String _result4 = getAtdLevel();
                    reply.writeNoException();
                    reply.writeString(_result4);
                    return true;
                case 5:
                    String _result5 = readAtdTask();
                    reply.writeNoException();
                    reply.writeString(_result5);
                    return true;
                case 6:
                    String _result6 = readEdTaskEnabled();
                    reply.writeNoException();
                    reply.writeString(_result6);
                    return true;
                case 7:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result7 = setAtdEnable(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result8 = setAtdLevel(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    int _result9 = writeHoraeQmi(_arg03);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IPowerMonitor {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = "-1";

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return DESCRIPTOR;
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int disableEdTask() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method disableEdTask is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int enableEdTask() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method enableEdTask is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public String getAtdEnable() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAtdEnable is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public String getAtdLevel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getAtdLevel is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public String readAtdTask() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readAtdTask is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public String readEdTaskEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method readEdTaskEnabled is unimplemented.");
                    }
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int setAtdEnable(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(type);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setAtdEnable is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int setAtdLevel(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(type);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method setAtdLevel is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int writeHoraeQmi(String buffer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(buffer);
                    boolean _status = this.mRemote.transact(9, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method writeHoraeQmi is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(16777215, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.oplus.hardware.power.powermonitor.IPowerMonitor
            public synchronized String getInterfaceHash() throws RemoteException {
                if ("-1".equals(this.mCachedHash)) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceHash, data, reply, 0);
                        reply.readException();
                        this.mCachedHash = reply.readString();
                        reply.recycle();
                        data.recycle();
                    } catch (Throwable th) {
                        reply.recycle();
                        data.recycle();
                        throw th;
                    }
                }
                return this.mCachedHash;
            }
        }
    }
}
