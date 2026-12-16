package f.a.c;

import android.graphics.Matrix;
import android.graphics.RectF;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class e6 {

    /* renamed from: c, reason: collision with root package name */
    public static final RectF f438c = new RectF(-1000.0f, -1000.0f, 1000.0f, 1000.0f);
    public final Matrix a;
    public final Matrix b;

    public e6(boolean z, int i, RectF rectF) {
        if (!((rectF.width() == 0.0f || rectF.height() == 0.0f) ? false : true)) {
            throw new IllegalArgumentException("TF");
        }
        Matrix matrix = new Matrix();
        matrix.setScale(z ? -1.0f : 1.0f, 1.0f);
        matrix.postRotate(i);
        Matrix matrix2 = new Matrix();
        matrix2.setRectToRect(f438c, rectF, Matrix.ScaleToFit.FILL);
        matrix.setConcat(matrix2, matrix);
        this.a = matrix;
        Matrix matrix3 = new Matrix();
        matrix.invert(matrix3);
        this.b = matrix3;
    }
}
