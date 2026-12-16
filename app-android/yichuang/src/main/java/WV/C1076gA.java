package WV;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.gA, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public final /* synthetic */ class C1076gA extends AbstractC1234ic implements InterfaceC1759qq, InterfaceC1511my {
    public final boolean g;

    public C1076gA(C1141hA c1141hA) {
        super(c1141hA, AbstractC0242Ji.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", true);
        this.g = false;
    }

    @Override // WV.InterfaceC1759qq
    public final Object a() {
        return this.b.getClass().getSimpleName();
    }

    public final InterfaceC1511my d() {
        if (this.g) {
            return this;
        }
        InterfaceC1511my interfaceC1511my = this.a;
        if (interfaceC1511my == null) {
            CK.a.getClass();
            this.a = this;
            return this;
        }
        return interfaceC1511my;
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof C1076gA) {
                C1076gA c1076gA = (C1076gA) obj;
                if (c().equals(c1076gA.c()) && this.d.equals(c1076gA.d) && this.e.equals(c1076gA.e) && this.b.equals(c1076gA.b)) {
                    return true;
                }
                return false;
            }
            if (obj instanceof C1076gA) {
                return obj.equals(d());
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.e.hashCode() + ((this.d.hashCode() + (c().hashCode() * 31)) * 31);
    }

    public final String toString() {
        InterfaceC1511my d = d();
        if (d != this) {
            return d.toString();
        }
        return "property " + this.d + " (Kotlin reflection is not available)";
    }
}
