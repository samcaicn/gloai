package glide.g_.a.j.m.h;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import glide.g_.a.j.k.s;
import java.security.MessageDigest;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements glide.g_.a.j.i<GifDrawable> {
    public final glide.g_.a.j.i<Bitmap> b;

    public e(glide.g_.a.j.i<Bitmap> iVar) {
        glide.g_.a.p.i.d(iVar);
        this.b = iVar;
    }

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // glide.g_.a.j.i
    @NonNull
    public s<GifDrawable> b(@NonNull Context context, @NonNull s<GifDrawable> sVar, int i, int i2) {
        GifDrawable gifDrawable = sVar.get();
        s<Bitmap> eVar = new glide.g_.a.j.m.d.e(gifDrawable.e(), glide.g_.a.b.c(context).f());
        s<Bitmap> b = this.b.b(context, eVar, i, i2);
        if (!eVar.equals(b)) {
            eVar.a();
        }
        gifDrawable.m(this.b, b.get());
        return sVar;
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.b.equals(((e) obj).b);
        }
        return false;
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
