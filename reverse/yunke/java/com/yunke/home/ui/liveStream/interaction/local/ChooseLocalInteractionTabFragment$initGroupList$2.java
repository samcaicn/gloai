package com.yunke.home.ui.liveStream.interaction.local;
final class ChooseLocalInteractionTabFragment$initGroupList$2 extends kotlin.jvm.internal.Lambda implements j4.p {
    final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment this$0;

    public ChooseLocalInteractionTabFragment$initGroupList$2(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p1)
    {
        this.this$0 = p1;
        super(2);
        return;
    }

    public bridge synthetic Object invoke(Object p1, Object p2)
    {
        this.invoke(((com.yunke.home.model.vo.GroupVO) p1), ((Number) p2).intValue());
        return kotlin.l.a;
    }

    public final void invoke(com.yunke.home.model.vo.GroupVO p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "group");
        if (p3 != com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.C(this.this$0)) {
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.K(this.this$0, p3);
            com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.M(this.this$0, p2, p3);
        }
        return;
    }
}
