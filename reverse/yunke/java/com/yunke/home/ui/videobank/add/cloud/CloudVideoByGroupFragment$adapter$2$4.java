package com.yunke.home.ui.videobank.add.cloud;
final class CloudVideoByGroupFragment$adapter$2$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment this$0;

    public CloudVideoByGroupFragment$adapter$2$4(com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Boolean) p2).booleanValue());
        return kotlin.l.a;
    }

    public final void invoke(int p2, boolean p3)
    {
        int v0_1;
        String v2_8 = ((com.yunke.home.model.vo.TreeGroupVO) com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.R(this.this$0).getItem(p2));
        if (v2_8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = ((com.yunke.home.model.response.VideoLibrary) v2_8.getPayload());
        }
        if (v0_1 != 0) {
            if (p3 == null) {
                com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.T(this.this$0).remove(((com.yunke.home.model.response.VideoLibrary) v2_8.getPayload()).getId());
            } else {
                com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.T(this.this$0).add(((com.yunke.home.model.response.VideoLibrary) v2_8.getPayload()).getId());
            }
        }
        com.yunke.home.ui.videobank.add.cloud.CloudVideoByGroupFragment.a0(this.this$0);
        return;
    }
}
