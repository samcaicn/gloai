package com.tencent.liteav.beauty.a;

import android.graphics.SurfaceTexture;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a implements SurfaceTexture.OnFrameAvailableListener {
    public Thread a;
    public volatile boolean b;
    public InterfaceC0017a c;
    private volatile boolean d;

    /* renamed from: com.tencent.liteav.beauty.a.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0017a {
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public final void onFrameAvailable(SurfaceTexture surfaceTexture) {
        this.d = true;
    }
}
