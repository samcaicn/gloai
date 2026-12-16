package f.q.b.f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import l.m.b.f;

/* compiled from: SVGABitmapFileDecoder.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public final class d extends c<String> {
    public static final d a = new d();

    @Override // f.q.b.f.c
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap b(String str, BitmapFactory.Options options) {
        f.f(str, "data");
        f.f(options, "ops");
        return BitmapFactory.decodeFile(str, options);
    }
}
