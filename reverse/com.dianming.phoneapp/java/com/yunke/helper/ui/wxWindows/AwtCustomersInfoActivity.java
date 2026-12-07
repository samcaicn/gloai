package com.yunke.helper.ui.wxWindows;
public final class AwtCustomersInfoActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding a;
    private final kotlin.Lazy b;
    private String c;
    private boolean d;
    private com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter e;
    private com.yunke.common.net.request.WxCustomerBody f;
    private com.yunke.common.net.entity.AwtPhoneListEntity g;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener h;

    static AwtCustomersInfoActivity()
    {
        return;
    }

    public AwtCustomersInfoActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel), new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = "";
        this.h = new com.yunke.helper.ui.wxWindows.a(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity.g0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding K(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter L(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.e;
    }

    public static final synthetic String M(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.common.net.request.WxCustomerBody N(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.common.net.request.AwtSaveInfoBody O(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, String p1, String p2, java.util.List p3)
    {
        return p0.b0(p1, p2, p3);
    }

    public static final synthetic com.yunke.common.net.entity.AwtPhoneListEntity P(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel Q(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.c0();
    }

    public static final synthetic void R(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, com.yunke.common.net.entity.AwtSaveInfoEntity p1)
    {
        p0.d0(p1);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, com.yunke.common.net.entity.AwtSaveInfoEntity p1)
    {
        p0.e0(p1);
        return;
    }

    public static final synthetic boolean T(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void U(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, String p1)
    {
        p0.c = p1;
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, boolean p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, com.yunke.common.net.entity.AwtPhoneListEntity p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p0, com.yunke.common.net.entity.AwtPhoneListEntity p1)
    {
        p0.l0(p1);
        return;
    }

    private final String Z()
    {
        String v0_0 = this.e;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        String v0_5 = v0_0.getData().iterator();
        while (v0_5.hasNext()) {
            String v1_2 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v0_5.next());
            if (v1_2.isEdit()) {
                String v0_3 = v1_2.getCellPhone();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "it.cellPhone");
                return v0_3;
            }
        }
        return "";
    }

    private final com.yunke.common.net.request.AwtSaveInfoBody b0(String p6, String p7, java.util.List p8)
    {
        com.yunke.common.net.request.AwtSaveInfoBody v0_1 = new com.yunke.common.net.request.AwtSaveInfoBody();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        String v2_11 = this.a;
        com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding v3 = 0;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        if (!android.text.TextUtils.isEmpty(v2_11.tvAutoPhone.getText())) {
            String v2_3 = this.a;
            if (v2_3 != null) {
                v3 = v2_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.add(v3.tvAutoPhone.getText().toString());
        }
        java.util.Iterator v8_1 = p8.iterator();
        while (v8_1.hasNext()) {
            v1_1.add(((com.yunke.common.net.entity.AwtPhoneListEntity) v8_1.next()).getCellPhone());
        }
        v0_1.setAlias(p6);
        v0_1.setUserAlias(p7);
        v0_1.setBindPhones(v1_1);
        return v0_1;
    }

    private final com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel c0()
    {
        return ((com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel) this.b.getValue());
    }

    private final void d0(com.yunke.common.net.entity.AwtSaveInfoEntity p6)
    {
        com.yunke.common.net.entity.AwtPhoneListEntity v3_2;
        com.yunke.util.LogUtils.a.c("handlePhoneChange----");
        String v0_1 = this.Z();
        com.yunke.common.net.entity.AwtClueInfoEntity v1_5 = p6.getBindInfo();
        String v2 = 0;
        if (v1_5 == null) {
            v3_2 = 0;
        } else {
            com.yunke.common.net.entity.AwtClueInfoEntity v1_1 = v1_5.iterator();
            while (v1_1.hasNext()) {
                com.yunke.common.net.entity.AwtPhoneListEntity v3_1 = v1_1.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.AwtPhoneListEntity) v3_1).getCellPhone(), v0_1)) {
                }
                v3_2 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v3_1);
            }
            v3_1 = 0;
        }
        com.yunke.common.net.entity.AwtClueInfoEntity v1_2;
        String v6_1 = p6.getCreateClueList();
        if (v6_1 == null) {
            v1_2 = 0;
        } else {
            String v6_2 = v6_1.iterator();
            while (v6_2.hasNext()) {
                com.yunke.common.net.entity.AwtClueInfoEntity v1_4 = v6_2.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.common.net.entity.AwtClueInfoEntity) v1_4).getPhone(), v0_1)) {
                }
                v1_2 = ((com.yunke.common.net.entity.AwtClueInfoEntity) v1_4);
            }
            v1_4 = 0;
        }
        if (v3_2 == null) {
            if (v1_2 == null) {
                com.yunke.common.util.a.b(this, "编辑手机号失败！");
            } else {
                this.k0(v1_2);
            }
        } else {
            this.l0(v3_2);
        }
        this.Y();
        String v6_4 = this.e;
        if (v6_4 != null) {
            v2 = v6_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.notifyDataSetChanged();
        return;
    }

    private final void e0(com.yunke.common.net.entity.AwtSaveInfoEntity p7)
    {
        String v0_0 = com.yunke.util.LogUtils.a;
        v0_0.c("补充手机号成功，去设置一下");
        String v1_4 = p7.getBindInfo();
        if (v1_4 != null) {
            String v1_7 = ((com.yunke.common.net.entity.AwtPhoneListEntity) kotlin.collections.CollectionsKt.firstOrNull(v1_4));
            if (v1_7 != null) {
                StringBuilder v3_3 = com.yunke.util.GsonUtils.a.d(v1_7);
                String v4_2 = new StringBuilder();
                v4_2.append("Matched phone number: ");
                v4_2.append(v3_3);
                v0_0.c(v4_2.toString());
                String v0_1 = this.e;
                if (v0_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_1 = 0;
                }
                String v7_6 = p7.getBindInfo();
                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_6, "null cannot be cast to non-null type java.util.ArrayList<com.yunke.common.net.entity.AwtPhoneListEntity>{ kotlin.collections.TypeAliasesKt.ArrayList<com.yunke.common.net.entity.AwtPhoneListEntity> }");
                v0_1.setNewInstance(((java.util.ArrayList) v7_6));
                this.d = 0;
                String v7_8 = v1_7.getCellPhone();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_8, "it.cellPhone");
                String v0_4 = v1_7.getClueDetailUrl();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "it.clueDetailUrl");
                this.i0(v7_8, v0_4, 0);
                return;
            }
        }
        String v7_1 = p7.getCreateClueList();
        if (v7_1 != null) {
            String v7_3 = ((com.yunke.common.net.entity.AwtClueInfoEntity) kotlin.collections.CollectionsKt.firstOrNull(v7_1));
            if (v7_3 != null) {
                String v1_2 = com.yunke.util.GsonUtils.a.d(v7_3);
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("Creating new customer: ");
                v3_1.append(v1_2);
                v0_0.c(v3_1.toString());
                this.j0(v7_3);
                this.d = 0;
                com.yunke.common.util.a.b(this, "线索不存在请创建线索");
                return;
            }
        }
        com.yunke.common.util.a.b(this, "补充手机号失败！");
        return;
    }

    private final void f0()
    {
        this.c0().b().observe(this, new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$initLivedata$1(this)));
        this.c0().d().observe(this, new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$initLivedata$2(this)));
        this.c0().c().observe(this, new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$initLivedata$3(this)));
        return;
    }

    private static final void g0(com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "view");
        com.yunke.common.net.entity.AwtPhoneListEntity v6_7 = p7.getId();
        String v1_0 = 0;
        if (v6_7 == 2131362365) {
            if (p5.g == null) {
                com.yunke.common.net.entity.AwtPhoneListEntity v6_2 = p5.e;
                if (v6_2 != null) {
                    v1_0 = v6_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                com.yunke.common.net.entity.AwtPhoneListEntity v6_5 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v1_0.getData().get(p8));
                com.lxj.xpopup.XPopup$Builder v7_3 = com.yunke.util.LogUtils.a;
                String v1_2 = com.yunke.util.GsonUtils.a.d(v6_5);
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onItemChildClickListener$1$1 v2_2 = new StringBuilder();
                v2_2.append("entity: ");
                v2_2.append(v1_2);
                v7_3.c(v2_2.toString());
                String v1_4 = v6_5.getCellPhone();
                if (!kotlin.jvm.internal.Intrinsics.areEqual(p5.c, v6_5.getClueDetailUrl())) {
                    v7_3.c("当前对不上  不清空");
                } else {
                    v7_3.c("当前删除的是第一个。要重新设置这一套了");
                    p5.c = "";
                }
                v6_5.setEdit(1);
                com.lxj.xpopup.XPopup$Builder v7_7 = new com.lxj.xpopup.XPopup$Builder(p5).V(1).N(Boolean.FALSE);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "cellPhone");
                v7_7.r(new com.yunke.helper.dialog.AwtPhoneDialog(p5, "修改手机号", v1_4).a0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onItemChildClickListener$1$1(v1_4, v6_5, p5, p8))).P();
                return;
            } else {
                com.yunke.common.util.a.b(p5, "请勿频繁操作！");
                return;
            }
        } else {
            if (v6_7 == 2131363534) {
                if (p5.g == null) {
                    com.yunke.common.net.entity.AwtPhoneListEntity v6_9 = p5.e;
                    if (v6_9 != null) {
                        v1_0 = v6_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    com.yunke.common.net.entity.AwtPhoneListEntity v6_12 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v1_0.getData().get(p8));
                    p5.g = v6_12;
                    if (v6_12 != null) {
                        v6_12.setIndex(p8);
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(p5.c, v6_12.getClueDetailUrl())) {
                        p5.c = "";
                    }
                    new com.lxj.xpopup.XPopup$Builder(p5).V(1).N(Boolean.FALSE).r(new com.yunke.helper.dialog.AwtDeleteDialog(p5).a0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onItemChildClickListener$1$2(p5, v6_12))).P();
                    return;
                } else {
                    com.yunke.common.util.a.b(p5, "请勿频繁操作！");
                    return;
                }
            } else {
                return;
            }
        }
    }

    private final void h0(android.view.View p3, android.widget.TextView p4, String p5)
    {
        int v1;
        boolean v0 = android.text.TextUtils.isEmpty(p5);
        if (!v0) {
            v1 = 0;
        } else {
            v1 = 8;
        }
        p3.setVisibility(v1);
        if (v0) {
            p5 = "";
        }
        p4.setText(p5);
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter();
        this.e = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131363534, 2131362365}));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.e;
        com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.h);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v4_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232645);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_4);
        v0_6.setDrawable(v4_4);
        androidx.recyclerview.widget.RecyclerView v4_5 = this.a;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        v4_5.rv.addItemDecoration(v0_6);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.rv;
        com.yunke.helper.ui.wxWindows.adapter.AwtPhoneAdapter v3_2 = this.e;
        if (v3_2 != null) {
            v2_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_8.setAdapter(v2_0);
        return;
    }

    private final void j0(com.yunke.common.net.entity.AwtClueInfoEntity p3)
    {
        String v0_1 = new com.yunke.common.net.entity.AwtPhoneListEntity();
        v0_1.setCellPhone(p3.getPhone());
        v0_1.setRefType(3);
        v0_1.setClueDetailUrl(p3.getCreateClueUrl());
        int v1_0 = this.e;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v1_0.setNewInstance(kotlin.collections.CollectionsKt.arrayListOf(new com.yunke.common.net.entity.AwtPhoneListEntity[] {v0_1})));
        String v0_4 = p3.getPhone();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "entity.phone");
        String v3_1 = p3.getCreateClueUrl();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.createClueUrl");
        this.i0(v0_4, v3_1, 1);
        return;
    }

    private final void k0(com.yunke.common.net.entity.AwtClueInfoEntity p4)
    {
        com.yunke.util.LogUtils.a.c("updateEntity-----22222");
        String v0_6 = this.e;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        String v0_1 = v0_6.getData().iterator();
        while (v0_1.hasNext()) {
            int v1_3 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v0_1.next());
            if (v1_3.isEdit()) {
                v1_3.setEdit(0);
                v1_3.setCellPhone(p4.getPhone());
                v1_3.setClueDetailUrl(p4.getCreateClueUrl());
                v1_3.setRefType(3);
                break;
            }
        }
        if (android.text.TextUtils.isEmpty(this.c)) {
            com.yunke.util.LogUtils.a.c("就一个还修改成功了");
            com.yunke.common.util.a.b(this, "线索不存在请创建线索");
            String v0_11 = p4.getPhone();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "bindIt.phone");
            String v4_1 = p4.getCreateClueUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "bindIt.createClueUrl");
            this.i0(v0_11, v4_1, 1);
        }
        return;
    }

    private final void l0(com.yunke.common.net.entity.AwtPhoneListEntity p5)
    {
        String v1_5 = com.yunke.util.GsonUtils.a.d(p5);
        int v2_2 = new StringBuilder();
        v2_2.append("updateEntity-----11111---");
        v2_2.append(v1_5);
        com.yunke.util.LogUtils.a.c(v2_2.toString());
        String v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        String v0_4 = v0_1.getData().iterator();
        while (v0_4.hasNext()) {
            String v1_4 = ((com.yunke.common.net.entity.AwtPhoneListEntity) v0_4.next());
            if (v1_4.isEdit()) {
                v1_4.setEdit(0);
                v1_4.setCellPhone(p5.getCellPhone());
                v1_4.setClueDetailUrl(p5.getClueDetailUrl());
                v1_4.setRefType(0);
                break;
            }
        }
        if (android.text.TextUtils.isEmpty(this.c)) {
            com.yunke.util.LogUtils.a.c("就一个还修改成功了");
            String v0_10 = p5.getCellPhone();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "bindIt.cellPhone");
            String v5_1 = p5.getClueDetailUrl();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "bindIt.clueDetailUrl");
            this.i0(v0_10, v5_1, 0);
        }
        return;
    }

    public final void Y()
    {
        int v0_0 = this.e;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        int v0_1 = (v0_0.getData().size() - 1);
        if (v0_1 >= 0) {
            while(true) {
                int v3 = (v0_1 - 1);
                java.util.List v4_0 = this.e;
                if (v4_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_0 = 0;
                }
                if (((com.yunke.common.net.entity.AwtPhoneListEntity) v4_0.getData().get(v0_1)).isEdit()) {
                    java.util.List v4_5 = this.e;
                    if (v4_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v4_5 = 0;
                    }
                    v4_5.getData().remove(v0_1);
                }
                if (v3 < 0) {
                    break;
                }
                v0_1 = v3;
            }
        }
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener a0()
    {
        return this.h;
    }

    public final void i0(String p6, String p7, boolean p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "phone");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "url");
        com.yunke.util.LogUtils v0_2 = com.yunke.util.LogUtils.a;
        StringBuilder v1_14 = new StringBuilder();
        v1_14.append(" setPhoneAndUrl: ");
        v1_14.append(p6);
        v0_2.c(v1_14.toString());
        StringBuilder v1_1 = this.a;
        com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding v2_0 = 0;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        v1_1.groupAdd.setVisibility(8);
        StringBuilder v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.rv.setVisibility(0);
        StringBuilder v1_5 = this.a;
        if (v1_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_5 = 0;
        }
        StringBuilder v7_2;
        v1_5.btn.setVisibility(0);
        this.c = p7;
        StringBuilder v1_8 = new StringBuilder();
        v1_8.append("---设置url：");
        v1_8.append(p7);
        v0_2.c(v1_8.toString());
        if (p8 == null) {
            v7_2 = "进入客户详情";
        } else {
            v7_2 = "创建线索";
        }
        String v8_1 = this.a;
        if (v8_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        String v8_2 = v8_1.btn;
        String v6_1 = p6.substring((p6.length() - 4));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "this as java.lang.String).substring(startIndex)");
        StringBuilder v1_15 = new StringBuilder();
        v1_15.append(v7_2);
        v1_15.append("(尾号");
        v1_15.append(v6_1);
        v1_15.append(")");
        v8_2.setText(v1_15.toString());
        String v6_4 = this.a;
        if (v6_4 != null) {
            v2_0 = v6_4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v6_6 = v2_0.btn.getText();
        StringBuilder v7_5 = new StringBuilder();
        v7_5.append(" binding.btn.text: ");
        v7_5.append(v6_6);
        v0_2.c(v7_5.toString());
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel v3_0 = "";
        v0_0.titleBar.a(this, "");
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        android.widget.TextView v0_10;
        v0_1.autoGroup.setVisibility(8);
        android.widget.TextView v0_9 = this.getIntent();
        if (v0_9 == null) {
            v0_10 = 0;
        } else {
            v0_10 = v0_9.getSerializableExtra("body");
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_10, "null cannot be cast to non-null type com.yunke.common.net.request.WxCustomerBody");
        android.widget.TextView v0_11 = ((com.yunke.common.net.request.WxCustomerBody) v0_10);
        this.f = v0_11;
        androidx.constraintlayout.widget.Group v5_2 = this.a;
        if (v5_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_2 = 0;
        }
        androidx.constraintlayout.widget.Group v5_3 = v5_2.groupRemark;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "binding.groupRemark");
        android.widget.TextView v6_1 = this.a;
        if (v6_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_1 = 0;
        }
        android.widget.TextView v6_2 = v6_1.tvRemark;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "binding.tvRemark");
        String v7_1 = v0_11.getCustomerWechatNickname();
        if (v7_1 == null) {
            v7_1 = "";
        }
        this.h0(v5_3, v6_2, v7_1);
        androidx.constraintlayout.widget.Group v5_4 = this.a;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_4 = 0;
        }
        androidx.constraintlayout.widget.Group v5_5 = v5_4.groupNote;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_5, "binding.groupNote");
        android.widget.TextView v6_4 = this.a;
        if (v6_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_4 = 0;
        }
        android.widget.TextView v6_5 = v6_4.tvNote;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "binding.tvNote");
        String v7_3 = v0_11.getCustomerWechatRemark();
        if (v7_3 == null) {
            v7_3 = "";
        }
        this.h0(v5_5, v6_5, v7_3);
        androidx.constraintlayout.widget.Group v5_6 = this.a;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_6 = 0;
        }
        androidx.constraintlayout.widget.Group v5_7 = v5_6.groupWxid;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "binding.groupWxid");
        android.widget.TextView v6_7 = this.a;
        if (v6_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        android.widget.TextView v6_8 = v6_7.tvWxid;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_8, "binding.tvWxid");
        String v7_5 = v0_11.getCustomerWechatAlias();
        if (v7_5 == null) {
            v7_5 = "";
        }
        this.h0(v5_7, v6_8, v7_5);
        androidx.constraintlayout.widget.Group v5_8 = this.a;
        if (v5_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_8 = 0;
        }
        androidx.constraintlayout.widget.Group v5_9 = v5_8.groupArea;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "binding.groupArea");
        android.widget.TextView v6_10 = this.a;
        if (v6_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_10 = 0;
        }
        android.widget.TextView v6_11 = v6_10.tvArea;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_11, "binding.tvArea");
        String v7_7 = v0_11.getCustomerWechatArea();
        if (v7_7 != null) {
            v3_0 = v7_7;
        }
        this.h0(v5_9, v6_11, v3_0);
        com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel v3_1 = this.a;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        v3_1.btn.setVisibility(8);
        com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v3_3.groupAdd.setVisibility(8);
        this.f0();
        this.initRv();
        com.yunke.helper.ui.wxWindows.viewModel.AwtCustomersViewModel v3_5 = this.c0();
        android.widget.TextView v0_3 = new com.yunke.common.net.request.AwtWxBody().alias(v0_11.getCustomerWechatAlias());
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "AwtWxBody().alias(extra.customerWechatAlias)");
        v3_5.a(this, v0_3);
        android.widget.TextView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clAddPhone.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.btn.setOnClickListener(this);
        return;
    }

    public void onClick(android.view.View p8)
    {
        android.content.Intent v8_1;
        if (p8 == null) {
            v8_1 = 0;
        } else {
            v8_1 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity v1_2 = v1_0.clAddPhone.getId();
        if ((v8_1 == null) || (v8_1.intValue() != v1_2)) {
            String v4_2 = this.a;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            String v4_4 = v4_2.btn.getId();
            if ((v8_1 != null) && ((v8_1.intValue() == v4_4) && (!android.text.TextUtils.isEmpty(this.c)))) {
                android.content.Intent v8_12 = new android.content.Intent(this, com.yunke.helper.ui.web.AwtWebActivity);
                v8_12.putExtra("url", this.c);
                String v4_7 = this.a;
                if (v4_7 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_7 = 0;
                }
                com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$$inlined$forActivityResult$default$1 v2_4 = v4_7.btn.getText();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "binding.btn.text");
                v8_12.putExtra("type", (kotlin.text.StringsKt.contains$default(v2_4, "客户详情", 0, 2, 0) ^ 1));
                com.demon.core.DeMonActivityResult v0_7 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                if (v0_7 != null) {
                    v0_7.c(v8_12, 0, new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$$inlined$forActivityResult$default$1(this));
                }
            }
            return;
        } else {
            new com.lxj.xpopup.XPopup$Builder(this).V(1).N(Boolean.FALSE).r(new com.yunke.helper.dialog.AwtPhoneDialog(this, "补充手机号", 0, 4, 0).a0(new com.yunke.helper.ui.wxWindows.AwtCustomersInfoActivity$onClick$1(this))).P();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        this.f = 0;
        this.g = 0;
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAwtCustomersInfoBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…wtCustomersInfoActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
