package f.b.a.s.k;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.airbnb.lottie.model.layer.Layer;
import f.b.a.s.j.j;
import java.util.Collections;
import java.util.List;

/* compiled from: ShapeLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e extends a {
    public final f.b.a.q.b.d w;

    public e(f.b.a.f fVar, Layer layer) {
        super(fVar, layer);
        f.b.a.q.b.d dVar = new f.b.a.q.b.d(fVar, this, new j("__container", layer.l(), false));
        this.w = dVar;
        dVar.b(Collections.emptyList(), Collections.emptyList());
    }

    @Override // f.b.a.s.k.a
    public void C(f.b.a.s.d dVar, int i, List<f.b.a.s.d> list, f.b.a.s.d dVar2) {
        this.w.c(dVar, i, list, dVar2);
    }

    @Override // f.b.a.s.k.a, f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        this.w.d(rectF, this.m, z);
    }

    @Override // f.b.a.s.k.a
    public void s(@NonNull Canvas canvas, Matrix matrix, int i) {
        this.w.f(canvas, matrix, i);
    }
}
