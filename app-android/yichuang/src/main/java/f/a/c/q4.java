package f.a.c;

import android.opengl.GLES20;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class q4 {
    public static final float[] p;
    public static final float[] q;
    public static final FloatBuffer r;
    public static final FloatBuffer s;

    /* renamed from: f, reason: collision with root package name */
    public int[] f537f;
    public int[] g;
    public int[] h;
    public int j;
    public int k;
    public int l;
    public int m;
    public l4 o;
    public int i = -1;
    public f.a.b.e n = new f.a.b.e();
    public FloatBuffer a = s;

    /* renamed from: c, reason: collision with root package name */
    public int f534c = 2;

    /* renamed from: d, reason: collision with root package name */
    public int f535d = 2 << 2;
    public int b = 8 / 2;

    /* renamed from: e, reason: collision with root package name */
    public int f536e = 8;

    static {
        float[] fArr = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        p = fArr;
        float[] fArr2 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        q = fArr2;
        r = d1.e(fArr);
        s = d1.e(fArr2);
    }

    public q4(l4 l4Var) {
        this.o = l4Var;
    }

    public final void a() {
        int[] iArr = this.f537f;
        if (iArr != null) {
            GLES20.glDeleteFramebuffers(1, iArr, 0);
            this.f537f = null;
        }
        int[] iArr2 = this.g;
        if (iArr2 != null) {
            i1.j(1, iArr2);
            this.g = null;
        }
        int[] iArr3 = this.h;
        if (iArr3 != null) {
            GLES20.glDeleteRenderbuffers(1, iArr3, 0);
            this.h = null;
        }
    }
}
