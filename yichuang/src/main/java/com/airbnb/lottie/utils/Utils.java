package com.airbnb.lottie.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import android.util.Log;
import com.airbnb.lottie.L;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.animation.content.TrimPathContent;
import com.airbnb.lottie.animation.keyframe.FloatKeyframeAnimation;
import com.airbnb.lottie.opt.OptConfig;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public final class Utils {
    public static final int SECOND_IN_NANOS = 1000000000;
    private static final ThreadLocal<PathMeasure> threadLocalPathMeasure = new ThreadLocal<PathMeasure>() { // from class: com.airbnb.lottie.utils.Utils.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };
    private static final ThreadLocal<Path> threadLocalTempPath = new ThreadLocal<Path>() { // from class: com.airbnb.lottie.utils.Utils.2
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<Path> threadLocalTempPath2 = new ThreadLocal<Path>() { // from class: com.airbnb.lottie.utils.Utils.3
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.lang.ThreadLocal
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<float[]> threadLocalPoints = new ThreadLocal<float[]>() { // from class: com.airbnb.lottie.utils.Utils.4
        @Override // java.lang.ThreadLocal
        public float[] initialValue() {
            return new float[4];
        }
    };
    private static final float INV_SQRT_2 = (float) (Math.sqrt(2.0d) / 2.0d);
    private static final PathMeasure pathMeasure = new PathMeasure();
    private static final Path tempPath = new Path();
    private static final Path tempPath2 = new Path();
    private static final float[] points = new float[4];
    private static final float SQRT_2 = (float) Math.sqrt(2.0d);
    private static float dpScale = -1.0f;

    public static int hashFor(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (527 * f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static boolean isAtLeastVersion(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    private Utils() {
    }

    public static Path createPath(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            path.cubicTo(pointF3.x + pointF.x, pointF.y + pointF3.y, pointF2.x + pointF4.x, pointF2.y + pointF4.y, pointF2.x, pointF2.y);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void closeQuietly(Closeable closeable) {
        Closeable closeable2 = (Closeable) ZeusTransformUtils.wrapperContextForParams(closeable, Closeable.class, "com.byted.broadcast.lite");
        if (closeable2 != null) {
            try {
                closeable2.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float getScale(Matrix matrix) {
        if (OptConfig.AB.optSwitch) {
            float[] fArr = threadLocalPoints.get();
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            float f = INV_SQRT_2;
            fArr[2] = f;
            fArr[3] = f;
            matrix.mapPoints(fArr);
            return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
        }
        float[] fArr2 = points;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        float f2 = SQRT_2;
        fArr2[2] = f2;
        fArr2[3] = f2;
        matrix.mapPoints(fArr2);
        return ((float) Math.hypot(fArr2[2] - fArr2[0], fArr2[3] - fArr2[1])) / 2.0f;
    }

    public static boolean hasZeroScaleAxis(Matrix matrix) {
        float[] fArr = threadLocalPoints.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    public static void applyTrimPathIfNeeded(Path path, TrimPathContent trimPathContent) {
        if (trimPathContent == null) {
            return;
        }
        if (OptConfig.AB.optSwitch) {
            applyTrimPathIfNeeded(path, ((FloatKeyframeAnimation) ZeusTransformUtils.preCheckCast(trimPathContent.getStart(), FloatKeyframeAnimation.class, "com.byted.broadcast.lite")).getFloatValue() / 100.0f, ((FloatKeyframeAnimation) ZeusTransformUtils.preCheckCast(trimPathContent.getEnd(), FloatKeyframeAnimation.class, "com.byted.broadcast.lite")).getFloatValue() / 100.0f, ((FloatKeyframeAnimation) ZeusTransformUtils.preCheckCast(trimPathContent.getOffset(), FloatKeyframeAnimation.class, "com.byted.broadcast.lite")).getFloatValue() / 360.0f);
            return;
        }
        applyTrimPathIfNeeded(path, ((Float) ZeusTransformUtils.preCheckCast(trimPathContent.getStart().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 100.0f, ((Float) ZeusTransformUtils.preCheckCast(trimPathContent.getEnd().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 100.0f, ((Float) ZeusTransformUtils.preCheckCast(trimPathContent.getOffset().getValue(), Float.class, "com.byted.broadcast.lite")).floatValue() / 360.0f);
    }

    public static void applyTrimPathIfNeeded(Path path, float f, float f2, float f3) {
        PathMeasure pathMeasure2;
        Path path2;
        Path path3;
        L.beginSection("applyTrimPathIfNeeded");
        if (OptConfig.AB.optSwitch) {
            pathMeasure2 = (PathMeasure) ZeusTransformUtils.preCheckCast(threadLocalPathMeasure.get(), PathMeasure.class, "com.byted.broadcast.lite");
            path2 = (Path) ZeusTransformUtils.preCheckCast(threadLocalTempPath.get(), Path.class, "com.byted.broadcast.lite");
            path3 = (Path) ZeusTransformUtils.preCheckCast(threadLocalTempPath2.get(), Path.class, "com.byted.broadcast.lite");
        } else {
            pathMeasure2 = pathMeasure;
            path2 = tempPath;
            path3 = tempPath2;
        }
        pathMeasure2.setPath(path, false);
        float length = pathMeasure2.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            L.endSection("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f2 - f) - 1.0f) < 0.01d) {
            L.endSection("applyTrimPathIfNeeded");
            return;
        }
        float f4 = f * length;
        float f5 = f2 * length;
        float f6 = f3 * length;
        float min = Math.min(f4, f5) + f6;
        float max = Math.max(f4, f5) + f6;
        if (min >= length && max >= length) {
            min = MiscUtils.floorMod(min, length);
            max = MiscUtils.floorMod(max, length);
        }
        if (min < 0.0f) {
            min = MiscUtils.floorMod(min, length);
        }
        if (max < 0.0f) {
            max = MiscUtils.floorMod(max, length);
        }
        if (min == max) {
            path.reset();
            L.endSection("applyTrimPathIfNeeded");
            return;
        }
        if (min >= max) {
            min -= length;
        }
        path2.reset();
        pathMeasure2.getSegment(min, max, path2, true);
        if (max > length) {
            path3.reset();
            pathMeasure2.getSegment(0.0f, max % length, path3, true);
            path2.addPath(path3);
        } else if (min < 0.0f) {
            path3.reset();
            pathMeasure2.getSegment(min + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        L.endSection("applyTrimPathIfNeeded");
    }

    public static float dpScale() {
        if (dpScale == -1.0f) {
            dpScale = Resources.getSystem().getDisplayMetrics().density;
        }
        return dpScale;
    }

    public static float getAnimationScale(Context context) {
        Context context2 = (Context) ZeusTransformUtils.wrapperContextForParams(context, Context.class, "com.byted.broadcast.lite");
        if (Build.VERSION.SDK_INT >= 17) {
            return Settings.Global.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        return Settings.System.getFloat(context2.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap resizeBitmapIfNeeded(Bitmap bitmap, int i, int i2, LottieImageAsset lottieImageAsset) {
        int i3;
        int i4;
        Bitmap createScaledBitmap;
        if (bitmap == null || lottieImageAsset == null || i <= 0 || i2 <= 0) {
            return bitmap;
        }
        if (OptConfig.AB.optMemory) {
            if (OptConfig.Settings.isLowPixelsDevice()) {
                int width = lottieImageAsset.getWidth();
                int height = lottieImageAsset.getHeight();
                if (width >= 32 && height >= 32) {
                    i3 = i / 2;
                    i4 = i2 / 2;
                    if (bitmap.getWidth() <= i3 || bitmap.getHeight() > i4) {
                        createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i4, true);
                        bitmap.recycle();
                    } else {
                        createScaledBitmap = bitmap;
                    }
                    if (createScaledBitmap.getWidth() >= i || createScaledBitmap.getHeight() < i2) {
                        lottieImageAsset.bitmapHasBeenOptMemory = true;
                    }
                    if (OptConfig.DEBUG && (bitmap.getWidth() != i || bitmap.getHeight() != i2)) {
                        Log.w(L.TAG, "resizeBitmapIfNeeded target:[" + i3 + ", " + i4 + "] - asset.bitmapHasBeenOptMemory:[" + lottieImageAsset.bitmapHasBeenOptMemory + "] - bitmap:[" + bitmap.getWidth() + ", " + bitmap.getHeight() + "] - asset:[" + lottieImageAsset.getWidth() + ", " + lottieImageAsset.getHeight() + "]");
                    }
                    return createScaledBitmap;
                }
            }
            i3 = i;
            i4 = i2;
            if (bitmap.getWidth() <= i3) {
            }
            createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i3, i4, true);
            bitmap.recycle();
            if (createScaledBitmap.getWidth() >= i) {
            }
            lottieImageAsset.bitmapHasBeenOptMemory = true;
            if (OptConfig.DEBUG) {
                Log.w(L.TAG, "resizeBitmapIfNeeded target:[" + i3 + ", " + i4 + "] - asset.bitmapHasBeenOptMemory:[" + lottieImageAsset.bitmapHasBeenOptMemory + "] - bitmap:[" + bitmap.getWidth() + ", " + bitmap.getHeight() + "] - asset:[" + lottieImageAsset.getWidth() + ", " + lottieImageAsset.getHeight() + "]");
            }
            return createScaledBitmap;
        }
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap2 = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap2;
    }

    public static boolean isNetworkException(Throwable th) {
        return ZeusTransformUtils.instanceOf(th, SocketException.class) || ZeusTransformUtils.instanceOf(th, ClosedChannelException.class) || ZeusTransformUtils.instanceOf(th, InterruptedIOException.class) || ZeusTransformUtils.instanceOf(th, ProtocolException.class) || ZeusTransformUtils.instanceOf(th, SSLException.class) || ZeusTransformUtils.instanceOf(th, UnknownHostException.class) || ZeusTransformUtils.instanceOf(th, UnknownServiceException.class);
    }

    public static void saveLayerCompat(Canvas canvas, RectF rectF, Paint paint) {
        saveLayerCompat(canvas, rectF, paint, 31);
    }

    public static void saveLayerCompat(Canvas canvas, RectF rectF, Paint paint, int i) {
        L.beginSection("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        L.endSection("Utils#saveLayer");
    }
}
