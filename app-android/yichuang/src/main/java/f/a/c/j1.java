package f.a.c;

import com.LanSongSDK.box.Y;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class j1 {
    public static final float[] h;
    public static final float[] i;
    public static final FloatBuffer j;
    public static final FloatBuffer k;
    public static final float[] l;
    public static final float[] m;
    public static final FloatBuffer n;
    public static final FloatBuffer o;
    public FloatBuffer a;
    public FloatBuffer b;

    /* renamed from: c, reason: collision with root package name */
    public int f472c;

    /* renamed from: d, reason: collision with root package name */
    public int f473d;

    /* renamed from: e, reason: collision with root package name */
    public int f474e;

    /* renamed from: f, reason: collision with root package name */
    public int f475f;
    public float[] g;

    static {
        float[] fArr = {-0.5f, -0.5f, 0.5f, -0.5f, -0.5f, 0.5f, 0.5f, 0.5f};
        h = fArr;
        float[] fArr2 = {0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        i = fArr2;
        j = d1.e(fArr);
        k = d1.e(fArr2);
        float[] fArr3 = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
        l = fArr3;
        float[] fArr4 = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
        m = fArr4;
        n = d1.e(fArr3);
        o = d1.e(fArr4);
    }

    public j1(int i2) {
        int i3 = Y.b;
        int[] iArr = k1.a;
        if (i2 - 1 != 0) {
            this.a = n;
            this.b = o;
            this.g = m;
        } else {
            int i4 = Y.a;
            this.a = j;
            this.b = k;
            this.g = i;
        }
        this.f473d = 2;
        this.f474e = 2 << 2;
        this.f472c = 8 / 2;
        this.f475f = 8;
    }

    public static float a(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }

    public static float[] c(float[] fArr, boolean z, boolean z2) {
        if (z) {
            fArr = new float[]{a(fArr[0]), fArr[1], a(fArr[2]), fArr[3], a(fArr[4]), fArr[5], a(fArr[6]), fArr[7]};
        }
        return z2 ? new float[]{fArr[0], a(fArr[1]), fArr[2], a(fArr[3]), fArr[4], a(fArr[5]), fArr[6], a(fArr[7])} : fArr;
    }

    public final void b() {
        float[] fArr = l;
        this.a = d1.e(new float[]{fArr[0], fArr[1], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]});
    }

    public final void d() {
        this.b = d1.e(this.g);
    }

    public final void finalize() {
        super.finalize();
    }
}
