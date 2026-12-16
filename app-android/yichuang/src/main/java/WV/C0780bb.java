package WV;

import java.util.ArrayList;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.bb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0780bb {
    public final /* synthetic */ C0844cb a;

    public C0780bb(C0844cb c0844cb) {
        this.a = c0844cb;
    }

    public final void a(C1360kb c1360kb) {
        C0844cb c0844cb = this.a;
        c0844cb.c = true;
        c0844cb.d = c1360kb;
        ArrayList arrayList = new ArrayList(c0844cb.b);
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            C0909db c0909db = (C0909db) obj;
            c0909db.c = c1360kb;
            c0909db.d = true;
            C1168hb c1168hb = c0909db.b;
            if (c1168hb != null) {
                c1168hb.a(c1360kb);
                c0909db.b = null;
                c0909db.d = false;
            }
        }
    }
}
