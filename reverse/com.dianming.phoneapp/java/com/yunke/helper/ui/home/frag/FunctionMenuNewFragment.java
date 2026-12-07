package com.yunke.helper.ui.home.frag;
public final class FunctionMenuNewFragment extends com.yunke.helper.ui.base.BaseFragment {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.FragmentFunctionMenuNewBinding b;
    private com.yunke.helper.ui.home.frag.FunctionGroupAdapter c;

    static FunctionMenuNewFragment()
    {
        return;
    }

    public FunctionMenuNewFragment()
    {
        return;
    }

    private final void A()
    {
        this.c = new com.yunke.helper.ui.home.frag.FunctionGroupAdapter();
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$3 v0_7 = this.u().rvFunctionGroups;
        v0_7.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$2 v1_0 = this.c;
        com.yunke.helper.ui.home.frag.FunctionGroupAdapter v2_0 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupAdapter");
            v1_0 = 0;
        }
        v0_7.setAdapter(v1_0);
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$3 v0_2 = this.c;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupAdapter");
            v0_2 = 0;
        }
        v0_2.setOnToolClickListener(new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$2(this));
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$3 v0_3 = this.c;
        if (v0_3 != null) {
            v2_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupAdapter");
        }
        v2_0.setOnClickListener(new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$initRecyclerView$3(this));
        return;
    }

    private final java.util.List C(java.util.List p41)
    {
        int v1_0 = 10;
        java.util.NoSuchElementException v0_5 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p41, 10));
        java.util.Iterator v2_1 = p41.iterator();
        while (v2_1.hasNext()) {
            com.yunke.repository.model.FunctionGroup v4_1 = ((com.yunke.repository.model.FunctionGroup) v2_1.next());
            java.util.ArrayList v3_2 = kotlin.collections.CollectionsKt.toMutableList(v4_1.getFunctions());
            java.util.ArrayList v7_1 = new java.util.ArrayList();
            int v5_1 = new java.util.LinkedHashSet();
            int v6_1 = this.x().iterator();
            while (v6_1.hasNext()) {
                String v8_19 = ((com.yunke.helper.utils.FunctionConfigHelper$IntegrationConfig) v6_1.next());
                Object v9_24 = new java.util.ArrayList();
                int v10_21 = v3_2.iterator();
                while (v10_21.hasNext()) {
                    com.yunke.repository.model.HomeFunctionItem v11_5 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v10_21.next()).getId());
                    if (v11_5 != null) {
                        v9_24.add(v11_5);
                    }
                }
                int v10_0 = v8_19.m();
                com.yunke.repository.model.HomeFunctionItem v11_1 = new java.util.ArrayList();
                int v10_1 = v10_0.iterator();
                while (v10_1.hasNext()) {
                    int v12_11 = v10_1.next();
                    if (v9_24.contains(Integer.valueOf(((Number) v12_11).intValue()))) {
                        v11_1.add(v12_11);
                    }
                }
                if (!v11_1.isEmpty()) {
                    Object v9_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v11_1, v1_0));
                    int v10_3 = v11_1.iterator();
                    boolean v13_0 = 0;
                    while (v10_3.hasNext()) {
                        int v14_1 = v10_3.next();
                        int v16_0 = (v13_0 + 1);
                        if (v13_0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        Integer v15_3;
                        com.yunke.repository.model.TabItem v18_1 = ((com.yunke.repository.model.TabItem) v8_19.l().get(Integer.valueOf(((Number) v14_1).intValue())));
                        if (v18_1 == null) {
                            v15_3 = 0;
                        } else {
                            String v20_0;
                            int v14_6 = v11_1.size();
                            Integer v15_4 = "left";
                            if (v14_6 == 1) {
                                v20_0 = v15_4;
                            } else {
                                if (v14_6 == 2) {
                                    if (!v13_0) {
                                    }
                                } else {
                                    if (v14_6 == 3) {
                                        if (!v13_0) {
                                        } else {
                                            if (v13_0 != 1) {
                                                v15_4 = "right";
                                            }
                                        }
                                    } else {
                                        v15_4 = v18_1.getType();
                                    }
                                }
                                v20_0 = "center";
                            }
                            v15_3 = com.yunke.repository.model.TabItem.copy$default(v18_1, 0, v20_0, 0, 0, 0, 0, 0, 125, 0);
                        }
                        v9_2.add(v15_3);
                        v13_0 = v16_0;
                    }
                    java.util.List v29 = kotlin.collections.CollectionsKt.filterNotNull(v9_2);
                    String v30 = v8_19.k();
                    int v31 = v8_19.j();
                    int v32 = v8_19.n();
                    int v1_2 = v8_19.i().getName();
                    String v8_0 = v3_2.iterator();
                    while (v8_0.hasNext()) {
                        Object v9_5 = ((com.yunke.repository.model.HomeFunctionItem) v8_0.next());
                        if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_5.getId()))) {
                            String v34 = v9_5.getId();
                            String v8_1 = v3_2.iterator();
                            while (v8_1.hasNext()) {
                                Object v9_8 = ((com.yunke.repository.model.HomeFunctionItem) v8_1.next());
                                if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_8.getId()))) {
                                    int v35;
                                    String v39 = v9_8.getValue();
                                    if ((v3_2 == null) || (!v3_2.isEmpty())) {
                                        String v8_3 = v3_2.iterator();
                                        while (v8_3.hasNext()) {
                                            Object v9_11 = ((com.yunke.repository.model.HomeFunctionItem) v8_3.next());
                                            if ((kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_11.getId()))) && (v9_11.isCheckVip())) {
                                                v35 = 1;
                                            }
                                        }
                                        v35 = 0;
                                    }
                                    if ((v3_2 == null) || (!v3_2.isEmpty())) {
                                        String v8_5 = v3_2.iterator();
                                        while (v8_5.hasNext()) {
                                            Object v9_15 = ((com.yunke.repository.model.HomeFunctionItem) v8_5.next());
                                            if ((kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(v9_15.getId()))) && (v9_15.isCheckSVip())) {
                                                int v36 = 1;
                                            }
                                        }
                                        v36 = 0;
                                    }
                                    String v8_7 = new java.util.ArrayList();
                                    Object v9_17 = v3_2.iterator();
                                    while (v9_17.hasNext()) {
                                        int v10_19 = v9_17.next();
                                        if (kotlin.collections.CollectionsKt.contains(v11_1, kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v10_19).getId()))) {
                                            v8_7.add(v10_19);
                                        }
                                    }
                                    Object v9_19 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v8_7, 10));
                                    String v8_8 = v8_7.iterator();
                                    while (v8_8.hasNext()) {
                                        v9_19.add(Integer.valueOf(((com.yunke.repository.model.HomeFunctionItem) v8_8.next()).isCheckQY()));
                                    }
                                    String v8_9 = v9_19.iterator();
                                    do {
                                        Integer v15_0;
                                        int v10_14 = -1;
                                        if (!v8_9.hasNext()) {
                                            v15_0 = 0;
                                        } else {
                                            Object v9_21 = v8_9.next();
                                        }
                                        Integer v15_1 = ((Integer) v15_0);
                                        if (v15_1 != null) {
                                            v10_14 = v15_1.intValue();
                                        }
                                        int v37 = v10_14;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "name");
                                        v7_1.add(new com.yunke.repository.model.HomeFunctionItem(v29, v30, v31, v32, v1_2, v34, v35, v36, v37, 1, v39));
                                        v5_1.addAll(v11_1);
                                        v1_0 = 10;
                                    } while(((Number) v9_21).intValue() == -1);
                                    v15_0 = v9_21;
                                }
                            }
                            throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                        }
                    }
                    throw new java.util.NoSuchElementException("Collection contains no element matching the predicate.");
                }
            }
            int v1_7 = new java.util.ArrayList();
            java.util.ArrayList v3_3 = v3_2.iterator();
            while (v3_3.hasNext()) {
                int v6_4 = v3_3.next();
                String v8_16 = kotlin.text.StringsKt.toIntOrNull(((com.yunke.repository.model.HomeFunctionItem) v6_4).getId());
                if ((v8_16 == null) || (!v5_1.contains(v8_16))) {
                    v1_7.add(v6_4);
                }
            }
            java.util.ArrayList v3_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_7, 10));
            int v1_8 = v1_7.iterator();
            while (v1_8.hasNext()) {
                v3_6.add(com.yunke.repository.model.HomeFunctionItem.copy$default(((com.yunke.repository.model.HomeFunctionItem) v1_8.next()), 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1535, 0));
            }
            v7_1.addAll(v3_6);
            v0_5.add(com.yunke.repository.model.FunctionGroup.copy$default(v4_1, 0, 0, v7_1, 3, 0));
            v1_0 = 10;
        }
        return v0_5;
    }

    private final boolean D()
    {
        int v0_3 = com.yunke.common.utils.b0.h("key_vip_info", "");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "vipJson");
        try {
            if (v0_3.length() > 0) {
                int v0_2 = ((com.yunke.common.net.entity.VipInfoEntity) new com.google.gson.Gson().fromJson(v0_3, com.yunke.common.net.entity.VipInfoEntity));
                if (kotlin.jvm.internal.Intrinsics.areEqual("1", v0_2.getIsVip())) {
                    int v1_5 = v0_2.getVipType();
                    if (v1_5 != 0) {
                        if (v1_5.length() != 0) {
                            int v0_4 = v0_2.getMemberType();
                            if ((v0_4 == 0) || (v0_4.getType() != 2)) {
                                return 0;
                            } else {
                                return 1;
                            }
                        } else {
                        }
                    }
                    return 1;
                }
            }
        } catch (Exception) {
        }
        return 0;
    }

    private final void E(com.yunke.repository.model.HomeFunctionItem p11)
    {
        if ((!p11.isCheckVip()) || (com.yunke.common.utils.b0.n())) {
            if ((!p11.isCheckSVip()) || (this.D())) {
                if ((p11.isCheckQY() <= 0) || ((android.text.TextUtils.isEmpty(com.yunke.login.l0.D().getCompanyCode())) || (!kotlin.jvm.internal.Intrinsics.areEqual("standard", this.v())))) {
                    if ((!p11.getIstoNewPage()) || (p11.getClassName().length() <= 0)) {
                        android.content.Intent v11_7 = kotlin.text.StringsKt.toIntOrNull(p11.getId());
                        Class v0_15 = com.yunke.helper.utils.FunctionConfigHelper.a.a(v11_7);
                        if ((v11_7 == null) || (v11_7.intValue() != 94)) {
                            if ((v11_7 == null) || (v11_7.intValue() != 81)) {
                                if (v0_15.i() != null) {
                                    this.startActivity(new android.content.Intent(this.requireContext(), v0_15.i()));
                                }
                                return;
                            } else {
                                com.yunke.common.util.a.b(this.requireContext(), "功能适配中，敬请期待");
                                return;
                            }
                        } else {
                            this.startActivity(new android.content.Intent(this.requireActivity(), com.yunke.helper.ui.web.ProbeWebActivity));
                            return;
                        }
                    } else {
                        if (!p11.getTabItem().isEmpty()) {
                            kotlin.collections.CollectionsKt.joinToString$default(p11.getTabItem(), ", ", 0, 0, 0, 0, com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$onToolClick$tabItemsInfo$1.a, 30, 0);
                        }
                        com.yunke.util.j.a("functionItem==传递的对象", com.yunke.util.GsonUtils.a.d(p11));
                        Class v0_26 = new android.content.Intent();
                        v0_26.putExtra("functionItem", p11);
                        v0_26.setClass(this.requireActivity(), com.yunke.helper.ui.function.FunctionActivity);
                        this.startActivity(v0_26);
                        return;
                    }
                } else {
                    android.content.Intent v11_3 = new com.lxj.xpopup.XPopup$Builder(this.getContext());
                    String v2_0 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext()");
                    v11_3.r(new com.yunke.helper.dialog.EnterpriseVipDialog(v2_0, 7)).P();
                    return;
                }
            } else {
                this.H(6);
                return;
            }
        } else {
            this.H(7);
            return;
        }
    }

    private final java.util.List F(String p3)
    {
        try {
            java.util.List v3_1 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(p3, new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$parseFunctionGroups$1().getType()));
        } catch (Exception) {
            return kotlin.collections.CollectionsKt.emptyList();
        }
        if (v3_1 == null) {
            v3_1 = kotlin.collections.CollectionsKt.emptyList();
        }
        return v3_1;
    }

    private final java.util.List G(java.util.List p23)
    {
        java.util.Iterator v1_2 = new java.util.ArrayList();
        if (com.yunke.helper.utils.FunctionConfigHelper.a.j()) {
            java.util.List v2_0 = p23.iterator();
            while (v2_0.hasNext()) {
                com.yunke.repository.model.FunctionGroup v5_4 = v2_0.next();
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.FunctionGroup) v5_4).getModuleId(), "wx_clear")) {
                }
                com.yunke.repository.model.FunctionGroup v5_5 = ((com.yunke.repository.model.FunctionGroup) v5_4);
                if (v5_5 != null) {
                    int v6_10 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
                    v6_10.setId("170");
                    v6_10.setName("转账检测");
                    v6_10.setValue("1");
                    v5_5.getFunctions().add(v6_10);
                }
            }
            v5_4 = 0;
        }
        java.util.List v2_9 = com.yunke.helper.utils.FunctionConfigHelper.a;
        if ((v2_9.i()) && (!p23.isEmpty())) {
            com.yunke.repository.model.FunctionGroup v5_9 = ((com.yunke.repository.model.FunctionGroup) p23.get(0));
            com.yunke.repository.model.HomeFunctionItem v7_10 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v7_10.setId("-100000");
            v7_10.setName("测试UI");
            v7_10.setValue("1");
            v5_9.getFunctions().add(v7_10);
        }
        if (v2_9.l()) {
            java.util.List v2_12 = ((com.yunke.repository.model.FunctionGroup) p23.get(0));
            com.yunke.repository.model.FunctionGroup v5_0 = new com.yunke.repository.model.HomeFunctionItem(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2047, 0);
            v5_0.setId("-100001");
            v5_0.setName("发红包素材");
            v5_0.setValue("1");
            v2_12.getFunctions().add(v5_0);
        }
        if (!p23.isEmpty()) {
            v1_2.addAll(p23);
        }
        java.util.ArrayList v0_2 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v1_2, 10));
        java.util.Iterator v1_1 = v1_2.iterator();
        while (v1_1.hasNext()) {
            com.yunke.repository.model.FunctionGroup v5_3 = ((com.yunke.repository.model.FunctionGroup) v1_1.next());
            com.yunke.repository.model.FunctionGroup v4_3 = v5_3.getFunctions();
            int v6_3 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v4_3, 10));
            com.yunke.repository.model.FunctionGroup v4_4 = v4_3.iterator();
            while (v4_4.hasNext()) {
                int v9_4;
                java.util.List v8_2 = ((com.yunke.repository.model.HomeFunctionItem) v4_4.next());
                com.yunke.repository.model.HomeFunctionItem v7_5 = com.yunke.helper.utils.FunctionConfigHelper.a.a(kotlin.text.StringsKt.toIntOrNull(v8_2.getId()));
                int v11_0 = v7_5.j();
                boolean v15_1 = v7_5.n();
                boolean v16_1 = v7_5.m();
                int v17_0 = v7_5.l();
                int v9_3 = v7_5.i();
                if (v9_3 == 0) {
                    v9_4 = 0;
                } else {
                    v9_4 = v9_3.getName();
                }
                if (v9_4 != 0) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "taskInfo.activityClass?.name ?: \"\"");
                } else {
                    v9_4 = "";
                }
                v6_3.add(com.yunke.repository.model.HomeFunctionItem.copy$default(v8_2, 0, 0, v11_0, 0, v9_4, 0, v15_1, v16_1, v17_0, v7_5.k(), 0, 1067, 0));
            }
            v0_2.add(com.yunke.repository.model.FunctionGroup.copy$default(v5_3, 0, 0, kotlin.collections.CollectionsKt.toMutableList(v6_3), 3, 0));
        }
        return v0_2;
    }

    public static synthetic void m(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment.s(p0, p1);
        return;
    }

    public static synthetic void n(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p0, android.view.View p1)
    {
        com.yunke.helper.ui.home.frag.FunctionMenuNewFragment.r(p0, p1);
        return;
    }

    public static final synthetic void o(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p0)
    {
        p0.w();
        return;
    }

    public static final synthetic void p(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.E(p1);
        return;
    }

    private final void q()
    {
        this.u().ivSusWindow.setOnClickListener(new com.yunke.helper.ui.home.frag.l(this));
        this.u().ivBanner.setOnClickListener(new com.yunke.helper.ui.home.frag.m(this));
        return;
    }

    private static final void r(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2.requireContext(), com.yunke.helper.ui.materialHome.HomeFloatWindowSettingActivity);
        com.demon.core.DeMonActivityResult v0_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p2);
        if (v0_1 != null) {
            v0_1.c(v3_2, 0, new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$bindListener$lambda$2$$inlined$forActivityResult$default$1(p2));
            return;
        } else {
            return;
        }
    }

    private static final void s(com.yunke.helper.ui.home.frag.FunctionMenuNewFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2.requireActivity(), com.yunke.helper.ui.web.WebActivity);
        v3_2.putExtra("url", "https://www.yunkecn.com/website/article/18088?level=2&code=0113R7000IhrqM1CV2300SlxdJ23R709&state=3");
        p2.startActivity(v3_2);
        return;
    }

    private final java.util.List t(java.util.List p10)
    {
        java.util.List v0_2 = kotlin.collections.CollectionsKt.mutableListOf(new String[] {"141"}));
        int v2_10 = com.yunke.common.net.PrivateDomainAddress.a.a();
        com.yunke.repository.model.FunctionGroup v3_0 = new StringBuilder();
        v3_0.append("---过滤---");
        v3_0.append(v2_10);
        com.yunke.util.LogUtils.a.c(v3_0.toString());
        if (kotlin.jvm.internal.Intrinsics.areEqual("工具箱", com.blankj.utilcode.util.h.l())) {
            v0_2.add("94");
        }
        java.util.ArrayList v1_4 = new java.util.ArrayList();
        java.util.Iterator v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            com.yunke.repository.model.FunctionGroup v3_2 = ((com.yunke.repository.model.FunctionGroup) v10_1.next());
            int v2_4 = v3_2.getFunctions();
            int v4_2 = new java.util.ArrayList();
            int v2_5 = v2_4.iterator();
            while (v2_5.hasNext()) {
                int v5_4 = v2_5.next();
                boolean v6_2 = ((com.yunke.repository.model.HomeFunctionItem) v5_4);
                if ((!kotlin.jvm.internal.Intrinsics.areEqual(v6_2.getValue(), "0")) && (!v0_2.contains(v6_2.getId()))) {
                    v4_2.add(v5_4);
                }
            }
            int v2_9;
            boolean v6_0 = kotlin.collections.CollectionsKt.toMutableList(v4_2);
            int v4_4 = com.yunke.util.GsonUtils.a.d(v6_0);
            int v5_2 = new StringBuilder();
            v5_2.append("---validFunctions--");
            v5_2.append(v4_4);
            com.yunke.util.LogUtils.a.c(v5_2.toString());
            if (v6_0.isEmpty()) {
                v2_9 = 0;
            } else {
                v2_9 = com.yunke.repository.model.FunctionGroup.copy$default(v3_2, 0, 0, v6_0, 3, 0);
            }
            if (v2_9 != 0) {
                v1_4.add(v2_9);
            }
        }
        return v1_4;
    }

    private final com.yunke.helper.ui.databinding.FragmentFunctionMenuNewBinding u()
    {
        com.yunke.helper.ui.databinding.FragmentFunctionMenuNewBinding v0 = this.b;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        return v0;
    }

    private final void w()
    {
        com.yunke.common.net.d.witchNewWxz().f3().enqueue(new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$getFunctionalFrequency$1(this));
        return;
    }

    private final java.util.List x()
    {
        return com.yunke.helper.utils.FunctionConfigHelper.a.d();
    }

    private final void y()
    {
        return;
    }

    private final void z(String p2)
    {
        if (p2.length() != 0) {
            androidx.fragment.app.FragmentActivity v2_2 = kotlin.collections.CollectionsKt.toMutableList(this.C(this.G(this.t(this.F(p2)))));
            kotlin.Result$Companion v0_1 = this.c;
            if (v0_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("groupAdapter");
                v0_1 = 0;
            }
            v0_1.setNewInstance(v2_2);
            androidx.fragment.app.FragmentActivity v2_5 = kotlin.Result.constructor-impl(kotlin.Unit.INSTANCE);
            if (kotlin.Result.exceptionOrNull-impl(v2_5) != null) {
                this.requireActivity().finish();
            }
            return;
        } else {
            this.requireActivity().finish();
            return;
        }
    }

    public final void B()
    {
        android.widget.ImageView v0_11 = this.u().clTitle.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_11, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        android.widget.ImageView v0_16 = ((androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) v0_11);
        v0_16.setMargins(0, com.yunke.common.utils.b0.e("key_notch_height", 0), 0, 0);
        this.u().clTitle.setLayoutParams(v0_16);
        if ((!com.yunke.helper.j.c().h()) || (com.yunke.login.l0.A().x())) {
            this.u().ivBanner.setVisibility(8);
            return;
        } else {
            if (new java.util.Date().getTime() <= 1633147199000) {
                this.u().ivBanner.setVisibility(0);
                return;
            } else {
                this.u().ivBanner.setVisibility(8);
                return;
            }
        }
    }

    public final void H(int p5)
    {
        com.lxj.xpopup.XPopup$Builder v0_1 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
        android.content.Context v2 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireContext()");
        v0_1.r(new com.yunke.helper.dialog.AiPointReminderDialog(v2, p5).a0(new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$showAiDialog$1(this))).P();
        return;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        this.b = com.yunke.helper.ui.databinding.FragmentFunctionMenuNewBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = this.u().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.root");
        return v1_2;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.B();
        this.A();
        androidx.fragment.app.FragmentActivity v2_3 = com.yunke.common.utils.b0.h("KEY_NEW_FUNCTION_SETTING", "");
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "setting");
            this.z(v2_3);
            this.y();
            this.q();
            return;
        } else {
            this.requireActivity().finish();
            return;
        }
    }

    public final String v()
    {
        String v0_5 = com.yunke.common.utils.b0.h("key_enterprise_vip", "");
        if (v0_5 == null) {
            v0_5 = "";
        }
        if (v0_5.length() <= 0) {
            return "";
        } else {
            String v0_1 = new com.google.gson.Gson().fromJson(v0_5, new com.yunke.helper.ui.home.frag.FunctionMenuNewFragment$getConfig$type$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "Gson().fromJson(string, type)");
            String v0_4 = ((String) ((java.util.HashMap) v0_1).get("config"));
            if (v0_4 != null) {
                return v0_4;
            } else {
                return "";
            }
        }
    }
}
