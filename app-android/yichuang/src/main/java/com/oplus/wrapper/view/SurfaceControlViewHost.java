package com.oplus.wrapper.view;

import android.content.Context;
import android.os.IBinder;
import android.view.WindowManager;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_26_039.dex */
public class SurfaceControlViewHost {
    private final android.view.SurfaceControlViewHost mSurfaceControlViewHost;

    public SurfaceControlViewHost(Context context, android.view.Display display, WindowlessWindowManager windowlessWindowManager, String callsite) {
        this.mSurfaceControlViewHost = new android.view.SurfaceControlViewHost(context, display, windowlessWindowManager.getWindowlessWindowManager(), callsite);
    }

    public SurfaceControlViewHost(Context context, android.view.Display display, IBinder hostToken) {
        this.mSurfaceControlViewHost = new android.view.SurfaceControlViewHost(context, display, hostToken);
    }

    public void release() {
        this.mSurfaceControlViewHost.release();
    }

    public void setView(android.view.View view, WindowManager.LayoutParams attrs) {
        this.mSurfaceControlViewHost.setView(view, attrs);
    }
}
