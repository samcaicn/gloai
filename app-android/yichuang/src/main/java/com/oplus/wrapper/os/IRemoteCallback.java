package com.oplus.wrapper.os;

import android.os.IBinder;
import android.os.IInterface;
import android.os.IRemoteCallback;
import android.os.RemoteException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IRemoteCallback {
    void sendResult(android.os.Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IRemoteCallback {
        private final android.os.IRemoteCallback mTarget = new IRemoteCallback.Stub() { // from class: com.oplus.wrapper.os.IRemoteCallback.Stub.1
            public void sendResult(android.os.Bundle bundle) throws RemoteException {
                Stub.this.sendResult(bundle);
            }
        };

        public static IRemoteCallback asInterface(IBinder obj) {
            return new Proxy(IRemoteCallback.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IRemoteCallback {
            private final android.os.IRemoteCallback mTarget;

            Proxy(android.os.IRemoteCallback target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.os.IRemoteCallback
            public void sendResult(android.os.Bundle data) throws RemoteException {
                this.mTarget.sendResult(data);
            }
        }
    }
}
