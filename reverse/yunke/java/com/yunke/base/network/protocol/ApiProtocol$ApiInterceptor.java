package com.yunke.base.network.protocol;
public final class ApiProtocol$ApiInterceptor implements okhttp3.Interceptor {
    public static final com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$Companion g;
    public final j4.a a;
    public final kotlin.c b;
    public final kotlin.c c;
    public final kotlin.c d;
    public final kotlin.c e;
    public final kotlin.c f;

    static ApiProtocol$ApiInterceptor()
    {
        com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor.g = new com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$Companion(0);
        return;
    }

    public ApiProtocol$ApiInterceptor(j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "getToken");
        this.a = p2;
        this.b = kotlin.d.a(com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$appVersionName$2.INSTANCE);
        this.c = kotlin.d.a(com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$appVersionCode$2.INSTANCE);
        this.d = kotlin.d.a(com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$deviceModel$2.INSTANCE);
        this.e = kotlin.d.a(com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$osVersion$2.INSTANCE);
        this.f = kotlin.d.a(com.yunke.base.network.protocol.ApiProtocol$ApiInterceptor$serverEnv$2.INSTANCE);
        return;
    }

    private final void g(okhttp3.i p6, okhttp3.i$a p7)
    {
        String v2_8 = 0;
        if (p6.d("use_ai_host") == null) {
            StringBuilder v1_14 = this.b();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_14, "<get-appVersionName>(...)");
            p7.h("version", v1_14);
            p7.h("versionCode", this.a());
            p7.h("deviceModel", this.c());
            p7.h("osVersion", this.d());
            p7.h("env", this.e());
            StringBuilder v1_12 = com.yunke.base.utils.j.a.d();
            if (kotlin.text.StringsKt__StringsKt.W(v1_12)) {
                v1_12 = 0;
            }
            if (v1_12 != null) {
                p7.h("imei", v1_12);
            }
        }
        if (p6.d("need_add_token") != null) {
            String v3_19 = ((String) this.a.invoke());
            p7.h("token", v3_19);
            if (v3_19.length() > 0) {
                v2_8 = com.yunke.base.data.d.a.h();
            }
            if ((v2_8 != null) && (v2_8.length() != 0)) {
                p7.h("X-Livem-Session", v2_8);
            }
            p7.l("need_add_token");
        }
        if (p6.d("need_add_user_id") != null) {
            String v2_12 = com.yunke.base.data.d.a.d();
            if (v2_12 == null) {
                v2_12 = "";
            }
            p7.h("userId", v2_12);
            p7.l("need_add_user_id");
        }
        String v2_13 = p6.d("need_replace_host");
        if (v2_13 != null) {
            com.yunke.base.network.protocol.ApiProtocol.a(com.yunke.base.network.protocol.ApiProtocol.a, v2_13, p6, p7);
            p7.l("need_replace_host");
        }
        if (p6.d("use_yxz_host") != null) {
            com.yunke.base.network.protocol.ApiProtocol.a(com.yunke.base.network.protocol.ApiProtocol.a, com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getYxzUrl(), p6, p7);
            p7.l("use_yxz_host");
        }
        if (p6.d("use_yxz_login_host") != null) {
            com.yunke.base.network.protocol.ApiProtocol.a(com.yunke.base.network.protocol.ApiProtocol.a, com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getYxzLoginUrl(), p6, p7);
            p7.l("use_yxz_login_host");
        }
        if (p6.d("use_wxz_login_host") != null) {
            com.yunke.base.network.protocol.ApiProtocol.a(com.yunke.base.network.protocol.ApiProtocol.a, com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getWxzCrmUrl(), p6, p7);
            p7.l("use_wxz_login_host");
        }
        if (p6.d("use_ai_host") != null) {
            com.yunke.base.network.protocol.ApiProtocol.a(com.yunke.base.network.protocol.ApiProtocol.a, com.yunke.base.YKAppContext.Companion.getContext().getEnvironmentProvider().a().getNewAiApi(), p6, p7);
            if (!this.f(p6)) {
                String v5_3 = com.yunke.base.network.protocol.b.a.a();
                if ((v5_3 != null) && (!kotlin.text.StringsKt__StringsKt.W(v5_3))) {
                    StringBuilder v1_7 = new StringBuilder();
                    v1_7.append("Bearer ");
                    v1_7.append(v5_3);
                    p7.h("Authorization", v1_7.toString());
                } else {
                    p7.l("Authorization");
                }
            }
            p7.l("use_ai_host");
        }
        return;
    }

    public final String a()
    {
        return ((String) this.c.getValue());
    }

    public final String b()
    {
        return ((String) this.b.getValue());
    }

    public final String c()
    {
        return ((String) this.d.getValue());
    }

    public final String d()
    {
        return ((String) this.e.getValue());
    }

    public final String e()
    {
        return ((String) this.f.getValue());
    }

    public final boolean f(okhttp3.i p1)
    {
        return kotlin.jvm.internal.Intrinsics.areEqual(kotlin.collections.CollectionsKt___CollectionsKt.n0(p1.k().m()), "api-keys");
    }

    public final boolean h(okhttp3.i p3, okhttp3.j p4)
    {
        if (p4.H() == 401) {
            if (p3.d("use_ai_host") != null) {
                if (!this.f(p3)) {
                    return (kotlin.jvm.internal.Intrinsics.areEqual(p3.d("x-ai-key-retry"), "1") ^ 1);
                } else {
                    return 0;
                }
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    public okhttp3.j intercept(okhttp3.Interceptor$a p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "chain");
        okhttp3.i v0_4 = p4.request();
        okhttp3.i$a v1_4 = v0_4.i();
        this.g(v0_4, v1_4);
        okhttp3.i$a v1_0 = p4.proceed(v1_4.b());
        if (this.h(v0_4, v1_0)) {
            v1_0.close();
            com.yunke.base.network.protocol.a.a.a();
            okhttp3.i v0_3 = v0_4.i().h("x-ai-key-retry", "1").b();
            okhttp3.i$a v1_3 = v0_3.i();
            this.g(v0_3, v1_3);
            v1_3.l("x-ai-key-retry");
            return p4.proceed(v1_3.b());
        } else {
            return v1_0;
        }
    }
}
