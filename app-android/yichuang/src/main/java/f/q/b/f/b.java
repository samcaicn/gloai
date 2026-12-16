package f.q.b.f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import l.m.b.f;

/* compiled from: SVGABitmapByteArrayDecoder.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class b extends c<byte[]> {
    public static final b a = new b();

    @Override // f.q.b.f.c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap b(byte[] bArr, BitmapFactory.Options options) {
        f.f(bArr, "data");
        f.f(options, "ops");
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
    }
}
