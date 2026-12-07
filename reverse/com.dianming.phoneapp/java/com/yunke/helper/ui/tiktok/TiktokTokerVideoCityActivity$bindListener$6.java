package com.yunke.helper.ui.tiktok;
public final class TiktokTokerVideoCityActivity$bindListener$6 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity a;

    TiktokTokerVideoCityActivity$bindListener$6(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p0)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity$bindListener$6.d(p0);
        return;
    }

    private static final void d(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity p57)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "this$0");
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.l0(p57).l().setValue(new com.yunke.repository.model.TiktokTaskConfigModel(com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.h0(p57).getCustomerCount(), com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.h0(p57).getTodayCustomerCount(), 0, 0, 0, 0, 0, 0, "3", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -260, 262143, 0));
        return;
    }

    public void a(com.hjq.bar.TitleBar p9)
    {
        super.a(p9);
        new com.lxj.xpopup.XPopup$Builder(this.a).n("提示", "清空历史配置", "取消", "清空", new com.yunke.helper.ui.tiktok.s0(this.a), 0, 0).P();
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        com.yunke.helper.ui.tiktok.TiktokTokerVideoCityActivity.d0(this.a);
        return;
    }
}
