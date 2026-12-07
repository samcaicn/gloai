package com.yunke.helper.ui.mine;
public final class MoneyLogActivity$MoneyAdapter extends androidx.fragment.app.FragmentPagerAdapter {
    public static final int c = 8;
    private java.util.ArrayList a;
    private java.util.ArrayList b;

    static MoneyLogActivity$MoneyAdapter()
    {
        return;
    }

    public MoneyLogActivity$MoneyAdapter(androidx.fragment.app.FragmentManager p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "fm");
        super(p6);
        super.a = new java.util.ArrayList();
        super.b = new java.util.ArrayList();
        java.util.ArrayList v6_1 = com.yunke.common.utils.b0.h("key_make_money_setting", 0);
        int v1 = 0;
        com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment v0_3 = com.yunke.common.utils.b0.e("key_red_envelope", 0);
        if ((com.yunke.helper.j.c().h()) && (v0_3 == 1)) {
            super.b.add("红包余额");
            super.a.add(new com.yunke.helper.ui.mine.frag.RedPacketMoneyLogFragment());
        }
        if (!com.yunke.login.l0.A().x()) {
            super.b.add("邀请奖励");
            super.a.add(new com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment());
            return;
        } else {
            super.b.add("任务奖励");
            if ((!android.text.TextUtils.isEmpty(v6_1)) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_1, "1"))) {
                v1 = 1;
            }
            super.a.add(new com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment());
            if (v1 != 0) {
                super.b.add("邀请奖励");
                super.a.add(new com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment());
            }
            return;
        }
    }

    public final void a()
    {
        return;
    }

    public int getCount()
    {
        return this.a.size();
    }

    public androidx.fragment.app.Fragment getItem(int p2)
    {
        androidx.fragment.app.Fragment v2_1 = this.a.get(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "list[position]");
        return ((androidx.fragment.app.Fragment) v2_1);
    }

    public CharSequence getPageTitle(int p2)
    {
        CharSequence v2_1 = this.b.get(p2);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_1, "titleList[position]");
        return ((CharSequence) v2_1);
    }
}
