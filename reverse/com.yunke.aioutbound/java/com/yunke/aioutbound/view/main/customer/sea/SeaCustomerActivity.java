package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaCustomerActivity extends com.yunke.module_base.view.activity.BaseListActivity {

    public SeaCustomerActivity()
    {
        return;
    }

    public static final synthetic void access$toBack(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, java.util.List p1)
    {
        p0.toBack(p1);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel access$viewModel(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel) p0.viewModel());
    }

    private static final kotlin.Unit getBaseAdapter$lambda$0(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p9, long p10)
    {
        kotlin.Unit v9_2 = ((com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel) p9.viewModel());
        if (v9_2 != null) {
            androidx.lifecycle.MutableLiveData v0 = v9_2.b;
            Boolean v1_1 = v9_2.c;
            Long v2_7 = v1_1.size();
            int v4_0 = 0;
            while (v4_0 < v2_7) {
                com.yunke.module_api.bean.SeaAuthBean v6_0 = v1_1.get(v4_0);
                v4_0++;
                long v7_2 = ((com.yunke.module_api.bean.SeaAuthBean) v6_0).getId();
                if ((v7_2 != 0) && (v7_2.longValue() == p10)) {
                }
                com.yunke.module_api.bean.SeaAuthBean v6_1 = ((com.yunke.module_api.bean.SeaAuthBean) v6_0);
                if (v6_1 != null) {
                    Long v2_0 = v9_2.d;
                    if ((v2_0 == null) || ((v2_0.longValue() != p10) || (!v6_1.isUnfold()))) {
                        Long v2_3 = v1_1.size();
                        int v4_1 = 0;
                        while (v4_1 < v2_3) {
                            com.yunke.module_api.bean.SeaAuthBean v5_1 = v1_1.get(v4_1);
                            v4_1++;
                            ((com.yunke.module_api.bean.SeaAuthBean) v5_1).setUnfold(0);
                        }
                        v6_1.setUnfold(1);
                        v6_1.setCustomerList(new java.util.ArrayList());
                        v9_2.d = Long.valueOf(p10);
                        v9_2.setPageNum(1);
                        v0.postValue(Boolean.TRUE);
                        v9_2.b(p10);
                    } else {
                        v6_1.setUnfold(0);
                        v9_2.d = 0;
                        v0.postValue(Boolean.FALSE);
                        v9_2.c();
                    }
                }
            }
            v6_0 = 0;
        }
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, long p1)
    {
        return com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity.getBaseAdapter$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.customer.sea.SeaCustomerActivity p0, Boolean p1)
    {
        p1.getClass();
        p0.setEnableLoadMore(p1.booleanValue());
        return kotlin.Unit.INSTANCE;
    }

    private final void toBack(java.util.List p3)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_costomer_list").postLiveData(p3);
        this.onBackPressed();
        return;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.main.customer.sea.SeaAuthAdapter(new f14(this, 0));
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySeaCustomerBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public com.scwang.smart.refresh.layout.SmartRefreshLayout getRefreshLayout()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySeaCustomerBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.refreshLayout;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            String v1_1 = this.getString(com.yunke.lib_common.R$string.high_seas_customers);
            v1_1.getClass();
            v0_2.setTitleText(v1_1);
        }
        com.yunke.module_base.view.activity.view.AppToolBarView v2 = this.getToolBarView();
        if (v2 != null) {
            String v3 = this.getString(com.yunke.lib_common.R$string.import_str);
            v3.getClass();
            com.yunke.module_base.view.activity.view.AppToolBarView.setMenuText$default(v2, v3, Integer.valueOf(com.yunke.lib_common.R$color.app_theme_color), 0, 4, 0);
        }
        this.setEnableLoadMore(0);
        com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel v0_5 = ((com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this);
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void setListener()
    {
        super.setListener();
        com.yunke.module_base.view.activity.view.AppToolBarView v0 = this.getToolBarView();
        if (v0 != null) {
            v0.setMenuListener(new g14(this));
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new k04(1, new f14(this, 1)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.sea.SeaCustomerViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new k04(1, new f14(this, 2)));
            }
        }
        return;
    }
}
