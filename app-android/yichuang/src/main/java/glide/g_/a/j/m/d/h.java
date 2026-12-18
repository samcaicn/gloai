package glide.g_.a.j.m.d;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapImageDecoderResourceDecoder.java */
@RequiresApi(api = 28)
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public final class h implements glide.g_.a.j.g<ByteBuffer, Bitmap> {
    public final d a = new d();

    @Override // glide.g_.a.j.g
    @Nullable
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public glide.g_.a.j.k.s<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull glide.g_.a.j.f fVar) {
        return this.a.b(ImageDecoder.createSource(byteBuffer), i, i2, fVar);
    }

    @Override // glide.g_.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull glide.g_.a.j.f fVar) {
        return true;
    }
}
