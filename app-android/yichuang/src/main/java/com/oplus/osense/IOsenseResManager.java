package com.oplus.osense;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.osense.eventinfo.EventConfig;
import com.oplus.osense.eventinfo.IOsenseEventCallback;
import com.oplus.osense.info.OsenseCtrlDataRequest;
import com.oplus.osense.info.OsenseNotifyRequest;
import com.oplus.osense.task.IBgRunningCallback;
import com.oplus.osense.task.IFreezeDelayCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOsenseResManager extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.osense.IOsenseResManager";

    void athenaReqSceneAction(String str, Bundle bundle) throws RemoteException;

    boolean cancelExactWork(String str, int i, int i2) throws RemoteException;

    boolean cancelFreezeDelay(String str, int i, int i2) throws RemoteException;

    long getRemainingFreezeTime(String str, int i) throws RemoteException;

    boolean isUafEnabled() throws RemoteException;

    boolean isUafKeyThreadEnabled() throws RemoteException;

    void notifyProcessTerminate(int[] iArr, String str) throws RemoteException;

    void notifyProcessTerminateFinish(IOsenseEventCallback iOsenseEventCallback) throws RemoteException;

    void osenseClrCtrlData(String str) throws RemoteException;

    void osenseClrSceneAction(String str, long j) throws RemoteException;

    int osenseGetModeStatus(String str, int i) throws RemoteException;

    long[] osenseGetPerfLimit(String str) throws RemoteException;

    void osenseSetCtrlData(String str, OsenseCtrlDataRequest osenseCtrlDataRequest) throws RemoteException;

    void osenseSetNotification(String str, OsenseNotifyRequest osenseNotifyRequest) throws RemoteException;

    void osenseSetSceneAction(Bundle bundle) throws RemoteException;

    int registerEventCallback(IOsenseEventCallback iOsenseEventCallback, EventConfig eventConfig) throws RemoteException;

    void releaseInstantCpuLoad() throws RemoteException;

    void releaseSysResource(int i) throws RemoteException;

    void removeKeyThread(String str, int i) throws RemoteException;

    void reportKeyThread(String str, int i, int i2, Bundle bundle) throws RemoteException;

    boolean requestExactWork(String str, int i, String str2, int i2) throws RemoteException;

    void requestFreezeDelay(String str, int i, int i2, String str2, IFreezeDelayCallback iFreezeDelayCallback) throws RemoteException;

    void requestInstantCpuLoad() throws RemoteException;

    void requestSceneAction(Bundle bundle) throws RemoteException;

    void requestSysResource(int i, Bundle bundle) throws RemoteException;

    void startBackgroundRunning(String str, int i, int i2, int i3, IBgRunningCallback iBgRunningCallback) throws RemoteException;

    boolean stopBackgroundRunning(String str, int i, int i2) throws RemoteException;

    int unregisterEventCallback(IOsenseEventCallback iOsenseEventCallback) throws RemoteException;

    int unregisterEventCallbackWithConfig(IOsenseEventCallback iOsenseEventCallback, EventConfig eventConfig) throws RemoteException;

    void updateConfig(String str, Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOsenseResManager {
        @Override // com.oplus.osense.IOsenseResManager
        public void athenaReqSceneAction(String featureType, Bundle bundle) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void updateConfig(String type, Bundle bundle) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void osenseSetSceneAction(Bundle bundle) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void osenseClrSceneAction(String identity, long handle) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void osenseSetNotification(String identity, OsenseNotifyRequest request) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void osenseSetCtrlData(String identity, OsenseCtrlDataRequest request) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void osenseClrCtrlData(String identity) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public int osenseGetModeStatus(String identity, int mode) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public long[] osenseGetPerfLimit(String identity) throws RemoteException {
            return null;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public int registerEventCallback(IOsenseEventCallback callback, EventConfig eventConfig) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public int unregisterEventCallbackWithConfig(IOsenseEventCallback callback, EventConfig eventConfig) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public int unregisterEventCallback(IOsenseEventCallback callback) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void notifyProcessTerminate(int[] pids, String reason) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void notifyProcessTerminateFinish(IOsenseEventCallback callback) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void requestSceneAction(Bundle bundle) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void requestSysResource(int eventId, Bundle extra) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void releaseSysResource(int eventId) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void reportKeyThread(String threadName, int tid, int supportedEventId, Bundle extra) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void removeKeyThread(String threadName, int tid) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean isUafKeyThreadEnabled() throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean isUafEnabled() throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void requestFreezeDelay(String packageName, int uid, int pid, String reason, IFreezeDelayCallback callback) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean cancelFreezeDelay(String packageName, int uid, int requestId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public long getRemainingFreezeTime(String packageName, int uid) throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void startBackgroundRunning(String packageName, int uid, int pid, int bgMode, IBgRunningCallback callback) throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean stopBackgroundRunning(String packageName, int uid, int requestId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean requestExactWork(String packageName, int uid, String reason, int mode) throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public boolean cancelExactWork(String packageName, int uid, int mode) throws RemoteException {
            return false;
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void requestInstantCpuLoad() throws RemoteException {
        }

        @Override // com.oplus.osense.IOsenseResManager
        public void releaseInstantCpuLoad() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOsenseResManager {
        static final int TRANSACTION_athenaReqSceneAction = 1;
        static final int TRANSACTION_cancelExactWork = 28;
        static final int TRANSACTION_cancelFreezeDelay = 23;
        static final int TRANSACTION_getRemainingFreezeTime = 24;
        static final int TRANSACTION_isUafEnabled = 21;
        static final int TRANSACTION_isUafKeyThreadEnabled = 20;
        static final int TRANSACTION_notifyProcessTerminate = 13;
        static final int TRANSACTION_notifyProcessTerminateFinish = 14;
        static final int TRANSACTION_osenseClrCtrlData = 7;
        static final int TRANSACTION_osenseClrSceneAction = 4;
        static final int TRANSACTION_osenseGetModeStatus = 8;
        static final int TRANSACTION_osenseGetPerfLimit = 9;
        static final int TRANSACTION_osenseSetCtrlData = 6;
        static final int TRANSACTION_osenseSetNotification = 5;
        static final int TRANSACTION_osenseSetSceneAction = 3;
        static final int TRANSACTION_registerEventCallback = 10;
        static final int TRANSACTION_releaseInstantCpuLoad = 30;
        static final int TRANSACTION_releaseSysResource = 17;
        static final int TRANSACTION_removeKeyThread = 19;
        static final int TRANSACTION_reportKeyThread = 18;
        static final int TRANSACTION_requestExactWork = 27;
        static final int TRANSACTION_requestFreezeDelay = 22;
        static final int TRANSACTION_requestInstantCpuLoad = 29;
        static final int TRANSACTION_requestSceneAction = 15;
        static final int TRANSACTION_requestSysResource = 16;
        static final int TRANSACTION_startBackgroundRunning = 25;
        static final int TRANSACTION_stopBackgroundRunning = 26;
        static final int TRANSACTION_unregisterEventCallback = 12;
        static final int TRANSACTION_unregisterEventCallbackWithConfig = 11;
        static final int TRANSACTION_updateConfig = 2;

        public Stub() {
            attachInterface(this, IOsenseResManager.DESCRIPTOR);
        }

        public static IOsenseResManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOsenseResManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOsenseResManager)) {
                return (IOsenseResManager) iin;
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
                    return "athenaReqSceneAction";
                case 2:
                    return "updateConfig";
                case 3:
                    return "osenseSetSceneAction";
                case 4:
                    return "osenseClrSceneAction";
                case 5:
                    return "osenseSetNotification";
                case 6:
                    return "osenseSetCtrlData";
                case 7:
                    return "osenseClrCtrlData";
                case 8:
                    return "osenseGetModeStatus";
                case 9:
                    return "osenseGetPerfLimit";
                case 10:
                    return "registerEventCallback";
                case 11:
                    return "unregisterEventCallbackWithConfig";
                case 12:
                    return "unregisterEventCallback";
                case 13:
                    return "notifyProcessTerminate";
                case 14:
                    return "notifyProcessTerminateFinish";
                case 15:
                    return "requestSceneAction";
                case 16:
                    return "requestSysResource";
                case 17:
                    return "releaseSysResource";
                case 18:
                    return "reportKeyThread";
                case 19:
                    return "removeKeyThread";
                case 20:
                    return "isUafKeyThreadEnabled";
                case 21:
                    return "isUafEnabled";
                case 22:
                    return "requestFreezeDelay";
                case 23:
                    return "cancelFreezeDelay";
                case 24:
                    return "getRemainingFreezeTime";
                case 25:
                    return "startBackgroundRunning";
                case 26:
                    return "stopBackgroundRunning";
                case 27:
                    return "requestExactWork";
                case 28:
                    return "cancelExactWork";
                case 29:
                    return "requestInstantCpuLoad";
                case 30:
                    return "releaseInstantCpuLoad";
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
                data.enforceInterface(IOsenseResManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOsenseResManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    Bundle _arg1 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    athenaReqSceneAction(_arg0, _arg1);
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    Bundle _arg12 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    updateConfig(_arg02, _arg12);
                    return true;
                case 3:
                    Bundle _arg03 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    osenseSetSceneAction(_arg03);
                    return true;
                case 4:
                    String _arg04 = data.readString();
                    long _arg13 = data.readLong();
                    data.enforceNoDataAvail();
                    osenseClrSceneAction(_arg04, _arg13);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    OsenseNotifyRequest _arg14 = (OsenseNotifyRequest) data.readTypedObject(OsenseNotifyRequest.CREATOR);
                    data.enforceNoDataAvail();
                    osenseSetNotification(_arg05, _arg14);
                    return true;
                case 6:
                    String _arg06 = data.readString();
                    OsenseCtrlDataRequest _arg15 = (OsenseCtrlDataRequest) data.readTypedObject(OsenseCtrlDataRequest.CREATOR);
                    data.enforceNoDataAvail();
                    osenseSetCtrlData(_arg06, _arg15);
                    return true;
                case 7:
                    String _arg07 = data.readString();
                    data.enforceNoDataAvail();
                    osenseClrCtrlData(_arg07);
                    return true;
                case 8:
                    String _arg08 = data.readString();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result = osenseGetModeStatus(_arg08, _arg16);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 9:
                    String _arg09 = data.readString();
                    data.enforceNoDataAvail();
                    long[] _result2 = osenseGetPerfLimit(_arg09);
                    reply.writeNoException();
                    reply.writeLongArray(_result2);
                    return true;
                case 10:
                    IOsenseEventCallback _arg010 = IOsenseEventCallback.Stub.asInterface(data.readStrongBinder());
                    EventConfig _arg17 = (EventConfig) data.readTypedObject(EventConfig.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = registerEventCallback(_arg010, _arg17);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 11:
                    IOsenseEventCallback _arg011 = IOsenseEventCallback.Stub.asInterface(data.readStrongBinder());
                    EventConfig _arg18 = (EventConfig) data.readTypedObject(EventConfig.CREATOR);
                    data.enforceNoDataAvail();
                    int _result4 = unregisterEventCallbackWithConfig(_arg011, _arg18);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 12:
                    IOsenseEventCallback _arg012 = IOsenseEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    int _result5 = unregisterEventCallback(_arg012);
                    reply.writeNoException();
                    reply.writeInt(_result5);
                    return true;
                case 13:
                    int[] _arg013 = data.createIntArray();
                    String _arg19 = data.readString();
                    data.enforceNoDataAvail();
                    notifyProcessTerminate(_arg013, _arg19);
                    reply.writeNoException();
                    return true;
                case 14:
                    IOsenseEventCallback _arg014 = IOsenseEventCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    notifyProcessTerminateFinish(_arg014);
                    reply.writeNoException();
                    return true;
                case 15:
                    Bundle _arg015 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    requestSceneAction(_arg015);
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    Bundle _arg110 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    requestSysResource(_arg016, _arg110);
                    reply.writeNoException();
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    releaseSysResource(_arg017);
                    reply.writeNoException();
                    return true;
                case 18:
                    String _arg018 = data.readString();
                    int _arg111 = data.readInt();
                    int _arg2 = data.readInt();
                    Bundle _arg3 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    reportKeyThread(_arg018, _arg111, _arg2, _arg3);
                    reply.writeNoException();
                    return true;
                case 19:
                    String _arg019 = data.readString();
                    int _arg112 = data.readInt();
                    data.enforceNoDataAvail();
                    removeKeyThread(_arg019, _arg112);
                    reply.writeNoException();
                    return true;
                case 20:
                    boolean _result6 = isUafKeyThreadEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 21:
                    boolean _result7 = isUafEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 22:
                    String _arg020 = data.readString();
                    int _arg113 = data.readInt();
                    int _arg22 = data.readInt();
                    String _arg32 = data.readString();
                    IFreezeDelayCallback _arg4 = IFreezeDelayCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    requestFreezeDelay(_arg020, _arg113, _arg22, _arg32, _arg4);
                    return true;
                case 23:
                    String _arg021 = data.readString();
                    int _arg114 = data.readInt();
                    int _arg23 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = cancelFreezeDelay(_arg021, _arg114, _arg23);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 24:
                    String _arg022 = data.readString();
                    int _arg115 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result9 = getRemainingFreezeTime(_arg022, _arg115);
                    reply.writeNoException();
                    reply.writeLong(_result9);
                    return true;
                case 25:
                    String _arg023 = data.readString();
                    int _arg116 = data.readInt();
                    int _arg24 = data.readInt();
                    int _arg33 = data.readInt();
                    IBgRunningCallback _arg42 = IBgRunningCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    startBackgroundRunning(_arg023, _arg116, _arg24, _arg33, _arg42);
                    return true;
                case 26:
                    String _arg024 = data.readString();
                    int _arg117 = data.readInt();
                    int _arg25 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result10 = stopBackgroundRunning(_arg024, _arg117, _arg25);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 27:
                    String _arg025 = data.readString();
                    int _arg118 = data.readInt();
                    String _arg26 = data.readString();
                    int _arg34 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result11 = requestExactWork(_arg025, _arg118, _arg26, _arg34);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 28:
                    String _arg026 = data.readString();
                    int _arg119 = data.readInt();
                    int _arg27 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result12 = cancelExactWork(_arg026, _arg119, _arg27);
                    reply.writeNoException();
                    reply.writeBoolean(_result12);
                    return true;
                case 29:
                    requestInstantCpuLoad();
                    reply.writeNoException();
                    return true;
                case 30:
                    releaseInstantCpuLoad();
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Proxy implements IOsenseResManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOsenseResManager.DESCRIPTOR;
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void athenaReqSceneAction(String featureType, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(featureType);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void updateConfig(String type, Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(type);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void osenseSetSceneAction(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void osenseClrSceneAction(String identity, long handle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    _data.writeLong(handle);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void osenseSetNotification(String identity, OsenseNotifyRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void osenseSetCtrlData(String identity, OsenseCtrlDataRequest request) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    _data.writeTypedObject(request, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void osenseClrCtrlData(String identity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public int osenseGetModeStatus(String identity, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    _data.writeInt(mode);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public long[] osenseGetPerfLimit(String identity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(identity);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    long[] _result = _reply.createLongArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public int registerEventCallback(IOsenseEventCallback callback, EventConfig eventConfig) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(eventConfig, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public int unregisterEventCallbackWithConfig(IOsenseEventCallback callback, EventConfig eventConfig) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeTypedObject(eventConfig, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public int unregisterEventCallback(IOsenseEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void notifyProcessTerminate(int[] pids, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeIntArray(pids);
                    _data.writeString(reason);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void notifyProcessTerminateFinish(IOsenseEventCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void requestSceneAction(Bundle bundle) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeTypedObject(bundle, 0);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void requestSysResource(int eventId, Bundle extra) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeInt(eventId);
                    _data.writeTypedObject(extra, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void releaseSysResource(int eventId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeInt(eventId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void reportKeyThread(String threadName, int tid, int supportedEventId, Bundle extra) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(threadName);
                    _data.writeInt(tid);
                    _data.writeInt(supportedEventId);
                    _data.writeTypedObject(extra, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void removeKeyThread(String threadName, int tid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(threadName);
                    _data.writeInt(tid);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean isUafKeyThreadEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean isUafEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void requestFreezeDelay(String packageName, int uid, int pid, String reason, IFreezeDelayCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeString(reason);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(22, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean cancelFreezeDelay(String packageName, int uid, int requestId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(requestId);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public long getRemainingFreezeTime(String packageName, int uid) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void startBackgroundRunning(String packageName, int uid, int pid, int bgMode, IBgRunningCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(pid);
                    _data.writeInt(bgMode);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(25, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean stopBackgroundRunning(String packageName, int uid, int requestId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(requestId);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean requestExactWork(String packageName, int uid, String reason, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeString(reason);
                    _data.writeInt(mode);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public boolean cancelExactWork(String packageName, int uid, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    _data.writeInt(uid);
                    _data.writeInt(mode);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void requestInstantCpuLoad() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.osense.IOsenseResManager
            public void releaseInstantCpuLoad() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOsenseResManager.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 29;
        }
    }
}
