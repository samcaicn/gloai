package com.oplus.wrapper.service.attention;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.service.attention.IProximityUpdateCallback;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IProximityUpdateCallback {
    void onProximityUpdate(double d) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IProximityUpdateCallback {
        private final android.service.attention.IProximityUpdateCallback mTarget = new IProximityUpdateCallback.Stub() { // from class: com.oplus.wrapper.service.attention.IProximityUpdateCallback.Stub.1
            public void onProximityUpdate(double distance) throws RemoteException {
                Stub.this.onProximityUpdate(distance);
            }
        };

        public static IProximityUpdateCallback asInterface(IBinder obj) {
            return new Proxy(IProximityUpdateCallback.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IProximityUpdateCallback {
            private final android.service.attention.IProximityUpdateCallback mTarget;

            Proxy(android.service.attention.IProximityUpdateCallback target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.service.attention.IProximityUpdateCallback
            public void onProximityUpdate(double distance) throws RemoteException {
                this.mTarget.onProximityUpdate(distance);
            }
        }
    }
}
