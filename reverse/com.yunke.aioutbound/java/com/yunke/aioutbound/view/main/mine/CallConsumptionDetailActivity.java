package com.yunke.aioutbound.view.main.mine;
public final class CallConsumptionDetailActivity extends com.yunke.module_base.view.activity.BaseListActivity {
    public String id;

    public CallConsumptionDetailActivity()
    {
        return;
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity p0, String p1)
    {
        kotlin.Unit v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallConsumptionDetailBinding) p0.viewBinding());
        if (v0_2 != null) {
            kotlin.Unit v0_3 = v0_2.tvAmount;
            if (v0_3 != null) {
                v0_3.setText(p1);
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.mine.CallConsumptionDetailActivity p0, java.util.List p1)
    {
        kotlin.Unit v0_1 = p0.getMAdapter();
        p1.getClass();
        v0_1.setList(p1);
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        this = new com.yunke.aioutbound.view.main.mine.CallConsumptionDetailAdapter;
        this();
        return this;
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityCallConsumptionDetailBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        android.content.Context v0_2 = this.getToolBarView();
        if (v0_2 != null) {
            com.yunke.aioutbound.view.main.mine.CallConsumptionDetailViewModel v1_4 = this.getString(com.yunke.lib_common.R$string.call_consumption_details);
            v1_4.getClass();
            v0_2.setTitleText(v1_4);
        }
        android.content.Context v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        com.yunke.aioutbound.view.main.mine.CallConsumptionDetailViewModel v1_2 = ((com.yunke.aioutbound.view.main.mine.CallConsumptionDetailViewModel) this.viewModel());
        if (v1_2 != null) {
            android.content.Context v0_3 = this.getContext();
            int v11_1 = this.id;
            v0_3.getClass();
            v1_2.setContext(v0_3);
            if ((v11_1 == 0) || (v11_1.length() > 0)) {
                com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new g30(v11_1, 0), new u(5, v1_2, v0_3), new zq(23), 1, 0, 0, 1, 48, 0);
            }
        }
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

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.main.mine.CallConsumptionDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.b;
            if (v0_5 != null) {
                v0_5.observe(this, new z(5, new e30(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.mine.CallConsumptionDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new z(5, new e30(this, 1)));
            }
        }
        return;
    }
}
