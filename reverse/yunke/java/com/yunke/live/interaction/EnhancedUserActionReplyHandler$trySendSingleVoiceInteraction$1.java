package com.yunke.live.interaction;
final class EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    Object L$0;
    int label;
    synthetic Object result;
    final synthetic com.yunke.live.interaction.EnhancedUserActionReplyHandler this$0;

    public EnhancedUserActionReplyHandler$trySendSingleVoiceInteraction$1(com.yunke.live.interaction.EnhancedUserActionReplyHandler p1, kotlin.coroutines.c p2)
    {
        this.this$0 = p1;
        super(p2);
        return;
    }

    public final Object invokeSuspend(Object p2)
    {
        this.result = p2;
        this.label = (this.label | -2147483648);
        return com.yunke.live.interaction.EnhancedUserActionReplyHandler.s(this.this$0, 0, 0, this);
    }
}
