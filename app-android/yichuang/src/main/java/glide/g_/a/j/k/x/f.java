package glide.g_.a.j.k.x;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: BitmapPoolAdapter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class f implements e {
    @Override // glide.g_.a.j.k.x.e
    public void a(int i) {
    }

    @Override // glide.g_.a.j.k.x.e
    public void b() {
    }

    @Override // glide.g_.a.j.k.x.e
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // glide.g_.a.j.k.x.e
    @NonNull
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // glide.g_.a.j.k.x.e
    @NonNull
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
