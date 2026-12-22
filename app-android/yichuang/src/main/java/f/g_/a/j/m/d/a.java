package f.g_.a.j.m.d;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;

/* compiled from: BitmapDrawableDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class a<DataType> implements f.g_.a.j.g<DataType, BitmapDrawable> {
    public final f.g_.a.j.g<DataType, Bitmap> a;
    public final Resources b;

    public a(@NonNull Resources resources, @NonNull f.g_.a.j.g<DataType, Bitmap> gVar) {
        f.g_.a.p.i.d(resources);
        this.b = resources;
        f.g_.a.p.i.d(gVar);
        this.a = gVar;
    }

    @Override // f.g_.a.j.g
    public boolean a(@NonNull DataType datatype, @NonNull f.g_.a.j.f fVar) {
        return this.a.a(datatype, fVar);
    }

    @Override // f.g_.a.j.g
    public f.g_.a.j.k.s<BitmapDrawable> b(@NonNull DataType datatype, int i, int i2, @NonNull f.g_.a.j.f fVar) {
        return s.d(this.b, this.a.b(datatype, i, i2, fVar));
    }
}
