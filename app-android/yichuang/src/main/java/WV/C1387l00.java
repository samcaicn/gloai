package WV;

import java.util.Comparator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.l00, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1387l00 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C0293Lh c0293Lh = (C0293Lh) obj;
        C0293Lh c0293Lh2 = (C0293Lh) obj2;
        long j = c0293Lh.c;
        long j2 = c0293Lh2.c;
        if (j != j2) {
            if (j < j2) {
                return 1;
            }
            return -1;
        }
        long j3 = c0293Lh.e;
        long j4 = c0293Lh2.e;
        if (j3 != j4) {
            if (j3 < j4) {
                return 1;
            }
            return -1;
        }
        return 0;
    }
}
