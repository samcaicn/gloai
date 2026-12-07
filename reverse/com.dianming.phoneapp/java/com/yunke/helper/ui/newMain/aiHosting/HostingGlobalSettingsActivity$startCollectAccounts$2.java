package com.yunke.helper.ui.newMain.aiHosting;
final class HostingGlobalSettingsActivity$startCollectAccounts$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity a;

    HostingGlobalSettingsActivity$startCollectAccounts$2(com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity p1)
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
        String v0_3 = new StringBuilder();
        v0_3.append("-n7 获取账号信息---");
        v0_3.append(p3);
        com.yunke.util.j.c("AutoTaskQueueService", v0_3.toString());
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p3, "主动中断")) {
            com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.N(this.a).t();
            return;
        } else {
            com.yunke.helper.ui.newMain.aiHosting.HostingGlobalSettingsActivity.N(this.a).s();
            return;
        }
    }
}
