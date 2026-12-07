package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$3 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic androidx.fragment.app.Fragment $this_activityViewModels;

    public ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$3(androidx.fragment.app.Fragment p1)
    {
        this.$this_activityViewModels = p1;
        super(0);
        return;
    }

    public final androidx.lifecycle.ViewModelProvider$Factory invoke()
    {
        androidx.lifecycle.ViewModelProvider$Factory v1_3 = this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireActivity().defaultViewModelProviderFactory");
        return v1_3;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
