package com.lynx.tasm.image.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.image.c;
import com.lynx.tasm.image.h;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ScaleImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class g extends com.lynx.tasm.image.e {
    private final Matrix a;
    private final Paint b;

    public g(com.lynx.tasm.image.e eVar) {
        super(eVar);
        this.a = new Matrix();
        Paint paint = new Paint(1);
        this.b = paint;
        paint.setFilterBitmap(true);
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        TraceEvent.a("image.ScaleImageProcessor.onProcess");
        int c = cVar.c();
        int d2 = cVar.d();
        int e2 = cVar.e();
        int f2 = cVar.f();
        int i = cVar.i();
        int j = cVar.j();
        boolean z = (c == 0 && d2 == 0 && e2 == 0 && f2 == 0) ? false : true;
        if (z) {
            int max = Math.max(0, (i - c) - e2);
            int max2 = Math.max(0, (j - d2) - f2);
            canvas.save();
            canvas.translate(c, d2);
            canvas.clipRect(0, 0, max, max2);
            i = max;
            j = max2;
        }
        if (cVar.q() != null) {
            Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite");
            h.a(i, j, bitmap.getWidth(), bitmap.getHeight(), cVar.g(), cVar.q(), cVar.p(), canvas, bitmap);
        } else {
            a(canvas, bVar, cVar, i, j);
        }
        if (z) {
            canvas.restore();
        }
        TraceEvent.b("image.ScaleImageProcessor.onProcess");
    }

    private void a(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar, int i, int i2) {
        float f2;
        Bitmap bitmap = (Bitmap) ZeusTransformUtils.preCheckCast(bVar.c(), Bitmap.class, "com.byted.broadcast.lite");
        this.a.reset();
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i3 = AnonymousClass1.a[cVar.g().ordinal()];
        float f3 = 1.0f;
        if (i3 == 1) {
            f3 = Math.min(i / width, i2 / height);
        } else if (i3 == 2) {
            f3 = Math.max(i / width, i2 / height);
        } else {
            if (i3 != 3) {
                f2 = 1.0f;
            } else {
                f3 = i / width;
                f2 = i2 / height;
            }
            this.a.setTranslate((i - width) / 2.0f, (i2 - height) / 2.0f);
            this.a.preScale(f3, f2, width / 2.0f, height / 2.0f);
            canvas.drawBitmap(bitmap, this.a, this.b);
        }
        f2 = f3;
        this.a.setTranslate((i - width) / 2.0f, (i2 - height) / 2.0f);
        this.a.preScale(f3, f2, width / 2.0f, height / 2.0f);
        canvas.drawBitmap(bitmap, this.a, this.b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ScaleImageProcessor.java */
    /* renamed from: com.lynx.tasm.image.b.g$1, reason: invalid class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[c.b.values().length];
            a = iArr;
            try {
                iArr[c.b.ASPECT_FIT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[c.b.ASPECT_FILL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[c.b.SCALE_TO_FILL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }
}
