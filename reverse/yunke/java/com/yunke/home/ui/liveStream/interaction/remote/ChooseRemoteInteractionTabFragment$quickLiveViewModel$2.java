package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTabFragment$quickLiveViewModel$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment this$0;

    public ChooseRemoteInteractionTabFragment$quickLiveViewModel$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.home.ui.liveStream.BaseLiveViewModel invoke()
    {
        if (com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment.E(this.this$0) != com.yunke.api.live.model.LiveType.LIVE_STUDIO) {
            com.yunke.home.ui.liveStream.BaseLiveViewModel v4_8 = this.this$0;
            return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(v4_8, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.QuickLiveViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$4(v4_8), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$5(0, v4_8), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$6(v4_8)).getValue());
        } else {
            com.yunke.home.ui.liveStream.BaseLiveViewModel v4_4 = this.this$0;
            return ((com.yunke.home.ui.liveStream.BaseLiveViewModel) androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(v4_4, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.liveStream.quicklive.studio.LiveViewModel), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$1(v4_4), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$2(0, v4_4), new com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment$quickLiveViewModel$2$invoke$$inlined$activityViewModels$default$3(v4_4)).getValue());
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
