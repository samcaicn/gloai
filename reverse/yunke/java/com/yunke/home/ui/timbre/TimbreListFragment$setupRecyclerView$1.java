package com.yunke.home.ui.timbre;
final class TimbreListFragment$setupRecyclerView$1 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.timbre.TimbreListFragment this$0;

    public TimbreListFragment$setupRecyclerView$1(com.yunke.home.ui.timbre.TimbreListFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.ui.timbre.l) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.ui.timbre.l p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "item");
        if (p2.a() != com.yunke.home.ui.timbre.ChooseSpeakerSource.MINE) {
            com.yunke.home.ui.timbre.TimbreListFragment.F(this.this$0, p2.b());
            return;
        } else {
            com.yunke.home.ui.timbre.TimbreListFragment.D(this.this$0, p2.b());
            return;
        }
    }
}
