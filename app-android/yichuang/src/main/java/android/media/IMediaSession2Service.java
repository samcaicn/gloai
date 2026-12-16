package android.media;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
public interface IMediaSession2Service extends IInterface {
    public static final String DESCRIPTOR = "android.media.IMediaSession2Service";

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static class Default implements IMediaSession2Service {
        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }

        @Override // android.media.IMediaSession2Service
        public void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException {
        }
    }

    void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
    public static abstract class Stub extends Binder implements IMediaSession2Service {
        static final int TRANSACTION_connect = 1;

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public int getMaxTransactionId() {
            return 0;
        }

        public Stub() {
            attachInterface(this, IMediaSession2Service.DESCRIPTOR);
        }

        public static IMediaSession2Service asInterface(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface(IMediaSession2Service.DESCRIPTOR);
            if (queryLocalInterface != null && (queryLocalInterface instanceof IMediaSession2Service)) {
                return (IMediaSession2Service) queryLocalInterface;
            }
            return new Proxy(iBinder);
        }

        public static String getDefaultTransactionName(int i) {
            if (i != 1) {
                return null;
            }
            return "connect";
        }

        public String getTransactionName(int i) {
            return getDefaultTransactionName(i);
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface(IMediaSession2Service.DESCRIPTOR);
            }
            if (i == 1598968902) {
                parcel2.writeString(IMediaSession2Service.DESCRIPTOR);
                return true;
            }
            if (i == 1) {
                connect((Controller2Link) parcel.readTypedObject(Controller2Link.CREATOR), parcel.readInt(), (Bundle) parcel.readTypedObject(Bundle.CREATOR));
                return true;
            }
            return super.onTransact(i, parcel, parcel2, i2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_21_039.dex */
        public static class Proxy implements IMediaSession2Service {
            private IBinder mRemote;

            Proxy(IBinder iBinder) {
                this.mRemote = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMediaSession2Service.DESCRIPTOR;
            }

            @Override // android.media.IMediaSession2Service
            public void connect(Controller2Link controller2Link, int i, Bundle bundle) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken(IMediaSession2Service.DESCRIPTOR);
                    obtain.writeTypedObject(controller2Link, 0);
                    obtain.writeInt(i);
                    obtain.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }
        }
    }
}
