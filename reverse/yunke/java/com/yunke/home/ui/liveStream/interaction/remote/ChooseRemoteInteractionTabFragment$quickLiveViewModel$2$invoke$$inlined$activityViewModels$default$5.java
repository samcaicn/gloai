package com.yunke.home.ui.liveStream.interaction.remote;
public final class ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$5 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic j4.a $extrasProducer;
    final synthetic androidx.fragment.app.Fragment $this_activityViewModels;

    public ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$5(j4.a p1, androidx.fragment.app.Fragment p2)
    {
        this.$extrasProducer = p1;
        this.$this_activityViewModels = p2;
        super(0);
        return;
    }

    public final androidx.lifecycle.viewmodel.CreationExtras invoke()
    {
        String v0_0 = this.$extrasProducer;
        if (v0_0 != null) {
            String v0_3 = ((androidx.lifecycle.viewmodel.CreationExtras) v0_0.invoke());
            if (v0_3 != null) {
                return v0_3;
            }
        }
        androidx.lifecycle.viewmodel.CreationExtras v1_1 = this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireActivity().defaultViewModelCreationExtras");
        return v1_1;
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
