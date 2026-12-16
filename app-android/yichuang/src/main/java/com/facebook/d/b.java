package com.facebook.d;

/* compiled from: DefaultImageFormats.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public final class b {
    public static final c a = new c("JPEG", "jpeg");
    public static final c b = new c("PNG", "png");
    public static final c c = new c("GIF", "gif");
    public static final c d = new c("BMP", "bmp");
    public static final c e = new c("ICO", "ico");
    public static final c f = new c("WEBP_SIMPLE", "webp");
    public static final c g = new c("WEBP_LOSSLESS", "webp");
    public static final c h = new c("WEBP_EXTENDED", "webp");
    public static final c i = new c("WEBP_EXTENDED_WITH_ALPHA", "webp");
    public static final c j = new c("WEBP_ANIMATED", "webp");
    public static final c k = new c("HEIF", "heif");
    public static final c l = null;

    public static boolean a(c cVar) {
        return b(cVar) || cVar == j;
    }

    public static boolean b(c cVar) {
        return cVar == f || cVar == g || cVar == h || cVar == i;
    }

    public static boolean c(c cVar) {
        try {
            return cVar == com.facebook.imageutils.c.a();
        } catch (Throwable th) {
            com.facebook.common.d.a.b("DefaultImageFormats", "isHeifFormat error", th);
            return false;
        }
    }

    public static boolean d(c cVar) {
        c b2 = com.facebook.imageutils.c.b();
        return b2 != null && cVar == b2;
    }
}
