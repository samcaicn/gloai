package com.mediatek.common.voicecommand;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IVoiceCommandListener extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.voicecommand.IVoiceCommandListener";

    void onVoiceCommandNotified(int i, int i2, Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IVoiceCommandListener {
        @Override // com.mediatek.common.voicecommand.IVoiceCommandListener
        public void onVoiceCommandNotified(int mainAction, int subAction, Bundle extraData) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IVoiceCommandListener {
        static final int TRANSACTION_onVoiceCommandNotified = 1;

        public Stub() {
            attachInterface(this, IVoiceCommandListener.DESCRIPTOR);
        }

        public static IVoiceCommandListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoiceCommandListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoiceCommandListener)) {
                return (IVoiceCommandListener) iin;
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
                data.enforceInterface(IVoiceCommandListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoiceCommandListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onVoiceCommandNotified(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IVoiceCommandListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoiceCommandListener.DESCRIPTOR;
            }

            @Override // com.mediatek.common.voicecommand.IVoiceCommandListener
            public void onVoiceCommandNotified(int mainAction, int subAction, Bundle extraData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceCommandListener.DESCRIPTOR);
                    _data.writeInt(mainAction);
                    _data.writeInt(subAction);
                    _data.writeTypedObject(extraData, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
