package com.oplus.internal.evolution;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.evolution.SatelliteNasInfo;
import com.oplus.evolution.SatelliteServiceState;
import com.oplus.evolution.SatelliteSignalStrength;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISatelliteAdapter extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.internal.evolution.ISatelliteAdapter";

    void notifyAudioAntennaTypeChanged(int i) throws RemoteException;

    void notifyCallStateChanged(int i) throws RemoteException;

    void notifyNasInfoChanged(SatelliteNasInfo satelliteNasInfo) throws RemoteException;

    void notifyNewSms(byte[] bArr) throws RemoteException;

    void notifyRadioStateChanged(boolean z) throws RemoteException;

    void notifySatelliteModeChanged(int i, boolean z) throws RemoteException;

    void notifyServiceStateChanged(SatelliteServiceState satelliteServiceState) throws RemoteException;

    void notifySignalStrengthChanged(SatelliteSignalStrength satelliteSignalStrength) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ISatelliteAdapter {
        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyCallStateChanged(int state) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyServiceStateChanged(SatelliteServiceState state) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifySignalStrengthChanged(SatelliteSignalStrength ss) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyNewSms(byte[] pdu) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyRadioStateChanged(boolean avalible) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifySatelliteModeChanged(int mode, boolean enable) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyAudioAntennaTypeChanged(int type) throws RemoteException {
        }

        @Override // com.oplus.internal.evolution.ISatelliteAdapter
        public void notifyNasInfoChanged(SatelliteNasInfo info) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ISatelliteAdapter {
        static final int TRANSACTION_notifyAudioAntennaTypeChanged = 8;
        static final int TRANSACTION_notifyCallStateChanged = 2;
        static final int TRANSACTION_notifyNasInfoChanged = 9;
        static final int TRANSACTION_notifyNewSms = 5;
        static final int TRANSACTION_notifyRadioStateChanged = 6;
        static final int TRANSACTION_notifySatelliteModeChanged = 7;
        static final int TRANSACTION_notifyServiceStateChanged = 3;
        static final int TRANSACTION_notifySignalStrengthChanged = 4;

        public Stub() {
            attachInterface(this, ISatelliteAdapter.DESCRIPTOR);
        }

        public static ISatelliteAdapter asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISatelliteAdapter.DESCRIPTOR);
            if (iin != null && (iin instanceof ISatelliteAdapter)) {
                return (ISatelliteAdapter) iin;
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
                    return "notifyCallStateChanged";
                case 3:
                    return "notifyServiceStateChanged";
                case 4:
                    return "notifySignalStrengthChanged";
                case 5:
                    return "notifyNewSms";
                case 6:
                    return "notifyRadioStateChanged";
                case 7:
                    return "notifySatelliteModeChanged";
                case 8:
                    return "notifyAudioAntennaTypeChanged";
                case 9:
                    return "notifyNasInfoChanged";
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
                data.enforceInterface(ISatelliteAdapter.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISatelliteAdapter.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 2:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyCallStateChanged(_arg0);
                    reply.writeNoException();
                    return true;
                case 3:
                    SatelliteServiceState _arg02 = (SatelliteServiceState) data.readTypedObject(SatelliteServiceState.CREATOR);
                    data.enforceNoDataAvail();
                    notifyServiceStateChanged(_arg02);
                    reply.writeNoException();
                    return true;
                case 4:
                    SatelliteSignalStrength _arg03 = (SatelliteSignalStrength) data.readTypedObject(SatelliteSignalStrength.CREATOR);
                    data.enforceNoDataAvail();
                    notifySignalStrengthChanged(_arg03);
                    reply.writeNoException();
                    return true;
                case 5:
                    byte[] _arg04 = data.createByteArray();
                    data.enforceNoDataAvail();
                    notifyNewSms(_arg04);
                    reply.writeNoException();
                    return true;
                case 6:
                    boolean _arg05 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifyRadioStateChanged(_arg05);
                    reply.writeNoException();
                    return true;
                case 7:
                    int _arg06 = data.readInt();
                    boolean _arg1 = data.readBoolean();
                    data.enforceNoDataAvail();
                    notifySatelliteModeChanged(_arg06, _arg1);
                    reply.writeNoException();
                    return true;
                case 8:
                    int _arg07 = data.readInt();
                    data.enforceNoDataAvail();
                    notifyAudioAntennaTypeChanged(_arg07);
                    reply.writeNoException();
                    return true;
                case 9:
                    SatelliteNasInfo _arg08 = (SatelliteNasInfo) data.readTypedObject(SatelliteNasInfo.CREATOR);
                    data.enforceNoDataAvail();
                    notifyNasInfoChanged(_arg08);
                    reply.writeNoException();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISatelliteAdapter {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISatelliteAdapter.DESCRIPTOR;
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyCallStateChanged(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyServiceStateChanged(SatelliteServiceState state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeTypedObject(state, 0);
                    this.mRemote.transact(3, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifySignalStrengthChanged(SatelliteSignalStrength ss) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeTypedObject(ss, 0);
                    this.mRemote.transact(4, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyNewSms(byte[] pdu) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeByteArray(pdu);
                    this.mRemote.transact(5, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyRadioStateChanged(boolean avalible) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeBoolean(avalible);
                    this.mRemote.transact(6, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifySatelliteModeChanged(int mode, boolean enable) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeInt(mode);
                    _data.writeBoolean(enable);
                    this.mRemote.transact(7, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyAudioAntennaTypeChanged(int type) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeInt(type);
                    this.mRemote.transact(8, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.oplus.internal.evolution.ISatelliteAdapter
            public void notifyNasInfoChanged(SatelliteNasInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(ISatelliteAdapter.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(9, _data, _reply, 0);
                    _reply.readException();
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 8;
        }
    }
}
