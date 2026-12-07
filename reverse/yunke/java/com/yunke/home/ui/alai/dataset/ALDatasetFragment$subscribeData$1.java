package com.yunke.home.ui.alai.dataset;
final class ALDatasetFragment$subscribeData$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.alai.dataset.ALDatasetFragment this$0;

    public ALDatasetFragment$subscribeData$1(com.yunke.home.ui.alai.dataset.ALDatasetFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.android.lib.base.data.Resource) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.android.lib.base.data.Resource p4)
    {
        int v0_4;
        if (!(p4 instanceof p.d)) {
            v0_4 = 0;
        } else {
            int v0_6;
            if (!(p4 instanceof p.a)) {
                v0_6 = 0;
            } else {
                v0_6 = ((p.a) p4);
            }
            int v0_2;
            if (v0_6 == 0) {
                v0_2 = 0;
            } else {
                v0_2 = ((java.util.List) v0_6.c());
            }
            if (v0_2 == 0) {
                v0_2 = kotlin.collections.o.j();
            }
            if (v0_2.size() < com.yunke.home.ui.alai.dataset.ALDatasetFragment.L(this.this$0)) {
            } else {
                v0_4 = 1;
            }
        }
        com.yunke.home.ui.alai.dataset.ALDatasetFragment v3_1 = this.this$0;
        kotlin.jvm.internal.Intrinsics.checkNotNull(p4);
        com.android.lib.base.ui.c.b(v3_1, p4, new com.yunke.home.ui.alai.dataset.ALDatasetFragment$subscribeData$1$1(v0_4), 0);
        return;
    }
}
