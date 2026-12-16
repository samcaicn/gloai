package com.apm.insight.k;

import java.io.ByteArrayOutputStream;
import java.util.Map;

/* loaded from: /Volumes/d/ai/zhibo/mobile/reverse/apks/yichuang/work/ycdump/yc_dex_8_035.dex */
public class n extends b {
    private final ByteArrayOutputStream f;
    private final String g;
    private final Map<String, String> h;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public n(java.lang.String r3, java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Class<java.util.Map> r0 = java.util.Map.class
            java.lang.String r1 = "com.byted.broadcast.lite"
            java.lang.Object r5 = com.volcengine.zeus.transform.ZeusTransformUtils.wrapperContextForParams(r5, r0, r1)
            java.util.Map r5 = (java.util.Map) r5
            r2.<init>(r3, r4, r5, r6)
            java.io.ByteArrayOutputStream r4 = new java.io.ByteArrayOutputStream
            r0 = 8192(0x2000, float:1.14794E-41)
            r4.<init>(r0)
            r2.f = r4
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r2.h = r0
            r2.g = r3
            if (r5 == 0) goto L2a
            boolean r3 = r5.isEmpty()
            if (r3 != 0) goto L2a
            r0.putAll(r5)
        L2a:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r5 = "multipart/form-data; boundary="
            r3.append(r5)
            java.lang.String r5 = r2.f662a
            r3.append(r5)
            java.lang.String r3 = r3.toString()
            java.lang.String r5 = "Content-Type"
            r0.put(r5, r3)
            if (r6 == 0) goto L53
            com.apm.insight.k.q r3 = new com.apm.insight.k.q
            r3.<init>(r4)
            r2.e = r3
            java.lang.String r3 = "Content-Encoding"
            java.lang.String r4 = "gzip"
            r0.put(r3, r4)
            goto L5a
        L53:
            com.apm.insight.k.g r3 = new com.apm.insight.k.g
            r3.<init>(r4)
            r2.d = r3
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.n.<init>(java.lang.String, java.lang.String, java.util.Map, boolean):void");
    }

    @Override // com.apm.insight.k.b, com.apm.insight.k.j
    public String a() {
        super.a();
        try {
            String str = new String(com.apm.insight.g.r().post(this.g, this.f.toByteArray(), this.h).getResponseBytes());
            com.apm.insight.l.k.a(this.f);
            return str;
        } catch (Throwable unused) {
            com.apm.insight.l.k.a(this.f);
            return "error";
        }
    }
}
