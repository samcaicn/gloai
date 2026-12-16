package WV;

import java.util.Iterator;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dM, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0894dM extends AbstractC1088gM implements Iterator {
    public C0958eM a;
    public C0958eM b;
    public final /* synthetic */ int c;

    public C0894dM(C0958eM c0958eM, C0958eM c0958eM2, int i) {
        this.c = i;
        this.a = c0958eM2;
        this.b = c0958eM;
    }

    @Override // WV.AbstractC1088gM
    public final void a(C0958eM c0958eM) {
        C0958eM c0958eM2;
        C0958eM c0958eM3 = null;
        if (this.a == c0958eM && c0958eM == this.b) {
            this.b = null;
            this.a = null;
        }
        C0958eM c0958eM4 = this.a;
        if (c0958eM4 == c0958eM) {
            switch (this.c) {
                case 0:
                    c0958eM2 = c0958eM4.d;
                    break;
                default:
                    c0958eM2 = c0958eM4.c;
                    break;
            }
            this.a = c0958eM2;
        }
        C0958eM c0958eM5 = this.b;
        if (c0958eM5 == c0958eM) {
            C0958eM c0958eM6 = this.a;
            if (c0958eM5 != c0958eM6 && c0958eM6 != null) {
                c0958eM3 = b(c0958eM5);
            }
            this.b = c0958eM3;
        }
    }

    public final C0958eM b(C0958eM c0958eM) {
        switch (this.c) {
            case 0:
                return c0958eM.c;
            default:
                return c0958eM.d;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        C0958eM c0958eM;
        C0958eM c0958eM2 = this.b;
        C0958eM c0958eM3 = this.a;
        if (c0958eM2 != c0958eM3 && c0958eM3 != null) {
            c0958eM = b(c0958eM2);
        } else {
            c0958eM = null;
        }
        this.b = c0958eM;
        return c0958eM2;
    }
}
