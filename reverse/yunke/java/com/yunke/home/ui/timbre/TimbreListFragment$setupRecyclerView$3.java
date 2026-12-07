package com.yunke.home.ui.timbre;
final class TimbreListFragment$setupRecyclerView$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.TimbreListFragment this$0;

    public TimbreListFragment$setupRecyclerView$3(com.yunke.home.ui.timbre.TimbreListFragment p1)
    {
        this.this$0 = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((com.yunke.api.home.model.SpeakInfo) p1));
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.api.home.model.SpeakInfo p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "speakInfo");
        com.yunke.home.ui.timbre.TimbreListFragment.L(this.this$0, p2);
        return;
    }
}
