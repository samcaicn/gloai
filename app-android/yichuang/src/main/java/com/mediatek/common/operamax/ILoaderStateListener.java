package com.mediatek.common.operamax;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
public interface ILoaderStateListener extends IInterface {
    public static final String DESCRIPTOR = "com.mediatek.common.operamax.ILoaderStateListener";

    void onSavingState(int i) throws RemoteException;

    void onTunnelState(int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static class Default implements ILoaderStateListener {
        @Override // com.mediatek.common.operamax.ILoaderStateListener
        public void onTunnelState(int state) throws RemoteException {
        }

        @Override // com.mediatek.common.operamax.ILoaderStateListener
        public void onSavingState(int state) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
    public static abstract class Stub extends Binder implements ILoaderStateListener {
        static final int TRANSACTION_onSavingState = 2;
        static final int TRANSACTION_onTunnelState = 1;

        public Stub() {
            attachInterface(this, ILoaderStateListener.DESCRIPTOR);
        }

        public static ILoaderStateListener asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ILoaderStateListener.DESCRIPTOR);
            if (iin != null && (iin instanceof ILoaderStateListener)) {
                return (ILoaderStateListener) iin;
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
                data.enforceInterface(ILoaderStateListener.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ILoaderStateListener.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    int _arg0 = data.readInt();
                    data.enforceNoDataAvail();
                    onTunnelState(_arg0);
                    return true;
                case 2:
                    int _arg02 = data.readInt();
                    data.enforceNoDataAvail();
                    onSavingState(_arg02);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_71_039.dex */
        private static class Proxy implements ILoaderStateListener {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ILoaderStateListener.DESCRIPTOR;
            }

            @Override // com.mediatek.common.operamax.ILoaderStateListener
            public void onTunnelState(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ILoaderStateListener.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.mediatek.common.operamax.ILoaderStateListener
            public void onSavingState(int state) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ILoaderStateListener.DESCRIPTOR);
                    _data.writeInt(state);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }
    }
}
