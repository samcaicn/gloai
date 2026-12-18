package glide.g_.a.j.m.d;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapTransformation.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public abstract class f implements glide.g_.a.j.i<Bitmap> {
    @Override // glide.g_.a.j.i
    @NonNull
    public final glide.g_.a.j.k.s<Bitmap> b(@NonNull Context context, @NonNull glide.g_.a.j.k.s<Bitmap> sVar, int i, int i2) {
        if (glide.g_.a.p.j.s(i, i2)) {
            glide.g_.a.j.k.x.e f2 = glide.g_.a.b.c(context).f();
            Bitmap bitmap = sVar.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap c2 = c(f2, bitmap, i, i2);
            return bitmap.equals(c2) ? sVar : e.d(c2, f2);
        }
        throw new IllegalArgumentException("Cannot apply transformation on width: " + i + " or height: " + i2 + " less than or equal to zero and not Target.SIZE_ORIGINAL");
    }

    public abstract Bitmap c(@NonNull glide.g_.a.j.k.x.e eVar, @NonNull Bitmap bitmap, int i, int i2);
}
