package glide.g_.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: FitCenter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class o extends f {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(glide.g_.a.j.c.a);

    @Override // glide.g_.a.j.c
    public void a(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // glide.g_.a.j.m.d.f
    public Bitmap c(@NonNull glide.g_.a.j.k.x.e eVar, @NonNull Bitmap bitmap, int i, int i2) {
        return x.e(eVar, bitmap, i, i2);
    }

    @Override // glide.g_.a.j.c
    public boolean equals(Object obj) {
        return obj instanceof o;
    }

    @Override // glide.g_.a.j.c
    public int hashCode() {
        return 1572326941;
    }
}
