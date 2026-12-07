package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$4 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$4(String p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "errorMsg");
        Boolean v0_1 = this.a;
        com.yunke.helper.script.Script v1_2 = new StringBuilder();
        v1_2.append("被动脚本执行出错: ");
        v1_2.append(p10);
        com.yunke.util.j.c(v0_1, v1_2.toString());
        com.yunke.helper.script.Script.Y(com.yunke.helper.script.Script.a, 0, "自动打招呼", 0, 0, 0, 28, 0);
        this.b.invoke(Boolean.FALSE);
        return;
    }
}
