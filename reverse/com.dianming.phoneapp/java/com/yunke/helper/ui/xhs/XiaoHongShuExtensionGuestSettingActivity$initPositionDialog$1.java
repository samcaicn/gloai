package com.yunke.helper.ui.xhs;
public final class XiaoHongShuExtensionGuestSettingActivity$initPositionDialog$1 implements com.yunke.helper.ui.tiktok.ChoosePositionDialogFragment$OnClickListener {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity a;

    XiaoHongShuExtensionGuestSettingActivity$initPositionDialog$1(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "body");
        com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.k0(this.a).clear();
        if (!p2.isEmpty()) {
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.k0(this.a).addAll(p2);
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.n0(this.a);
            return;
        } else {
            com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity.n0(this.a);
            return;
        }
    }
}
