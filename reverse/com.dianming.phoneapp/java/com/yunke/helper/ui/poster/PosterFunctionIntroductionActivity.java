package com.yunke.helper.ui.poster;
public final class PosterFunctionIntroductionActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int b = 8;
    private com.yunke.view.TitlebarUI a;

    static PosterFunctionIntroductionActivity()
    {
        return;
    }

    public PosterFunctionIntroductionActivity()
    {
        return;
    }

    public static synthetic void J(android.view.View p0)
    {
        com.yunke.helper.ui.poster.PosterFunctionIntroductionActivity.K(p0);
        return;
    }

    private static final void K(android.view.View p0)
    {
        com.yunke.helper.util.f.a("请联系管理员在管理后台为您联系开通使用权限!");
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_5 = this.findViewById(2131364887);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "findViewById(R.id.title_bar)");
        android.widget.TextView v0_1 = ((com.yunke.view.TitlebarUI) v0_5);
        this.a = v0_1;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("titlbar");
            v0_1 = 0;
        }
        v0_1.a(this, "功能介绍");
        ((android.widget.TextView) this.findViewById(2131365324)).setOnClickListener(new com.yunke.helper.ui.poster.c());
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        return 2131558631;
    }
}
