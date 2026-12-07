package com.yunke.helper.script;
final class CoroutineScriptExecutor$c extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.CoroutineScriptExecutor$c a;

    static CoroutineScriptExecutor$c()
    {
        com.yunke.helper.script.CoroutineScriptExecutor$c.a = new com.yunke.helper.script.CoroutineScriptExecutor$c();
        return;
    }

    CoroutineScriptExecutor$c()
    {
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p8, String p9)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "tag");
        com.yunke.helper.ui.windows.Windows v9_4 = com.yunke.helper.UiApp.mContext;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "mContext");
        if (!kotlin.text.StringsKt.contains$default(p8, "失败", 0, 2, 0)) {
            v4_1 = 1;
        } else {
            v4_1 = 3;
        }
        String v5_1 = com.yunke.login.l0.C().userId;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getNotNullAPPUser().userId");
        com.yunke.util.FunctionClickStatisticsHelper.l(v9_4, 189, v4_1, v5_1);
        if (kotlin.text.StringsKt.contains$default(p8, "失败", 0, 2, 0)) {
            com.hjq.window.n.m("fl_gpt_chatting_grt_content");
            com.hjq.window.n.J("fl_gpt_chatting_grt_content");
            com.yunke.helper.ui.windows.Windows.a.a0(p8);
        }
        return;
    }
}
