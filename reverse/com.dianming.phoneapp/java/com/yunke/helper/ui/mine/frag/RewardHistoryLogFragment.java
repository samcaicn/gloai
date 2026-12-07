package com.yunke.helper.ui.mine.frag;
public final class RewardHistoryLogFragment extends com.yunke.view.YunkeBaseFragment {
    public static final int f = 8;
    private com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding e;

    static RewardHistoryLogFragment()
    {
        return;
    }

    public RewardHistoryLogFragment()
    {
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p0)
    {
        com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment.v(p0);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment.w(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding r(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String s(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p0, double p1)
    {
        return p0.u(p1);
    }

    private final void t()
    {
        com.yunke.util.j.d("---getAmountOfMoney---");
        com.yunke.common.net.d.witchNewWxz().Z1().enqueue(new com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment$getAmountOfMoney$1(this));
        return;
    }

    private final String u(double p3)
    {
        return new java.text.DecimalFormat("0.00").format(p3);
    }

    private static final void v(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.x();
        return;
    }

    private static final void w(com.yunke.helper.ui.mine.frag.RewardHistoryLogFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""))) {
            if (!com.yunke.helper.vip.c.h(p2.requireContext())) {
                com.yunke.common.util.a.b(p2.requireContext(), "appid为空，请重启应用");
            }
            return;
        } else {
            String v3_6 = new android.content.Intent(p2.requireActivity(), com.yunke.helper.ui.mine.WithdrawalActivity);
            v3_6.putExtra("type", 1);
            p2.startActivity(v3_6);
            return;
        }
    }

    private final void x()
    {
        String v0_2;
        String v0_0 = this.e;
        android.widget.TextView v1 = 0;
        if (v0_0 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_0.srlMoney;
        }
        if (v0_2 != null) {
            v0_2.setRefreshing(0);
        }
        String v0_3 = this.e;
        if (v0_3 != null) {
            v1 = v0_3.tvDescribe;
        }
        if (v1 != null) {
            v1.setText("邀请好友的奖励满30元可提现");
        }
        this.t();
        return;
    }

    public void n()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        android.widget.TextView v0_3 = this.e;
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.srlMoney;
            if (v0_4 != null) {
                v0_4.setOnRefreshListener(new com.yunke.helper.ui.mine.frag.d(this));
            }
        }
        this.x();
        android.widget.TextView v0_1 = this.e;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTaskStart;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new com.yunke.helper.ui.mine.frag.e(this));
            }
        }
        return;
    }

    public android.view.View o()
    {
        com.yunke.view.PTRefresh v0_2 = com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        this.e = v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        com.yunke.view.PTRefresh v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding!!.root");
        return v0_3;
    }

    public void onDestroy()
    {
        super.onDestroy();
        org.greenrobot.eventbus.EventBus.getDefault().unregister(this);
        return;
    }

    public final void onMoneyChange(com.yunke.common.event.WithdrawalRefreshEvent p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "event");
        com.yunke.util.GsonUtils.a.d(p2);
        if (p2.getType() == 0) {
            this.x();
        }
        return;
    }
}
