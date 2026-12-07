package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$2(String p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "result");
        kotlin.jvm.functions.Function1 v0_3 = this.a;
        int v1_2 = new StringBuilder();
        v1_2.append("主动加好友脚本执行完成，结果: ");
        v1_2.append(p5);
        com.yunke.util.j.a(v0_3, v1_2.toString());
        this.b.invoke(Boolean.valueOf((kotlin.text.StringsKt.contains$default(p5, "失败", 0, 2, 0) ^ 1)));
        return;
    }
}
