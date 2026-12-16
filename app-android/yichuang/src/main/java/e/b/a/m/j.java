package e.b.a.m;

/* compiled from: GaidGetter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_11_035.dex */
public class j {
    public static volatile String a;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[Catch: all -> 0x0067, TryCatch #1 {, blocks: (B:6:0x000b, B:8:0x0013, B:9:0x0015, B:17:0x0031, B:19:0x0037, B:20:0x0063, B:21:0x0065, B:23:0x0040, B:25:0x004e, B:27:0x0054, B:31:0x0024, B:33:0x0028, B:36:0x002d, B:14:0x0018, B:16:0x001e), top: B:5:0x000b, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040 A[Catch: all -> 0x0067, TryCatch #1 {, blocks: (B:6:0x000b, B:8:0x0013, B:9:0x0015, B:17:0x0031, B:19:0x0037, B:20:0x0063, B:21:0x0065, B:23:0x0040, B:25:0x004e, B:27:0x0054, B:31:0x0024, B:33:0x0028, B:36:0x002d, B:14:0x0018, B:16:0x001e), top: B:5:0x000b, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r4, e.b.a.i.g r5) {
        /*
            java.lang.String r0 = e.b.a.m.j.a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L6a
            java.lang.Class<e.b.a.m.j> r0 = e.b.a.m.j.class
            monitor-enter(r0)
            java.lang.String r1 = e.b.a.m.j.a     // Catch: java.lang.Throwable -> L67
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L17
            java.lang.String r4 = e.b.a.m.j.a     // Catch: java.lang.Throwable -> L67
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L67
            return r4
        L17:
            r1 = 0
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r4 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r4)     // Catch: java.lang.Throwable -> L23
            if (r4 == 0) goto L30
            java.lang.String r4 = r4.getId()     // Catch: java.lang.Throwable -> L23
            goto L31
        L23:
            r4 = move-exception
            boolean r2 = r4 instanceof java.lang.ClassNotFoundException     // Catch: java.lang.Throwable -> L67
            if (r2 != 0) goto L30
            boolean r2 = r4 instanceof java.lang.NoClassDefFoundError     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L2d
            goto L30
        L2d:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L67
        L30:
            r4 = r1
        L31:
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L67
            if (r2 == 0) goto L40
            android.content.SharedPreferences r4 = r5.f295e     // Catch: java.lang.Throwable -> L67
            java.lang.String r5 = "google_aid"
            java.lang.String r4 = r4.getString(r5, r1)     // Catch: java.lang.Throwable -> L67
            goto L63
        L40:
            android.content.SharedPreferences r2 = r5.f295e     // Catch: java.lang.Throwable -> L67
            java.lang.String r3 = "google_aid"
            java.lang.String r1 = r2.getString(r3, r1)     // Catch: java.lang.Throwable -> L67
            boolean r1 = android.text.TextUtils.equals(r1, r4)     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L63
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L67
            if (r1 != 0) goto L63
            android.content.SharedPreferences r5 = r5.f295e     // Catch: java.lang.Throwable -> L67
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L67
            java.lang.String r1 = "google_aid"
            android.content.SharedPreferences$Editor r5 = r5.putString(r1, r4)     // Catch: java.lang.Throwable -> L67
            r5.apply()     // Catch: java.lang.Throwable -> L67
        L63:
            e.b.a.m.j.a = r4     // Catch: java.lang.Throwable -> L67
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L67
            goto L6a
        L67:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L67
            throw r4
        L6a:
            java.lang.String r4 = e.b.a.m.j.a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: e.b.a.m.j.a(android.content.Context, e.b.a.i.g):java.lang.String");
    }
}
