package com.oplus.wrapper.service.attention;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.service.attention.IAttentionCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAttentionCallback {
    void onFailure(int i) throws RemoteException;

    void onSuccess(int i, long j) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IAttentionCallback {
        private final android.service.attention.IAttentionCallback mTarget = new IAttentionCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IAttentionCallback.Stub.1
            public void onSuccess(int result, long timestamp) throws RemoteException {
                Stub.this.onSuccess(result, timestamp);
            }

            public void onFailure(int error) throws RemoteException {
                Stub.this.onFailure(error);
            }
        };

        public static IAttentionCallback asInterface(IBinder obj) {
            return new Proxy(IAttentionCallback.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IAttentionCallback {
            private final android.service.attention.IAttentionCallback mTarget;

            Proxy(android.service.attention.IAttentionCallback target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionCallback
            public void onSuccess(int result, long timestamp) throws RemoteException {
                this.mTarget.onSuccess(result, timestamp);
            }

            @Override // com.oplus.wrapper.service.attention.IAttentionCallback
            public void onFailure(int error) throws RemoteException {
                this.mTarget.onFailure(error);
            }
        }
    }
}
