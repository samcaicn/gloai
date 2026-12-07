package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity$onTitleBarListener$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.poster.PosterDetailsActivity a;

    PosterDetailsActivity$onTitleBarListener$1(com.yunke.helper.ui.poster.PosterDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p3)
    {
        com.yunke.helper.ui.poster.PosterDetailsActivity v3_0 = this.a;
        int v1 = 1;
        if (com.yunke.helper.ui.poster.PosterDetailsActivity.P(v3_0) == 1) {
            v1 = 2;
        }
        com.yunke.helper.ui.poster.PosterDetailsActivity.V(v3_0, v1);
        com.yunke.helper.ui.poster.PosterDetailsActivity.L(this.a);
        com.yunke.helper.ui.poster.PosterDetailsActivity.W(this.a);
        return;
    }
}
