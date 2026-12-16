package com.oplus.brightness;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.wrapper.content.pm.PackageManager;
import java.util.List;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusBrightnessManager extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.brightness.IOplusBrightnessManager";

    List getAutomaticChangeReasonProcess() throws RemoteException;

    Map getShakeLargeRangLux() throws RemoteException;

    Map getShakeSmallRangLux() throws RemoteException;

    void playbackEnvironmentData(Map map) throws RemoteException;

    void setDarkMode(String str) throws RemoteException;

    void setInOutDoor(String str) throws RemoteException;

    void setLux(float f) throws RemoteException;

    void setMotion(String str) throws RemoteException;

    void setNetwork(String str) throws RemoteException;

    void setProximity(String str) throws RemoteException;

    void setScene(String str) throws RemoteException;

    void setTime(long j) throws RemoteException;

    boolean verify(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusBrightnessManager {
        @Override // com.oplus.brightness.IOplusBrightnessManager
        public List getAutomaticChangeReasonProcess() throws RemoteException {
            return null;
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public Map getShakeLargeRangLux() throws RemoteException {
            return null;
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public Map getShakeSmallRangLux() throws RemoteException {
            return null;
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public boolean verify(int verifyCode) throws RemoteException {
            return false;
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setDarkMode(String mode) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setInOutDoor(String state) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setLux(float lux) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setMotion(String motion) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setNetwork(String network) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setProximity(String state) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setTime(long time) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void setScene(String scene) throws RemoteException {
        }

        @Override // com.oplus.brightness.IOplusBrightnessManager
        public void playbackEnvironmentData(Map lux) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusBrightnessManager {
        static final int TRANSACTION_getAutomaticChangeReasonProcess = 1;
        static final int TRANSACTION_getShakeLargeRangLux = 2;
        static final int TRANSACTION_getShakeSmallRangLux = 3;
        static final int TRANSACTION_playbackEnvironmentData = 13;
        static final int TRANSACTION_setDarkMode = 5;
        static final int TRANSACTION_setInOutDoor = 6;
        static final int TRANSACTION_setLux = 7;
        static final int TRANSACTION_setMotion = 8;
        static final int TRANSACTION_setNetwork = 9;
        static final int TRANSACTION_setProximity = 10;
        static final int TRANSACTION_setScene = 12;
        static final int TRANSACTION_setTime = 11;
        static final int TRANSACTION_verify = 4;

        public Stub() {
            attachInterface(this, IOplusBrightnessManager.DESCRIPTOR);
        }

        public static IOplusBrightnessManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusBrightnessManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusBrightnessManager)) {
                return (IOplusBrightnessManager) iin;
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
                    return "getAutomaticChangeReasonProcess";
                case 2:
                    return "getShakeLargeRangLux";
                case 3:
                    return "getShakeSmallRangLux";
                case 4:
                    return PackageManager.COMPILER_FILTER_VERIFY;
                case 5:
                    return "setDarkMode";
                case 6:
                    return "setInOutDoor";
                case 7:
                    return "setLux";
                case 8:
                    return "setMotion";
                case 9:
                    return "setNetwork";
                case 10:
                    return "setProximity";
                case 11:
                    return "setTime";
                case 12:
                    return "setScene";
                case 13:
                    return "playbackEnvironmentData";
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
                data.enforceInterface(IOplusBrightnessManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusBrightnessManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    List _result = getAutomaticChangeReasonProcess();
                    reply.writeNoException();
                    reply.writeList(_result);
                    return true;
                case 2:
                    Map _result2 = getShakeLargeRangLux();
                    reply.writeNoException();
                    reply.writeMap(_result2);
                    return true;
                case 3:
                    Map _result3 = getShakeSmallRangLux();
                    reply.writeNoException();
                    reply.writeMap(_result3);
                    return true;
                case 4:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result4 = verify(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    String _arg02 = data.readString();
                    data.enforceNoDataAvail();
                    setDarkMode(_arg02);
                    reply.writeNoException();
                    return true;
                case 6:
                    String _arg03 = data.readString();
                    data.enforceNoDataAvail();
                    setInOutDoor(_arg03);
                    reply.writeNoException();
                    return true;
                case 7:
                    float _arg04 = data.readFloat();
                    data.enforceNoDataAvail();
                    setLux(_arg04);
                    reply.writeNoException();
                    return true;
                case 8:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    setMotion(_arg05);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    setNetwork(_arg06);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    setProximity(_arg07);
                    reply.writeNoException();
                    return true;
                case 11:
                    long _arg08 = data.readLong();
                    data.enforceNoDataAvail();
                    setTime(_arg08);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    setScene(_arg09);
                    reply.writeNoException();
                    return true;
                case 13:
                    ClassLoader cl = getClass().getClassLoader();
                    Map _arg010 = data.readHashMap(cl);
                    data.enforceNoDataAvail();
                    playbackEnvironmentData(_arg010);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusBrightnessManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusBrightnessManager.DESCRIPTOR;
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public List getAutomaticChangeReasonProcess() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    List _result = _reply.readArrayList(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public Map getShakeLargeRangLux() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public Map getShakeSmallRangLux() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    ClassLoader cl = getClass().getClassLoader();
                    Map _result = _reply.readHashMap(cl);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public boolean verify(int verifyCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeInt(verifyCode);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setDarkMode(String mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(mode);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setInOutDoor(String state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(state);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setLux(float lux) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeFloat(lux);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setMotion(String motion) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(motion);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setNetwork(String network) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(network);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setProximity(String state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(state);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setTime(long time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeLong(time);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void setScene(String scene) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeString(scene);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.brightness.IOplusBrightnessManager
            public void playbackEnvironmentData(Map lux) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusBrightnessManager.DESCRIPTOR);
                    _data.writeMap(lux);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 12;
        }
    }
}
