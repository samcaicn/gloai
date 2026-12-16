package WV;

import com.google.protobuf.UninitializedMessageException;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.kr, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public class C1376kr implements SC, Cloneable {
    public final AbstractC1823rr a;
    public AbstractC1823rr b;

    public C1376kr(AbstractC1823rr abstractC1823rr) {
        this.a = abstractC1823rr;
        if (!abstractC1823rr.k()) {
            this.b = (AbstractC1823rr) abstractC1823rr.h(EnumC1760qr.d, null, null);
            return;
        }
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // WV.SC
    public final boolean a() {
        return AbstractC1823rr.j(this.b, false);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final AbstractC1823rr c() {
        AbstractC1823rr d = d();
        d.getClass();
        if (AbstractC1823rr.j(d, true)) {
            return d;
        }
        throw new UninitializedMessageException();
    }

    public final Object clone() {
        C1376kr c1376kr = (C1376kr) this.a.h(EnumC1760qr.e, null, null);
        c1376kr.b = d();
        return c1376kr;
    }

    public AbstractC1823rr d() {
        if (!this.b.k()) {
            return this.b;
        }
        this.b.l();
        return this.b;
    }

    public /* bridge */ RC e() {
        return d();
    }

    public void f() {
        AbstractC1823rr abstractC1823rr = (AbstractC1823rr) this.a.h(EnumC1760qr.d, null, null);
        C2109wJ.c.b(abstractC1823rr).c(abstractC1823rr, this.b);
        this.b = abstractC1823rr;
    }

    public final C1376kr g(AbstractC1823rr abstractC1823rr) {
        if (this.a.equals(abstractC1823rr)) {
            return this;
        }
        if (!this.b.k()) {
            f();
        }
        AbstractC1823rr abstractC1823rr2 = this.b;
        C2109wJ.c.b(abstractC1823rr2).c(abstractC1823rr2, abstractC1823rr);
        return this;
    }
}
