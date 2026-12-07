package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$3 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    FriendVerificationTaskManager$executeActiveVerificationScriptWithCallback$3(String p1, kotlin.jvm.functions.Function1 p2)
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

    public final void invoke(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "reason");
        Boolean v0_2 = this.a;
        StringBuilder v1_1 = new StringBuilder();
        v1_1.append("主动加好友脚本被取消: ");
        v1_1.append(p4);
        com.yunke.util.j.c(v0_2, v1_1.toString());
        this.b.invoke(Boolean.FALSE);
        return;
    }
}
