package f.r.a.q.x;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: Sticker.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class f {
    public boolean h;
    public boolean i;
    public final float[] a = new float[9];
    public final float[] b = new float[8];
    public final float[] c = new float[2];
    public final float[] d = new float[8];
    public final float[] e = new float[8];

    /* renamed from: f, reason: collision with root package name */
    public final RectF f399f = new RectF();
    public final Matrix g = new Matrix();
    public boolean j = true;

    public boolean d(@NonNull float[] fArr) {
        Matrix matrix = new Matrix();
        matrix.setRotate(-h());
        f(this.d);
        k(this.e, this.d);
        matrix.mapPoints(this.b, this.e);
        matrix.mapPoints(this.c, fArr);
        h.a(this.f399f, this.b);
        RectF rectF = this.f399f;
        float[] fArr2 = this.c;
        return rectF.contains(fArr2[0], fArr2[1]);
    }

    public abstract void e(@NonNull Canvas canvas);

    public void f(@NonNull float[] fArr) {
        if (!this.h) {
            if (!this.i) {
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = q();
                fArr[3] = 0.0f;
                fArr[4] = 0.0f;
                fArr[5] = i();
                fArr[6] = q();
                fArr[7] = i();
                return;
            }
            fArr[0] = 0.0f;
            fArr[1] = i();
            fArr[2] = q();
            fArr[3] = i();
            fArr[4] = 0.0f;
            fArr[5] = 0.0f;
            fArr[6] = q();
            fArr[7] = 0.0f;
            return;
        }
        if (!this.i) {
            fArr[0] = q();
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
            fArr[3] = 0.0f;
            fArr[4] = q();
            fArr[5] = i();
            fArr[6] = 0.0f;
            fArr[7] = i();
            return;
        }
        fArr[0] = q();
        fArr[1] = i();
        fArr[2] = 0.0f;
        fArr[3] = i();
        fArr[4] = q();
        fArr[5] = 0.0f;
        fArr[6] = 0.0f;
        fArr[7] = 0.0f;
    }

    public void g(@NonNull PointF pointF) {
        pointF.set((q() * 1.0f) / 2.0f, (i() * 1.0f) / 2.0f);
    }

    public float h() {
        return m(this.g);
    }

    public abstract int i();

    public void j(@NonNull PointF pointF, @NonNull float[] fArr, @NonNull float[] fArr2) {
        g(pointF);
        fArr2[0] = pointF.x;
        fArr2[1] = pointF.y;
        k(fArr, fArr2);
        pointF.set(fArr[0], fArr[1]);
    }

    public void k(@NonNull float[] fArr, @NonNull float[] fArr2) {
        this.g.mapPoints(fArr, fArr2);
    }

    @NonNull
    public Matrix l() {
        return this.g;
    }

    public float m(@NonNull Matrix matrix) {
        return (float) Math.toDegrees(-Math.atan2(o(matrix, 1), o(matrix, 0)));
    }

    public float n(@NonNull Matrix matrix) {
        return (float) Math.sqrt(Math.pow(o(matrix, 0), 2.0d) + Math.pow(o(matrix, 3), 2.0d));
    }

    public float o(@NonNull Matrix matrix, @IntRange(from = 0, to = 9) int i) {
        matrix.getValues(this.a);
        return this.a[i];
    }

    public abstract int p();

    public abstract int q();

    public boolean r() {
        return this.j;
    }

    public boolean s() {
        return this.h;
    }

    public boolean t() {
        return this.i;
    }

    @NonNull
    public f u(boolean z) {
        this.h = z;
        return this;
    }

    @NonNull
    public f v(boolean z) {
        this.i = z;
        return this;
    }

    public f w(@Nullable Matrix matrix) {
        this.g.set(matrix);
        return this;
    }
}
