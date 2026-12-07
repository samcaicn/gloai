package com.yunke.helper.account;
public final class AccountControl {
    public static final com.yunke.helper.account.AccountControl$Companion a;
    public static final int b;
    private static final kotlin.Lazy c;

    static AccountControl()
    {
        com.yunke.helper.account.AccountControl.a = new com.yunke.helper.account.AccountControl$Companion(0);
        com.yunke.helper.account.AccountControl.c = kotlin.LazyKt.lazy(kotlin.LazyThreadSafetyMode.SYNCHRONIZED, com.yunke.helper.account.AccountControl$a.a);
        return;
    }

    private AccountControl()
    {
        return;
    }

    public synthetic AccountControl(kotlin.jvm.internal.DefaultConstructorMarker p1)
    {
        return;
    }

    public static final synthetic kotlin.Lazy a()
    {
        return com.yunke.helper.account.AccountControl.c;
    }

    public static final synthetic void b(com.yunke.helper.account.AccountControl p0, String p1)
    {
        p0.e(p1);
        return;
    }

    private final void c()
    {
        com.yunke.login.m1.c(com.yunke.helper.UiApp.mContext);
        com.yunke.helper.account.AccountControl$checkAccountConfig$1 v0_1 = com.yunke.util.LogUtils.a;
        String v1_4 = com.blankj.utilcode.util.h.l();
        String v2_3 = new StringBuilder();
        v2_3.append("AccountControl ");
        v2_3.append(v1_4);
        v2_3.append(" 管控 checkAccountConfig...");
        v0_1.c(v2_3.toString());
        String v2_0 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "mContext");
        String v1_3 = new com.yunke.helper.account.ReadLocalConfig(v2_0);
        String v2_1 = v1_3.d();
        String v4_1 = com.blankj.utilcode.util.h.l();
        String v5_1 = new StringBuilder();
        v5_1.append("AccountControl ");
        v5_1.append(v4_1);
        v5_1.append(" 管控 localConfig... ");
        v5_1.append(v2_1);
        v0_1.c(v5_1.toString());
        if ((v2_1 == null) || ((android.text.TextUtils.isEmpty(v2_1)) || ((android.text.TextUtils.isEmpty(com.yunke.login.m1.a().userId)) || (android.text.TextUtils.isEmpty(com.yunke.login.m1.a().token))))) {
            v1_3.b(new com.yunke.helper.account.AccountControl$checkAccountConfig$1(this));
            return;
        } else {
            String v1_5 = com.blankj.utilcode.util.h.l();
            StringBuilder v6_1 = new StringBuilder();
            v6_1.append("AccountControl ");
            v6_1.append(v1_5);
            v6_1.append(" 管控 获取到 ");
            v6_1.append(v2_1);
            v6_1.append("...userId");
            v6_1.append(com.yunke.login.m1.a().userId);
            v6_1.append(" token=");
            v6_1.append(com.yunke.login.m1.a().token);
            v0_1.c(v6_1.toString());
            this.e(v2_1);
            return;
        }
    }

    private final void e(String p3)
    {
        new com.yunke.helper.account.ReadRemoteConfig(p3, new com.yunke.helper.account.AccountControl$readRemote$1());
        return;
    }

    public final void d()
    {
        com.yunke.util.LogUtils.a.c(" AccountControl initAccount...");
        this.c();
        return;
    }

    public final void f()
    {
        com.yunke.util.LogUtils.a.c(" AccountControl resetAccount...");
        this.c();
        return;
    }
}
