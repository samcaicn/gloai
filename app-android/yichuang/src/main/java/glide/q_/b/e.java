package glide.q_.b;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.lansosdk.svga.SVGAVideoEntity;
import l.m.b.f;

/* compiled from: SVGATool.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class e {
    public int a;
    public int b;
    public Drawable c;

    /* compiled from: SVGATool.kt */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
    public interface a {
        void a(Bitmap bitmap, long j);
    }

    public final glide.q_.b.g.c a() {
        Drawable drawable = this.c;
        if (!(drawable instanceof glide.q_.b.g.c)) {
            drawable = null;
        }
        return (glide.q_.b.g.c) drawable;
    }

    public final void b(Drawable drawable) {
        this.c = drawable;
    }

    public final void c(SVGAVideoEntity sVGAVideoEntity) {
        d(sVGAVideoEntity, new glide.q_.b.h.b());
    }

    public final void d(SVGAVideoEntity sVGAVideoEntity, glide.q_.b.h.b bVar) {
        if (sVGAVideoEntity == null) {
            b(null);
            return;
        }
        if (bVar == null) {
            bVar = new glide.q_.b.h.b();
        }
        glide.q_.b.g.c cVar = new glide.q_.b.g.c(sVGAVideoEntity, bVar);
        cVar.b(true);
        b(cVar);
    }

    public final void e(a aVar, int i, int i2) {
        long j;
        glide.f(aVar, "listener");
        glide.q_.b.g.c a2 = a();
        if (a2 != null) {
            a2.c(0);
            this.a = 0;
            SVGAVideoEntity a3 = a2.a();
            this.b = a3.l() - 1;
            glide.q_.b.g.b bVar = new glide.q_.b.g.b(a3, new glide.q_.b.h.b());
            int i3 = this.b;
            int i4 = this.a;
            int i5 = i3 - i4;
            long j2 = 0;
            long k = 1000000 / a3.k();
            long j3 = -1;
            long j4 = -1;
            while (i4 <= i5) {
                if (j2 >= 50000 + j4 || j4 == j3) {
                    glide.q_.b.g.c a4 = a();
                    if (a4 == null) {
                        return;
                    }
                    a4.c(i4);
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    bVar.a(new Canvas(createBitmap), i4, ImageView.ScaleType.FIT_CENTER);
                    if (aVar != null) {
                        glide.b(createBitmap, "bitmap");
                        aVar.a(createBitmap, j2);
                    }
                    j = j2;
                } else {
                    j = j4;
                }
                if (j2 > 10000000) {
                    return;
                }
                j2 += k;
                i4++;
                j4 = j;
                j3 = -1;
            }
        }
    }
}
