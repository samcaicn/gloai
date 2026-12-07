package com.yunke.home.ui.remotescript.create;
public final class LiveScriptGenerateFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment a;

    public LiveScriptGenerateFragment$b(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p6)
    {
        y1.a$a v0_9 = Boolean.TRUE;
        int v3 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.J(this.a).y().getValue(), v0_9)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.J(this.a).x().getValue(), v0_9)) {
                com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
                return;
            } else {
                y1.a$a v0_1 = this.a.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "requireContext(...)");
                int v6_9 = new com.yunke.home.ui.dialog.DelDialog(v0_1, "提示", "生成的剧本未保存，确定要退出吗？");
                v6_9.S(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$b$b(this.a));
                new y1.a$a(this.a.requireContext()).p(Boolean.FALSE).h(v3).o(v3).k(v3).n(1).d(v6_9).J();
                return;
            }
        } else {
            y1.a$a v0_7 = this.a.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "requireContext(...)");
            int v6_13 = new com.yunke.home.ui.dialog.DelDialog(v0_7, "取消生成", "剧本正在生成中，确定要取消吗？");
            v6_13.S(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$b$a(this.a));
            new y1.a$a(this.a.requireContext()).p(Boolean.FALSE).h(v3).o(v3).k(v3).n(1).d(v6_13).J();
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
