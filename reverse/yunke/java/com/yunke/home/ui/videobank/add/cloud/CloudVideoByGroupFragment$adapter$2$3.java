package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoByGroupFragment$adapter$2$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment this$0;

    public CloudVideoByGroupFragment$adapter$2$3(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((Number) p1).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3)
    {
        String v1 = 0;
        if (com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.U(this.this$0)) {
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.S(this.this$0).clear();
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.V(this.this$0, 0);
        }
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v3_2 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.R(this.this$0).getItem(p3));
        if (v3_2 != null) {
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.S(this.this$0).add(v3_2);
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment v3_3 = this.this$0;
            com.yunke.home.model.vo.TreeGroupVO v0_8 = ((com.yunke.home.model.vo.TreeGroupVO) kotlin.collections.CollectionsKt___CollectionsKt.n0(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.S(v3_3)));
            if (v0_8 != null) {
                v1 = v0_8.getId();
            }
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.W(v3_3, v1);
            com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.Z(this.this$0);
            this.this$0.C();
            return;
        } else {
            return;
        }
    }
}
