package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class ac implements Runnable {
    private final j a;
    private final boolean b;

    private ac(j jVar, boolean z) {
        this.a = jVar;
        this.b = z;
    }

    public static Runnable a(j jVar, boolean z) {
        return new ac(jVar, z);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        boolean z = this.b;
        LiteavLog.i(jVar.a, "setRenderMirrorEnabled: ".concat(String.valueOf(z)));
        jVar.l = z;
        for (VideoRenderInterface videoRenderInterface : jVar.a()) {
            if (videoRenderInterface != null) {
                videoRenderInterface.setHorizontalMirror(jVar.l);
            }
        }
    }
}
