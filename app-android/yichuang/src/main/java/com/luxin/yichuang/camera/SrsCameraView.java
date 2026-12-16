package com.luxin.yichuang.camera;

import android.app.Activity;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.hardware.Camera;
import android.opengl.GLES20;
import android.opengl.GLSurfaceView;
import android.opengl.Matrix;
import android.util.AttributeSet;
import java.nio.IntBuffer;
import java.util.concurrent.ConcurrentLinkedQueue;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.opengles.GL10;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class SrsCameraView extends GLSurfaceView implements GLSurfaceView.Renderer {
    public f.r.a.c.a a;
    public SurfaceTexture b;
    public int c;
    public int d;
    public int e;

    /* renamed from: f, reason: collision with root package name */
    public volatile boolean f27f;
    public float g;
    public final float[] h;
    public final float[] i;
    public final float[] j;
    public Camera k;
    public int l;
    public int m;
    public final Object n;
    public final ConcurrentLinkedQueue<IntBuffer> o;

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public class a implements SurfaceTexture.OnFrameAvailableListener {
        public a() {
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            SrsCameraView.this.requestRender();
        }
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public static class b {
    }

    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface c {
    }

    public SrsCameraView(Context context) {
        this(context, null);
    }

    public Camera getCamera() {
        return this.k;
    }

    public int getCameraId() {
        return this.l;
    }

    public int getPreviewHeight() {
        return this.e;
    }

    public int getPreviewRotation() {
        return this.m;
    }

    public int getPreviewWidth() {
        return this.d;
    }

    public int getRotateDeg() {
        try {
            int rotation = ((Activity) getContext()).getWindowManager().getDefaultDisplay().getRotation();
            if (rotation == 0) {
                return 0;
            }
            if (rotation == 1) {
                return 90;
            }
            if (rotation != 2) {
                return rotation != 3 ? -1 : 270;
            }
            return 180;
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onDrawFrame(GL10 gl10) {
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        GLES20.glClear(16640);
        this.b.updateTexImage();
        this.b.getTransformMatrix(this.i);
        Matrix.multiplyMM(this.j, 0, this.i, 0, this.h, 0);
        this.a.s(this.j);
        this.a.m(this.c);
        if (this.f27f) {
            this.o.add(this.a.c());
            synchronized (this.n) {
                this.n.notifyAll();
            }
        }
    }

    @Override // android.view.SurfaceView, android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int i4;
        if (this.d != 0 && this.e != 0) {
            float y = f.w.a.m.c.y();
            float x = f.w.a.m.c.x();
            int i5 = this.e;
            float f2 = y / i5;
            int i6 = this.d;
            float f3 = x / i6;
            if (f2 > f3) {
                i4 = (int) y;
                i3 = (int) (i6 * f2);
            } else {
                i3 = (int) x;
                i4 = (int) (i5 * f3);
            }
            setMeasuredDimension(i4, i3);
            return;
        }
        super.onMeasure(i, i2);
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceChanged(GL10 gl10, int i, int i2) {
        float f2;
        float f3;
        GLES20.glViewport(0, 0, i, i2);
        this.a.j(i, i2);
        this.a.p(this.d, this.e);
        if (i > i2) {
            f2 = i;
            f3 = i2;
        } else {
            f2 = i2;
            f3 = i;
        }
        float f4 = (f2 / f3) / this.g;
        if (i > i2) {
            Matrix.orthoM(this.h, 0, -1.0f, 1.0f, -f4, f4, -1.0f, 1.0f);
        } else {
            Matrix.orthoM(this.h, 0, -f4, f4, -1.0f, 1.0f, -1.0f, 1.0f);
        }
    }

    @Override // android.opengl.GLSurfaceView.Renderer
    public void onSurfaceCreated(GL10 gl10, EGLConfig eGLConfig) {
        GLES20.glDisable(3024);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
        f.r.a.c.a aVar = new f.r.a.c.a(MagicFilterType.NONE);
        this.a = aVar;
        aVar.d(getContext().getApplicationContext());
        this.a.p(this.d, this.e);
        this.c = f.r.a.c.b.a();
        SurfaceTexture surfaceTexture = new SurfaceTexture(this.c);
        this.b = surfaceTexture;
        surfaceTexture.setOnFrameAvailableListener(new a());
        Camera camera = this.k;
        if (camera != null) {
            try {
                camera.setPreviewTexture(this.b);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void setCameraCallbacksHandler(b bVar) {
    }

    public void setCameraId(int i) {
        this.l = i;
    }

    public void setPreviewCallback(Camera.PreviewCallback previewCallback) {
        this.k.setPreviewCallback(previewCallback);
    }

    public void setPreviewCallback(c cVar) {
    }

    public void setPreviewOrientation(int i) {
        Camera.CameraInfo cameraInfo = new Camera.CameraInfo();
        Camera.getCameraInfo(this.l, cameraInfo);
        int rotateDeg = getRotateDeg();
        if (i == 1) {
            if (cameraInfo.facing == 1) {
                int i2 = cameraInfo.orientation % 360;
                this.m = i2;
                this.m = (360 - i2) % 360;
            } else {
                this.m = (cameraInfo.orientation + 360) % 360;
            }
        } else if (i == 2) {
            if (cameraInfo.facing == 1) {
                int i3 = (cameraInfo.orientation - 90) % 360;
                this.m = i3;
                this.m = (360 - i3) % 360;
            } else {
                this.m = (cameraInfo.orientation + 90) % 360;
            }
        }
        if (rotateDeg > 0) {
            this.m %= rotateDeg;
        }
    }

    public SrsCameraView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.c = -1;
        this.h = new float[16];
        this.i = new float[16];
        this.j = new float[16];
        this.l = -1;
        this.m = 90;
        this.n = new Object();
        this.o = new ConcurrentLinkedQueue<>();
        setEGLContextClientVersion(2);
        setRenderer(this);
        setRenderMode(0);
    }
}
