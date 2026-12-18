package glide.g_.a.j.l.y;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import glide.g_.a.j.j.j;
import glide.g_.a.j.l.g;
import glide.g_.a.j.l.m;
import glide.g_.a.j.l.n;
import glide.g_.a.j.l.o;
import glide.g_.a.j.l.r;
import java.io.InputStream;

/* compiled from: HttpGlideUrlLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a implements n<g, InputStream> {
    public static final glide.g_.a.j.e<Integer> b = glide.g_.a.j.e.f("com.bumptech.glide.load.model.stream.HttpGlideUrlLoader.Timeout", 2500);

    @Nullable
    public final m<g, g> a;

    /* compiled from: HttpGlideUrlLoader.java */
    /* renamed from: glide.g_.a.j.l.y.a$a, reason: collision with other inner class name */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class C0057a implements o<g, InputStream> {
        public final m<g, g> a = new m<>(500);

        @Override // glide.g_.a.j.l.o
        @NonNull
        public n<g, InputStream> b(r rVar) {
            return new a(this.a);
        }
    }

    public a(@Nullable m<g, g> mVar) {
        this.a = mVar;
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull g gVar, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        m<g, g> mVar = this.a;
        if (mVar != null) {
            g a = mVar.a(gVar, 0, 0);
            if (a == null) {
                this.a.b(gVar, 0, 0, gVar);
            } else {
                gVar = a;
            }
        }
        return new n.a<>(gVar, new j(gVar, ((Integer) fVar.c(b)).intValue()));
    }

    @Override // glide.g_.a.j.l.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull g gVar) {
        return true;
    }
}
