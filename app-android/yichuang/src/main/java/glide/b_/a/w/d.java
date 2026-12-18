package glide.b_.a.w;

/* compiled from: ScaleXY.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d {
    public float a;
    public float b;

    public d(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public boolean a(float f2, float f3) {
        return this.a == f2 && this.b == f3;
    }

    public float b() {
        return this.a;
    }

    public float c() {
        return this.b;
    }

    public void d(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public String toString() {
        return b() + "x" + c();
    }

    public d() {
        this(1.0f, 1.0f);
    }
}
