package com.yunke.live.interaction;
final class EnhancedUserActionReplyHandler$processPendingLikes$names$1 extends kotlin.jvm.internal.Lambda implements j4.l {
    public static final com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingLikes$names$1 INSTANCE;

    static EnhancedUserActionReplyHandler$processPendingLikes$names$1()
    {
        com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingLikes$names$1.INSTANCE = new com.yunke.live.interaction.EnhancedUserActionReplyHandler$processPendingLikes$names$1();
        return;
    }

    public EnhancedUserActionReplyHandler$processPendingLikes$names$1()
    {
        super(1);
        return;
    }

    public final CharSequence invoke(com.yunke.rpa.model.db.LikeEntity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "it");
        return p1.getNickname();
    }

    public bridge synthetic Object invoke(Object p1)
    {
        return this.invoke(((com.yunke.rpa.model.db.LikeEntity) p1));
    }
}
