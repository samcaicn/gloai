package com.yunke.home.ui.script.create;
final class ScriptGenerateActivity$observeViewModel$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.script.create.ScriptGenerateActivity this$0;

    public ScriptGenerateActivity$observeViewModel$3(com.yunke.home.ui.script.create.ScriptGenerateActivity p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((String) p1));
        return kotlin.l.a;
    }

    public final void invoke(String p2)
    {
        if (p2 != null) {
            new androidx.appcompat.app.AlertDialog$Builder(this.this$0).setMessage(p2).setPositiveButton("确定", 0).show();
        }
        return;
    }
}
