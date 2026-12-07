package com.yunke.aioutbound.view.main.customer.sea;
public final class SeaActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public boolean type;

    public SeaActivity()
    {
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.customer.sea.SeaActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.customer.sea.SeaActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.customer.sea.SeaActivity p3, java.util.List p4)
    {
        p4.getClass();
        if (((java.util.Collection) p4).isEmpty()) {
            androidx.recyclerview.widget.RecyclerView v4_1 = ((com.yunke.aioutbound.databinding.ActivitySeaBinding) p3.viewBinding());
            if (v4_1 != null) {
                androidx.recyclerview.widget.RecyclerView v4_2 = v4_1.recyclerView;
                if (v4_2 != null) {
                    v4_2.setVisibility(8);
                }
            }
            android.widget.TextView v3_2 = ((com.yunke.aioutbound.databinding.ActivitySeaBinding) p3.viewBinding());
            if (v3_2 != null) {
                android.widget.TextView v3_3 = v3_2.tvNull;
                if (v3_3 != null) {
                    v3_3.setVisibility(0);
                }
            }
        } else {
            p3.getMAdapter().setList(p4);
            androidx.recyclerview.widget.RecyclerView v4_4 = ((com.yunke.aioutbound.databinding.ActivitySeaBinding) p3.viewBinding());
            if (v4_4 != null) {
                androidx.recyclerview.widget.RecyclerView v4_5 = v4_4.recyclerView;
                if (v4_5 != null) {
                    v4_5.setVisibility(0);
                }
            }
            android.widget.TextView v3_5 = ((com.yunke.aioutbound.databinding.ActivitySeaBinding) p3.viewBinding());
            if (v3_5 != null) {
                android.widget.TextView v3_6 = v3_5.tvNull;
                if (v3_6 != null) {
                    v3_6.setVisibility(8);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.main.customer.sea.SeaAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivitySeaBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        com.yunke.module_base.view.adapter.BaseAdapter v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            android.content.Context v1_3 = this.getString(com.yunke.lib_common.R$string.sea_auth);
            v1_3.getClass();
            v0_3.setTitleText(v1_3);
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.module_base.view.adapter.BaseAdapter v0_2 = ((com.yunke.aioutbound.view.main.customer.sea.SeaViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this.getContext());
        }
        this.getMAdapter().setOnItemClickListener(this);
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void onItemClick(android.view.View p2, int p3, com.yunke.module_api.bean.SeaAuthBean p4)
    {
        p2.getClass();
        p4.getClass();
        if (!this.type) {
            String v3_1;
            android.content.Context v1_1 = this.getContext();
            android.os.Bundle v2_5 = new android.os.Bundle();
            v2_5.putString("title", p4.getSeaName());
            String v3_0 = p4.getId();
            if (v3_0 == null) {
                v3_1 = 0;
            } else {
                v3_1 = v3_0.longValue();
            }
            v2_5.putLong("seaId", v3_1);
            ee.z(v1_1, "/App/CustomerListActivity", v2_5, v1_1);
            return;
        } else {
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_clue_flow_sea").postLiveData(p4);
            this.onBackPressed();
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.SeaAuthBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.sea.SeaViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(16, new eb3(this, 7)));
            }
        }
        return;
    }
}
