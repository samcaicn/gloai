package com.yunke.helper.ui.poster;
public final class PosterSquareActivity$selecthPosterAuthority$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.poster.PosterSquareActivity a;

    PosterSquareActivity$selecthPosterAuthority$1(com.yunke.helper.ui.poster.PosterSquareActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p2)
    {
        super.onError(p2);
        if (p2 != null) {
            com.yunke.helper.ui.poster.PosterSquareActivity.M(this.a, p2);
        }
        return;
    }

    public void b(com.yunke.entity.YunkeStatusEntity p2)
    {
        if (p2 != null) {
            com.yunke.helper.ui.poster.PosterSquareActivity.M(this.a, p2);
        }
        return;
    }

    public bridge synthetic void onError(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.b(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
