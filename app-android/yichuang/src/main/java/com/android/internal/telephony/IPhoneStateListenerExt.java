package com.android.internal.telephony;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.RemoteException;
import android.telephony.NetworkRegistrationInfo;
import android.view.Surface;
import com.oplus.virtualcomm.VirtualCommServiceState;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IPhoneStateListenerExt extends IInterface {
    public static final String DESCRIPTOR = "com.android.internal.telephony.IPhoneStateListenerExt";

    void handleSendVosActionInfoResponse(int i, int i2) throws RemoteException;

    void handleSendVosSupportStatusResponse(int i, int i2) throws RemoteException;

    void onDataReport(int i, Bundle bundle) throws RemoteException;

    void onImsRemainTimeReported(String str) throws RemoteException;

    void onNRIconTypeChanged(int i, int i2) throws RemoteException;

    void onNetworkRejectCause(int i, int[] iArr) throws RemoteException;

    void onPlmnCarrierConfigChanged(int i, PersistableBundle persistableBundle) throws RemoteException;

    void onPollCsPsInService(int i, int i2) throws RemoteException;

    void onPollCsPsStateChange(NetworkRegistrationInfo networkRegistrationInfo) throws RemoteException;

    void onRadioPowerState(int i) throws RemoteException;

    void onRealtimeOos(int i, boolean z) throws RemoteException;

    void onRecordingSurfaceChanged(int i, Surface surface, int i2, int i3) throws RemoteException;

    void onSimRecovery(int i, int i2) throws RemoteException;

    void onTriggerHookEvent(int i, int i2, String str, int i3, long j) throws RemoteException;

    void onVMAudioFocusChanged(int i) throws RemoteException;

    void onVMEnabledChanged(boolean[] zArr) throws RemoteException;

    void onVMServiceStateChanged(VirtualCommServiceState virtualCommServiceState) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IPhoneStateListenerExt {
        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPlmnCarrierConfigChanged(int slotId, PersistableBundle result) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onNRIconTypeChanged(int slotId, int type) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMEnabledChanged(boolean[] enabled) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMServiceStateChanged(VirtualCommServiceState serviceState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onImsRemainTimeReported(String remainTimeData) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPollCsPsInService(int slotId, int domain) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onSimRecovery(int slotId, int stat) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRealtimeOos(int phoneId, boolean oos) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onVMAudioFocusChanged(int focusDev) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRecordingSurfaceChanged(int phoneId, Surface surface, int width, int height) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void handleSendVosSupportStatusResponse(int phoneId, int result) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void handleSendVosActionInfoResponse(int phoneId, int result) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onNetworkRejectCause(int slotId, int[] data) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onPollCsPsStateChange(NetworkRegistrationInfo nri) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onRadioPowerState(int RadioPowerState) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onTriggerHookEvent(int eventId, int pid, String pkgName, int uid, long elapsedTime) throws RemoteException {
        }

        @Override // com.android.internal.telephony.IPhoneStateListenerExt
        public void onDataReport(int slotId, Bundle data) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IPhoneStateListenerExt {
        static final int TRANSACTION_handleSendVosActionInfoResponse = 12;
        static final int TRANSACTION_handleSendVosSupportStatusResponse = 11;
        static final int TRANSACTION_onDataReport = 17;
        static final int TRANSACTION_onImsRemainTimeReported = 5;
        static final int TRANSACTION_onNRIconTypeChanged = 2;
        static final int TRANSACTION_onNetworkRejectCause = 13;
        static final int TRANSACTION_onPlmnCarrierConfigChanged = 1;
        static final int TRANSACTION_onPollCsPsInService = 6;
        static final int TRANSACTION_onPollCsPsStateChange = 14;
        static final int TRANSACTION_onRadioPowerState = 15;
        static final int TRANSACTION_onRealtimeOos = 8;
        static final int TRANSACTION_onRecordingSurfaceChanged = 10;
        static final int TRANSACTION_onSimRecovery = 7;
        static final int TRANSACTION_onTriggerHookEvent = 16;
        static final int TRANSACTION_onVMAudioFocusChanged = 9;
        static final int TRANSACTION_onVMEnabledChanged = 3;
        static final int TRANSACTION_onVMServiceStateChanged = 4;

        public Stub() {
            attachInterface(this, IPhoneStateListenerExt.DESCRIPTOR);
        }

        public static IPhoneStateListenerExt asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IPhoneStateListenerExt.DESCRIPTOR);
            if (iin != null && (iin instanceof IPhoneStateListenerExt)) {
                return (IPhoneStateListenerExt) iin;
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
                    return "onPlmnCarrierConfigChanged";
                case 2:
                    return "onNRIconTypeChanged";
                case 3:
                    return "onVMEnabledChanged";
                case 4:
                    return "onVMServiceStateChanged";
                case 5:
                    return "onImsRemainTimeReported";
                case 6:
                    return "onPollCsPsInService";
                case 7:
                    return "onSimRecovery";
                case 8:
                    return "onRealtimeOos";
                case 9:
                    return "onVMAudioFocusChanged";
                case 10:
                    return "onRecordingSurfaceChanged";
                case 11:
                    return "handleSendVosSupportStatusResponse";
                case 12:
                    return "handleSendVosActionInfoResponse";
                case 13:
                    return "onNetworkRejectCause";
                case 14:
                    return "onPollCsPsStateChange";
                case 15:
                    return "onRadioPowerState";
                case 16:
                    return "onTriggerHookEvent";
                case 17:
                    return "onDataReport";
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
                data.enforceInterface(IPhoneStateListenerExt.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IPhoneStateListenerExt.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    PersistableBundle _arg1 = (PersistableBundle) data.readTypedObject(PersistableBundle.CREATOR);
                    data.enforceNoDataAvail();
                    onPlmnCarrierConfigChanged(_arg0, _arg1);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    int _arg12 = data.readInt();
                    data.enforceNoDataAvail();
                    onNRIconTypeChanged(_arg02, _arg12);
                    return true;
                case 3:
                    boolean[] _arg03 = data.createBooleanArray();
                    data.enforceNoDataAvail();
                    onVMEnabledChanged(_arg03);
                    return true;
                case 4:
                    VirtualCommServiceState _arg04 = (VirtualCommServiceState) data.readTypedObject(VirtualCommServiceState.CREATOR);
                    data.enforceNoDataAvail();
                    onVMServiceStateChanged(_arg04);
                    return true;
                case 5:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    onImsRemainTimeReported(_arg05);
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    int _arg13 = data.readInt();
                    data.enforceNoDataAvail();
                    onPollCsPsInService(_arg06, _arg13);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg14 = data.readInt();
                    data.enforceNoDataAvail();
                    onSimRecovery(_arg07, _arg14);
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    boolean _arg15 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onRealtimeOos(_arg08, _arg15);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    data.enforceNoDataAvail();
                    onVMAudioFocusChanged(_arg09);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    Surface _arg16 = (Surface) data.readTypedObject(Surface.CREATOR);
                    int _arg2 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    onRecordingSurfaceChanged(_arg010, _arg16, _arg2, _arg3);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    handleSendVosSupportStatusResponse(_arg011, _arg17);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    int _arg18 = data.readInt();
                    data.enforceNoDataAvail();
                    handleSendVosActionInfoResponse(_arg012, _arg18);
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    int[] _arg19 = data.createIntArray();
                    data.enforceNoDataAvail();
                    onNetworkRejectCause(_arg013, _arg19);
                    return true;
                case 14:
                    NetworkRegistrationInfo _arg014 = (NetworkRegistrationInfo) data.readTypedObject(NetworkRegistrationInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onPollCsPsStateChange(_arg014);
                    return true;
                case 15:
                    int _arg015 = data.readInt();
                    data.enforceNoDataAvail();
                    onRadioPowerState(_arg015);
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    int _arg110 = data.readInt();
                    String _arg22 = data.readString();
                    int _arg32 = data.readInt();
                    long _arg4 = data.readLong();
                    data.enforceNoDataAvail();
                    onTriggerHookEvent(_arg016, _arg110, _arg22, _arg32, _arg4);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    Bundle _arg111 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    onDataReport(_arg017, _arg111);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IPhoneStateListenerExt {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IPhoneStateListenerExt.DESCRIPTOR;
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onPlmnCarrierConfigChanged(int slotId, PersistableBundle result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeTypedObject(result, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onNRIconTypeChanged(int slotId, int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeInt(type);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onVMEnabledChanged(boolean[] enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeBooleanArray(enabled);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onVMServiceStateChanged(VirtualCommServiceState serviceState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeTypedObject(serviceState, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onImsRemainTimeReported(String remainTimeData) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeString(remainTimeData);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onPollCsPsInService(int slotId, int domain) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeInt(domain);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onSimRecovery(int slotId, int stat) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeInt(stat);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onRealtimeOos(int phoneId, boolean oos) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(phoneId);
                    _data.writeBoolean(oos);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onVMAudioFocusChanged(int focusDev) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(focusDev);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onRecordingSurfaceChanged(int phoneId, Surface surface, int width, int height) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(phoneId);
                    _data.writeTypedObject(surface, 0);
                    _data.writeInt(width);
                    _data.writeInt(height);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void handleSendVosSupportStatusResponse(int phoneId, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(phoneId);
                    _data.writeInt(result);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void handleSendVosActionInfoResponse(int phoneId, int result) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(phoneId);
                    _data.writeInt(result);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onNetworkRejectCause(int slotId, int[] data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeIntArray(data);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onPollCsPsStateChange(NetworkRegistrationInfo nri) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeTypedObject(nri, 0);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onRadioPowerState(int RadioPowerState) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(RadioPowerState);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onTriggerHookEvent(int eventId, int pid, String pkgName, int uid, long elapsedTime) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(eventId);
                    _data.writeInt(pid);
                    _data.writeString(pkgName);
                    _data.writeInt(uid);
                    _data.writeLong(elapsedTime);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.android.internal.telephony.IPhoneStateListenerExt
            public void onDataReport(int slotId, Bundle data) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IPhoneStateListenerExt.DESCRIPTOR);
                    _data.writeInt(slotId);
                    _data.writeTypedObject(data, 0);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 16;
        }
    }
}
