package com.yunke.home.ui.timbre;
final class MySpeakListFragment$setupRecyclerView$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.timbre.MySpeakListFragment this$0;

    public MySpeakListFragment$setupRecyclerView$1(com.yunke.home.ui.timbre.MySpeakListFragment p1)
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
        com.yunke.home.ui.timbre.MySpeakListFragment.F(this.this$0, p2);
        return;
    }
}
