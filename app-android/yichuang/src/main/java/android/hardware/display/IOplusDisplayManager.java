package android.hardware.display;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
public interface IOplusDisplayManager extends IInterface {
    public static final String DESCRIPTOR = "android.hardware.display.IOplusDisplayManager";

    void connectWifiDisplay(String str) throws RemoteException;

    int getBacklightFromNit(int i, float f) throws RemoteException;

    IBinder getPhysicalDisplayToken(long j) throws RemoteException;

    Bundle getScreenMultiBitsSupport() throws RemoteException;

    Bundle getScreenProductionTime() throws RemoteException;

    boolean isEyeProtBlackListGame(String str) throws RemoteException;

    boolean isGameColorSpaceBlackList(String str) throws RemoteException;

    boolean isGameSceneBeautifyWhiteList(String str) throws RemoteException;

    boolean isSupportSinglePulseDimming() throws RemoteException;

    boolean isSupportSinglePulseDimmingInEyeProtect() throws RemoteException;

    boolean isSupportUpgradeUIDevices() throws RemoteException;

    boolean setAutoBrightnessAdj(float f) throws RemoteException;

    void setDisplayPowerMode(int i) throws RemoteException;

    void setFakeCct(int i, boolean z, int i2) throws RemoteException;

    void setFakeLux(int i, boolean z, int i2, int i3) throws RemoteException;

    void setFatigueStatus(int i) throws RemoteException;

    void setGameColorSpaceData(String str, int i, int i2, String str2) throws RemoteException;

    void setGameEyeProtState(String str, int i) throws RemoteException;

    void setSpecBrightness(int i, String str, int i2) throws RemoteException;

    void setTemporaryAutoBrightnessAdjustment(float f) throws RemoteException;

    void setTemporaryBrightness(int i, float f) throws RemoteException;

    void startWifiDisplayScan() throws RemoteException;

