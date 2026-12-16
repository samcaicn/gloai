package com.bytedance.android.livesdk.gift.platform.business.effect.c;

import java.io.File;

/* compiled from: FileUtils.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_2_035.dex */
public class b {
    public static String a(String str) {
        StringBuilder sb;
        if (str.endsWith(File.separator)) {
            sb = new StringBuilder();
        } else {
            sb = new StringBuilder();
            sb.append(str);
            str = File.separator;
        }
        sb.append(str);
        sb.append("config.json");
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006a A[Catch: IOException -> 0x0066, TRY_LEAVE, TryCatch #2 {IOException -> 0x0066, blocks: (B:40:0x0062, B:33:0x006a), top: B:39:0x0062 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(java.lang.String r5) {
        /*
            java.io.File r0 = new java.io.File
            r0.<init>(r5)
            boolean r0 = r0.exists()
            r1 = 0
            if (r0 == 0) goto L72
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            r0.<init>(r5)     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L46
            java.io.InputStreamReader r5 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            java.lang.String r2 = "UTF-8"
            r5.<init>(r0, r2)     // Catch: java.lang.Throwable -> L38 java.io.IOException -> L3d
            int r2 = r0.available()     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L5f
            char[] r2 = new char[r2]     // Catch: java.io.IOException -> L35 java.lang.Throwable -> L5f
            r5.read(r2)     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r5.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r0.close()     // Catch: java.io.IOException -> L33 java.lang.Throwable -> L5f
            r5.close()     // Catch: java.io.IOException -> L2e
            r0.close()     // Catch: java.io.IOException -> L2e
            goto L57
        L2e:
            r5 = move-exception
            r5.printStackTrace()
            goto L57
        L33:
            r3 = move-exception
            goto L4a
        L35:
            r3 = move-exception
            r2 = r1
            goto L4a
        L38:
            r5 = move-exception
            r4 = r1
            r1 = r5
            r5 = r4
            goto L60
        L3d:
            r3 = move-exception
            r5 = r1
            r2 = r5
            goto L4a
        L41:
            r5 = move-exception
            r0 = r1
            r1 = r5
            r5 = r0
            goto L60
        L46:
            r3 = move-exception
            r5 = r1
            r0 = r5
            r2 = r0
        L4a:
            r3.printStackTrace()     // Catch: java.lang.Throwable -> L5f
            if (r5 == 0) goto L52
            r5.close()     // Catch: java.io.IOException -> L2e
        L52:
            if (r0 == 0) goto L57
            r0.close()     // Catch: java.io.IOException -> L2e
        L57:
            if (r2 == 0) goto L72
            java.lang.String r5 = new java.lang.String
            r5.<init>(r2)
            return r5
        L5f:
            r1 = move-exception
        L60:
            if (r5 == 0) goto L68
            r5.close()     // Catch: java.io.IOException -> L66
            goto L68
        L66:
            r5 = move-exception
            goto L6e
        L68:
            if (r0 == 0) goto L71
            r0.close()     // Catch: java.io.IOException -> L66
            goto L71
        L6e:
            r5.printStackTrace()
        L71:
            throw r1
        L72:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.effect.c.b.b(java.lang.String):java.lang.String");
    }
}
