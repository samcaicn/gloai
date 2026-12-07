package com.yunke.helper.ui.newMain.aiHosting;
final class HostingGlobalSettingsActivity$startCollectAccounts$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity a;

    HostingGlobalSettingsActivity$startCollectAccounts$3(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        String v0_2 = new StringBuilder();
        v0_2.append("-n7 获取账号信息-中断---");
        v0_2.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_2.toString());
        com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.N(this.a).s();
        return;
    }
}
