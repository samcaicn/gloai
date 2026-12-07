package com.yunke.guitask.api;
public final class a$a implements okhttp3.Interceptor {

    public a$a()
    {
        return;
    }

    public final okhttp3.j intercept(okhttp3.Interceptor$a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "chain");
        return p3.proceed(p3.request().i().h("Authorization", "Bearer b21a8abd-98c0-49df-8032-6950025a0df2").h("Content-Type", "application/json").l("use_ai_host").b());
    }
}
