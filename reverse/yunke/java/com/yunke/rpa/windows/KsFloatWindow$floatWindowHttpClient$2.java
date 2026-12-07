package com.yunke.rpa.windows;
final class KsFloatWindow$floatWindowHttpClient$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    public static final com.yunke.rpa.windows.KsFloatWindow$floatWindowHttpClient$2 INSTANCE;

    static KsFloatWindow$floatWindowHttpClient$2()
    {
        com.yunke.rpa.windows.KsFloatWindow$floatWindowHttpClient$2.INSTANCE = new com.yunke.rpa.windows.KsFloatWindow$floatWindowHttpClient$2();
        return;
    }

    public KsFloatWindow$floatWindowHttpClient$2()
    {
        super(0);
        return;
    }

    private static final void invoke$lambda$2$lambda$0(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        Object[] v1_3 = new StringBuilder();
        v1_3.append("HTTP: ");
        v1_3.append(p3);
        Object[] v1_1 = new Object[0];
        timber.log.Timber.a.a(v1_3.toString(), v1_1);
        return;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }

    public final okhttp3.OkHttpClient invoke()
    {
        okhttp3.OkHttpClient v3_0 = new okhttp3.OkHttpClient$a;
        v3_0();
        java.util.concurrent.TimeUnit v0 = java.util.concurrent.TimeUnit.SECONDS;
        v3_0.e(30, v0);
        v3_0.R(30, v0);
        v3_0.U(30, v0);
        return v3_0.c();
    }
}
