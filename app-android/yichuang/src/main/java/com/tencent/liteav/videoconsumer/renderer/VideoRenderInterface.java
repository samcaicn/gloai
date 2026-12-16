package com.tencent.liteav.videoconsumer.renderer;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.base.TakeSnapshotListener;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.DisplayTarget;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public abstract class VideoRenderInterface {
    @CalledByNative
    public static VideoRenderInterface create(CustomHandler customHandler) {
        return new com.tencent.liteav.b.a(customHandler.getLooper());
    }

    @CalledByNative
    public static Rotation createRotation(int i) {
        return Rotation.a(i);
    }

    @CalledByNative
    public static GLConstants.GLScaleType createScaleType(int i) {
        return GLConstants.GLScaleType.a(i);
    }

    @CalledByNative
    public abstract void enableTapToFocusGesture(boolean z);

    @CalledByNative
    public abstract void enableZoomGesture(boolean z);

    @CalledByNative
    public abstract void renderFrame(PixelFrame pixelFrame);

    @CalledByNative
    public abstract void setDisplayView(DisplayTarget displayTarget, boolean z);

    @CalledByNative
    public abstract void setHorizontalMirror(boolean z);

    @CalledByNative
    public abstract void setRenderRotation(Rotation rotation);

    @CalledByNative
    public abstract void setScaleType(GLConstants.GLScaleType gLScaleType);

    @CalledByNative
    public abstract void setVerticalMirror(boolean z);

    @CalledByNative
    public abstract void start(VideoRenderListener videoRenderListener);

    @CalledByNative
    public abstract void stop(boolean z);

    @CalledByNative
    public abstract void takeSnapshot(TakeSnapshotListener takeSnapshotListener);
}
