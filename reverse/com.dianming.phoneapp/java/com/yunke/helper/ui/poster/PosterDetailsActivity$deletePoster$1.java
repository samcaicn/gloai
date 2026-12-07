package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity$deletePoster$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.poster.PosterDetailsActivity a;

    PosterDetailsActivity$deletePoster$1(com.yunke.helper.ui.poster.PosterDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.entity.YunkeStatusEntity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "body");
        android.widget.Toast.makeText(this.a, "删除成功!", 0).show();
        this.a.setResult(-1);
        this.a.finish();
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.entity.YunkeStatusEntity) p1));
        return;
    }
}
