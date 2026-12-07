package com.yunke.helper.ui.mine.invite;
final class MakeMoneyInviteActivity$initLiveData$2 extends kotlin.jvm.internal.Lambda implements kotlin.jvm.functions.Function1 {
    final synthetic com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity a;

    MakeMoneyInviteActivity$initLiveData$2(com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity p1)
    {
        this.a = p1;
        super(1);
        return;
    }

    public bridge synthetic Object invoke(Object p1)
    {
        this.invoke(((java.util.List) p1));
        return kotlin.Unit.INSTANCE;
    }

    public final void invoke(java.util.List p7)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1 = 0;
        if (p7 != null) {
            if (p7.isEmpty()) {
                p7 = 0;
            }
            if (p7 != null) {
                int v2_3 = this.a;
                v2_3.O(((com.yunke.common.net.entity.InviteRankEntity) p7.get(0)));
                int v3_5 = ((com.yunke.common.net.entity.InviteRankEntity) kotlin.collections.CollectionsKt.getOrNull(p7, 1));
                if (v3_5 != 0) {
                    v2_3.P(v3_5);
                }
                int v3_8 = ((com.yunke.common.net.entity.InviteRankEntity) kotlin.collections.CollectionsKt.getOrNull(p7, 2));
                if (v3_8 != 0) {
                    v2_3.Q(v3_8);
                }
                int v2_1 = kotlin.ranges.RangesKt.coerceAtMost(p7.size(), 10);
                int v3_10 = 3;
                while (v3_10 < v2_1) {
                    int v5 = (v3_10 + 1);
                    ((com.yunke.common.net.entity.InviteRankEntity) p7.get(v3_10)).setNumber(v5);
                    v0_1.add(p7.get(v3_10));
                    v3_10 = v5;
                }
            }
        }
        String v7_2 = com.yunke.helper.ui.mine.invite.MakeMoneyInviteActivity.L(this.a);
        if (v7_2 != null) {
            v1 = v7_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mRankAdapter");
        }
        v1.setNewInstance(v0_1);
        return;
    }
}
