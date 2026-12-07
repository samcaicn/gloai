package com.yunke.home.ui.main.mine;
final class MineFragment$subscribeData$3 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$subscribeData$3(com.yunke.home.ui.main.mine.MineFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p3)
    {
        if ((!(p3 instanceof p.b)) && ((!kotlin.jvm.internal.Intrinsics.areEqual(p3, com.android.lib.base.data.a.a)) && ((p3 instanceof p.a)))) {
            ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvLivePreCount.setText(String.valueOf(((Number) ((kotlin.Pair) ((p.a) p3).c()).getFirst()).intValue()));
            ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvLiveStopCount.setText(String.valueOf(((Number) ((kotlin.Pair) ((p.a) p3).c()).getSecond()).intValue()));
        }
        return;
    }
}
