package glide.g_.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: BitmapResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class e implements glide.g_.a.j.k.s<Bitmap>, glide.g_.a.j.k.o {
    public final Bitmap a;
    public final glide.g_.a.j.k.x.e b;

    public e(@NonNull Bitmap bitmap, @NonNull glide.g_.a.j.k.x.e eVar) {
        glide.g_.a.p.i.e(bitmap, "Bitmap must not be null");
        this.a = bitmap;
        glide.g_.a.p.i.e(eVar, "BitmapPool must not be null");
        this.b = eVar;
    }

    @Nullable
    public static e d(@Nullable Bitmap bitmap, @NonNull glide.g_.a.j.k.x.e eVar) {
        if (bitmap == null) {
            return null;
        }
        return new e(bitmap, eVar);
    }

    @Override // glide.g_.a.j.k.s
    public void a() {
        this.b.c(this.a);
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.a;
    }

    @Override // glide.g_.a.j.k.s
    @NonNull
    public Class<Bitmap> c() {
        return Bitmap.class;
    }

    @Override // glide.g_.a.j.k.s
    public int getSize() {
        return glide.g_.a.p.j.g(this.a);
    }

    @Override // glide.g_.a.j.k.o
    public void initialize() {
        this.a.prepareToDraw();
    }
}
