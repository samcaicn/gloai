package com.yunke.home.ui.script.create;
final class ScriptGenerateActivity$observeViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateActivity this$0;

    public ScriptGenerateActivity$observeViewModel$2(com.yunke.home.ui.script.create.ScriptGenerateActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public static synthetic void a(com.yunke.home.ui.script.create.ScriptGenerateActivity p0)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity$observeViewModel$2.invoke$lambda$0(p0);
        return;
    }

    private static final void invoke$lambda$0(com.yunke.home.ui.script.create.ScriptGenerateActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(p1).scrollContent.fullScroll(130);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p2)
    {
        com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).tvContent.setText(p2);
        com.yunke.home.ui.script.create.ScriptGenerateActivity.y(this.this$0, p2);
        if ((p2 != null) && (p2.length() > 0)) {
            com.yunke.home.ui.script.create.ScriptGenerateActivity.w(this.this$0).scrollContent.post(new com.yunke.home.ui.script.create.x(this.this$0));
        }
        return;
    }
}
