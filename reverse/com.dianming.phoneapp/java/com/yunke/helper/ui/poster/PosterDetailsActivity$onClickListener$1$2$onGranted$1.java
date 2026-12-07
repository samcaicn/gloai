package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity$onClickListener$1$2$onGranted$1 implements com.yunke.helper.dialog.PosterDialog$a {
    final synthetic com.yunke.helper.ui.poster.PosterDetailsActivity a;

    PosterDetailsActivity$onClickListener$1$2$onGranted$1(com.yunke.helper.ui.poster.PosterDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.MassSendGroupSettingActivity);
        v0_1.putExtra("type", 4);
        v0_1.putExtra("id", com.yunke.helper.ui.poster.PosterDetailsActivity.O(this.a));
        com.yunke.helper.ui.poster.PosterDetailsActivity v1_1 = this.a;
        v0_1.putExtra("poster_path", com.yunke.helper.ui.poster.PosterDetailsActivity.R(v1_1, com.yunke.helper.ui.poster.PosterDetailsActivity.Q(v1_1), 0));
        this.a.startActivity(v0_1);
        return;
    }

    public void b()
    {
        android.content.Intent v0_1 = new android.content.Intent(this.a, com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
        v0_1.putExtra("type", 4);
        v0_1.putExtra("id", com.yunke.helper.ui.poster.PosterDetailsActivity.O(this.a));
        com.yunke.helper.ui.poster.PosterDetailsActivity v1_1 = this.a;
        v0_1.putExtra("poster_path", com.yunke.helper.ui.poster.PosterDetailsActivity.R(v1_1, com.yunke.helper.ui.poster.PosterDetailsActivity.Q(v1_1), 0));
        this.a.startActivity(v0_1);
        return;
    }
}
