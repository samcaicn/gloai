package glide.g_.a.j.m.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m implements glide.g_.a.j.i<Drawable> {
    public final glide.g_.a.j.i<Bitmap> b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1229c;

    public m(glide.g_.a.j.i<Bitmap> iVar, boolean z) {
        this.b = iVar;
        this.f1229c = z;
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // glide.g_.a.j.i
    @NonNull
    public glide.g_.a.j.k.s<Drawable> b(@NonNull Context context, @NonNull glide.g_.a.j.k.s<Drawable> sVar, int i, int i2) {
        glide.g_.a.j.k.x.e f2 = glide.g_.a.b.c(context).f();
        Drawable drawable = sVar.get();
        glide.g_.a.j.k.s<Bitmap> a = l.a(f2, drawable, i, i2);
        if (a == null) {
            if (!this.f1229c) {
                return sVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        glide.g_.a.j.k.s<Bitmap> b = this.b.b(context, a, i, i2);
        if (b.equals(a)) {
            b.a();
            return sVar;
        }
        return d(context, b);
    }

    public glide.g_.a.j.i<BitmapDrawable> c() {
        return this;
    }

    public final glide.g_.a.j.k.s<Drawable> d(Context context, glide.g_.a.j.k.s<Bitmap> sVar) {
        return s.d(context.getResources(), sVar);
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.b.equals(((m) obj).b);
        }
        return false;
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
