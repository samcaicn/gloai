package com.tencent.liteav.videobase.utils;

import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.frame.PixelFrame;
import java.util.ArrayList;
import java.util.concurrent.BlockingDeque;
import java.util.concurrent.LinkedBlockingDeque;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class c implements i {
    private final BlockingDeque<PixelFrame> a = new LinkedBlockingDeque(2);

    @Override // com.tencent.liteav.videobase.utils.i
    public final PixelFrame a() {
        return this.a.poll();
    }

    @Override // com.tencent.liteav.videobase.utils.i
    public final void b() {
        ArrayList arrayList = new ArrayList();
        this.a.drainTo(arrayList);
        PixelFrame.releasePixelFrames(arrayList);
    }

    @Override // com.tencent.liteav.videobase.utils.i
    public final void a(PixelFrame pixelFrame) {
        pixelFrame.retain();
        try {
            this.a.put(pixelFrame);
        } catch (InterruptedException e) {
            LiteavLog.e("BlockingFrameQueue", "push frame failed with exception", e);
        }
    }
}
