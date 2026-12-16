package android.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface ITranscodingClient extends IInterface {
    public static final String DESCRIPTOR = "android.media.ITranscodingClient";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements ITranscodingClient {
        @Override // android.media.ITranscodingClient
        public boolean addClientUid(int i, int i2) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.ITranscodingClient
        public boolean cancelSession(int i) throws RemoteException {
            return false;
        }

        @Override // android.media.ITranscodingClient
        public int[] getClientUids(int i) throws RemoteException {
            return null;
        }

        @Override // android.media.ITranscodingClient
        public boolean getSessionWithId(int i, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException {
            return false;
        }

        @Override // android.media.ITranscodingClient
        public boolean submitRequest(TranscodingRequestParcel transcodingRequestParcel, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException {
            return false;
        }

        @Override // android.media.ITranscodingClient
        public void unregister() throws RemoteException {
        }
    }

    boolean addClientUid(int i, int i2) throws RemoteException;

    boolean cancelSession(int i) throws RemoteException;

    int[] getClientUids(int i) throws RemoteException;

    boolean getSessionWithId(int i, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException;

    boolean submitRequest(TranscodingRequestParcel transcodingRequestParcel, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException;

    void unregister() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements ITranscodingClient {
        static final int TRANSACTION_addClientUid = 4;
        static final int TRANSACTION_cancelSession = 2;
        static final int TRANSACTION_getClientUids = 5;
        static final int TRANSACTION_getSessionWithId = 3;
        static final int TRANSACTION_submitRequest = 1;
        static final int TRANSACTION_unregister = 6;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ITranscodingClient.DESCRIPTOR);
        }

        public static ITranscodingClient asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ITranscodingClient.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof ITranscodingClient)) {
                return (ITranscodingClient) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITranscodingClient.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITranscodingClient.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    TranscodingRequestParcel transcodingRequestParcel = (TranscodingRequestParcel) parcel.readTypedObject(TranscodingRequestParcel.CREATOR);
                    TranscodingSessionParcel transcodingSessionParcel = new TranscodingSessionParcel();
                    boolean submitRequest = submitRequest(transcodingRequestParcel, transcodingSessionParcel);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(submitRequest);
                    parcel2.writeTypedObject(transcodingSessionParcel, 1);
                    return true;
                case 2:
                    boolean cancelSession = cancelSession(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeBoolean(cancelSession);
                    return true;
                case 3:
                    int readInt = parcel.readInt();
                    TranscodingSessionParcel transcodingSessionParcel2 = new TranscodingSessionParcel();
                    boolean sessionWithId = getSessionWithId(readInt, transcodingSessionParcel2);
                    parcel2.writeNoException();
                    parcel2.writeBoolean(sessionWithId);
                    parcel2.writeTypedObject(transcodingSessionParcel2, 1);
                    return true;
                case 4:
                    boolean addClientUid = addClientUid(parcel.readInt(), parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeBoolean(addClientUid);
                    return true;
                case 5:
                    int[] clientUids = getClientUids(parcel.readInt());
                    parcel2.writeNoException();
                    parcel2.writeIntArray(clientUids);
                    return true;
                case 6:
                    unregister();
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements ITranscodingClient {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITranscodingClient.DESCRIPTOR;
            }

            @Override // android.media.ITranscodingClient
            public boolean submitRequest(TranscodingRequestParcel transcodingRequestParcel, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
                    obtain.writeTypedObject(transcodingRequestParcel, 0);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    boolean readBoolean = obtain2.readBoolean();
                    if (obtain2.readInt() != 0) {
                        transcodingSessionParcel.readFromParcel(obtain2);
                    }
                    return readBoolean;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClient
            public boolean cancelSession(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClient
            public boolean getSessionWithId(int i, TranscodingSessionParcel transcodingSessionParcel) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    boolean readBoolean = obtain2.readBoolean();
                    if (obtain2.readInt() != 0) {
                        transcodingSessionParcel.readFromParcel(obtain2);
                    }
                    return readBoolean;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClient
            public boolean addClientUid(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readBoolean();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClient
            public int[] getClientUids(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createIntArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClient
            public void unregister() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClient.DESCRIPTOR);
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
