package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTypeFragment$livePlatform$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment this$0;

    public ChooseRemoteInteractionTypeFragment$livePlatform$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.api.live.model.LivePlatform invoke()
    {
        com.yunke.api.live.model.LivePlatform v2_4;
        com.yunke.api.live.model.LivePlatform v2_3 = this.this$0.getArguments();
        com.yunke.api.live.model.LivePlatform v0_1 = 0;
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getSerializable("live_platform");
        }
        if ((v2_4 instanceof com.yunke.api.live.model.LivePlatform)) {
            v0_1 = ((com.yunke.api.live.model.LivePlatform) v2_4);
        }
        if (v0_1 != null) {
            return v0_1;
        } else {
            return com.yunke.api.live.model.LivePlatform.CUSTOM;
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
