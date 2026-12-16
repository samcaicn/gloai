package android.net;

import android.net.connectivity.android.net.LocalNetworkConfig;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.telephony.data.EpsBearerQosSessionAttributes;
import android.telephony.data.NrQosSessionAttributes;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface INetworkAgentRegistry extends IInterface {
    public static final String DESCRIPTOR = "android.net.INetworkAgentRegistry";

    void sendAddDscpPolicy(DscpPolicy dscpPolicy) throws RemoteException;

    void sendEpsQosSessionAvailable(int i, QosSession qosSession, EpsBearerQosSessionAttributes epsBearerQosSessionAttributes) throws RemoteException;

    void sendExplicitlySelected(boolean z, boolean z2) throws RemoteException;

    void sendLingerDuration(int i) throws RemoteException;

    void sendLinkProperties(LinkProperties linkProperties) throws RemoteException;

    void sendLocalNetworkConfig(LocalNetworkConfig localNetworkConfig) throws RemoteException;

    void sendNetworkCapabilities(NetworkCapabilities networkCapabilities) throws RemoteException;

    void sendNetworkInfo(NetworkInfo networkInfo) throws RemoteException;

    void sendNrQosSessionAvailable(int i, QosSession qosSession, NrQosSessionAttributes nrQosSessionAttributes) throws RemoteException;

    void sendQosCallbackError(int i, int i2) throws RemoteException;

    void sendQosSessionLost(int i, QosSession qosSession) throws RemoteException;

    void sendRemoveAllDscpPolicies() throws RemoteException;

    void sendRemoveDscpPolicy(int i) throws RemoteException;

    void sendScore(NetworkScore networkScore) throws RemoteException;

    void sendSocketKeepaliveEvent(int i, int i2) throws RemoteException;

    void sendTeardownDelayMs(int i) throws RemoteException;

    void sendUnderlyingNetworks(List<Network> list) throws RemoteException;

    void sendUnregisterAfterReplacement(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements INetworkAgentRegistry {
        @Override // android.net.INetworkAgentRegistry
        public void sendNetworkCapabilities(NetworkCapabilities nc) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendLinkProperties(LinkProperties lp) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendNetworkInfo(NetworkInfo info) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendLocalNetworkConfig(LocalNetworkConfig config) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendScore(NetworkScore score) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendExplicitlySelected(boolean explicitlySelected, boolean acceptPartial) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendSocketKeepaliveEvent(int slot, int reason) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendUnderlyingNetworks(List<Network> networks) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendEpsQosSessionAvailable(int callbackId, QosSession session, EpsBearerQosSessionAttributes attributes) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendNrQosSessionAvailable(int callbackId, QosSession session, NrQosSessionAttributes attributes) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendQosSessionLost(int qosCallbackId, QosSession session) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendQosCallbackError(int qosCallbackId, int exceptionType) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendTeardownDelayMs(int teardownDelayMs) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendLingerDuration(int durationMs) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendAddDscpPolicy(DscpPolicy policy) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendRemoveDscpPolicy(int policyId) throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendRemoveAllDscpPolicies() throws RemoteException {
        }

        @Override // android.net.INetworkAgentRegistry
        public void sendUnregisterAfterReplacement(int timeoutMillis) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements INetworkAgentRegistry {
        static final int TRANSACTION_sendAddDscpPolicy = 15;
        static final int TRANSACTION_sendEpsQosSessionAvailable = 9;
        static final int TRANSACTION_sendExplicitlySelected = 6;
        static final int TRANSACTION_sendLingerDuration = 14;
        static final int TRANSACTION_sendLinkProperties = 2;
        static final int TRANSACTION_sendLocalNetworkConfig = 4;
        static final int TRANSACTION_sendNetworkCapabilities = 1;
        static final int TRANSACTION_sendNetworkInfo = 3;
        static final int TRANSACTION_sendNrQosSessionAvailable = 10;
        static final int TRANSACTION_sendQosCallbackError = 12;
        static final int TRANSACTION_sendQosSessionLost = 11;
        static final int TRANSACTION_sendRemoveAllDscpPolicies = 17;
        static final int TRANSACTION_sendRemoveDscpPolicy = 16;
        static final int TRANSACTION_sendScore = 5;
        static final int TRANSACTION_sendSocketKeepaliveEvent = 7;
        static final int TRANSACTION_sendTeardownDelayMs = 13;
        static final int TRANSACTION_sendUnderlyingNetworks = 8;
        static final int TRANSACTION_sendUnregisterAfterReplacement = 18;

        public Stub() {
            attachInterface(this, INetworkAgentRegistry.DESCRIPTOR);
        }

        public static INetworkAgentRegistry asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkAgentRegistry.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkAgentRegistry)) {
                return (INetworkAgentRegistry) iin;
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
                    return "sendNetworkCapabilities";
                case 2:
                    return "sendLinkProperties";
                case 3:
                    return "sendNetworkInfo";
                case 4:
                    return "sendLocalNetworkConfig";
                case 5:
                    return "sendScore";
                case 6:
                    return "sendExplicitlySelected";
                case 7:
                    return "sendSocketKeepaliveEvent";
                case 8:
                    return "sendUnderlyingNetworks";
                case 9:
                    return "sendEpsQosSessionAvailable";
                case 10:
                    return "sendNrQosSessionAvailable";
                case 11:
                    return "sendQosSessionLost";
                case 12:
                    return "sendQosCallbackError";
                case 13:
                    return "sendTeardownDelayMs";
                case 14:
                    return "sendLingerDuration";
                case 15:
                    return "sendAddDscpPolicy";
                case 16:
                    return "sendRemoveDscpPolicy";
                case 17:
                    return "sendRemoveAllDscpPolicies";
                case 18:
                    return "sendUnregisterAfterReplacement";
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
                data.enforceInterface(INetworkAgentRegistry.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkAgentRegistry.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    NetworkCapabilities _arg0 = (NetworkCapabilities) data.readTypedObject(NetworkCapabilities.CREATOR);
                    sendNetworkCapabilities(_arg0);
                    return true;
                case 2:
                    LinkProperties _arg02 = (LinkProperties) data.readTypedObject(LinkProperties.CREATOR);
                    sendLinkProperties(_arg02);
                    return true;
                case 3:
                    NetworkInfo _arg03 = (NetworkInfo) data.readTypedObject(NetworkInfo.CREATOR);
                    sendNetworkInfo(_arg03);
                    return true;
                case 4:
                    LocalNetworkConfig _arg04 = (LocalNetworkConfig) data.readTypedObject(LocalNetworkConfig.CREATOR);
                    sendLocalNetworkConfig(_arg04);
                    return true;
                case 5:
                    NetworkScore _arg05 = (NetworkScore) data.readTypedObject(NetworkScore.CREATOR);
                    sendScore(_arg05);
                    return true;
                case 6:
                    boolean _arg06 = data.readBoolean();
                    boolean _arg1 = data.readBoolean();
                    sendExplicitlySelected(_arg06, _arg1);
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    int _arg12 = data.readInt();
                    sendSocketKeepaliveEvent(_arg07, _arg12);
                    return true;
                case 8:
                    List<Network> _arg08 = data.createTypedArrayList(Network.CREATOR);
                    sendUnderlyingNetworks(_arg08);
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    QosSession _arg13 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    EpsBearerQosSessionAttributes _arg2 = (EpsBearerQosSessionAttributes) data.readTypedObject(EpsBearerQosSessionAttributes.CREATOR);
                    sendEpsQosSessionAvailable(_arg09, _arg13, _arg2);
                    return true;
                case 10:
                    int _arg010 = data.readInt();
                    QosSession _arg14 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    NrQosSessionAttributes _arg22 = (NrQosSessionAttributes) data.readTypedObject(NrQosSessionAttributes.CREATOR);
                    sendNrQosSessionAvailable(_arg010, _arg14, _arg22);
                    return true;
                case 11:
                    int _arg011 = data.readInt();
                    QosSession _arg15 = (QosSession) data.readTypedObject(QosSession.CREATOR);
                    sendQosSessionLost(_arg011, _arg15);
                    return true;
                case 12:
                    int _arg012 = data.readInt();
                    int _arg16 = data.readInt();
                    sendQosCallbackError(_arg012, _arg16);
                    return true;
                case 13:
                    int _arg013 = data.readInt();
                    sendTeardownDelayMs(_arg013);
                    return true;
                case 14:
                    int _arg014 = data.readInt();
                    sendLingerDuration(_arg014);
                    return true;
                case 15:
                    DscpPolicy _arg015 = (DscpPolicy) data.readTypedObject(DscpPolicy.CREATOR);
                    sendAddDscpPolicy(_arg015);
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    sendRemoveDscpPolicy(_arg016);
                    return true;
                case 17:
                    sendRemoveAllDscpPolicies();
                    return true;
                case 18:
                    int _arg017 = data.readInt();
                    sendUnregisterAfterReplacement(_arg017);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        private static class Proxy implements INetworkAgentRegistry {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkAgentRegistry.DESCRIPTOR;
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendNetworkCapabilities(NetworkCapabilities nc) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(nc, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendLinkProperties(LinkProperties lp) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(lp, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendNetworkInfo(NetworkInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendLocalNetworkConfig(LocalNetworkConfig config) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(config, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendScore(NetworkScore score) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(score, 0);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendExplicitlySelected(boolean explicitlySelected, boolean acceptPartial) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeBoolean(explicitlySelected);
                    _data.writeBoolean(acceptPartial);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendSocketKeepaliveEvent(int slot, int reason) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(slot);
                    _data.writeInt(reason);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendUnderlyingNetworks(List<Network> networks) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _Parcel.writeTypedList(_data, networks, 0);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendEpsQosSessionAvailable(int callbackId, QosSession session, EpsBearerQosSessionAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(callbackId);
                    _data.writeTypedObject(session, 0);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendNrQosSessionAvailable(int callbackId, QosSession session, NrQosSessionAttributes attributes) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(callbackId);
                    _data.writeTypedObject(session, 0);
                    _data.writeTypedObject(attributes, 0);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendQosSessionLost(int qosCallbackId, QosSession session) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(qosCallbackId);
                    _data.writeTypedObject(session, 0);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendQosCallbackError(int qosCallbackId, int exceptionType) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(qosCallbackId);
                    _data.writeInt(exceptionType);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendTeardownDelayMs(int teardownDelayMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(teardownDelayMs);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendLingerDuration(int durationMs) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(durationMs);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendAddDscpPolicy(DscpPolicy policy) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeTypedObject(policy, 0);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendRemoveDscpPolicy(int policyId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(policyId);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendRemoveAllDscpPolicies() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgentRegistry
            public void sendUnregisterAfterReplacement(int timeoutMillis) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgentRegistry.DESCRIPTOR);
                    _data.writeInt(timeoutMillis);
                    this.mRemote.transact(18, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 17;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class _Parcel {
        /* JADX INFO: Access modifiers changed from: private */
        public static <T extends Parcelable> void writeTypedList(Parcel parcel, List<T> value, int parcelableFlags) {
            if (value == null) {
                parcel.writeInt(-1);
                return;
            }
            int N = value.size();
            parcel.writeInt(N);
            for (int i = 0; i < N; i++) {
                parcel.writeTypedObject(value.get(i), parcelableFlags);
            }
        }
    }
}
