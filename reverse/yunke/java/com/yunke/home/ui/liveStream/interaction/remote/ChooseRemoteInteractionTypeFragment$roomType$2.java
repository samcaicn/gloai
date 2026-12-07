package com.yunke.home.ui.liveStream.interaction.remote;
final class ChooseRemoteInteractionTypeFragment$roomType$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment this$0;

    public ChooseRemoteInteractionTypeFragment$roomType$2(com.yunke.home.ui.liveStream.interaction.remote.ChooseRemoteInteractionTypeFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final com.yunke.api.live.model.RoomType invoke()
    {
        com.yunke.api.live.model.RoomType v2_4;
        com.yunke.api.live.model.RoomType v2_3 = this.this$0.getArguments();
        com.yunke.api.live.model.RoomType v0_1 = 0;
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getSerializable("room_type");
        }
        if ((v2_4 instanceof com.yunke.api.live.model.RoomType)) {
            v0_1 = ((com.yunke.api.live.model.RoomType) v2_4);
        }
        if (v0_1 != null) {
            return v0_1;
        } else {
            return com.yunke.api.live.model.RoomType.NORMAL;
        }
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
