package android.media;

import android.media.ITranscodingClient;
import android.media.ITranscodingClientCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaTranscodingService extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaTranscodingService";
    public static final int ERROR_ALREADY_EXISTS = 2;
    public static final int ERROR_DISABLED = 6;
    public static final int ERROR_DISCONNECTED = 4;
    public static final int ERROR_ILLEGAL_ARGUMENT = 3;
    public static final int ERROR_INVALID_OPERATION = 7;
    public static final int ERROR_PERMISSION_DENIED = 1;
    public static final int ERROR_TIMED_OUT = 5;
    public static final int USE_CALLING_PID = -1;
    public static final int USE_CALLING_UID = -1;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaTranscodingService {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaTranscodingService
        public int getNumOfClients() throws RemoteException {
            return 0;
        }

        @Override // android.media.IMediaTranscodingService
        public ITranscodingClient registerClient(ITranscodingClientCallback iTranscodingClientCallback, String str, String str2) throws RemoteException {
            return null;
        }
    }

    int getNumOfClients() throws RemoteException;

    ITranscodingClient registerClient(ITranscodingClientCallback iTranscodingClientCallback, String str, String str2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaTranscodingService {
        static final int TRANSACTION_getNumOfClients = 2;
        static final int TRANSACTION_registerClient = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, IMediaTranscodingService.DESCRIPTOR);
        }

        public static IMediaTranscodingService asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaTranscodingService.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaTranscodingService)) {
                return (IMediaTranscodingService) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMediaTranscodingService.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaTranscodingService.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                ITranscodingClient registerClient = registerClient(ITranscodingClientCallback.Stub.asInterface(parcel.readStrongBinder()), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeStrongInterface(registerClient);
            } else if (i == 2) {
                int numOfClients = getNumOfClients();
                parcel2.writeNoException();
                parcel2.writeInt(numOfClients);
            } else {
                return super.onTransact(i, parcel, parcel2, i2);
            }
            return true;
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements IMediaTranscodingService {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaTranscodingService.DESCRIPTOR;
            }

            @Override // android.media.IMediaTranscodingService
            public ITranscodingClient registerClient(ITranscodingClientCallback iTranscodingClientCallback, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaTranscodingService.DESCRIPTOR);
                    obtain.writeStrongInterface(iTranscodingClientCallback);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return ITranscodingClient.Stub.asInterface(obtain2.readStrongBinder());
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.IMediaTranscodingService
            public int getNumOfClients() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaTranscodingService.DESCRIPTOR);
                    this.mRemote.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }
    }
}
