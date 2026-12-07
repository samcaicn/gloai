package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTabFragment$liveType$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment this$0;

    public ChooseRemoteInteractionTabFragment$liveType$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTabFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.api.live.model.LiveType invoke()
    {
        com.yunke.api.live.model.LiveType v2_4;
        com.yunke.api.live.model.LiveType v2_3 = this.this$0.getArguments();
        com.yunke.api.live.model.LiveType v0_1 = 0;
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getSerializable("live_type");
        }
        if ((v2_4 instanceof com.yunke.api.live.model.LiveType)) {
            v0_1 = ((com.yunke.api.live.model.LiveType) v2_4);
        }
        if (v0_1 != null) {
            return v0_1;
        } else {
            return com.yunke.api.live.model.LiveType.LIVE_VIDEO;
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
