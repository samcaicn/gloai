package f.g_.a.j.m.h;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import f.g_.a.j.k.s;
import java.security.MessageDigest;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements f.g_.a.j.i<GifDrawable> {
    public final f.g_.a.j.i<Bitmap> b;

    public e(f.g_.a.j.i<Bitmap> iVar) {
        f.g_.a.p.i.d(iVar);
        this.b = iVar;
    }

    @Override // f.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        this.b.a(messageDigest);
    }

    @Override // f.g_.a.j.i
    @NonNull
    public s<GifDrawable> b(@NonNull Context context, @NonNull s<GifDrawable> sVar, int i, int i2) {
        GifDrawable gifDrawable = sVar.get();
        s<Bitmap> eVar = new f.g_.a.j.m.d.e(gifDrawable.e(), f.g_.a.b.c(context).f());
        s<Bitmap> b = this.b.b(context, eVar, i, i2);
        if (!eVar.equals(b)) {
            eVar.a();
        }
        gifDrawable.m(this.b, b.get());
        return sVar;
    }

    @Override // f.g_.a.j.c
    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.b.equals(((e) obj).b);
        }
        return false;
    }

    @Override // f.g_.a.j.c
    public int hashCode() {
        return this.b.hashCode();
    }
}
