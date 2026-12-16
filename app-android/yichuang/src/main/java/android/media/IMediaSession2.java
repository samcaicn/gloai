package android.media;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaSession2 extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaSession2";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaSession2 {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaSession2
        public void cancelSessionCommand(Controller2Link controller2Link, int i) throws RemoteException {
        }

        @Override // android.media.IMediaSession2
        public void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException {
        }

        @Override // android.media.IMediaSession2
        public void disconnect(Controller2Link controller2Link, int i) throws RemoteException {
        }

        @Override // android.media.IMediaSession2
        public void sendSessionCommand(Controller2Link controller2Link, int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException {
        }
    }

    void cancelSessionCommand(Controller2Link controller2Link, int i) throws RemoteException;

    void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException;

    void disconnect(Controller2Link controller2Link, int i) throws RemoteException;

    void sendSessionCommand(Controller2Link controller2Link, int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaSession2 {
        static final int TRANSACTION_cancelSessionCommand = 4;
        static final int TRANSACTION_connect = 1;
        static final int TRANSACTION_disconnect = 2;
        static final int TRANSACTION_sendSessionCommand = 3;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 3;
        }

        public Stub() {
            attachInterface(this, IMediaSession2.DESCRIPTOR);
        }

        public static IMediaSession2 asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaSession2.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaSession2)) {
                return (IMediaSession2) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static String getDefaultTransactionName(int i) {
            if (i == 1) {
                return "connect";
            }
            if (i == 2) {
                return "disconnect";
            }
            if (i == 3) {
                return "sendSessionCommand";
            }
            if (i != 4) {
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
                parcel.enforceInterface(IMediaSession2.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaSession2.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                connect((Controller2Link) parcel.readTypedObject(Controller2Link.CREATOR), parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
            } else if (i == 2) {
                disconnect((Controller2Link) parcel.readTypedObject(Controller2Link.CREATOR), parcel.readInt());
            } else if (i == 3) {
                sendSessionCommand((Controller2Link) parcel.readTypedObject(Controller2Link.CREATOR), parcel.readInt(), (Session2Command) parcel.readTypedObject(Session2Command.CREATOR), (Bundle) parcel.readTypedObject(Bundle.CREATOR), (ResultReceiver) parcel.readTypedObject(ResultReceiver.CREATOR));
            } else if (i == 4) {
                cancelSessionCommand((Controller2Link) parcel.readTypedObject(Controller2Link.CREATOR), parcel.readInt());
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements IMediaSession2 {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaSession2.DESCRIPTOR;
            }

            @Override // android.media.IMediaSession2
            public void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaSession2.DESCRIPTOR);
                    obtain.writeTypedObject(controller2Link, 0);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaSession2
            public void disconnect(Controller2Link controller2Link, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaSession2.DESCRIPTOR);
                    obtain.writeTypedObject(controller2Link, 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaSession2
            public void sendSessionCommand(Controller2Link controller2Link, int i, Session2Command session2Command, Bundle bundle, ResultReceiver resultReceiver) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaSession2.DESCRIPTOR);
                    obtain.writeTypedObject(controller2Link, 0);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(session2Command, 0);
                    obtain.writeTypedObject(bundle, 0);
                    obtain.writeTypedObject(resultReceiver, 0);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaSession2
            public void cancelSessionCommand(Controller2Link controller2Link, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaSession2.DESCRIPTOR);
                    obtain.writeTypedObject(controller2Link, 0);
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
