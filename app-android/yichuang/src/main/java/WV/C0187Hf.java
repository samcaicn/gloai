package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Hf, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final class C0187Hf {
    public final Object a;
    public final InterfaceC1886sq b;
    public final Object c;
    public final Throwable d;

    public C0187Hf(Object obj, InterfaceC1886sq interfaceC1886sq, Object obj2, Throwable th) {
        this.a = obj;
        this.b = interfaceC1886sq;
        this.c = obj2;
        this.d = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0187Hf)) {
            return false;
        }
        C0187Hf c0187Hf = (C0187Hf) obj;
        if (AbstractC1190hx.a(this.a, c0187Hf.a) && AbstractC1190hx.a(this.b, c0187Hf.b) && AbstractC1190hx.a(this.c, c0187Hf.c) && AbstractC1190hx.a(this.d, c0187Hf.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i = 0;
        Object obj = this.a;
        if (obj == null) {
            hashCode = 0;
        } else {
            hashCode = obj.hashCode();
        }
        int i2 = hashCode * 961;
        InterfaceC1886sq interfaceC1886sq = this.b;
        if (interfaceC1886sq == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = interfaceC1886sq.hashCode();
        }
        int i3 = (i2 + hashCode2) * 31;
        Object obj2 = this.c;
        if (obj2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = obj2.hashCode();
        }
        int i4 = (i3 + hashCode3) * 31;
        Throwable th = this.d;
        if (th != null) {
            i = th.hashCode();
        }
        return i4 + i;
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=null, onCancellation=" + this.b + ", idempotentResume=" + this.c + ", cancelCause=" + this.d + ')';
    }
}
