package com.oplus.app;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISecurityPageController extends IInterface {
    public static final String DESCRIPTOR = "com.oplus.app.ISecurityPageController";

    void onSecurityPageFlagChanged(boolean z) throws RemoteException;

    void onSecurityPageFlagChangedForDisplay(boolean z, int i) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements ISecurityPageController {
        @Override // com.oplus.app.ISecurityPageController
        public void onSecurityPageFlagChanged(boolean isSecurity) throws RemoteException {
        }

        @Override // com.oplus.app.ISecurityPageController
        public void onSecurityPageFlagChangedForDisplay(boolean isSecurity, int displayId) throws RemoteException {
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements ISecurityPageController {
        static final int TRANSACTION_onSecurityPageFlagChanged = 1;
        static final int TRANSACTION_onSecurityPageFlagChangedForDisplay = 2;

        public Stub() {
            attachInterface(this, ISecurityPageController.DESCRIPTOR);
        }

        public static ISecurityPageController asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(ISecurityPageController.DESCRIPTOR);
            if (iin != null && (iin instanceof ISecurityPageController)) {
                return (ISecurityPageController) iin;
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
                    return "onSecurityPageFlagChanged";
                case 2:
                    return "onSecurityPageFlagChangedForDisplay";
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
                data.enforceInterface(ISecurityPageController.DESCRIPTOR);
            }
            if (code == 1598968902) {
                reply.writeString(ISecurityPageController.DESCRIPTOR);
                return true;
            }
            switch (code) {
                case 1:
                    boolean _arg0 = data.readBoolean();
                    data.enforceNoDataAvail();
                    onSecurityPageFlagChanged(_arg0);
                    return true;
                case 2:
                    boolean _arg02 = data.readBoolean();
                    int _arg1 = data.readInt();
                    data.enforceNoDataAvail();
                    onSecurityPageFlagChangedForDisplay(_arg02, _arg1);
                    return true;
                default:
                    return super.onTransact(code, data, reply, flags);
            }
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISecurityPageController {
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return ISecurityPageController.DESCRIPTOR;
            }

            @Override // com.oplus.app.ISecurityPageController
            public void onSecurityPageFlagChanged(boolean isSecurity) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISecurityPageController.DESCRIPTOR);
                    _data.writeBoolean(isSecurity);
                    this.mRemote.transact(1, _data, null, 1);
                } finally {
                    _data.recycle();
                }
            }

            @Override // com.oplus.app.ISecurityPageController
            public void onSecurityPageFlagChangedForDisplay(boolean isSecurity, int displayId) throws RemoteException {
                Parcel _data = Parcel.obtain(asBinder());
                try {
                    _data.writeInterfaceToken(ISecurityPageController.DESCRIPTOR);
                    _data.writeBoolean(isSecurity);
                    _data.writeInt(displayId);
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
