package com.yunke.helper.ui.web;
public final class WebActivity$AndroidInterface$showDialg$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.web.WebActivity$AndroidInterface a;

    WebActivity$AndroidInterface$showDialg$1(com.yunke.helper.ui.web.WebActivity$AndroidInterface p1)
    {
        this.a = p1;
        return;
    }

    public void netFail(retrofit2.Call p1, String p2)
    {
        super.netFail(p1, p2);
        com.yunke.helper.util.f.a("网络异常 请稍后重试");
        return;
    }

    public void onSuccess(com.yunke.entity.YunkeDataEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "body");
        if (p4.getData() != null) {
            com.yunke.helper.dialog.ShareLinkDialog v0_9 = p4.getData();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
            if (!android.text.TextUtils.isEmpty(((com.yunke.common.net.entity.ArticleSaveEntity) v0_9).getShareUrl())) {
                com.yunke.helper.dialog.ShareLinkDialog v0_3 = p4.getData();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
                ((com.yunke.common.net.entity.ArticleSaveEntity) v0_3).getShareUrl();
                com.yunke.helper.dialog.ShareLinkDialog v0_7 = com.yunke.helper.dialog.ShareLinkDialog.m(this.a.d());
                v0_7.n(new com.yunke.helper.ui.web.WebActivity$AndroidInterface$showDialg$1$onSuccess$1(this.a, p4));
                v0_7.show(this.a.d().getSupportFragmentManager(), "");
                return;
            }
        }
        com.yunke.helper.util.f.a("分享失败");
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.onSuccess(((com.yunke.entity.YunkeDataEntity) p1));
        return;
    }
}
