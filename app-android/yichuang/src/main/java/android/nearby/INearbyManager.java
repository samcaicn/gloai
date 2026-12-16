package android.nearby;

import android.nearby.IBroadcastListener;
import android.nearby.IScanListener;
import android.nearby.aidl.IOffloadCallback;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
public interface INearbyManager extends IInterface {
    public static final String DESCRIPTOR = "android.nearby.INearbyManager";

    boolean getPoweredOffModeEnabled() throws RemoteException;

    void queryOffloadCapability(IOffloadCallback iOffloadCallback) throws RemoteException;

    int registerScanListener(ScanRequest scanRequest, IScanListener iScanListener, String str, String str2) throws RemoteException;

    void setPoweredOffFindingEphemeralIds(List<PoweredOffFindingEphemeralId> list) throws RemoteException;

    void setPoweredOffModeEnabled(boolean z) throws RemoteException;

    void startBroadcast(BroadcastRequestParcelable broadcastRequestParcelable, IBroadcastListener iBroadcastListener, String str, String str2) throws RemoteException;

    void stopBroadcast(IBroadcastListener iBroadcastListener, String str, String str2) throws RemoteException;

    void unregisterScanListener(IScanListener iScanListener, String str, String str2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static class Default implements INearbyManager {
        @Override // android.nearby.INearbyManager
        public int registerScanListener(ScanRequest scanRequest, IScanListener listener, String packageName, String attributionTag) throws RemoteException {
            return 0;
        }

        @Override // android.nearby.INearbyManager
        public void unregisterScanListener(IScanListener listener, String packageName, String attributionTag) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public void startBroadcast(BroadcastRequestParcelable broadcastRequest, IBroadcastListener callback, String packageName, String attributionTag) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public void stopBroadcast(IBroadcastListener callback, String packageName, String attributionTag) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public void queryOffloadCapability(IOffloadCallback callback) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public void setPoweredOffFindingEphemeralIds(List<PoweredOffFindingEphemeralId> eids) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public void setPoweredOffModeEnabled(boolean enabled) throws RemoteException {
        }

        @Override // android.nearby.INearbyManager
        public boolean getPoweredOffModeEnabled() throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
    public static abstract class Stub extends Binder implements INearbyManager {
        static final int TRANSACTION_getPoweredOffModeEnabled = 8;
        static final int TRANSACTION_queryOffloadCapability = 5;
        static final int TRANSACTION_registerScanListener = 1;
        static final int TRANSACTION_setPoweredOffFindingEphemeralIds = 6;
        static final int TRANSACTION_setPoweredOffModeEnabled = 7;
        static final int TRANSACTION_startBroadcast = 3;
        static final int TRANSACTION_stopBroadcast = 4;
        static final int TRANSACTION_unregisterScanListener = 2;

        public Stub() {
            attachInterface(this, INearbyManager.DESCRIPTOR);
        }

        public static INearbyManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INearbyManager.DESCRIPTOR);
            if (iin != null && (iin instanceof INearbyManager)) {
                return (INearbyManager) iin;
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
                    return "registerScanListener";
                case 2:
                    return "unregisterScanListener";
                case 3:
                    return "startBroadcast";
                case 4:
                    return "stopBroadcast";
                case 5:
                    return "queryOffloadCapability";
                case 6:
                    return "setPoweredOffFindingEphemeralIds";
                case 7:
                    return "setPoweredOffModeEnabled";
                case 8:
                    return "getPoweredOffModeEnabled";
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
                data.enforceInterface(INearbyManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INearbyManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    ScanRequest _arg0 = (ScanRequest) data.readTypedObject(ScanRequest.CREATOR);
                    IScanListener _arg1 = IScanListener.Stub.asInterface(data.readStrongBinder());
                    String _arg2 = data.readString();
                    String _arg3 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = registerScanListener(_arg0, _arg1, _arg2, _arg3);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    IScanListener _arg02 = IScanListener.Stub.asInterface(data.readStrongBinder());
                    String _arg12 = data.readString();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    unregisterScanListener(_arg02, _arg12, _arg22);
                    reply.writeNoException();
                    return true;
                case 3:
                    BroadcastRequestParcelable _arg03 = (BroadcastRequestParcelable) data.readTypedObject(BroadcastRequestParcelable.CREATOR);
                    IBroadcastListener _arg13 = IBroadcastListener.Stub.asInterface(data.readStrongBinder());
                    String _arg23 = data.readString();
                    String _arg32 = data.readString();
                    data.enforceNoDataAvail();
                    startBroadcast(_arg03, _arg13, _arg23, _arg32);
                    reply.writeNoException();
                    return true;
                case 4:
                    IBroadcastListener _arg04 = IBroadcastListener.Stub.asInterface(data.readStrongBinder());
                    String _arg14 = data.readString();
                    String _arg24 = data.readString();
                    data.enforceNoDataAvail();
                    stopBroadcast(_arg04, _arg14, _arg24);
                    reply.writeNoException();
                    return true;
                case 5:
                    IOffloadCallback _arg05 = IOffloadCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    queryOffloadCapability(_arg05);
                    reply.writeNoException();
                    return true;
                case 6:
                    List<PoweredOffFindingEphemeralId> _arg06 = data.createTypedArrayList(PoweredOffFindingEphemeralId.CREATOR);
                    data.enforceNoDataAvail();
                    setPoweredOffFindingEphemeralIds(_arg06);
                    reply.writeNoException();
                    return true;
                case 7:
                    boolean _arg07 = data.readBoolean();
                    data.enforceNoDataAvail();
                    setPoweredOffModeEnabled(_arg07);
                    reply.writeNoException();
                    return true;
                case 8:
                    boolean _result2 = getPoweredOffModeEnabled();
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
        private static class Proxy implements INearbyManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INearbyManager.DESCRIPTOR;
            }

            @Override // android.nearby.INearbyManager
            public int registerScanListener(ScanRequest scanRequest, IScanListener listener, String packageName, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeTypedObject(scanRequest, 0);
                    _data.writeStrongInterface(listener);
                    _data.writeString(packageName);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void unregisterScanListener(IScanListener listener, String packageName, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeString(packageName);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void startBroadcast(BroadcastRequestParcelable broadcastRequest, IBroadcastListener callback, String packageName, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeTypedObject(broadcastRequest, 0);
                    _data.writeStrongInterface(callback);
                    _data.writeString(packageName);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void stopBroadcast(IBroadcastListener callback, String packageName, String attributionTag) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    _data.writeString(packageName);
                    _data.writeString(attributionTag);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void queryOffloadCapability(IOffloadCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void setPoweredOffFindingEphemeralIds(List<PoweredOffFindingEphemeralId> eids) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _Parcel.writeTypedList(_data, eids, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public void setPoweredOffModeEnabled(boolean enabled) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    _data.writeBoolean(enabled);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.nearby.INearbyManager
            public boolean getPoweredOffModeEnabled() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INearbyManager.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 7;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_44_039.dex */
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
