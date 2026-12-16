package com.monitor.cloudmessage.e.a.a;

/* compiled from: TemplateFileGenerator.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_0_035.dex */
public final class a {
    /* JADX WARN: Removed duplicated region for block: B:43:0x0093 A[Catch: IOException -> 0x008f, TRY_LEAVE, TryCatch #4 {IOException -> 0x008f, blocks: (B:50:0x008b, B:43:0x0093), top: B:49:0x008b }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File a(android.content.Context r4, java.lang.String r5) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            r1 = 0
            if (r0 == 0) goto L12
            return r1
        L12:
            java.io.File r4 = com.monitor.cloudmessage.h.b.a(r4)
            java.lang.String r4 = r4.getAbsolutePath()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r4)
            java.lang.String r2 = java.io.File.separator
            r0.append(r2)
            java.lang.String r2 = "template.txt"
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            boolean r4 = r2.exists()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            if (r4 != 0) goto L3e
            r2.mkdirs()     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
        L3e:
            java.io.FileWriter r4 = new java.io.FileWriter     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L6c java.io.IOException -> L6f
            java.io.BufferedWriter r2 = new java.io.BufferedWriter     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L66
            r2.<init>(r4)     // Catch: java.lang.Throwable -> L61 java.io.IOException -> L66
            r2.write(r5)     // Catch: java.lang.Throwable -> L5c java.io.IOException -> L5f
            r2.close()     // Catch: java.io.IOException -> L52
            r4.close()     // Catch: java.io.IOException -> L52
            goto L56
        L52:
            r4 = move-exception
            r4.printStackTrace()
        L56:
            java.io.File r4 = new java.io.File
            r4.<init>(r0)
            return r4
        L5c:
            r5 = move-exception
            r1 = r2
            goto L62
        L5f:
            r5 = move-exception
            goto L68
        L61:
            r5 = move-exception
        L62:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L89
        L66:
            r5 = move-exception
            r2 = r1
        L68:
            r3 = r5
            r5 = r4
            r4 = r3
            goto L72
        L6c:
            r4 = move-exception
            r5 = r1
            goto L89
        L6f:
            r4 = move-exception
            r5 = r1
            r2 = r5
        L72:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L87
            if (r2 == 0) goto L7d
            r2.close()     // Catch: java.io.IOException -> L7b
            goto L7d
        L7b:
            r4 = move-exception
            goto L83
        L7d:
            if (r5 == 0) goto L86
            r5.close()     // Catch: java.io.IOException -> L7b
            goto L86
        L83:
            r4.printStackTrace()
        L86:
            return r1
        L87:
            r4 = move-exception
            r1 = r2
        L89:
            if (r1 == 0) goto L91
            r1.close()     // Catch: java.io.IOException -> L8f
            goto L91
        L8f:
            r5 = move-exception
            goto L97
        L91:
            if (r5 == 0) goto L9a
            r5.close()     // Catch: java.io.IOException -> L8f
            goto L9a
        L97:
            r5.printStackTrace()
        L9a:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.monitor.cloudmessage.e.a.a.a.a(android.content.Context, java.lang.String):java.io.File");
    }
}
