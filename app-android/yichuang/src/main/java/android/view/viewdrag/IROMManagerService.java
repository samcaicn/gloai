package android.view.viewdrag;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IROMManagerService extends IInterface {
    public static final String DESCRIPTOR = "android.view.viewdrag.IROMManagerService";

    Bitmap getDragBitMapFromUri(Uri uri) throws RemoteException;

    Uri getDragUriFromBitMap(Bitmap bitmap) throws RemoteException;

    Uri getDragUriFromFile(ParcelFileDescriptor parcelFileDescriptor, String str, String str2) throws RemoteException;

    String notifyToRom(String str, Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IROMManagerService {
        @Override // android.view.viewdrag.IROMManagerService
        public Uri getDragUriFromFile(ParcelFileDescriptor fileDescriptor, String filePath, String fileName) throws RemoteException {
            return null;
        }

        @Override // android.view.viewdrag.IROMManagerService
        public String notifyToRom(String event, Bundle bundle) throws RemoteException {
            return null;
        }

        @Override // android.view.viewdrag.IROMManagerService
        public Uri getDragUriFromBitMap(Bitmap bitmap) throws RemoteException {
            return null;
        }

        @Override // android.view.viewdrag.IROMManagerService
        public Bitmap getDragBitMapFromUri(Uri uri) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IROMManagerService {
        static final int TRANSACTION_getDragBitMapFromUri = 4;
        static final int TRANSACTION_getDragUriFromBitMap = 3;
        static final int TRANSACTION_getDragUriFromFile = 1;
        static final int TRANSACTION_notifyToRom = 2;

        public Stub() {
            attachInterface(this, IROMManagerService.DESCRIPTOR);
        }

        public static IROMManagerService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IROMManagerService.DESCRIPTOR);
            if (iin != null && (iin instanceof IROMManagerService)) {
                return (IROMManagerService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 1:
                    return "getDragUriFromFile";
                case 2:
                    return "notifyToRom";
                case 3:
                    return "getDragUriFromBitMap";
                case 4:
                    return "getDragBitMapFromUri";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IROMManagerService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IROMManagerService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ParcelFileDescriptor _arg0 = (ParcelFileDescriptor) data.readTypedObject(ParcelFileDescriptor.CREATOR);
                    String _arg1 = data.readString();
                    String _arg2 = data.readString();
                    data.enforceNoDataAvail();
                    Uri _result = getDragUriFromFile(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeTypedObject(_result, 1);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    Bundle _arg12 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    String _result2 = notifyToRom(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 3:
                    Bitmap _arg03 = (Bitmap) data.readTypedObject(Bitmap.CREATOR);
                    data.enforceNoDataAvail();
                    Uri _result3 = getDragUriFromBitMap(_arg03);
                    reply.writeNoException();
                    reply.writeTypedObject(_result3, 1);
                    return true;
                case 4:
                    Uri _arg04 = (Uri) data.readTypedObject(Uri.CREATOR);
                    data.enforceNoDataAvail();
                    Bitmap _result4 = getDragBitMapFromUri(_arg04);
                    reply.writeNoException();
                    reply.writeTypedObject(_result4, 1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IROMManagerService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IROMManagerService.DESCRIPTOR;
            }

            @Override // android.view.viewdrag.IROMManagerService
            public Uri getDragUriFromFile(ParcelFileDescriptor fileDescriptor, String filePath, String fileName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IROMManagerService.DESCRIPTOR);
                    _data.writeTypedObject(fileDescriptor, 0);
                    _data.writeString(filePath);
                    _data.writeString(fileName);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    Uri _result = (Uri) _reply.readTypedObject(Uri.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.viewdrag.IROMManagerService
            public String notifyToRom(String event, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IROMManagerService.DESCRIPTOR);
                    _data.writeString(event);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.viewdrag.IROMManagerService
            public Uri getDragUriFromBitMap(Bitmap bitmap) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IROMManagerService.DESCRIPTOR);
                    _data.writeTypedObject(bitmap, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    Uri _result = (Uri) _reply.readTypedObject(Uri.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.viewdrag.IROMManagerService
            public Bitmap getDragBitMapFromUri(Uri uri) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IROMManagerService.DESCRIPTOR);
                    _data.writeTypedObject(uri, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    Bitmap _result = (Bitmap) _reply.readTypedObject(Bitmap.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 3;
        }
    }
}
