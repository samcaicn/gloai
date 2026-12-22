package f.g_.a.j.l.y;

import android.content.Context;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import f.g_.a.j.l.n;
import f.g_.a.j.l.o;
import f.g_.a.j.l.r;
import f.g_.a.j.m.d.z;
import java.io.InputStream;

/* compiled from: MediaStoreVideoThumbLoader.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class d implements n<Uri, InputStream> {
    public final Context a;

    /* compiled from: MediaStoreVideoThumbLoader.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static class a implements o<Uri, InputStream> {
        public final Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // f.g_.a.j.l.o
        @NonNull
        public n<Uri, InputStream> b(r rVar) {
            return new d(this.a);
        }
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // f.g_.a.j.l.n
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public n.a<InputStream> b(@NonNull Uri uri, int i, int i2, @NonNull f.g_.a.j.f fVar) {
        if (f.g_.a.j.j.p.b.d(i, i2) && e(fVar)) {
            return new n.a<>(new f.g_.a.o.d(uri), f.g_.a.j.j.p.c.f(this.a, uri));
        }
        return null;
    }

    @Override // f.g_.a.j.l.n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri) {
        return f.g_.a.j.j.p.b.c(uri);
    }

    public final boolean e(f.g_.a.j.f fVar) {
        Long l = (Long) fVar.c(z.f1239d);
        return l != null && l.longValue() == -1;
    }
}
