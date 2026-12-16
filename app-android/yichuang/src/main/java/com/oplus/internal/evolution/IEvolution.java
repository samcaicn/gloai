package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.os.ResultReceiver;
import com.oplus.evolution.RsmcAllowQueryResult;
import com.oplus.evolution.RsmcMessage;
import com.oplus.evolution.RsmcProductCapability;
import com.oplus.evolution.SatelliteServiceState;
import com.oplus.evolution.SatelliteSignalStrength;
import com.oplus.internal.evolution.ISatelliteCallback;
import com.oplus.internal.evolution.ISatelliteReadyCallback;
import com.oplus.internal.evolution.ISatelliteRsmcClientCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IEvolution extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.IEvolution";

    int getAudioAntennaType() throws RemoteException;

    int getCurrentTemperature(String str, int i) throws RemoteException;

    int getRsmcOperator() throws RemoteException;

    PersistableBundle getSatelliteConfig() throws RemoteException;

    int getSatelliteMode(String str) throws RemoteException;

    SatelliteServiceState getSatelliteServiceState() throws RemoteException;

    int getSatelliteSignalClassification(String str) throws RemoteException;

    SatelliteSignalStrength getSatelliteSignalStrength() throws RemoteException;

    boolean isRsmcEnabled() throws RemoteException;

    boolean isSatelliteEnable(String str) throws RemoteException;

    boolean isSatelliteInCall(String str) throws RemoteException;

    boolean isSatelliteInSms(String str) throws RemoteException;

    boolean isSatelliteSupportOnDevice(String str) throws RemoteException;

    void notifyOperateStatus(int i) throws RemoteException;

    void notifyRsmcCommSysStatus(int i, ResultReceiver resultReceiver) throws RemoteException;

    void notifyRsmcOperateStatus(int i, ResultReceiver resultReceiver) throws RemoteException;

    RsmcAllowQueryResult queryRsmcAllowedReceiveState(int i, int i2) throws RemoteException;

    RsmcAllowQueryResult queryRsmcAllowedSendState(int i, int i2) throws RemoteException;

    RsmcProductCapability queryRsmcProductCapability() throws RemoteException;

    void querySmcState() throws RemoteException;

    void readRsmcFile(int i) throws RemoteException;

    void receiveRsmcMessage(int i, int i2, int i3, ResultReceiver resultReceiver) throws RemoteException;

    boolean registerStatelliteCallback(String str, int[] iArr, ISatelliteCallback iSatelliteCallback) throws RemoteException;

    boolean removeSatelliteReadyCallback(String str, ISatelliteReadyCallback iSatelliteReadyCallback) throws RemoteException;

    boolean removeSmcCallback() throws RemoteException;

    void requestKeyAndAuthResult(int i, int i2, ResultReceiver resultReceiver) throws RemoteException;

    void requestRsmcUpdateEphemeris() throws RemoteException;

    void requestSatelliteSearchNetwork(String str) throws RemoteException;

    void requestSetPriorArfcns(String str, String str2, Message message) throws RemoteException;

    void resetSatelliteLocation(String str) throws RemoteException;

    void sendFactoryRequestRaw(String str, byte[] bArr, Message message) throws RemoteException;

    void sendRsmcMessage(int i, RsmcMessage rsmcMessage, ResultReceiver resultReceiver) throws RemoteException;

    void sendSatelliteRequestRaw(String str, byte[] bArr, Message message) throws RemoteException;

    void sendSmcData(int i, int i2, byte[] bArr) throws RemoteException;

    void setAudioAntennaType(int i) throws RemoteException;

    boolean setRsmcEnabled(boolean z) throws RemoteException;

    void setRsmcOperator(int i) throws RemoteException;

    void setSatelliteActiveSlotId(String str, int i) throws RemoteException;

    void setSatelliteEnable(String str, int i, boolean z) throws RemoteException;

    void setSatellitePower(String str, boolean z) throws RemoteException;

    boolean setSatelliteReadyCallback(String str, ISatelliteReadyCallback iSatelliteReadyCallback) throws RemoteException;

    boolean setSmcCallback(ISatelliteRsmcClientCallback iSatelliteRsmcClientCallback) throws RemoteException;

    void startRsmcService(ResultReceiver resultReceiver) throws RemoteException;

    void stopRsmcService(ResultReceiver resultReceiver) throws RemoteException;

    void stopSatelliteSearchNetwork(String str) throws RemoteException;

    void syncRsmcMessageWhenOnline(int i, int i2, ResultReceiver resultReceiver) throws RemoteException;

    boolean unregisterStatelliteCallback(String str, ISatelliteCallback iSatelliteCallback) throws RemoteException;

    void writeRsmcFile(int i, int i2, byte[] bArr) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IEvolution {
        @Override // com.oplus.internal.evolution.IEvolution
        public void sendSatelliteRequestRaw(String pkName, byte[] data, Message result) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void sendFactoryRequestRaw(String pkName, byte[] data, Message result) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean registerStatelliteCallback(String pkName, int[] events, ISatelliteCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean unregisterStatelliteCallback(String pkName, ISatelliteCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public int getSatelliteMode(String pkName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean setSatelliteReadyCallback(String pkName, ISatelliteReadyCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void setSatelliteEnable(String pkName, int satelliteMode, boolean enable) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean isSatelliteEnable(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void setSatelliteActiveSlotId(String pkName, int slotId) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void setSatellitePower(String pkName, boolean on) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void requestSatelliteSearchNetwork(String pkName) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void stopSatelliteSearchNetwork(String pkName) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean isSatelliteSupportOnDevice(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean isSatelliteInCall(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void resetSatelliteLocation(String pkName) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public SatelliteSignalStrength getSatelliteSignalStrength() throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public SatelliteServiceState getSatelliteServiceState() throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public int getAudioAntennaType() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void setAudioAntennaType(int type) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean removeSatelliteReadyCallback(String pkName, ISatelliteReadyCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public int getCurrentTemperature(String pkName, int type) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean isSatelliteInSms(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean isRsmcEnabled() throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean setRsmcEnabled(boolean enabled) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void requestRsmcUpdateEphemeris() throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public int getRsmcOperator() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void requestKeyAndAuthResult(int operator, int param, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void startRsmcService(ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void stopRsmcService(ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public RsmcProductCapability queryRsmcProductCapability() throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void notifyRsmcOperateStatus(int type, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public RsmcAllowQueryResult queryRsmcAllowedSendState(int operator, int param) throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public RsmcAllowQueryResult queryRsmcAllowedReceiveState(int operator, int param) throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void notifyRsmcCommSysStatus(int status, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void sendRsmcMessage(int operator, RsmcMessage message, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void receiveRsmcMessage(int operator, int idx, int param, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void syncRsmcMessageWhenOnline(int operator, int param, ResultReceiver receiver) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void setRsmcOperator(int operator) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void notifyOperateStatus(int operator) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public int getSatelliteSignalClassification(String pkName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean setSmcCallback(ISatelliteRsmcClientCallback cb) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public boolean removeSmcCallback() throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void querySmcState() throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void writeRsmcFile(int pathType, int len, byte[] data) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void readRsmcFile(int pathType) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void sendSmcData(int type, int len, byte[] val) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public void requestSetPriorArfcns(String pkName, String arfcns, Message result) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.IEvolution
        public PersistableBundle getSatelliteConfig() throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IEvolution {
        static final int TRANSACTION_getAudioAntennaType = 19;
        static final int TRANSACTION_getCurrentTemperature = 31;
        static final int TRANSACTION_getRsmcOperator = 36;
        static final int TRANSACTION_getSatelliteConfig = 58;
        static final int TRANSACTION_getSatelliteMode = 6;
        static final int TRANSACTION_getSatelliteServiceState = 18;
        static final int TRANSACTION_getSatelliteSignalClassification = 50;
        static final int TRANSACTION_getSatelliteSignalStrength = 17;
        static final int TRANSACTION_isRsmcEnabled = 33;
        static final int TRANSACTION_isSatelliteEnable = 9;
        static final int TRANSACTION_isSatelliteInCall = 15;
        static final int TRANSACTION_isSatelliteInSms = 32;
        static final int TRANSACTION_isSatelliteSupportOnDevice = 14;
        static final int TRANSACTION_notifyOperateStatus = 49;
        static final int TRANSACTION_notifyRsmcCommSysStatus = 44;
        static final int TRANSACTION_notifyRsmcOperateStatus = 41;
        static final int TRANSACTION_queryRsmcAllowedReceiveState = 43;
        static final int TRANSACTION_queryRsmcAllowedSendState = 42;
        static final int TRANSACTION_queryRsmcProductCapability = 40;
        static final int TRANSACTION_querySmcState = 53;
        static final int TRANSACTION_readRsmcFile = 55;
        static final int TRANSACTION_receiveRsmcMessage = 46;
        static final int TRANSACTION_registerStatelliteCallback = 4;
        static final int TRANSACTION_removeSatelliteReadyCallback = 21;
        static final int TRANSACTION_removeSmcCallback = 52;
        static final int TRANSACTION_requestKeyAndAuthResult = 37;
        static final int TRANSACTION_requestRsmcUpdateEphemeris = 35;
        static final int TRANSACTION_requestSatelliteSearchNetwork = 12;
        static final int TRANSACTION_requestSetPriorArfcns = 57;
        static final int TRANSACTION_resetSatelliteLocation = 16;
        static final int TRANSACTION_sendFactoryRequestRaw = 3;
        static final int TRANSACTION_sendRsmcMessage = 45;
        static final int TRANSACTION_sendSatelliteRequestRaw = 2;
        static final int TRANSACTION_sendSmcData = 56;
        static final int TRANSACTION_setAudioAntennaType = 20;
        static final int TRANSACTION_setRsmcEnabled = 34;
        static final int TRANSACTION_setRsmcOperator = 48;
        static final int TRANSACTION_setSatelliteActiveSlotId = 10;
        static final int TRANSACTION_setSatelliteEnable = 8;
        static final int TRANSACTION_setSatellitePower = 11;
        static final int TRANSACTION_setSatelliteReadyCallback = 7;
        static final int TRANSACTION_setSmcCallback = 51;
        static final int TRANSACTION_startRsmcService = 38;
        static final int TRANSACTION_stopRsmcService = 39;
        static final int TRANSACTION_stopSatelliteSearchNetwork = 13;
        static final int TRANSACTION_syncRsmcMessageWhenOnline = 47;
        static final int TRANSACTION_unregisterStatelliteCallback = 5;
        static final int TRANSACTION_writeRsmcFile = 54;

        public Stub() {
            attachInterface(this, IEvolution.DESCRIPTOR);
        }

        public static IEvolution asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IEvolution.DESCRIPTOR);
            if (iin != null && (iin instanceof IEvolution)) {
                return (IEvolution) iin;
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
                    return "sendSatelliteRequestRaw";
                case 3:
                    return "sendFactoryRequestRaw";
                case 4:
                    return "registerStatelliteCallback";
                case 5:
                    return "unregisterStatelliteCallback";
                case 6:
                    return "getSatelliteMode";
                case 7:
                    return "setSatelliteReadyCallback";
                case 8:
                    return "setSatelliteEnable";
                case 9:
                    return "isSatelliteEnable";
                case 10:
                    return "setSatelliteActiveSlotId";
                case 11:
                    return "setSatellitePower";
                case 12:
                    return "requestSatelliteSearchNetwork";
                case 13:
                    return "stopSatelliteSearchNetwork";
                case 14:
                    return "isSatelliteSupportOnDevice";
                case 15:
                    return "isSatelliteInCall";
                case 16:
                    return "resetSatelliteLocation";
                case 17:
                    return "getSatelliteSignalStrength";
                case 18:
                    return "getSatelliteServiceState";
                case 19:
                    return "getAudioAntennaType";
                case 20:
                    return "setAudioAntennaType";
                case 21:
                    return "removeSatelliteReadyCallback";
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                default:
                    return null;
                case 31:
                    return "getCurrentTemperature";
                case 32:
                    return "isSatelliteInSms";
                case 33:
                    return "isRsmcEnabled";
                case 34:
                    return "setRsmcEnabled";
                case 35:
                    return "requestRsmcUpdateEphemeris";
                case 36:
                    return "getRsmcOperator";
                case 37:
                    return "requestKeyAndAuthResult";
                case 38:
                    return "startRsmcService";
                case 39:
                    return "stopRsmcService";
                case 40:
                    return "queryRsmcProductCapability";
                case 41:
                    return "notifyRsmcOperateStatus";
                case 42:
                    return "queryRsmcAllowedSendState";
                case 43:
                    return "queryRsmcAllowedReceiveState";
                case 44:
                    return "notifyRsmcCommSysStatus";
                case 45:
                    return "sendRsmcMessage";
                case 46:
                    return "receiveRsmcMessage";
                case 47:
                    return "syncRsmcMessageWhenOnline";
                case 48:
                    return "setRsmcOperator";
                case 49:
                    return "notifyOperateStatus";
                case 50:
                    return "getSatelliteSignalClassification";
                case 51:
                    return "setSmcCallback";
                case 52:
                    return "removeSmcCallback";
                case 53:
                    return "querySmcState";
                case 54:
                    return "writeRsmcFile";
                case 55:
                    return "readRsmcFile";
                case 56:
                    return "sendSmcData";
                case 57:
                    return "requestSetPriorArfcns";
                case 58:
                    return "getSatelliteConfig";
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IEvolution.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IEvolution.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    String _arg0 = data.readString();
                    byte[] _arg1 = data.createByteArray();
                    Message _arg2 = (Message) data.readTypedObject(Message.CREATOR);
                    data.enforceNoDataAvail();
                    sendSatelliteRequestRaw(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    byte[] _arg12 = data.createByteArray();
                    Message _arg22 = (Message) data.readTypedObject(Message.CREATOR);
                    data.enforceNoDataAvail();
                    sendFactoryRequestRaw(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    int[] _arg13 = data.createIntArray();
                    ISatelliteCallback _arg23 = ISatelliteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = registerStatelliteCallback(_arg03, _arg13, _arg23);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    ISatelliteCallback _arg14 = ISatelliteCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result2 = unregisterStatelliteCallback(_arg04, _arg14);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    int _result3 = getSatelliteMode(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    ISatelliteReadyCallback _arg15 = ISatelliteReadyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result4 = setSatelliteReadyCallback(_arg06, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 8:
                    String _arg07 = data.readString();
                    int _arg16 = data.readInt();
                    boolean _arg24 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSatelliteEnable(_arg07, _arg16, _arg24);
                    reply.writeNoException();
                    return true;
                case 9:
                    String _arg08 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result5 = isSatelliteEnable(_arg08);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 10:
                    String _arg09 = data.readString();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    setSatelliteActiveSlotId(_arg09, _arg17);
                    reply.writeNoException();
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    boolean _arg18 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setSatellitePower(_arg010, _arg18);
                    reply.writeNoException();
                    return true;
                case 12:
                    String _arg011 = data.readString();
                    data.enforceNoDataAvail();
                    requestSatelliteSearchNetwork(_arg011);
                    reply.writeNoException();
                    return true;
                case 13:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    stopSatelliteSearchNetwork(_arg012);
                    reply.writeNoException();
                    return true;
                case 14:
                    String _arg013 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result6 = isSatelliteSupportOnDevice(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 15:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result7 = isSatelliteInCall(_arg014);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 16:
                    String _arg015 = data.readString();
                    data.enforceNoDataAvail();
                    resetSatelliteLocation(_arg015);
                    reply.writeNoException();
                    return true;
                case 17:
                    SatelliteSignalStrength _result8 = getSatelliteSignalStrength();
                    reply.writeNoException();
                    reply.writeTypedObject(_result8, 1);
                    return true;
                case 18:
                    SatelliteServiceState _result9 = getSatelliteServiceState();
                    reply.writeNoException();
                    reply.writeTypedObject(_result9, 1);
                    return true;
                case 19:
                    int _result10 = getAudioAntennaType();
                    reply.writeNoException();
                    reply.writeInt(_result10);
                    return true;
                case 20:
                    int _arg016 = data.readInt();
                    data.enforceNoDataAvail();
                    setAudioAntennaType(_arg016);
                    reply.writeNoException();
                    return true;
                case 21:
                    String _arg017 = data.readString();
                    ISatelliteReadyCallback _arg19 = ISatelliteReadyCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result11 = removeSatelliteReadyCallback(_arg017, _arg19);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                default:
                    return super.onTransact(code, data, reply, flags);
                case 31:
                    String _arg018 = data.readString();
                    int _arg110 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result12 = getCurrentTemperature(_arg018, _arg110);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 32:
                    String _arg019 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result13 = isSatelliteInSms(_arg019);
                    reply.writeNoException();
                    reply.writeBoolean(_result13);
                    return true;
                case 33:
                    boolean _result14 = isRsmcEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result14);
                    return true;
                case 34:
                    boolean _arg020 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result15 = setRsmcEnabled(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result15);
                    return true;
                case 35:
                    requestRsmcUpdateEphemeris();
                    reply.writeNoException();
                    return true;
                case 36:
                    int _result16 = getRsmcOperator();
                    reply.writeNoException();
                    reply.writeInt(_result16);
                    return true;
                case 37:
                    int _arg021 = data.readInt();
                    int _arg111 = data.readInt();
                    ResultReceiver _arg25 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    requestKeyAndAuthResult(_arg021, _arg111, _arg25);
                    reply.writeNoException();
                    return true;
                case 38:
                    ResultReceiver _arg022 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    startRsmcService(_arg022);
                    reply.writeNoException();
                    return true;
                case 39:
                    ResultReceiver _arg023 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    stopRsmcService(_arg023);
                    reply.writeNoException();
                    return true;
                case 40:
                    RsmcProductCapability _result17 = queryRsmcProductCapability();
                    reply.writeNoException();
                    reply.writeTypedObject(_result17, 1);
                    return true;
                case 41:
                    int _arg024 = data.readInt();
                    ResultReceiver _arg112 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    notifyRsmcOperateStatus(_arg024, _arg112);
                    reply.writeNoException();
                    return true;
                case 42:
                    int _arg025 = data.readInt();
                    int _arg113 = data.readInt();
                    data.enforceNoDataAvail();
                    RsmcAllowQueryResult _result18 = queryRsmcAllowedSendState(_arg025, _arg113);
                    reply.writeNoException();
                    reply.writeTypedObject(_result18, 1);
                    return true;
                case 43:
                    int _arg026 = data.readInt();
                    int _arg114 = data.readInt();
                    data.enforceNoDataAvail();
                    RsmcAllowQueryResult _result19 = queryRsmcAllowedReceiveState(_arg026, _arg114);
                    reply.writeNoException();
                    reply.writeTypedObject(_result19, 1);
                    return true;
                case 44:
                    int _arg027 = data.readInt();
                    ResultReceiver _arg115 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    notifyRsmcCommSysStatus(_arg027, _arg115);
                    reply.writeNoException();
                    return true;
                case 45:
                    int _arg028 = data.readInt();
                    RsmcMessage _arg116 = (RsmcMessage) data.readTypedObject(RsmcMessage.CREATOR);
                    ResultReceiver _arg26 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    sendRsmcMessage(_arg028, _arg116, _arg26);
                    reply.writeNoException();
                    return true;
                case 46:
                    int _arg029 = data.readInt();
                    int _arg117 = data.readInt();
                    int _arg27 = data.readInt();
                    ResultReceiver _arg3 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    receiveRsmcMessage(_arg029, _arg117, _arg27, _arg3);
                    reply.writeNoException();
                    return true;
                case 47:
                    int _arg030 = data.readInt();
                    int _arg118 = data.readInt();
                    ResultReceiver _arg28 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    syncRsmcMessageWhenOnline(_arg030, _arg118, _arg28);
                    reply.writeNoException();
                    return true;
                case 48:
                    int _arg031 = data.readInt();
                    data.enforceNoDataAvail();
                    setRsmcOperator(_arg031);
                    reply.writeNoException();
                    return true;
                case 49:
                    int _arg032 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyOperateStatus(_arg032);
                    reply.writeNoException();
                    return true;
                case 50:
                    String _arg033 = data.readString();
                    data.enforceNoDataAvail();
                    int _result20 = getSatelliteSignalClassification(_arg033);
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 51:
                    ISatelliteRsmcClientCallback _arg034 = ISatelliteRsmcClientCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result21 = setSmcCallback(_arg034);
                    reply.writeNoException();
                    reply.writeBoolean(_result21);
                    return true;
                case 52:
                    boolean _result22 = removeSmcCallback();
                    reply.writeNoException();
                    reply.writeBoolean(_result22);
                    return true;
                case 53:
                    querySmcState();
                    reply.writeNoException();
                    return true;
                case 54:
                    int _arg035 = data.readInt();
                    int _arg119 = data.readInt();
                    byte[] _arg29 = data.createByteArray();
                    data.enforceNoDataAvail();
                    writeRsmcFile(_arg035, _arg119, _arg29);
                    reply.writeNoException();
                    return true;
                case 55:
                    int _arg036 = data.readInt();
                    data.enforceNoDataAvail();
                    readRsmcFile(_arg036);
                    reply.writeNoException();
                    return true;
                case 56:
                    int _arg037 = data.readInt();
                    int _arg120 = data.readInt();
                    byte[] _arg210 = data.createByteArray();
                    data.enforceNoDataAvail();
                    sendSmcData(_arg037, _arg120, _arg210);
                    reply.writeNoException();
                    return true;
                case 57:
                    String _arg038 = data.readString();
                    String _arg121 = data.readString();
                    Message _arg211 = (Message) data.readTypedObject(Message.CREATOR);
                    data.enforceNoDataAvail();
                    requestSetPriorArfcns(_arg038, _arg121, _arg211);
                    reply.writeNoException();
                    return true;
                case 58:
                    PersistableBundle _result23 = getSatelliteConfig();
                    reply.writeNoException();
                    reply.writeTypedObject(_result23, 1);
                    return true;
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IEvolution {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IEvolution.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void sendSatelliteRequestRaw(String pkName, byte[] data, Message result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeByteArray(data);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void sendFactoryRequestRaw(String pkName, byte[] data, Message result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeByteArray(data);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean registerStatelliteCallback(String pkName, int[] events, ISatelliteCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeIntArray(events);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean unregisterStatelliteCallback(String pkName, ISatelliteCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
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

            @Override // com.oplus.internal.evolution.IEvolution
            public int getSatelliteMode(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean setSatelliteReadyCallback(String pkName, ISatelliteReadyCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void setSatelliteEnable(String pkName, int satelliteMode, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(satelliteMode);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean isSatelliteEnable(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void setSatelliteActiveSlotId(String pkName, int slotId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(slotId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void setSatellitePower(String pkName, boolean on) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeBoolean(on);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void requestSatelliteSearchNetwork(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void stopSatelliteSearchNetwork(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean isSatelliteSupportOnDevice(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean isSatelliteInCall(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void resetSatelliteLocation(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public SatelliteSignalStrength getSatelliteSignalStrength() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    SatelliteSignalStrength _result = (SatelliteSignalStrength) _reply.readTypedObject(SatelliteSignalStrength.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public SatelliteServiceState getSatelliteServiceState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    SatelliteServiceState _result = (SatelliteServiceState) _reply.readTypedObject(SatelliteServiceState.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public int getAudioAntennaType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void setAudioAntennaType(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean removeSatelliteReadyCallback(String pkName, ISatelliteReadyCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public int getCurrentTemperature(String pkName, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(type);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean isSatelliteInSms(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean isRsmcEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean setRsmcEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void requestRsmcUpdateEphemeris() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public int getRsmcOperator() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void requestKeyAndAuthResult(int operator, int param, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeInt(param);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void startRsmcService(ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(38, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void stopRsmcService(ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(39, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public RsmcProductCapability queryRsmcProductCapability() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(40, _data, _reply, 0);
                    _reply.readException();
                    RsmcProductCapability _result = (RsmcProductCapability) _reply.readTypedObject(RsmcProductCapability.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void notifyRsmcOperateStatus(int type, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(41, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public RsmcAllowQueryResult queryRsmcAllowedSendState(int operator, int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeInt(param);
                    this.mRemote.transact(42, _data, _reply, 0);
                    _reply.readException();
                    RsmcAllowQueryResult _result = (RsmcAllowQueryResult) _reply.readTypedObject(RsmcAllowQueryResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public RsmcAllowQueryResult queryRsmcAllowedReceiveState(int operator, int param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeInt(param);
                    this.mRemote.transact(43, _data, _reply, 0);
                    _reply.readException();
                    RsmcAllowQueryResult _result = (RsmcAllowQueryResult) _reply.readTypedObject(RsmcAllowQueryResult.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void notifyRsmcCommSysStatus(int status, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(status);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(44, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void sendRsmcMessage(int operator, RsmcMessage message, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeTypedObject(message, 0);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(45, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void receiveRsmcMessage(int operator, int idx, int param, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeInt(idx);
                    _data.writeInt(param);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(46, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void syncRsmcMessageWhenOnline(int operator, int param, ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    _data.writeInt(param);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(47, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void setRsmcOperator(int operator) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    this.mRemote.transact(48, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void notifyOperateStatus(int operator) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(operator);
                    this.mRemote.transact(49, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public int getSatelliteSignalClassification(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(50, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean setSmcCallback(ISatelliteRsmcClientCallback cb) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeStrongInterface(cb);
                    this.mRemote.transact(51, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public boolean removeSmcCallback() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(52, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void querySmcState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(53, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void writeRsmcFile(int pathType, int len, byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(pathType);
                    _data.writeInt(len);
                    _data.writeByteArray(data);
                    this.mRemote.transact(54, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void readRsmcFile(int pathType) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(pathType);
                    this.mRemote.transact(55, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void sendSmcData(int type, int len, byte[] val) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeInt(type);
                    _data.writeInt(len);
                    _data.writeByteArray(val);
                    this.mRemote.transact(56, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public void requestSetPriorArfcns(String pkName, String arfcns, Message result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeString(arfcns);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(57, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.IEvolution
            public PersistableBundle getSatelliteConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IEvolution.DESCRIPTOR);
                    this.mRemote.transact(58, _data, _reply, 0);
                    _reply.readException();
                    PersistableBundle _result = (PersistableBundle) _reply.readTypedObject(PersistableBundle.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 57;
        }
    }
}
