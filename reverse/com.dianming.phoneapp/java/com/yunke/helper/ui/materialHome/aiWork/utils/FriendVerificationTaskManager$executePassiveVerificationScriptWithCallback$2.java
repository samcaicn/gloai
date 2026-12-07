package com.yunke.helper.ui.materialHome.aiWork.utils;
final class FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    final synthetic String a;
    final synthetic kotlin.jvm.functions.Function1 b;

    FriendVerificationTaskManager$executePassiveVerificationScriptWithCallback$2(String p1, kotlin.jvm.functions.Function1 p2)
    {
        this.a = p1;
        this.b = p2;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p9, String p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "tag");
        com.yunke.helper.script.Script v0_4 = this.a;
        int v1_4 = new StringBuilder();
        v1_4.append("被动脚本执行完成: result=");
        v1_4.append(p9);
        v1_4.append(", tag=");
        v1_4.append(p10);
        com.yunke.util.j.a(v0_4, v1_4.toString());
        int v1_2 = (kotlin.text.StringsKt.contains$default(p9, "失败", 0, 2, 0) ^ 1);
        com.yunke.helper.script.Script.Y(com.yunke.helper.script.Script.a, v1_2, p10, 0, 0, 0, 28, 0);
        this.b.invoke(Boolean.valueOf(v1_2));
        return;
    }
}
