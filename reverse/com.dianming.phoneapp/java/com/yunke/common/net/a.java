package com.yunke.common.net;
public class a implements okhttp3.Interceptor {
    private String a;

    public a()
    {
        return;
    }

    private String b()
    {
        String v0_0 = "http.agent";
        try {
            if (com.yunke.common.i.c() == null) {
                v0_0 = System.getProperty("http.agent");
            } else {
                v0_0 = android.webkit.WebSettings.getDefaultUserAgent(com.yunke.common.i.c().a());
            }
        } catch (Exception) {
            v0_0 = System.getProperty(v0_0);
        }
        StringBuffer v1_1 = new StringBuffer();
        int v2 = v0_0.length();
        int v3 = 0;
        while (v3 < v2) {
            String v4_0 = v0_0.charAt(v3);
            if ((v4_0 > 31) && (v4_0 < 127)) {
                v1_1.append(v4_0);
            } else {
                v1_1.append(String.format("\\u%04x", new Object[] {Integer.valueOf(v4_0)})));
            }
            v3++;
        }
        return v1_1.toString();
    }

    private String c(String p1)
    {
        if (p1 == null) {
            p1 = "";
        }
        return p1;
    }

    public boolean a(String p2)
    {
        if ((p2) && (!p2.isEmpty())) {
            return p2.matches(".*[\一-\龥]+.*");
        } else {
            return 0;
        }
    }

    public okhttp3.Response intercept(okhttp3.Interceptor$Chain p5)
    {
        okhttp3.Request v0_2 = p5.request().newBuilder();
        if (!p5.request().method().equals("GET")) {
            v0_2.addHeader("Accept", "application/json");
            v0_2.addHeader("Content-Type", "application/json");
        }
        v0_2.addHeader("token", this.c(com.yunke.common.i.d().getToken()));
        v0_2.addHeader("userId", this.c(com.yunke.common.i.d().getUserId()));
        if ((com.yunke.common.i.c() != null) && (com.yunke.common.i.c().j())) {
            v0_2.addHeader("imei", this.c(com.yunke.common.utils.y.g(com.yunke.common.i.c().a()).e()));
        }
        String v1_19 = this.a;
        if ((v1_19 == null) || (android.text.TextUtils.isEmpty(v1_19))) {
            if (com.yunke.common.i.c() == null) {
                this.a = "";
            } else {
                this.a = this.c(com.yunke.common.utils.y.g(com.yunke.common.i.c().a()).a());
            }
        }
        v0_2.addHeader("versionName", this.a);
        v0_2.addHeader("package", com.blankj.utilcode.util.h.n());
        String v1_33 = this.c(com.yunke.common.i.d().getUserCompanyId());
        if (this.a(v1_33)) {
            v1_33 = this.c(com.yunke.common.i.d().getCompany());
        }
        if (!this.a(v1_33)) {
            v0_2.addHeader("company", v1_33);
            String v2_1 = new StringBuilder();
            v2_1.append("222");
            v2_1.append(v1_33);
            com.yunke.util.j.a("BaseInterceptor---companyStr====", v2_1.toString());
        }
        return p5.proceed(v0_2.build());
    }
}
