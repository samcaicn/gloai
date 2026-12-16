package f.a.c;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class k6 {
    public static float[] s = {1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f};
    public static float[] t = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};
    public static float[] u = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};
    public FloatBuffer a;
    public FloatBuffer b;

    /* renamed from: c, reason: collision with root package name */
    public float[] f479c;

    /* renamed from: d, reason: collision with root package name */
    public int f480d;

    /* renamed from: e, reason: collision with root package name */
    public int f481e;

    /* renamed from: f, reason: collision with root package name */
    public int f482f;
    public int g = -1;
    public float h = 1.0f;
    public int i = -1;
    public float j = 1.0f;
    public int k = -1;
    public float l = 1.0f;
    public int m = -1;
    public float n = 1.0f;
    public f.a.b.c o = null;
    public int p = -1;
    public int q;
    public int r;

    public k6(int i, boolean z, int i2, int i3) {
        this.f480d = i;
        ByteBuffer allocateDirect = ByteBuffer.allocateDirect(32);
        allocateDirect.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer = allocateDirect.asFloatBuffer();
        this.a = asFloatBuffer;
        asFloatBuffer.put(u);
        this.a.position(0);
        this.f481e = i2;
        this.f482f = i3;
        if (z) {
            this.f479c = t;
        } else {
            this.f479c = s;
        }
        float[] fArr = this.f479c;
        float[] fArr2 = {a(fArr[0]), fArr[1], a(fArr[2]), fArr[3], a(fArr[4]), fArr[5], a(fArr[6]), fArr[7]};
        this.f479c = fArr2;
        ByteBuffer allocateDirect2 = ByteBuffer.allocateDirect(fArr2.length << 2);
        allocateDirect2.order(ByteOrder.nativeOrder());
        FloatBuffer asFloatBuffer2 = allocateDirect2.asFloatBuffer();
        this.b = asFloatBuffer2;
        asFloatBuffer2.put(this.f479c);
        this.b.position(0);
    }

    public static float a(float f2) {
        return f2 == 0.0f ? 1.0f : 0.0f;
    }
}
