package q.a.a;

/* compiled from: Subscription.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public final class p {
    public final Object a;
    public final n b;
    public volatile boolean c = true;

    public p(Object obj, n nVar) {
        this.a = obj;
        this.b = nVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.a == pVar.a && this.b.equals(pVar.b);
    }

    public int hashCode() {
        return this.a.hashCode() + this.b.f488f.hashCode();
    }
}
