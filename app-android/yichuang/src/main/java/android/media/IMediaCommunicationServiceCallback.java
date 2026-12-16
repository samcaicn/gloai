package android.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaCommunicationServiceCallback extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaCommunicationServiceCallback";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaCommunicationServiceCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaCommunicationServiceCallback
        public void onSession2Changed(MediaParceledListSlice mediaParceledListSlice) throws RemoteException {
        }

        @Override // android.media.IMediaCommunicationServiceCallback
        public void onSession2Created(Session2Token session2Token, int i) throws RemoteException {
        }
    }

    void onSession2Changed(MediaParceledListSlice mediaParceledListSlice) throws RemoteException;

    void onSession2Created(Session2Token session2Token, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaCommunicationServiceCallback {
        static final int TRANSACTION_onSession2Changed = 2;
        static final int TRANSACTION_onSession2Created = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 1;
        }

        public Stub() {
            attachInterface(this, IMediaCommunicationServiceCallback.DESCRIPTOR);
        }

        public static IMediaCommunicationServiceCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaCommunicationServiceCallback.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaCommunicationServiceCallback)) {
                return (IMediaCommunicationServiceCallback) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static String getDefaultTransactionName(int i) {
            if (i == 1) {
                return "onSession2Created";
            }
            if (i != 2) {
                return null;
            }
            return "onSession2Changed";
        }

        public String getTransactionName(int i) {
            return getDefaultTransactionName(i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMediaCommunicationServiceCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaCommunicationServiceCallback.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                onSession2Created((Session2Token) parcel.readTypedObject(Session2Token.CREATOR), parcel.readInt());
            } else if (i == 2) {
                onSession2Changed((MediaParceledListSlice) parcel.readTypedObject(MediaParceledListSlice.CREATOR));
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements IMediaCommunicationServiceCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaCommunicationServiceCallback.DESCRIPTOR;
            }

            @Override // android.media.IMediaCommunicationServiceCallback
            public void onSession2Created(Session2Token session2Token, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationServiceCallback.DESCRIPTOR);
                    obtain.writeTypedObject(session2Token, 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaCommunicationServiceCallback
            public void onSession2Changed(MediaParceledListSlice mediaParceledListSlice) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaCommunicationServiceCallback.DESCRIPTOR);
                    obtain.writeTypedObject(mediaParceledListSlice, 0);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
