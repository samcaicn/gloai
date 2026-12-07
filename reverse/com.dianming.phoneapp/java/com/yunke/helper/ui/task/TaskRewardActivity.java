package com.yunke.helper.ui.task;
public final class TaskRewardActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int e = 8;
    private int a;
    private int b;
    private com.yunke.helper.ui.task.adapter.TaskRewardAdapter c;
    private com.yunke.helper.ui.databinding.ActivityTaskRewardBinding d;

    static TaskRewardActivity()
    {
        return;
    }

    public TaskRewardActivity()
    {
        this.a = 1;
        this.b = 10;
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskRewardBinding J(com.yunke.helper.ui.task.TaskRewardActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.task.adapter.TaskRewardAdapter K(com.yunke.helper.ui.task.TaskRewardActivity p0)
    {
        return p0.c;
    }

    private final void N()
    {
        com.yunke.common.net.d.witchNewWxz().E0(new com.yunke.common.net.request.PagingBody().pageNum(this.a).pageSize(this.b)).enqueue(new com.yunke.helper.ui.task.TaskRewardActivity$getRewardList$1(this));
        return;
    }

    private final void O()
    {
        androidx.recyclerview.widget.DividerItemDecoration v0_3;
        androidx.recyclerview.widget.DividerItemDecoration v0_1 = new com.yunke.helper.ui.task.adapter.TaskRewardAdapter();
        v0_1.setAnimationEnable(1);
        v0_1.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        v0_1.getLoadMoreModule().setEnableLoadMoreIfNotFullPage(1);
        this.c = v0_1;
        androidx.recyclerview.widget.DividerItemDecoration v0_2 = this.d;
        String v2_0 = 0;
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.rvTaskReward;
        }
        if (v0_3 != null) {
            v0_3.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        }
        androidx.recyclerview.widget.DividerItemDecoration v0_5;
        androidx.recyclerview.widget.DividerItemDecoration v0_4 = this.d;
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.rvTaskReward;
        }
        if (v0_5 != null) {
            String v3_2 = this.c;
            if (v3_2 != null) {
                v2_0 = v3_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v0_5.setAdapter(v2_0);
        }
        androidx.recyclerview.widget.DividerItemDecoration v0_7 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v1_2 = androidx.core.content.ContextCompat.getDrawable(this, 2131232645);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_7.setDrawable(v1_2);
        androidx.recyclerview.widget.RecyclerView v1_3 = this.d;
        if (v1_3 != null) {
            androidx.recyclerview.widget.RecyclerView v1_4 = v1_3.rvTaskReward;
            if (v1_4 != null) {
                v1_4.addItemDecoration(v0_7);
            }
        }
        return;
    }

    public final int L()
    {
        return this.a;
    }

    public final int M()
    {
        return this.b;
    }

    public final void P(int p1)
    {
        this.a = p1;
        return;
    }

    public final void Q(int p1)
    {
        this.b = p1;
        return;
    }

    protected void initView()
    {
        com.yunke.view.TitlebarUI v0_0 = this.d;
        if (v0_0 != null) {
            com.yunke.view.TitlebarUI v0_1 = v0_0.titlebar;
            if (v0_1 != null) {
                v0_1.a(this, "收益明细");
            }
        }
        this.O();
        return;
    }

    protected void refresh()
    {
        int v1_1;
        this.a = 1;
        int v1_0 = this.d;
        if (v1_0 == 0) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.srlTaskReward;
        }
        if (v1_1 != 0) {
            v1_1.setRefreshing(1);
        }
        this.N();
        return;
    }

    protected int setContentId()
    {
        int v0_3;
        int v0_2 = com.yunke.helper.ui.databinding.ActivityTaskRewardBinding.inflate(android.view.LayoutInflater.from(this));
        this.d = v0_2;
        if (v0_2 == 0) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getRoot();
        }
        this.setRootView(v0_3);
        return 0;
    }
}
