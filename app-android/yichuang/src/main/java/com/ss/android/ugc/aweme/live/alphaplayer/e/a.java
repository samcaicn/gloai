package com.ss.android.ugc.aweme.live.alphaplayer.e;

import android.graphics.SurfaceTexture;
import android.opengl.GLSurfaceView;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.c.a;
import com.ss.android.ugc.aweme.live.alphaplayer.d;
import java.util.List;

/* compiled from: IRender.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public interface a extends SurfaceTexture.OnFrameAvailableListener, GLSurfaceView.Renderer, d.m {

    /* compiled from: IRender.java */
    /* renamed from: com.ss.android.ugc.aweme.live.alphaplayer.e.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public interface InterfaceC0014a {
        void a();

        void a(Surface surface);

        int b();
    }

    void a();

    void a(float f2, float f3, float f4, float f5);

    void a(a.b bVar);

    void a(InterfaceC0014a interfaceC0014a);

    void a(List<com.ss.android.ugc.aweme.live.alphaplayer.c.b> list);

    void b();
}
