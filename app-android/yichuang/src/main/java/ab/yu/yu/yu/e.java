package ab.yu.yu.yu;

import android.content.Context;
import java.io.File;
import java.lang.ref.WeakReference;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_45_035.dex */
public final class e {
    private String a;
    private WeakReference<Context> b;

    private e(Context context, String str) {
        this.a = "";
        this.a = str;
        this.b = new WeakReference<>(context);
    }

    public static e a(Context context, String str) {
        return new e(context, str);
    }

    private String b() {
        String parent = this.b.get().getFilesDir().getParent();
        int indexOf = parent.indexOf("/Plugin");
        if (indexOf == -1) {
            indexOf = parent.indexOf("/files");
        }
        if (indexOf > 0) {
            parent = parent.substring(0, indexOf);
        }
        return parent + File.separator + "tvsafe";
    }

    private void c() {
        File file = new File(b());
        if (file.exists() || file.mkdirs()) {
            return;
        }
        ab.yu.yu.ab.a.d("InterProcessStorage", "mkdirs failed!");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00be A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a() {
        /*
            Method dump skipped, instructions count: 211
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.yu.e.a():java.lang.String");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:1|(8:31|32|(1:5)|6|7|(1:9)(2:13|(1:15)(2:16|(1:18)(2:19|(1:21)(2:22|(1:24)(2:25|(1:27)(1:28))))))|10|11)|3|(0)|6|7|(0)(0)|10|11) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0064, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0065, code lost:
    
        ab.yu.yu.ab.a.d("InterProcessStorage", r3.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: JSONException -> 0x0064, TryCatch #0 {JSONException -> 0x0064, blocks: (B:7:0x0022, B:9:0x0026, B:13:0x002c, B:15:0x0030, B:16:0x0036, B:18:0x003a, B:19:0x0040, B:21:0x0044, B:22:0x004a, B:24:0x004e, B:25:0x0054, B:27:0x0058, B:28:0x005c), top: B:6:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026 A[Catch: JSONException -> 0x0064, TryCatch #0 {JSONException -> 0x0064, blocks: (B:7:0x0022, B:9:0x0026, B:13:0x002c, B:15:0x0030, B:16:0x0036, B:18:0x003a, B:19:0x0040, B:21:0x0044, B:22:0x004a, B:24:0x004e, B:25:0x0054, B:27:0x0058, B:28:0x005c), top: B:6:0x0022 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(java.lang.String r3, java.lang.Object r4) {
        /*
            r2 = this;
            java.lang.String r0 = r2.a()
            int r1 = r0.length()
            if (r1 <= 0) goto L1a
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L10
            r1.<init>(r0)     // Catch: org.json.JSONException -> L10
            goto L1b
        L10:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r1, r0)
        L1a:
            r1 = 0
        L1b:
            if (r1 != 0) goto L22
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L22:
            boolean r0 = r4 instanceof java.lang.String     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L2c
            java.lang.String r4 = (java.lang.String) r4     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L2c:
            boolean r0 = r4 instanceof java.lang.Integer     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L36
            java.lang.Integer r4 = (java.lang.Integer) r4     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L36:
            boolean r0 = r4 instanceof java.lang.Boolean     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L40
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L40:
            boolean r0 = r4 instanceof java.lang.Float     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L4a
            java.lang.Float r4 = (java.lang.Float) r4     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L4a:
            boolean r0 = r4 instanceof java.lang.Long     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L54
            java.lang.Long r4 = (java.lang.Long) r4     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L54:
            boolean r0 = r4 instanceof org.json.JSONObject     // Catch: org.json.JSONException -> L64
            if (r0 == 0) goto L5c
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L5c:
            java.lang.String r4 = r4.toString()     // Catch: org.json.JSONException -> L64
            r1.put(r3, r4)     // Catch: org.json.JSONException -> L64
            goto L6e
        L64:
            r3 = move-exception
            java.lang.String r3 = r3.toString()
            java.lang.String r4 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r4, r3)
        L6e:
            java.lang.String r3 = r1.toString()
            r2.a(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.yu.e.b(java.lang.String, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void a(java.lang.String r5) {
        /*
            r4 = this;
            r4.c()
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r4.b()
            r1.append(r2)
            java.lang.String r2 = java.io.File.separator
            r1.append(r2)
            java.lang.String r2 = r4.a
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            r1 = 0
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L55
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L51 java.lang.Exception -> L55
            java.nio.channels.FileChannel r0 = r2.getChannel()     // Catch: java.lang.Throwable -> L4b java.lang.Exception -> L4e
            java.nio.channels.FileLock r3 = r0.lock()     // Catch: java.lang.Throwable -> L47 java.lang.Exception -> L49
            byte[] r5 = r5.getBytes()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r2.write(r5)     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            r2.flush()     // Catch: java.lang.Throwable -> L42 java.lang.Exception -> L44
            if (r3 == 0) goto L71
            r3.release()     // Catch: java.io.IOException -> L40
            goto L71
        L40:
            r5 = move-exception
            goto L68
        L42:
            r5 = move-exception
            goto L7a
        L44:
            r5 = move-exception
            r1 = r3
            goto L58
        L47:
            r5 = move-exception
            goto L7d
        L49:
            r5 = move-exception
            goto L58
        L4b:
            r5 = move-exception
            r0 = r1
            goto L7d
        L4e:
            r5 = move-exception
            r0 = r1
            goto L58
        L51:
            r5 = move-exception
            r0 = r1
            r2 = r0
            goto L7d
        L55:
            r5 = move-exception
            r0 = r1
            r2 = r0
        L58:
            java.lang.String r3 = "InterProcessStorage"
            java.lang.String r5 = r5.toString()     // Catch: java.lang.Throwable -> L78
            ab.yu.yu.ab.a.d(r3, r5)     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L71
            r1.release()     // Catch: java.io.IOException -> L67
            goto L71
        L67:
            r5 = move-exception
        L68:
            java.lang.String r5 = r5.toString()
            java.lang.String r1 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r1, r5)
        L71:
            ab.yu.yu.yu.g.a(r0)
            ab.yu.yu.yu.g.a(r2)
            return
        L78:
            r5 = move-exception
            r3 = r1
        L7a:
            r1 = r2
            r2 = r1
            r1 = r3
        L7d:
            if (r1 == 0) goto L8d
            r1.release()     // Catch: java.io.IOException -> L83
            goto L8d
        L83:
            r1 = move-exception
            java.lang.String r1 = r1.toString()
            java.lang.String r3 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r3, r1)
        L8d:
            ab.yu.yu.yu.g.a(r0)
            ab.yu.yu.yu.g.a(r2)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.yu.e.a(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0037 A[Catch: JSONException -> 0x0087, TryCatch #1 {JSONException -> 0x0087, blocks: (B:7:0x0027, B:9:0x002b, B:11:0x0031, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:22:0x004b, B:24:0x004f, B:26:0x0055, B:29:0x005f, B:31:0x0063, B:33:0x0069, B:36:0x0073, B:38:0x0077, B:40:0x007d), top: B:6:0x0027 }] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b A[Catch: JSONException -> 0x0087, TryCatch #1 {JSONException -> 0x0087, blocks: (B:7:0x0027, B:9:0x002b, B:11:0x0031, B:15:0x0037, B:17:0x003b, B:19:0x0041, B:22:0x004b, B:24:0x004f, B:26:0x0055, B:29:0x005f, B:31:0x0063, B:33:0x0069, B:36:0x0073, B:38:0x0077, B:40:0x007d), top: B:6:0x0027 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> T a(java.lang.String r3, T r4) {
        /*
            r2 = this;
            java.lang.String r0 = r2.a()
            java.lang.String r1 = "ips"
            ab.yu.yu.ab.a.c(r1, r0)
            int r1 = r0.length()
            if (r1 <= 0) goto L1f
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L15
            r1.<init>(r0)     // Catch: org.json.JSONException -> L15
            goto L20
        L15:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r1, r0)
        L1f:
            r1 = 0
        L20:
            if (r1 != 0) goto L27
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
        L27:
            boolean r0 = r4 instanceof java.lang.String     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L37
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L36
            java.lang.String r3 = r1.getString(r3)     // Catch: org.json.JSONException -> L87
            return r3
        L36:
            return r4
        L37:
            boolean r0 = r4 instanceof java.lang.Boolean     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L4b
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L4a
            boolean r3 = r1.getBoolean(r3)     // Catch: org.json.JSONException -> L87
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r3)     // Catch: org.json.JSONException -> L87
            return r3
        L4a:
            return r4
        L4b:
            boolean r0 = r4 instanceof java.lang.Integer     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L5f
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L5e
            int r3 = r1.getInt(r3)     // Catch: org.json.JSONException -> L87
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: org.json.JSONException -> L87
            return r3
        L5e:
            return r4
        L5f:
            boolean r0 = r4 instanceof java.lang.Float     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L73
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L72
            double r0 = r1.getDouble(r3)     // Catch: org.json.JSONException -> L87
            java.lang.Double r3 = java.lang.Double.valueOf(r0)     // Catch: org.json.JSONException -> L87
            return r3
        L72:
            return r4
        L73:
            boolean r0 = r4 instanceof java.lang.Long     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L91
            boolean r0 = r1.has(r3)     // Catch: org.json.JSONException -> L87
            if (r0 == 0) goto L86
            long r0 = r1.getLong(r3)     // Catch: org.json.JSONException -> L87
            java.lang.Long r3 = java.lang.Long.valueOf(r0)     // Catch: org.json.JSONException -> L87
            return r3
        L86:
            return r4
        L87:
            r3 = move-exception
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "InterProcessStorage"
            ab.yu.yu.ab.a.d(r0, r3)
        L91:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ab.yu.yu.yu.e.a(java.lang.String, java.lang.Object):java.lang.Object");
    }
}
