package com.bytedance.sdk.open.aweme.c.b.a;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_1_035.dex */
public class d implements b {
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.bytedance.sdk.open.aweme.c.b.a.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.open.aweme.core.net.OpenHostResponse a(com.bytedance.sdk.open.aweme.c.b.a.b.a r7) throws java.lang.Exception {
        /*
            r6 = this;
            java.lang.Class<com.bytedance.sdk.open.aweme.c.b.a.b$a> r0 = com.bytedance.sdk.open.aweme.c.b.a.b.a.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r7 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r7, r0, r1)
            com.bytedance.sdk.open.aweme.c.b.a.b$a r7 = (com.bytedance.sdk.open.aweme.c.b.a.b.a) r7
            com.bytedance.sdk.open.aweme.core.net.OpenHostRequest r0 = r7.a()
            com.bytedance.sdk.open.aweme.core.net.OpenHostRequest$Builder r1 = new com.bytedance.sdk.open.aweme.core.net.OpenHostRequest$Builder
            r1.<init>(r0)
            java.lang.String r2 = r0.getUrl()
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            boolean r3 = r3.isBoe()
            if (r3 == 0) goto L4b
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L4b
            if (r2 == 0) goto L4b
            java.lang.String r3 = r0.getUrl()
            java.lang.String r4 = "https://open.douyin.com"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L3c
            java.lang.String r3 = "http://open-boe.douyin.com"
        L37:
            java.lang.String r2 = r2.replaceFirst(r4, r3)
            goto L4b
        L3c:
            java.lang.String r3 = r0.getUrl()
            java.lang.String r4 = "https://open-client.douyin.com"
            boolean r3 = r3.startsWith(r4)
            if (r3 == 0) goto L4b
            java.lang.String r3 = "http://open-client-boe.douyin.com"
            goto L37
        L4b:
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L6a
            android.net.Uri r3 = android.net.Uri.parse(r2)     // Catch: java.lang.Exception -> L69
            android.net.Uri$Builder r3 = r3.buildUpon()     // Catch: java.lang.Exception -> L69
            java.lang.String r4 = "sdk_version"
            java.lang.String r5 = "0.2.0.10"
            r3.appendQueryParameter(r4, r5)     // Catch: java.lang.Exception -> L69
            android.net.Uri r3 = r3.build()     // Catch: java.lang.Exception -> L69
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L69
            goto L6a
        L69:
        L6a:
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            boolean r3 = r3.isBoe()
            java.lang.String r4 = "x-tt-env"
            java.lang.String r5 = "1"
            if (r3 == 0) goto L93
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            java.lang.String r3 = r3.getBoeProd()
            if (r3 == 0) goto L93
            java.lang.String r3 = "x-use-boe"
            r1.addHeader(r3, r5)
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            java.lang.String r3 = r3.getBoeProd()
        L8f:
            r1.addHeader(r4, r3)
            goto Lb5
        L93:
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            boolean r3 = r3.isPpe()
            if (r3 == 0) goto Lb5
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            java.lang.String r3 = r3.getPpeProd()
            if (r3 == 0) goto Lb5
            java.lang.String r3 = "x-use-ppe"
            r1.addHeader(r3, r5)
            com.bytedance.sdk.open.aweme.init.DouYinSdkContext r3 = com.bytedance.sdk.open.aweme.init.DouYinSdkContext.inst()
            java.lang.String r3 = r3.getPpeProd()
            goto L8f
        Lb5:
            r1.url(r2)
            com.bytedance.sdk.open.aweme.core.net.OpenHostRequest r1 = r1.build()
            com.bytedance.sdk.open.aweme.core.net.OpenHostResponse r7 = r7.a(r1)
            if (r7 == 0) goto Le6
            com.bytedance.sdk.open.aweme.core.net.OpenNetHeaders r1 = r7.headers     // Catch: java.lang.Exception -> Le6
            if (r1 == 0) goto Le6
            java.lang.String r1 = r1.getLogId()     // Catch: java.lang.Exception -> Le6
            java.lang.String r2 = "EnvOpenInterceptor"
            r3 = 4
            java.lang.Object[] r3 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> Le6
            r4 = 0
            java.lang.String r5 = "url="
            r3[r4] = r5     // Catch: java.lang.Exception -> Le6
            r4 = 1
            java.lang.String r0 = r0.getUrl()     // Catch: java.lang.Exception -> Le6
            r3[r4] = r0     // Catch: java.lang.Exception -> Le6
            r0 = 2
            java.lang.String r4 = "\nlogId="
            r3[r0] = r4     // Catch: java.lang.Exception -> Le6
            r0 = 3
            r3[r0] = r1     // Catch: java.lang.Exception -> Le6
            com.bytedance.sdk.open.aweme.f.d.b(r2, r3)     // Catch: java.lang.Exception -> Le6
        Le6:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.open.aweme.c.b.a.d.a(com.bytedance.sdk.open.aweme.c.b.a.b$a):com.bytedance.sdk.open.aweme.core.net.OpenHostResponse");
    }
}
