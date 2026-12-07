package com.yunke.helper.ui;
final class SendMoneyScriptLibraryActivity$titleTab$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function0 {
    public static final com.yunke.helper.ui.SendMoneyScriptLibraryActivity$titleTab$2 a;

    static SendMoneyScriptLibraryActivity$titleTab$2()
    {
        com.yunke.helper.ui.SendMoneyScriptLibraryActivity$titleTab$2.a = new com.yunke.helper.ui.SendMoneyScriptLibraryActivity$titleTab$2();
        return;
    }

    SendMoneyScriptLibraryActivity$titleTab$2()
    {
        super(0);
        return;
    }

    public final com.yunke.common.net.entity.ScriptGroupEntity[] a()
    {
        com.yunke.common.net.entity.ScriptGroupEntity[] v0_1 = new com.yunke.common.net.entity.ScriptGroupEntity();
        v0_1.setId(-4);
        v0_1.setName("红包");
        com.yunke.common.net.entity.ScriptGroupEntity v1_3 = new com.yunke.common.net.entity.ScriptGroupEntity();
        v1_3.setId(-5);
        v1_3.setName("人设");
        return new com.yunke.common.net.entity.ScriptGroupEntity[] {v0_1, v1_3});
    }

    public bridge synthetic Object invoke()
    {
        return this.a();
    }
}
