package f.q.b.f;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

/* compiled from: SVGABitmapDecoder.kt */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_10_035.dex */
public abstract class c<T> {
    public final Bitmap a(T t, int i, int i2) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = i > 0 && i2 > 0;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap b = b(t, options);
        if (!options.inJustDecodeBounds) {
            return b;
        }
        options.inSampleSize = a.a.a(options, i, i2);
        options.inJustDecodeBounds = false;
        return b(t, options);
    }

    public abstract Bitmap b(T t, BitmapFactory.Options options);
}
