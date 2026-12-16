package f.b.a.s.k;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.Layer;
import f.b.a.p;
import f.b.a.q.c.n;
import f.b.a.s.i.k;
import f.b.a.s.j.j;
import f.b.a.v.h;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: TextLayer.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends f.b.a.s.k.a {
    public final Paint A;
    public final Map<f.b.a.s.c, List<f.b.a.q.b.d>> B;
    public final LongSparseArray<String> C;
    public final n D;
    public final f.b.a.f E;
    public final f.b.a.d F;

    @Nullable
    public f.b.a.q.c.a<Integer, Integer> G;

    @Nullable
    public f.b.a.q.c.a<Integer, Integer> H;

    @Nullable
    public f.b.a.q.c.a<Float, Float> I;

    @Nullable
    public f.b.a.q.c.a<Float, Float> J;

    @Nullable
    public f.b.a.q.c.a<Float, Float> K;
    public final StringBuilder w;
    public final RectF x;
    public final Matrix y;
    public final Paint z;

    /* compiled from: TextLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class a extends Paint {
        public a(g gVar, int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public class b extends Paint {
        public b(g gVar, int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* compiled from: TextLayer.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public g(f.b.a.f fVar, Layer layer) {
        super(fVar, layer);
        f.b.a.s.i.b bVar;
        f.b.a.s.i.b bVar2;
        f.b.a.s.i.a aVar;
        f.b.a.s.i.a aVar2;
        this.w = new StringBuilder(2);
        this.x = new RectF();
        this.y = new Matrix();
        this.z = new a(this, 1);
        this.A = new b(this, 1);
        this.B = new HashMap();
        this.C = new LongSparseArray<>();
        this.E = fVar;
        this.F = layer.a();
        n a2 = layer.q().a();
        this.D = a2;
        a2.a(this);
        h(a2);
        k r = layer.r();
        if (r != null && (aVar2 = r.a) != null) {
            f.b.a.q.c.a<Integer, Integer> a3 = aVar2.a();
            this.G = a3;
            a3.a(this);
            h(this.G);
        }
        if (r != null && (aVar = r.b) != null) {
            f.b.a.q.c.a<Integer, Integer> a4 = aVar.a();
            this.H = a4;
            a4.a(this);
            h(this.H);
        }
        if (r != null && (bVar2 = r.f730c) != null) {
            f.b.a.q.c.a<Float, Float> a5 = bVar2.a();
            this.I = a5;
            a5.a(this);
            h(this.I);
        }
        if (r == null || (bVar = r.f731d) == null) {
            return;
        }
        f.b.a.q.c.a<Float, Float> a6 = bVar.a();
        this.J = a6;
        a6.a(this);
        h(this.J);
    }

    public final void I(DocumentData.Justification justification, Canvas canvas, float f2) {
        int i = c.a[justification.ordinal()];
        if (i == 2) {
            canvas.translate(-f2, 0.0f);
        } else {
            if (i != 3) {
                return;
            }
            canvas.translate((-f2) / 2.0f, 0.0f);
        }
    }

    public final String J(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!V(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        if (this.C.containsKey(j)) {
            return (String) this.C.get(j);
        }
        this.w.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.w.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.w.toString();
        this.C.put(j, sb);
        return sb;
    }

    public final void K(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void L(f.b.a.s.c cVar, Matrix matrix, float f2, DocumentData documentData, Canvas canvas) {
        List<f.b.a.q.b.d> S = S(cVar);
        for (int i = 0; i < S.size(); i++) {
            Path path = S.get(i).getPath();
            path.computeBounds(this.x, false);
            this.y.set(matrix);
            this.y.preTranslate(0.0f, (-documentData.g) * h.e());
            this.y.preScale(f2, f2);
            path.transform(this.y);
            if (documentData.k) {
                O(path, this.z, canvas);
                O(path, this.A, canvas);
            } else {
                O(path, this.A, canvas);
                O(path, this.z, canvas);
            }
        }
    }

    public final void M(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.k) {
            K(str, this.z, canvas);
            K(str, this.A, canvas);
        } else {
            K(str, this.A, canvas);
            K(str, this.z, canvas);
        }
    }

    public final void N(String str, DocumentData documentData, Canvas canvas, float f2) {
        int i = 0;
        while (i < str.length()) {
            String J = J(str, i);
            i += J.length();
            M(J, documentData, canvas);
            float measureText = this.z.measureText(J, 0, 1);
            float f3 = documentData.e / 10.0f;
            f.b.a.q.c.a<Float, Float> aVar = this.J;
            if (aVar != null) {
                f3 += aVar.h().floatValue();
            }
            canvas.translate(measureText + (f3 * f2), 0.0f);
        }
    }

    public final void O(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void P(String str, DocumentData documentData, Matrix matrix, f.b.a.s.b bVar, Canvas canvas, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            f.b.a.s.c cVar = (f.b.a.s.c) this.F.c().get(f.b.a.s.c.c(str.charAt(i), bVar.a(), bVar.c()));
            if (cVar != null) {
                L(cVar, matrix, f3, documentData, canvas);
                float b2 = ((float) cVar.b()) * f3 * h.e() * f2;
                float f4 = documentData.e / 10.0f;
                f.b.a.q.c.a<Float, Float> aVar = this.J;
                if (aVar != null) {
                    f4 += aVar.h().floatValue();
                }
                canvas.translate(b2 + (f4 * f2), 0.0f);
            }
        }
    }

    public final void Q(DocumentData documentData, Matrix matrix, f.b.a.s.b bVar, Canvas canvas) {
        f.b.a.q.c.a<Float, Float> aVar = this.K;
        float floatValue = (aVar == null ? documentData.c : aVar.h().floatValue()) / 100.0f;
        float g = h.g(matrix);
        String str = documentData.a;
        float e2 = documentData.f * h.e();
        List<String> U = U(str);
        int size = U.size();
        for (int i = 0; i < size; i++) {
            String str2 = U.get(i);
            float T = T(str2, bVar, floatValue, g);
            canvas.save();
            I(documentData.d, canvas, T);
            canvas.translate(0.0f, (i * e2) - (((size - 1) * e2) / 2.0f));
            P(str2, documentData, matrix, bVar, canvas, g, floatValue);
            canvas.restore();
        }
    }

    public final void R(DocumentData documentData, f.b.a.s.b bVar, Matrix matrix, Canvas canvas) {
        float g = h.g(matrix);
        Typeface D = this.E.D(bVar.a(), bVar.c());
        if (D == null) {
            return;
        }
        String str = documentData.a;
        p C = this.E.C();
        if (C == null) {
            this.z.setTypeface(D);
            f.b.a.q.c.a<Float, Float> aVar = this.K;
            this.z.setTextSize((aVar == null ? documentData.c : aVar.h().floatValue()) * h.e());
            this.A.setTypeface(this.z.getTypeface());
            this.A.setTextSize(this.z.getTextSize());
            float e2 = documentData.f * h.e();
            List<String> U = U(str);
            int size = U.size();
            for (int i = 0; i < size; i++) {
                String str2 = U.get(i);
                I(documentData.d, canvas, this.A.measureText(str2));
                canvas.translate(0.0f, (i * e2) - (((size - 1) * e2) / 2.0f));
                N(str2, documentData, canvas, g);
                canvas.setMatrix(matrix);
            }
            return;
        }
        C.a(str);
        throw null;
    }

    public final List<f.b.a.q.b.d> S(f.b.a.s.c cVar) {
        if (this.B.containsKey(cVar)) {
            return this.B.get(cVar);
        }
        List<j> a2 = cVar.a();
        int size = a2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new f.b.a.q.b.d(this.E, this, a2.get(i)));
        }
        this.B.put(cVar, arrayList);
        return arrayList;
    }

    public final float T(String str, f.b.a.s.b bVar, float f2, float f3) {
        float f4 = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            f.b.a.s.c cVar = (f.b.a.s.c) this.F.c().get(f.b.a.s.c.c(str.charAt(i), bVar.a(), bVar.c()));
            if (cVar != null) {
                f4 = (float) (f4 + (cVar.b() * f2 * h.e() * f3));
            }
        }
        return f4;
    }

    public final List<String> U(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    public final boolean V(int i) {
        return Character.getType(i) == 16 || Character.getType(i) == 27 || Character.getType(i) == 6 || Character.getType(i) == 28 || Character.getType(i) == 19;
    }

    @Override // f.b.a.s.k.a, f.b.a.q.b.e
    public void d(RectF rectF, Matrix matrix, boolean z) {
        super.d(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.F.b().width(), this.F.b().height());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // f.b.a.s.k.a, f.b.a.s.e
    public <T> void g(T t, @Nullable f.b.a.w.c<T> cVar) {
        super.g(t, cVar);
        if (t == f.b.a.k.a) {
            f.b.a.q.c.a<Integer, Integer> aVar = this.G;
            if (aVar != null) {
                aVar.m(cVar);
                return;
            }
            if (cVar == 0) {
                if (aVar != null) {
                    B(aVar);
                }
                this.G = null;
                return;
            } else {
                f.b.a.q.c.p pVar = new f.b.a.q.c.p(cVar);
                this.G = pVar;
                pVar.a(this);
                h(this.G);
                return;
            }
        }
        if (t == f.b.a.k.b) {
            f.b.a.q.c.a<Integer, Integer> aVar2 = this.H;
            if (aVar2 != null) {
                aVar2.m(cVar);
                return;
            }
            if (cVar == 0) {
                if (aVar2 != null) {
                    B(aVar2);
                }
                this.H = null;
                return;
            } else {
                f.b.a.q.c.p pVar2 = new f.b.a.q.c.p(cVar);
                this.H = pVar2;
                pVar2.a(this);
                h(this.H);
                return;
            }
        }
        if (t == f.b.a.k.o) {
            f.b.a.q.c.a<Float, Float> aVar3 = this.I;
            if (aVar3 != null) {
                aVar3.m(cVar);
                return;
            }
            if (cVar == 0) {
                if (aVar3 != null) {
                    B(aVar3);
                }
                this.I = null;
                return;
            } else {
                f.b.a.q.c.p pVar3 = new f.b.a.q.c.p(cVar);
                this.I = pVar3;
                pVar3.a(this);
                h(this.I);
                return;
            }
        }
        if (t == f.b.a.k.p) {
            f.b.a.q.c.a<Float, Float> aVar4 = this.J;
            if (aVar4 != null) {
                aVar4.m(cVar);
                return;
            }
            if (cVar == 0) {
                if (aVar4 != null) {
                    B(aVar4);
                }
                this.J = null;
                return;
            } else {
                f.b.a.q.c.p pVar4 = new f.b.a.q.c.p(cVar);
                this.J = pVar4;
                pVar4.a(this);
                h(this.J);
                return;
            }
        }
        if (t == f.b.a.k.B) {
            if (cVar == 0) {
                f.b.a.q.c.a<Float, Float> aVar5 = this.K;
                if (aVar5 != null) {
                    B(aVar5);
                }
                this.K = null;
                return;
            }
            f.b.a.q.c.p pVar5 = new f.b.a.q.c.p(cVar);
            this.K = pVar5;
            pVar5.a(this);
            h(this.K);
        }
    }

    @Override // f.b.a.s.k.a
    public void s(Canvas canvas, Matrix matrix, int i) {
        canvas.save();
        if (!this.E.l0()) {
            canvas.setMatrix(matrix);
        }
        DocumentData h = this.D.h();
        f.b.a.s.b bVar = this.F.g().get(h.b);
        if (bVar == null) {
            canvas.restore();
            return;
        }
        f.b.a.q.c.a<Integer, Integer> aVar = this.G;
        if (aVar != null) {
            this.z.setColor(aVar.h().intValue());
        } else {
            this.z.setColor(h.h);
        }
        f.b.a.q.c.a<Integer, Integer> aVar2 = this.H;
        if (aVar2 != null) {
            this.A.setColor(aVar2.h().intValue());
        } else {
            this.A.setColor(h.i);
        }
        int intValue = ((this.u.h() == null ? 100 : this.u.h().h().intValue()) * 255) / 100;
        this.z.setAlpha(intValue);
        this.A.setAlpha(intValue);
        f.b.a.q.c.a<Float, Float> aVar3 = this.I;
        if (aVar3 != null) {
            this.A.setStrokeWidth(aVar3.h().floatValue());
        } else {
            this.A.setStrokeWidth(h.j * h.e() * h.g(matrix));
        }
        if (this.E.l0()) {
            Q(h, matrix, bVar, canvas);
        } else {
            R(h, bVar, matrix, canvas);
        }
        canvas.restore();
    }
}
