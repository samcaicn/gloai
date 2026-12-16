package android.view.inputmethod;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.ResultReceiver;
import android.view.inputmethod.IOplusInputMethodManager;
import com.android.internal.inputmethod.IInputMethodClient;
import com.android.internal.inputmethod.IRemoteInputConnection;
import com.oplus.view.inputmethod.IOplusInputMethodObserver;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.IntConsumer;
import java.util.stream.IntStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOplusInputMethodManager extends IInterface {
    public static final String DESCRIPTOR = "android.view.inputmethod.IOplusInputMethodManager";

    boolean clearDefaultInputMethodByCustomize() throws RemoteException;

    Map<String, String> getClonedSecureValues(List<String> list, int i) throws RemoteException;

    String getDefaultInputMethodByCustomize() throws RemoteException;

    int getInputMethodWindowVisibleHeight(int i) throws RemoteException;

    void hideCurrentInputMethod() throws RemoteException;

    void hideSoftInput() throws RemoteException;

    void invalidateInputToSynergy(EditorInfo editorInfo, IRemoteInputConnection iRemoteInputConnection, int i) throws RemoteException;

    void registerCursorAnchorInfoListener(ResultReceiver resultReceiver) throws RemoteException;

    boolean registerInputMethodObserver(IOplusInputMethodObserver iOplusInputMethodObserver, int i) throws RemoteException;

    void registerInputMethodSynergyService(ComponentName componentName, boolean z) throws RemoteException;

    void setAlwaysLogOff() throws RemoteException;

    void setAlwaysLogOn(long j, String str) throws RemoteException;

    boolean setDefaultInputMethodByCustomize(String str) throws RemoteException;

    void setInputMethodUxEnabled(String str, boolean z, String str2) throws RemoteException;

    void unregisterCursorAnchorInfoListener(ResultReceiver resultReceiver) throws RemoteException;

    boolean unregisterInputMethodObserver(IOplusInputMethodObserver iOplusInputMethodObserver) throws RemoteException;

    void updateCursorAnchorInfoToSynergy(CursorAnchorInfo cursorAnchorInfo) throws RemoteException;

    void updateTouchDeviceId(IInputMethodClient iInputMethodClient, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOplusInputMethodManager {
        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void hideCurrentInputMethod() throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void hideSoftInput() throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public boolean setDefaultInputMethodByCustomize(String packageName) throws RemoteException {
            return false;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public String getDefaultInputMethodByCustomize() throws RemoteException {
            return null;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public boolean clearDefaultInputMethodByCustomize() throws RemoteException {
            return false;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void updateTouchDeviceId(IInputMethodClient client, int deviceId) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void updateCursorAnchorInfoToSynergy(CursorAnchorInfo cursorAnchorInfo) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void invalidateInputToSynergy(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void registerInputMethodSynergyService(ComponentName synergyName, boolean register) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public int getInputMethodWindowVisibleHeight(int displayId) throws RemoteException {
            return 0;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void registerCursorAnchorInfoListener(ResultReceiver receiver) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void unregisterCursorAnchorInfoListener(ResultReceiver receiver) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void setAlwaysLogOn(long maxSize, String param) throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void setAlwaysLogOff() throws RemoteException {
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public boolean registerInputMethodObserver(IOplusInputMethodObserver observer, int flags) throws RemoteException {
            return false;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public boolean unregisterInputMethodObserver(IOplusInputMethodObserver observer) throws RemoteException {
            return false;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public Map<String, String> getClonedSecureValues(List<String> keys, int userId) throws RemoteException {
            return null;
        }

        @Override // android.view.inputmethod.IOplusInputMethodManager
        public void setInputMethodUxEnabled(String imePackage, boolean enabled, String reason) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOplusInputMethodManager {
        static final int TRANSACTION_clearDefaultInputMethodByCustomize = 5;
        static final int TRANSACTION_getClonedSecureValues = 17;
        static final int TRANSACTION_getDefaultInputMethodByCustomize = 4;
        static final int TRANSACTION_getInputMethodWindowVisibleHeight = 10;
        static final int TRANSACTION_hideCurrentInputMethod = 1;
        static final int TRANSACTION_hideSoftInput = 2;
        static final int TRANSACTION_invalidateInputToSynergy = 8;
        static final int TRANSACTION_registerCursorAnchorInfoListener = 11;
        static final int TRANSACTION_registerInputMethodObserver = 15;
        static final int TRANSACTION_registerInputMethodSynergyService = 9;
        static final int TRANSACTION_setAlwaysLogOff = 14;
        static final int TRANSACTION_setAlwaysLogOn = 13;
        static final int TRANSACTION_setDefaultInputMethodByCustomize = 3;
        static final int TRANSACTION_setInputMethodUxEnabled = 18;
        static final int TRANSACTION_unregisterCursorAnchorInfoListener = 12;
        static final int TRANSACTION_unregisterInputMethodObserver = 16;
        static final int TRANSACTION_updateCursorAnchorInfoToSynergy = 7;
        static final int TRANSACTION_updateTouchDeviceId = 6;

        public Stub() {
            attachInterface(this, IOplusInputMethodManager.DESCRIPTOR);
        }

        public static IOplusInputMethodManager asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusInputMethodManager.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusInputMethodManager)) {
                return (IOplusInputMethodManager) iin;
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
                    return "hideCurrentInputMethod";
                case 2:
                    return "hideSoftInput";
                case 3:
                    return "setDefaultInputMethodByCustomize";
                case 4:
                    return "getDefaultInputMethodByCustomize";
                case 5:
                    return "clearDefaultInputMethodByCustomize";
                case 6:
                    return "updateTouchDeviceId";
                case 7:
                    return "updateCursorAnchorInfoToSynergy";
                case 8:
                    return "invalidateInputToSynergy";
                case 9:
                    return "registerInputMethodSynergyService";
                case 10:
                    return "getInputMethodWindowVisibleHeight";
                case 11:
                    return "registerCursorAnchorInfoListener";
                case 12:
                    return "unregisterCursorAnchorInfoListener";
                case 13:
                    return "setAlwaysLogOn";
                case 14:
                    return "setAlwaysLogOff";
                case 15:
                    return "registerInputMethodObserver";
                case 16:
                    return "unregisterInputMethodObserver";
                case 17:
                    return "getClonedSecureValues";
                case 18:
                    return "setInputMethodUxEnabled";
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
                data.enforceInterface(IOplusInputMethodManager.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusInputMethodManager.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    hideCurrentInputMethod();
                    return true;
                case 2:
                    hideSoftInput();
                    return true;
                case 3:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    boolean _result = setDefaultInputMethodByCustomize(_arg0);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 4:
                    String _result2 = getDefaultInputMethodByCustomize();
                    reply.writeNoException();
                    reply.writeString(_result2);
                    return true;
                case 5:
                    boolean _result3 = clearDefaultInputMethodByCustomize();
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 6:
                    IInputMethodClient _arg02 = IInputMethodClient.Stub.asInterface(data.readStrongBinder());
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    updateTouchDeviceId(_arg02, _arg1);
                    return true;
                case 7:
                    CursorAnchorInfo _arg03 = (CursorAnchorInfo) data.readTypedObject(CursorAnchorInfo.CREATOR);
                    data.enforceNoDataAvail();
                    updateCursorAnchorInfoToSynergy(_arg03);
                    return true;
                case 8:
                    EditorInfo _arg04 = (EditorInfo) data.readTypedObject(EditorInfo.CREATOR);
                    IRemoteInputConnection _arg12 = IRemoteInputConnection.Stub.asInterface(data.readStrongBinder());
                    int _arg2 = data.readInt();
                    data.enforceNoDataAvail();
                    invalidateInputToSynergy(_arg04, _arg12, _arg2);
                    return true;
                case 9:
                    ComponentName _arg05 = (ComponentName) data.readTypedObject(ComponentName.CREATOR);
                    boolean _arg13 = data.readBoolean();
                    data.enforceNoDataAvail();
                    registerInputMethodSynergyService(_arg05, _arg13);
                    return true;
                case 10:
                    int _arg06 = data.readInt();
                    data.enforceNoDataAvail();
                    int _result4 = getInputMethodWindowVisibleHeight(_arg06);
                    reply.writeNoException();
                    reply.writeInt(_result4);
                    return true;
                case 11:
                    ResultReceiver _arg07 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    registerCursorAnchorInfoListener(_arg07);
                    return true;
                case 12:
                    ResultReceiver _arg08 = (ResultReceiver) data.readTypedObject(ResultReceiver.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterCursorAnchorInfoListener(_arg08);
                    return true;
                case 13:
                    long _arg09 = data.readLong();
                    String _arg14 = data.readString();
                    data.enforceNoDataAvail();
                    setAlwaysLogOn(_arg09, _arg14);
                    return true;
                case 14:
                    setAlwaysLogOff();
                    return true;
                case 15:
                    IOplusInputMethodObserver _arg010 = IOplusInputMethodObserver.Stub.asInterface(data.readStrongBinder());
                    int _arg15 = data.readInt();
                    data.enforceNoDataAvail();
                    boolean _result5 = registerInputMethodObserver(_arg010, _arg15);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 16:
                    IOplusInputMethodObserver _arg011 = IOplusInputMethodObserver.Stub.asInterface(data.readStrongBinder());
                    data.enforceNoDataAvail();
                    boolean _result6 = unregisterInputMethodObserver(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 17:
                    List<String> _arg012 = data.createStringArrayList();
                    int _arg16 = data.readInt();
                    data.enforceNoDataAvail();
                    Map<String, String> _result7 = getClonedSecureValues(_arg012, _arg16);
                    reply.writeNoException();
                    if (_result7 == null) {
                        reply.writeInt(-1);
                    } else {
                        reply.writeInt(_result7.size());
                        _result7.forEach(new BiConsumer() { // from class: android.view.inputmethod.IOplusInputMethodManager$Stub$$ExternalSyntheticLambda0
                            @Override // java.util.function.BiConsumer
                            public final void accept(Object obj, Object obj2) {
                                IOplusInputMethodManager.Stub.lambda$onTransact$0(reply, (String) obj, (String) obj2);
                            }
                        });
                    }
                    return true;
                case 18:
                    String _arg013 = data.readString();
                    boolean _arg17 = data.readBoolean();
                    String _arg22 = data.readString();
                    data.enforceNoDataAvail();
                    setInputMethodUxEnabled(_arg013, _arg17, _arg22);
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
        private static class Proxy implements IOplusInputMethodManager {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusInputMethodManager.DESCRIPTOR;
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void hideCurrentInputMethod() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void hideSoftInput() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public boolean setDefaultInputMethodByCustomize(String packageName) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeString(packageName);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public String getDefaultInputMethodByCustomize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                    String _result = _reply.readString();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public boolean clearDefaultInputMethodByCustomize() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void updateTouchDeviceId(IInputMethodClient client, int deviceId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeStrongInterface(client);
                    _data.writeInt(deviceId);
                    this.mRemote.transact(6, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void updateCursorAnchorInfoToSynergy(CursorAnchorInfo cursorAnchorInfo) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeTypedObject(cursorAnchorInfo, 0);
                    this.mRemote.transact(7, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void invalidateInputToSynergy(EditorInfo editorInfo, IRemoteInputConnection inputConnection, int sessionId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeTypedObject(editorInfo, 0);
                    _data.writeStrongInterface(inputConnection);
                    _data.writeInt(sessionId);
                    this.mRemote.transact(8, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void registerInputMethodSynergyService(ComponentName synergyName, boolean register) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeTypedObject(synergyName, 0);
                    _data.writeBoolean(register);
                    this.mRemote.transact(9, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public int getInputMethodWindowVisibleHeight(int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeInt(displayId);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void registerCursorAnchorInfoListener(ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(11, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void unregisterCursorAnchorInfoListener(ResultReceiver receiver) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeTypedObject(receiver, 0);
                    this.mRemote.transact(12, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void setAlwaysLogOn(long maxSize, String param) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeLong(maxSize);
                    _data.writeString(param);
                    this.mRemote.transact(13, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void setAlwaysLogOff() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    this.mRemote.transact(14, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public boolean registerInputMethodObserver(IOplusInputMethodObserver observer, int flags) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    _data.writeInt(flags);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public boolean unregisterInputMethodObserver(IOplusInputMethodObserver observer) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeStrongInterface(observer);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public Map<String, String> getClonedSecureValues(List<String> keys, int userId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                final Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeStringList(keys);
                    _data.writeInt(userId);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    int N = _reply.readInt();
                    final Map<String, String> _result = N < 0 ? null : new HashMap<>();
                    IntStream.range(0, N).forEach(new IntConsumer() { // from class: android.view.inputmethod.IOplusInputMethodManager$Stub$Proxy$$ExternalSyntheticLambda0
                        @Override // java.util.function.IntConsumer
                        public final void accept(int i) {
                            IOplusInputMethodManager.Stub.Proxy.lambda$getClonedSecureValues$0(_reply, _result, i);
                        }
                    });
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static /* synthetic */ void lambda$getClonedSecureValues$0(Parcel _reply, Map _result, int i) {
                String k = _reply.readString();
                String v = _reply.readString();
                _result.put(k, v);
            }

            @Override // android.view.inputmethod.IOplusInputMethodManager
            public void setInputMethodUxEnabled(String imePackage, boolean enabled, String reason) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusInputMethodManager.DESCRIPTOR);
                    _data.writeString(imePackage);
                    _data.writeBoolean(enabled);
                    _data.writeString(reason);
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
