package WV;

import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Kd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0263Kd implements Iterable {
    public boolean e;
    public boolean f;
    public final Handler a = new Handler();
    public final ArrayList c = new ArrayList();
    public final Runnable d = new Runnable() { // from class: WV.Gd
        @Override // java.lang.Runnable
        public final void run() {
            C0263Kd c0263Kd = C0263Kd.this;
            c0263Kd.f = false;
            ArrayList arrayList = c0263Kd.c;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                C0185Hd c0185Hd = (C0185Hd) arrayList.get(size);
                if (!c0185Hd.a()) {
                    C1809rd c1809rd = c0185Hd.a;
                    if (c1809rd.f()) {
                        c1809rd.z.a();
                    }
                }
            }
        }
    };
    public final int b = -1;

    /* JADX WARN: Code restructure failed: missing block: B:91:0x009b, code lost:
    
        if (r11 != false) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(int r15) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.C0263Kd.b(int):void");
    }

    public final void c() {
        ArrayList arrayList = this.c;
        int i = 2147450879;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C0185Hd c0185Hd = (C0185Hd) arrayList.get(size);
            if (c0185Hd.a()) {
                c0185Hd.a.m(1, i);
                i -= 32768;
            } else {
                return;
            }
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C0237Jd(this);
    }
}
