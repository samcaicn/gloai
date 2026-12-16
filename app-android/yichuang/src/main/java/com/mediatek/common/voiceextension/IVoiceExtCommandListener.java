package com.mediatek.common.voiceextension;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IVoiceExtCommandListener extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.voiceextension.IVoiceExtCommandListener";

    void onCommandRecognized(int i, int i2, String str) throws RemoteException;

    void onError(int i) throws RemoteException;

    void onPauseRecognition(int i) throws RemoteException;

    void onResumeRecognition(int i) throws RemoteException;

    void onSetCommands(int i) throws RemoteException;

    void onStartRecognition(int i) throws RemoteException;

    void onStopRecognition(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IVoiceExtCommandListener {
        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onStartRecognition(int retCode) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onStopRecognition(int retCode) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onPauseRecognition(int retCode) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onResumeRecognition(int retCode) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onCommandRecognized(int retCode, int commandId, String commandStr) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onError(int retCode) throws RemoteException {
        }

        @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
        public void onSetCommands(int retCode) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IVoiceExtCommandListener {
        static final int TRANSACTION_onCommandRecognized = 5;
        static final int TRANSACTION_onError = 6;
        static final int TRANSACTION_onPauseRecognition = 3;
        static final int TRANSACTION_onResumeRecognition = 4;
        static final int TRANSACTION_onSetCommands = 7;
        static final int TRANSACTION_onStartRecognition = 1;
        static final int TRANSACTION_onStopRecognition = 2;

        public Stub() {
            attachInterface(this, IVoiceExtCommandListener.DESCRIPTOR);
        }

        public static IVoiceExtCommandListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoiceExtCommandListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoiceExtCommandListener)) {
                return (IVoiceExtCommandListener) iin;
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
                data.enforceInterface(IVoiceExtCommandListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoiceExtCommandListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onStartRecognition(_arg0);
                    reply.writeNoException();
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onStopRecognition(_arg02);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    onPauseRecognition(_arg03);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    data.enforceNoDataAvail();
                    onResumeRecognition(_arg04);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    onCommandRecognized(_arg05, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    onError(_arg06);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    onSetCommands(_arg07);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IVoiceExtCommandListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoiceExtCommandListener.DESCRIPTOR;
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onStartRecognition(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onStopRecognition(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onPauseRecognition(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onResumeRecognition(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onCommandRecognized(int retCode, int commandId, String commandStr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    _data.writeInt(commandId);
                    _data.writeString(commandStr);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onError(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voiceextension.IVoiceExtCommandListener
            public void onSetCommands(int retCode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceExtCommandListener.DESCRIPTOR);
                    _data.writeInt(retCode);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
