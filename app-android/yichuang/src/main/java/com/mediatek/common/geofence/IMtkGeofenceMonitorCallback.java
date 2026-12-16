package com.mediatek.common.geofence;

import android.location.Location;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IMtkGeofenceMonitorCallback extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.geofence.IMtkGeofenceMonitorCallback";

    void onMonitoringSystemChange(int i, int i2, int i3, Location location) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IMtkGeofenceMonitorCallback {
        @Override // com.mediatek.common.geofence.IMtkGeofenceMonitorCallback
        public void onMonitoringSystemChange(int monitoringType, int monitoringStatus, int sourceTechnologies, Location location) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IMtkGeofenceMonitorCallback {
        static final int TRANSACTION_onMonitoringSystemChange = 1;

        public Stub() {
            attachInterface(this, IMtkGeofenceMonitorCallback.DESCRIPTOR);
        }

        public static IMtkGeofenceMonitorCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMtkGeofenceMonitorCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof IMtkGeofenceMonitorCallback)) {
                return (IMtkGeofenceMonitorCallback) iin;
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
                data.enforceInterface(IMtkGeofenceMonitorCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMtkGeofenceMonitorCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    int _arg2 = data.readInt();
                    Location _arg3 = (Location) data.readTypedObject(Location.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitoringSystemChange(_arg0, _arg1, _arg2, _arg3);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IMtkGeofenceMonitorCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMtkGeofenceMonitorCallback.DESCRIPTOR;
            }

            @Override // com.mediatek.common.geofence.IMtkGeofenceMonitorCallback
            public void onMonitoringSystemChange(int monitoringType, int monitoringStatus, int sourceTechnologies, Location location) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IMtkGeofenceMonitorCallback.DESCRIPTOR);
                    _data.writeInt(monitoringType);
                    _data.writeInt(monitoringStatus);
                    _data.writeInt(sourceTechnologies);
                    _data.writeTypedObject(location, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
