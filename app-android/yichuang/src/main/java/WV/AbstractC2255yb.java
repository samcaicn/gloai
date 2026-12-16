package WV;

import android.graphics.Bitmap;
import java.nio.ByteBuffer;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.yb, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2255yb {
    public static Bitmap a(C2127wb c2127wb) {
        C1871sb c1871sb;
        C1744qb c1744qb = c2127wb.c;
        if (c1744qb != null) {
            C2191xb c2191xb = c2127wb.b;
            int i = c2191xb.c;
            int i2 = c2191xb.d;
            long j = i * i2;
            if (i > 0 && i2 > 0 && j <= 2305843009213693951L) {
                if (c1744qb.a == 0) {
                    c1871sb = new C1871sb(null, ByteBuffer.wrap(c1744qb.b));
                } else {
                    C1807rb c1807rb = c1744qb.c;
                    KO ko = c1807rb.b;
                    long j2 = c1807rb.c;
                    JO jo = JO.c;
                    c1871sb = new C1871sb(c1807rb.b, ko.g(j2));
                }
                try {
                    ByteBuffer byteBuffer = c1871sb.b;
                    if (byteBuffer.capacity() <= 0) {
                        return null;
                    }
                    Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    createBitmap.copyPixelsFromBuffer(byteBuffer);
                    c1871sb.close();
                    return createBitmap;
                } finally {
                    try {
                        c1871sb.close();
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        return null;
    }

    public static C0730aq b(C2127wb c2127wb) {
        Bitmap a = a(c2127wb);
        if (a == null) {
            return null;
        }
        C0730aq c0730aq = new C0730aq();
        int width = a.getWidth();
        int height = a.getHeight();
        c0730aq.b = a;
        C0664Zp c0664Zp = c0730aq.a;
        c0664Zp.a = width;
        c0664Zp.b = height;
        return c0730aq;
    }
}
