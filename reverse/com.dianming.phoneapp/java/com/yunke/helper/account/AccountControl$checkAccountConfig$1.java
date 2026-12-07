package com.yunke.helper.account;
public final class AccountControl$checkAccountConfig$1 implements com.yunke.helper.account.ReadLocalConfigListener {
    final synthetic com.yunke.helper.account.AccountControl a;

    AccountControl$checkAccountConfig$1(com.yunke.helper.account.AccountControl p1)
    {
        this.a = p1;
        return;
    }

    public void a(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "imei");
        String v1_2 = com.blankj.utilcode.util.h.l();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("AccountControl ");
        v2_1.append(v1_2);
        v2_1.append(" 管控 listener...");
        com.yunke.util.LogUtils.a.c(v2_1.toString());
        com.yunke.helper.account.AccountControl.b(this.a, p5);
        return;
    }
}
