package glide.b_.a.v;

/* compiled from: MeanCalculator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f {
    public float a;
    public int b;

    public void a(float f2) {
        float f3 = this.a + f2;
        this.a = f3;
        int i = this.b + 1;
        this.b = i;
        if (i == Integer.MAX_VALUE) {
            this.a = f3 / 2.0f;
            this.b = i / 2;
        }
    }
}
