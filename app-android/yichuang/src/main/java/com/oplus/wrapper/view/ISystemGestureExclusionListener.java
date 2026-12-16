package com.oplus.wrapper.view;

import android.graphics.Region;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.view.ISystemGestureExclusionListener;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public interface ISystemGestureExclusionListener {
    void onSystemGestureExclusionChanged(int i, Region region, Region region2) throws RemoteException;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
    public static abstract class Stub implements IInterface, ISystemGestureExclusionListener {
        private final android.view.ISystemGestureExclusionListener mTarget = new ISystemGestureExclusionListener.Stub() { // from class: com.oplus.wrapper.view.ISystemGestureExclusionListener.Stub.1
            public void onSystemGestureExclusionChanged(int i, Region region, Region region1) throws RemoteException {
                Stub.this.onSystemGestureExclusionChanged(i, region, region1);
            }
        };

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.mTarget.asBinder();
        }

        public static ISystemGestureExclusionListener asInterface(IBinder obj) {
            return new Proxy(ISystemGestureExclusionListener.Stub.asInterface(obj));
        }

        /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
        private static class Proxy implements ISystemGestureExclusionListener {
            private final android.view.ISystemGestureExclusionListener mTarget;

            Proxy(android.view.ISystemGestureExclusionListener iSystemGestureExclusionListener) {
                this.mTarget = iSystemGestureExclusionListener;
            }

            @Override // com.oplus.wrapper.view.ISystemGestureExclusionListener
            public void onSystemGestureExclusionChanged(int displayId, Region systemGestureExclusion, Region systemGestureExclusionUnrestricted) throws RemoteException {
                this.mTarget.onSystemGestureExclusionChanged(displayId, systemGestureExclusion, systemGestureExclusionUnrestricted);
            }
        }
    }
}
