package com.oplus.telephony;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.telephony.ISubsysRadio;
import com.tmobile.echolocate.DlCarrierLog;
import com.tmobile.echolocate.NetworkLog;
import com.tmobile.echolocate.RrcLog;
import com.tmobile.echolocate.SettingsLog;
import com.tmobile.echolocate.UiLog;
import com.tmobile.echolocate.UlCarrierLog;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
public interface ISubsysRadio extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.telephony.ISubsysRadio";

    String getCarrierConfigVersion() throws RemoteException;

    Map<String, String> getCarrierSa5gBandConfig() throws RemoteException;

    byte getDeviceLockStatus() throws RemoteException;

    byte[] getDeviceLockinfo() throws RemoteException;

    List<DlCarrierLog> getEchoLocateDlCarrierLog() throws RemoteException;

    NetworkLog getEchoLocateNetworkLog() throws RemoteException;

    SettingsLog getEchoLocateSettingsLog() throws RemoteException;

    UiLog getEchoLocateUiLog() throws RemoteException;

    List<UlCarrierLog> getEchoLocateUlCarrierLog() throws RemoteException;

    IBinder getMessenger() throws RemoteException;

    RrcLog getRrcLog() throws RemoteException;

    long getSimlockActivateTime() throws RemoteException;

    int getSimlockComboType() throws RemoteException;

    int getSimlockCurrentRetry() throws RemoteException;

    byte getSimlockDelayLockState() throws RemoteException;

    long getSimlockFactoryResetTime() throws RemoteException;

    byte getSimlockFeature() throws RemoteException;

    byte getSimlockFeeState() throws RemoteException;

    int getSimlockIsRegionVietnam() throws RemoteException;

    int getSimlockLockType() throws RemoteException;

    byte[] getSimlockLockmark() throws RemoteException;

    int getSimlockMaxRetry() throws RemoteException;

    byte getSimlockOperatorId() throws RemoteException;

    int getSimlockSimState(int i) throws RemoteException;

    byte getSimlockUnlockState(int i) throws RemoteException;

    byte[] getSimlockVersion() throws RemoteException;

    int getSyncNr5gFullVoiceSupport() throws RemoteException;

    long getTestModeMask() throws RemoteException;

    boolean isImsUssdEnabled(int i) throws RemoteException;

    boolean isSimlockEnabled() throws RemoteException;

    void setSimlockAccumulatedTime(long j) throws RemoteException;

    int setSimlockActivateTime(long j) throws RemoteException;

    int setSimlockFactoryResetTime(long j) throws RemoteException;

    int setSimlockFeeState(byte b) throws RemoteException;

    int unlockSimlock(byte[] bArr) throws RemoteException;

    int updateKddiSimlockBlob(byte[] bArr) throws RemoteException;

    int updateSimlockBlob(byte[] bArr) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static class Default implements ISubsysRadio {
        @Override // com.oplus.telephony.ISubsysRadio
        public IBinder getMessenger() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int updateSimlockBlob(byte[] data) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int updateKddiSimlockBlob(byte[] data) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int unlockSimlock(byte[] data) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getSimlockOperatorId() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getDeviceLockStatus() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getSimlockFeeState() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int setSimlockFeeState(byte state) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getSimlockDelayLockState() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getSimlockUnlockState(int subId) throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte getSimlockFeature() throws RemoteException {
            return (byte) 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public long getSimlockFactoryResetTime() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int setSimlockFactoryResetTime(long time) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public long getSimlockActivateTime() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int setSimlockActivateTime(long time) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte[] getSimlockVersion() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte[] getSimlockLockmark() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public byte[] getDeviceLockinfo() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockSimState(int slotId) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockLockType() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockComboType() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockMaxRetry() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockCurrentRetry() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSimlockIsRegionVietnam() throws RemoteException {
            return 0;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public void setSimlockAccumulatedTime(long time) throws RemoteException {
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public long getTestModeMask() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public boolean isSimlockEnabled() throws RemoteException {
            return false;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public List<DlCarrierLog> getEchoLocateDlCarrierLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public List<UlCarrierLog> getEchoLocateUlCarrierLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public RrcLog getRrcLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public boolean isImsUssdEnabled(int slotId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public String getCarrierConfigVersion() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public Map<String, String> getCarrierSa5gBandConfig() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public NetworkLog getEchoLocateNetworkLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public SettingsLog getEchoLocateSettingsLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public UiLog getEchoLocateUiLog() throws RemoteException {
            return null;
        }

        @Override // com.oplus.telephony.ISubsysRadio
        public int getSyncNr5gFullVoiceSupport() throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
    public static abstract class Stub extends Binder implements ISubsysRadio {
        static final int TRANSACTION_getCarrierConfigVersion = 32;
        static final int TRANSACTION_getCarrierSa5gBandConfig = 33;
        static final int TRANSACTION_getDeviceLockStatus = 6;
        static final int TRANSACTION_getDeviceLockinfo = 18;
        static final int TRANSACTION_getEchoLocateDlCarrierLog = 28;
        static final int TRANSACTION_getEchoLocateNetworkLog = 34;
        static final int TRANSACTION_getEchoLocateSettingsLog = 35;
        static final int TRANSACTION_getEchoLocateUiLog = 36;
        static final int TRANSACTION_getEchoLocateUlCarrierLog = 29;
        static final int TRANSACTION_getMessenger = 1;
        static final int TRANSACTION_getRrcLog = 30;
        static final int TRANSACTION_getSimlockActivateTime = 14;
        static final int TRANSACTION_getSimlockComboType = 21;
        static final int TRANSACTION_getSimlockCurrentRetry = 23;
        static final int TRANSACTION_getSimlockDelayLockState = 9;
        static final int TRANSACTION_getSimlockFactoryResetTime = 12;
        static final int TRANSACTION_getSimlockFeature = 11;
        static final int TRANSACTION_getSimlockFeeState = 7;
        static final int TRANSACTION_getSimlockIsRegionVietnam = 24;
        static final int TRANSACTION_getSimlockLockType = 20;
        static final int TRANSACTION_getSimlockLockmark = 17;
        static final int TRANSACTION_getSimlockMaxRetry = 22;
        static final int TRANSACTION_getSimlockOperatorId = 5;
        static final int TRANSACTION_getSimlockSimState = 19;
        static final int TRANSACTION_getSimlockUnlockState = 10;
        static final int TRANSACTION_getSimlockVersion = 16;
        static final int TRANSACTION_getSyncNr5gFullVoiceSupport = 37;
        static final int TRANSACTION_getTestModeMask = 26;
        static final int TRANSACTION_isImsUssdEnabled = 31;
        static final int TRANSACTION_isSimlockEnabled = 27;
        static final int TRANSACTION_setSimlockAccumulatedTime = 25;
        static final int TRANSACTION_setSimlockActivateTime = 15;
        static final int TRANSACTION_setSimlockFactoryResetTime = 13;
        static final int TRANSACTION_setSimlockFeeState = 8;
        static final int TRANSACTION_unlockSimlock = 4;
        static final int TRANSACTION_updateKddiSimlockBlob = 3;
        static final int TRANSACTION_updateSimlockBlob = 2;

        public Stub() {
            attachInterface(this, ISubsysRadio.DESCRIPTOR);
        }

        public static ISubsysRadio asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISubsysRadio.DESCRIPTOR);
            if (iin != null && (iin instanceof ISubsysRadio)) {
                return (ISubsysRadio) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(ISubsysRadio.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISubsysRadio.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IBinder _result = getMessenger();
                    reply.writeNoException();
                    reply.writeStrongBinder(_result);
                    return true;
                case 2:
                    byte[] _arg0 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result2 = updateSimlockBlob(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result2);
                    return true;
                case 3:
                    byte[] _arg02 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result3 = updateKddiSimlockBlob(_arg02);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                case 4:
                    byte[] _arg03 = data.createByteArray();
                    data.enforceNoDataAvail();
                    int _result4 = unlockSimlock(_arg03);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 5:
                    byte _result5 = getSimlockOperatorId();
                    reply.writeNoException();
                    reply.writeByte(_result5);
                    return true;
                case 6:
                    byte _result6 = getDeviceLockStatus();
                    reply.writeNoException();
                    reply.writeByte(_result6);
                    return true;
                case 7:
                    byte _result7 = getSimlockFeeState();
                    reply.writeNoException();
                    reply.writeByte(_result7);
                    return true;
                case 8:
                    byte _arg04 = data.readByte();
                    data.enforceNoDataAvail();
                    int _result8 = setSimlockFeeState(_arg04);
                    reply.writeNoException();
                    reply.writeInt(_result8);
                    return true;
                case 9:
                    byte _result9 = getSimlockDelayLockState();
                    reply.writeNoException();
                    reply.writeByte(_result9);
                    return true;
                case 10:
                    int _arg05 = data.readInt();
                    data.enforceNoDataAvail();
                    byte _result10 = getSimlockUnlockState(_arg05);
                    reply.writeNoException();
                    reply.writeByte(_result10);
                    return true;
                case 11:
                    byte _result11 = getSimlockFeature();
                    reply.writeNoException();
                    reply.writeByte(_result11);
                    return true;
                case 12:
                    long _result12 = getSimlockFactoryResetTime();
                    reply.writeNoException();
                    reply.writeLong(_result12);
                    return true;
                case 13:
                    long _arg06 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result13 = setSimlockFactoryResetTime(_arg06);
                    reply.writeNoException();
                    reply.writeInt(_result13);
                    return true;
                case 14:
                    long _result14 = getSimlockActivateTime();
                    reply.writeNoException();
                    reply.writeLong(_result14);
                    return true;
                case 15:
                    long _arg07 = data.readLong();
                    data.enforceNoDataAvail();
                    int _result15 = setSimlockActivateTime(_arg07);
                    reply.writeNoException();
                    reply.writeInt(_result15);
                    return true;
                case 16:
                    byte[] _result16 = getSimlockVersion();
                    reply.writeNoException();
                    reply.writeByteArray(_result16);
                    return true;
                case 17:
                    byte[] _result17 = getSimlockLockmark();
                    reply.writeNoException();
                    reply.writeByteArray(_result17);
                    return true;
                case 18:
                    byte[] _result18 = getDeviceLockinfo();
                    reply.writeNoException();
                    reply.writeByteArray(_result18);
                    return true;
                case 19:
                    int _arg08 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result19 = getSimlockSimState(_arg08);
                    reply.writeNoException();
                    reply.writeInt(_result19);
                    return true;
                case 20:
                    int _result20 = getSimlockLockType();
                    reply.writeNoException();
                    reply.writeInt(_result20);
                    return true;
                case 21:
                    int _result21 = getSimlockComboType();
                    reply.writeNoException();
                    reply.writeInt(_result21);
                    return true;
                case 22:
                    int _result22 = getSimlockMaxRetry();
                    reply.writeNoException();
                    reply.writeInt(_result22);
                    return true;
                case 23:
                    int _result23 = getSimlockCurrentRetry();
                    reply.writeNoException();
                    reply.writeInt(_result23);
                    return true;
                case 24:
                    int _result24 = getSimlockIsRegionVietnam();
                    reply.writeNoException();
                    reply.writeInt(_result24);
                    return true;
                case 25:
                    long _arg09 = data.readLong();
                    data.enforceNoDataAvail();
                    setSimlockAccumulatedTime(_arg09);
                    reply.writeNoException();
                    return true;
                case 26:
                    long _result25 = getTestModeMask();
                    reply.writeNoException();
                    reply.writeLong(_result25);
                    return true;
                case 27:
                    boolean _result26 = isSimlockEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result26);
                    return true;
                case 28:
                    List<DlCarrierLog> _result27 = getEchoLocateDlCarrierLog();
                    reply.writeNoException();
                    reply.writeTypedList(_result27, 1);
                    return true;
                case 29:
                    List<UlCarrierLog> _result28 = getEchoLocateUlCarrierLog();
                    reply.writeNoException();
                    reply.writeTypedList(_result28, 1);
                    return true;
                case 30:
                    RrcLog _result29 = getRrcLog();
                    reply.writeNoException();
                    reply.writeTypedObject(_result29, 1);
                    return true;
                case 31:
                    int _arg010 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result30 = isImsUssdEnabled(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result30);
                    return true;
                case 32:
                    String _result31 = getCarrierConfigVersion();
                    reply.writeNoException();
                    reply.writeString(_result31);
                    return true;
                case 33:
                    Map<String, String> _result32 = getCarrierSa5gBandConfig();
                    reply.writeNoException();
                    if (_result32 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result32.size());
                        _result32.forEach(new BiConsumer() { // from class: com.oplus.telephony.ISubsysRadio$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                ISubsysRadio.Stub.lambda$onTransact$0(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 34:
                    NetworkLog _result33 = getEchoLocateNetworkLog();
                    reply.writeNoException();
                    reply.writeTypedObject(_result33, 1);
                    return true;
                case 35:
                    SettingsLog _result34 = getEchoLocateSettingsLog();
                    reply.writeNoException();
                    reply.writeTypedObject(_result34, 1);
                    return true;
                case 36:
                    UiLog _result35 = getEchoLocateUiLog();
                    reply.writeNoException();
                    reply.writeTypedObject(_result35, 1);
                    return true;
                case 37:
                    int _result36 = getSyncNr5gFullVoiceSupport();
                    reply.writeNoException();
                    reply.writeInt(_result36);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static /* synthetic */ void lambda$onTransact$0(Parcel reply, String k, String v) {
            reply.writeString(k);
            reply.writeString(v);
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_47_039.dex */
        private static class Proxy implements ISubsysRadio {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISubsysRadio.DESCRIPTOR;
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public IBinder getMessenger() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    IBinder _result = _reply.readStrongBinder();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int updateSimlockBlob(byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeByteArray(data);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int updateKddiSimlockBlob(byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeByteArray(data);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int unlockSimlock(byte[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeByteArray(data);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getSimlockOperatorId() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getDeviceLockStatus() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getSimlockFeeState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int setSimlockFeeState(byte state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeByte(state);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getSimlockDelayLockState() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getSimlockUnlockState(int subId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeInt(subId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte getSimlockFeature() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    byte _result = _reply.readByte();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public long getSimlockFactoryResetTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int setSimlockFactoryResetTime(long time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeLong(time);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public long getSimlockActivateTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int setSimlockActivateTime(long time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeLong(time);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte[] getSimlockVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte[] getSimlockLockmark() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public byte[] getDeviceLockinfo() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    byte[] _result = _reply.createByteArray();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockSimState(int slotId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeInt(slotId);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockLockType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(20, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockComboType() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(21, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockMaxRetry() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(22, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockCurrentRetry() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(23, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSimlockIsRegionVietnam() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(24, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public void setSimlockAccumulatedTime(long time) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeLong(time);
                    this.mRemote.transact(25, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public long getTestModeMask() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(26, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public boolean isSimlockEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(27, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public List<DlCarrierLog> getEchoLocateDlCarrierLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(28, _data, _reply, 0);
                    _reply.readException();
                    List<DlCarrierLog> _result = _reply.createTypedArrayList(DlCarrierLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public List<UlCarrierLog> getEchoLocateUlCarrierLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(29, _data, _reply, 0);
                    _reply.readException();
                    List<UlCarrierLog> _result = _reply.createTypedArrayList(UlCarrierLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public RrcLog getRrcLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(30, _data, _reply, 0);
                    _reply.readException();
                    RrcLog _result = (RrcLog) _reply.readTypedObject(RrcLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public boolean isImsUssdEnabled(int slotId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    _data.writeInt(slotId);
                    this.mRemote.transact(31, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public String getCarrierConfigVersion() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(32, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public Map<String, String> getCarrierSa5gBandConfig() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(33, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: com.oplus.telephony.ISubsysRadio$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            ISubsysRadio.Stub.Proxy.lambda$getCarrierSa5gBandConfig$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getCarrierSa5gBandConfig$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public NetworkLog getEchoLocateNetworkLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(34, _data, _reply, 0);
                    _reply.readException();
                    NetworkLog _result = (NetworkLog) _reply.readTypedObject(NetworkLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public SettingsLog getEchoLocateSettingsLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(35, _data, _reply, 0);
                    _reply.readException();
                    SettingsLog _result = (SettingsLog) _reply.readTypedObject(SettingsLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public UiLog getEchoLocateUiLog() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(36, _data, _reply, 0);
                    _reply.readException();
                    UiLog _result = (UiLog) _reply.readTypedObject(UiLog.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.telephony.ISubsysRadio
            public int getSyncNr5gFullVoiceSupport() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISubsysRadio.DESCRIPTOR);
                    this.mRemote.transact(37, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }
    }
}
