package com.yunke.helper.ui.login;
public final class SwitchEnterpriseActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding a;
    private com.yunke.helper.ui.login.adapter.SwitchEnterpriseAdapter b;
    private String c;
    private int d;
    private String e;
    private final com.chad.library.adapter.base.listener.OnItemClickListener f;

    static SwitchEnterpriseActivity()
    {
        return;
    }

    public SwitchEnterpriseActivity()
    {
        this.c = "";
        this.e = "";
        this.f = new com.yunke.helper.ui.login.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.login.SwitchEnterpriseActivity.X(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding K(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.login.adapter.SwitchEnterpriseAdapter L(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int M(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String N(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0)
    {
        return p0.c;
    }

    public static final synthetic void O(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0)
    {
        p0.T();
        return;
    }

    public static final synthetic void P(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0, com.yunke.common.net.entity.CompanyConfigEntity p1)
    {
        p0.U(p1);
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.login.SwitchEnterpriseActivity p0, com.yunke.common.net.entity.CompanyConfigEntity p1)
    {
        p0.Y(p1);
        return;
    }

    private final void T()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.login.SwitchEnterpriseActivity$getVipInfo$1());
        return;
    }

    private final void U(com.yunke.common.net.entity.CompanyConfigEntity p12)
    {
        String v0_4;
        com.yunke.common.net.d.r();
        int v1 = 1;
        if (p12.getDtsSource() != 2) {
            v0_4 = 0;
        } else {
            v0_4 = 1;
        }
        com.yunke.common.utils.b0.p("server_is_yk_slave", v0_4);
        String v0_0 = com.yunke.helper.j.c();
        if (p12.getDtsSource() != 2) {
            v1 = 0;
        }
        v0_0.l(0, v1);
        com.yunke.helper.j.c().e(p12.getWxzDomain(), p12.getYkPhoneDomain(), p12.getDomain(), this, p12.getWxzNewDomain(), p12.getUserCenterDomain(), p12.getQuarkusDomain());
        com.yunke.common.utils.b0.s("key_http_host", com.yunke.util.GsonUtils.a.d(p12));
        return;
    }

    private final boolean V(String p2)
    {
        if ((p2 == 0) || ((p2.length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p2, "personal")))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final void W()
    {
        com.yunke.common.net.d.F().g().enqueue(new com.yunke.helper.ui.login.SwitchEnterpriseActivity$listCompanysByPhone$1(this));
        return;
    }

    private static final void X(com.yunke.helper.ui.login.SwitchEnterpriseActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        com.lxj.xpopup.XPopup$Builder v5_1 = p4.b;
        com.yunke.helper.ui.login.SwitchEnterpriseActivity$onItemClickListener$1$1 v0_2 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v5_1 = 0;
        }
        com.lxj.xpopup.XPopup$Builder v5_3 = v5_1.getData().iterator();
        while (v5_3.hasNext()) {
            String v1_4 = ((com.yunke.common.net.entity.CompanyConfigEntity) v5_3.next());
            String v2_1 = v1_4.getCompany();
            String v3_0 = p4.b;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v3_0 = 0;
            }
            v1_4.setChecked(kotlin.jvm.internal.Intrinsics.areEqual(v2_1, ((com.yunke.common.net.entity.CompanyConfigEntity) v3_0.getData().get(p7)).getCompany()));
        }
        com.lxj.xpopup.XPopup$Builder v5_4 = p4.a;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        v5_4.checkbox.setChecked(0);
        com.lxj.xpopup.XPopup$Builder v5_7 = p4.b;
        if (v5_7 != null) {
            v0_2 = v5_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_2.notifyDataSetChanged();
        new com.lxj.xpopup.XPopup$Builder(p4).N(Boolean.FALSE).r(new com.yunke.helper.dialog.DeleteDialog(p4, "切换企业", "是否切换到当前企业", "确定").a0(new com.yunke.helper.ui.login.SwitchEnterpriseActivity$onItemClickListener$1$1(p4, p7))).P();
        return;
    }

    private final void Y(com.yunke.common.net.entity.CompanyConfigEntity p4)
    {
        com.yunke.common.net.d.C().c(new com.yunke.common.net.request.SwitchUserBody().loginType(com.yunke.login.l0.B().provideLoginType()).companyCode(p4.getCompanyCode()).targetUseId(p4.getUserId())).enqueue(new com.yunke.helper.ui.login.SwitchEnterpriseActivity$switchUserSubject$1(p4, this));
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.login.adapter.SwitchEnterpriseAdapter();
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        com.yunke.helper.ui.login.adapter.SwitchEnterpriseAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        String v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232652);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        String v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnItemClickListener(this.f);
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.rv;
        com.yunke.helper.ui.login.adapter.SwitchEnterpriseAdapter v1_0 = this.b;
        if (v1_0 != null) {
            v2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v2);
        return;
    }

    public final java.util.List R(java.util.List p10)
    {
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "companies");
        Object v1_0 = 0;
        if ((p10 == null) || (!p10.isEmpty())) {
            int v2_6 = p10.iterator();
            while (v2_6.hasNext()) {
                String v3_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) v2_6.next());
                if ((v3_2.getDtsSource() == 1) && (this.V(v3_2.getCompanyCode()))) {
                    v2_0 = 1;
                }
            }
            v2_0 = 0;
        }
        if ((p10 == null) || (!p10.isEmpty())) {
            java.util.ArrayList v4_2 = p10.iterator();
            while (v4_2.hasNext()) {
                Object v5_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) v4_2.next());
                if ((v5_2.getDtsSource() == 2) && (this.V(v5_2.getCompanyCode()))) {
                    v1_0 = 1;
                    break;
                }
            }
        }
        java.util.ArrayList v4_4 = new java.util.ArrayList();
        java.util.ArrayList v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            Object v5_6 = v10_1.next();
            int v6_6 = ((com.yunke.common.net.entity.CompanyConfigEntity) v5_6);
            if ((v2_0 != 0) || (v1_0 != null)) {
                if (v2_0 == 0) {
                    if (v1_0 == null) {
                        int v6_7 = v6_6.getCompany();
                        if ((v6_7 == 0) || (v6_7.length() == 0)) {
                        }
                    } else {
                        if ((v6_6.getDtsSource() == 1) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.getCompany(), "个人用户"))) {
                        }
                    }
                } else {
                    if ((v6_6.getDtsSource() == 2) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.getCompany(), "个人用户"))) {
                    }
                }
            } else {
                if ((v6_6.getDtsSource() == 2) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_6.getCompany(), "个人用户"))) {
                }
            }
            v4_4.add(v5_6);
        }
        java.util.ArrayList v10_3 = new java.util.ArrayList();
        java.util.Iterator v0_2 = v4_4.iterator();
        while (v0_2.hasNext()) {
            Object v1_2 = v0_2.next();
            int v2_3 = ((com.yunke.common.net.entity.CompanyConfigEntity) v1_2);
            if (v2_3.getCompany() != null) {
                int v2_4 = v2_3.getCompany();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "it.company");
                if (v2_4.length() > 0) {
                    v10_3.add(v1_2);
                }
            }
        }
        return v10_3;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener S()
    {
        return this.f;
    }

    protected void initView()
    {
        this.e = this.getIntent().getStringExtra("phone");
        this.c = this.getIntent().getStringExtra("userId");
        this.d = this.getIntent().getIntExtra("type", 0);
        android.widget.CheckBox v0_4 = this.a;
        int v1_2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        android.widget.CheckBox v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.titleBar.a(this, "");
        android.widget.CheckBox v0_8 = this.a;
        if (v0_8 != null) {
            v1_2 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_2.checkbox.setChecked(1);
        this.initRv();
        this.W();
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivitySwitchEnterpriseBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…witchEnterpriseActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
