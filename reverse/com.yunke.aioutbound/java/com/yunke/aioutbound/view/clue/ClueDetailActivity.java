package com.yunke.aioutbound.view.clue;
public final class ClueDetailActivity extends com.yunke.module_base.view.activity.ViewModelActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public String companyId;
    private final com.yunke.aioutbound.view.clue.ClueDetailContactAdapter contactAdapter;

    public ClueDetailActivity()
    {
        this.companyId = "";
        this.contactAdapter = new com.yunke.aioutbound.view.clue.ClueDetailContactAdapter(this);
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.clue.ClueDetailActivity p0, com.yunke.module_api.bean.JingCompanyBean p1)
    {
        return com.yunke.aioutbound.view.clue.ClueDetailActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.clue.ClueDetailActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.clue.ClueDetailActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.clue.ClueDetailActivity p0, com.yunke.module_api.bean.JingCompanyBean p1)
    {
        p1.getClass();
        p0.showCompanyInfo(p1);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.clue.ClueDetailActivity p4, java.util.List p5)
    {
        android.widget.TextView v0_1 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) p4.viewBinding());
        if (v0_1 != null) {
            android.widget.TextView v0_2 = v0_1.tvContactTitle;
            if (v0_2 != null) {
                String v1_2 = p5.size();
                StringBuilder v2_0 = new StringBuilder("联系人信息 (");
                v2_0.append(v1_2);
                v2_0.append(")");
                v0_2.setText(v2_0.toString());
            }
        }
        kotlin.Unit v4_1 = p4.contactAdapter;
        p5.getClass();
        v4_1.setList(p5);
        return kotlin.Unit.INSTANCE;
    }

    private final void showCompanyInfo(com.yunke.module_api.bean.JingCompanyBean p3)
    {
        int v0_5 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_5 != 0) {
            int v0_13 = v0_5.tvCompanyName;
            if (v0_13 != 0) {
                v0_13.setText(p3.getName());
            }
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.tvLegalRepresentative;
            if (v0_3 != 0) {
                v0_3.setText(p3.getLegalPerson());
            }
        }
        int v0_6 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_6 != 0) {
            int v0_7 = v0_6.tvCreditCode;
            if (v0_7 != 0) {
                v0_7.setText(p3.getUncId());
            }
        }
        int v0_9 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_9 != 0) {
            int v0_10 = v0_9.tvRegisteredCapital;
            if (v0_10 != 0) {
                v0_10.setText(p3.getRegisteredCapital());
            }
        }
        int v0_12 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_12 != 0) {
            int v0_14 = v0_12.tvFoundingDate;
            if (v0_14 != 0) {
                v0_14.setText(p3.getCreationTime());
            }
        }
        int v0_16 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_16 != 0) {
            int v0_17 = v0_16.tvBusinessStatus;
            if (v0_17 != 0) {
                v0_17.setText(p3.getStatus());
            }
        }
        int v0_19 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_19 != 0) {
            int v0_20 = v0_19.tvIndustry;
            if (v0_20 != 0) {
                v0_20.setText(p3.getProfession());
            }
        }
        int v0_22 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_22 != 0) {
            int v0_23 = v0_22.tvCompanySize;
            if (v0_23 != 0) {
                v0_23.setText(p3.getStaffNumber());
            }
        }
        int v0_25 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_25 != 0) {
            int v0_26 = v0_25.tvRegisteredAddress;
            if (v0_26 != 0) {
                v0_26.setText(p3.getRegAddress());
            }
        }
        android.widget.TextView v2_2 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v2_2 != null) {
            android.widget.TextView v2_3 = v2_2.tvContactAddress;
            if (v2_3 != null) {
                String v3_1 = p3.getActualAddress();
                if (v3_1.length() == 0) {
                    v3_1 = "—";
                }
                v2_3.setText(v3_1);
            }
        }
        return;
    }

    public void initData()
    {
        int v0_0 = this.getToolBarView();
        if (v0_0 != 0) {
            v0_0.setTitleText("线索详情");
        }
        int v0_6 = this.getToolBarView();
        if (v0_6 != 0) {
            v0_6.setMenuLayoutVisibility(8);
        }
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityClueDetailBinding) this.viewBinding());
        if (v0_2 != 0) {
            int v0_3 = v0_2.rvContacts;
            if (v0_3 != 0) {
                v0_3.setAdapter(this.contactAdapter);
            }
        }
        com.yunke.aioutbound.view.clue.ClueDetailContactAdapter v1_2 = ((com.yunke.aioutbound.view.clue.ClueDetailViewModel) this.viewModel());
        if (v1_2 != null) {
            int v11_1 = this.companyId;
            v11_1.getClass();
            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new yg0(v11_1, 0), new j0(v1_2, 20), 0, 1, "加载中...", 0, 0, 100, 0);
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

    public void onItemClick(android.view.View p1, int p2, com.yunke.module_api.bean.JingClueBean p3)
    {
        p1.getClass();
        p3.getClass();
        return;
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.JingClueBean) p3));
        return;
    }

    public void setListener()
    {
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.clue.ClueDetailViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new z(9, new xg0(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.clue.ClueDetailViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new z(9, new xg0(this, 1)));
            }
        }
        return;
    }
}
