package glide.g_.a.n.h;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: CustomTarget.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class c<T> implements j<T> {

    /* renamed from: a, reason: collision with root package name */
    public final int f78688a;

    /* renamed from: b, reason: collision with root package name */
    public final int f78689b;

    /* renamed from: c, reason: collision with root package name */
    @Nullable
    public glide.g_.a.n.c f78690c;

    public c() {
        this(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public c(int i2, int i3) {
        if (glide.g_.a.p.j.s(i2, i3)) {
            this.f78688a = i2;
            this.f78689b = i3;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i2 + " and height: " + i3);
    }

    @Override // glide.g_.a.n.h.j
    public final void a(@NonNull i iVar) {
    }

    @Override // glide.g_.a.n.h.j
    public final void c(@Nullable glide.g_.a.n.c cVar) {
        this.f78690c = cVar;
    }

    @Override // glide.g_.a.n.h.j
    public void d(@Nullable Drawable drawable) {
    }

    @Override // glide.g_.a.n.h.j
    public void e(@Nullable Drawable drawable) {
    }

    @Override // glide.g_.a.n.h.j
    public final void g(@NonNull i iVar) {
        iVar.e(this.f78688a, this.f78689b);
    }

    @Override // glide.g_.a.n.h.j
    @Nullable
    public final glide.g_.a.n.c getRequest() {
        return this.f78690c;
    }

    @Override // glide.g_.a.k.i
    public void onDestroy() {
    }

    @Override // glide.g_.a.k.i
    public void onStart() {
    }

    @Override // glide.g_.a.k.i
    public void onStop() {
    }
}
