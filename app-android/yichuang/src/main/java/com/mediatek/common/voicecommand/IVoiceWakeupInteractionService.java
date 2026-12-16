package com.mediatek.common.voicecommand;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.common.voicecommand.IVoiceWakeupInteractionCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IVoiceWakeupInteractionService extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.voicecommand.IVoiceWakeupInteractionService";

    void registerCallback(IVoiceWakeupInteractionCallback iVoiceWakeupInteractionCallback) throws RemoteException;

    void setCurrentUserOnSwitch(int i) throws RemoteException;

    boolean startRecognition() throws RemoteException;

    boolean stopRecognition() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IVoiceWakeupInteractionService {
        @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
        public void registerCallback(IVoiceWakeupInteractionCallback callback) throws RemoteException {
        }

        @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
        public boolean startRecognition() throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
        public boolean stopRecognition() throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
        public void setCurrentUserOnSwitch(int userId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IVoiceWakeupInteractionService {
        static final int TRANSACTION_registerCallback = 1;
        static final int TRANSACTION_setCurrentUserOnSwitch = 4;
        static final int TRANSACTION_startRecognition = 2;
        static final int TRANSACTION_stopRecognition = 3;

        public Stub() {
            attachInterface(this, IVoiceWakeupInteractionService.DESCRIPTOR);
        }

        public static IVoiceWakeupInteractionService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoiceWakeupInteractionService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoiceWakeupInteractionService)) {
                return (IVoiceWakeupInteractionService) iin;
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
                data.enforceInterface(IVoiceWakeupInteractionService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoiceWakeupInteractionService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IVoiceWakeupInteractionCallback _arg0 = IVoiceWakeupInteractionCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    registerCallback(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    boolean _result = startRecognition();
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    boolean _result2 = stopRecognition();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    setCurrentUserOnSwitch(_arg02);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IVoiceWakeupInteractionService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoiceWakeupInteractionService.DESCRIPTOR;
            }

            @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
            public void registerCallback(IVoiceWakeupInteractionCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceWakeupInteractionService.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
            public boolean startRecognition() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceWakeupInteractionService.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
            public boolean stopRecognition() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceWakeupInteractionService.DESCRIPTOR);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceWakeupInteractionService
            public void setCurrentUserOnSwitch(int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceWakeupInteractionService.DESCRIPTOR);
                    _data.writeInt(userId);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
