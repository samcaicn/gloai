package com.oplus.bracket;

import android.graphics.Rect;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.oplus.bracket.IOplusBracketModeChangedListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
public interface IOplusBracketWindowObserver extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.bracket.IOplusBracketWindowObserver";

    void onSurfaceViewChange(IOplusBracketModeChangedListener iOplusBracketModeChangedListener, int i, Rect rect) throws RemoteException;

    void onSurfaceViewShow(IOplusBracketModeChangedListener iOplusBracketModeChangedListener, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static class Default implements IOplusBracketWindowObserver {
        @Override // com.oplus.bracket.IOplusBracketWindowObserver
        public void onSurfaceViewShow(IOplusBracketModeChangedListener oplusBracketModeChangedListener, int info) throws RemoteException {
        }

        @Override // com.oplus.bracket.IOplusBracketWindowObserver
        public void onSurfaceViewChange(IOplusBracketModeChangedListener oplusBracketModeChangedListener, int info, Rect rect) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
    public static abstract class Stub extends Binder implements IOplusBracketWindowObserver {
        static final int TRANSACTION_onSurfaceViewChange = 2;
        static final int TRANSACTION_onSurfaceViewShow = 1;

        public Stub() {
            attachInterface(this, IOplusBracketWindowObserver.DESCRIPTOR);
        }

        public static IOplusBracketWindowObserver asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOplusBracketWindowObserver.DESCRIPTOR);
            if (iin != null && (iin instanceof IOplusBracketWindowObserver)) {
                return (IOplusBracketWindowObserver) iin;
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
                    return "onSurfaceViewShow";
                case 2:
                    return "onSurfaceViewChange";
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
                data.enforceInterface(IOplusBracketWindowObserver.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(IOplusBracketWindowObserver.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    IOplusBracketModeChangedListener _arg0 = IOplusBracketModeChangedListener.Stub.asInterface(data.readStrongBinder());
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onSurfaceViewShow(_arg0, _arg1);
                    return true;
                case 2:
                    IOplusBracketModeChangedListener _arg02 = IOplusBracketModeChangedListener.Stub.asInterface(data.readStrongBinder());
                    int _arg12 = data.readInt();
                    Rect _arg2 = (Rect) data.readTypedObject(Rect.CREATOR);
                    data.enforceNoDataAvail();
                    onSurfaceViewChange(_arg02, _arg12, _arg2);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_30_039.dex */
        public static class Proxy implements IOplusBracketWindowObserver {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOplusBracketWindowObserver.DESCRIPTOR;
            }

            @Override // com.oplus.bracket.IOplusBracketWindowObserver
            public void onSurfaceViewShow(IOplusBracketModeChangedListener oplusBracketModeChangedListener, int info) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBracketWindowObserver.DESCRIPTOR);
                    _data.writeStrongInterface(oplusBracketModeChangedListener);
                    _data.writeInt(info);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.bracket.IOplusBracketWindowObserver
            public void onSurfaceViewChange(IOplusBracketModeChangedListener oplusBracketModeChangedListener, int info, Rect rect) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(IOplusBracketWindowObserver.DESCRIPTOR);
                    _data.writeStrongInterface(oplusBracketModeChangedListener);
                    _data.writeInt(info);
                    _data.writeTypedObject(rect, 0);
                    this.mRemote.transact(2, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }
        }

        public int getMaxTransactionId() {
            return 1;
        }
    }
}
