package vendor.mediatek.hardware.mbrain;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.boostfwk.utils.Config;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public interface IMBrainCallbacks extends IInterface {
    public static final String DESCRIPTOR = "vendor$mediatek$hardware$mbrain$IMBrainCallbacks".replace('$', '.');
    public static final String HASH = "6ba3a936d1c97cf8997a1a05ac24b5efc8f8fa4b";
    public static final int VERSION = 2;

    boolean getDataFromClient(MBrain_CallbackDataType mBrain_CallbackDataType) throws RemoteException;

    String getInterfaceHash() throws RemoteException;

    int getInterfaceVersion() throws RemoteException;

    boolean getMessgeFromClient(MBrain_Parcelable mBrain_Parcelable) throws RemoteException;

    boolean notifyToClient(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class Default implements IMBrainCallbacks {
        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean notifyToClient(String notifyData) throws RemoteException {
            return false;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean getMessgeFromClient(MBrain_Parcelable commData) throws RemoteException {
            return false;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public boolean getDataFromClient(MBrain_CallbackDataType callbackData) throws RemoteException {
            return false;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public int getInterfaceVersion() {
            return 0;
        }

        @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
        public String getInterfaceHash() {
            return "";
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static abstract class Stub extends Binder implements IMBrainCallbacks {
        static final int TRANSACTION_getDataFromClient = 3;
        static final int TRANSACTION_getInterfaceHash = 16777214;
        static final int TRANSACTION_getInterfaceVersion = 16777215;
        static final int TRANSACTION_getMessgeFromClient = 2;
        static final int TRANSACTION_notifyToClient = 1;

        public Stub() {
            markVintfStability();
            attachInterface(this, DESCRIPTOR);
        }

        public static IMBrainCallbacks asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
            if (iin != null && (iin instanceof IMBrainCallbacks)) {
                return (IMBrainCallbacks) iin;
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
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = notifyToClient(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    MBrain_Parcelable _arg02 = (MBrain_Parcelable) data.readTypedObject(MBrain_Parcelable.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result2 = getMessgeFromClient(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    reply.writeTypedObject(_arg02, 1);
                    return true;
                case 3:
                    MBrain_CallbackDataType _arg03 = (MBrain_CallbackDataType) data.readTypedObject(MBrain_CallbackDataType.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result3 = getDataFromClient(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    reply.writeTypedObject(_arg03, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
        private static class Proxy implements IMBrainCallbacks {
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

            @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
            public boolean notifyToClient(String notifyData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeString(notifyData);
                    boolean _status = this.mRemote.transact(1, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method notifyToClient is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
            public boolean getMessgeFromClient(MBrain_Parcelable commData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(commData, 0);
                    boolean _status = this.mRemote.transact(2, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getMessgeFromClient is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        commData.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
            public boolean getDataFromClient(MBrain_CallbackDataType callbackData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(DESCRIPTOR);
                    _data.writeTypedObject(callbackData, 0);
                    boolean _status = this.mRemote.transact(3, _data, _reply, 0);
                    if (!_status) {
                        throw new RemoteException("Method getDataFromClient is unimplemented.");
                    }
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    if (_reply.readInt() != 0) {
                        callbackData.readFromParcel(_reply);
                    }
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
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

            @Override // vendor.mediatek.hardware.mbrain.IMBrainCallbacks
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
