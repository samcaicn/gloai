package com.oplus.wrapper.view;

import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.IAppTransitionAnimationSpecsFuture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface IAppTransitionAnimationSpecsFuture {
    AppTransitionAnimationSpec[] get() throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, IAppTransitionAnimationSpecsFuture {
        private final android.view.IAppTransitionAnimationSpecsFuture mTarget = new IAppTransitionAnimationSpecsFuture.Stub() { // from class: com.oplus.wrapper.view.IAppTransitionAnimationSpecsFuture.Stub.1
            public android.view.AppTransitionAnimationSpec[] get() throws RemoteException {
                return AppTransitionAnimationSpec.getInternalAppTransitionAnimationSpecs(Stub.this.get());
            }
        };

        public static IAppTransitionAnimationSpecsFuture asInterface(IBinder obj) {
            return new Proxy(IAppTransitionAnimationSpecsFuture.Stub.asInterface(obj));
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements IAppTransitionAnimationSpecsFuture {
            private final android.view.IAppTransitionAnimationSpecsFuture mTarget;

            Proxy(android.view.IAppTransitionAnimationSpecsFuture target) {
                this.mTarget = target;
            }

            @Override // com.oplus.wrapper.view.IAppTransitionAnimationSpecsFuture
            public AppTransitionAnimationSpec[] get() throws RemoteException {
                return AppTransitionAnimationSpec.getWrapperAppTransitionAnimationSpecs(this.mTarget.get());
            }
        }
    }
}
