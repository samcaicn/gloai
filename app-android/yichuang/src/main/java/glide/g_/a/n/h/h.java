package glide.g_.a.n.h;

import androidx.annotation.NonNull;

/* compiled from: SimpleTarget.java */
@Deprecated
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class h<Z> extends a<Z> {

    /* renamed from: b, reason: collision with root package name */
    public final int f78694b;

    /* renamed from: c, reason: collision with root package name */
    public final int f78695c;

    public h() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public h(int i2, int i3) {
        this.f78694b = i2;
        this.f78695c = i3;
    }

    @Override // glide.g_.a.n.h.j
    public void a(@NonNull i iVar) {
    }

    @Override // glide.g_.a.n.h.j
    public final void g(@NonNull i iVar) {
        if (glide.g_.a.p.j.s(this.f78694b, this.f78695c)) {
            iVar.e(this.f78694b, this.f78695c);
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + this.f78694b + " and height: " + this.f78695c + ", either provide dimensions in the constructor or call override()");
    }
}
