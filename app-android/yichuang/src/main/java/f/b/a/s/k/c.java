package f.b.a.s.k;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.Layer;
import f.b.a.k;
import f.b.a.q.c.p;
import f.b.a.v.h;

/* compiled from: ImageLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c extends a {
    public final Paint w;
    public final Rect x;
    public final Rect y;

    @Nullable
    public f.b.a.q.c.a<ColorFilter, ColorFilter> z;

    public c(f.b.a.f fVar, Layer layer) {
        super(fVar, layer);
        this.w = new f.b.a.q.a(3);
        this.x = new Rect();
        this.y = new Rect();
    }

    @Nullable
    public final Bitmap I() {
        return this.n.q(this.o.k());
    }

    @Override // f.b.a.s.k.a, f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        if (I() != null) {
            rectF.set(0.0f, 0.0f, r3.getWidth() * h.e(), r3.getHeight() * h.e());
            this.m.mapRect(rectF);
        }
    }

    @Override // f.b.a.s.k.a, f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        super.g(t, cVar);
        if (t == k.C) {
            if (cVar == null) {
                this.z = null;
            } else {
                this.z = new p(cVar);
            }
        }
    }

    @Override // f.b.a.s.k.a
    public void s(@NonNull Canvas canvas, Matrix matrix, int i) {
        Bitmap I = I();
        if (I == null || I.isRecycled()) {
            return;
        }
        float e2 = h.e();
        this.w.setAlpha(i);
        f.b.a.q.c.a<ColorFilter, ColorFilter> aVar = this.z;
        if (aVar != null) {
            this.w.setColorFilter(aVar.h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.x.set(0, 0, I.getWidth(), I.getHeight());
        this.y.set(0, 0, (int) (I.getWidth() * e2), (int) (I.getHeight() * e2));
        canvas.drawBitmap(I, this.x, this.y, this.w);
        canvas.restore();
    }
}
