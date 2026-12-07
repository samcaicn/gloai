package com.yunke.home.ui.liveStream.interaction;
final class BindRoomFragment$toInteractionReplyRatioAfterBind$2 extends kotlin.jvm.internal.Lambda implements j4.a {
    final synthetic com.yunke.home.ui.liveStream.interaction.BindRoomFragment this$0;

    public BindRoomFragment$toInteractionReplyRatioAfterBind$2(com.yunke.home.ui.liveStream.interaction.BindRoomFragment p1)
    {
        this.this$0 = p1;
        super(0);
        return;
    }

    public final Boolean invoke()
    {
        Boolean v2_3 = this.this$0.getArguments();
        int v0 = 0;
        if ((v2_3 != null) && (v2_3.getBoolean("to_interaction_reply_ratio", 0) == 1)) {
            v0 = 1;
        }
        return Boolean.valueOf(v0);
    }

    public bridge synthetic Object invoke()
    {
        return this.invoke();
    }
}
