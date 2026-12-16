package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.dm, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0920dm {
    public final RC a;
    public final int b;

    public C0920dm(RC rc, int i) {
        this.a = rc;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0920dm) {
            C0920dm c0920dm = (C0920dm) obj;
            if (this.a == c0920dm.a && this.b == c0920dm.b) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.a) * 65535) + this.b;
    }
}
