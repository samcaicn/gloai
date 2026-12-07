package com.yunke.home.ui.timbre;
final class TimbreListFragment$setupRecyclerView$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.timbre.TimbreListFragment this$0;

    public TimbreListFragment$setupRecyclerView$2(com.yunke.home.ui.timbre.TimbreListFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.api.home.model.SpeakInfo) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.SpeakInfo p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "speakInfo");
        com.yunke.home.ui.timbre.TimbreListFragment.E(this.this$0, p1);
        return;
    }
}
