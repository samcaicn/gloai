package WV;

import java.io.File;
import java.util.ArrayList;
import java.util.regex.Pattern;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.cX, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0840cX extends AbstractC0318Mh {
    public C0267Kh a;

    @Override // WV.AbstractC0318Mh
    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        Pattern pattern = C0267Kh.e;
        C0267Kh c0267Kh = this.a;
        for (File file : c0267Kh.g(pattern)) {
            String d = C0267Kh.d(file.getName());
            if (d != null) {
                C0293Lh c0293Lh = new C0293Lh(d);
                c0293Lh.a = 2;
                arrayList.add(c0293Lh);
            }
        }
        for (File file2 : c0267Kh.g(C0267Kh.g)) {
            String d2 = C0267Kh.d(file2.getName());
            if (d2 != null) {
                C0293Lh c0293Lh2 = new C0293Lh(d2);
                c0293Lh2.a = 3;
                arrayList.add(c0293Lh2);
            }
        }
        for (File file3 : c0267Kh.g(C0267Kh.h)) {
            String d3 = C0267Kh.d(file3.getName());
            if (d3 != null) {
                C0293Lh c0293Lh3 = new C0293Lh(d3);
                c0293Lh3.a = 1;
                arrayList.add(c0293Lh3);
            }
        }
        return arrayList;
    }
}
