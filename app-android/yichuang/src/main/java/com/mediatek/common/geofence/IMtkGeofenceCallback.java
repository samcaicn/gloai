package com.mediatek.common.geofence;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IMtkGeofenceCallback extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.geofence.IMtkGeofenceCallback";

    void onGeofenceAdd(int i, int i2) throws RemoteException;

    void onGeofencePause(int i, int i2) throws RemoteException;

    void onGeofenceRemove(int i, int i2) throws RemoteException;

    void onGeofenceResume(int i, int i2) throws RemoteException;

    void onGeofenceTransition(int i, int i2, Location location, long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IMtkGeofenceCallback {
        @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
        public void onGeofenceTransition(int geofenceId, int transition, Location location, long timestamp) throws RemoteException {
        }

        @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
        public void onGeofenceAdd(int geofenceId, int status) throws RemoteException {
        }

        @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
        public void onGeofenceRemove(int geofenceId, int status) throws RemoteException {
        }

        @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
        public void onGeofencePause(int geofenceId, int status) throws RemoteException {
        }

        @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
        public void onGeofenceResume(int geofenceId, int status) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IMtkGeofenceCallback {
        static final int TRANSACTION_onGeofenceAdd = 2;
        static final int TRANSACTION_onGeofencePause = 4;
        static final int TRANSACTION_onGeofenceRemove = 3;
        static final int TRANSACTION_onGeofenceResume = 5;
        static final int TRANSACTION_onGeofenceTransition = 1;

        public Stub() {
            attachInterface(this, IMtkGeofenceCallback.DESCRIPTOR);
        }

        public static IMtkGeofenceCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMtkGeofenceCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IMtkGeofenceCallback)) {
                return (IMtkGeofenceCallback) iin;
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
                data.enforceInterface(IMtkGeofenceCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMtkGeofenceCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    Location _arg2 = (Location) data.readTypedObject(Location.CREATOR);
                    long _arg3 = data.readLong();
                    data.enforceNoDataAvail();
                    onGeofenceTransition(_arg0, _arg1, _arg2, _arg3);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onGeofenceAdd(_arg02, _arg12);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    onGeofenceRemove(_arg03, _arg13);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    onGeofencePause(_arg04, _arg14);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    onGeofenceResume(_arg05, _arg15);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IMtkGeofenceCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMtkGeofenceCallback.DESCRIPTOR;
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
            public void onGeofenceTransition(int geofenceId, int transition, Location location, long timestamp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceCallback.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(transition);
                    _data.writeTypedObject(location, 0);
                    _data.writeLong(timestamp);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
            public void onGeofenceAdd(int geofenceId, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceCallback.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(status);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
            public void onGeofenceRemove(int geofenceId, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceCallback.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(status);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
            public void onGeofencePause(int geofenceId, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceCallback.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(status);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceCallback
            public void onGeofenceResume(int geofenceId, int status) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceCallback.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(status);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
