package com.oplus.wrapper.os;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.android.internal.os.IResultReceiver;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IResultReceiver {
    void send(int i, android.os.Bundle bundle) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IResultReceiver {
        private final com.android.internal.os.IResultReceiver mTarget = new IResultReceiver.Stub() { // from class: com.oplus.wrapper.os.IResultReceiver.Stub.1
            public void send(int resultCode, android.os.Bundle resultData) throws RemoteException {
                Stub.this.send(resultCode, resultData);
            }
        };

        public static IResultReceiver asInterface(IBinder obj) {
            return new Proxy(IResultReceiver.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IResultReceiver {
            private final com.android.internal.os.IResultReceiver mTarget;

            Proxy(com.android.internal.os.IResultReceiver target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.os.IResultReceiver
            public void send(int resultCode, android.os.Bundle resultData) throws RemoteException {
                this.mTarget.send(resultCode, resultData);
            }
        }
    }
}
