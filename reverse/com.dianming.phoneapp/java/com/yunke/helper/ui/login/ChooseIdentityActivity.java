package com.yunke.helper.ui.login;
public final class ChooseIdentityActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding a;
    private String b;
    private final java.util.ArrayList c;
    private com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter d;
    private String e;
    private String f;
    private String g;
    private int h;
    private final String i;

    static ChooseIdentityActivity()
    {
        return;
    }

    public ChooseIdentityActivity()
    {
        this.c = new java.util.ArrayList();
        this.i = "ba81lv";
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.login.ChooseIdentityActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.login.ChooseIdentityActivity.X(p0, p1);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding K(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        return p0.a;
    }

    public static final synthetic void L(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        p0.U();
        return;
    }

    public static final synthetic com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter M(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        return p0.d;
    }

    public static final synthetic java.util.ArrayList N(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        return p0.c;
    }

    public static final synthetic int O(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        return p0.h;
    }

    public static final synthetic String P(com.yunke.helper.ui.login.ChooseIdentityActivity p0)
    {
        return p0.e;
    }

    public static final synthetic void Q(com.yunke.helper.ui.login.ChooseIdentityActivity p0, com.yunke.common.net.entity.CompanyConfigEntity p1)
    {
        p0.V(p1);
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.login.ChooseIdentityActivity p0, String p1)
    {
        p0.d0(p1);
        return;
    }

    private final kotlin.Unit U()
    {
        com.yunke.common.net.d.with().m0().enqueue(new com.yunke.helper.ui.login.ChooseIdentityActivity$getVipInfo$1());
        return kotlin.Unit.INSTANCE;
    }

    private final void V(com.yunke.common.net.entity.CompanyConfigEntity p12)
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

    private final void W()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_9 = v0_0.rvChoooseIdentity;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_9);
        v0_9.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_2 = v0_1.rvChoooseIdentity;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
        v0_2.setItemAnimator(new androidx.recyclerview.widget.DefaultItemAnimator());
        this.d = new com.yunke.helper.ui.login.adapter.LoginListEnterpriseAdapter(this);
        androidx.recyclerview.widget.RecyclerView v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232650);
        if (v3_4 != null) {
            v0_6.setDrawable(v3_4);
        }
        androidx.recyclerview.widget.RecyclerView v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v3_6 = v3_5.rvChoooseIdentity;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
        v3_6.addItemDecoration(v0_6);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 != null) {
            v1_0 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        androidx.recyclerview.widget.RecyclerView v0_8 = v1_0.rvChoooseIdentity;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_8);
        v0_8.setAdapter(this.d);
        return;
    }

    private static final void X(com.yunke.helper.ui.login.ChooseIdentityActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_2 = p3.d;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_2);
        String v4_6 = v4_2.getData().iterator();
        while (v4_6.hasNext()) {
            String v0_1 = ((com.yunke.common.net.entity.CompanyConfigEntity) v4_6.next());
            if (v0_1.ismTemp()) {
                if (p3.h != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "datum");
                    p3.c0(v0_1);
                    return;
                } else {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "datum");
                    void v3_1 = p3.V(v0_1);
                    String v4_4 = v3_1.g;
                    String v1_2 = v3_1.f;
                    String v0_2 = v0_1.getCompanyCode();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "datum.companyCode");
                    v3_1.b0(v4_4, v1_2, v0_2);
                    return;
                }
            }
        }
        com.luck.picture.lib.tools.ToastUtils.s(p3, "请至少选择一个企业");
        return;
    }

    private final boolean Y(String p2)
    {
        if ((p2 == 0) || ((p2.length() == 0) || (kotlin.jvm.internal.Intrinsics.areEqual(p2, "personal")))) {
            return 0;
        } else {
            return 1;
        }
    }

    private final boolean Z(String p6)
    {
        if (!android.text.TextUtils.isEmpty(p6)) {
            return kotlin.collections.CollectionsKt.contains(kotlin.collections.CollectionsKt.listOf(new String[] {"17788779900", "17788779901", "17788779902", "17788779903", "17788779904"})), p6);
        } else {
            return 0;
        }
    }

    private final void a0()
    {
        com.yunke.common.net.d.F().g().enqueue(new com.yunke.helper.ui.login.ChooseIdentityActivity$listCompanysByPhone$1(this));
        return;
    }

    private final void b0(String p5, String p6, String p7)
    {
        try {
            if (!android.text.TextUtils.isEmpty(p5)) {
                p5 = com.yunke.login.q.d(p5);
            }
        } catch (Exception) {
        }
        String v1_4 = new StringBuilder();
        v1_4.append("--finalPass--");
        v1_4.append(p5);
        com.yunke.util.LogUtils.a.c(v1_4.toString());
        com.yunke.common.net.d.C().n(com.yunke.login.l0.B().provideLoginType(), new com.yunke.common.net.request.AppLoginRequest(p5, this.b, p6, p7)).enqueue(new com.yunke.helper.ui.login.ChooseIdentityActivity$login$1(this));
        return;
    }

    private final void c0(com.yunke.common.net.entity.CompanyConfigEntity p4)
    {
        com.yunke.common.net.d.C().c(new com.yunke.common.net.request.SwitchUserBody().loginType(com.yunke.login.l0.B().provideLoginType()).companyCode(p4.getCompanyCode()).targetUseId(p4.getUserId())).enqueue(new com.yunke.helper.ui.login.ChooseIdentityActivity$switchUserSubject$1(this, p4));
        return;
    }

    private final void d0(String p1)
    {
        com.yunke.common.util.a.b(this, p1);
        return;
    }

    public final java.util.List S(java.util.List p10)
    {
        int v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "companies");
        Object v1_0 = 0;
        if ((p10 == null) || (!p10.isEmpty())) {
            int v2_6 = p10.iterator();
            while (v2_6.hasNext()) {
                String v3_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) v2_6.next());
                if ((v3_2.getDtsSource() == 1) && (this.Y(v3_2.getCompanyCode()))) {
                    v2_0 = 1;
                }
            }
            v2_0 = 0;
        }
        if ((p10 == null) || (!p10.isEmpty())) {
            java.util.ArrayList v4_2 = p10.iterator();
            while (v4_2.hasNext()) {
                Object v5_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) v4_2.next());
                if ((v5_2.getDtsSource() == 2) && (this.Y(v5_2.getCompanyCode()))) {
                    v1_0 = 1;
                    break;
                }
            }
        }
        java.util.ArrayList v4_4 = new java.util.ArrayList();
        java.util.ArrayList v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            Object v5_6 = v10_1.next();
            int v6_8 = ((com.yunke.common.net.entity.CompanyConfigEntity) v5_6);
            if ((v2_0 != 0) || (v1_0 != null)) {
                if (v2_0 == 0) {
                    if (v1_0 == null) {
                        if (v6_8.getCompany() != null) {
                            int v6_9 = v6_8.getCompany();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_9, "company.company");
                            if (v6_9.length() > 0) {
                            }
                        }
                    } else {
                        if ((v6_8.getDtsSource() == 1) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_8.getCompany(), "个人用户"))) {
                        }
                    }
                } else {
                    if ((v6_8.getDtsSource() == 2) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_8.getCompany(), "个人用户"))) {
                    }
                }
            } else {
                if ((v6_8.getDtsSource() == 2) && (kotlin.jvm.internal.Intrinsics.areEqual(v6_8.getCompany(), "个人用户"))) {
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

    public final String T()
    {
        return this.i;
    }

    protected void initView()
    {
        this.h = this.getIntent().getIntExtra("type", 0);
        this.b = this.getIntent().getStringExtra("phone");
        this.f = this.getIntent().getStringExtra("yCode");
        this.g = this.getIntent().getStringExtra("password");
        this.e = this.getIntent().getStringExtra("userId");
        String v0_40 = com.yunke.util.LogUtils.a;
        String v1_22 = this.b;
        String v3_1 = this.f;
        String v4_5 = this.g;
        StringBuilder v5_4 = new StringBuilder();
        v5_4.append("--phone--");
        v5_4.append(v1_22);
        v5_4.append("--yCode--");
        v5_4.append(v3_1);
        v5_4.append("--password");
        v5_4.append(v4_5);
        v0_40.c(v5_4.toString());
        String v9 = 0;
        if ((!android.text.TextUtils.isEmpty(this.b)) && (this.Z(this.b))) {
            com.yunke.util.j.a("", "测试账号直接登录");
            String v1_31 = this.a;
            if (v1_31 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_31 = 0;
            }
            v1_31.clAll.setVisibility(8);
            String v1_33 = this.getIntent();
            if (v1_33 != null) {
                String v1_34 = v1_33.getStringExtra("data");
                if (v1_34 != null) {
                    String v1_36 = ((java.util.List) new com.google.gson.Gson().fromJson(v1_34, new com.yunke.helper.ui.login.ChooseIdentityActivity$initView$1$1().getType()));
                    if (v1_36 != null) {
                        String v1_38 = this.S(v1_36);
                        boolean v10_8 = com.yunke.util.GsonUtils.a.d(v1_38);
                        String v11_5 = new StringBuilder();
                        v11_5.append("--entityList--");
                        v11_5.append(v10_8);
                        v0_40.c(v11_5.toString());
                        if (v1_38.size() != 1) {
                            String v0_2 = v1_38.iterator();
                            while (v0_2.hasNext()) {
                                String v1_1 = v0_2.next();
                                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.CompanyConfigEntity) v1_1).getCompanyCode(), this.i)) {
                                }
                                String v1_2 = ((com.yunke.common.net.entity.CompanyConfigEntity) v1_1);
                                if (v1_2 != null) {
                                    com.yunke.helper.u0.a = 1;
                                    this.V(v1_2);
                                    String v0_29 = this.g;
                                    if (v0_29 == null) {
                                        v0_29 = 0;
                                    }
                                    String v1_19 = this.f;
                                    if (v1_19 != null) {
                                        v9 = v1_19;
                                    }
                                    this.b0(v0_29, v9, "");
                                    com.yunke.common.utils.b0.s("KEY_TEST_PHONE", String.valueOf(this.b));
                                    return;
                                }
                            }
                            v1_1 = 0;
                        } else {
                            String v0_34 = ((com.yunke.common.net.entity.CompanyConfigEntity) v1_38.get(0));
                            com.yunke.helper.u0.a = 1;
                            this.V(v0_34);
                            String v0_35 = this.g;
                            if (v0_35 == null) {
                                v0_35 = 0;
                            }
                            String v1_20 = this.f;
                            if (v1_20 != null) {
                                v9 = v1_20;
                            }
                            this.b0(v0_35, v9, "");
                            com.yunke.common.utils.b0.s("KEY_TEST_PHONE", String.valueOf(this.b));
                            return;
                        }
                    }
                }
            }
        }
        com.yunke.helper.u0.a = 0;
        com.yunke.common.utils.b0.s("KEY_TEST_PHONE", "");
        String v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clAll.setVisibility(0);
        this.W();
        if (this.h != 1) {
            String v0_7 = this.findViewById(2131364893);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type com.yunke.view.TitlebarUI");
            ((com.yunke.view.TitlebarUI) v0_7).a(this, "选择企业");
            String v0_10 = this.a;
            if (v0_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_10 = 0;
            }
            v0_10.tvCurrentCompany.setText("当前所在主体企业");
            String v0_12 = this.getIntent();
            if (v0_12 != null) {
                String v0_13 = v0_12.getStringExtra("data");
                if (v0_13 != null) {
                    String v0_15 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_13, new com.yunke.helper.ui.login.ChooseIdentityActivity$initView$2$1().getType()));
                    if (v0_15 != null) {
                        String v0_16 = this.S(v0_15);
                        String v4_4 = com.yunke.util.GsonUtils.a.d(v0_16);
                        StringBuilder v5_2 = new StringBuilder();
                        v5_2.append("--entityList--");
                        v5_2.append(v4_4);
                        com.yunke.util.LogUtils.a.c(v5_2.toString());
                        if (v0_16.size() != 1) {
                            this.c.addAll(v0_16);
                            String v0_18 = this.d;
                            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_18);
                            v0_18.d(this.c);
                        } else {
                            this.V(((com.yunke.common.net.entity.CompanyConfigEntity) v0_16.get(0)));
                            String v0_21 = this.g;
                            if (v0_21 == null) {
                                v0_21 = 0;
                            }
                            String v1_13 = this.f;
                            if (v1_13 == null) {
                                v1_13 = 0;
                            }
                            this.b0(v0_21, v1_13, "");
                        }
                    }
                }
            }
        } else {
            String v0_22 = this.a;
            if (v0_22 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_22 = 0;
            }
            v0_22.tvCurrentCompany.setText("当前所在企业");
            String v0_25 = this.findViewById(2131364893);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_25, "null cannot be cast to non-null type com.yunke.view.TitlebarUI");
            ((com.yunke.view.TitlebarUI) v0_25).a(this, "切换企业");
            this.a0();
        }
        String v0_27 = this.a;
        if (v0_27 != null) {
            v9 = v0_27;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.blankj.utilcode.util.u.q(v9.tvConfirm, 3000, new com.yunke.helper.ui.login.a(this));
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityChooseIdentityBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…@ChooseIdentityActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
