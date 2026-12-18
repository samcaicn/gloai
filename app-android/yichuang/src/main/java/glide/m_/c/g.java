package glide.m_.c;

/* compiled from: ResultPoint.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public class g {
    public final float a;
    public final float b;

    public g(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public static float a(g gVar, g gVar2, g gVar3) {
        float f2 = gVar2.a;
        float f3 = gVar2.b;
        return ((gVar3.a - f2) * (gVar.b - f3)) - ((gVar3.b - f3) * (gVar.a - f2));
    }

    public static float b(g gVar, g gVar2) {
        return glide.m_.c.k.l.a.a(gVar.a, gVar.b, gVar2.a, gVar2.b);
    }

    public static void e(g[] gVarArr) {
        g gVar;
        g gVar2;
        g gVar3;
        float b = b(gVarArr[0], gVarArr[1]);
        float b2 = b(gVarArr[1], gVarArr[2]);
        float b3 = b(gVarArr[0], gVarArr[2]);
        if (b2 >= b && b2 >= b3) {
            gVar = gVarArr[0];
            gVar2 = gVarArr[1];
            gVar3 = gVarArr[2];
        } else if (b3 >= b2 && b3 >= b) {
            gVar = gVarArr[1];
            gVar2 = gVarArr[0];
            gVar3 = gVarArr[2];
        } else {
            gVar = gVarArr[2];
            gVar2 = gVarArr[0];
            gVar3 = gVarArr[1];
        }
        if (a(gVar2, gVar, gVar3) < 0.0f) {
            g gVar4 = gVar3;
            gVar3 = gVar2;
            gVar2 = gVar4;
        }
        gVarArr[0] = gVar2;
        gVarArr[1] = gVar;
        gVarArr[2] = gVar3;
    }

    public final float c() {
        return this.a;
    }

    public final float d() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            g gVar = (g) obj;
            if (this.a == gVar.a && this.b == gVar.b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + Float.floatToIntBits(this.b);
    }

    public final String toString() {
        return "(" + this.a + ',' + this.b + ')';
    }
}
