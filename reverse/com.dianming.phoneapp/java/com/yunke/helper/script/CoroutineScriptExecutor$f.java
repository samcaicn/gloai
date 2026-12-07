package com.yunke.helper.script;
final class CoroutineScriptExecutor$f extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function2 {
    public static final com.yunke.helper.script.CoroutineScriptExecutor$f a;

    static CoroutineScriptExecutor$f()
    {
        com.yunke.helper.script.CoroutineScriptExecutor$f.a = new com.yunke.helper.script.CoroutineScriptExecutor$f();
        return;
    }

    CoroutineScriptExecutor$f()
    {
        super(2);
        return;
    }

    public static synthetic void a()
    {
        com.yunke.helper.script.CoroutineScriptExecutor$f.b();
        return;
    }

    private static final void b()
    {
        com.yunke.helper.ui.FloatWindowUtils.Q().V("fl_menu_home_move", com.yunke.helper.UiApp.mContext);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((String) p1), ((String) p2));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(String p3, String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "result");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "tag");
        if (kotlin.jvm.internal.Intrinsics.areEqual(p4, "辅助回复")) {
            new android.os.Handler().postDelayed(new com.yunke.helper.script.a(), 1000);
        }
        return;
    }
}
