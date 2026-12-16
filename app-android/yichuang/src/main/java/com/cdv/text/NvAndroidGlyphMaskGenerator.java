package com.cdv.text;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.SpannableString;
import android.util.Log;
import android.view.Surface;
import cn.sharesdk.onekeyshare.BuildConfig;
import com.cdv.text.NvAndroidTextLayout;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class NvAndroidGlyphMaskGenerator {
    private static final String TAG = "NvAndroidGlyphMaskGenerator";
    private static final boolean m_verbose = false;
    private Handler m_hander;
    private HandlerThread m_handlerThread;
    private Surface m_surface;
    private SurfaceTexture m_surfaceTexture;
    private int m_surfaceWidth = 0;
    private int m_surfaceHeight = 0;
    private Semaphore m_hardwareRenderingSem = new Semaphore(0);

    public NvAndroidGlyphMaskGenerator(int i) {
        try {
            if (canUseHardwareRenderer()) {
                HandlerThread handlerThread = new HandlerThread("Glyph Mask Generator Watcher");
                this.m_handlerThread = handlerThread;
                handlerThread.start();
                this.m_hander = new Handler(this.m_handlerThread.getLooper());
                SurfaceTexture surfaceTexture = new SurfaceTexture(i);
                this.m_surfaceTexture = surfaceTexture;
                surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: com.cdv.text.NvAndroidGlyphMaskGenerator.1
                    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                    public void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                        NvAndroidGlyphMaskGenerator.this.m_hardwareRenderingSem.release();
                    }
                }, this.m_hander);
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
        }
    }

    private PointF calcGlyphSizeInCanvasPixel(NvAndroidTextLayout.GlyphInfo glyphInfo, Canvas canvas) {
        Matrix matrix = canvas.getMatrix();
        if (matrix == null) {
            return new PointF(glyphInfo.bounding.width(), glyphInfo.bounding.height());
        }
        float[] fArr = {0.0f, 0.0f, glyphInfo.bounding.width(), glyphInfo.bounding.height()};
        matrix.mapPoints(fArr);
        return new PointF(Math.abs(fArr[2] - fArr[0]), Math.abs(fArr[3] - fArr[1]));
    }

    private static Canvas prepareCanvasForBitmap(Bitmap bitmap, float f2, float f3, float f4, float f5) {
        try {
            int width = bitmap.getWidth();
            int height = bitmap.getHeight();
            Canvas canvas = new Canvas(bitmap);
            Matrix matrix = new Matrix();
            matrix.postTranslate(-f2, -f3);
            matrix.postScale(width / f4, height / f5);
            canvas.setMatrix(matrix);
            return canvas;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return null;
        }
    }

    private Surface prepareSurface(int i, int i2) {
        Surface surface = this.m_surface;
        if (!(surface == null || i > this.m_surfaceWidth || i2 > this.m_surfaceHeight)) {
            return surface;
        }
        if (surface != null) {
            try {
                surface.release();
                this.m_surface = null;
                this.m_surfaceWidth = 0;
                this.m_surfaceHeight = 0;
            } catch (Exception e2) {
                Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
                e2.printStackTrace();
                return null;
            }
        }
        int max = Math.max((((i + 128) - 1) / 128) * 128, this.m_surfaceWidth);
        int max2 = Math.max((((i2 + 128) - 1) / 128) * 128, this.m_surfaceHeight);
        this.m_surfaceTexture.setDefaultBufferSize(max, max2);
        Surface surface2 = new Surface(this.m_surfaceTexture);
        this.m_surface = surface2;
        this.m_surfaceWidth = max;
        this.m_surfaceHeight = max2;
        return surface2;
    }

    private Paint selectPaint(NvAndroidTextLayout nvAndroidTextLayout, boolean z, NvAndroidTextLayout.GlyphInfo glyphInfo) {
        Paint paint = glyphInfo.paint;
        if (paint == null) {
            return null;
        }
        return !z ? paint : new Paint(paint);
    }

    private Path setupHardwareCanvasForGlyphPath(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, Canvas canvas, float f2, float f3, float f4, float f5, int i3, int i4) {
        NvAndroidTextLayout.GlyphInfo glyphInfo = nvAndroidTextLayout.getGlyphInfo(i, i2);
        if (glyphInfo == null) {
            return path;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate(-f2, -f4);
        matrix.postScale(i3 / (f3 - f2), i4 / (f5 - f4));
        boolean shouldDrawGlyphWithPath = shouldDrawGlyphWithPath(glyphInfo, nvAndroidTextLayout.FontFamilyName());
        if (Build.VERSION.SDK_INT >= 28 || !shouldDrawGlyphWithPath) {
            canvas.concat(matrix);
            return path;
        }
        if (path == null) {
            return null;
        }
        Path path2 = new Path();
        path.transform(matrix, path2);
        return path2;
    }

    private boolean shouldDrawGlyphWithPath(NvAndroidTextLayout.GlyphInfo glyphInfo, String str) {
        int i = Build.VERSION.SDK_INT;
        if (str.contains("Alimama FangYuanTi VF") && i >= 33) {
            return false;
        }
        if (str.contains("Montserrat") && i == 33) {
            return false;
        }
        return !glyphInfo.mayHaveContextualForm || i < 23;
    }

    private boolean waitHardwareRenderingFinished() {
        try {
            if (this.m_hardwareRenderingSem.tryAcquire(5000L, TimeUnit.MILLISECONDS)) {
                this.m_surfaceTexture.updateTexImage();
                return true;
            }
            Log.e(TAG, "Hardware rendering wait timed out!");
            return false;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public boolean canUseHardwareRenderer() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public boolean doDrawDoubleSidedGlyphOutline(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, float f2, Canvas canvas, boolean z, boolean z2) {
        Paint selectPaint;
        try {
            NvAndroidTextLayout.GlyphInfo glyphInfo = nvAndroidTextLayout.getGlyphInfo(i, i2);
            if (glyphInfo == null || (selectPaint = selectPaint(nvAndroidTextLayout, z, glyphInfo)) == null) {
                return false;
            }
            selectPaint.setAntiAlias(z2);
            selectPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            selectPaint.setStyle(Paint.Style.STROKE);
            selectPaint.setStrokeWidth(f2);
            selectPaint.setStrokeJoin(Paint.Join.ROUND);
            selectPaint.setColor(Color.argb(255, 255, 255, 255));
            if (!shouldDrawGlyphWithPath(glyphInfo, nvAndroidTextLayout.FontFamilyName())) {
                SpannableString text = nvAndroidTextLayout.getText();
                int i3 = glyphInfo.startCharIdx;
                int i4 = glyphInfo.endCharIdx;
                int i5 = glyphInfo.lineStart;
                int i6 = glyphInfo.lineEnd;
                PointF pointF = glyphInfo.pos;
                canvas.drawTextRun(text, i3, i4, i5, i6, pointF.x, pointF.y, glyphInfo.isRtl, selectPaint);
            } else {
                if (path == null) {
                    return false;
                }
                if (path.isEmpty()) {
                    return true;
                }
                canvas.drawPath(path, selectPaint);
            }
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public boolean doDrawGlyphBody(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, Canvas canvas, boolean z, boolean z2) {
        Paint selectPaint;
        try {
            NvAndroidTextLayout.GlyphInfo glyphInfo = nvAndroidTextLayout.getGlyphInfo(i, i2);
            if (glyphInfo == null || (selectPaint = selectPaint(nvAndroidTextLayout, z, glyphInfo)) == null) {
                return false;
            }
            selectPaint.setAntiAlias(z2);
            selectPaint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
            selectPaint.setStyle(Paint.Style.FILL);
            selectPaint.setColor(Color.argb(255, 255, 255, 255));
            if (!shouldDrawGlyphWithPath(glyphInfo, nvAndroidTextLayout.FontFamilyName())) {
                SpannableString text = nvAndroidTextLayout.getText();
                int i3 = glyphInfo.startCharIdx;
                int i4 = glyphInfo.endCharIdx;
                int i5 = glyphInfo.lineStart;
                int i6 = glyphInfo.lineEnd;
                PointF pointF = glyphInfo.pos;
                canvas.drawTextRun(text, i3, i4, i5, i6, pointF.x, pointF.y, glyphInfo.isRtl, selectPaint);
            } else {
                if (path == null) {
                    return false;
                }
                if (path.isEmpty()) {
                    return true;
                }
                canvas.drawPath(path, selectPaint);
            }
            return true;
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045 A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0002, B:7:0x0009, B:10:0x0010, B:13:0x001a, B:15:0x002e, B:17:0x003a, B:21:0x0045, B:23:0x006a, B:25:0x007f, B:26:0x008a, B:27:0x0083), top: B:2:0x0002 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[Catch: Exception -> 0x00f9, TryCatch #0 {Exception -> 0x00f9, blocks: (B:3:0x0002, B:7:0x0009, B:10:0x0010, B:13:0x001a, B:15:0x002e, B:17:0x003a, B:21:0x0045, B:23:0x006a, B:25:0x007f, B:26:0x008a, B:27:0x0083), top: B:2:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean drawColorGlyph(com.cdv.text.NvAndroidTextLayout r15, int r16, int r17, android.graphics.Bitmap r18, float r19, float r20, float r21, float r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidGlyphMaskGenerator.drawColorGlyph(com.cdv.text.NvAndroidTextLayout, int, int, android.graphics.Bitmap, float, float, float, float, boolean):boolean");
    }

    public boolean drawDoubleSidedGlyphOutline(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, float f2, Bitmap bitmap, float f3, float f4, float f5, float f6, boolean z, boolean z2) {
        try {
            Canvas prepareCanvasForBitmap = prepareCanvasForBitmap(bitmap, f3, f4, f5, f6);
            if (prepareCanvasForBitmap == null) {
                return false;
            }
            return doDrawDoubleSidedGlyphOutline(nvAndroidTextLayout, i, i2, path, f2, prepareCanvasForBitmap, z, z2);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public boolean drawDoubleSidedGlyphOutlineHardware(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, float f2, boolean z, float f3, float f4, float f5, float f6, int i3, int i4) {
        if (!canUseHardwareRenderer()) {
            return false;
        }
        try {
            Surface prepareSurface = prepareSurface(i3, i4);
            if (prepareSurface == null) {
                return false;
            }
            Canvas lockHardwareCanvas = prepareSurface.lockHardwareCanvas();
            lockHardwareCanvas.clipRect(new Rect(0, 0, i3, i4));
            lockHardwareCanvas.drawColor(0, PorterDuff.Mode.SRC);
            Path path2 = setupHardwareCanvasForGlyphPath(nvAndroidTextLayout, i, i2, path, lockHardwareCanvas, f3, f4, f5, f6, i3, i4);
            doDrawDoubleSidedGlyphOutline(nvAndroidTextLayout, i, i2, path2, path2 != path ? Math.max(i3 / (f4 - f3), i4 / (f6 - f5)) * f2 : f2, lockHardwareCanvas, false, z);
            prepareSurface.unlockCanvasAndPost(lockHardwareCanvas);
            return waitHardwareRenderingFinished();
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public boolean drawGlyphBody(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, Bitmap bitmap, float f2, float f3, float f4, float f5, boolean z, boolean z2) {
        try {
            Canvas prepareCanvasForBitmap = prepareCanvasForBitmap(bitmap, f2, f3, f4, f5);
            if (prepareCanvasForBitmap == null) {
                return false;
            }
            return doDrawGlyphBody(nvAndroidTextLayout, i, i2, path, prepareCanvasForBitmap, z, z2);
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public boolean drawGlyphBodyHardware(NvAndroidTextLayout nvAndroidTextLayout, int i, int i2, Path path, boolean z, float f2, float f3, float f4, float f5, int i3, int i4) {
        if (!canUseHardwareRenderer()) {
            return false;
        }
        try {
            Surface prepareSurface = prepareSurface(i3, i4);
            if (prepareSurface == null) {
                return false;
            }
            Canvas lockHardwareCanvas = prepareSurface.lockHardwareCanvas();
            lockHardwareCanvas.clipRect(new Rect(0, 0, i3, i4));
            lockHardwareCanvas.drawColor(0, PorterDuff.Mode.SRC);
            doDrawGlyphBody(nvAndroidTextLayout, i, i2, setupHardwareCanvasForGlyphPath(nvAndroidTextLayout, i, i2, path, lockHardwareCanvas, f2, f3, f4, f5, i3, i4), lockHardwareCanvas, false, z);
            prepareSurface.unlockCanvasAndPost(lockHardwareCanvas);
            return waitHardwareRenderingFinished();
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
            return false;
        }
    }

    public int getSurfaceHeight() {
        return this.m_surfaceHeight;
    }

    public int getSurfaceWidth() {
        return this.m_surfaceWidth;
    }

    public void getTransformMatrixOfSurfaceTexture(float[] fArr) {
        SurfaceTexture surfaceTexture = this.m_surfaceTexture;
        if (surfaceTexture != null) {
            surfaceTexture.getTransformMatrix(fArr);
        }
    }

    public void release() {
        try {
            HandlerThread handlerThread = this.m_handlerThread;
            if (handlerThread != null) {
                if (handlerThread.isAlive()) {
                    this.m_handlerThread.quit();
                    this.m_handlerThread.join();
                }
                this.m_handlerThread = null;
            }
            this.m_hander = null;
            SurfaceTexture surfaceTexture = this.m_surfaceTexture;
            if (surfaceTexture != null) {
                surfaceTexture.release();
                this.m_surfaceTexture = null;
            }
            Surface surface = this.m_surface;
            if (surface != null) {
                surface.release();
                this.m_surface = null;
                this.m_surfaceWidth = 0;
                this.m_surfaceHeight = 0;
            }
        } catch (Exception e2) {
            Log.e(TAG, BuildConfig.FLAVOR + e2.getMessage());
            e2.printStackTrace();
        }
    }
}
