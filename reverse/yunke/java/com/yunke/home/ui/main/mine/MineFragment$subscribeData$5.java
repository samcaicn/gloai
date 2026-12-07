package com.yunke.home.ui.main.mine;
final class MineFragment$subscribeData$5 extends kotlin.jvm.internal.Lambda implements j4.l {
    final synthetic com.yunke.home.ui.main.mine.MineFragment this$0;

    public MineFragment$subscribeData$5(com.yunke.home.ui.main.mine.MineFragment p1)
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

    public final void invoke(com.android.lib.base.data.Resource p5)
    {
        if (!(p5 instanceof p.b)) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p5, com.android.lib.base.data.a.a)) {
                if (!(p5 instanceof p.a)) {
                    if ((p5 instanceof p.c)) {
                        ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).srlRefresh.setRefreshing(0);
                        ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvHBXBindInfo.setText("未绑定");
                        com.yunke.home.ui.main.mine.MineFragment.J(this.this$0, 0);
                        com.yunke.home.ui.main.mine.MineFragment.I(this.this$0, 0);
                    }
                    return;
                } else {
                    ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).srlRefresh.setRefreshing(0);
                    ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).tvHBXBindInfo.setText("已绑定");
                    com.yunke.home.ui.main.mine.MineFragment.J(this.this$0, ((com.yunke.api.home.model.HBXBindInfo) ((p.a) p5).c()));
                    com.yunke.home.ui.main.mine.MineFragment.I(this.this$0, 1);
                    return;
                }
            } else {
                ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).srlRefresh.setRefreshing(1);
                return;
            }
        } else {
            ((com.yunke.home.databinding.FragmentMainMineBinding) this.this$0.getVb()).srlRefresh.setRefreshing(0);
            com.yunke.home.ui.main.mine.MineFragment.I(this.this$0, 0);
            com.yunke.home.ui.main.mine.MineFragment.J(this.this$0, 0);
            return;
        }
    }
}
