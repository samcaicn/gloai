package android.media;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaController2 extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaController2";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaController2 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaController2
        public void cancelSessionCommand(int i) throws RemoteException {
        }

        @Override // android.media.IMediaController2
        public void notifyConnected(int i, Bundle bundle) throws RemoteException {
        }

        @Override // android.media.IMediaController2
        public void notifyDisconnected(int i) throws RemoteException {
        }

        @Override // android.media.IMediaController2
        public void notifyPlaybackActiveChanged(int i, boolean z) throws RemoteException {
        }

        @Override // android.media.IMediaController2
        public void sendSessionCommand(int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException {
        }
    }

    void cancelSessionCommand(int i) throws RemoteException;

    void notifyConnected(int i, Bundle bundle) throws RemoteException;

    void notifyDisconnected(int i) throws RemoteException;

    void notifyPlaybackActiveChanged(int i, boolean z) throws RemoteException;

    void sendSessionCommand(int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaController2 {
        static final int TRANSACTION_cancelSessionCommand = 5;
        static final int TRANSACTION_notifyConnected = 1;
        static final int TRANSACTION_notifyDisconnected = 2;
        static final int TRANSACTION_notifyPlaybackActiveChanged = 3;
        static final int TRANSACTION_sendSessionCommand = 4;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 4;
        }

        public Stub() {
            attachInterface(this, IMediaController2.DESCRIPTOR);
        }

        public static IMediaController2 asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaController2.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaController2)) {
                return (IMediaController2) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static String getDefaultTransactionName(int i) {
            if (i == 1) {
                return "notifyConnected";
            }
            if (i == 2) {
                return "notifyDisconnected";
            }
            if (i == 3) {
                return "notifyPlaybackActiveChanged";
            }
            if (i == 4) {
                return "sendSessionCommand";
            }
            if (i != 5) {
                return null;
            }
            return "cancelSessionCommand";
        }

        public String getTransactionName(int i) {
            return getDefaultTransactionName(i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMediaController2.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaController2.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                notifyConnected(parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
            } else if (i == 2) {
                notifyDisconnected(parcel.readInt());
            } else if (i == 3) {
                notifyPlaybackActiveChanged(parcel.readInt(), parcel.readBoolean());
            } else if (i == 4) {
                sendSessionCommand(parcel.readInt(), (Session2Command) parcel.readTypedObject(Session2Command.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR), (ResultReceiver) parcel.readTypedObject(ResultReceiver.CREATOR));
            } else if (i == 5) {
                cancelSessionCommand(parcel.readInt());
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements IMediaController2 {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaController2.DESCRIPTOR;
            }

            @Override // android.media.IMediaController2
            public void notifyConnected(int i, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaController2.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaController2
            public void notifyDisconnected(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaController2.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaController2
            public void notifyPlaybackActiveChanged(int i, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaController2.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeBoolean(z);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaController2
            public void sendSessionCommand(int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaController2.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(session2Command, 0);
                    obtain.writeTypedObject(bundle, 0);
                    obtain.writeTypedObject(resultReceiver, 0);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaController2
            public void cancelSessionCommand(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaController2.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
