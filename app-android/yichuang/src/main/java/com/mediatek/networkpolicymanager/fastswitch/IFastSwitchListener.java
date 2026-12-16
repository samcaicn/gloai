package com.mediatek.networkpolicymanager.fastswitch;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
public interface IFastSwitchListener extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener";

    void onFastSwitchInfoNotify(FastSwitchInfo fastSwitchInfo) throws RemoteException;

    void onNativeFastSwitchServiceDied() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static class Default implements IFastSwitchListener {
        @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
        public void onFastSwitchInfoNotify(FastSwitchInfo info) throws RemoteException {
        }

        @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
        public void onNativeFastSwitchServiceDied() throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
    public static abstract class Stub extends Binder implements IFastSwitchListener {
        static final int TRANSACTION_onFastSwitchInfoNotify = 1;
        static final int TRANSACTION_onNativeFastSwitchServiceDied = 2;

        public Stub() {
            attachInterface(this, IFastSwitchListener.DESCRIPTOR);
        }

        public static IFastSwitchListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IFastSwitchListener.DESCRIPTOR);
            if (iin != null && (iin instanceof IFastSwitchListener)) {
                return (IFastSwitchListener) iin;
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
                data.enforceInterface(IFastSwitchListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IFastSwitchListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    FastSwitchInfo _arg0 = (FastSwitchInfo) data.readTypedObject(FastSwitchInfo.CREATOR);
                    data.enforceNoDataAvail();
                    onFastSwitchInfoNotify(_arg0);
                    return true;
                case 2:
                    onNativeFastSwitchServiceDied();
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_25_039.dex */
        private static class Proxy implements IFastSwitchListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IFastSwitchListener.DESCRIPTOR;
            }

            @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
            public void onFastSwitchInfoNotify(FastSwitchInfo info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFastSwitchListener.DESCRIPTOR);
                    _data.writeTypedObject(info, 0);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.networkpolicymanager.fastswitch.IFastSwitchListener
            public void onNativeFastSwitchServiceDied() throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IFastSwitchListener.DESCRIPTOR);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
