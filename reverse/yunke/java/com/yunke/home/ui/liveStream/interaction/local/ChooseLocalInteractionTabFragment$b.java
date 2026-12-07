package com.yunke.home.ui.liveStream.interaction.local;
public final class ChooseLocalInteractionTabFragment$b implements c1.b {
    public final synthetic com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment a;

    public ChooseLocalInteractionTabFragment$b(com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment p1)
    {
        this.a = p1;
        return;
    }

    public void onLeftClick(com.hjq.bar.TitleBar p3)
    {
        com.android.lib.base.fragment.tools.b.c(this.a, 0, 1, 0);
        return;
    }

    public void onRightClick(com.hjq.bar.TitleBar p7)
    {
        int v7_1 = com.yunke.home.ui.liveStream.interaction.local.ChooseLocalInteractionTabFragment.G(this.a);
        if (v7_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLauncher");
            v7_1 = 0;
        }
        android.content.Context v1 = this.a.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext(...)");
        v7_1.launch(com.yunke.home.ui.interactionbank.InteractionActivity$Companion.buildIntent$default(com.yunke.home.ui.interactionbank.InteractionActivity.Companion, v1, 0, 0, 4, 0));
        return;
    }
}
