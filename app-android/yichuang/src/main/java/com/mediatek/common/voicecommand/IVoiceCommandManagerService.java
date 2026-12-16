package com.mediatek.common.voicecommand;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.common.voicecommand.IVoiceCommandListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IVoiceCommandManagerService extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.voicecommand.IVoiceCommandManagerService";

    int registerListener(String str, IVoiceCommandListener iVoiceCommandListener) throws RemoteException;

    int sendCommand(String str, int i, int i2, Bundle bundle) throws RemoteException;

    int unregisterListener(String str, IVoiceCommandListener iVoiceCommandListener) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IVoiceCommandManagerService {
        @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
        public int registerListener(String pkgName, IVoiceCommandListener listener) throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
        public int unregisterListener(String pkgName, IVoiceCommandListener listener) throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
        public int sendCommand(String pkgName, int mainAction, int subAction, Bundle extraData) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IVoiceCommandManagerService {
        static final int TRANSACTION_registerListener = 1;
        static final int TRANSACTION_sendCommand = 3;
        static final int TRANSACTION_unregisterListener = 2;

        public Stub() {
            attachInterface(this, IVoiceCommandManagerService.DESCRIPTOR);
        }

        public static IVoiceCommandManagerService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoiceCommandManagerService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoiceCommandManagerService)) {
                return (IVoiceCommandManagerService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IVoiceCommandManagerService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoiceCommandManagerService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    IVoiceCommandListener _arg1 = IVoiceCommandListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result = registerListener(_arg0, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    IVoiceCommandListener _arg12 = IVoiceCommandListener.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result2 = unregisterListener(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    String _arg03 = data.readString();
                    int _arg13 = data.readInt();
                    int _arg2 = data.readInt();
                    Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = sendCommand(_arg03, _arg13, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IVoiceCommandManagerService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoiceCommandManagerService.DESCRIPTOR;
            }

            @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
            public int registerListener(String pkgName, IVoiceCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceCommandManagerService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
            public int unregisterListener(String pkgName, IVoiceCommandListener listener) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceCommandManagerService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeStrongInterface(listener);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceCommandManagerService
            public int sendCommand(String pkgName, int mainAction, int subAction, Bundle extraData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceCommandManagerService.DESCRIPTOR);
                    _data.writeString(pkgName);
                    _data.writeInt(mainAction);
                    _data.writeInt(subAction);
                    _data.writeTypedObject(extraData, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
