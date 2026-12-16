package com.bytedance.android.livesdk.t;

/* compiled from: LiveResourceDownloadHelper.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class a {
    /* JADX WARN: Removed duplicated region for block: B:6:0x0036 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object a(java.lang.String r16, int r17) {
        /*
            r1 = r16
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r2 = r0.exists()
            r3 = 0
            r4 = 0
            r5 = 1
            if (r2 != 0) goto L13
        L10:
            r2 = r3
        L11:
            r0 = 1
            goto L34
        L13:
            boolean r2 = r0.isFile()
            if (r2 == 0) goto L1a
            goto L10
        L1a:
            java.io.File[] r2 = r0.listFiles()
            if (r2 != 0) goto L21
            goto L11
        L21:
            int r0 = r2.length
            if (r0 != r5) goto L33
            r0 = r2[r4]     // Catch: java.lang.Exception -> L2e
            java.lang.String r0 = r0.getPath()     // Catch: java.lang.Exception -> L2e
            com.bytedance.android.livesdk.utils.v.a(r0, r1)     // Catch: java.lang.Exception -> L2e
            goto L33
        L2e:
            r0 = move-exception
            r0.printStackTrace()
            goto L11
        L33:
            r0 = 0
        L34:
            if (r0 == 0) goto L37
            return r3
        L37:
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            int r7 = r2.length
            java.lang.String r0 = ""
            r8 = r3
            r9 = 0
            r10 = 0
            r3 = r0
        L43:
            if (r9 >= r7) goto Lba
            r0 = r2[r9]
            java.lang.String r11 = r0.getName()
            boolean r12 = r0.isDirectory()
            if (r12 == 0) goto L75
            java.io.File[] r0 = r0.listFiles()
            int r11 = r0.length
            r12 = 0
        L57:
            if (r12 >= r11) goto Lb7
            r13 = r0[r12]
            java.lang.String r14 = r13.getName()
            java.lang.String r15 = ".png"
            boolean r15 = r14.contains(r15)
            if (r15 == 0) goto L72
            java.lang.String r13 = r13.getAbsolutePath()
            android.graphics.Bitmap r13 = android.graphics.BitmapFactory.decodeFile(r13)
            r6.put(r14, r13)
        L72:
            int r12 = r12 + 1
            goto L57
        L75:
            java.lang.String r12 = ".json"
            boolean r11 = r11.contains(r12)
            if (r11 == 0) goto Lb7
            if (r10 != 0) goto Lb7
            java.io.FileInputStream r11 = new java.io.FileInputStream     // Catch: java.lang.Exception -> Lb3
            r11.<init>(r0)     // Catch: java.lang.Exception -> Lb3
            java.io.BufferedReader r0 = new java.io.BufferedReader     // Catch: java.lang.Exception -> Lb3
            java.io.InputStreamReader r12 = new java.io.InputStreamReader     // Catch: java.lang.Exception -> Lb3
            r12.<init>(r11)     // Catch: java.lang.Exception -> Lb3
            r0.<init>(r12)     // Catch: java.lang.Exception -> Lb3
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lb3
            r12.<init>()     // Catch: java.lang.Exception -> Lb3
        L93:
            java.lang.String r13 = r0.readLine()     // Catch: java.lang.Exception -> Lb3
            if (r13 == 0) goto L9d
            r12.append(r13)     // Catch: java.lang.Exception -> Lb3
            goto L93
        L9d:
            r0.close()     // Catch: java.lang.Exception -> Lb3
            r11.close()     // Catch: java.lang.Exception -> Lb3
            java.lang.String r3 = r12.toString()     // Catch: java.lang.Exception -> Lb3
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> Lb3
            java.lang.String r11 = r12.toString()     // Catch: java.lang.Exception -> Lb3
            r0.<init>(r11)     // Catch: java.lang.Exception -> Lb3
            r8 = r0
            r10 = 1
            goto Lb7
        Lb3:
            r0 = move-exception
            r0.printStackTrace()
        Lb7:
            int r9 = r9 + 1
            goto L43
        Lba:
            com.bytedance.android.livesdk.t.b r0 = new com.bytedance.android.livesdk.t.b
            r0.<init>()
            r2 = r17
            r0.a = r2
            r0.b = r1
            r0.c = r8
            r0.d = r3
            r0.e = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.t.a.a(java.lang.String, int):java.lang.Object");
    }
}
