package com.mediatek.networkpolicymanager;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public interface INOSListener extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.networkpolicymanager.INOSListener";
    public static final int LINKQUALITY_LEVEL_BASE = 0;
    public static final int LINKQUALITY_LEVEL_GOOD = 5;
    public static final int LINKQUALITY_LEVEL_GREAT = 6;
    public static final int LINKQUALITY_LEVEL_MODERATE = 4;
    public static final int LINKQUALITY_LEVEL_NUM = 6;
    public static final int LINKQUALITY_LEVEL_POOR = 3;
    public static final int LINKQUALITY_LEVEL_UNKNOWN = 1;
    public static final int LINKQUALITY_LEVEL_WORSE = 2;
    public static final int MONITOR_STATE_BASE = 0;
    public static final int MONITOR_STATE_IDLE = 4;
    public static final int MONITOR_STATE_NOTSTART = 2;
    public static final int MONITOR_STATE_NUM = 4;
    public static final int MONITOR_STATE_RUNNING = 3;
    public static final int MONITOR_STATE_UNKNOWN = 1;
    public static final int NETWORK_TYPE_BASE = 1;
    public static final int NETWORK_TYPE_BLUETOOTH = 8;
    public static final int NETWORK_TYPE_ETHERNET = 16;
    public static final int NETWORK_TYPE_MAX = 32;
    public static final int NETWORK_TYPE_MOBILE = 2;
    public static final int NETWORK_TYPE_UNKNOWN = 1;
    public static final int NETWORK_TYPE_WIFI = 4;
    public static final int SENSITIVITY_LEVEL_BASE = 0;
    public static final int SENSITIVITY_LEVEL_HIGH = 4;
    public static final int SENSITIVITY_LEVEL_LOW = 2;
    public static final int SENSITIVITY_LEVEL_MEDIUM = 3;
    public static final int SENSITIVITY_LEVEL_NUM = 4;
    public static final int SENSITIVITY_LEVEL_UNKNOWN = 1;
    public static final int SIGNAL_STRENGTH_BASE = 0;
    public static final int SIGNAL_STRENGTH_GOOD = 5;
    public static final int SIGNAL_STRENGTH_GREAT = 6;
    public static final int SIGNAL_STRENGTH_MODERATE = 4;
    public static final int SIGNAL_STRENGTH_NONE_OR_UNKNOWN = 1;
    public static final int SIGNAL_STRENGTH_NUM = 6;
    public static final int SIGNAL_STRENGTH_POOR = 3;
    public static final int SIGNAL_STRENGTH_WORSE = 2;

    void onCfgParmChanged(int i, Bundle bundle) throws RemoteException;

    void onLinstenerStateChanged(boolean z, Bundle bundle) throws RemoteException;

    void onMonitorFullLinkQualityAlarm(int i, int i2, Bundle bundle) throws RemoteException;

    void onMonitorLocalLinkQualityAlarm(int i, int i2, Bundle bundle) throws RemoteException;

    void onMonitorSensitivityChanged(int i, int i2, Bundle bundle) throws RemoteException;

    void onMonitorSignalStrengthAlarm(int i, int i2, Bundle bundle) throws RemoteException;

    void onMonitorStateChanged(int i, int i2, Bundle bundle) throws RemoteException;

    void onServiceDie() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class Default implements INOSListener {
        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onMonitorStateChanged(int networkType, int state, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onMonitorSensitivityChanged(int networkType, int sensitivity, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onMonitorLocalLinkQualityAlarm(int networkType, int level, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onMonitorFullLinkQualityAlarm(int networkType, int level, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onMonitorSignalStrengthAlarm(int networkType, int level, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onLinstenerStateChanged(boolean active, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onServiceDie() throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INOSListener
        public void onCfgParmChanged(int networkType, Bundle b) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static abstract class Stub extends Binder implements INOSListener {
        static final int TRANSACTION_onCfgParmChanged = 8;
        static final int TRANSACTION_onLinstenerStateChanged = 6;
        static final int TRANSACTION_onMonitorFullLinkQualityAlarm = 4;
        static final int TRANSACTION_onMonitorLocalLinkQualityAlarm = 3;
        static final int TRANSACTION_onMonitorSensitivityChanged = 2;
        static final int TRANSACTION_onMonitorSignalStrengthAlarm = 5;
        static final int TRANSACTION_onMonitorStateChanged = 1;
        static final int TRANSACTION_onServiceDie = 7;

        public Stub() {
            attachInterface(this, INOSListener.DESCRIPTOR);
        }

        public static INOSListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INOSListener.DESCRIPTOR);
            if (iin != null && (iin instanceof INOSListener)) {
                return (INOSListener) iin;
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
                data.enforceInterface(INOSListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INOSListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    int _arg1 = data.readInt();
                    Bundle _arg2 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitorStateChanged(_arg0, _arg1, _arg2);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    Bundle _arg22 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitorSensitivityChanged(_arg02, _arg12, _arg22);
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    Bundle _arg23 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitorLocalLinkQualityAlarm(_arg03, _arg13, _arg23);
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    int _arg14 = data.readInt();
                    Bundle _arg24 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitorFullLinkQualityAlarm(_arg04, _arg14, _arg24);
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    int _arg15 = data.readInt();
                    Bundle _arg25 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onMonitorSignalStrengthAlarm(_arg05, _arg15, _arg25);
                    return true;
                case 6:
                    boolean _arg06 = data.readBoolean();
                    Bundle _arg16 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onLinstenerStateChanged(_arg06, _arg16);
                    return true;
                case 7:
                    onServiceDie();
                    return true;
                case 8:
                    int _arg07 = data.readInt();
                    Bundle _arg17 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onCfgParmChanged(_arg07, _arg17);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
        private static class Proxy implements INOSListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INOSListener.DESCRIPTOR;
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onMonitorStateChanged(int networkType, int state, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(state);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onMonitorSensitivityChanged(int networkType, int sensitivity, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(sensitivity);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onMonitorLocalLinkQualityAlarm(int networkType, int level, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(level);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onMonitorFullLinkQualityAlarm(int networkType, int level, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(level);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onMonitorSignalStrengthAlarm(int networkType, int level, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeInt(level);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onLinstenerStateChanged(boolean active, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeBoolean(active);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onServiceDie() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INOSListener
            public void onCfgParmChanged(int networkType, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INOSListener.DESCRIPTOR);
                    _data.writeInt(networkType);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
