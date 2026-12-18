package glide.g_.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* compiled from: UnitBitmapDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class y implements glide.g_.a.j.g<Bitmap, Bitmap> {

    /* compiled from: UnitBitmapDecoder.java */
    /* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
    public static final class a implements glide.g_.a.j.k.s<Bitmap> {
        public final Bitmap a;

        public a(@NonNull Bitmap bitmap) {
            this.a = bitmap;
        }

        @Override // glide.g_.a.j.k.s
        public void a() {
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
    }

    @Override // glide.g_.a.j.g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public glide.g_.a.j.k.s<Bitmap> b(@NonNull Bitmap bitmap, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return new a(bitmap);
    }

    @Override // glide.g_.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Bitmap bitmap, @NonNull glide.g_.a.j.f fVar) {
        return true;
    }
}
