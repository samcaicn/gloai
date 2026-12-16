package com.tencent.liteav.videoproducer.capture;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.base.util.TimeUtil;
import com.tencent.liteav.base.util.s;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.frame.PixelFrame;
import com.tencent.liteav.videobase.utils.OpenGlUtils;
import com.tencent.liteav.videobase.videobase.IVideoReporter;
import com.tencent.liteav.videobase.videobase.i;
import com.tencent.liteav.videoproducer.capture.CaptureSourceInterface;
import java.util.Locale;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class VirtualCamera extends at {
    private PixelFrame f;
    private com.tencent.liteav.base.util.s g;
    private VirtualCameraParams h;
    private boolean i;
    private boolean j;
    private final s.a k;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public static class VirtualCameraParams extends CaptureSourceInterface.CaptureParams {
        public Bitmap a;

        public VirtualCameraParams() {
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureParams
        public boolean equals(@Nullable Object obj) {
            if (obj instanceof VirtualCameraParams) {
                return super.equals(obj) && com.tencent.liteav.base.util.h.a(this.a, ((VirtualCameraParams) obj).a);
            }
            return false;
        }

        @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface.CaptureParams
        @NonNull
        public String toString() {
            Locale locale = Locale.ENGLISH;
            Object[] objArr = new Object[4];
            objArr[0] = super.toString();
            objArr[1] = Boolean.valueOf(this.a != null);
            Bitmap bitmap = this.a;
            objArr[2] = Integer.valueOf(bitmap != null ? bitmap.getWidth() : 0);
            Bitmap bitmap2 = this.a;
            objArr[3] = Integer.valueOf(bitmap2 != null ? bitmap2.getHeight() : 0);
            return String.format(locale, "%s, hasBitmap:%b, w*h:%d*%d", objArr);
        }

        public VirtualCameraParams(VirtualCameraParams virtualCameraParams) {
            super(virtualCameraParams);
            this.a = virtualCameraParams.a;
        }
    }

    public VirtualCamera(@NonNull Looper looper, @NonNull IVideoReporter iVideoReporter) {
        super(looper, iVideoReporter);
        this.i = true;
        this.j = false;
        this.k = new s.a() { // from class: com.tencent.liteav.videoproducer.capture.VirtualCamera.1
            @Override // com.tencent.liteav.base.util.s.a
            public final void onTimeout() {
                VirtualCamera virtualCamera = VirtualCamera.this;
                CaptureSourceInterface.CaptureSourceListener captureSourceListener = virtualCamera.d;
                if (captureSourceListener == null || !virtualCamera.c()) {
                    return;
                }
                if (VirtualCamera.this.f != null) {
                    VirtualCamera.this.f.setTimestamp(TimeUtil.a());
                }
                VirtualCamera virtualCamera2 = VirtualCamera.this;
                captureSourceListener.onFrameAvailable(virtualCamera2, virtualCamera2.f);
            }
        };
    }

    private void e() {
        if (this.c == null) {
            LiteavLog.e("VirtualCameraImpl", "Start virtual camera, mEGLCore is null!");
            return;
        }
        if (!this.i) {
            LiteavLog.e("VirtualCameraImpl", "virtual camera is started.");
            return;
        }
        this.i = false;
        VirtualCameraParams virtualCameraParams = this.h;
        Bitmap bitmap = virtualCameraParams.a;
        if (bitmap == null) {
            bitmap = Bitmap.createBitmap(virtualCameraParams.c, virtualCameraParams.d, Bitmap.Config.ARGB_8888);
            new Canvas(bitmap).drawARGB(255, 0, 0, 0);
        } else if (bitmap.getWidth() % 2 == 1 || bitmap.getHeight() % 2 == 1) {
            Bitmap createBitmap = Bitmap.createBitmap((bitmap.getWidth() / 2) * 2, (bitmap.getHeight() / 2) * 2, bitmap.getConfig());
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setAntiAlias(true);
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
            bitmap = createBitmap;
        }
        LiteavLog.i("VirtualCameraImpl", "Start virtual camera, bitmap:" + bitmap.getWidth() + "x" + bitmap.getHeight());
        PixelFrame pixelFrame = new PixelFrame();
        this.f = pixelFrame;
        pixelFrame.setPixelBufferType(GLConstants.PixelBufferType.TEXTURE_2D);
        this.f.setPixelFormatType(GLConstants.PixelFormatType.RGBA);
        this.f.setWidth(bitmap.getWidth());
        this.f.setHeight(bitmap.getHeight());
        this.f.setGLContext(this.c.c());
        this.f.setTextureId(OpenGlUtils.loadTexture(bitmap, -1, false));
        if (bitmap != this.h.a) {
            bitmap.recycle();
        }
        this.g = new com.tencent.liteav.base.util.s(this.a.getLooper(), this.k);
        this.g.a(0, 1000 / Math.max(this.h.b, 1));
    }

    private void f() {
        LiteavLog.i("VirtualCameraImpl", "Stop virtual camera");
        com.tencent.liteav.base.util.s sVar = this.g;
        if (sVar != null) {
            sVar.a();
            this.g = null;
        }
        PixelFrame pixelFrame = this.f;
        if (pixelFrame != null) {
            OpenGlUtils.deleteTexture(pixelFrame.getTextureId());
            this.f = null;
        }
        this.i = true;
    }

    @Override // com.tencent.liteav.videoproducer.capture.at
    public final void b() {
        f();
        this.j = false;
        this.b.notifyEvent(i.b.EVT_VIDEO_CAPTURE_VIRTUAL_CAMERA_STOP_SUCCESS, "Stop virtual camera success", new Object[0]);
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void pause() {
        f();
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void resume() {
        e();
        if (this.j) {
            this.j = false;
            this.b.notifyEvent(i.b.EVT_VIDEO_CAPTURE_VIRTUAL_CAMERA_SIZE_CHANGE_SUCCESS, "Start virtual camera success params:" + this.h, new Object[0]);
        }
    }

    @Override // com.tencent.liteav.videoproducer.capture.CaptureSourceInterface
    public final void updateParams(CaptureSourceInterface.CaptureParams captureParams) {
        this.h = new VirtualCameraParams((VirtualCameraParams) captureParams);
        if (this.i) {
            this.j = true;
            return;
        }
        f();
        e();
        this.b.notifyEvent(i.b.EVT_VIDEO_CAPTURE_VIRTUAL_CAMERA_SIZE_CHANGE_SUCCESS, "Start virtual camera success params:" + this.h, new Object[0]);
    }

    @Override // com.tencent.liteav.videoproducer.capture.at
    public final void a(CaptureSourceInterface.CaptureParams captureParams) {
        this.h = new VirtualCameraParams((VirtualCameraParams) captureParams);
        e();
        this.b.notifyEvent(i.b.EVT_VIDEO_CAPTURE_VIRTUAL_CAMERA_START_SUCCESS, "Start virtual camera success params:" + this.h, new Object[0]);
    }
}
