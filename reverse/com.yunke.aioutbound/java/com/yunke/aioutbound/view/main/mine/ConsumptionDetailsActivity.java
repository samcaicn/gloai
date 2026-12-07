package com.yunke.aioutbound.view.main.mine;
public final class ConsumptionDetailsActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    private final java.util.ArrayList ppList;

    public ConsumptionDetailsActivity()
    {
        this.ppList = new java.util.ArrayList();
        return;
    }

    public static final synthetic java.util.ArrayList access$getPpList$p(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0)
    {
        return p0.ppList;
    }

    public static final synthetic com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding access$viewBinding(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0)
    {
        return ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) p0.viewBinding());
    }

    public static final synthetic com.yunke.aioutbound.view.main.mine.ConsumptionDetailsViewModel access$viewModel(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.mine.ConsumptionDetailsViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0)
    {
        return com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void select()
    {
        vl0 v1_1;
        vl0 v1_3 = this.getContext();
        v1_3.getClass();
        com.yunke.aioutbound.view.window.ConsumptionPpAdapter v2_0 = 0;
        yl0 v0_1 = new yl0(v1_3, 0, 0);
        vl0 v1_0 = com.yunke.aioutbound.databinding.WindowConsumptionPopupBinding.inflate(android.view.LayoutInflater.from(v1_3));
        v0_1.a = v1_0;
        if (v1_0 == null) {
            v1_1 = 0;
        } else {
            v1_1 = v1_0.getRoot();
        }
        v0_1.setContentView(v1_1);
        v0_1.setWidth(-2);
        v0_1.setHeight(-2);
        v0_1.setOutsideTouchable(1);
        vl0 v1_6 = new com.yunke.aioutbound.view.window.ConsumptionPpAdapter();
        v0_1.b = v1_6;
        androidx.recyclerview.widget.RecyclerView v4_0 = v0_1.a;
        if (v4_0 != null) {
            androidx.recyclerview.widget.RecyclerView v4_1 = v4_0.recyclerView;
            if (v4_1 != null) {
                v4_1.setAdapter(v1_6);
            }
        }
        vl0 v1_9;
        vl0 v1_8 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) this.viewBinding());
        if (v1_8 == null) {
            v1_9 = 0;
        } else {
            v1_9 = v1_8.tvSelect;
        }
        v1_9.getClass();
        androidx.recyclerview.widget.RecyclerView v4_2 = v0_1.a;
        if (v4_2 != null) {
            androidx.recyclerview.widget.RecyclerView v4_3 = v4_2.recyclerView;
            if (v4_3 != null) {
                v2_0 = v4_3.getLayoutParams();
            }
        }
        v2_0.getClass();
        com.yunke.aioutbound.view.window.ConsumptionPpAdapter v2_1 = ((android.view.ViewGroup$MarginLayoutParams) v2_0);
        v2_1.setMargins(0, 0, 0, 0);
        androidx.recyclerview.widget.RecyclerView v4_4 = v0_1.a;
        if (v4_4 != null) {
            androidx.recyclerview.widget.RecyclerView v4_5 = v4_4.recyclerView;
            if (v4_5 != null) {
                v4_5.setLayoutParams(v2_1);
            }
        }
        v0_1.showAsDropDown(v1_9, 0, 0, 80);
        vl0 v1_10 = this.ppList;
        v1_10.getClass();
        com.yunke.aioutbound.view.window.ConsumptionPpAdapter v2_3 = v0_1.b;
        if (v2_3 != null) {
            v2_3.setList(v1_10);
        }
        vl0 v1_12 = new vl0(this, v0_1);
        com.yunke.aioutbound.view.window.ConsumptionPpAdapter v5_1 = v0_1.b;
        if (v5_1 != null) {
            v5_1.setOnItemAnimListener(v1_12);
        }
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p0)
    {
        p0.select();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.ConsumptionDetailsActivity p2, java.util.List p3)
    {
        com.yunke.module_base.view.adapter.BaseAdapter v0_4 = ((com.yunke.aioutbound.view.main.mine.ConsumptionDetailsViewModel) p2.viewModel());
        if ((v0_4 == null) || (v0_4.isRefresh() != 1)) {
            android.widget.TextView v2_8 = p2.getMAdapter();
            p3.getClass();
            v2_8.addData(p3);
        } else {
            p3.getClass();
            if (((java.util.Collection) p3).isEmpty()) {
                p2.getMAdapter().getList().clear();
                android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) p2.viewBinding());
                if (v2_2 != null) {
                    android.widget.TextView v2_3 = v2_2.tvNull;
                    if (v2_3 != null) {
                        v2_3.setVisibility(0);
                    }
                }
            } else {
                p2.getMAdapter().setList(p3);
                android.widget.TextView v2_5 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) p2.viewBinding());
                if (v2_5 != null) {
                    android.widget.TextView v2_6 = v2_5.tvNull;
                    if (v2_6 != null) {
                        v2_6.setVisibility(8);
                    }
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.main.mine.ConsumptionDetailsAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        java.util.ArrayList v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            v0_2.setMenuLayoutVisibility(8);
        }
        java.util.ArrayList v0_9 = this.getToolBarView();
        if (v0_9 != null) {
            mk4 v1_0 = this.getString(com.yunke.lib_common.R$string.consumption_details);
            v1_0.getClass();
            v0_9.setTitleText(v1_0);
        }
        java.util.ArrayList v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1084227584);
        mk4 v1_1 = this.getRecyclerView();
        if (v1_1 != null) {
            ee.x(v0_1, 0, v0_1, 0, v1_1);
        }
        this.getMAdapter().setOnItemAnimListener(this);
        java.util.ArrayList v0_5 = ((com.yunke.aioutbound.view.main.mine.ConsumptionDetailsViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this);
        }
        java.util.ArrayList v0_6 = this.ppList;
        int v2_2 = this.getString(com.yunke.lib_common.R$string.all_details);
        v2_2.getClass();
        mk4 v1_3 = new mk4(v2_2);
        v1_3.c(1);
        v0_6.add(v1_3);
        java.util.ArrayList v0_7 = this.ppList;
        int v2_5 = this.getString(com.yunke.lib_common.R$string.call_consumption);
        v2_5.getClass();
        v0_7.add(new mk4(v2_5));
        java.util.ArrayList v0_8 = this.ppList;
        String v3_1 = this.getString(com.yunke.lib_common.R$string.call_recharge);
        v3_1.getClass();
        v0_8.add(new mk4(v3_1));
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onItemClick(android.view.View p2, int p3, com.yunke.module_api.bean.ConsumptionBean p4)
    {
        p2.getClass();
        p4.getClass();
        if (p4.getMinutesType() != com.yunke.aioutbound.bean.MinutesTypeEnum.CONSUMPTION.getType()) {
            android.content.Context v1_1 = this.getContext();
            android.os.Bundle v2_2 = new android.os.Bundle();
            v2_2.putSerializable("id", p4.getCallId());
            ee.z(v1_1, "/App/RechargeDetailActivity", v2_2, v1_1);
            return;
        } else {
            android.content.Context v1_2 = this.getContext();
            android.os.Bundle v2_4 = new android.os.Bundle();
            v2_4.putSerializable("id", p4.getCallId());
            ee.z(v1_2, "/App/CallConsumptionDetailActivity", v2_4, v1_2);
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.ConsumptionBean) p3));
        return;
    }

    public void setListener()
    {
        int v1_2;
        super.setListener();
        int v1_1 = ((com.yunke.aioutbound.databinding.ActivityConsumptionDetailsBinding) this.viewBinding());
        if (v1_1 == 0) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvSelect;
        }
        com.yunke.lib_common.listener.ViewClick.INSTANCE.setOnClickListener(v1_2, new f(this, 19));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.ConsumptionDetailsViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(4, new j0(this, 25)));
            }
        }
        return;
    }
}
