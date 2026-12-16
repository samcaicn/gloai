package g;

import javax.annotation.Nullable;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SegmentPool.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class p {

    @Nullable
    static o a;
    static long b;

    private p() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static o a() {
        synchronized (p.class) {
            o oVar = a;
            if (oVar != null) {
                a = oVar.f1632f;
                oVar.f1632f = null;
                b -= 8192;
                return oVar;
            }
            return new o();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(o oVar) {
        if (oVar.f1632f != null || oVar.f1633g != null) {
            throw new IllegalArgumentException();
        }
        if (oVar.f1630d) {
            return;
        }
        synchronized (p.class) {
            long j = b;
            if (j + 8192 > 65536) {
                return;
            }
            b = j + 8192;
            oVar.f1632f = a;
            oVar.c = 0;
            oVar.b = 0;
            a = oVar;
        }
    }
}
