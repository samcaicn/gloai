package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.videobase.frame.PixelFrame;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public interface VideoRenderListener {
    void onFocusAtPoint(int i, int i2, int i3, int i4);

    void onRenderFirstFrameOnView(int i, int i2);

    void onRenderFrame(PixelFrame pixelFrame);

    void onRenderTargetSizeChanged(int i, int i2);

    void onZoom(float f);
}
