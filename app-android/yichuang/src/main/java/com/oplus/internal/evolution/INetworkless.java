package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.android.internal.telephony.IIntegerConsumer;
import com.oplus.evolution.NetworklessDevice;
import com.oplus.internal.evolution.INetworklessCallback;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface INetworkless extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.INetworkless";

    int getCallState(String str) throws RemoteException;

    boolean getCommunictionForSub(String str, int i) throws RemoteException;

    List<NetworklessDevice> getCurrentScanDevice(String str) throws RemoteException;

    String getMsisdnHash(String str, int i, int i2, int i3) throws RemoteException;

    String getNickName(String str) throws RemoteException;

    int getOperatingMode(String str) throws RemoteException;

    boolean isNetworklessEnable(String str) throws RemoteException;

    void placeNetworklessCall(String str, String str2, String str3, String str4, String str5, IIntegerConsumer iIntegerConsumer) throws RemoteException;

    boolean registerNetworklessCallback(String str, int[] iArr, INetworklessCallback iNetworklessCallback) throws RemoteException;

    boolean setCommunictionForSub(String str, int i, boolean z) throws RemoteException;

    boolean setNetworklessEnable(String str, boolean z) throws RemoteException;

    boolean setNickName(String str, String str2) throws RemoteException;

    boolean setOperatingMode(String str, int i) throws RemoteException;

    boolean startScanDevices(String str) throws RemoteException;

    boolean stopScanDevices(String str) throws RemoteException;

    boolean unregisterNetworklessCallback(String str, INetworklessCallback iNetworklessCallback) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements INetworkless {
        @Override // com.oplus.internal.evolution.INetworkless
        public boolean registerNetworklessCallback(String pkName, int[] events, INetworklessCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean unregisterNetworklessCallback(String pkName, INetworklessCallback callback) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean setNetworklessEnable(String pkName, boolean enable) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean isNetworklessEnable(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean startScanDevices(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean stopScanDevices(String pkName) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean setCommunictionForSub(String pkName, int subId, boolean state) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean getCommunictionForSub(String pkName, int subId) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean setNickName(String pkName, String name) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public String getNickName(String pkName) throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public boolean setOperatingMode(String pkName, int mode) throws RemoteException {
            return false;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public int getOperatingMode(String pkName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public String getMsisdnHash(String pkName, int slot, int offset, int legnth) throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public int getCallState(String pkName) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public List<NetworklessDevice> getCurrentScanDevice(String pkName) throws RemoteException {
            return null;
        }

        @Override // com.oplus.internal.evolution.INetworkless
        public void placeNetworklessCall(String pkName, String device, String address, String hash, String account, IIntegerConsumer resultCallback) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements INetworkless {
        static final int TRANSACTION_getCallState = 15;
        static final int TRANSACTION_getCommunictionForSub = 9;
        static final int TRANSACTION_getCurrentScanDevice = 16;
        static final int TRANSACTION_getMsisdnHash = 14;
        static final int TRANSACTION_getNickName = 11;
        static final int TRANSACTION_getOperatingMode = 13;
        static final int TRANSACTION_isNetworklessEnable = 5;
        static final int TRANSACTION_placeNetworklessCall = 17;
        static final int TRANSACTION_registerNetworklessCallback = 2;
        static final int TRANSACTION_setCommunictionForSub = 8;
        static final int TRANSACTION_setNetworklessEnable = 4;
        static final int TRANSACTION_setNickName = 10;
        static final int TRANSACTION_setOperatingMode = 12;
        static final int TRANSACTION_startScanDevices = 6;
        static final int TRANSACTION_stopScanDevices = 7;
        static final int TRANSACTION_unregisterNetworklessCallback = 3;

        public Stub() {
            attachInterface(this, INetworkless.DESCRIPTOR);
        }

        public static INetworkless asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkless.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkless)) {
                return (INetworkless) iin;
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
                    return "registerNetworklessCallback";
                case 3:
                    return "unregisterNetworklessCallback";
                case 4:
                    return "setNetworklessEnable";
                case 5:
                    return "isNetworklessEnable";
                case 6:
                    return "startScanDevices";
                case 7:
                    return "stopScanDevices";
                case 8:
                    return "setCommunictionForSub";
                case 9:
                    return "getCommunictionForSub";
                case 10:
                    return "setNickName";
                case 11:
                    return "getNickName";
                case 12:
                    return "setOperatingMode";
                case 13:
                    return "getOperatingMode";
                case 14:
                    return "getMsisdnHash";
                case 15:
                    return "getCallState";
                case 16:
                    return "getCurrentScanDevice";
                case 17:
                    return "placeNetworklessCall";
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
                data.enforceInterface(INetworkless.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkless.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    String _arg0 = data.readString();
                    int[] _arg1 = data.createIntArray();
                    INetworklessCallback _arg2 = INetworklessCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result = registerNetworklessCallback(_arg0, _arg1, _arg2);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 3:
                    String _arg02 = data.readString();
                    INetworklessCallback _arg12 = INetworklessCallback.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result2 = unregisterNetworklessCallback(_arg02, _arg12);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 4:
                    String _arg03 = data.readString();
                    boolean _arg13 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result3 = setNetworklessEnable(_arg03, _arg13);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 5:
                    String _arg04 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result4 = isNetworklessEnable(_arg04);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 6:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result5 = startScanDevices(_arg05);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 7:
                    String _arg06 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result6 = stopScanDevices(_arg06);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 8:
                    String _arg07 = data.readString();
                    int _arg14 = data.readInt();
                    boolean _arg22 = data.readBoolean();
                    data.enforceNoDataAvail();
                    boolean _result7 = setCommunictionForSub(_arg07, _arg14, _arg22);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 9:
                    String _arg08 = data.readString();
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result8 = getCommunictionForSub(_arg08, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 10:
                    String _arg09 = data.readString();
                    String _arg16 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result9 = setNickName(_arg09, _arg16);
                    reply.writeNoException();
                    reply.writeBoolean(_result9);
                    return true;
                case 11:
                    String _arg010 = data.readString();
                    data.enforceNoDataAvail();
                    String _result10 = getNickName(_arg010);
                    reply.writeNoException();
                    reply.writeString(_result10);
                    return true;
                case 12:
                    String _arg011 = data.readString();
                    int _arg17 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result11 = setOperatingMode(_arg011, _arg17);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                case 13:
                    String _arg012 = data.readString();
                    data.enforceNoDataAvail();
                    int _result12 = getOperatingMode(_arg012);
                    reply.writeNoException();
                    reply.writeInt(_result12);
                    return true;
                case 14:
                    String _arg013 = data.readString();
                    int _arg18 = data.readInt();
                    int _arg23 = data.readInt();
                    int _arg3 = data.readInt();
                    data.enforceNoDataAvail();
                    String _result13 = getMsisdnHash(_arg013, _arg18, _arg23, _arg3);
                    reply.writeNoException();
                    reply.writeString(_result13);
                    return true;
                case 15:
                    String _arg014 = data.readString();
                    data.enforceNoDataAvail();
                    int _result14 = getCallState(_arg014);
                    reply.writeNoException();
                    reply.writeInt(_result14);
                    return true;
                case 16:
                    String _arg015 = data.readString();
                    data.enforceNoDataAvail();
                    List<NetworklessDevice> _result15 = getCurrentScanDevice(_arg015);
                    reply.writeNoException();
                    reply.writeTypedList(_result15, 1);
                    return true;
                case 17:
                    String _arg016 = data.readString();
                    String _arg19 = data.readString();
                    String _arg24 = data.readString();
                    String _arg32 = data.readString();
                    String _arg4 = data.readString();
                    IIntegerConsumer _arg5 = IIntegerConsumer.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    placeNetworklessCall(_arg016, _arg19, _arg24, _arg32, _arg4, _arg5);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements INetworkless {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkless.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean registerNetworklessCallback(String pkName, int[] events, INetworklessCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeIntArray(events);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean unregisterNetworklessCallback(String pkName, INetworklessCallback callback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeStrongInterface(callback);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean setNetworklessEnable(String pkName, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean isNetworklessEnable(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean startScanDevices(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean stopScanDevices(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean setCommunictionForSub(String pkName, int subId, boolean state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(subId);
                    _data.writeBoolean(state);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean getCommunictionForSub(String pkName, int subId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(subId);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean setNickName(String pkName, String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeString(name);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public String getNickName(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public boolean setOperatingMode(String pkName, int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(mode);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public int getOperatingMode(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public String getMsisdnHash(String pkName, int slot, int offset, int legnth) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeInt(slot);
                    _data.writeInt(offset);
                    _data.writeInt(legnth);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public int getCallState(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public List<NetworklessDevice> getCurrentScanDevice(String pkName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    List<NetworklessDevice> _result = _reply.createTypedArrayList(NetworklessDevice.CREATOR);
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.INetworkless
            public void placeNetworklessCall(String pkName, String device, String address, String hash, String account, IIntegerConsumer resultCallback) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkless.DESCRIPTOR);
                    _data.writeString(pkName);
                    _data.writeString(device);
                    _data.writeString(address);
                    _data.writeString(hash);
                    _data.writeString(account);
                    _data.writeStrongInterface(resultCallback);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 16;
        }
    }
}
