package com.yunke.base.network.hbx;
public final class a$a implements okhttp3.Interceptor {

    public a$a()
    {
        return;
    }

    public final String a(String p2, String p3, String p4, String p5)
    {
        if (p5 == null) {
            p5 = "";
        }
        String v1_5 = p2.toUpperCase(java.util.Locale.ROOT);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "toUpperCase(...)");
        StringBuilder v2_3 = new StringBuilder();
        v2_3.append("method=");
        v2_3.append(v1_5);
        v2_3.append("\npath=");
        v2_3.append(p3);
        v2_3.append("\ntimestamp=");
        v2_3.append(p4);
        v2_3.append("\nbody=");
        v2_3.append(p5);
        return v2_3.toString();
    }

    public final String b(String p3, String p4, String p5, String p6, String p7)
    {
        try {
            int v2_6 = this.a(p4, p5, p6, p7);
            javax.crypto.Mac v4_1 = javax.crypto.Mac.getInstance("HmacSHA256");
            java.nio.charset.Charset v6_1 = kotlin.text.c.b;
            timber.log.Timber$a v3_3 = p3.getBytes(v6_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getBytes(...)");
            v4_1.init(new javax.crypto.spec.SecretKeySpec(v3_3, "HmacSHA256"));
            int v2_1 = v2_6.getBytes(v6_1);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "getBytes(...)");
            return android.util.Base64.encodeToString(v4_1.doFinal(v2_1), 2);
        } catch (int v2_4) {
            timber.log.Timber.a.s(v2_4);
            return 0;
        }
    }

    public final String c(okhttp3.i p2)
    {
        this = 0;
        try {
            okhttp3.RequestBody v2_1 = p2.a();
        } catch (Exception) {
            return this;
        }
        if (v2_1 == null) {
            return this;
        } else {
            okio.d v0_1 = new okio.d();
            v2_1.writeTo(v0_1);
            this = v0_1.U();
            return this;
        }
    }

    public final void d(okhttp3.i p11, okhttp3.i$a p12)
    {
        String v2;
        com.yunke.api.home.model.HBXDevInfo v0_1 = com.yunke.api.home.DigitalPersonConfigManager.a.e();
        if (v0_1 == null) {
            v2 = "";
        } else {
            v2 = v0_1.getAk();
            if (v2 == null) {
            }
        }
        String v4;
        String v5 = p11.h();
        String v7 = String.valueOf(java.time.ZonedDateTime.now(java.time.ZoneId.of("Asia/Shanghai")).toEpochSecond());
        String v9 = java.util.UUID.randomUUID().toString();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9, "toString(...)");
        String v6 = p11.k().d();
        String v8 = this.c(p11);
        if (v0_1 == null) {
            v4 = "";
        } else {
            String v11_1 = v0_1.getSk();
            if (v11_1 != null) {
                v4 = v11_1;
            }
        }
        java.io.IOException v10_1 = this.b(v4, v5, v6, v7, v8);
        if (v10_1 == null) {
            java.io.IOException v10_2 = new java.io.IOException;
            v10_2("签名错误");
            throw v10_2;
        } else {
            p12.a("X-Access-Key", v2);
            p12.a("X-Request-ID", v9);
            p12.a("X-Timestamp", v7);
            p12.a("Authorization", v10_1);
            return;
        }
    }

    public okhttp3.j intercept(okhttp3.Interceptor$a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chain");
        okhttp3.i v0_1 = p3.request();
        okhttp3.i$a v1 = v0_1.i();
        this.d(v0_1, v1);
        return p3.proceed(v1.b());
    }
}
