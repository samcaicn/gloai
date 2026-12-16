package android.net;

import android.net.INetworkAgentRegistry;
import android.net.connectivity.android.net.QosFilterParcelable;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
public interface INetworkAgent extends IInterface {
    public static final String DESCRIPTOR = "android.net.INetworkAgent";

    void onAddNattKeepalivePacketFilter(int i, NattKeepalivePacketData nattKeepalivePacketData) throws RemoteException;

    void onAddTcpKeepalivePacketFilter(int i, TcpKeepalivePacketData tcpKeepalivePacketData) throws RemoteException;

    void onBandwidthUpdateRequested() throws RemoteException;

    void onDisconnected() throws RemoteException;

    void onDscpPolicyStatusUpdated(int i, int i2) throws RemoteException;

    void onNetworkCreated() throws RemoteException;

    void onNetworkDestroyed() throws RemoteException;

    void onPreventAutomaticReconnect() throws RemoteException;

    void onQosCallbackUnregistered(int i) throws RemoteException;

    void onQosFilterCallbackRegistered(int i, QosFilterParcelable qosFilterParcelable) throws RemoteException;

    void onRegistered(INetworkAgentRegistry iNetworkAgentRegistry) throws RemoteException;

    void onRemoveKeepalivePacketFilter(int i) throws RemoteException;

    void onSaveAcceptUnvalidated(boolean z) throws RemoteException;

    void onSignalStrengthThresholdsUpdated(int[] iArr) throws RemoteException;

    void onStartNattSocketKeepalive(int i, int i2, NattKeepalivePacketData nattKeepalivePacketData) throws RemoteException;

    void onStartTcpSocketKeepalive(int i, int i2, TcpKeepalivePacketData tcpKeepalivePacketData) throws RemoteException;

    void onStopSocketKeepalive(int i) throws RemoteException;

