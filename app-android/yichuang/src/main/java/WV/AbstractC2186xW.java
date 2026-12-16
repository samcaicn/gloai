package WV;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.os.Trace;
import android.util.Log;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.xW, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC2186xW {
    public static final C2250yW a;
    public static final NA b;

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, WV.yW] */
    static {
        MV.a("TypefaceCompat static init");
        ?? obj = new Object();
        new ConcurrentHashMap();
        a = obj;
        b = new NA(16);
        Trace.endSection();
    }

    public static Typeface a(Context context, C0533Uo[] c0533UoArr, int i) {
        MV.a("TypefaceCompat.createFromFontInfo");
        try {
            a.getClass();
            Typeface typeface = null;
            try {
                FontFamily c = C2250yW.c(c0533UoArr, context.getContentResolver());
                if (c != null) {
                    typeface = new Typeface.CustomFallbackBuilder(c).setStyle(C2250yW.b(c, i).getStyle()).build();
                }
            } catch (Exception e) {
                Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            }
            return typeface;
        } finally {
            Trace.endSection();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0028, code lost:
    
        if (r0.equals(r3) == false) goto L15;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [WV.hL, java.lang.Object, java.lang.Runnable] */
    /* JADX WARN: Type inference failed for: r5v6, types: [java.lang.Object, WV.wW] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Typeface b(android.content.Context r12, WV.InterfaceC0377Oo r13, android.content.res.Resources r14, int r15, java.lang.String r16, int r17, int r18, WV.C0875d3 r19) {
        /*
            Method dump skipped, instructions count: 585
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC2186xW.b(android.content.Context, WV.Oo, android.content.res.Resources, int, java.lang.String, int, int, WV.d3):android.graphics.Typeface");
    }

    public static Typeface c(Resources resources, int i, String str, int i2, int i3) {
        Typeface typeface;
        a.getClass();
        try {
            Font build = new Font.Builder(resources, i).build();
            typeface = new Typeface.CustomFallbackBuilder(new FontFamily.Builder(build).build()).setStyle(build.getStyle()).build();
        } catch (Exception e) {
            Log.w("TypefaceCompatApi29Impl", "Font load failed", e);
            typeface = null;
        }
        if (typeface != null) {
            b.b(d(resources, i, str, i2, i3), typeface);
        }
        return typeface;
    }

    public static String d(Resources resources, int i, String str, int i2, int i3) {
        return resources.getResourcePackageName(i) + '-' + str + '-' + i2 + '-' + i + '-' + i3;
    }
}
