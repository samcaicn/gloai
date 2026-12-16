package f.g.a.j.m.d;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class g implements f.g.a.j.g<ByteBuffer, Bitmap> {
    public final k a;

    public g(k kVar) {
        this.a = kVar;
    }

    @Override // f.g.a.j.g
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public f.g.a.j.k.s<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull f.g.a.j.f fVar) {
        return this.a.f(f.g.a.p.a.f(byteBuffer), i, i2, fVar);
    }

    @Override // f.g.a.j.g
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f.g.a.j.f fVar) {
        return this.a.q(byteBuffer);
    }
}
