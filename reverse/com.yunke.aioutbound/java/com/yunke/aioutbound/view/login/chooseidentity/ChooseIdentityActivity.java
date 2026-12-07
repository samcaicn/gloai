package com.yunke.aioutbound.view.login.chooseidentity;
public final class ChooseIdentityActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public static final rf0 Companion = None;
    private static final String TAG = "ChooseIdentityActivity";
    private sf0 adapter;
    private java.util.List userList;

    static ChooseIdentityActivity()
    {
        com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity.Companion = new rf0();
        return;
    }

    public ChooseIdentityActivity()
    {
        this.userList = kotlin.collections.CollectionsKt.emptyList();
        return;
    }

    private final void initRecyclerView()
    {
        this.adapter = new sf0(this.userList, new j0(this, 19));
        androidx.recyclerview.widget.RecyclerView v0_4 = ((com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.recyclerview.widget.RecyclerView v0_1 = v0_4.rv;
            if (v0_1 != null) {
                v0_1.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
                int v1_3 = this.adapter;
                if (v1_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    v1_3 = 0;
                }
                v0_1.setAdapter(v1_3);
                ee.x(com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1092616192), 0, com.yunke.lib_common.util.DisplayUtil.dip2px(this, 1092616192), 0, v0_1);
            }
        }
        this.updateConfirmButtonState();
        return;
    }

    private static final kotlin.Unit initRecyclerView$lambda$0(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p0, com.yunke.module_api.bean.CompanyConfigBean p1)
    {
        p1.getClass();
        p0.updateConfirmButtonState();
        return kotlin.Unit.INSTANCE;
    }

    public static synthetic void l(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity.setListener$lambda$0(p0, p1);
        return;
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p0, com.yunke.module_api.bean.CompanyConfigBean p1)
    {
        return com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity.initRecyclerView$lambda$0(p0, p1);
    }

    public static synthetic void n(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity.setListener$lambda$1(p0, p1);
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p0, android.view.View p1)
    {
        p0.finish();
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.login.chooseidentity.ChooseIdentityActivity p7, android.view.View p8)
    {
        int v8_0 = p7.adapter;
        com.yunke.module_api.bean.CompanyConfigBean v0_0 = 0;
        if (v8_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("adapter");
            v8_0 = 0;
        }
        com.yunke.lib_common.util.ToastUtils v1_1 = v8_0.a;
        android.widget.Toast v2_3 = v8_0.c;
        if ((v2_3 >= null) && (v2_3 < v1_1.size())) {
            v0_0 = ((com.yunke.module_api.bean.CompanyConfigBean) v1_1.get(v8_0.c));
        }
        if (v0_0 == null) {
            android.widget.Toast.makeText(p7, p7.getString(com.yunke.lib_common.R$string.please_select_company), 0).show();
            return;
        } else {
            if (!v0_0.isDisAllowLogin()) {
                android.content.Intent v7_5 = new android.content.Intent();
                v7_5.putExtra("selected_config", v0_0);
                p7.setResult(-1, v7_5);
                p7.finish();
                return;
            } else {
                com.yunke.lib_common.util.ToastUtils.show$default(com.yunke.lib_common.util.ToastUtils.INSTANCE, p7, p7.getString(com.yunke.lib_common.R$string.switch_enterprise_bound_work_phone), 0, 4, 0);
                return;
            }
        }
    }

    private final void updateConfirmButtonState()
    {
        com.yunke.module_api.bean.CompanyConfigBean v0_0 = this.adapter;
        int v1 = 0;
        if (v0_0 == null) {
            androidx.appcompat.widget.AppCompatTextView v5_5 = ((com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding) this.viewBinding());
            if (v5_5 != null) {
                androidx.appcompat.widget.AppCompatTextView v5_6 = v5_5.tvConfirm;
                if (v5_6 != null) {
                    v5_6.setEnabled(0);
                }
            }
        } else {
            com.yunke.module_api.bean.CompanyConfigBean v0_1;
            java.util.List v2 = v0_0.a;
            int v3 = v0_0.c;
            if ((v3 < 0) || (v3 >= v2.size())) {
                v0_1 = 0;
            } else {
                v0_1 = ((com.yunke.module_api.bean.CompanyConfigBean) v2.get(v0_0.c));
            }
            if (v0_1 != null) {
                v1 = 1;
            }
            androidx.appcompat.widget.AppCompatTextView v5_2 = ((com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding) this.viewBinding());
            if (v5_2 != null) {
                androidx.appcompat.widget.AppCompatTextView v5_3 = v5_2.tvConfirm;
                if (v5_3 != null) {
                    v5_3.setEnabled(v1);
                    return;
                }
            }
        }
        return;
    }

    public final java.util.List filterCompanies(java.util.List p5)
    {
        p5.getClass();
        this = new java.util.ArrayList;
        this();
        java.util.Iterator v5_2 = ((Iterable) p5).iterator();
        while (v5_2.hasNext()) {
            Object v0_0 = v5_2.next();
            int v1_1 = ((com.yunke.module_api.bean.CompanyConfigBean) v0_0);
            boolean v2_0 = v1_1.getDtsSource();
            if ((v2_0) && (v2_0.intValue() == 2)) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getCompanyCode(), "personal")) {
                    int v1_2 = v1_1.getCompanyCode();
                    if ((v1_2 == 0) || (v1_2.length() == 0)) {
                    }
                }
            }
            this.add(v0_0);
        }
        return this;
    }

    public void initData()
    {
        android.widget.Toast v0_8;
        android.widget.Toast v0_7 = this.getIntent().getSerializableExtra("user_list");
        if (!(v0_7 instanceof java.util.ArrayList)) {
            v0_8 = 0;
        } else {
            v0_8 = ((java.util.ArrayList) v0_7);
        }
        android.widget.Toast v0_1;
        if (v0_8 == null) {
            v0_1 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            v0_1 = kotlin.collections.CollectionsKt.toList(v0_8);
            if (v0_1 == null) {
            }
        }
        this.userList = v0_1;
        android.widget.Toast v0_2 = this.filterCompanies(v0_1);
        this.userList = v0_2;
        if (!v0_2.isEmpty()) {
            this.initRecyclerView();
            return;
        } else {
            android.widget.Toast.makeText(this, this.getString(com.yunke.lib_common.R$string.user_list_empty), 0).show();
            this.finish();
            return;
        }
    }

    public void setListener()
    {
        androidx.appcompat.widget.AppCompatTextView v0_4 = ((com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding) this.viewBinding());
        if (v0_4 != null) {
            androidx.appcompat.widget.AppCompatTextView v0_5 = v0_4.ibBack;
            if (v0_5 != null) {
                v0_5.setOnClickListener(new qf0(this, 0));
            }
        }
        androidx.appcompat.widget.AppCompatTextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityChooseIdentityBinding) this.viewBinding());
        if (v0_2 != null) {
            androidx.appcompat.widget.AppCompatTextView v0_3 = v0_2.tvConfirm;
            if (v0_3 != null) {
                v0_3.setOnClickListener(new qf0(this, 1));
            }
        }
        return;
    }
}
