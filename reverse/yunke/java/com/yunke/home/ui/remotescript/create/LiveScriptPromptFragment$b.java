package com.yunke.home.ui.remotescript.create;
public final class LiveScriptPromptFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment a;

    public LiveScriptPromptFragment$b(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void a(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$b.b(p0, p1, p2);
        return;
    }

    public static final void b(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.F(p1).m();
        com.android.lib.base.fragment.tools.b.c(p1, 0, 1, 0);
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.F(this.a).s().getValue(), Boolean.TRUE)) {
            com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
            return;
        } else {
            new androidx.appcompat.app.AlertDialog$Builder(this.a.requireContext()).setTitle("取消生成").setMessage("提示词正在生成中，确定要取消吗？").setPositiveButton("确定", new com.yunke.home.ui.remotescript.create.o(this.a)).setNegativeButton("继续等待", 0).show();
            return;
        }
    }

    public void onRightClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }

    public void onTitleClick(com.hjq.bar.TitleBar p1)
    {
        return;
    }
}
