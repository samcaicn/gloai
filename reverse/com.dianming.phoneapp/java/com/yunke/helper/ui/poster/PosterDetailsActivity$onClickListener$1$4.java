package com.yunke.helper.ui.poster;
public final class PosterDetailsActivity$onClickListener$1$4 implements com.hjq.permissions.e {
    final synthetic com.yunke.helper.ui.poster.PosterDetailsActivity a;

    PosterDetailsActivity$onClickListener$1$4(com.yunke.helper.ui.poster.PosterDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p19, boolean p20)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "permissions");
        if (p20) {
            com.yunke.helper.ui.poster.PosterDetailsActivity v5 = this.a;
            new com.lxj.xpopup.XPopup$Builder(this.a).r(new com.yunke.common.dialog.DialogCommonText(v5, "请求手机存储读写权限", "开启手机存储读写权限,才能同步网络资源呢，如果不开启将无法使用相关功能", 0, 0, 0, 0, 0, 0, 0, new com.yunke.helper.ui.poster.PosterDetailsActivity$onClickListener$1$4$onDenied$1(v5, p19), 1016, 0)).P();
        }
        return;
    }

    public void b(java.util.List p2, boolean p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "permissions");
        android.widget.Toast v2_2 = this.a;
        com.yunke.helper.ui.poster.PosterDetailsActivity.R(v2_2, com.yunke.helper.ui.poster.PosterDetailsActivity.Q(v2_2), 1);
        android.widget.Toast.makeText(this.a, "保存成功", 0).show();
        return;
    }
}
