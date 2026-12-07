package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoByGroupFragment$showDeleteLocalFileDialog$2 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.model.vo.TreeGroupVO $bean;
    final synthetic java.io.File $localFile;
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment this$0;

    public CloudVideoByGroupFragment$showDeleteLocalFileDialog$2(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p1, com.yunke.home.model.vo.TreeGroupVO p2, java.io.File p3)
    {
        this.this$0 = p1;
        this.$bean = p2;
        this.$localFile = p3;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.lxj.xpopup.core.BasePopupView) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.lxj.xpopup.core.BasePopupView p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "it");
        p2.p();
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.O(this.this$0, this.$bean, this.$localFile);
        return;
    }
}
