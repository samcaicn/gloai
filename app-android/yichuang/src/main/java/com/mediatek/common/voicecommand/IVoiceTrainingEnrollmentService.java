package com.mediatek.common.voicecommand;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IVoiceTrainingEnrollmentService extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.voicecommand.IVoiceTrainingEnrollmentService";

    boolean enrollSoundModel(int i, int i2, String str, int i3) throws RemoteException;

    boolean unEnrollSoundModel() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IVoiceTrainingEnrollmentService {
        @Override // com.mediatek.common.voicecommand.IVoiceTrainingEnrollmentService
        public boolean enrollSoundModel(int traningMode, int commandId, String patternPath, int user) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.voicecommand.IVoiceTrainingEnrollmentService
        public boolean unEnrollSoundModel() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IVoiceTrainingEnrollmentService {
        static final int TRANSACTION_enrollSoundModel = 1;
        static final int TRANSACTION_unEnrollSoundModel = 2;

        public Stub() {
            attachInterface(this, IVoiceTrainingEnrollmentService.DESCRIPTOR);
        }

        public static IVoiceTrainingEnrollmentService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IVoiceTrainingEnrollmentService.DESCRIPTOR);
            if (iin != null && (iin instanceof IVoiceTrainingEnrollmentService)) {
                return (IVoiceTrainingEnrollmentService) iin;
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
                data.enforceInterface(IVoiceTrainingEnrollmentService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IVoiceTrainingEnrollmentService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    String _arg2 = data.readString();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result = enrollSoundModel(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    boolean _result2 = unEnrollSoundModel();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IVoiceTrainingEnrollmentService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IVoiceTrainingEnrollmentService.DESCRIPTOR;
            }

            @Override // com.mediatek.common.voicecommand.IVoiceTrainingEnrollmentService
            public boolean enrollSoundModel(int traningMode, int commandId, String patternPath, int user) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceTrainingEnrollmentService.DESCRIPTOR);
                    _data.writeInt(traningMode);
                    _data.writeInt(commandId);
                    _data.writeString(patternPath);
                    _data.writeInt(user);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.voicecommand.IVoiceTrainingEnrollmentService
            public boolean unEnrollSoundModel() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IVoiceTrainingEnrollmentService.DESCRIPTOR);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
