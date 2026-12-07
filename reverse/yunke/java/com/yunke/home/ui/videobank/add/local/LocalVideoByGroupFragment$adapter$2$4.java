package com.yunke.home.ui.videobank.add.local;
final class LocalVideoByGroupFragment$adapter$2$4 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment this$0;

    public LocalVideoByGroupFragment$adapter$2$4(com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((Number) p1).intValue(), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(int p3, int p4)
    {
        int v3_8 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.this$0).getItem(p3));
        if (v3_8 != 0) {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.O(this.this$0).p(Integer.parseInt(v3_8.getVideo().getId()), v3_8.getOrder());
        }
        int v3_5 = ((com.yunke.home.model.vo.ChooseVideoLibraryVO) com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.L(this.this$0).getItem(p4));
        if (v3_5 != 0) {
            com.yunke.home.ui.videobank.add.local.LocalVideoByGroupFragment.O(this.this$0).p(Integer.parseInt(v3_5.getVideo().getId()), v3_5.getOrder());
        }
        return;
    }
}
