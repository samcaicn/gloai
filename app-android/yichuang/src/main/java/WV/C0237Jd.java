package WV;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Jd, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0237Jd implements Iterator {
    public int a;
    public final /* synthetic */ C0263Kd b;

    public C0237Jd(C0263Kd c0263Kd) {
        this.b = c0263Kd;
        this.a = c0263Kd.c.size() - 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a >= 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        ArrayList arrayList = this.b.c;
        int i = this.a;
        this.a = i - 1;
        return ((C0185Hd) arrayList.get(i)).a;
    }
}
