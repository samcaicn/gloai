package com.oplus.bt;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothLeCall;
import android.content.AttributionSource;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.RemoteException;
import com.oplus.bt.IBluetoothLeCallControlCallback;
import java.util.List;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IBluetoothLeCallControl extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.bt.IBluetoothLeCallControl";

    void callAdded(int i, BluetoothLeCall bluetoothLeCall, AttributionSource attributionSource) throws RemoteException;

    void callRemoved(int i, ParcelUuid parcelUuid, int i2, AttributionSource attributionSource) throws RemoteException;

    void callStateChanged(int i, ParcelUuid parcelUuid, int i2, AttributionSource attributionSource) throws RemoteException;

    boolean connectAudio(AttributionSource attributionSource) throws RemoteException;

    boolean connectCgAudio(AttributionSource attributionSource) throws RemoteException;

    void currentCallsList(int i, List<BluetoothLeCall> list, AttributionSource attributionSource) throws RemoteException;

    boolean disconnectAudio(AttributionSource attributionSource) throws RemoteException;

    boolean disconnectCgAudio(AttributionSource attributionSource) throws RemoteException;

    int getAudioState(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean isAudioOn(AttributionSource attributionSource) throws RemoteException;

    boolean isInbandRingingEnabled(AttributionSource attributionSource) throws RemoteException;

    void networkStateChanged(int i, String str, int i2, AttributionSource attributionSource) throws RemoteException;

    void phoneStateChanged(int i, int i2, int i3, String str, int i4, String str2, AttributionSource attributionSource) throws RemoteException;

    void registerBearer(String str, IBluetoothLeCallControlCallback iBluetoothLeCallControlCallback, String str2, List<String> list, int i, String str3, int i2, AttributionSource attributionSource) throws RemoteException;

    void requestResult(int i, int i2, int i3, AttributionSource attributionSource) throws RemoteException;

    boolean startIsoUsingVirtualVoiceCall(int i, AttributionSource attributionSource) throws RemoteException;

    boolean startVoiceRecognition(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    boolean stopIsoUsingVirtualVoiceCall(int i, AttributionSource attributionSource) throws RemoteException;

    boolean stopVoiceRecognition(BluetoothDevice bluetoothDevice, AttributionSource attributionSource) throws RemoteException;

    void unregisterBearer(String str, AttributionSource attributionSource) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IBluetoothLeCallControl {
        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void registerBearer(String token, IBluetoothLeCallControlCallback callback, String uci, List<String> uriSchemes, int capabilities, String provider, int technology, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void unregisterBearer(String token, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void requestResult(int ccid, int requestId, int result, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void callAdded(int ccid, BluetoothLeCall call, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void callRemoved(int ccid, ParcelUuid callId, int reason, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void callStateChanged(int ccid, ParcelUuid callId, int state, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void currentCallsList(int ccid, List<BluetoothLeCall> calls, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void networkStateChanged(int ccid, String provider, int technology, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public void phoneStateChanged(int numActive, int numHeld, int callState, String number, int type, String name, AttributionSource attributionSource) throws RemoteException {
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean isInbandRingingEnabled(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean isAudioOn(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean connectAudio(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean disconnectAudio(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean startVoiceRecognition(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean stopVoiceRecognition(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean startIsoUsingVirtualVoiceCall(int sampleRate, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean stopIsoUsingVirtualVoiceCall(int sampleRate, AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public int getAudioState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
            return 0;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean connectCgAudio(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // com.oplus.bt.IBluetoothLeCallControl
        public boolean disconnectCgAudio(AttributionSource attributionSource) throws RemoteException {
            return false;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IBluetoothLeCallControl {
        static final int TRANSACTION_callAdded = 4;
        static final int TRANSACTION_callRemoved = 5;
        static final int TRANSACTION_callStateChanged = 6;
        static final int TRANSACTION_connectAudio = 12;
        static final int TRANSACTION_connectCgAudio = 19;
        static final int TRANSACTION_currentCallsList = 7;
        static final int TRANSACTION_disconnectAudio = 13;
        static final int TRANSACTION_disconnectCgAudio = 20;
        static final int TRANSACTION_getAudioState = 18;
        static final int TRANSACTION_isAudioOn = 11;
        static final int TRANSACTION_isInbandRingingEnabled = 10;
        static final int TRANSACTION_networkStateChanged = 8;
        static final int TRANSACTION_phoneStateChanged = 9;
        static final int TRANSACTION_registerBearer = 1;
        static final int TRANSACTION_requestResult = 3;
        static final int TRANSACTION_startIsoUsingVirtualVoiceCall = 16;
        static final int TRANSACTION_startVoiceRecognition = 14;
        static final int TRANSACTION_stopIsoUsingVirtualVoiceCall = 17;
        static final int TRANSACTION_stopVoiceRecognition = 15;
        static final int TRANSACTION_unregisterBearer = 2;

        public Stub() {
            attachInterface(this, IBluetoothLeCallControl.DESCRIPTOR);
        }

        public static IBluetoothLeCallControl asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IBluetoothLeCallControl.DESCRIPTOR);
            if (iin != null && (iin instanceof IBluetoothLeCallControl)) {
                return (IBluetoothLeCallControl) iin;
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
                    return "registerBearer";
                case 2:
                    return "unregisterBearer";
                case 3:
                    return "requestResult";
                case 4:
                    return "callAdded";
                case 5:
                    return "callRemoved";
                case 6:
                    return "callStateChanged";
                case 7:
                    return "currentCallsList";
                case 8:
                    return "networkStateChanged";
                case 9:
                    return "phoneStateChanged";
                case 10:
                    return "isInbandRingingEnabled";
                case 11:
                    return "isAudioOn";
                case 12:
                    return "connectAudio";
                case 13:
                    return "disconnectAudio";
                case 14:
                    return "startVoiceRecognition";
                case 15:
                    return "stopVoiceRecognition";
                case 16:
                    return "startIsoUsingVirtualVoiceCall";
                case 17:
                    return "stopIsoUsingVirtualVoiceCall";
                case 18:
                    return "getAudioState";
                case 19:
                    return "connectCgAudio";
                case 20:
                    return "disconnectCgAudio";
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
                data.enforceInterface(IBluetoothLeCallControl.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IBluetoothLeCallControl.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    IBluetoothLeCallControlCallback _arg1 = IBluetoothLeCallControlCallback.Stub.asInterface(data.readStrongBinder());
                    String _arg2 = data.readString();
                    List<String> _arg3 = data.createStringArrayList();
                    int _arg4 = data.readInt();
                    String _arg5 = data.readString();
                    int _arg6 = data.readInt();
                    AttributionSource _arg7 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    registerBearer(_arg0, _arg1, _arg2, _arg3, _arg4, _arg5, _arg6, _arg7);
                    reply.writeNoException();
                    return true;
                case 2:
                    String _arg02 = data.readString();
                    AttributionSource _arg12 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    unregisterBearer(_arg02, _arg12);
                    reply.writeNoException();
                    return true;
                case 3:
                    int _arg03 = data.readInt();
                    int _arg13 = data.readInt();
                    int _arg22 = data.readInt();
                    AttributionSource _arg32 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    requestResult(_arg03, _arg13, _arg22, _arg32);
                    reply.writeNoException();
                    return true;
                case 4:
                    int _arg04 = data.readInt();
                    BluetoothLeCall _arg14 = (BluetoothLeCall) data.readTypedObject(BluetoothLeCall.CREATOR);
                    AttributionSource _arg23 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    callAdded(_arg04, _arg14, _arg23);
                    reply.writeNoException();
                    return true;
                case 5:
                    int _arg05 = data.readInt();
                    ParcelUuid _arg15 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    int _arg24 = data.readInt();
                    AttributionSource _arg33 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    callRemoved(_arg05, _arg15, _arg24, _arg33);
                    reply.writeNoException();
                    return true;
                case 6:
                    int _arg06 = data.readInt();
                    ParcelUuid _arg16 = (ParcelUuid) data.readTypedObject(ParcelUuid.CREATOR);
                    int _arg25 = data.readInt();
                    AttributionSource _arg34 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    callStateChanged(_arg06, _arg16, _arg25, _arg34);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg07 = data.readInt();
                    List<BluetoothLeCall> _arg17 = data.createTypedArrayList(BluetoothLeCall.CREATOR);
                    AttributionSource _arg26 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    currentCallsList(_arg07, _arg17, _arg26);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg08 = data.readInt();
                    String _arg18 = data.readString();
                    int _arg27 = data.readInt();
                    AttributionSource _arg35 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    networkStateChanged(_arg08, _arg18, _arg27, _arg35);
                    reply.writeNoException();
                    return true;
                case 9:
                    int _arg09 = data.readInt();
                    int _arg19 = data.readInt();
                    int _arg28 = data.readInt();
                    String _arg36 = data.readString();
                    int _arg42 = data.readInt();
                    String _arg52 = data.readString();
                    AttributionSource _arg62 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    phoneStateChanged(_arg09, _arg19, _arg28, _arg36, _arg42, _arg52, _arg62);
                    reply.writeNoException();
                    return true;
                case 10:
                    AttributionSource _arg010 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result = isInbandRingingEnabled(_arg010);
                    reply.writeNoException();
                    reply.writeBoolean(_result);
                    return true;
                case 11:
                    AttributionSource _arg011 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result2 = isAudioOn(_arg011);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 12:
                    AttributionSource _arg012 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result3 = connectAudio(_arg012);
                    reply.writeNoException();
                    reply.writeBoolean(_result3);
                    return true;
                case 13:
                    AttributionSource _arg013 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result4 = disconnectAudio(_arg013);
                    reply.writeNoException();
                    reply.writeBoolean(_result4);
                    return true;
                case 14:
                    BluetoothDevice _arg014 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg110 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result5 = startVoiceRecognition(_arg014, _arg110);
                    reply.writeNoException();
                    reply.writeBoolean(_result5);
                    return true;
                case 15:
                    BluetoothDevice _arg015 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg111 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result6 = stopVoiceRecognition(_arg015, _arg111);
                    reply.writeNoException();
                    reply.writeBoolean(_result6);
                    return true;
                case 16:
                    int _arg016 = data.readInt();
                    AttributionSource _arg112 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result7 = startIsoUsingVirtualVoiceCall(_arg016, _arg112);
                    reply.writeNoException();
                    reply.writeBoolean(_result7);
                    return true;
                case 17:
                    int _arg017 = data.readInt();
                    AttributionSource _arg113 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result8 = stopIsoUsingVirtualVoiceCall(_arg017, _arg113);
                    reply.writeNoException();
                    reply.writeBoolean(_result8);
                    return true;
                case 18:
                    BluetoothDevice _arg018 = (BluetoothDevice) data.readTypedObject(BluetoothDevice.CREATOR);
                    AttributionSource _arg114 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    int _result9 = getAudioState(_arg018, _arg114);
                    reply.writeNoException();
                    reply.writeInt(_result9);
                    return true;
                case 19:
                    AttributionSource _arg019 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result10 = connectCgAudio(_arg019);
                    reply.writeNoException();
                    reply.writeBoolean(_result10);
                    return true;
                case 20:
                    AttributionSource _arg020 = (AttributionSource) data.readTypedObject(AttributionSource.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result11 = disconnectCgAudio(_arg020);
                    reply.writeNoException();
                    reply.writeBoolean(_result11);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        private static class Proxy implements IBluetoothLeCallControl {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IBluetoothLeCallControl.DESCRIPTOR;
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void registerBearer(String token, IBluetoothLeCallControlCallback callback, String uci, List<String> uriSchemes, int capabilities, String provider, int technology, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeString(token);
                    _data.writeStrongInterface(callback);
                    _data.writeString(uci);
                    _data.writeStringList(uriSchemes);
                    _data.writeInt(capabilities);
                    _data.writeString(provider);
                    _data.writeInt(technology);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void unregisterBearer(String token, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeString(token);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void requestResult(int ccid, int requestId, int result, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeInt(requestId);
                    _data.writeInt(result);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void callAdded(int ccid, BluetoothLeCall call, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeTypedObject(call, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void callRemoved(int ccid, ParcelUuid callId, int reason, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeTypedObject(callId, 0);
                    _data.writeInt(reason);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void callStateChanged(int ccid, ParcelUuid callId, int state, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeTypedObject(callId, 0);
                    _data.writeInt(state);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void currentCallsList(int ccid, List<BluetoothLeCall> calls, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeTypedList(calls, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void networkStateChanged(int ccid, String provider, int technology, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(ccid);
                    _data.writeString(provider);
                    _data.writeInt(technology);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public void phoneStateChanged(int numActive, int numHeld, int callState, String number, int type, String name, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(numActive);
                    _data.writeInt(numHeld);
                    _data.writeInt(callState);
                    _data.writeString(number);
                    _data.writeInt(type);
                    _data.writeString(name);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean isInbandRingingEnabled(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(10, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean isAudioOn(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(11, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean connectAudio(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(12, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean disconnectAudio(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(13, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean startVoiceRecognition(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(14, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean stopVoiceRecognition(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(15, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean startIsoUsingVirtualVoiceCall(int sampleRate, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(sampleRate);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(16, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean stopIsoUsingVirtualVoiceCall(int sampleRate, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeInt(sampleRate);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(17, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public int getAudioState(BluetoothDevice device, AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(device, 0);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(18, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean connectCgAudio(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(19, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.bt.IBluetoothLeCallControl
            public boolean disconnectCgAudio(AttributionSource attributionSource) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(IBluetoothLeCallControl.DESCRIPTOR);
                    _data.writeTypedObject(attributionSource, 0);
                    this.mRemote.transact(20, _data, _reply, 0);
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
            return 19;
        }
    }
}
