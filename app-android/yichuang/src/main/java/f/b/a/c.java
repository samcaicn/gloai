package f.b.a;

import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;

/* compiled from: L.java */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public static boolean a;
    public static boolean b;

    /* renamed from: c, reason: collision with root package name */
    public static String[] f631c;

    /* renamed from: d, reason: collision with root package name */
    public static long[] f632d;

    /* renamed from: e, reason: collision with root package name */
    public static int f633e;

    /* renamed from: f, reason: collision with root package name */
    public static int f634f;

    public static void a(String str) {
        if (b) {
            int i = f633e;
            if (i == 20) {
                f634f++;
                return;
            }
            f631c[i] = str;
            f632d[i] = System.nanoTime();
            TraceCompat.beginSection(str);
            f633e++;
        }
    }

    public static float b(String str) {
        int i = f634f;
        if (i > 0) {
            f634f = i - 1;
            return 0.0f;
        }
        if (!b) {
            return 0.0f;
        }
        int i2 = f633e - 1;
        f633e = i2;
        if (i2 != -1) {
            if (str.equals(f631c[i2])) {
                TraceCompat.endSection();
                return ((float) (System.nanoTime() - f632d[f633e])) / 1000000.0f;
            }
            throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f631c[f633e] + ".");
        }
        throw new IllegalStateException("Can't end trace section. There are none.");
    }
}
