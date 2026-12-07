package com.yunke.aioutbound.view.main.customer.create;
public final class CustomerGroupActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public final com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter a;

    public CustomerGroupActivity()
    {
        this.a = new com.yunke.aioutbound.view.main.customer.create.CustomerGroupAdapter();
        return;
    }

    public final void initData()
    {
        com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            v0_0.setTitleText("客户分组");
        }
        com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel v0_6 = this.getToolBarView();
        if (v0_6 != null) {
            v0_6.setAddResource(0);
        }
        com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel v0_2 = ((com.yunke.aioutbound.databinding.ActivityCustomerGroupBinding) this.viewBinding());
        if (v0_2 != null) {
            com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel v0_3 = v0_2.recyclerView;
            if (v0_3 != null) {
                v0_3.setAdapter(this.a);
            }
        }
        com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel v0_5 = ((com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel) this.viewModel());
        if (v0_5 != null) {
            v0_5.loadData(this);
        }
        return;
    }

    public final boolean isDefaultTitle()
    {
        return 1;
    }

    public final void onBackPressed()
    {
        android.content.Intent v0_0 = this.a;
        int v1_5 = ((Iterable) v0_0.getMList()).iterator();
        do {
            String v2_0;
            String v3_1 = 0;
            if (!v1_5.hasNext()) {
                v2_0 = 0;
                break;
            } else {
                v2_0 = v1_5.next();
                String v4_1 = ((com.yunke.module_api.bean.CustomerGroupBean) v2_0);
            }
        } while((v4_1.getId() == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(v4_1.getId(), v0_0.a)));
        String v2_1 = ((com.yunke.module_api.bean.CustomerGroupBean) v2_0);
        if (v2_1 != null) {
            android.content.Intent v0_2 = new android.content.Intent();
            int v1_1 = v2_1.getId();
            if (v1_1 != 0) {
                v3_1 = String.valueOf(v1_1.longValue());
            }
            int v1_3 = "";
            if (v3_1 == null) {
                v3_1 = "";
            }
            android.content.Intent v0_3 = v0_2.putExtra("group_id", v3_1);
            String v2_2 = v2_1.getName();
            if (v2_2 != null) {
                v1_3 = v2_2;
            }
            this.setResult(-1, v0_3.putExtra("group_name", v1_3));
        }
        super.onBackPressed();
        return;
    }

    public final void setListener()
    {
        return;
    }

    public final void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.main.customer.create.CustomerGroupViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.a;
            if (v0_2 != null) {
                v0_2.observe(this, new e50(6, new bv0(this, 1)));
            }
        }
        return;
    }
}
