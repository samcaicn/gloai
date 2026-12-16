package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class OL extends LW {
    public C1217iL b;
    public C0115El c;
    public OC d;
    public C0759bG e;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, WV.LW, WV.OL] */
    /* JADX WARN: Type inference failed for: r3v2, types: [WV.iL, WV.tR] */
    /* JADX WARN: Type inference failed for: r3v4, types: [WV.El, WV.tR] */
    /* JADX WARN: Type inference failed for: r3v6, types: [WV.tR] */
    /* JADX WARN: Type inference failed for: r3v8, types: [WV.tR] */
    public static final OL b(C0294Li c0294Li) {
        C0008Ai i = c0294Li.i(8);
        C1217iL c1217iL = null;
        C0759bG c0759bG = null;
        OC oc = null;
        C0115El c0115El = null;
        if (i.a == 0) {
            return null;
        }
        ?? obj = new Object();
        int i2 = i.b;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return obj;
                    }
                    C0294Li p = c0294Li.p(16, false);
                    C0008Ai[] c0008AiArr = C0759bG.b;
                    if (p != null) {
                        p.b();
                        try {
                            p.c(C0759bG.b);
                        } finally {
                        }
                    }
                    obj.e = c0759bG;
                    obj.a = 3;
                    return obj;
                }
                C0294Li p2 = c0294Li.p(16, false);
                C0008Ai[] c0008AiArr2 = OC.b;
                if (p2 != null) {
                    p2.b();
                    try {
                        p2.c(OC.b);
                    } finally {
                    }
                }
                obj.d = oc;
                obj.a = 2;
                return obj;
            }
            C0294Li p3 = c0294Li.p(16, false);
            C0008Ai[] c0008AiArr3 = C0115El.c;
            if (p3 != null) {
                p3.b();
                try {
                    p3.c(C0115El.c);
                    ?? abstractC1925tR = new AbstractC1925tR(16);
                    abstractC1925tR.b = p3.o(8);
                } finally {
                }
            }
            obj.c = c0115El;
            obj.a = 1;
            return obj;
        }
        C0294Li p4 = c0294Li.p(16, false);
        C0008Ai[] c0008AiArr4 = C1217iL.c;
        if (p4 != null) {
            p4.b();
            try {
                p4.c(C1217iL.c);
                ?? abstractC1925tR2 = new AbstractC1925tR(16);
                abstractC1925tR2.b = p4.l(8);
            } finally {
            }
        }
        obj.b = c1217iL;
        obj.a = 0;
        return obj;
    }

    @Override // WV.LW
    public final void a(C0167Gl c0167Gl, int i) {
        c0167Gl.b(16, i);
        c0167Gl.b(this.a, i + 4);
        int i2 = this.a;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        return;
                    }
                    c0167Gl.i(this.e, i + 8, false);
                    return;
                }
                c0167Gl.i(this.d, i + 8, false);
                return;
            }
            c0167Gl.i(this.c, i + 8, false);
            return;
        }
        c0167Gl.i(this.b, i + 8, false);
    }
}
