package com.tencent.liteav.videoproducer.capture;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.annotation.NonNull;
import com.tencent.liteav.base.annotations.CalledByNative;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.TimeUtil;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.OpenGlUtils;

@JNINamespace("liteav::video")
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public class VirtualCameraPixelFrameCreator {
    private static final String TAG = "VirtualCameraPixelFrameCreator";
    private com.tencent.liteav.videobase.b.e mEGLCore;
    private com.tencent.liteav.videobase.frame.e mGLTexturePool;

    @CalledByNative
    public VirtualCameraPixelFrameCreator(Object obj) {
        initGLComponents(obj);
    }

    private void initGLComponents(Object obj) {
        com.tencent.liteav.videobase.b.e eVar = new com.tencent.liteav.videobase.b.e();
        this.mEGLCore = eVar;
        try {
            eVar.a(obj, null, 128, 128);
            this.mEGLCore.a();
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e(TAG, "initializeEGL failed.", e);
            this.mEGLCore = null;
        }
        if (this.mEGLCore != null) {
            this.mGLTexturePool = new com.tencent.liteav.videobase.frame.e();
        }
    }

    @CalledByNative
    private void release() {
        uninitGLComponents();
    }

    private void uninitGLComponents() {
        com.tencent.liteav.videobase.b.e eVar = this.mEGLCore;
        if (eVar == null) {
            return;
        }
        try {
            eVar.a();
            com.tencent.liteav.videobase.frame.e eVar2 = this.mGLTexturePool;
            if (eVar2 != null) {
                eVar2.b();
                this.mGLTexturePool = null;
            }
        } catch (com.tencent.liteav.videobase.b.g e) {
            LiteavLog.e(TAG, "EGLCore destroy failed.", e);
        }
        com.tencent.liteav.videobase.b.e.a(this.mEGLCore);
        this.mEGLCore = null;
    }

    @CalledByNative
    public PixelFrame createPixelFrame(Bitmap bitmap, int i, int i2) {
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
            new Canvas(bitmap).drawARGB(255, 0, 0, 0);
        }
        com.tencent.liteav.videobase.frame.d a = this.mGLTexturePool.a(bitmap.getWidth(), bitmap.getHeight());
        OpenGlUtils.loadTexture(bitmap, a.a(), false);
        PixelFrame a2 = a.a(this.mEGLCore.c());
        a2.setTimestamp(TimeUtil.a());
        a.release();
        return a2;
    }

    @CalledByNative
    public void releasePixelFrame(@NonNull PixelFrame pixelFrame) {
        com.tencent.liteav.videobase.b.e eVar = this.mEGLCore;
        if (eVar != null) {
            try {
                eVar.a();
            } catch (com.tencent.liteav.videobase.b.g e) {
                LiteavLog.e(TAG, "EGLCore make current failed.", e);
            }
        }
        pixelFrame.release();
    }
}
