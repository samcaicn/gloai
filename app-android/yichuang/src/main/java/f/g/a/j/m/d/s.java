package f.g.a.j.m.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: LazyBitmapDrawableResource.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class s implements f.g.a.j.k.s<BitmapDrawable>, f.g.a.j.k.o {
    public final Resources a;
    public final f.g.a.j.k.s<Bitmap> b;

    public s(@NonNull Resources resources, @NonNull f.g.a.j.k.s<Bitmap> sVar) {
        f.g.a.p.i.d(resources);
        this.a = resources;
        f.g.a.p.i.d(sVar);
        this.b = sVar;
    }

    @Nullable
    public static f.g.a.j.k.s<BitmapDrawable> d(@NonNull Resources resources, @Nullable f.g.a.j.k.s<Bitmap> sVar) {
        if (sVar == null) {
            return null;
        }
        return new s(resources, sVar);
    }

    @Override // f.g.a.j.k.s
    public void a() {
        this.b.a();
    }

    @Override // f.g.a.j.k.s
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.a, this.b.get());
    }

    @Override // f.g.a.j.k.s
    @NonNull
    public Class<BitmapDrawable> c() {
        return BitmapDrawable.class;
    }

    @Override // f.g.a.j.k.s
    public int getSize() {
        return this.b.getSize();
    }

    @Override // f.g.a.j.k.o
    public void initialize() {
        f.g.a.j.k.s<Bitmap> sVar = this.b;
        if (sVar instanceof f.g.a.j.k.o) {
            ((f.g.a.j.k.o) sVar).initialize();
        }
    }
}
