package com.yunke.aioutbound.view.personnel;
public final class PersonnelActivity extends com.yunke.module_base.view.activity.BaseListActivity implements com.yunke.lib_common.listener.OnItemClickListener {
    public String id;
    public String name;
    public String pickOnly;

    public PersonnelActivity()
    {
        this.id = "";
        this.name = "";
        this.pickOnly = "";
        return;
    }

    public static final synthetic android.content.Context access$getContext(com.yunke.aioutbound.view.personnel.PersonnelActivity p0)
    {
        return p0.getContext();
    }

    public static final synthetic com.yunke.aioutbound.view.personnel.PersonnelViewModel access$viewModel(com.yunke.aioutbound.view.personnel.PersonnelActivity p0)
    {
        return ((com.yunke.aioutbound.view.personnel.PersonnelViewModel) p0.viewModel());
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.personnel.PersonnelActivity p0, java.util.List p1)
    {
        return com.yunke.aioutbound.view.personnel.PersonnelActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.personnel.PersonnelActivity p0, java.util.List p1)
    {
        if (p1 != null) {
            p0.getMAdapter().setList(p1);
        }
        return kotlin.Unit.INSTANCE;
    }

    public com.yunke.module_base.view.adapter.BaseAdapter getBaseAdapter()
    {
        return new com.yunke.aioutbound.view.personnel.PersonnelAdapter(this);
    }

    public androidx.recyclerview.widget.RecyclerView getRecyclerView()
    {
        int v0_2 = ((com.yunke.aioutbound.databinding.ActivityPersonnelBinding) this.viewBinding());
        if (v0_2 == 0) {
            return 0;
        } else {
            return v0_2.recyclerView;
        }
    }

    public void initData()
    {
        super.initData();
        android.widget.TextView v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            int v1_4 = this.getString(com.yunke.lib_common.R$string.select_executor);
            v1_4.getClass();
            v0_3.setTitleText(v1_4);
        }
        android.widget.TextView v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setMenuLayoutVisibility(8);
        }
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.view.personnel.PersonnelViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.b(this.getContext(), this.id);
        }
        android.widget.TextView v0_5 = ((com.yunke.aioutbound.databinding.ActivityPersonnelBinding) this.viewBinding());
        if (v0_5 != null) {
            android.widget.TextView v0_6 = v0_5.tvPersonnelDept;
            if (v0_6 != null) {
                String v3_1 = this.name;
                if (v3_1.length() == 0) {
                    v3_1 = com.yunke.lib_http.account.AccountManage.INSTANCE.getCompany();
                }
                v0_6.setText(v3_1);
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

    public void onItemClick(android.view.View p3, int p4, com.yunke.module_api.bean.PersonnelBean p5)
    {
        p3.getClass();
        p5.getClass();
        if (p3.getId() != jo3.cbSelect) {
            if (p5.isDept()) {
                android.content.Context v3_1 = this.getContext();
                android.os.Bundle v4_1 = new android.os.Bundle();
                v4_1.putString("id", p5.getId());
                if (this.pickOnly.length() > 0) {
                    v4_1.putString("type", this.pickOnly);
                }
                if (this.name.length() <= 0) {
                    v4_1.putString("name", p5.getName());
                } else {
                    String v2_2 = this.name;
                    String v5_1 = p5.getName();
                    StringBuilder v0_7 = new StringBuilder();
                    v0_7.append(v2_2);
                    v0_7.append("/");
                    v0_7.append(v5_1);
                    v4_1.putString("name", v0_7.toString());
                }
                ee.z(v3_1, "/App/PersonnelActivity", v4_1, v3_1);
            }
            return;
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.pickOnly, "pick")) {
                ee.z(this.getContext(), "/App/MainActivity", 0, this.getContext());
            }
            com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_select_personnel").postLiveData(p5);
            this.onBackPressed();
            return;
        }
    }

    public bridge synthetic void onItemClick(android.view.View p1, int p2, Object p3)
    {
        this.onItemClick(p1, p2, ((com.yunke.module_api.bean.PersonnelBean) p3));
        return;
    }

    public void setListener()
    {
        super.setListener();
        android.widget.EditText v0_1 = ((com.yunke.aioutbound.databinding.ActivityPersonnelBinding) this.viewBinding());
        if (v0_1 != null) {
            android.widget.EditText v0_2 = v0_1.searchView;
            if (v0_2 != null) {
                android.widget.EditText v0_3 = v0_2.etSearch;
                if (v0_3 != null) {
                    v0_3.addTextChangedListener(new a9(this, 14));
                }
            }
        }
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.personnel.PersonnelViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(15, new eb3(this, 0)));
            }
        }
        return;
    }
}
