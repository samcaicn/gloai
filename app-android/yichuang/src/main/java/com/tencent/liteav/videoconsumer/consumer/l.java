package com.tencent.liteav.videoconsumer.consumer;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videoconsumer.renderer.VideoRenderInterface;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final /* synthetic */ class l implements Runnable {
    private final j a;
    private final Rotation b;

    private l(j jVar, Rotation rotation) {
        this.a = jVar;
        this.b = rotation;
    }

    public static Runnable a(j jVar, Rotation rotation) {
        return new l(jVar, rotation);
    }

    @Override // java.lang.Runnable
    public final void run() {
        j jVar = this.a;
        Rotation rotation = this.b;
        LiteavLog.i(jVar.a, "setRenderRotation: ".concat(String.valueOf(rotation)));
        jVar.k = rotation;
        for (VideoRenderInterface videoRenderInterface : jVar.a()) {
            if (videoRenderInterface != null) {
                videoRenderInterface.setRenderRotation(jVar.k);
            }
        }
    }
}
