package com.yunke.helper.ui.mine.frag;
public final class TaskMoneyLogFragment extends com.yunke.view.YunkeBaseFragment {
    public static final int j = 8;
    private int e;
    private int f;
    private com.yunke.helper.ui.mine.adapter.TaskMoneyLogAdapter g;
    private com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding h;
    private com.chad.library.adapter.base.listener.OnLoadMoreListener i;

    static TaskMoneyLogFragment()
    {
        return;
    }

    public TaskMoneyLogFragment()
    {
        this.e = 1;
        this.f = 10;
        this.i = new com.yunke.helper.ui.mine.frag.f(this);
        return;
    }

    private static final void A(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.E();
        return;
    }

    private static final void B(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (android.text.TextUtils.isEmpty(com.yunke.common.utils.b0.h("key_wechat_auth_user_info", ""))) {
            if (!com.yunke.helper.vip.c.h(p2.requireContext())) {
                com.yunke.common.util.a.b(p2.requireContext(), "appid为空，请重启应用");
            }
            return;
        } else {
            p2.startActivity(new android.content.Intent(p2.requireActivity(), com.yunke.helper.ui.mine.WithdrawalActivity));
            return;
        }
    }

    private final void C()
    {
        androidx.recyclerview.widget.DividerItemDecoration v0_3;
        androidx.recyclerview.widget.DividerItemDecoration v0_1 = new com.yunke.helper.ui.mine.adapter.TaskMoneyLogAdapter();
        v0_1.getLoadMoreModule().setOnLoadMoreListener(this.i);
        v0_1.setAnimationEnable(1);
        v0_1.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        v0_1.getLoadMoreModule().setAutoLoadMore(1);
        v0_1.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(0);
        this.g = v0_1;
        androidx.recyclerview.widget.DividerItemDecoration v0_2 = this.h;
        String v2_2 = 0;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.rvTaskMoney;
        }
        if (v0_3 != null) {
            v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        }
        androidx.recyclerview.widget.DividerItemDecoration v0_5;
        androidx.recyclerview.widget.DividerItemDecoration v0_4 = this.h;
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.rvTaskMoney;
        }
        if (v0_5 != null) {
            String v3_3 = this.g;
            if (v3_3 != null) {
                v2_2 = v3_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_5.setAdapter(v2_2);
        }
        androidx.recyclerview.widget.DividerItemDecoration v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        androidx.recyclerview.widget.RecyclerView v1_2 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), 2131232649);
        if (v1_2 != null) {
            v0_7.setDrawable(v1_2);
        }
        androidx.recyclerview.widget.RecyclerView v1_3 = this.h;
        if (v1_3 != null) {
            androidx.recyclerview.widget.RecyclerView v1_4 = v1_3.rvTaskMoney;
            if (v1_4 != null) {
                v1_4.addItemDecoration(v0_7);
            }
        }
        return;
    }

    private static final void D(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.y();
        return;
    }

    private final void E()
    {
        int v1_1;
        this.e = 1;
        int v1_0 = this.h;
        android.widget.TextView v2 = 0;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.srlMoney;
        }
        if (v1_1 != 0) {
            v1_1.setRefreshing(1);
        }
        String v0_2 = this.h;
        if (v0_2 != null) {
            v2 = v0_2.tvDescribe;
        }
        if (v2 != null) {
            v2.setText("完成任务的奖励满0.3元可提现");
        }
        this.F();
        this.y();
        return;
    }

    private final void F()
    {
        com.yunke.common.net.d.witchNewWxz().H1().enqueue(new com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment$taskTotalReward$1(this));
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.A(p0);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.D(p0);
        return;
    }

    public static synthetic void r(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment.B(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding s(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.helper.ui.mine.adapter.TaskMoneyLogAdapter t(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        return p0.g;
    }

    public static final synthetic String u(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0, double p1)
    {
        return p0.z(p1);
    }

    public static final synthetic int v(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        return p0.e;
    }

    public static final synthetic int w(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0)
    {
        return p0.f;
    }

    public static final synthetic void x(com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment p0, int p1)
    {
        p0.e = p1;
        return;
    }

    private final void y()
    {
        com.yunke.common.net.d.witchNewWxz().Q2(new com.yunke.common.net.request.PagingBody().pageNum(this.e).pageSize(this.f)).enqueue(new com.yunke.helper.ui.mine.frag.TaskMoneyLogFragment$getDetailList$1(this));
        return;
    }

    private final String z(double p3)
    {
        return new java.text.DecimalFormat("0.00").format(p3);
    }

    public void n()
    {
        org.greenrobot.eventbus.EventBus.getDefault().register(this);
        this.C();
        android.widget.TextView v0_3 = this.h;
        if (v0_3 != null) {
            android.widget.TextView v0_4 = v0_3.srlMoney;
            if (v0_4 != null) {
                v0_4.setOnRefreshListener(new com.yunke.helper.ui.mine.frag.g(this));
            }
        }
        this.E();
        android.widget.TextView v0_1 = this.h;
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvTaskStart;
            if (v0_2 != null) {
                v0_2.setOnClickListener(new com.yunke.helper.ui.mine.frag.h(this));
            }
        }
        return;
    }

    public android.view.View o()
    {
        com.yunke.view.PTRefresh v0_2 = com.yunke.helper.ui.databinding.FragmentTaskMoneyLogSubBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        this.h = v0_2;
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
        if (p2.getType() == 1) {
            this.E();
        }
        return;
    }
}
