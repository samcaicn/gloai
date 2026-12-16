package f.b.a.u;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.annotation.Nullable;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.lang.ref.WeakReference;

/* compiled from: KeyframeParser.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class q {
    public static SparseArrayCompat<WeakReference<Interpolator>> b;
    public static final Interpolator a = new LinearInterpolator();

    /* renamed from: c, reason: collision with root package name */
    public static JsonReader.a f767c = JsonReader.a.a(new String[]{"t", "s", f.g.a.i.e.u, "o", "i", "h", "to", "ti"});

    @Nullable
    public static WeakReference<Interpolator> a(int i) {
        WeakReference<Interpolator> weakReference;
        synchronized (q.class) {
            weakReference = (WeakReference) e().get(i);
        }
        return weakReference;
    }

    public static <T> f.b.a.w.a<T> b(JsonReader jsonReader, f.b.a.d dVar, float f2, j0<T> j0Var, boolean z) {
        if (z) {
            return c(dVar, jsonReader, f2, j0Var);
        }
        return d(jsonReader, f2, j0Var);
    }

    public static <T> f.b.a.w.a<T> c(f.b.a.d dVar, JsonReader jsonReader, float f2, j0<T> j0Var) {
        Interpolator interpolator;
        jsonReader.d();
        PointF pointF = null;
        PointF pointF2 = null;
        T t = null;
        T t2 = null;
        PointF pointF3 = null;
        PointF pointF4 = null;
        boolean z = false;
        float f3 = 0.0f;
        while (jsonReader.N()) {
            switch (jsonReader.W(f767c)) {
                case 0:
                    f3 = (float) jsonReader.P();
                    break;
                case 1:
                    t = j0Var.a(jsonReader, f2);
                    break;
                case 2:
                    t2 = j0Var.a(jsonReader, f2);
                    break;
                case 3:
                    pointF = p.e(jsonReader, f2);
                    break;
                case 4:
                    pointF2 = p.e(jsonReader, f2);
                    break;
                case 5:
                    if (jsonReader.Q() != 1) {
                        z = false;
                        break;
                    } else {
                        z = true;
                        break;
                    }
                case 6:
                    pointF3 = p.e(jsonReader, f2);
                    break;
                case 7:
                    pointF4 = p.e(jsonReader, f2);
                    break;
                default:
                    jsonReader.Y();
                    break;
            }
        }
        jsonReader.L();
        if (z) {
            interpolator = a;
            t2 = t;
        } else if (pointF != null && pointF2 != null) {
            float f4 = -f2;
            pointF.x = f.b.a.v.g.b(pointF.x, f4, f2);
            pointF.y = f.b.a.v.g.b(pointF.y, -100.0f, 100.0f);
            pointF2.x = f.b.a.v.g.b(pointF2.x, f4, f2);
            float b2 = f.b.a.v.g.b(pointF2.y, -100.0f, 100.0f);
            pointF2.y = b2;
            int i = f.b.a.v.h.i(pointF.x, pointF.y, pointF2.x, b2);
            WeakReference<Interpolator> a2 = a(i);
            Interpolator interpolator2 = a2 != null ? a2.get() : null;
            if (a2 == null || interpolator2 == null) {
                interpolator2 = PathInterpolatorCompat.create(pointF.x / f2, pointF.y / f2, pointF2.x / f2, pointF2.y / f2);
                try {
                    f(i, new WeakReference(interpolator2));
                } catch (ArrayIndexOutOfBoundsException unused) {
                }
            }
            interpolator = interpolator2;
        } else {
            interpolator = a;
        }
        f.b.a.w.a<T> aVar = new f.b.a.w.a<>(dVar, t, t2, interpolator, f3, null);
        aVar.m = pointF3;
        aVar.n = pointF4;
        return aVar;
    }

    public static <T> f.b.a.w.a<T> d(JsonReader jsonReader, float f2, j0<T> j0Var) {
        return new f.b.a.w.a<>(j0Var.a(jsonReader, f2));
    }

    public static SparseArrayCompat<WeakReference<Interpolator>> e() {
        if (b == null) {
            b = new SparseArrayCompat<>();
        }
        return b;
    }

    public static void f(int i, WeakReference<Interpolator> weakReference) {
        synchronized (q.class) {
            b.put(i, weakReference);
        }
    }
}
