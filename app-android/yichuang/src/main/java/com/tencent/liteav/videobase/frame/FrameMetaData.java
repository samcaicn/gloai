package com.tencent.liteav.videobase.frame;

import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.n;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.utils.Rotation;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class FrameMetaData {
    private final a mCaptureMirror;
    private final n mCaptureRealFrameSize;
    private Rotation mCaptureRotation;
    private final a mEncodeMirror;
    private Rotation mEncodeRotation;
    private final n mEncodeSize;
    private boolean mIsFrontCamera;
    private final a mPreprocessorMirror;
    private Rotation mPreprocessorRotation;
    private GLConstants.GLScaleType mPreprocessorScaleType;
    private final a mRenderMirror;
    private Rotation mRenderRotation;
    private final n mRenderSize;

    @CalledByNative
    public FrameMetaData() {
        Rotation rotation = Rotation.NORMAL;
        this.mCaptureRotation = rotation;
        byte b = 0;
        this.mIsFrontCamera = false;
        this.mPreprocessorRotation = rotation;
        this.mPreprocessorScaleType = GLConstants.GLScaleType.CENTER_CROP;
        this.mRenderRotation = rotation;
        this.mEncodeRotation = rotation;
        this.mCaptureMirror = new a(b);
        this.mCaptureRealFrameSize = new n();
        this.mPreprocessorMirror = new a(b);
        this.mRenderMirror = new a(b);
        this.mRenderSize = new n();
        this.mEncodeMirror = new a(b);
        this.mEncodeSize = new n();
    }

    public n getCaptureRealSize() {
        return this.mCaptureRealFrameSize;
    }

    @CalledByNative
    public int getCaptureRotation() {
        return this.mCaptureRotation.mValue;
    }

    public Rotation getEncodeRotation() {
        return this.mEncodeRotation;
    }

    public n getEncodeSize() {
        return this.mEncodeSize;
    }

    public Rotation getPreprocessorRotation() {
        return this.mPreprocessorRotation;
    }

    public GLConstants.GLScaleType getPreprocessorScaleType() {
        return this.mPreprocessorScaleType;
    }

    public Rotation getRenderRotation() {
        return this.mRenderRotation;
    }

    public n getRenderSize() {
        return this.mRenderSize;
    }

    @CalledByNative
    public boolean isCaptureMirrorHorizontal() {
        return this.mCaptureMirror.a;
    }

    @CalledByNative
    public boolean isCaptureMirrorVertical() {
        return this.mCaptureMirror.b;
    }

    public boolean isEncodeMirrorHorizontal() {
        return this.mEncodeMirror.a;
    }

    public boolean isEncodeMirrorVertical() {
        return this.mEncodeMirror.b;
    }

    @CalledByNative
    public boolean isFrontCamera() {
        return this.mIsFrontCamera;
    }

    public boolean isPreprocessorMirrorHorizontal() {
        return this.mPreprocessorMirror.a;
    }

    public boolean isPreprocessorMirrorVertical() {
        return this.mPreprocessorMirror.b;
    }

    public boolean isRenderMirrorHorizontal() {
        return this.mRenderMirror.a;
    }

    public boolean isRenderMirrorVertical() {
        return this.mRenderMirror.b;
    }

    @CalledByNative
    public void setCaptureMetaData(boolean z, boolean z2, int i, boolean z3, int i2, int i3) {
        a aVar = this.mCaptureMirror;
        aVar.a = z;
        aVar.b = z2;
        this.mCaptureRotation = Rotation.a(i);
        this.mIsFrontCamera = z3;
        n nVar = this.mCaptureRealFrameSize;
        nVar.a = i2;
        nVar.b = i3;
    }

    @CalledByNative
    public void setEncodeMetaData(boolean z, boolean z2, int i, int i2, int i3) {
        a aVar = this.mEncodeMirror;
        aVar.a = z;
        aVar.b = z2;
        this.mEncodeRotation = Rotation.a(i);
        n nVar = this.mEncodeSize;
        nVar.a = i2;
        nVar.b = i3;
    }

    @CalledByNative
    public void setPreprocessorMetaData(boolean z, boolean z2, int i, int i2) {
        a aVar = this.mPreprocessorMirror;
        aVar.a = z;
        aVar.b = z2;
        this.mPreprocessorRotation = Rotation.a(i);
        this.mPreprocessorScaleType = GLConstants.GLScaleType.a(i2);
    }

    @CalledByNative
    public void setRenderMetaData(boolean z, boolean z2, int i, int i2, int i3) {
        a aVar = this.mRenderMirror;
        aVar.a = z;
        aVar.b = z2;
        this.mRenderRotation = Rotation.a(i);
        n nVar = this.mRenderSize;
        nVar.a = i2;
        nVar.b = i3;
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class a {
        public boolean a;
        public boolean b;

        private a() {
            this.a = false;
            this.b = false;
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }
}
