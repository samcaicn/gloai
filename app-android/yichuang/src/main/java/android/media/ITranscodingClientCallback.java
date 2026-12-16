package android.media;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface ITranscodingClientCallback extends IInterface {
    public static final String DESCRIPTOR = "android.media.ITranscodingClientCallback";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements ITranscodingClientCallback {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.ITranscodingClientCallback
        public void onAwaitNumberOfSessionsChanged(int i, int i2, int i3) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onProgressUpdate(int i, int i2) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingFailed(int i, int i2) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingFinished(int i, TranscodingResultParcel transcodingResultParcel) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingPaused(int i) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingResumed(int i) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public void onTranscodingStarted(int i) throws RemoteException {
        }

        @Override // android.media.ITranscodingClientCallback
        public ParcelFileDescriptor openFileDescriptor(String str, String str2) throws RemoteException {
            return null;
        }
    }

    void onAwaitNumberOfSessionsChanged(int i, int i2, int i3) throws RemoteException;

    void onProgressUpdate(int i, int i2) throws RemoteException;

    void onTranscodingFailed(int i, int i2) throws RemoteException;

    void onTranscodingFinished(int i, TranscodingResultParcel transcodingResultParcel) throws RemoteException;

    void onTranscodingPaused(int i) throws RemoteException;

    void onTranscodingResumed(int i) throws RemoteException;

    void onTranscodingStarted(int i) throws RemoteException;

    ParcelFileDescriptor openFileDescriptor(String str, String str2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements ITranscodingClientCallback {
        static final int TRANSACTION_onAwaitNumberOfSessionsChanged = 7;
        static final int TRANSACTION_onProgressUpdate = 8;
        static final int TRANSACTION_onTranscodingFailed = 6;
        static final int TRANSACTION_onTranscodingFinished = 5;
        static final int TRANSACTION_onTranscodingPaused = 3;
        static final int TRANSACTION_onTranscodingResumed = 4;
        static final int TRANSACTION_onTranscodingStarted = 2;
        static final int TRANSACTION_openFileDescriptor = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public Stub() {
            attachInterface(this, ITranscodingClientCallback.DESCRIPTOR);
        }

        public static ITranscodingClientCallback asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(ITranscodingClientCallback.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof ITranscodingClientCallback)) {
                return (ITranscodingClientCallback) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(ITranscodingClientCallback.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(ITranscodingClientCallback.DESCRIPTOR);
                return true;
            }
            switch (i) {
                case 1:
                    ParcelFileDescriptor openFileDescriptor = openFileDescriptor(parcel.readString(), parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeTypedObject(openFileDescriptor, 1);
                    return true;
                case 2:
                    onTranscodingStarted(parcel.readInt());
                    return true;
                case 3:
                    onTranscodingPaused(parcel.readInt());
                    return true;
                case 4:
                    onTranscodingResumed(parcel.readInt());
                    return true;
                case 5:
                    onTranscodingFinished(parcel.readInt(), (TranscodingResultParcel) parcel.readTypedObject(TranscodingResultParcel.CREATOR));
                    return true;
                case 6:
                    onTranscodingFailed(parcel.readInt(), parcel.readInt());
                    return true;
                case 7:
                    onAwaitNumberOfSessionsChanged(parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case TRANSACTION_onProgressUpdate /* 8 */:
                    onProgressUpdate(parcel.readInt(), parcel.readInt());
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        private static class Proxy implements ITranscodingClientCallback {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ITranscodingClientCallback.DESCRIPTOR;
            }

            @Override // android.media.ITranscodingClientCallback
            public ParcelFileDescriptor openFileDescriptor(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.mRemote.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return (ParcelFileDescriptor) obtain2.readTypedObject(ParcelFileDescriptor.CREATOR);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onTranscodingStarted(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(2, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onTranscodingPaused(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onTranscodingResumed(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    this.mRemote.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onTranscodingFinished(int i, TranscodingResultParcel transcodingResultParcel) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(transcodingResultParcel, 0);
                    this.mRemote.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onTranscodingFailed(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onAwaitNumberOfSessionsChanged(int i, int i2, int i3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    this.mRemote.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.media.ITranscodingClientCallback
            public void onProgressUpdate(int i, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(ITranscodingClientCallback.DESCRIPTOR);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    this.mRemote.transact(Stub.TRANSACTION_onProgressUpdate, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
