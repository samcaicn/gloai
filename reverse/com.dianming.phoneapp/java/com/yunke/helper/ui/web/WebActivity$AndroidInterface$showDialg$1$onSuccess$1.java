package com.yunke.helper.ui.web;
public final class WebActivity$AndroidInterface$showDialg$1$onSuccess$1 implements com.yunke.helper.dialog.ShareLinkDialog$a {
    final synthetic com.yunke.helper.ui.web.WebActivity$AndroidInterface a;
    final synthetic com.yunke.entity.YunkeDataEntity b;

    WebActivity$AndroidInterface$showDialg$1$onSuccess$1(com.yunke.helper.ui.web.WebActivity$AndroidInterface p1, com.yunke.entity.YunkeDataEntity p2)
    {
        this.a = p1;
        this.b = p2;
        return;
    }

    public void a()
    {
        com.yunke.helper.ui.web.WebActivity$AndroidInterface v0 = this.a;
        String v1_2 = this.b.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0.e("", ((com.yunke.common.net.entity.ArticleSaveEntity) v1_2).getShareUrl(), "免费领取VIP会员", "", 1);
        return;
    }

    public void b()
    {
        com.yunke.helper.ui.web.WebActivity$AndroidInterface v0 = this.a;
        String v1_2 = this.b.getData();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0.e("", ((com.yunke.common.net.entity.ArticleSaveEntity) v1_2).getShareUrl(), "免费领取VIP会员", "", 0);
        return;
    }
}
