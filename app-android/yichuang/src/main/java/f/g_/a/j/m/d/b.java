package f.g_.a.j.m.d;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;

/* compiled from: BitmapDrawableEncoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class b implements f.g_.a.j.h<BitmapDrawable> {
    public final f.g_.a.j.k.x.e a;
    public final f.g_.a.j.h<Bitmap> b;

    public b(f.g_.a.j.k.x.e eVar, f.g_.a.j.h<Bitmap> hVar) {
        this.a = eVar;
        this.b = hVar;
    }

    @Override // f.g_.a.j.h
    @NonNull
    public EncodeStrategy b(@NonNull f.g_.a.j.f fVar) {
        return this.b.b(fVar);
    }

    @Override // f.g_.a.j.a
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull f.g_.a.j.k.s<BitmapDrawable> sVar, @NonNull File file, @NonNull f.g_.a.j.f fVar) {
        return this.b.a(new e(sVar.get().getBitmap(), this.a), file, fVar);
    }
}
