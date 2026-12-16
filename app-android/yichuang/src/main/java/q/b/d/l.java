package q.b.d;

import java.util.List;

/* compiled from: LeafNode.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_12_035.dex */
public abstract class l extends m {
    public Object d;

    @Override // q.b.d.m
    public final boolean A() {
        return this.d instanceof e;
    }

    @Override // q.b.d.m
    public String b(String str) {
        o0();
        return super.b(str);
    }

    @Override // q.b.d.m
    public String h(String str) {
        if (A()) {
            return super.h(str);
        }
        return H().equals(str) ? (String) this.d : "";
    }

    @Override // q.b.d.m
    public m i(String str, String str2) {
        if (!A() && str.equals(H())) {
            this.d = str2;
        } else {
            o0();
            super.i(str, str2);
        }
        return this;
    }

    @Override // q.b.d.m
    public final e j() {
        o0();
        return (e) this.d;
    }

    @Override // q.b.d.m
    public String k() {
        return B() ? P().k() : "";
    }

    public String m0() {
        return h(H());
    }

    @Override // q.b.d.m
    /* renamed from: n0, reason: merged with bridge method [inline-methods] */
    public l s(m mVar) {
        l lVar = (l) super.s(mVar);
        if (A()) {
            lVar.d = ((e) this.d).clone();
        }
        return lVar;
    }

    @Override // q.b.d.m
    public int o() {
        return 0;
    }

    public final void o0() {
        if (A()) {
            return;
        }
        Object obj = this.d;
        e eVar = new e();
        this.d = eVar;
        if (obj != null) {
            eVar.x(H(), (String) obj);
        }
    }

    @Override // q.b.d.m
    public void t(String str) {
    }

    @Override // q.b.d.m
    public m u() {
        return this;
    }

    @Override // q.b.d.m
    public List<m> v() {
        return m.c;
    }

    @Override // q.b.d.m
    public boolean z(String str) {
        o0();
        return super.z(str);
    }
}
