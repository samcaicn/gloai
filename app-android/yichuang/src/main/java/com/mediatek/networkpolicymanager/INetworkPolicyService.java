package com.mediatek.networkpolicymanager;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.mediatek.networkpolicymanager.booster.BoosterInfo;
import com.mediatek.networkpolicymanager.fastswitch.FastSwitchInfo;
import com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public interface INetworkPolicyService extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.networkpolicymanager.INetworkPolicyService";

    void addFastSwitchListener(IFastSwitchListener iFastSwitchListener, Bundle bundle) throws RemoteException;

    boolean configBoosterInfo(BoosterInfo boosterInfo) throws RemoteException;

    void configFastSwitchInfo(FastSwitchInfo fastSwitchInfo) throws RemoteException;

    int configFastSwitchInfoWithIntResult(FastSwitchInfo fastSwitchInfo) throws RemoteException;

    int versionSupported(String str) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class Default implements INetworkPolicyService {
        @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
        public int versionSupported(String feature) throws RemoteException {
            return 0;
        }

        @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
        public boolean configBoosterInfo(BoosterInfo info) throws RemoteException {
            return false;
        }

        @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
        public void addFastSwitchListener(IFastSwitchListener listener, Bundle b) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
        public void configFastSwitchInfo(FastSwitchInfo info) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
        public int configFastSwitchInfoWithIntResult(FastSwitchInfo info) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static abstract class Stub extends Binder implements INetworkPolicyService {
        static final int TRANSACTION_addFastSwitchListener = 3;
        static final int TRANSACTION_configBoosterInfo = 2;
        static final int TRANSACTION_configFastSwitchInfo = 4;
        static final int TRANSACTION_configFastSwitchInfoWithIntResult = 5;
        static final int TRANSACTION_versionSupported = 1;

        public Stub() {
            attachInterface(this, INetworkPolicyService.DESCRIPTOR);
        }

        public static INetworkPolicyService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(INetworkPolicyService.DESCRIPTOR);
            if (iin != null && (iin instanceof INetworkPolicyService)) {
                return (INetworkPolicyService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            if (code >= 1 && code <= 16777215) {
                data.enforceInterface(INetworkPolicyService.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(INetworkPolicyService.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    String _arg0 = data.readString();
                    data.enforceNoDataAvail();
                    int _result = versionSupported(_arg0);
                    reply.writeNoException();
                    reply.writeInt(_result);
                    return true;
                case 2:
                    BoosterInfo _arg02 = (BoosterInfo) data.readTypedObject(BoosterInfo.CREATOR);
                    data.enforceNoDataAvail();
                    boolean _result2 = configBoosterInfo(_arg02);
                    reply.writeNoException();
                    reply.writeBoolean(_result2);
                    return true;
                case 3:
                    IFastSwitchListener _arg03 = IFastSwitchListener.Stub.asInterface(data.readStrongBinder());
                    Bundle _arg1 = (Bundle) data.readTypedObject(Bundle.CREATOR);
                    data.enforceNoDataAvail();
                    addFastSwitchListener(_arg03, _arg1);
                    return true;
                case 4:
                    FastSwitchInfo _arg04 = (FastSwitchInfo) data.readTypedObject(FastSwitchInfo.CREATOR);
                    data.enforceNoDataAvail();
                    configFastSwitchInfo(_arg04);
                    return true;
                case 5:
                    FastSwitchInfo _arg05 = (FastSwitchInfo) data.readTypedObject(FastSwitchInfo.CREATOR);
                    data.enforceNoDataAvail();
                    int _result3 = configFastSwitchInfoWithIntResult(_arg05);
                    reply.writeNoException();
                    reply.writeInt(_result3);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
        private static class Proxy implements INetworkPolicyService {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return INetworkPolicyService.DESCRIPTOR;
            }

            @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
            public int versionSupported(String feature) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkPolicyService.DESCRIPTOR);
                    _data.writeString(feature);
                    this.mRemote.transact(1, _data, _reply, 0);
                    _reply.readException();
                    int _result = _reply.readInt();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
            public boolean configBoosterInfo(BoosterInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkPolicyService.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(2, _data, _reply, 0);
                    _reply.readException();
                    boolean _result = _reply.readBoolean();
                    return _result;
                } finally {
                    _reply.recycle();
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
            public void addFastSwitchListener(IFastSwitchListener listener, Bundle b) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkPolicyService.DESCRIPTOR);
                    _data.writeStrongInterface(listener);
                    _data.writeTypedObject(b, 0);
                    this.mRemote.transact(3, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
            public void configFastSwitchInfo(FastSwitchInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(INetworkPolicyService.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(4, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.INetworkPolicyService
            public int configFastSwitchInfoWithIntResult(FastSwitchInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                Parcel _reply = Parcel.obtain();
                try {
                    _data.writeInterfaceToken(INetworkPolicyService.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(5, _data, _reply, 0);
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
