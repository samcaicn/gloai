package com.yunke.helper.ui.xhs;
public final class XiaoHongShuExtensionGuestSettingActivity$initView$5 extends com.zhy.view.flowlayout.b {
    final synthetic com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity d;

    XiaoHongShuExtensionGuestSettingActivity$initView$5(com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity p1, java.util.List p2)
    {
        this.d = p1;
        super(p2);
        return;
    }

    public bridge synthetic android.view.View d(com.zhy.view.flowlayout.FlowLayout p1, int p2, Object p3)
    {
        return this.k(p1, p2, ((com.yunke.repository.db.table.TokerTiktokLabelModel) p3));
    }

    public android.view.View k(com.zhy.view.flowlayout.FlowLayout p2, int p3, com.yunke.repository.db.table.TokerTiktokLabelModel p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "model");
        return new com.yunke.helper.ui.tiktok.view.TiktokCommentFilterWordView(this.d, new com.yunke.helper.ui.xhs.XiaoHongShuExtensionGuestSettingActivity$initView$5$getView$1(), p4);
    }
}
