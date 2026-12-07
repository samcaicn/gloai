package com.yunke.helper.ui.materialHome.frag;
public final class PlatformMaterialFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.FragmentPlatformMaterialBinding b;
    private com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter c;
    private final kotlin.Lazy d;
    private com.yunke.common.net.entity.MaterialGroupNameEntity e;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener f;

    static PlatformMaterialFragment()
    {
        return;
    }

    public PlatformMaterialFragment()
    {
        com.yunke.helper.ui.materialHome.frag.n v0_4 = new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$special$$inlined$viewModels$default$1(this);
        this.d = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel), new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.f = new com.yunke.helper.ui.materialHome.frag.n(this);
        return;
    }

    private static final void A(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel v0_1 = p2.y();
        int v2_3 = p2.c;
        if (v2_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_3 = 0;
        }
        v0_1.c(1, v2_3.getData().size());
        return;
    }

    private final void B()
    {
        this.z();
        return;
    }

    private final void C(java.util.List p5)
    {
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v1 = 0;
        if (!p5.isEmpty()) {
            com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_14 = this.c;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_14 = 0;
            }
            if (!v0_14.getData().isEmpty()) {
                com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_3 = this.c;
                if (v0_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_3 = 0;
                }
                if ((v0_3.getData().size() > 0) && (p5.size() > 0)) {
                    com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_8 = this.c;
                    if (v0_8 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v0_8 = 0;
                    }
                    if (!this.w(((com.yunke.common.net.entity.MaterialPageListEntity) kotlin.collections.CollectionsKt.firstOrNull(v0_8.getData())), ((com.yunke.common.net.entity.MaterialPageListEntity) kotlin.collections.CollectionsKt.firstOrNull(p5)))) {
                        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_13 = this.c;
                        if (v0_13 != null) {
                            v1 = v0_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        v1.setNewInstance(p5);
                    }
                    return;
                }
            }
        }
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v0_7 = this.c;
        if (v0_7 != null) {
            v1 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v1.setNewInstance(p5);
        return;
    }

    private static final void G(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p6, com.chad.library.adapter.base.BaseQuickAdapter p7, android.view.View p8, int p9)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        if (com.yunke.helper.utils.ClickDebouncer.a.a()) {
            com.yunke.service.DownloadResourcesService$Companion v0_1 = 0;
            switch (p8.getId()) {
                case 2131362329:
                    com.yunke.common.net.entity.MaterialPageListEntity v7_1 = p6.c;
                    if (v7_1 != null) {
                        v0_1 = v7_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    p6.u(((com.yunke.common.net.entity.MaterialPageListEntity) v0_1.getData().get(p9)));
                    return;
                case 2131362348:
                    com.yunke.common.net.entity.MaterialPageListEntity v7_22 = p6.c;
                    if (v7_22 != null) {
                        v0_1 = v7_22;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    p6.F(((com.yunke.common.net.entity.MaterialPageListEntity) v0_1.getData().get(p9)));
                    return;
                case 2131362356:
                    com.yunke.common.net.entity.MaterialPageListEntity v7_15 = p6.c;
                    if (v7_15 != null) {
                        v0_1 = v7_15;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    com.yunke.common.net.entity.MaterialPageListEntity v7_19 = p6.t(((com.yunke.common.net.entity.MaterialPageListEntity) v0_1.getData().get(p9)));
                    if (v7_19.size() != 0) {
                        com.yunke.service.DownloadResourcesService$Companion v0_6 = p6.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "requireActivity()");
                        com.yunke.service.MarketingMaterialDownloadService.d.d(v0_6, "话术库", v7_19, new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onItemChildClickListener$1$2(p6));
                        return;
                    } else {
                        com.yunke.common.util.a.b(p6.requireContext(), "暂无可下载的内容");
                        return;
                    }
                case 2131362620:
                    int v2_0 = p6.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireActivity()");
                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_0)) {
                        com.yunke.common.net.entity.MaterialPageListEntity v7_9 = p6.c;
                        if (v7_9 != null) {
                            v0_1 = v7_9;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        com.yunke.common.net.entity.MaterialPageListEntity v7_12 = ((com.yunke.common.net.entity.MaterialPageListEntity) v0_1.getData().get(p9));
                        String v9_2 = com.yunke.util.GsonUtils.a.d(v7_12);
                        com.yunke.service.DownloadResourcesService$Companion v0_4 = new StringBuilder();
                        v0_4.append("--materialPageListEntity--");
                        v0_4.append(v9_2);
                        com.yunke.util.LogUtils.a.c(v0_4.toString());
                        java.util.ArrayList v3 = p6.t(v7_12);
                        if (v3.size() <= 0) {
                            p6.H(v7_12);
                            return;
                        } else {
                            android.content.Context v1_2 = p6.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "requireContext()");
                            com.yunke.service.DownloadResourcesService.e.g(v1_2, 1, v3, 0, new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onItemChildClickListener$1$1(p6, v7_12));
                            return;
                        }
                    } else {
                    }
                default:
            }
            return;
        } else {
            com.yunke.util.LogUtils.a.c("----防抖---");
            return;
        }
    }

    public static synthetic void m(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.G(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0)
    {
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment.A(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentPlatformMaterialBinding o(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter p(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel q(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0)
    {
        return p0.y();
    }

    public static final synthetic void r(com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment p0, java.util.List p1)
    {
        p0.C(p1);
        return;
    }

    private final void s()
    {
        com.yunke.helper.utils.MutableLiveDataStatus v0_3 = this.y().b();
        androidx.fragment.app.FragmentActivity v1_1 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireActivity()");
        v0_3.observeStatus(v1_1, new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$bindLiveData$1(this));
        this.y().b().observe(this.requireActivity(), new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$bindLiveData$2(this)));
        return;
    }

    private final boolean w(com.yunke.common.net.entity.MaterialPageListEntity p2, com.yunke.common.net.entity.MaterialPageListEntity p3)
    {
        if ((p2) || (p3 != null)) {
            if ((p2) && (p3 != null)) {
                return kotlin.jvm.internal.Intrinsics.areEqual(p2.getId(), p3.getId());
            } else {
                return 0;
            }
        } else {
            return 0;
        }
    }

    private final com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel y()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel) this.d.getValue());
    }

    private final void z()
    {
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_1 = new com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter();
        this.c = v0_1;
        v0_1.setAnimationEnable(1);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_2 = this.c;
        com.yunke.helper.ui.materialHome.adapter.HomeMaterialAdapter v3 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 1, 0));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_5 = this.b;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_6 = v0_5.rvMaterial;
        int[] v1_1 = this.c;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_1 = 0;
        }
        v0_6.setAdapter(v1_1);
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.srlArticle.setOnRefreshListener(new com.yunke.helper.ui.materialHome.frag.m(this));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_9 = this.c;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_9 = 0;
        }
        v0_9.addChildClickViewIds(new int[] {2131362620, 2131362329, 2131362356, 2131362348, 2131362484}));
        com.chad.library.adapter.base.listener.OnItemChildClickListener v0_10 = this.c;
        if (v0_10 != null) {
            v3 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v3.setOnItemChildClickListener(this.f);
        return;
    }

    public final boolean D()
    {
        int v0_2 = com.yunke.common.utils.b0.b("key_home_default_material", 0);
        if (!com.yunke.login.l0.A().x()) {
            boolean v2_0;
            boolean v2_4 = this.e;
            if (!v2_4) {
                v2_0 = 0;
            } else {
                v2_0 = v2_4.getName();
            }
            if ((kotlin.jvm.internal.Intrinsics.areEqual(v2_0, "全部")) && (v0_2 == 0)) {
                return 1;
            }
        }
        return 0;
    }

    public final com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment E(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "entity");
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment v1_1 = new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment();
        android.os.Bundle v2_1 = new android.os.Bundle();
        v2_1.putString("entity", p4);
        v1_1.setArguments(v2_1);
        return v1_1;
    }

    public final void F(com.yunke.common.net.entity.MaterialPageListEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        com.lxj.xpopup.XPopup$Builder v0_3 = new com.lxj.xpopup.XPopup$Builder(this.requireContext()).N(Boolean.FALSE);
        com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onDeleteDialog$1 v2_0 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireActivity()");
        v0_3.r(new com.yunke.helper.dialog.DeleteDialog(v2_0, "是否删除", "是否删除当前内容", "删除").a0(new com.yunke.helper.ui.materialHome.frag.PlatformMaterialFragment$onDeleteDialog$1(p7, this))).P();
        return;
    }

    public final void H(com.yunke.common.net.entity.MaterialPageListEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "materialPageListEntity");
        if ((p4.getType() != 2) && (p4.getType() != 5)) {
            if (p4.getType() == 1) {
                this.J(5, com.yunke.util.GsonUtils.a.d(p4.getMsgs()));
            }
            return;
        } else {
            this.I(p4);
            return;
        }
    }

    public final void I(com.yunke.common.net.entity.MaterialPageListEntity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "entity");
        if (p13.getType() != 5) {
            boolean v0_11 = this.y();
            androidx.fragment.app.FragmentActivity v1_8 = p13.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "entity.id");
            v0_11.e(v1_8);
        }
        boolean v0_1 = p13.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "entity.msgs");
        if (v0_1.isEmpty()) {
            boolean v0_3 = p13.getDesc();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "entity.desc");
            if (v0_3.length() > 0) {
                com.yunke.helper.task.m4.Y1(this.requireActivity(), p13.getDesc(), 1, 0, "", 1, 0, 1, 0);
            }
            return;
        } else {
            boolean v0_9 = ((com.yunke.common.net.entity.MaterialMsgsEntity) p13.getMsgs().get(0)).getType();
            if (v0_9) {
                switch (v0_9.hashCode()) {
                    case 49:
                        if (v0_9.equals("1")) {
                            com.yunke.helper.task.m4.Y1(this.requireActivity(), p13.getDesc(), 1, 0, "", 1, 0, 1, 0);
                        }
                    case 50:
                        if (v0_9.equals("2")) {
                            com.yunke.helper.task.m4.c2(this.requireActivity(), p13.getDesc(), ((com.yunke.common.net.entity.MaterialMsgsEntity) p13.getMsgs().get(0)).getPics().size(), 0, "", 1, 0, 0, 1, 0);
                            return;
                        }
                    case 51:
                        if (v0_9.equals("3")) {
                            com.yunke.helper.task.m4.f2(this.requireActivity(), p13.getDesc(), "", "", 0, "", 1, 0, 0, 1, 0);
                            return;
                        }
                    default:
                }
            }
            return;
        }
    }

    public final void J(int p5, String p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "msgs");
        android.content.Intent v1_3 = com.yunke.helper.utils.FunctionConfigHelper.a.c(6);
        if (v1_3 == null) {
            androidx.fragment.app.FragmentActivity v5_2 = this.requireActivity();
            android.content.Intent v1_0 = new android.content.Intent();
            v1_0.putExtra("type", 5);
            v1_0.putExtra("msgs", p6);
            v1_0.setClass(this.requireActivity(), com.yunke.helper.ui.SeniorMassSendFriendSettingActivity);
            v5_2.startActivity(v1_0);
            return;
        } else {
            Class v0_4 = ((com.yunke.repository.model.TabItem) kotlin.collections.CollectionsKt.first(v1_3.getTabItem()));
            v0_4.setIntentType(p5);
            v0_4.setMsgs(p6);
            androidx.fragment.app.FragmentActivity v5_1 = this.requireActivity();
            androidx.fragment.app.FragmentActivity v6_3 = new android.content.Intent();
            v6_3.putExtra("functionItem", v1_3);
            v6_3.setClass(this.requireActivity(), com.yunke.helper.ui.function.FunctionActivity);
            v5_1.startActivity(v6_3);
            return;
        }
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.helper.ui.databinding.FragmentPlatformMaterialBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireContext()))");
        this.b = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        com.yunke.helper.ui.materialHome.viewModel.PlatformMaterialHomeViewModel v0 = this.y();
        int v1_1 = this.c;
        if (v1_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_1 = 0;
        }
        int v1_0;
        int v1_3 = v1_1.getData();
        if (v1_3 == 0) {
            v1_0 = 0;
        } else {
            v1_0 = v1_3.size();
        }
        v0.c(1, v1_0);
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        if (this.getArguments() != null) {
            com.yunke.common.net.entity.MaterialGroupNameEntity v2_1;
            com.yunke.common.net.entity.MaterialGroupNameEntity v2_6 = this.getArguments();
            if (v2_6 == null) {
                v2_1 = 0;
            } else {
                v2_1 = v2_6.getString("entity", "");
            }
            this.e = ((com.yunke.common.net.entity.MaterialGroupNameEntity) com.yunke.util.GsonUtils.a.a(v2_1, com.yunke.common.net.entity.MaterialGroupNameEntity));
        }
        this.y().extras(this.getArguments());
        this.B();
        this.s();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.f = p2;
        return;
    }

    public final java.util.ArrayList t(com.yunke.common.net.entity.MaterialPageListEntity p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "entity");
        java.util.ArrayList v0_2 = new java.util.ArrayList();
        java.util.Iterator v7_1 = p7.getMsgs();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "entity.msgs");
        java.util.Iterator v7_2 = v7_1.iterator();
        while (v7_2.hasNext()) {
            java.util.Iterator v1_2 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v7_2.next());
            String v2_0 = v1_2.getType();
            if (v2_0 != null) {
                com.yunke.common.net.entity.DownloadModel v3_0 = v2_0.hashCode();
                if (v3_0 == 50) {
                    if ((v2_0.equals("2")) && ((v1_2.getPics() != null) && (v1_2.getPics().size() > 0))) {
                        java.util.Iterator v1_4 = v1_2.getPics().iterator();
                        while (v1_4.hasNext()) {
                            String v2_7 = ((String) v1_4.next());
                            String v4_2 = new StringBuilder();
                            v4_2.append("--pic--");
                            v4_2.append(v2_7);
                            com.yunke.util.LogUtils.a.c(v4_2.toString());
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v2_7, "image"));
                        }
                    }
                } else {
                    if (v3_0 == 51) {
                        if (v2_0.equals("3")) {
                            com.yunke.common.net.entity.DownloadModel v3_6 = v1_2.getContent();
                            String v4_7 = new StringBuilder();
                            v4_7.append("--video--");
                            v4_7.append(v3_6);
                            com.yunke.util.LogUtils.a.c(v4_7.toString());
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_2.getContent(), "video"));
                        } else {
                        }
                    } else {
                        if ((v3_0 == 53) && (v2_0.equals("5"))) {
                            v0_2.add(new com.yunke.common.net.entity.DownloadModel(v1_2.getContent(), "file", v1_2.getFileName()));
                        } else {
                        }
                    }
                }
            }
        }
        return v0_2;
    }

    public final void u(com.yunke.common.net.entity.MaterialPageListEntity p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "entity");
        String v1_1 = new java.util.ArrayList();
        if (p11.getType() != 1) {
            String v0_13 = p11.getDesc();
            if ((v0_13 != null) && (v0_13.length() != 0)) {
                v1_1.add(p11.getDesc());
            }
        } else {
            android.content.Context v11_2 = p11.getMsgs();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_2, "entity.msgs");
            android.content.Context v11_3 = v11_2.iterator();
            while (v11_3.hasNext()) {
                String v0_11 = ((com.yunke.common.net.entity.MaterialMsgsEntity) v11_3.next());
                if (kotlin.jvm.internal.Intrinsics.areEqual(v0_11.getType(), "1")) {
                    int v2_4 = v0_11.getContent();
                    if ((v2_4 != 0) && (v2_4.length() != 0)) {
                        v1_1.add(v0_11.getContent());
                    }
                }
            }
        }
        if (!v1_1.isEmpty()) {
            ((android.content.ClipboardManager) this.requireContext().getSystemService(android.content.ClipboardManager)).setPrimaryClip(android.content.ClipData.newPlainText("material", kotlin.collections.CollectionsKt.joinToString$default(v1_1, "\n", 0, 0, 0, 0, 0, 62, 0)));
            com.yunke.common.util.a.b(this.requireContext(), "已复制到剪切板");
            return;
        } else {
            com.yunke.common.util.a.b(this.requireContext(), "暂无可复制的文案");
            return;
        }
    }

    public final java.util.List v()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.common.net.entity.MaterialPageListEntity v1_1 = new com.yunke.common.net.entity.MaterialPageListEntity();
        java.util.ArrayList v2_1 = new java.util.ArrayList();
        v1_1.setType(5);
        v1_1.setName("微小助");
        v1_1.setDesc("这是一条演示的朋友圈素材，可以点击右下角新建按钮，创建属于自己的朋友圈素材吧");
        com.yunke.common.net.entity.MaterialMsgsEntity v3_2 = new com.yunke.common.net.entity.MaterialMsgsEntity();
        v3_2.setType("2");
        v3_2.setContent("https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_def1.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_def2.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_def3.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_def4.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_defa5.png,https://yk-wxz.oss-cn-beijing.aliyuncs.com/0-wxz-default-img/ic_home_material_defa6.png");
        v2_1.add(v3_2);
        v1_1.setMsgs(v2_1);
        v0_1.add(v1_1);
        return v0_1;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener x()
    {
        return this.f;
    }
}
