package WV;

import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: chromium-TrichromeWebViewGoogle.aab-stable-699813531 */
/* renamed from: WV.No, reason: case insensitive filesystem */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_9_039.dex */
public abstract class AbstractC0351No {
    public static final NA a = new NA(16);
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final C2243yP d;

    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.concurrent.ThreadFactory] */
    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), (ThreadFactory) new Object());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        b = threadPoolExecutor;
        c = new Object();
        d = new C2243yP(0);
    }

    public static String a(int i, List list) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            sb.append(((C0248Jo) list.get(i2)).f);
            sb.append("-");
            sb.append(i);
            if (i2 < list.size() - 1) {
                sb.append(";");
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004d A[Catch: all -> 0x009d, TRY_LEAVE, TryCatch #2 {all -> 0x009d, NameNotFoundException -> 0x0093, all -> 0x006d, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004d, B:20:0x0056, B:22:0x005c, B:25:0x0069, B:27:0x007e, B:30:0x008a, B:35:0x006e, B:36:0x0071, B:37:0x0072, B:39:0x002b, B:41:0x0033, B:44:0x0037, B:46:0x003b, B:48:0x0046, B:57:0x0093, B:24:0x0063), top: B:2:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0056 A[Catch: all -> 0x009d, TRY_ENTER, TryCatch #2 {all -> 0x009d, NameNotFoundException -> 0x0093, all -> 0x006d, blocks: (B:3:0x0008, B:5:0x0010, B:10:0x0019, B:11:0x001d, B:17:0x004d, B:20:0x0056, B:22:0x005c, B:25:0x0069, B:27:0x007e, B:30:0x008a, B:35:0x006e, B:36:0x0071, B:37:0x0072, B:39:0x002b, B:41:0x0033, B:44:0x0037, B:46:0x003b, B:48:0x0046, B:57:0x0093, B:24:0x0063), top: B:2:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static WV.C0325Mo b(java.lang.String r8, android.content.Context r9, java.util.List r10, int r11) {
        /*
            r0 = 1
            java.lang.String r1 = "getFontSync"
            WV.MV.a(r1)
            WV.NA r1 = WV.AbstractC0351No.a
            java.lang.Object r2 = r1.a(r8)     // Catch: java.lang.Throwable -> L9d
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L19
            WV.Mo r8 = new WV.Mo     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L19:
            WV.To r10 = WV.AbstractC0222Io.a(r9, r10)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L93 java.lang.Throwable -> L9d
            int r2 = r10.a     // Catch: java.lang.Throwable -> L9d
            r3 = 0
            java.util.List r10 = r10.b
            r4 = -3
            if (r2 == 0) goto L2b
            if (r2 == r0) goto L29
        L27:
            r2 = r4
            goto L4b
        L29:
            r2 = -2
            goto L4b
        L2b:
            java.lang.Object r2 = r10.get(r3)     // Catch: java.lang.Throwable -> L9d
            WV.Uo[] r2 = (WV.C0533Uo[]) r2     // Catch: java.lang.Throwable -> L9d
            if (r2 == 0) goto L4a
            int r5 = r2.length     // Catch: java.lang.Throwable -> L9d
            if (r5 != 0) goto L37
            goto L4a
        L37:
            int r5 = r2.length     // Catch: java.lang.Throwable -> L9d
            r6 = r3
        L39:
            if (r6 >= r5) goto L48
            r7 = r2[r6]     // Catch: java.lang.Throwable -> L9d
            int r7 = r7.e     // Catch: java.lang.Throwable -> L9d
            if (r7 == 0) goto L46
            if (r7 >= 0) goto L44
            goto L27
        L44:
            r2 = r7
            goto L4b
        L46:
            int r6 = r6 + r0
            goto L39
        L48:
            r2 = r3
            goto L4b
        L4a:
            r2 = r0
        L4b:
            if (r2 == 0) goto L56
            WV.Mo r8 = new WV.Mo     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r2)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L56:
            int r2 = r10.size()     // Catch: java.lang.Throwable -> L9d
            if (r2 <= r0) goto L72
            WV.yW r0 = WV.AbstractC2186xW.a     // Catch: java.lang.Throwable -> L9d
            java.lang.String r0 = "TypefaceCompat.createFromFontInfoWithFallback"
            WV.MV.a(r0)     // Catch: java.lang.Throwable -> L9d
            WV.yW r0 = WV.AbstractC2186xW.a     // Catch: java.lang.Throwable -> L6d
            android.graphics.Typeface r9 = r0.a(r9, r10, r11)     // Catch: java.lang.Throwable -> L6d
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9d
            goto L7c
        L6d:
            r8 = move-exception
            android.os.Trace.endSection()     // Catch: java.lang.Throwable -> L9d
            throw r8     // Catch: java.lang.Throwable -> L9d
        L72:
            java.lang.Object r10 = r10.get(r3)     // Catch: java.lang.Throwable -> L9d
            WV.Uo[] r10 = (WV.C0533Uo[]) r10     // Catch: java.lang.Throwable -> L9d
            android.graphics.Typeface r9 = WV.AbstractC2186xW.a(r9, r10, r11)     // Catch: java.lang.Throwable -> L9d
        L7c:
            if (r9 == 0) goto L8a
            r1.b(r8, r9)     // Catch: java.lang.Throwable -> L9d
            WV.Mo r8 = new WV.Mo     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L8a:
            WV.Mo r8 = new WV.Mo     // Catch: java.lang.Throwable -> L9d
            r8.<init>(r4)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L93:
            WV.Mo r8 = new WV.Mo     // Catch: java.lang.Throwable -> L9d
            r9 = -1
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L9d
            android.os.Trace.endSection()
            return r8
        L9d:
            r8 = move-exception
            android.os.Trace.endSection()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: WV.AbstractC0351No.b(java.lang.String, android.content.Context, java.util.List, int):WV.Mo");
    }
}
