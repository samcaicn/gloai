package WV;

import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.fM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C1023fM extends AbstractC1088gM implements Iterator {
    public C0958eM a;
    public boolean b = true;
    public final /* synthetic */ C1153hM c;

    public C1023fM(C1153hM c1153hM) {
        this.c = c1153hM;
    }

    @Override // WV.AbstractC1088gM
    public final void a(C0958eM c0958eM) {
        boolean z;
        C0958eM c0958eM2 = this.a;
        if (c0958eM == c0958eM2) {
            C0958eM c0958eM3 = c0958eM2.d;
            this.a = c0958eM3;
            if (c0958eM3 == null) {
                z = true;
            } else {
                z = false;
            }
            this.b = z;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b) {
            if (this.c.a == null) {
                return false;
            }
            return true;
        }
        C0958eM c0958eM = this.a;
        if (c0958eM == null || c0958eM.c == null) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0958eM c0958eM;
        if (this.b) {
            this.b = false;
            this.a = this.c.a;
        } else {
            C0958eM c0958eM2 = this.a;
            if (c0958eM2 != null) {
                c0958eM = c0958eM2.c;
            } else {
                c0958eM = null;
            }
            this.a = c0958eM;
        }
        return this.a;
    }
}
