package com.tencent.liteav.videoproducer2;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class FrameTransformerProxy {
    private final FrameTransformer a;

    @CalledByNative
    public FrameTransformerProxy(GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType, long j) {
        this.a = new FrameTransformer(pixelFormatType, pixelBufferType, j);
    }

    @CalledByNative
    private static GLConstants.PixelBufferType createPixelBufferType(int i) {
        return GLConstants.PixelBufferType.a(i);
    }

    @CalledByNative
    private static GLConstants.PixelFormatType createPixelFormatType(int i) {
        return GLConstants.PixelFormatType.a(i);
    }

    @CalledByNative
    private static Rotation createRotation(int i) {
        return Rotation.a(i);
    }

    @CalledByNative
    public void release() {
        this.a.release();
    }

    @CalledByNative
    public void renderFrame(PixelFrame pixelFrame) {
        this.a.renderFrame(pixelFrame);
    }

    @CalledByNative
    public void setHorizontalMirror(boolean z) {
        this.a.setHorizontalMirror(z);
    }

    @CalledByNative
    public void setRenderRotation(Rotation rotation) {
        this.a.setRenderRotation(rotation);
    }

    @CalledByNative
    public void setVerticalMirror(boolean z) {
        this.a.setVerticalMirror(z);
    }
}
