package com.tencent.liteav.videoconsumer.renderer;

import androidx.annotation.NonNull;
import com.tencent.liteav.videobase.utils.g;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videoconsumer.renderer.f;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class g implements g.a {
    public final IVideoReporter a;
    public int c = 0;
    public int d = 0;
    public f e = new f(new f.a() { // from class: com.tencent.liteav.videoconsumer.renderer.g.1
        @Override // com.tencent.liteav.videoconsumer.renderer.f.a
        public final void a(long j) {
            g.this.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_REEZE, Long.valueOf(j));
        }
    });
    public boolean f = false;
    public final com.tencent.liteav.videobase.utils.g b = new com.tencent.liteav.videobase.utils.g("VideoRenderer", 1000, this);

    public g(@NonNull IVideoReporter iVideoReporter) {
        this.a = iVideoReporter;
    }

    public final void a() {
        this.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_FRAME, 0);
        this.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_RESET_FREEZE_TIME, 0);
    }

    @Override // com.tencent.liteav.videobase.utils.g.a
    public final void a(double d) {
        this.a.updateStatus(com.tencent.liteav.videobase.videobase.j.STATUS_VIDEO_RENDER_AVARAGE_FPS, Double.valueOf(d));
    }
}
