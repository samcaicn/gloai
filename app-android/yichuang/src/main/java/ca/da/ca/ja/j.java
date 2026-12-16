package ca.da.ca.ja;

/* compiled from: GaidGetter.java */
/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public static volatile String f385a;

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:6:0x0015, B:8:0x001d, B:9:0x001f, B:17:0x0043, B:19:0x0049, B:20:0x0075, B:21:0x0077, B:23:0x0052, B:25:0x0060, B:27:0x0066, B:31:0x002e, B:33:0x0036, B:36:0x003f, B:14:0x0022, B:16:0x0028), top: B:5:0x0015, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0052 A[Catch: all -> 0x0079, TryCatch #0 {, blocks: (B:6:0x0015, B:8:0x001d, B:9:0x001f, B:17:0x0043, B:19:0x0049, B:20:0x0075, B:21:0x0077, B:23:0x0052, B:25:0x0060, B:27:0x0066, B:31:0x002e, B:33:0x0036, B:36:0x003f, B:14:0x0022, B:16:0x0028), top: B:5:0x0015, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(android.content.Context r4, ca.da.ca.fa.g r5) {
        /*
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r4 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r4, r0, r1)
            android.content.Context r4 = (android.content.Context) r4
            java.lang.String r0 = ca.da.ca.ja.j.f385a
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L7c
            java.lang.Class<ca.da.ca.ja.j> r0 = ca.da.ca.ja.j.class
            monitor-enter(r0)
            java.lang.String r1 = ca.da.ca.ja.j.f385a     // Catch: java.lang.Throwable -> L79
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L21
            java.lang.String r4 = ca.da.ca.ja.j.f385a     // Catch: java.lang.Throwable -> L79
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            return r4
        L21:
            r1 = 0
            com.google.android.gms.ads.identifier.AdvertisingIdClient$Info r4 = com.google.android.gms.ads.identifier.AdvertisingIdClient.getAdvertisingIdInfo(r4)     // Catch: java.lang.Throwable -> L2d
            if (r4 == 0) goto L42
            java.lang.String r4 = r4.getId()     // Catch: java.lang.Throwable -> L2d
            goto L43
        L2d:
            r4 = move-exception
            java.lang.Class<java.lang.ClassNotFoundException> r2 = java.lang.ClassNotFoundException.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r2)     // Catch: java.lang.Throwable -> L79
            if (r2 != 0) goto L42
            java.lang.Class<java.lang.NoClassDefFoundError> r2 = java.lang.NoClassDefFoundError.class
            boolean r2 = com.volcengine.zeus.transform.ZeusTransformUtils.instanceOf(r4, r2)     // Catch: java.lang.Throwable -> L79
            if (r2 == 0) goto L3f
            goto L42
        L3f:
            r4.printStackTrace()     // Catch: java.lang.Throwable -> L79
        L42:
            r4 = r1
        L43:
            boolean r2 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L79
            if (r2 == 0) goto L52
            android.content.SharedPreferences r4 = r5.e     // Catch: java.lang.Throwable -> L79
            java.lang.String r5 = "google_aid"
            java.lang.String r4 = r4.getString(r5, r1)     // Catch: java.lang.Throwable -> L79
            goto L75
        L52:
            android.content.SharedPreferences r2 = r5.e     // Catch: java.lang.Throwable -> L79
            java.lang.String r3 = "google_aid"
            java.lang.String r1 = r2.getString(r3, r1)     // Catch: java.lang.Throwable -> L79
            boolean r1 = android.text.TextUtils.equals(r1, r4)     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L75
            boolean r1 = android.text.TextUtils.isEmpty(r4)     // Catch: java.lang.Throwable -> L79
            if (r1 != 0) goto L75
            android.content.SharedPreferences r5 = r5.e     // Catch: java.lang.Throwable -> L79
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch: java.lang.Throwable -> L79
            java.lang.String r1 = "google_aid"
            android.content.SharedPreferences$Editor r5 = r5.putString(r1, r4)     // Catch: java.lang.Throwable -> L79
            r5.apply()     // Catch: java.lang.Throwable -> L79
        L75:
            ca.da.ca.ja.j.f385a = r4     // Catch: java.lang.Throwable -> L79
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            goto L7c
        L79:
            r4 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L79
            throw r4
        L7c:
            java.lang.String r4 = ca.da.ca.ja.j.f385a
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: ca.da.ca.ja.j.a(android.content.Context, ca.da.ca.fa.g):java.lang.String");
    }
}
