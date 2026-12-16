package vendor.mediatek.hardware.mbrain;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.boostfwk.utils.Config;
import vendor.mediatek.hardware.mbrain.IMBrainCallbacks;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public interface IMBrain extends IInterface {
    public static final String DESCRIPTOR = "vendor$mediatek$hardware$mbrain$IMBrain".replace('$', '.');
    public static final String HASH = "6ba3a936d1c97cf8997a1a05ac24b5efc8f8fa4b";
    public static final int VERSION = 2;

    int GetRegisterToken(MBrain_CallbackRegisterData mBrain_CallbackRegisterData) throws RemoteException;

    int IsMBrainSupport() throws RemoteException;

    int Notify(byte b, MBrain_Parcelable mBrain_Parcelable) throws RemoteException;

    int NotifyExt(int i, MBrain_Parcelable mBrain_Parcelable) throws RemoteException;

    int RegisterCallback(byte b, IMBrainCallbacks iMBrainCallbacks) throws RemoteException;

    int RegisterCallbackByHashID(MBrain_CallbackConfigData mBrain_CallbackConfigData, IMBrainCallbacks iMBrainCallbacks) throws RemoteException;

    int UnRegisterCallback(byte b, IMBrainCallbacks iMBrainCallbacks) throws RemoteException;

    int UnRegisterCallbackByHashID(MBrain_CallbackConfigData mBrain_CallbackConfigData, IMBrainCallbacks iMBrainCallbacks) throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class Default implements IMBrain {
        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int IsMBrainSupport() throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int Notify(byte event, MBrain_Parcelable inputData) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int RegisterCallback(byte type, IMBrainCallbacks callback) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int UnRegisterCallback(byte type, IMBrainCallbacks callback) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int NotifyExt(int extID, MBrain_Parcelable inputData) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int GetRegisterToken(MBrain_CallbackRegisterData registerData) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int RegisterCallbackByHashID(MBrain_CallbackConfigData configData, IMBrainCallbacks callback) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int UnRegisterCallbackByHashID(MBrain_CallbackConfigData configData, IMBrainCallbacks callback) throws RemoteException {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrain
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static abstract class Stub extends Binder implements IMBrain {
        static final int TRANSACTION_GetRegisterToken = 6;
        static final int TRANSACTION_IsMBrainSupport = 1;
        static final int TRANSACTION_Notify = 2;
        static final int TRANSACTION_NotifyExt = 5;
        static final int TRANSACTION_RegisterCallback = 3;
        static final int TRANSACTION_RegisterCallbackByHashID = 7;
        static final int TRANSACTION_UnRegisterCallback = 4;
        static final int TRANSACTION_UnRegisterCallbackByHashID = 8;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static IMBrain asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IMBrain)) {
                return (IMBrain) iin;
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
            if (code >= 1 && code <= TRANSACTION_getInterfaceVersion) {
                data.enforceInterface(descriptor);
            }
            if (code == 1598968902) {
                reply.writeString(descriptor);
                return true;
            }
            if (code == TRANSACTION_getInterfaceVersion) {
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
                    int _result = IsMBrainSupport();
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    byte _arg0 = data.readByte();
                    MBrain_Parcelable _arg1 = (MBrain_Parcelable) data.readTypedObject(MBrain_Parcelable.CREATOR);
                    data.enforceNoDataAvail();
                    int _result2 = Notify(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    byte _arg02 = data.readByte();
                    IMBrainCallbacks _arg12 = IMBrainCallbacks.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result3 = RegisterCallback(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    byte _arg03 = data.readByte();
                    IMBrainCallbacks _arg13 = IMBrainCallbacks.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result4 = UnRegisterCallback(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    int _arg04 = data.readInt();
                    MBrain_Parcelable _arg14 = (MBrain_Parcelable) data.readTypedObject(MBrain_Parcelable.CREATOR);
                    data.enforceNoDataAvail();
                    int _result5 = NotifyExt(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 6:
                    MBrain_CallbackRegisterData _arg05 = (MBrain_CallbackRegisterData) data.readTypedObject(MBrain_CallbackRegisterData.CREATOR);
                    data.enforceNoDataAvail();
                    int _result6 = GetRegisterToken(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result6);
                    return true;
                case 7:
                    MBrain_CallbackConfigData _arg06 = (MBrain_CallbackConfigData) data.readTypedObject(MBrain_CallbackConfigData.CREATOR);
                    IMBrainCallbacks _arg15 = IMBrainCallbacks.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result7 = RegisterCallbackByHashID(_arg06, _arg15);
                    reply.writeNoException();
                    reply.writeInt(_result7);
                    return true;
                case 8:
                    MBrain_CallbackConfigData _arg07 = (MBrain_CallbackConfigData) data.readTypedObject(MBrain_CallbackConfigData.CREATOR);
                    IMBrainCallbacks _arg16 = IMBrainCallbacks.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result8 = UnRegisterCallbackByHashID(_arg07, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
        private static class Proxy implements IMBrain {
            private IBinder mRemote;
            private int mCachedVersion = -1;
            private String mCachedHash = Config.USER_CONFIG_DEFAULT_VALUE;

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

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int IsMBrainSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method IsMBrainSupport is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int Notify(byte event, MBrain_Parcelable inputData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeByte(event);
                    _data.writeTypedObject(inputData, 0);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method Notify is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int RegisterCallback(byte type, IMBrainCallbacks callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeByte(type);
                    _data.writeStrongInterface(callback);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method RegisterCallback is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int UnRegisterCallback(byte type, IMBrainCallbacks callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeByte(type);
                    _data.writeStrongInterface(callback);
                    boolean _status = this.mRemote.transact(4, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method UnRegisterCallback is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int NotifyExt(int extID, MBrain_Parcelable inputData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeInt(extID);
                    _data.writeTypedObject(inputData, 0);
                    boolean _status = this.mRemote.transact(5, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method NotifyExt is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int GetRegisterToken(MBrain_CallbackRegisterData registerData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(registerData, 0);
                    boolean _status = this.mRemote.transact(6, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method GetRegisterToken is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int RegisterCallbackByHashID(MBrain_CallbackConfigData configData, IMBrainCallbacks callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(configData, 0);
                    _data.writeStrongInterface(callback);
                    boolean _status = this.mRemote.transact(7, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method RegisterCallbackByHashID is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int UnRegisterCallbackByHashID(MBrain_CallbackConfigData configData, IMBrainCallbacks callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(configData, 0);
                    _data.writeStrongInterface(callback);
                    boolean _status = this.mRemote.transact(8, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method UnRegisterCallbackByHashID is unimplemented.");
                    }
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public int getInterfaceVersion() throws RemoteException {
                if (this.mCachedVersion == -1) {
                    Parcel data = Parcel.obtain(asBinder());
                    Parcel reply = Parcel.obtain();
                    try {
                        data.writeInterfaceToken(DESCRIPTOR);
                        this.mRemote.transact(Stub.TRANSACTION_getInterfaceVersion, data, reply, 0);
                        reply.readException();
                        this.mCachedVersion = reply.readInt();
                    } finally {
                        reply.recycle();
                        data.recycle();
                    }
                }
                return this.mCachedVersion;
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrain
            public synchronized String getInterfaceHash() throws RemoteException {
                if (Config.USER_CONFIG_DEFAULT_VALUE.equals(this.mCachedHash)) {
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
