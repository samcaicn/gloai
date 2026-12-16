package ab.yu.yu.yu;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public class a {
    public static final boolean a(Context context, String str, String str2, String str3, int i) {
        FileOutputStream fileOutputStream;
        Throwable th;
        IOException e;
        File file = new File(str2 + "/" + str3);
        if (a(context, str)) {
            return a(context, str, str2, str3);
        }
        InputStream a = c.a(context, str);
        if (a == null) {
            ab.yu.yu.ab.a.b("AssetsUtils", "extractTo: Fail to open " + str + "from Assets");
            return false;
        }
        try {
            fileOutputStream = new FileOutputStream(file.getAbsolutePath());
            while (true) {
                try {
                    try {
                        int read = a.read();
                        if (read != -1) {
                            fileOutputStream.write(read ^ i);
                        } else {
                            g.a(a, fileOutputStream);
                            return true;
                        }
                    } catch (IOException e2) {
                        e = e2;
                        e.printStackTrace();
                        g.a(a, fileOutputStream);
                        return false;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    g.a(a, fileOutputStream);
                    throw th;
                }
            }
        } catch (IOException e3) {
            fileOutputStream = null;
            e = e3;
        } catch (Throwable th3) {
            fileOutputStream = null;
            th = th3;
            g.a(a, fileOutputStream);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
    
        if (java.util.Arrays.equals(r2, r3) != false) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean a(android.content.Context r5, java.lang.String r6) {
        /*
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x004c: FILL_ARRAY_DATA , data: [80, 75, 3, 4} // fill-array
            byte[] r2 = new byte[r0]
            r2 = {x0052: FILL_ARRAY_DATA , data: [80, 75, 5, 6} // fill-array
            java.io.InputStream r5 = ab.yu.yu.yu.c.a(r5, r6)
            r6 = 0
            if (r5 != 0) goto L13
            return r6
        L13:
            byte[] r3 = new byte[r0]     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            int r4 = r5.read(r3, r6, r0)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            if (r4 != r0) goto L2a
            boolean r0 = java.util.Arrays.equals(r1, r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            if (r0 != 0) goto L29
            boolean r0 = java.util.Arrays.equals(r2, r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L35
            if (r0 == 0) goto L28
            goto L29
        L28:
            goto L2a
        L29:
            r6 = 1
        L2a:
            r5.close()     // Catch: java.io.IOException -> L2e
            goto L41
        L2e:
            r5 = move-exception
            r5.printStackTrace()
            goto L41
        L33:
            r6 = move-exception
            goto L42
        L35:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L33
            r5.close()     // Catch: java.io.IOException -> L3d
            goto L41
        L3d:
            r5 = move-exception
            r5.printStackTrace()
        L41:
            return r6
        L42:
            r5.close()     // Catch: java.io.IOException -> L46
            goto L4a
        L46:
            r5 = move-exception
            r5.printStackTrace()
        L4a:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.yu.a.a(android.content.Context, java.lang.String):boolean");
    }

    private static boolean a(Context context, String str, String str2, String str3) {
        File file = new File(str2 + "/" + str3);
        InputStream a = c.a(context, str);
        try {
            if (a == null) {
                ab.yu.yu.ab.a.b("AssetsUtils", "extractTo: Fail to open " + str + "from Assets");
                return false;
            }
            try {
                c.a(a, file);
                g.a(a);
                return true;
            } catch (IOException e) {
                e.printStackTrace();
                g.a(a);
                return false;
            }
        } catch (Throwable th) {
            g.a(a);
            throw th;
        }
    }
}
