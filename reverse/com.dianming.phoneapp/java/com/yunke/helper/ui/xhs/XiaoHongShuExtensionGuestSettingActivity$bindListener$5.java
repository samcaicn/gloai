package com.yunke.helper.ui.xhs;
public final class XiaoHongShuExtensionGuestSettingActivity$bindListener$5 implements com.hjq.bar.b {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity a;

    XiaoHongShuExtensionGuestSettingActivity$bindListener$5(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public static synthetic void c(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p0)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$bindListener$5.d(p0);
        return;
    }

    private static final void d(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p57)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p57, "this$0");
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.m0(p57).l().setValue(new com.yunke.repository.model.TiktokTaskConfigModel(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.i0(p57).getCustomerCount(), com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.i0(p57).getTodayCustomerCount(), 0, 0, 0, 0, 0, 0, "4", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -260, 262143, 0));
        return;
    }

    public void a(com.hjq.bar.TitleBar p9)
    {
        super.a(p9);
        new com.lxj.xpopup.XPopup$Builder(this.a).n("提示", "清空历史配置", "取消", "清空", new com.yunke.helper.ui.xhs.b0(this.a), 0, 0).P();
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p1)
    {
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.e0(this.a);
        return;
    }
}
