package glide.g_.a.j.m.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a<DataType> implements glide.g_.a.j.g<DataType, BitmapDrawable> {
    public final glide.g_.a.j.g<DataType, Bitmap> a;
    public final Resources b;

    public a(@NonNull Resources resources, @NonNull glide.g_.a.j.g<DataType, Bitmap> gVar) {
        glide.g_.a.p.i.d(resources);
        this.b = resources;
        glide.g_.a.p.i.d(gVar);
        this.a = gVar;
    }

    @Override // glide.g_.a.j.g
    public boolean a(@NonNull DataType datatype, @NonNull glide.g_.a.j.f fVar) {
        return this.a.a(datatype, fVar);
    }

    @Override // glide.g_.a.j.g
    public glide.g_.a.j.k.s<BitmapDrawable> b(@NonNull DataType datatype, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return s.d(this.b, this.a.b(datatype, i, i2, fVar));
    }
}
