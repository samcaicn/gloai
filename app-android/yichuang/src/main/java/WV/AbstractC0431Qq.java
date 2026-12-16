package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.Qq, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0431Qq extends AbstractC1234ic implements InterfaceC0405Pq, InterfaceC1511my, InterfaceC0068Cq {
    public final int g;
    public final int h;

    public AbstractC0431Qq(int i, Object obj, Class cls, String str, String str2) {
        super(obj, cls, str, str2, false);
        this.g = i;
        this.h = 0;
    }

    @Override // WV.InterfaceC0405Pq
    public final int b() {
        return this.g;
    }

    public final InterfaceC1511my d() {
        CK.a.getClass();
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [WV.my] */
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof AbstractC0431Qq) {
                AbstractC0431Qq abstractC0431Qq = (AbstractC0431Qq) obj;
                if (this.d.equals(abstractC0431Qq.d) && this.e.equals(abstractC0431Qq.e) && this.h == abstractC0431Qq.h && this.g == abstractC0431Qq.g && this.b.equals(abstractC0431Qq.b) && c().equals(abstractC0431Qq.c())) {
                    return true;
                }
                return false;
            }
            if (obj instanceof AbstractC0431Qq) {
                ?? r0 = this.a;
                if (r0 == 0) {
                    d();
                    this.a = this;
                } else {
                    this = r0;
                }
                return obj.equals(this);
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        c();
        return this.e.hashCode() + ((this.d.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC1511my interfaceC1511my = this.a;
        if (interfaceC1511my == null) {
            d();
            this.a = this;
            interfaceC1511my = this;
        }
        if (interfaceC1511my != this) {
            return interfaceC1511my.toString();
        }
        String str = this.d;
        if ("<init>".equals(str)) {
            return "constructor (Kotlin reflection is not available)";
        }
        return AbstractC1915tH.a("function ", str, " (Kotlin reflection is not available)");
    }
}
