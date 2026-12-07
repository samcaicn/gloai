package com.yunke.home.ui.liveStream.interactivestrategy;
final class InteractiveStrategyFragment$onCollingTileClick$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment this$0;

    public InteractiveStrategyFragment$onCollingTileClick$1(com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment p1)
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

    public final void invoke(int p1)
    {
        com.yunke.home.view.InteractiveStrategyView v0_2 = com.yunke.home.ui.liveStream.interactivestrategy.InteractiveStrategyFragment.A(this.this$0);
        if (v0_2 != null) {
            v0_2.setCoolingTime((p1 * 10));
        }
        return;
    }
}
