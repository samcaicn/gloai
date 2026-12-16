package f.b.a.s.j;

/* compiled from: GradientColor.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class c {
    public final float[] a;
    public final int[] b;

    public c(float[] fArr, int[] iArr) {
        this.a = fArr;
        this.b = iArr;
    }

    public int[] a() {
        return this.b;
    }

    public float[] b() {
        return this.a;
    }

    public int c() {
        return this.b.length;
    }

    public void d(c cVar, c cVar2, float f2) {
        if (cVar.b.length == cVar2.b.length) {
            for (int i = 0; i < cVar.b.length; i++) {
                this.a[i] = f.b.a.v.g.j(cVar.a[i], cVar2.a[i], f2);
                this.b[i] = f.b.a.v.b.c(f2, cVar.b[i], cVar2.b[i]);
            }
            return;
        }
        throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + cVar.b.length + " vs " + cVar2.b.length + ")");
    }
}