    void stopWifiDisplayScan() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static class Default implements IOplusDisplayManager {
        @Override // android.hardware.display.IOplusDisplayManager
        public void setSpecBrightness(int gear, String reason, int rate) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setFakeLux(int displayId, boolean on, int type, int fakeLux) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public IBinder getPhysicalDisplayToken(long physicalDisplayId) throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public Bundle getScreenProductionTime() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public Bundle getScreenMultiBitsSupport() throws RemoteException {
            return null;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isSupportSinglePulseDimming() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isSupportSinglePulseDimmingInEyeProtect() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isSupportUpgradeUIDevices() throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setGameEyeProtState(String pkgName, int status) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isEyeProtBlackListGame(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setFatigueStatus(int status) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isGameColorSpaceBlackList(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean isGameSceneBeautifyWhiteList(String pkgName) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setGameColorSpaceData(String pkgName, int status, int mode, String data) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public boolean setAutoBrightnessAdj(float value) throws RemoteException {
            return false;
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void connectWifiDisplay(String address) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void startWifiDisplayScan() throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void stopWifiDisplayScan() throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setTemporaryAutoBrightnessAdjustment(float adjustment) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setTemporaryBrightness(int displayId, float brightness) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setDisplayPowerMode(int mode) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public void setFakeCct(int displayId, boolean on, int cct) throws RemoteException {
        }

        @Override // android.hardware.display.IOplusDisplayManager
        public int getBacklightFromNit(int displayId, float nit) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
    public static abstract class Stub extends Binder implements IOplusDisplayManager {
        static final int TRANSACTION_connectWifiDisplay = 16;
        static final int TRANSACTION_getBacklightFromNit = 23;
        static final int TRANSACTION_getPhysicalDisplayToken = 3;
        static final int TRANSACTION_getScreenMultiBitsSupport = 5;
        static final int TRANSACTION_getScreenProductionTime = 4;
        static final int TRANSACTION_isEyeProtBlackListGame = 10;
        static final int TRANSACTION_isGameColorSpaceBlackList = 12;
        static final int TRANSACTION_isGameSceneBeautifyWhiteList = 13;
        static final int TRANSACTION_isSupportSinglePulseDimming = 6;
        static final int TRANSACTION_isSupportSinglePulseDimmingInEyeProtect = 7;
        static final int TRANSACTION_isSupportUpgradeUIDevices = 8;
        static final int TRANSACTION_setAutoBrightnessAdj = 15;
        static final int TRANSACTION_setDisplayPowerMode = 21;
        static final int TRANSACTION_setFakeCct = 22;
        static final int TRANSACTION_setFakeLux = 2;
        static final int TRANSACTION_setFatigueStatus = 11;
        static final int TRANSACTION_setGameColorSpaceData = 14;
        static final int TRANSACTION_setGameEyeProtState = 9;
        static final int TRANSACTION_setSpecBrightness = 1;
        static final int TRANSACTION_setTemporaryAutoBrightnessAdjustment = 19;
        static final int TRANSACTION_setTemporaryBrightness = 20;
        static final int TRANSACTION_startWifiDisplayScan = 17;
        static final int TRANSACTION_stopWifiDisplayScan = 18;

        public Stub() {
            attachInterface(this, IOplusDisplayManager.DESCRIPTOR);
        }

        public static IOplusDisplayManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusDisplayManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusDisplayManager)) {
                return (IOplusDisplayManager) iin;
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
                    return "setSpecBrightness";
                case 2:
                    return "setFakeLux";
                case 3:
                    return "getPhysicalDisplayToken";
                case 4:
                    return "getScreenProductionTime";
                case 5:
                    return "getScreenMultiBitsSupport";
                case 6:
                    return "isSupportSinglePulseDimming";
                case 7:
                    return "isSupportSinglePulseDimmingInEyeProtect";
                case 8:
                    return "isSupportUpgradeUIDevices";
                case 9:
                    return "setGameEyeProtState";
                case 10:
                    return "isEyeProtBlackListGame";
                case 11:
                    return "setFatigueStatus";
                case 12:
                    return "isGameColorSpaceBlackList";
                case 13:
                    return "isGameSceneBeautifyWhiteList";
                case 14:
                    return "setGameColorSpaceData";
                case 15:
                    return "setAutoBrightnessAdj";
                case 16:
                    return "connectWifiDisplay";
                case 17:
                    return "startWifiDisplayScan";
                case 18:
                    return "stopWifiDisplayScan";
                case 19:
                    return "setTemporaryAutoBrightnessAdjustment";
                case 20:
                    return "setTemporaryBrightness";
                case 21:
                    return "setDisplayPowerMode";
                case 22:
                    return "setFakeCct";
                case 23:
                    return "getBacklightFromNit";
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
                data.enforceInterface(IOplusDisplayManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusDisplayManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    String _arg1 = data.readString();
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    setSpecBrightness(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    int _arg22 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    setFakeLux(_arg02, _arg12, _arg22, _arg3);
                    reply.writeNoException();
                    return true;
                case 3:
                    long _arg03 = data.readLong();
                    data.enforceNoDataAvail();
                    IBinder _result = getPhysicalDisplayToken(_arg03);
                    reply.writeNoException();
                    reply.writeStrongBinder(_result);
                    return true;
                case 4:
                    Bundle _result2 = getScreenProductionTime();
                    reply.writeNoException();
                    reply.writeTypedObject(_result2, 1);
                    return true;
                case 5:
                    Bundle _result3 = getScreenMultiBitsSupport();
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 6:
                    boolean _result4 = isSupportSinglePulseDimming();
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 7:
                    boolean _result5 = isSupportSinglePulseDimmingInEyeProtect();
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 8:
                    boolean _result6 = isSupportUpgradeUIDevices();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 9:
                    String _arg04 = data.readString();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    setGameEyeProtState(_arg04, _arg13);
                    reply.writeNoException();
                    return true;
                case 10:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = isEyeProtBlackListGame(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 11:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    setFatigueStatus(_arg06);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result8 = isGameColorSpaceBlackList(_arg07);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 13:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = isGameSceneBeautifyWhiteList(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 14:
                    String _arg09 = data.readString();
                    int _arg14 = data.readInt();
                    int _arg23 = data.readInt();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    setGameColorSpaceData(_arg09, _arg14, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                case 15:
                    float _arg010 = data.readFloat();
                    data.enforceNoDataAvail();
                    boolean _result10 = setAutoBrightnessAdj(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 16:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    connectWifiDisplay(_arg011);
                    reply.writeNoException();
                    return true;
                case 17:
                    startWifiDisplayScan();
                    reply.writeNoException();
                    return true;
                case 18:
                    stopWifiDisplayScan();
                    reply.writeNoException();
                    return true;
                case 19:
                    float _arg012 = data.readFloat();
                    data.enforceNoDataAvail();
                    setTemporaryAutoBrightnessAdjustment(_arg012);
                    reply.writeNoException();
                    return true;
                case 20:
                    int _arg013 = data.readInt();
                    float _arg15 = data.readFloat();
                    data.enforceNoDataAvail();
                    setTemporaryBrightness(_arg013, _arg15);
                    reply.writeNoException();
                    return true;
                case 21:
                    int _arg014 = data.readInt();
                    data.enforceNoDataAvail();
                    setDisplayPowerMode(_arg014);
                    reply.writeNoException();
                    return true;
                case 22:
                    int _arg015 = data.readInt();
                    boolean _arg16 = data.readBoolean();
                    int _arg24 = data.readInt();
                    data.enforceNoDataAvail();
                    setFakeCct(_arg015, _arg16, _arg24);
                    reply.writeNoException();
                    return true;
                case 23:
                    int _arg016 = data.readInt();
                    float _arg17 = data.readFloat();
                    data.enforceNoDataAvail();
                    int _result11 = getBacklightFromNit(_arg016, _arg17);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_35_039.dex */
        private static class Proxy implements IOplusDisplayManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusDisplayManager.DESCRIPTOR;
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setSpecBrightness(int gear, String reason, int rate) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(gear);
                    _data.writeString(reason);
                    _data.writeInt(rate);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setFakeLux(int displayId, boolean on, int type, int fakeLux) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(on);
                    _data.writeInt(type);
                    _data.writeInt(fakeLux);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public IBinder getPhysicalDisplayToken(long physicalDisplayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeLong(physicalDisplayId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public Bundle getScreenProductionTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public Bundle getScreenMultiBitsSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    Bundle _result = (Bundle) _reply.readTypedObject(Bundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isSupportSinglePulseDimming() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isSupportSinglePulseDimmingInEyeProtect() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isSupportUpgradeUIDevices() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setGameEyeProtState(String pkgName, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(status);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isEyeProtBlackListGame(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setFatigueStatus(int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(status);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isGameColorSpaceBlackList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean isGameSceneBeautifyWhiteList(String pkgName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setGameColorSpaceData(String pkgName, int status, int mode, String data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(status);
                    _data.writeInt(mode);
                    _data.writeString(data);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public boolean setAutoBrightnessAdj(float value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeFloat(value);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void connectWifiDisplay(String address) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeString(address);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void startWifiDisplayScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void stopWifiDisplayScan() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setTemporaryAutoBrightnessAdjustment(float adjustment) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeFloat(adjustment);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setTemporaryBrightness(int displayId, float brightness) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(brightness);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setDisplayPowerMode(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public void setFakeCct(int displayId, boolean on, int cct) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeBoolean(on);
                    _data.writeInt(cct);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.hardware.display.IOplusDisplayManager
            public int getBacklightFromNit(int displayId, float nit) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusDisplayManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    _data.writeFloat(nit);
                    this.mRemote.transact(23, _data, _reply, 0);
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
            return 22;
        }
    }
}
