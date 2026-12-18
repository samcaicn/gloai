package glide.g_.a.j.k.y;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import glide.g_.a.j.k.s;
import glide.g_.a.j.k.y.h;

/* compiled from: LruResourceCache.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g extends glide.g_.a.p.f<glide.g_.a.j.c, s<?>> implements h {

    /* renamed from: d, reason: collision with root package name */
    public h.a f1178d;

    public g(long j) {
        super(j);
    }

    @Override // glide.g_.a.j.k.y.h
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // glide.g_.a.j.k.y.h
    @Nullable
    public /* bridge */ /* synthetic */ s c(@NonNull glide.g_.a.j.c cVar, @Nullable s sVar) {
        return (s) super.k(cVar, sVar);
    }

    @Override // glide.g_.a.j.k.y.h
    @Nullable
    public /* bridge */ /* synthetic */ s d(@NonNull glide.g_.a.j.c cVar) {
        return (s) super.l(cVar);
    }

    @Override // glide.g_.a.j.k.y.h
    public void e(@NonNull h.a aVar) {
        this.f1178d = aVar;
    }

    @Override // glide.g_.a.p.f
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(@Nullable s<?> sVar) {
        if (sVar == null) {
            return super.i(null);
        }
        return sVar.getSize();
    }

    @Override // glide.g_.a.p.f
    /* renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(@NonNull glide.g_.a.j.c cVar, @Nullable s<?> sVar) {
        h.a aVar = this.f1178d;
        if (aVar == null || sVar == null) {
            return;
        }
        aVar.a(sVar);
    }
}
