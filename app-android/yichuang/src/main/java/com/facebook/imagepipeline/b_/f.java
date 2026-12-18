package com.facebook.imagepipeline.b_;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.util.DisplayMetrics;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.common.internal.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;
import javax.annotation.Nullable;

/* compiled from: PlatformBitmapFactory.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public abstract class f {
    public abstract com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config);

    public com.facebook.common.g.a<Bitmap> b(int i, int i2, Bitmap.Config config) {
        return a(i, i2, config, null);
    }

    public com.facebook.common.g.a<Bitmap> a(int i, int i2) {
        return b(i, i2, Bitmap.Config.ARGB_8888);
    }

    public com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config, @Nullable Object obj) {
        return a(i, i2, config);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap) {
        return a(bitmap, (Object) null);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, @Nullable Object obj) {
        return a(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), obj);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, int i, int i2, int i3, int i4) {
        return a(bitmap, i, i2, i3, i4, (Object) null);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, int i, int i2, int i3, int i4, @Nullable Object obj) {
        return a(bitmap, i, i2, i3, i4, null, false, obj);
    }

    public com.facebook.common.g.a<Bitmap> a(Bitmap bitmap, int i, int i2, int i3, int i4, @Nullable Matrix matrix, boolean z, @Nullable Object obj) {
        com.facebook.common.g.a<Bitmap> a;
        Canvas canvas;
        Paint paint;
        h.a(bitmap, "Source bitmap cannot be null");
        c(i, i2);
        b(i3, i4);
        b(bitmap, i, i2, i3, i4);
        Rect rect = new Rect(i, i2, i + i3, i2 + i4);
        RectF rectF = new RectF(0.0f, 0.0f, i3, i4);
        Bitmap.Config b = b(bitmap);
        if (matrix == null || matrix.isIdentity()) {
            a = a(i3, i4, b, bitmap.hasAlpha(), obj);
            a(bitmap, (Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            canvas = new Canvas((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            paint = null;
        } else {
            boolean z2 = !matrix.rectStaysRect();
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            int round = Math.round(rectF2.width());
            int round2 = Math.round(rectF2.height());
            if (z2) {
                b = Bitmap.Config.ARGB_8888;
            }
            a = a(round, round2, b, z2 || bitmap.hasAlpha(), obj);
            a(bitmap, (Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            canvas = new Canvas((Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME));
            canvas.translate(-rectF2.left, -rectF2.top);
            canvas.concat(matrix);
            paint = new Paint();
            paint.setFilterBitmap(z);
            if (z2) {
                paint.setAntiAlias(true);
            }
        }
        canvas.drawBitmap(bitmap, rect, rectF, paint);
        canvas.setBitmap(null);
        return a;
    }

    private com.facebook.common.g.a<Bitmap> a(int i, int i2, Bitmap.Config config, boolean z, @Nullable Object obj) {
        return a((DisplayMetrics) null, i, i2, config, z, obj);
    }

    private com.facebook.common.g.a<Bitmap> a(DisplayMetrics displayMetrics, int i, int i2, Bitmap.Config config, boolean z, @Nullable Object obj) {
        b(i, i2);
        com.facebook.common.g.a<Bitmap> a = a(i, i2, config);
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(a.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        if (displayMetrics != null) {
            bitmap.setDensity(displayMetrics.densityDpi);
        }
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap.setHasAlpha(z);
        }
        if (config == Bitmap.Config.ARGB_8888 && !z) {
            bitmap.eraseColor(-16777216);
        }
        return a;
    }

    private static Bitmap.Config b(Bitmap bitmap) {
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap.Config config2 = bitmap.getConfig();
        if (config2 == null) {
            return config;
        }
        int i = AnonymousClass1.a[config2.ordinal()];
        if (i == 1) {
            return Bitmap.Config.RGB_565;
        }
        if (i == 2) {
            return Bitmap.Config.ALPHA_8;
        }
        return Bitmap.Config.ARGB_8888;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PlatformBitmapFactory.java */
    /* renamed from: com.facebook.imagepipeline.b_.f$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            a = iArr;
            try {
                iArr[Bitmap.Config.RGB_565.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Bitmap.Config.ALPHA_8.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[Bitmap.Config.ARGB_8888.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private static void b(int i, int i2) {
        h.a(i > 0, "width must be > 0");
        h.a(i2 > 0, "height must be > 0");
    }

    private static void c(int i, int i2) {
        h.a(i >= 0, "x must be >= 0");
        h.a(i2 >= 0, "y must be >= 0");
    }

    private static void b(Bitmap bitmap, int i, int i2, int i3, int i4) {
        h.a(i + i3 <= bitmap.getWidth(), "x + width must be <= bitmap.width()");
        h.a(i2 + i4 <= bitmap.getHeight(), "y + height must be <= bitmap.height()");
    }

    private static void a(Bitmap bitmap, Bitmap bitmap2) {
        bitmap2.setDensity(bitmap.getDensity());
        if (Build.VERSION.SDK_INT >= 12) {
            bitmap2.setHasAlpha(bitmap.hasAlpha());
        }
        if (Build.VERSION.SDK_INT >= 19) {
            bitmap2.setPremultiplied(bitmap.isPremultiplied());
        }
    }
}
