package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTabFragment$argumentLivePlatform$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment this$0;

    public ChooseRemoteInteractionTabFragment$argumentLivePlatform$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.api.live.model.LivePlatform invoke()
    {
        com.yunke.api.live.model.LivePlatform v2_4;
        com.yunke.api.live.model.LivePlatform v2_3 = this.this$0.getArguments();
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getSerializable("live_platform");
        }
        if (!(v2_4 instanceof com.yunke.api.live.model.LivePlatform)) {
            return 0;
        } else {
            return ((com.yunke.api.live.model.LivePlatform) v2_4);
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
