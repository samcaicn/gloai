package android.media;

import android.media.IMediaCommunicationServiceCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.view.KeyEvent;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaCommunicationService extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaCommunicationService";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaCommunicationService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaCommunicationService
        public void dispatchMediaKeyEvent(String str, KeyEvent keyEvent, boolean z) throws RemoteException {
        }

        @Override // android.media.IMediaCommunicationService
        public MediaParceledListSlice getSession2Tokens(int i) throws RemoteException {
            return null;
        }

        @Override // android.media.IMediaCommunicationService
        public boolean isTrusted(String str, int i, int i2) throws RemoteException {
            return false;
        }

        @Override // android.media.IMediaCommunicationService
        public void notifySession2Created(Session2Token session2Token) throws RemoteException {
        }

        @Override // android.media.IMediaCommunicationService
        public void registerCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback, String str) throws RemoteException {
        }

        @Override // android.media.IMediaCommunicationService
        public void unregisterCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback) throws RemoteException {
        }
    }

    void dispatchMediaKeyEvent(String str, KeyEvent keyEvent, boolean z) throws RemoteException;

    MediaParceledListSlice getSession2Tokens(int i) throws RemoteException;

    boolean isTrusted(String str, int i, int i2) throws RemoteException;

    void notifySession2Created(Session2Token session2Token) throws RemoteException;

    void registerCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback, String str) throws RemoteException;

    void unregisterCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaCommunicationService {
        static final int TRANSACTION_dispatchMediaKeyEvent = 4;
        static final int TRANSACTION_getSession2Tokens = 3;
        static final int TRANSACTION_isTrusted = 2;
        static final int TRANSACTION_notifySession2Created = 1;
        static final int TRANSACTION_registerCallback = 5;
        static final int TRANSACTION_unregisterCallback = 6;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 5;
        }

        public Stub() {
            attachInterface(this, IMediaCommunicationService.DESCRIPTOR);
        }

        public static IMediaCommunicationService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaCommunicationService.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaCommunicationService)) {
                return (IMediaCommunicationService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static String getDefaultTransactionName(int i) {
            switch (i) {
                case 1:
                    return "notifySession2Created";
                case 2:
                    return "isTrusted";
                case 3:
                    return "getSession2Tokens";
                case 4:
                    return "dispatchMediaKeyEvent";
                case 5:
                    return "registerCallback";
                case 6:
                    return "unregisterCallback";
                default:
                    return null;
            }
        }

        public String getTransactionName(int i) {
            return getDefaultTransactionName(i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMediaCommunicationService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaCommunicationService.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    notifySession2Created((Session2Token) parcel.readTypedObject(Session2Token.CREATOR));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    boolean isTrusted = isTrusted(parcel.readString(), parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeBoolean(isTrusted);
                    return true;
                case 3:
                    MediaParceledListSlice session2Tokens = getSession2Tokens(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(session2Tokens, 1);
                    return true;
                case 4:
                    dispatchMediaKeyEvent(parcel.readString(), (KeyEvent) parcel.readTypedObject(KeyEvent.CREATOR), parcel.readBoolean());
                    parcel2.writeNoException();
                    return true;
                case 5:
                    registerCallback(IMediaCommunicationServiceCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 6:
                    unregisterCallback(IMediaCommunicationServiceCallback.Stub.asInterface(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements IMediaCommunicationService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaCommunicationService.DESCRIPTOR;
            }

            @Override // android.media.IMediaCommunicationService
            public void notifySession2Created(Session2Token session2Token) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeTypedObject(session2Token, 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationService
            public boolean isTrusted(String str, int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationService
            public MediaParceledListSlice getSession2Tokens(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return (MediaParceledListSlice) obtain2.readTypedObject(MediaParceledListSlice.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationService
            public void dispatchMediaKeyEvent(String str, KeyEvent keyEvent, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeTypedObject(keyEvent, 0);
                    obtain.writeBoolean(z);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationService
            public void registerCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback, String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeStrongInterface(iMediaCommunicationServiceCallback);
                    obtain.writeString(str);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationService
            public void unregisterCallback(IMediaCommunicationServiceCallback iMediaCommunicationServiceCallback) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationService.DESCRIPTOR);
                    obtain.writeStrongInterface(iMediaCommunicationServiceCallback);
                    this.mRemote.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
