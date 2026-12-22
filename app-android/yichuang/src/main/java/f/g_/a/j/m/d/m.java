package f.g_.a.j.m.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class m implements f.g_.a.j.i<Drawable> {
    public final f.g_.a.j.i<Bitmap> b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f1229c;

    public m(f.g_.a.j.i<Bitmap> iVar, boolean z) {
        this.b = iVar;
        this.f1229c = z;
    }

    @Override // f.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // f.g_.a.j.i
    @NonNull
    public f.g_.a.j.k.s<Drawable> b(@NonNull Context context, @NonNull f.g_.a.j.k.s<Drawable> sVar, int i, int i2) {
        f.g_.a.j.k.x.e f2 = f.g_.a.b.c(context).f();
        Drawable drawable = sVar.get();
        f.g_.a.j.k.s<Bitmap> a = l.a(f2, drawable, i, i2);
        if (a == null) {
            if (!this.f1229c) {
                return sVar;
            }
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
        f.g_.a.j.k.s<Bitmap> b = this.b.b(context, a, i, i2);
        if (b.equals(a)) {
            b.a();
            return sVar;
        }
        return d(context, b);
    }

    public f.g_.a.j.i<BitmapDrawable> c() {
        return this;
    }

    public final f.g_.a.j.k.s<Drawable> d(Context context, f.g_.a.j.k.s<Bitmap> sVar) {
        return s.d(context.getResources(), sVar);
    }

    @Override // f.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.b.equals(((m) obj).b);
        }
        return false;
    }

    @Override // f.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
