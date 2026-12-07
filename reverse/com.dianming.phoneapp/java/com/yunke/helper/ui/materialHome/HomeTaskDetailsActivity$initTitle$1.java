package com.yunke.helper.ui.materialHome;
public final class HomeTaskDetailsActivity$initTitle$1 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity a;

    HomeTaskDetailsActivity$initTitle$1(com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.hjq.bar.TitleBar p6)
    {
        new com.lxj.xpopup.XPopup$Builder(this.a).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(this.a, "是否删除", "是否删除当前内容", "删除").a0(new com.yunke.helper.ui.materialHome.HomeTaskDetailsActivity$initTitle$1$onRightClick$1(this.a))).P();
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        this.a.finish();
        return;
    }
}