    void onValidationStatusChanged(int i, String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static class Default implements INetworkAgent {
        @Override // android.net.INetworkAgent
        public void onRegistered(INetworkAgentRegistry registry) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onDisconnected() throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onBandwidthUpdateRequested() throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onValidationStatusChanged(int validationStatus, String captivePortalUrl) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onSaveAcceptUnvalidated(boolean acceptUnvalidated) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onStartNattSocketKeepalive(int slot, int intervalDurationMs, NattKeepalivePacketData packetData) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onStartTcpSocketKeepalive(int slot, int intervalDurationMs, TcpKeepalivePacketData packetData) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onStopSocketKeepalive(int slot) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onSignalStrengthThresholdsUpdated(int[] thresholds) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onPreventAutomaticReconnect() throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onAddNattKeepalivePacketFilter(int slot, NattKeepalivePacketData packetData) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onAddTcpKeepalivePacketFilter(int slot, TcpKeepalivePacketData packetData) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onRemoveKeepalivePacketFilter(int slot) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onQosFilterCallbackRegistered(int qosCallbackId, QosFilterParcelable filterParcel) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onQosCallbackUnregistered(int qosCallbackId) throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onNetworkCreated() throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onNetworkDestroyed() throws RemoteException {
        }

        @Override // android.net.INetworkAgent
        public void onDscpPolicyStatusUpdated(int policyId, int status) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
    public static abstract class Stub extends Binder implements INetworkAgent {
        static final int TRANSACTION_onAddNattKeepalivePacketFilter = 11;
        static final int TRANSACTION_onAddTcpKeepalivePacketFilter = 12;
        static final int TRANSACTION_onBandwidthUpdateRequested = 3;
        static final int TRANSACTION_onDisconnected = 2;
        static final int TRANSACTION_onDscpPolicyStatusUpdated = 18;
        static final int TRANSACTION_onNetworkCreated = 16;
        static final int TRANSACTION_onNetworkDestroyed = 17;
        static final int TRANSACTION_onPreventAutomaticReconnect = 10;
        static final int TRANSACTION_onQosCallbackUnregistered = 15;
        static final int TRANSACTION_onQosFilterCallbackRegistered = 14;
        static final int TRANSACTION_onRegistered = 1;
        static final int TRANSACTION_onRemoveKeepalivePacketFilter = 13;
        static final int TRANSACTION_onSaveAcceptUnvalidated = 5;
        static final int TRANSACTION_onSignalStrengthThresholdsUpdated = 9;
        static final int TRANSACTION_onStartNattSocketKeepalive = 6;
        static final int TRANSACTION_onStartTcpSocketKeepalive = 7;
        static final int TRANSACTION_onStopSocketKeepalive = 8;
        static final int TRANSACTION_onValidationStatusChanged = 4;

        public Stub() {
            attachInterface(this, INetworkAgent.DESCRIPTOR);
        }

        public static INetworkAgent asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkAgent.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkAgent)) {
                return (INetworkAgent) iin;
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
                    return "onRegistered";
                case 2:
                    return "onDisconnected";
                case 3:
                    return "onBandwidthUpdateRequested";
                case 4:
                    return "onValidationStatusChanged";
                case 5:
                    return "onSaveAcceptUnvalidated";
                case 6:
                    return "onStartNattSocketKeepalive";
                case 7:
                    return "onStartTcpSocketKeepalive";
                case 8:
                    return "onStopSocketKeepalive";
                case 9:
                    return "onSignalStrengthThresholdsUpdated";
                case 10:
                    return "onPreventAutomaticReconnect";
                case 11:
                    return "onAddNattKeepalivePacketFilter";
                case 12:
                    return "onAddTcpKeepalivePacketFilter";
                case 13:
                    return "onRemoveKeepalivePacketFilter";
                case 14:
                    return "onQosFilterCallbackRegistered";
                case 15:
                    return "onQosCallbackUnregistered";
                case 16:
                    return "onNetworkCreated";
                case 17:
                    return "onNetworkDestroyed";
                case 18:
                    return "onDscpPolicyStatusUpdated";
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
                data.enforceInterface(INetworkAgent.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkAgent.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    INetworkAgentRegistry _arg0 = INetworkAgentRegistry.Stub.asInterface(data.readStrongBinder());
                    onRegistered(_arg0);
                    return true;
                case 2:
                    onDisconnected();
                    return true;
                case 3:
                    onBandwidthUpdateRequested();
                    return true;
                case 4:
                    int _arg02 = data.readInt();
                    String _arg1 = data.readString();
                    onValidationStatusChanged(_arg02, _arg1);
                    return true;
                case 5:
                    boolean _arg03 = data.readBoolean();
                    onSaveAcceptUnvalidated(_arg03);
                    return true;
                case 6:
                    int _arg04 = data.readInt();
                    int _arg12 = data.readInt();
                    NattKeepalivePacketData _arg2 = (NattKeepalivePacketData) data.readTypedObject(NattKeepalivePacketData.CREATOR);
                    onStartNattSocketKeepalive(_arg04, _arg12, _arg2);
                    return true;
                case 7:
                    int _arg05 = data.readInt();
                    int _arg13 = data.readInt();
                    TcpKeepalivePacketData _arg22 = (TcpKeepalivePacketData) data.readTypedObject(TcpKeepalivePacketData.CREATOR);
                    onStartTcpSocketKeepalive(_arg05, _arg13, _arg22);
                    return true;
                case 8:
                    int _arg06 = data.readInt();
                    onStopSocketKeepalive(_arg06);
                    return true;
                case 9:
                    int[] _arg07 = data.createIntArray();
                    onSignalStrengthThresholdsUpdated(_arg07);
                    return true;
                case 10:
                    onPreventAutomaticReconnect();
                    return true;
                case 11:
                    int _arg08 = data.readInt();
                    NattKeepalivePacketData _arg14 = (NattKeepalivePacketData) data.readTypedObject(NattKeepalivePacketData.CREATOR);
                    onAddNattKeepalivePacketFilter(_arg08, _arg14);
                    return true;
                case 12:
                    int _arg09 = data.readInt();
                    TcpKeepalivePacketData _arg15 = (TcpKeepalivePacketData) data.readTypedObject(TcpKeepalivePacketData.CREATOR);
                    onAddTcpKeepalivePacketFilter(_arg09, _arg15);
                    return true;
                case 13:
                    int _arg010 = data.readInt();
                    onRemoveKeepalivePacketFilter(_arg010);
                    return true;
                case 14:
                    int _arg011 = data.readInt();
                    QosFilterParcelable _arg16 = (QosFilterParcelable) data.readTypedObject(QosFilterParcelable.CREATOR);
                    onQosFilterCallbackRegistered(_arg011, _arg16);
                    return true;
                case 15:
                    int _arg012 = data.readInt();
                    onQosCallbackUnregistered(_arg012);
                    return true;
                case 16:
                    onNetworkCreated();
                    return true;
                case 17:
                    onNetworkDestroyed();
                    return true;
                case 18:
                    int _arg013 = data.readInt();
                    int _arg17 = data.readInt();
                    onDscpPolicyStatusUpdated(_arg013, _arg17);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_20_039.dex */
        public static class Proxy implements INetworkAgent {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkAgent.DESCRIPTOR;
            }

            @Override // android.net.INetworkAgent
            public void onRegistered(INetworkAgentRegistry registry) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeStrongInterface(registry);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onDisconnected() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onBandwidthUpdateRequested() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onValidationStatusChanged(int validationStatus, String captivePortalUrl) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(validationStatus);
                    _data.writeString(captivePortalUrl);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onSaveAcceptUnvalidated(boolean acceptUnvalidated) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeBoolean(acceptUnvalidated);
                    this.mRemote.transact(5, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onStartNattSocketKeepalive(int slot, int intervalDurationMs, NattKeepalivePacketData packetData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    _data.writeInt(intervalDurationMs);
                    _data.writeTypedObject(packetData, 0);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onStartTcpSocketKeepalive(int slot, int intervalDurationMs, TcpKeepalivePacketData packetData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    _data.writeInt(intervalDurationMs);
                    _data.writeTypedObject(packetData, 0);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onStopSocketKeepalive(int slot) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onSignalStrengthThresholdsUpdated(int[] thresholds) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeIntArray(thresholds);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onPreventAutomaticReconnect() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    this.mRemote.transact(10, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onAddNattKeepalivePacketFilter(int slot, NattKeepalivePacketData packetData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    _data.writeTypedObject(packetData, 0);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onAddTcpKeepalivePacketFilter(int slot, TcpKeepalivePacketData packetData) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    _data.writeTypedObject(packetData, 0);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onRemoveKeepalivePacketFilter(int slot) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(slot);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onQosFilterCallbackRegistered(int qosCallbackId, QosFilterParcelable filterParcel) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(qosCallbackId);
                    _data.writeTypedObject(filterParcel, 0);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onQosCallbackUnregistered(int qosCallbackId) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(qosCallbackId);
                    this.mRemote.transact(15, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onNetworkCreated() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    this.mRemote.transact(16, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onNetworkDestroyed() throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    this.mRemote.transact(17, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.net.INetworkAgent
            public void onDscpPolicyStatusUpdated(int policyId, int status) throws RemoteException {
                Parcel _data = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkAgent.DESCRIPTOR);
                    _data.writeInt(policyId);
                    _data.writeInt(status);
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
}
