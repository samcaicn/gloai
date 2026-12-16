package WV;

import java.util.ArrayList;
import java.util.List;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.tJ, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1917tJ {
    public final String a;
    public final F b;
    public final GP c;
    public final NF d;
    public final C0608Xl e;
    public final QG f;
    public final QG g = new QG(new G10(this));
    public final Object h;
    public final C0335My i;
    public List j;

    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, WV.My] */
    public C1917tJ(GP gp, NF nf, F f) {
        Object obj = new Object();
        this.h = obj;
        this.j = new ArrayList();
        this.c = gp;
        this.d = nf;
        this.b = f;
        this.a = gp.a;
        this.f = new QG(new BP(gp, 0));
        this.e = new C0608Xl();
        this.i = new Object();
        B10 b10 = new B10(0, this);
        synchronized (obj) {
            this.j.add(b10);
        }
    }
}
