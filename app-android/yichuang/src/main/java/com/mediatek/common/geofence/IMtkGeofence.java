package com.mediatek.common.geofence;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.common.geofence.IMtkGeofenceCallback;
import com.mediatek.common.geofence.IMtkGeofenceMonitorCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface IMtkGeofence extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.geofence.IMtkGeofence";

    boolean addCircularFence(int i, double d, double d2, double d3, int i2, int i3, int i4, int i5, IMtkGeofenceCallback iMtkGeofenceCallback) throws RemoteException;

    boolean pauseGeofence(int i) throws RemoteException;

    boolean registerForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback iMtkGeofenceMonitorCallback) throws RemoteException;

    boolean removeGeofence(int i) throws RemoteException;

    boolean resumeGeofence(int i, int i2) throws RemoteException;

    boolean unregisterForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback iMtkGeofenceMonitorCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements IMtkGeofence {
        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean addCircularFence(int geofenceId, double latitude, double longitude, double radius, int lastTransition, int monitorTransitions, int notificationResponsivenessMs, int unknownTimerMs, IMtkGeofenceCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean removeGeofence(int geofenceId) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean pauseGeofence(int geofenceId) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean resumeGeofence(int geofenceId, int monitorTransitions) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean registerForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.common.geofence.IMtkGeofence
        public boolean unregisterForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback callback) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements IMtkGeofence {
        static final int TRANSACTION_addCircularFence = 1;
        static final int TRANSACTION_pauseGeofence = 3;
        static final int TRANSACTION_registerForMonitorStateChangeCallback = 5;
        static final int TRANSACTION_removeGeofence = 2;
        static final int TRANSACTION_resumeGeofence = 4;
        static final int TRANSACTION_unregisterForMonitorStateChangeCallback = 6;

        public Stub() {
            attachInterface(this, IMtkGeofence.DESCRIPTOR);
        }

        public static IMtkGeofence asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IMtkGeofence.DESCRIPTOR);
            if (iin != null && (iin instanceof IMtkGeofence)) {
                return (IMtkGeofence) iin;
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
                data.enforceInterface(IMtkGeofence.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IMtkGeofence.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    double _arg1 = data.readDouble();
                    double _arg2 = data.readDouble();
                    double _arg3 = data.readDouble();
                    int _arg4 = data.readInt();
                    int _arg5 = data.readInt();
                    int _arg6 = data.readInt();
                    int _arg7 = data.readInt();
                    IMtkGeofenceCallback _arg8 = IMtkGeofenceCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = addCircularFence(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7, _arg8);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result2 = removeGeofence(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result3 = pauseGeofence(_arg03);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result4 = resumeGeofence(_arg04, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 5:
                    IMtkGeofenceMonitorCallback _arg05 = IMtkGeofenceMonitorCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result5 = registerForMonitorStateChangeCallback(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 6:
                    IMtkGeofenceMonitorCallback _arg06 = IMtkGeofenceMonitorCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result6 = unregisterForMonitorStateChangeCallback(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements IMtkGeofence {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IMtkGeofence.DESCRIPTOR;
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean addCircularFence(int geofenceId, double latitude, double longitude, double radius, int lastTransition, int monitorTransitions, int notificationResponsivenessMs, int unknownTimerMs, IMtkGeofenceCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeDouble(latitude);
                    try {
                        _data.writeDouble(longitude);
                    } catch (Throwable th) {
                        th = th;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                try {
                    _data.writeDouble(radius);
                    try {
                        _data.writeInt(lastTransition);
                        try {
                            _data.writeInt(monitorTransitions);
                            try {
                                _data.writeInt(notificationResponsivenessMs);
                            } catch (Throwable th3) {
                                th = th3;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            _reply.recycle();
                            _data.recycle();
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                    try {
                        _data.writeInt(unknownTimerMs);
                        try {
                            _data.writeStrongInterface(callback);
                            try {
                                this.mRemote.transact(1, _data, _reply, 0);
                                _reply.readException();
                                boolean _result = _reply.readBoolean();
                                _reply.recycle();
                                _data.recycle();
                                return _result;
                            } catch (Throwable th6) {
                                th = th6;
                                _reply.recycle();
                                _data.recycle();
                                throw th;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        _reply.recycle();
                        _data.recycle();
                        throw th;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    _reply.recycle();
                    _data.recycle();
                    throw th;
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean removeGeofence(int geofenceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean pauseGeofence(int geofenceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean resumeGeofence(int geofenceId, int monitorTransitions) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeInt(geofenceId);
                    _data.writeInt(monitorTransitions);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean registerForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.geofence.IMtkGeofence
            public boolean unregisterForMonitorStateChangeCallback(IMtkGeofenceMonitorCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IMtkGeofence.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
