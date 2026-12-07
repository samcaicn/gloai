package com.yunke.home.ui.remotescript.create;
final class LiveScriptGenerateFragment$observeViewModel$4 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment this$0;

    public LiveScriptGenerateFragment$observeViewModel$4(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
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
            new androidx.appcompat.app.AlertDialog$Builder(this.this$0.requireContext()).setMessage(p2).setPositiveButton("确定", 0).show();
        }
        return;
    }
}
