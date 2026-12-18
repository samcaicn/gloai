package glide.g_.a.j.m.d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: ResourceBitmapDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class u implements glide.g_.a.j.g<Uri, Bitmap> {
    public final glide.g_.a.j.m.f.d a;
    public final glide.g_.a.j.k.x.e b;

    public u(glide.g_.a.j.m.f.d dVar, glide.g_.a.j.k.x.e eVar) {
        this.a = dVar;
        this.b = eVar;
    }

    @Override // glide.g_.a.j.g
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public glide.g_.a.j.k.s<Bitmap> b(@NonNull Uri uri, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        glide.g_.a.j.k.s<Drawable> b = this.a.b(uri, i, i2, fVar);
        if (b == null) {
            return null;
        }
        return l.a(this.b, b.get(), i, i2);
    }

    @Override // glide.g_.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Uri uri, @NonNull glide.g_.a.j.f fVar) {
        return "android.resource".equals(uri.getScheme());
    }
}
