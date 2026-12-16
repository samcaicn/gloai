package f.a.c;

import android.content.Context;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class c0 {
    public static final float[] u;
    public static final float[] v;
    public static final FloatBuffer w;
    public static final FloatBuffer x;
    public int g;
    public int h;
    public f.a.b.c k;

    /* renamed from: f, reason: collision with root package name */
    public int f422f = -1;
    public int l = -1;
    public float m = 1.0f;
    public int n = -1;
    public float o = 1.0f;
    public int p = -1;
    public float q = 1.0f;
    public int r = -1;
    public float s = 1.0f;
    public n6 t = null;
    public int i = -1;
    public int j = -1;
    public FloatBuffer a = x;

    /* renamed from: c, reason: collision with root package name */
    public int f419c = 2;

    /* renamed from: d, reason: collision with root package name */
    public int f420d = 2 << 2;
    public int b = 8 / 2;

    /* renamed from: e, reason: collision with root package name */
    public int f421e = 8;

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        u = fArr;
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        v = fArr2;
        w = d1.e(fArr);
        x = d1.e(fArr2);
    }

    public c0(Context context, f.a.b.c cVar) {
        this.k = null;
        this.k = cVar;
        cVar.s();
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x01d2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int a(int r21, int r22, int r23, f.a.c.c0 r24) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f.a.c.c0.a(int, int, int, f.a.c.c0):int");
    }

    public final void b() {
        o6.b().c(this.t);
    }

    public final void c() {
        b();
        f.a.b.c cVar = this.k;
        if (cVar != null && cVar.a()) {
            this.k.i();
        }
        this.k = null;
    }
}
