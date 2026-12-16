package com.oplus.hypermode;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.hypermode.IOplusHyperMode;
import java.util.HashMap;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusHyperMode extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.hypermode.IOplusHyperMode";

    void excuteHyperSmooths() throws RemoteException;

    long getAppPrecompileNum() throws RemoteException;

    Map<String, String> getAvailableRes() throws RemoteException;

    long getClickOptimizationTime() throws RemoteException;

    long getColdStartupOptimizationTime() throws RemoteException;

    long getColdStartupOptimizationTimes() throws RemoteException;

    long getCpuOptimizationTimes(int i) throws RemoteException;

    float getFluencyIncreaseRatio() throws RemoteException;

    long getHotPageProtectNum() throws RemoteException;

    String getHyperModeResInfo(String str) throws RemoteException;

    long getMemoryOptimizationSize() throws RemoteException;

    long getStartupControlTimes(int i) throws RemoteException;

    int hyperModeResRequest(String str, String str2) throws RemoteException;

    void hyperModeSwitch(boolean z) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusHyperMode {
        @Override // com.oplus.hypermode.IOplusHyperMode
        public void hyperModeSwitch(boolean onoff) throws RemoteException {
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public void excuteHyperSmooths() throws RemoteException {
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getStartupControlTimes(int mode) throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getCpuOptimizationTimes(int mode) throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getHotPageProtectNum() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getClickOptimizationTime() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getColdStartupOptimizationTime() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getColdStartupOptimizationTimes() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getAppPrecompileNum() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public long getMemoryOptimizationSize() throws RemoteException {
            return 0L;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public float getFluencyIncreaseRatio() throws RemoteException {
            return 0.0f;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public Map<String, String> getAvailableRes() throws RemoteException {
            return null;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public int hyperModeResRequest(String name, String value) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.hypermode.IOplusHyperMode
        public String getHyperModeResInfo(String name) throws RemoteException {
            return null;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusHyperMode {
        static final int TRANSACTION_excuteHyperSmooths = 2;
        static final int TRANSACTION_getAppPrecompileNum = 9;
        static final int TRANSACTION_getAvailableRes = 12;
        static final int TRANSACTION_getClickOptimizationTime = 6;
        static final int TRANSACTION_getColdStartupOptimizationTime = 7;
        static final int TRANSACTION_getColdStartupOptimizationTimes = 8;
        static final int TRANSACTION_getCpuOptimizationTimes = 4;
        static final int TRANSACTION_getFluencyIncreaseRatio = 11;
        static final int TRANSACTION_getHotPageProtectNum = 5;
        static final int TRANSACTION_getHyperModeResInfo = 14;
        static final int TRANSACTION_getMemoryOptimizationSize = 10;
        static final int TRANSACTION_getStartupControlTimes = 3;
        static final int TRANSACTION_hyperModeResRequest = 13;
        static final int TRANSACTION_hyperModeSwitch = 1;

        public Stub() {
            attachInterface(this, IOplusHyperMode.DESCRIPTOR);
        }

        public static IOplusHyperMode asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusHyperMode.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusHyperMode)) {
                return (IOplusHyperMode) iin;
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
                    return "hyperModeSwitch";
                case 2:
                    return "excuteHyperSmooths";
                case 3:
                    return "getStartupControlTimes";
                case 4:
                    return "getCpuOptimizationTimes";
                case 5:
                    return "getHotPageProtectNum";
                case 6:
                    return "getClickOptimizationTime";
                case 7:
                    return "getColdStartupOptimizationTime";
                case 8:
                    return "getColdStartupOptimizationTimes";
                case 9:
                    return "getAppPrecompileNum";
                case 10:
                    return "getMemoryOptimizationSize";
                case 11:
                    return "getFluencyIncreaseRatio";
                case 12:
                    return "getAvailableRes";
                case 13:
                    return "hyperModeResRequest";
                case 14:
                    return "getHyperModeResInfo";
                default:
                    return null;
            }
        }

        public String getTransactionName(int transactionCode) {
            return getDefaultTransactionName(transactionCode);
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, final Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(IOplusHyperMode.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusHyperMode.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    hyperModeSwitch(_arg0);
                    return true;
                case 2:
                    excuteHyperSmooths();
                    return true;
                case 3:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result = getStartupControlTimes(_arg02);
                    reply.writeNoException();
                    reply.writeLong(_result);
                    return true;
                case 4:
                    int _arg03 = data.readInt();
                    data.enforceNoDataAvail();
                    long _result2 = getCpuOptimizationTimes(_arg03);
                    reply.writeNoException();
                    reply.writeLong(_result2);
                    return true;
                case 5:
                    long _result3 = getHotPageProtectNum();
                    reply.writeNoException();
                    reply.writeLong(_result3);
                    return true;
                case 6:
                    long _result4 = getClickOptimizationTime();
                    reply.writeNoException();
                    reply.writeLong(_result4);
                    return true;
                case 7:
                    long _result5 = getColdStartupOptimizationTime();
                    reply.writeNoException();
                    reply.writeLong(_result5);
                    return true;
                case 8:
                    long _result6 = getColdStartupOptimizationTimes();
                    reply.writeNoException();
                    reply.writeLong(_result6);
                    return true;
                case 9:
                    long _result7 = getAppPrecompileNum();
                    reply.writeNoException();
                    reply.writeLong(_result7);
                    return true;
                case 10:
                    long _result8 = getMemoryOptimizationSize();
                    reply.writeNoException();
                    reply.writeLong(_result8);
                    return true;
                case 11:
                    float _result9 = getFluencyIncreaseRatio();
                    reply.writeNoException();
                    reply.writeFloat(_result9);
                    return true;
                case 12:
                    Map<String, String> _result10 = getAvailableRes();
                    reply.writeNoException();
                    if (_result10 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result10.size());
                        _result10.forEach(new BiConsumer() { // from class: com.oplus.hypermode.IOplusHyperMode$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusHyperMode.Stub.lambda$onTransact$0(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 13:
                    String _arg04 = data.readString();
                    String _arg1 = data.readString();
                    data.enforceNoDataAvail();
                    int _result11 = hyperModeResRequest(_arg04, _arg1);
                    reply.writeNoException();
                    reply.writeInt(_result11);
                    return true;
                case 14:
                    String _arg05 = data.readString();
                    data.enforceNoDataAvail();
                    String _result12 = getHyperModeResInfo(_arg05);
                    reply.writeNoException();
                    reply.writeString(_result12);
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

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IOplusHyperMode {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusHyperMode.DESCRIPTOR;
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public void hyperModeSwitch(boolean onoff) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    _data.writeBoolean(onoff);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public void excuteHyperSmooths() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getStartupControlTimes(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getCpuOptimizationTimes(int mode) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    _data.writeInt(mode);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getHotPageProtectNum() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getClickOptimizationTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getColdStartupOptimizationTime() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getColdStartupOptimizationTimes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getAppPrecompileNum() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public long getMemoryOptimizationSize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    long _result = _reply.readLong();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public float getFluencyIncreaseRatio() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    float _result = _reply.readFloat();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public Map<String, String> getAvailableRes() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: com.oplus.hypermode.IOplusHyperMode$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusHyperMode.Stub.Proxy.lambda$getAvailableRes$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getAvailableRes$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public int hyperModeResRequest(String name, String value) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    _data.writeString(name);
                    _data.writeString(value);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.hypermode.IOplusHyperMode
            public String getHyperModeResInfo(String name) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusHyperMode.DESCRIPTOR);
                    _data.writeString(name);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 13;
        }
    }
}
