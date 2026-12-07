package com.yunke.helper.ui;
public final class ChattingCardSendFriendActivity$initType$1 extends com.yunke.net.a {
    final synthetic com.yunke.helper.ui.ChattingCardSendFriendActivity a;

    ChattingCardSendFriendActivity$initType$1(com.yunke.helper.ui.ChattingCardSendFriendActivity p1)
    {
        this.a = p1;
        return;
    }

    public void a(com.yunke.common.net.entity.DataStringEntity p3)
    {
        int v3_2;
        com.yunke.helper.ui.ChattingCardSendFriendActivity v0 = this.a;
        if (p3 == 0) {
            v3_2 = 0;
        } else {
            v3_2 = p3.getData();
        }
        int v3_3 = Integer.valueOf(v3_2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "valueOf(body?.data)");
        com.yunke.helper.ui.ChattingCardSendFriendActivity.Q(v0, v3_3.intValue());
        return;
    }

    public bridge synthetic void onSuccess(Object p1)
    {
        this.a(((com.yunke.common.net.entity.DataStringEntity) p1));
        return;
    }
}
