package com.lynx.tasm.image.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import com.lynx.tasm.base.TraceEvent;
import com.volcengine.zeus.transform.ZeusTransformUtils;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RadiusImageProcessor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public class f extends com.lynx.tasm.image.e {
    private static final PorterDuffXfermode a = new PorterDuffXfermode(PorterDuff.Mode.DST_OUT);
    private final Paint b;
    private final Path c;

    /* renamed from: d, reason: collision with root package name */
    private float[] f17d;

    public f(com.lynx.tasm.image.e eVar) {
        super(eVar);
        this.b = new Paint(1);
        this.c = new Path();
    }

    @Override // com.lynx.tasm.image.e
    public void b(Canvas canvas, com.lynx.d.b<Bitmap> bVar, com.lynx.tasm.image.c cVar) {
        int i;
        TraceEvent.a("image.RadiusImageProcessor.onProcess");
        float[] a2 = cVar.a();
        if (a2 == null) {
            super.b(canvas, bVar, cVar);
            return;
        }
        int i2 = cVar.i();
        int j = cVar.j();
        if (ZeusTransformUtils.instanceOf(canvas, com.lynx.tasm.image.a.class)) {
            i = 0;
        } else {
            this.b.setXfermode(null);
            i = canvas.saveLayer(new RectF(0.0f, 0.0f, i2, j), this.b, 31);
        }
        super.b(canvas, bVar, cVar);
        int c = cVar.c();
        int d2 = cVar.d();
        a(c, d2, cVar.e(), cVar.f(), a2);
        this.c.reset();
        this.c.setFillType(Path.FillType.INVERSE_EVEN_ODD);
        this.c.addRoundRect(new RectF(c, d2, i2 - r11, j - r15), this.f17d, Path.Direction.CW);
        this.b.setXfermode(a);
        canvas.drawPath(this.c, this.b);
        if (!ZeusTransformUtils.instanceOf(canvas, com.lynx.tasm.image.a.class)) {
            canvas.restoreToCount(i);
        }
        TraceEvent.b("image.RadiusImageProcessor.onProcess");
    }

    private void a(int i, int i2, int i3, int i4, float[] fArr) {
        int i5;
        if (this.f17d == null) {
            this.f17d = new float[8];
        }
        for (int i6 = 0; i6 < fArr.length; i6++) {
            switch (i6) {
                case 0:
                case 6:
                    i5 = i;
                    break;
                case 1:
                case 3:
                    i5 = i2;
                    break;
                case 2:
                case 4:
                    i5 = i3;
                    break;
                case 5:
                case 7:
                    i5 = i4;
                    break;
                default:
                    i5 = 0;
                    break;
            }
            this.f17d[i6] = Math.max(fArr[i6] - i5, 0.0f);
        }
    }
}
