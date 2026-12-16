package com.facebook.imagepipeline.a.c;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import com.bytedance.android.openbroadcast.plugin.BroadcastPluginInitEntrance;
import com.facebook.imagepipeline.a.a.b;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* compiled from: AnimatedImageCompositor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d {
    private final com.facebook.imagepipeline.a.a.a a;
    private final a b;
    private final Paint c;

    /* compiled from: AnimatedImageCompositor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public interface a {
        com.facebook.common.g.a<Bitmap> a(int i);

        void a(int i, Bitmap bitmap);
    }

    public d(com.facebook.imagepipeline.a.a.a aVar, a aVar2) {
        com.facebook.imagepipeline.a.a.a aVar3 = (com.facebook.imagepipeline.a.a.a) ZeusTransformUtils.wrapperContextForParams(aVar, com.facebook.imagepipeline.a.a.a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        a aVar4 = (a) ZeusTransformUtils.wrapperContextForParams(aVar2, a.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        this.a = aVar3;
        this.b = aVar4;
        Paint paint = new Paint();
        this.c = paint;
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
    }

    public void a(int i, Bitmap bitmap) {
        Canvas canvas = new Canvas(bitmap);
        canvas.drawColor(0, PorterDuff.Mode.SRC);
        for (int a2 = !b(i) ? a(i - 1, canvas) : i; a2 < i; a2++) {
            com.facebook.imagepipeline.a.a.b a3 = this.a.a(a2);
            b.EnumC0127b enumC0127b = a3.g;
            if (enumC0127b != b.EnumC0127b.DISPOSE_TO_PREVIOUS) {
                if (a3.f == b.a.NO_BLEND) {
                    a(canvas, a3);
                }
                this.a.a(a2, canvas);
                this.b.a(a2, bitmap);
                if (enumC0127b == b.EnumC0127b.DISPOSE_TO_BACKGROUND) {
                    a(canvas, a3);
                }
            }
        }
        com.facebook.imagepipeline.a.a.b a4 = this.a.a(i);
        if (a4.f == b.a.NO_BLEND) {
            a(canvas, a4);
        }
        this.a.a(i, canvas);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: AnimatedImageCompositor.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public enum b {
        REQUIRED,
        NOT_REQUIRED,
        SKIP,
        ABORT;

        public static b valueOf(String str) {
            return (b) ZeusTransformUtils.preCheckCast(Enum.valueOf(b.class, str), b.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AnimatedImageCompositor.java */
    /* renamed from: com.facebook.imagepipeline.a.c.d$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.NOT_REQUIRED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.ABORT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.SKIP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private int a(int i, Canvas canvas) {
        while (i >= 0) {
            int i2 = AnonymousClass1.a[a(i).ordinal()];
            if (i2 == 1) {
                com.facebook.imagepipeline.a.a.b a2 = this.a.a(i);
                com.facebook.common.g.a<Bitmap> a3 = this.b.a(i);
                if (a3 != null) {
                    try {
                        canvas.drawBitmap((Bitmap) ZeusTransformUtils.preCheckCast(a3.a(), Bitmap.class, BroadcastPluginInitEntrance.LIVE_PLUGIN_PACKAGE_NAME), 0.0f, 0.0f, (Paint) null);
                        if (a2.g == b.EnumC0127b.DISPOSE_TO_BACKGROUND) {
                            a(canvas, a2);
                        }
                        return i + 1;
                    } finally {
                        a3.close();
                    }
                }
                if (b(i)) {
                    return i;
                }
            } else {
                if (i2 == 2) {
                    return i + 1;
                }
                if (i2 == 3) {
                    return i;
                }
            }
            i--;
        }
        return 0;
    }

    private void a(Canvas canvas, com.facebook.imagepipeline.a.a.b bVar) {
        canvas.drawRect(bVar.b, bVar.c, bVar.b + bVar.d, bVar.c + bVar.e, this.c);
    }

    private b a(int i) {
        com.facebook.imagepipeline.a.a.b a2 = this.a.a(i);
        b.EnumC0127b enumC0127b = a2.g;
        if (enumC0127b == b.EnumC0127b.DISPOSE_DO_NOT) {
            return b.REQUIRED;
        }
        if (enumC0127b == b.EnumC0127b.DISPOSE_TO_BACKGROUND) {
            if (a(a2)) {
                return b.NOT_REQUIRED;
            }
            return b.REQUIRED;
        }
        if (enumC0127b == b.EnumC0127b.DISPOSE_TO_PREVIOUS) {
            return b.SKIP;
        }
        return b.ABORT;
    }

    private boolean b(int i) {
        if (i == 0) {
            return true;
        }
        com.facebook.imagepipeline.a.a.b a2 = this.a.a(i);
        com.facebook.imagepipeline.a.a.b a3 = this.a.a(i - 1);
        if (a2.f == b.a.NO_BLEND && a(a2)) {
            return true;
        }
        return a3.g == b.EnumC0127b.DISPOSE_TO_BACKGROUND && a(a3);
    }

    private boolean a(com.facebook.imagepipeline.a.a.b bVar) {
        return bVar.b == 0 && bVar.c == 0 && bVar.d == this.a.e() && bVar.e == this.a.f();
    }
}
