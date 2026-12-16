package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.evolution.RsmcKeyAuthResult;
import com.oplus.evolution.RsmcMailSynchronizeData;
import com.oplus.evolution.RsmcReceiveSms;
import com.oplus.evolution.RsmcSendStatus;
import com.oplus.evolution.RsmcStateInfo;
import com.oplus.evolution.SatelliteNasInfo;
import com.oplus.evolution.SatelliteServiceState;
import com.oplus.evolution.SatelliteSignalStrength;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISatelliteCallback extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.ISatelliteCallback";

    void onAudioAntennaTypeChanged(int i) throws RemoteException;

    void onCallStateChanged(int i) throws RemoteException;

    void onModeCapabilityChanged(int i) throws RemoteException;

    void onModeStateStateChanged(int i, boolean z) throws RemoteException;

    void onNasInfoChanged(SatelliteNasInfo satelliteNasInfo) throws RemoteException;

    void onRadioStateChanged(boolean z, boolean z2) throws RemoteException;

    void onRsmcEnableChanged(boolean z) throws RemoteException;

    void onRsmcKeyAuthResultChanged(int i, RsmcKeyAuthResult rsmcKeyAuthResult) throws RemoteException;

    void onRsmcOperatorChanged(int i) throws RemoteException;

    void onRsmcProcessStateChanged(boolean z, boolean z2) throws RemoteException;

    void onRsmcReceiveSmcSms(int i, RsmcReceiveSms rsmcReceiveSms) throws RemoteException;

    void onRsmcSendStatus(int i, RsmcSendStatus rsmcSendStatus) throws RemoteException;

    void onRsmcServiceStatus(boolean z, int i) throws RemoteException;

    void onRsmcStateInfoChanged(RsmcStateInfo rsmcStateInfo) throws RemoteException;

    void onRsmcSyncMessageResult(int i, RsmcMailSynchronizeData[] rsmcMailSynchronizeDataArr) throws RemoteException;

    void onRsmcSysStatusChanged(int i, int i2) throws RemoteException;

    void onServiceStateChanged(SatelliteServiceState satelliteServiceState) throws RemoteException;

    void onSignalStrengthChanged(SatelliteSignalStrength satelliteSignalStrength) throws RemoteException;

    void onSmsStateChanged(int i) throws RemoteException;

    void onTemperatureChanged(int i, double d) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ISatelliteCallback {
        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onCallStateChanged(int newState) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onSignalStrengthChanged(SatelliteSignalStrength newSignal) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onServiceStateChanged(SatelliteServiceState newSs) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRadioStateChanged(boolean avalible, boolean refresh) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onModeStateStateChanged(int mode, boolean enable) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onTemperatureChanged(int type, double temp) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onAudioAntennaTypeChanged(int type) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onNasInfoChanged(SatelliteNasInfo info) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onModeCapabilityChanged(int mode) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onSmsStateChanged(int newState) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcSysStatusChanged(int status, int cause) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcStateInfoChanged(RsmcStateInfo info) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcSendStatus(int operator, RsmcSendStatus sendSmsStatus) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcReceiveSmcSms(int operator, RsmcReceiveSms receiveSms) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcServiceStatus(boolean isInService, int cause) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcEnableChanged(boolean enable) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcOperatorChanged(int opr) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcKeyAuthResultChanged(int operator, RsmcKeyAuthResult result) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcProcessStateChanged(boolean fwService, boolean nativeService) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteCallback
        public void onRsmcSyncMessageResult(int operator, RsmcMailSynchronizeData[] syncData) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ISatelliteCallback {
        static final int TRANSACTION_onAudioAntennaTypeChanged = 8;
        static final int TRANSACTION_onCallStateChanged = 2;
        static final int TRANSACTION_onModeCapabilityChanged = 10;
        static final int TRANSACTION_onModeStateStateChanged = 6;
        static final int TRANSACTION_onNasInfoChanged = 9;
        static final int TRANSACTION_onRadioStateChanged = 5;
        static final int TRANSACTION_onRsmcEnableChanged = 17;
        static final int TRANSACTION_onRsmcKeyAuthResultChanged = 19;
        static final int TRANSACTION_onRsmcOperatorChanged = 18;
        static final int TRANSACTION_onRsmcProcessStateChanged = 20;
        static final int TRANSACTION_onRsmcReceiveSmcSms = 15;
        static final int TRANSACTION_onRsmcSendStatus = 14;
        static final int TRANSACTION_onRsmcServiceStatus = 16;
        static final int TRANSACTION_onRsmcStateInfoChanged = 13;
        static final int TRANSACTION_onRsmcSyncMessageResult = 21;
        static final int TRANSACTION_onRsmcSysStatusChanged = 12;
        static final int TRANSACTION_onServiceStateChanged = 4;
        static final int TRANSACTION_onSignalStrengthChanged = 3;
        static final int TRANSACTION_onSmsStateChanged = 11;
        static final int TRANSACTION_onTemperatureChanged = 7;

        public Stub() {
            attachInterface(this, ISatelliteCallback.DESCRIPTOR);
        }

        public static ISatelliteCallback asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISatelliteCallback.DESCRIPTOR);
            if (iin != null && (iin instanceof ISatelliteCallback)) {
                return (ISatelliteCallback) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        public static String getDefaultTransactionName(int transactionCode) {
            switch (transactionCode) {
                case 2:
                    return "onCallStateChanged";
                case 3:
                    return "onSignalStrengthChanged";
                case 4:
                    return "onServiceStateChanged";
                case 5:
                    return "onRadioStateChanged";
                case 6:
                    return "onModeStateStateChanged";
                case 7:
                    return "onTemperatureChanged";
                case 8:
                    return "onAudioAntennaTypeChanged";
                case 9:
                    return "onNasInfoChanged";
                case 10:
                    return "onModeCapabilityChanged";
                case 11:
                    return "onSmsStateChanged";
                case 12:
                    return "onRsmcSysStatusChanged";
                case 13:
                    return "onRsmcStateInfoChanged";
                case 14:
                    return "onRsmcSendStatus";
                case 15:
                    return "onRsmcReceiveSmcSms";
                case 16:
                    return "onRsmcServiceStatus";
                case 17:
                    return "onRsmcEnableChanged";
                case 18:
                    return "onRsmcOperatorChanged";
                case 19:
                    return "onRsmcKeyAuthResultChanged";
                case 20:
                    return "onRsmcProcessStateChanged";
                case 21:
                    return "onRsmcSyncMessageResult";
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
                data.enforceInterface(ISatelliteCallback.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISatelliteCallback.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onCallStateChanged(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    SatelliteSignalStrength _arg02 = (SatelliteSignalStrength) data.readTypedObject(SatelliteSignalStrength.CREATOR);
                    data.enforceNoDataAvail();
                    onSignalStrengthChanged(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    SatelliteServiceState _arg03 = (SatelliteServiceState) data.readTypedObject(SatelliteServiceState.CREATOR);
                    data.enforceNoDataAvail();
                    onServiceStateChanged(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    boolean _arg04 = data.readBoolean();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onRadioStateChanged(_arg04, _arg1);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg05 = data.readInt();
                    boolean _arg12 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onModeStateStateChanged(_arg05, _arg12);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    double _arg13 = data.readDouble();
                    data.enforceNoDataAvail();
                    onTemperatureChanged(_arg06, _arg13);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    onAudioAntennaTypeChanged(_arg07);
                    reply.writeNoException();
                    return true;
                case 9:
                    SatelliteNasInfo _arg08 = (SatelliteNasInfo) data.readTypedObject(SatelliteNasInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onNasInfoChanged(_arg08);
                    reply.writeNoException();
                    return true;
                case 10:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    onModeCapabilityChanged(_arg09);
                    reply.writeNoException();
                    return true;
                case 11:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    onSmsStateChanged(_arg010);
                    reply.writeNoException();
                    return true;
                case 12:
                    int _arg011 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    onRsmcSysStatusChanged(_arg011, _arg14);
                    reply.writeNoException();
                    return true;
                case 13:
                    RsmcStateInfo _arg012 = (RsmcStateInfo) data.readTypedObject(RsmcStateInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onRsmcStateInfoChanged(_arg012);
                    reply.writeNoException();
                    return true;
                case 14:
                    int _arg013 = data.readInt();
                    RsmcSendStatus _arg15 = (RsmcSendStatus) data.readTypedObject(RsmcSendStatus.CREATOR);
                    data.enforceNoDataAvail();
                    onRsmcSendStatus(_arg013, _arg15);
                    reply.writeNoException();
                    return true;
                case 15:
                    int _arg014 = data.readInt();
                    RsmcReceiveSms _arg16 = (RsmcReceiveSms) data.readTypedObject(RsmcReceiveSms.CREATOR);
                    data.enforceNoDataAvail();
                    onRsmcReceiveSmcSms(_arg014, _arg16);
                    reply.writeNoException();
                    return true;
                case 16:
                    boolean _arg015 = data.readBoolean();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    onRsmcServiceStatus(_arg015, _arg17);
                    reply.writeNoException();
                    return true;
                case 17:
                    boolean _arg016 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onRsmcEnableChanged(_arg016);
                    reply.writeNoException();
                    return true;
                case 18:
                    int _arg017 = data.readInt();
                    data.enforceNoDataAvail();
                    onRsmcOperatorChanged(_arg017);
                    reply.writeNoException();
                    return true;
                case 19:
                    int _arg018 = data.readInt();
                    RsmcKeyAuthResult _arg18 = (RsmcKeyAuthResult) data.readTypedObject(RsmcKeyAuthResult.CREATOR);
                    data.enforceNoDataAvail();
                    onRsmcKeyAuthResultChanged(_arg018, _arg18);
                    reply.writeNoException();
                    return true;
                case 20:
                    boolean _arg019 = data.readBoolean();
                    boolean _arg19 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onRsmcProcessStateChanged(_arg019, _arg19);
                    reply.writeNoException();
                    return true;
                case 21:
                    int _arg020 = data.readInt();
                    RsmcMailSynchronizeData[] _arg110 = (RsmcMailSynchronizeData[]) data.createTypedArray(RsmcMailSynchronizeData.CREATOR);
                    data.enforceNoDataAvail();
                    onRsmcSyncMessageResult(_arg020, _arg110);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISatelliteCallback {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISatelliteCallback.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onCallStateChanged(int newState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(newState);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onSignalStrengthChanged(SatelliteSignalStrength newSignal) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeTypedObject(newSignal, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onServiceStateChanged(SatelliteServiceState newSs) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeTypedObject(newSs, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRadioStateChanged(boolean avalible, boolean refresh) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeBoolean(avalible);
                    _data.writeBoolean(refresh);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onModeStateStateChanged(int mode, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onTemperatureChanged(int type, double temp) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeDouble(temp);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onAudioAntennaTypeChanged(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onNasInfoChanged(SatelliteNasInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onModeCapabilityChanged(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onSmsStateChanged(int newState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(newState);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcSysStatusChanged(int status, int cause) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(status);
                    _data.writeInt(cause);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcStateInfoChanged(RsmcStateInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcSendStatus(int operator, RsmcSendStatus sendSmsStatus) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeTypedObject(sendSmsStatus, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcReceiveSmcSms(int operator, RsmcReceiveSms receiveSms) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeTypedObject(receiveSms, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcServiceStatus(boolean isInService, int cause) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeBoolean(isInService);
                    _data.writeInt(cause);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcEnableChanged(boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcOperatorChanged(int opr) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(opr);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcKeyAuthResultChanged(int operator, RsmcKeyAuthResult result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcProcessStateChanged(boolean fwService, boolean nativeService) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeBoolean(fwService);
                    _data.writeBoolean(nativeService);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteCallback
            public void onRsmcSyncMessageResult(int operator, RsmcMailSynchronizeData[] syncData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteCallback.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeTypedArray(syncData, 0);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 20;
        }
    }
}
