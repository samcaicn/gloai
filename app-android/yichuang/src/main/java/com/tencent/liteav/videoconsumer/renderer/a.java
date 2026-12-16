package com.tencent.liteav.videoconsumer.renderer;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tencent.liteav.base.util.CustomHandler;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.liteav.videobase.base.GLConstants;
import com.tencent.liteav.videobase.videobase.DisplayTarget;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
public final class a {
    public final InterfaceC0022a a;

    @Nullable
    public DisplayTarget e;
    public Surface b = null;
    public SurfaceTexture c = null;

    @NonNull
    public final com.tencent.liteav.base.util.n d = new com.tencent.liteav.base.util.n();
    private int f = 0;
    private int g = 0;

    @Nullable
    private GLConstants.GLScaleType h = null;

    @NonNull
    private final CustomHandler i = new CustomHandler(Looper.getMainLooper());
    private final SurfaceHolder.Callback j = new SurfaceHolder.Callback() { // from class: com.tencent.liteav.videoconsumer.renderer.a.1
        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
            if (surfaceHolder != null) {
                LiteavLog.i("VideoRenderer.DisplayViewWrapper", "surfaceChanged " + i2 + " " + i3);
                a.this.b = surfaceHolder.getSurface();
                a.this.a(i2, i3);
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (surfaceHolder != null) {
                LiteavLog.i("VideoRenderer.DisplayViewWrapper", "surfaceCreated");
                a.this.a(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "surfaceDestroyed");
            a aVar = a.this;
            aVar.b = null;
            com.tencent.liteav.base.util.n nVar = aVar.d;
            nVar.a = 0;
            nVar.b = 0;
            aVar.e();
        }
    };
    private final TextureView.SurfaceTextureListener k = new TextureView.SurfaceTextureListener() { // from class: com.tencent.liteav.videoconsumer.renderer.a.2
        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
            TextureView d;
            SurfaceTexture surfaceTexture2;
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "onSurfaceTextureAvailable, size: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
            a aVar = a.this;
            if (aVar.c != null && aVar.e != null && (d = aVar.d()) != null && surfaceTexture != (surfaceTexture2 = aVar.c)) {
                d.setSurfaceTexture(surfaceTexture2);
                surfaceTexture = aVar.c;
                aVar.c = null;
            }
            a.a(a.this, surfaceTexture, i, i2);
            a aVar2 = a.this;
            aVar2.a(aVar2.d());
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "onSurfaceTextureDestroyed");
            a.this.e();
            a aVar = a.this;
            aVar.b = null;
            com.tencent.liteav.base.util.n nVar = aVar.d;
            nVar.a = 0;
            nVar.b = 0;
            if (aVar.d() == null) {
                return true;
            }
            a.this.c = surfaceTexture;
            return false;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
            Bitmap bitmap;
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "onSurfaceTextureSizeChanged, size: %dx%d", Integer.valueOf(i), Integer.valueOf(i2));
            a.a(a.this, surfaceTexture, i, i2);
            a aVar = a.this;
            aVar.a(aVar.d());
            TextureView d = a.this.d();
            if (a.this.a == null || d == null || (bitmap = d.getBitmap()) == null) {
                return;
            }
            a.this.a.a(bitmap);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    };

    /* renamed from: com.tencent.liteav.videoconsumer.renderer.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_16_035.dex */
    public interface InterfaceC0022a {
        void a();

        void a(@NonNull Bitmap bitmap);

        void a(Surface surface, int i, int i2, boolean z, boolean z2);
    }

    public a(InterfaceC0022a interfaceC0022a) {
        this.a = interfaceC0022a;
    }

    public final boolean a() {
        return this.e != null;
    }

    public final void b() {
        DisplayTarget displayTarget = this.e;
        if (displayTarget != null) {
            SurfaceView surfaceView = displayTarget.getSurfaceView();
            TextureView textureView = this.e.getTextureView();
            if (surfaceView != null) {
                surfaceView.getHolder().removeCallback(this.j);
            }
            if (textureView == null || textureView.getSurfaceTextureListener() != this.k) {
                return;
            }
            textureView.setSurfaceTextureListener(null);
        }
    }

    public final void c() {
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.c = null;
        }
    }

    public final TextureView d() {
        DisplayTarget displayTarget = this.e;
        if (displayTarget == null) {
            return null;
        }
        if (displayTarget.getType() == DisplayTarget.a.TXCLOUDVIEW && this.e.getTXCloudVideoView() != null) {
            return this.e.getTXCloudVideoView().getVideoView();
        }
        if (this.e.getType() == DisplayTarget.a.TEXTUREVIEW) {
            return this.e.getTextureView();
        }
        return null;
    }

    public final void e() {
        InterfaceC0022a interfaceC0022a = this.a;
        if (interfaceC0022a != null) {
            interfaceC0022a.a();
        }
    }

    public final void a(DisplayTarget displayTarget) {
        this.i.post(b.a(this, displayTarget));
    }

    public final synchronized void a(GLConstants.GLScaleType gLScaleType, int i, int i2) {
        if (i != this.f || i2 != this.g || this.h != gLScaleType) {
            this.h = gLScaleType;
            this.f = i;
            this.g = i2;
            this.i.post(c.a(this));
        }
    }

    public final void b(TextureView textureView) {
        LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayTextureView textureView: ".concat(String.valueOf(textureView)));
        DisplayTarget displayTarget = this.e;
        if (displayTarget != null && textureView == displayTarget.getTextureView() && this.e.getType() == DisplayTarget.a.TEXTUREVIEW) {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView set same textureview!" + this.e);
            return;
        }
        if (a()) {
            if (textureView == null) {
                e();
            }
            b();
            c();
        }
        if (textureView == null) {
            return;
        }
        this.d.b = textureView.getHeight();
        this.d.a = textureView.getWidth();
        if (textureView.isAvailable()) {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView TextureView " + textureView + " " + textureView.getWidth() + " " + textureView.getHeight());
            Surface surface = new Surface(textureView.getSurfaceTexture());
            this.b = surface;
            a(surface, textureView.getWidth(), textureView.getHeight(), true, true);
        } else {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView, TextureView not Available");
        }
        textureView.setSurfaceTextureListener(this.k);
        a(textureView);
    }

    public final synchronized void a(TextureView textureView) {
        int i;
        float f;
        if (textureView == null) {
            return;
        }
        int width = textureView.getWidth();
        int height = textureView.getHeight();
        int i2 = this.f;
        if (i2 != 0 && (i = this.g) != 0 && width != 0 && height != 0) {
            float f2 = 1.0f;
            float f3 = height;
            float f4 = f3 * 1.0f;
            float f5 = width;
            if ((i * 1.0f) / i2 > f4 / f5) {
                GLConstants.GLScaleType gLScaleType = this.h;
                if (gLScaleType == GLConstants.GLScaleType.FIT_CENTER) {
                    f2 = (((i2 * 1.0f) / f5) * f3) / i;
                } else if (gLScaleType == GLConstants.GLScaleType.CENTER_CROP) {
                    f = (((f5 * 1.0f) * i) / i2) / f3;
                    Matrix matrix = new Matrix();
                    matrix.setScale(f2, f, f5 / 2.0f, f3 / 2.0f);
                    textureView.setTransform(matrix);
                    textureView.requestLayout();
                    textureView.invalidate();
                    LiteavLog.i("VideoRenderer.DisplayViewWrapper", "view: %s, scaleX: %.2f, scaleY: %.2f, video: %dx%d, view: %dx%d", textureView, Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(textureView.getWidth()), Integer.valueOf(textureView.getHeight()));
                    return;
                }
                f = 1.0f;
                Matrix matrix2 = new Matrix();
                matrix2.setScale(f2, f, f5 / 2.0f, f3 / 2.0f);
                textureView.setTransform(matrix2);
                textureView.requestLayout();
                textureView.invalidate();
                LiteavLog.i("VideoRenderer.DisplayViewWrapper", "view: %s, scaleX: %.2f, scaleY: %.2f, video: %dx%d, view: %dx%d", textureView, Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(textureView.getWidth()), Integer.valueOf(textureView.getHeight()));
                return;
            }
            GLConstants.GLScaleType gLScaleType2 = this.h;
            if (gLScaleType2 != GLConstants.GLScaleType.FIT_CENTER) {
                if (gLScaleType2 == GLConstants.GLScaleType.CENTER_CROP) {
                    f2 = ((f4 * i2) / i) / f5;
                }
                f = 1.0f;
                Matrix matrix22 = new Matrix();
                matrix22.setScale(f2, f, f5 / 2.0f, f3 / 2.0f);
                textureView.setTransform(matrix22);
                textureView.requestLayout();
                textureView.invalidate();
                LiteavLog.i("VideoRenderer.DisplayViewWrapper", "view: %s, scaleX: %.2f, scaleY: %.2f, video: %dx%d, view: %dx%d", textureView, Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(textureView.getWidth()), Integer.valueOf(textureView.getHeight()));
                return;
            }
            f = (((i * 1.0f) * f5) / i2) / f3;
            Matrix matrix222 = new Matrix();
            matrix222.setScale(f2, f, f5 / 2.0f, f3 / 2.0f);
            textureView.setTransform(matrix222);
            textureView.requestLayout();
            textureView.invalidate();
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "view: %s, scaleX: %.2f, scaleY: %.2f, video: %dx%d, view: %dx%d", textureView, Float.valueOf(f2), Float.valueOf(f), Integer.valueOf(this.f), Integer.valueOf(this.g), Integer.valueOf(textureView.getWidth()), Integer.valueOf(textureView.getHeight()));
            return;
        }
    }

    public final void a(SurfaceView surfaceView) {
        DisplayTarget displayTarget = this.e;
        if (displayTarget != null && surfaceView == displayTarget.getSurfaceView() && this.e.getType() == DisplayTarget.a.SURFACEVIEW) {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView set same surfaceview!" + this.e);
            return;
        }
        if (a()) {
            if (surfaceView == null) {
                e();
            }
            b();
            c();
        }
        if (surfaceView == null) {
            return;
        }
        SurfaceHolder holder = surfaceView.getHolder();
        this.d.b = surfaceView.getHeight();
        this.d.a = surfaceView.getWidth();
        if (holder.getSurface().isValid()) {
            Surface surface = surfaceView.getHolder().getSurface();
            Rect surfaceFrame = surfaceView.getHolder().getSurfaceFrame();
            Object[] objArr = new Object[3];
            objArr[0] = Integer.valueOf(surface != null ? surface.hashCode() : 0);
            objArr[1] = Integer.valueOf(surfaceFrame.width());
            objArr[2] = Integer.valueOf(surfaceFrame.height());
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView %d %d*%d when construct", objArr);
            this.b = surface;
            a(surface, surfaceFrame.width(), surfaceFrame.height(), false, false);
        } else {
            LiteavLog.i("VideoRenderer.DisplayViewWrapper", "setDisplayView, SurfaceView not valid");
        }
        surfaceView.getHolder().addCallback(this.j);
    }

    public final void a(Surface surface) {
        this.i.post(d.a(this, surface));
    }

    public final void a(int i, int i2) {
        this.i.post(e.a(this, i, i2));
    }

    public final void a(Surface surface, int i, int i2, boolean z, boolean z2) {
        InterfaceC0022a interfaceC0022a = this.a;
        if (interfaceC0022a != null) {
            interfaceC0022a.a(surface, i, i2, z, z2);
        }
    }

    public static /* synthetic */ void a(a aVar, SurfaceTexture surfaceTexture, int i, int i2) {
        Surface surface = new Surface(surfaceTexture);
        aVar.b = surface;
        com.tencent.liteav.base.util.n nVar = aVar.d;
        nVar.a = i;
        nVar.b = i2;
        aVar.a(surface, i, i2, true, true);
    }
}
