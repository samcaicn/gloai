package android.os.olc;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IOlcService extends IInterface {
    public static final String DESCRIPTOR = "android.os.olc.IOlcService";

    int raiseException(ExceptionInfo exceptionInfo) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static class Default implements IOlcService {
        @Override // android.os.olc.IOlcService
        public int raiseException(ExceptionInfo exp) throws RemoteException {
            return 0;
        }

        @Override // android.os.olc.IOlcService
        public int sendEvent(Bundle data) throws RemoteException {
            return 0;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return null;
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub extends Binder implements IOlcService {
        static final int TRANSACTION_RAISEEXCEPTION = 1;
        static final int TRANSACTION_SENDEVENT = 2;

        public Stub() {
            attachInterface(this, IOlcService.DESCRIPTOR);
        }

        public static boolean setDefaultImpl(IOlcService impl) {
            if (Proxy.sDefaultImpl != null) {
                throw new IllegalStateException("setDefaultImpl() called twice");
            }
            if (impl != null) {
                Proxy.sDefaultImpl = impl;
                return true;
            }
            return false;
        }

        public static IOlcService getDefaultImpl() {
            return Proxy.sDefaultImpl;
        }

        public static IOlcService asInterface(IBinder obj) {
            if (obj == null) {
                return null;
            }
            IInterface iin = obj.queryLocalInterface(IOlcService.DESCRIPTOR);
            if (iin != null && (iin instanceof IOlcService)) {
                return (IOlcService) iin;
            }
            return new Proxy(obj);
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int code, Parcel data, Parcel reply, int flags) throws RemoteException {
            switch (code) {
                case 1598968902:
                    reply.writeString(IOlcService.DESCRIPTOR);
                    return true;
                default:
                    switch (code) {
                        case 1:
                            data.enforceInterface(IOlcService.DESCRIPTOR);
                            ExceptionInfo info = null;
                            if (data.readInt() != 0) {
                                ExceptionInfo info2 = ExceptionInfo.CREATOR.createFromParcel(data);
                                info = info2;
                            }
                            int result = raiseException(info);
                            reply.writeNoException();
                            reply.writeInt(result);
                            return true;
                        case 2:
                            data.enforceInterface(IOlcService.DESCRIPTOR);
                            Bundle bundle = null;
                            if (data.readInt() != 0) {
                                bundle = (Bundle) Bundle.CREATOR.createFromParcel(data);
                            }
                            int result2 = sendEvent(bundle);
                            reply.writeNoException();
                            reply.writeInt(result2);
                            return true;
                        default:
                            return super.onTransact(code, data, reply, flags);
                    }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        public static class Proxy implements IOlcService {
            static IOlcService sDefaultImpl;
            private IBinder mRemote;

            Proxy(IBinder remote) {
                this.mRemote = remote;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.mRemote;
            }

            public String getInterfaceDescriptor() {
                return IOlcService.DESCRIPTOR;
            }

            @Override // android.os.olc.IOlcService
            public int raiseException(ExceptionInfo exp) throws RemoteException {
                Parcel data = Parcel.obtain();
                Parcel reply = Parcel.obtain();
                try {
                    data.writeInterfaceToken(IOlcService.DESCRIPTOR);
                    if (exp != null) {
                        data.writeInt(1);
                        exp.writeToParcel(data, 0);
                    } else {
                        data.writeInt(0);
                    }
                    boolean status = this.mRemote.transact(1, data, reply, 0);
                    if (!status && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().raiseException(exp);
                    }
                    reply.readException();
                    int result = reply.readInt();
                    return result;
                } finally {
                    reply.recycle();
                    data.recycle();
                }
            }

            @Override // android.os.olc.IOlcService
            public int sendEvent(Bundle bundleData) throws RemoteException {
                Parcel data = Parcel.obtain();
                Parcel reply = Parcel.obtain();
                try {
                    data.writeInterfaceToken(IOlcService.DESCRIPTOR);
                    if (bundleData != null) {
                        data.writeInt(1);
                        bundleData.writeToParcel(data, 0);
                    } else {
                        data.writeInt(0);
                    }
                    boolean status = this.mRemote.transact(2, data, reply, 0);
                    if (!status && Stub.getDefaultImpl() != null) {
                        return Stub.getDefaultImpl().sendEvent(bundleData);
                    }
                    reply.readException();
                    int result = reply.readInt();
                    return result;
                } finally {
                    reply.recycle();
                    data.recycle();
                }
            }
        }
    }

    default int sendEvent(Bundle data) throws RemoteException {
        Log.d(DESCRIPTOR, "calling OLC sendEvent  process ..... ");
        return -1;
    }
}
