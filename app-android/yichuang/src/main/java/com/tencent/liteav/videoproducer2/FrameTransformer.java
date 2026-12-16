package com.tencent.liteav.videoproducer2;

import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.b.a;
import com.tencent.liteav.base.util.CommonUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.b.g;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.FrameMetaData;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.frame.d;
import com.tencent.liteav.videobase.frame.j;
import com.tencent.liteav.videobase.utils.Rotation;
import com.tencent.liteav.videobase.videobase.e;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class FrameTransformer implements e.a {
    private static final String TAG = "FrameTransformer";
    private com.tencent.liteav.videobase.frame.e mGLTexturePool;
    private long mNativeHandler;
    private final GLConstants.PixelBufferType mPixelBufferType;
    private final GLConstants.PixelFormatType mPixelFormatType;
    private j mPixelFrameRender;
    private e mVideoFrameConverter;
    private final a mPrintLogThrottler = new a(3000);
    private com.tencent.liteav.videobase.b.e mEGLCore = null;
    private int mWidth = 0;
    private int mHeight = 0;
    private Rotation mRenderRotation = Rotation.NORMAL;
    private boolean mIsHorizontalMirror = false;
    private boolean mIsVerticalMirror = false;

    public FrameTransformer(GLConstants.PixelFormatType pixelFormatType, GLConstants.PixelBufferType pixelBufferType, long j) {
        this.mPixelFormatType = pixelFormatType;
        this.mPixelBufferType = pixelBufferType;
        this.mNativeHandler = j;
    }

    private void applyRenderParams(PixelFrame pixelFrame) {
        FrameMetaData metaData = pixelFrame.getMetaData();
        if (metaData != null) {
            this.mRenderRotation = metaData.getRenderRotation();
            this.mIsHorizontalMirror = metaData.isRenderMirrorHorizontal();
            this.mIsVerticalMirror = metaData.isRenderMirrorVertical();
        }
        pixelFrame.setRotation(Rotation.a((pixelFrame.getRotation().mValue + this.mRenderRotation.mValue) % 360));
        if (this.mIsHorizontalMirror) {
            pixelFrame.setMirrorHorizontal(!pixelFrame.isMirrorHorizontal());
        }
        if (this.mIsVerticalMirror) {
            pixelFrame.setMirrorVertical(!pixelFrame.isMirrorVertical());
        }
        Rotation rotation = this.mRenderRotation;
        if (rotation == Rotation.ROTATION_90 || rotation == Rotation.ROTATION_270) {
            pixelFrame.swapWidthHeight();
        }
    }

    private void destroyTransformer() {
        e eVar = this.mVideoFrameConverter;
        if (eVar != null) {
            eVar.a(0, this);
            this.mVideoFrameConverter.a();
            this.mVideoFrameConverter = null;
        }
    }

    private void initTransformer() {
        if (this.mVideoFrameConverter == null) {
            e eVar = new e();
            this.mVideoFrameConverter = eVar;
            eVar.a(new com.tencent.liteav.videobase.videobase.a(this.mWidth, this.mHeight), this.mPixelBufferType, this.mPixelFormatType, 0, this);
            this.mVideoFrameConverter.a(this.mGLTexturePool);
        }
    }

    private void initializeEGL(int i, int i2, Object obj) {
        if (this.mEGLCore != null) {
            LiteavLog.w(TAG, "egl is initialized!");
            return;
        }
        try {
            LiteavLog.i(TAG, "egl init %d*%d", Integer.valueOf(i), Integer.valueOf(i2));
            com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
            this.mEGLCore = eVar;
            eVar.a(obj, null, i, i2);
            this.mEGLCore.a();
        } catch (g e) {
            if (this.mPrintLogThrottler.a()) {
                LiteavLog.e(TAG, "egl initialize failed.", e);
            }
            this.mEGLCore = null;
        }
        if (this.mEGLCore != null) {
            if (this.mPixelFrameRender == null) {
                this.mPixelFrameRender = new j(i, i2);
            }
            this.mGLTexturePool = new com.tencent.liteav.videobase.frame.e();
            initTransformer();
        }
    }

    private boolean isNeedRecreateEGL(@NonNull PixelFrame pixelFrame) {
        if (this.mEGLCore != null && pixelFrame.getWidth() == this.mWidth && pixelFrame.getHeight() == this.mHeight) {
            return (pixelFrame.getGLContext() == null || CommonUtil.equals(pixelFrame.getGLContext(), this.mEGLCore.a)) ? false : true;
        }
        return true;
    }

    private native void nativeOnFrameConverted(long j, PixelFrame pixelFrame);

    private void uninitializedEGL() {
        com.tencent.liteav.videobase.b.e eVar = this.mEGLCore;
        if (eVar == null) {
            return;
        }
        try {
            eVar.a();
        } catch (g e) {
            if (this.mPrintLogThrottler.a()) {
                LiteavLog.e(TAG, "uninitializedEGL makeCurrent error " + e.toString());
            }
        }
        LiteavLog.i(TAG, "egl uninitializedEGL");
        j jVar = this.mPixelFrameRender;
        if (jVar != null) {
            jVar.a();
            this.mPixelFrameRender = null;
        }
        com.tencent.liteav.videobase.frame.e eVar2 = this.mGLTexturePool;
        if (eVar2 != null) {
            eVar2.a();
            this.mGLTexturePool.b();
            this.mGLTexturePool = null;
        }
        destroyTransformer();
        com.tencent.liteav.videobase.b.e.a(this.mEGLCore);
        this.mEGLCore = null;
    }

    @Override // com.tencent.liteav.videobase.videobase.e.a
    public void onFrameConverted(int i, PixelFrame pixelFrame) {
        long j = this.mNativeHandler;
        if (j != 0) {
            nativeOnFrameConverted(j, pixelFrame);
        }
    }

    public void release() {
        LiteavLog.i(TAG, "release");
        if (this.mNativeHandler == 0) {
            return;
        }
        this.mNativeHandler = 0L;
        uninitializedEGL();
    }

    public void renderFrame(PixelFrame pixelFrame) {
        PixelFrame pixelFrame2 = new PixelFrame(pixelFrame);
        applyRenderParams(pixelFrame2);
        if (isNeedRecreateEGL(pixelFrame2)) {
            if (this.mWidth != pixelFrame2.getWidth() || this.mHeight != pixelFrame2.getHeight()) {
                this.mWidth = pixelFrame2.getWidth();
                this.mHeight = pixelFrame2.getHeight();
            }
            uninitializedEGL();
            initializeEGL(this.mWidth, this.mHeight, pixelFrame2.getGLContext());
        }
        com.tencent.liteav.videobase.b.e eVar = this.mEGLCore;
        if (eVar == null) {
            return;
        }
        try {
            eVar.a();
        } catch (g e) {
            if (this.mPrintLogThrottler.a()) {
                LiteavLog.e(TAG, "customRenderFrame makeCurrent error " + e.toString());
            }
        }
        d a = this.mGLTexturePool.a(this.mWidth, this.mHeight);
        j jVar = this.mPixelFrameRender;
        if (jVar != null) {
            jVar.a(pixelFrame2, GLConstants.GLScaleType.CENTER_CROP, a);
        }
        e eVar2 = this.mVideoFrameConverter;
        if (eVar2 != null) {
            eVar2.a(pixelFrame2.getTimestamp(), a);
        }
        a.release();
    }

    public void setHorizontalMirror(boolean z) {
        if (this.mIsHorizontalMirror != z) {
            LiteavLog.i(TAG, "setHorizontalMirror ".concat(String.valueOf(z)));
        }
        this.mIsHorizontalMirror = z;
    }

    public void setRenderRotation(Rotation rotation) {
        if (this.mRenderRotation != rotation) {
            LiteavLog.i(TAG, "setRenderRotation ".concat(String.valueOf(rotation)));
        }
        this.mRenderRotation = rotation;
    }

    public void setVerticalMirror(boolean z) {
        if (this.mIsVerticalMirror != z) {
            LiteavLog.i(TAG, "setVerticalMirror ".concat(String.valueOf(z)));
        }
        this.mIsVerticalMirror = z;
    }
}
