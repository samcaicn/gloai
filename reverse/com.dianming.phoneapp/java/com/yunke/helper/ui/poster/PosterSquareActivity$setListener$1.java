package com.yunke.helper.ui.poster;
public final class PosterSquareActivity$setListener$1 implements com.yunke.view.TitlebarUI$a {
    final synthetic com.yunke.helper.ui.poster.PosterSquareActivity a;

    PosterSquareActivity$setListener$1(com.yunke.helper.ui.poster.PosterSquareActivity p1)
    {
        this.a = p1;
        return;
    }

    public void onTitleLeftClick(android.view.View p1)
    {
        this.a.finish();
        return;
    }

    public void onTitleRightClick(android.view.View p4)
    {
        if (!com.yunke.helper.ui.poster.PosterSquareActivity.N(this.a)) {
            this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.poster.PosterFunctionIntroductionActivity));
            return;
        } else {
            this.a.startActivity(new android.content.Intent(this.a, com.yunke.helper.ui.poster.PosterMyDesignActivity));
            return;
        }
    }
}
