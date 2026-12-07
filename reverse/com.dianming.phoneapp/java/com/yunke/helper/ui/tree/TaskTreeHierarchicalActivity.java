package com.yunke.helper.ui.tree;
public final class TaskTreeHierarchicalActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int g = 8;
    private com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding a;
    private com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter b;
    private final kotlin.Lazy c;
    private boolean d;
    private final java.util.List e;
    private final java.util.Map f;

    static TaskTreeHierarchicalActivity()
    {
        return;
    }

    public TaskTreeHierarchicalActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel), new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$special$$inlined$viewModels$default$3(0, this));
        this.e = new java.util.ArrayList();
        this.f = new java.util.LinkedHashMap();
        return;
    }

    private final void A0(com.yunke.helper.ui.tree.model.TreeNode p6)
    {
        int v0_1 = p6.m().getId();
        retrofit2.Call v1_5 = com.yunke.util.LogUtils.a;
        StringBuilder v2_17 = p6.m().getName();
        String v3_0 = new StringBuilder();
        v3_0.append("为预选节点加载子数据: ");
        v3_0.append(v2_17);
        v3_0.append(" (ID: ");
        v3_0.append(v0_1);
        v3_0.append(")");
        v1_5.c(v3_0.toString());
        if (!this.f.containsKey(v0_1)) {
            com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(this.d).id(v0_1).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$loadChildrenDataForPreselection$1(p6, this, v0_1));
            return;
        } else {
            int v0_2 = this.f.get(v0_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            int v0_3 = ((java.util.List) v0_2);
            if (!v0_3.isEmpty()) {
                this.Z(p6, v0_3);
                if (p6.m().isChecked()) {
                    int v0_7 = p6.m().getName();
                    StringBuilder v2_16 = new StringBuilder();
                    v2_16.append("父节点已预选，应用级联选择（同步缓存）: ");
                    v2_16.append(v0_7);
                    v1_5.c(v2_16.toString());
                    this.I0(p6);
                }
                int v0_9 = this.b;
                if (v0_9 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v0_9 = 0;
                }
                v0_9.expandNodeWithData(p6);
                this.P0();
                this.M0();
            }
            return;
        }
    }

    private final void B0(com.yunke.helper.ui.tree.model.TreeNode p4)
    {
        java.util.List v0_1 = p4.m().getId();
        if (!this.f.containsKey(v0_1)) {
            com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(this.d).id(v0_1).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$loadChildrenDataSync$1(this, v0_1, p4));
            return;
        } else {
            java.util.List v0_2 = this.f.get(v0_1);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
            java.util.List v0_3 = ((java.util.List) v0_2);
            if (!v0_3.isEmpty()) {
                this.Z(p4, v0_3);
            }
            return;
        }
    }

    private final void C0()
    {
        this.t0().n(1);
        com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(this.d).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$loadRootData$1(this));
        return;
    }

    private final void D0(com.yunke.helper.ui.tree.model.TreeNode p4, java.util.Set p5)
    {
        java.util.Iterator v4_2 = p4.l().iterator();
        while (v4_2.hasNext()) {
            com.yunke.helper.ui.tree.model.TreeNode v0_0 = ((com.yunke.helper.ui.tree.model.TreeNode) v4_2.next());
            String v1_1 = v0_0.m().getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "child.entity.id");
            p5.add(v1_1);
            this.D0(v0_0, p5);
        }
        return;
    }

    private final boolean E0(com.yunke.helper.ui.tree.model.TreeNode p4, java.util.Set p5)
    {
        if (!p5.contains(p4.m().getId())) {
            java.util.Iterator v4_2 = p4.l();
            if ((v4_2 == null) || (!v4_2.isEmpty())) {
                java.util.Iterator v4_1 = v4_2.iterator();
                while (v4_1.hasNext()) {
                    if (this.E0(((com.yunke.helper.ui.tree.model.TreeNode) v4_1.next()), p5)) {
                        return 1;
                    }
                }
                return 0;
            } else {
                return 0;
            }
        } else {
            return 1;
        }
    }

    private final void F0(com.yunke.helper.ui.tree.model.TreeNode p2, java.util.List p3, java.util.Set p4)
    {
        if (!p4.contains(p2.m().getId())) {
            if ((!p2.m().isChecked()) || (!this.y0(p2))) {
                java.util.Iterator v2_2 = p2.l().iterator();
                while (v2_2.hasNext()) {
                    this.F0(((com.yunke.helper.ui.tree.model.TreeNode) v2_2.next()), p3, p4);
                }
            } else {
                p3.add(p2.m());
                String v3_2 = p2.m().getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "node.entity.id");
                p4.add(v3_2);
                this.D0(p2, p4);
                return;
            }
        }
        return;
    }

    private final void G0(com.yunke.helper.ui.tree.model.TreeNode p1)
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.H0(this, p1);
        return;
    }

    private static final void H0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p4, com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        java.util.Iterator v5_2 = p5.l().iterator();
        while (v5_2.hasNext()) {
            com.yunke.helper.ui.tree.model.TreeNode v0_0 = ((com.yunke.helper.ui.tree.model.TreeNode) v5_2.next());
            if (!v0_0.m().isChecked()) {
                v0_0.m().setChecked(1);
                p4.t0().o(1, v0_0.m());
            }
            if ((v0_0.v()) && (v0_0.n())) {
                com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.H0(p4, v0_0);
            }
        }
        return;
    }

    private final void I0(com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        com.yunke.util.LogUtils v0 = com.yunke.util.LogUtils.a;
        String v1_2 = p5.m().getName();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("为预选节点选择所有子项: ");
        v2_1.append(v1_2);
        v0.c(v2_1.toString());
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.J0(this, p5);
        v0.c("级联选择完成，手动刷新UI");
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.x0(p0, p1);
        return;
    }

    private static final void J0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p5, com.yunke.helper.ui.tree.model.TreeNode p6)
    {
        java.util.Iterator v6_2 = p6.l().iterator();
        while (v6_2.hasNext()) {
            com.yunke.helper.ui.tree.model.TreeNode v0_0 = ((com.yunke.helper.ui.tree.model.TreeNode) v6_2.next());
            if (v0_0.m().isChecked()) {
                String v2_1 = v0_0.m().getName();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("子项已选中，跳过: ");
                v3_1.append(v2_1);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
            } else {
                v0_0.m().setChecked(1);
                p5.t0().p(1, v0_0.m());
                String v2_5 = v0_0.m().getName();
                StringBuilder v3_4 = new StringBuilder();
                v3_4.append("预选级联选择: ");
                v3_4.append(v2_5);
                com.yunke.util.LogUtils.a.c(v3_4.toString());
            }
            if ((v0_0.v()) && (v0_0.n())) {
                com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.J0(p5, v0_0);
            }
        }
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, com.yunke.helper.ui.tree.model.TreeNode p1, java.util.List p2)
    {
        p0.Z(p1, p2);
        return;
    }

    private final boolean K0(com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        if (!p5.l().isEmpty()) {
            java.util.Iterator v5_2 = p5.l();
            if ((v5_2 == null) || (!v5_2.isEmpty())) {
                java.util.Iterator v5_1 = v5_2.iterator();
                while (v5_1.hasNext()) {
                    boolean v2_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v5_1.next());
                    if ((!v2_3.m().isChecked()) || (!this.y0(v2_3))) {
                        return 0;
                    }
                }
                return 1;
            } else {
                return 1;
            }
        } else {
            return 0;
        }
    }

    public static final synthetic void L(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, java.util.List p1)
    {
        p0.a0(p1);
        return;
    }

    private final void L0()
    {
        android.content.Intent v0_1 = new android.content.Intent();
        v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.t0().h()));
        v0_1.setClass(this, com.yunke.helper.ui.tree.TaskTreeSearchActivity);
        com.demon.core.DeMonActivityResult v1_1 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_1 != null) {
            v1_1.c(v0_1, 0, new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$startSearchActivity$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding M(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        return p0.a;
    }

    private final void M0()
    {
        int v0_2 = this.t0().f();
        com.lihang.ShadowLayout v1_3 = this.a;
        com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding v2 = 0;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        int v4;
        if (v0_2 <= 0) {
            v4 = 0;
        } else {
            v4 = 1;
        }
        v1_3.btnConfirm.setEnabled(v4);
        com.lihang.ShadowLayout v1_1 = this.a;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v0_1;
        if (v0_2 <= 0) {
            v0_1 = 1056964608;
        } else {
            v0_1 = 1065353216;
        }
        v2.btnConfirm.setAlpha(v0_1);
        return;
    }

    public static final synthetic java.util.Map N(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        return p0.f;
    }

    private final void N0()
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O0(this, this.e);
        int v0_1 = this.b;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    public static final synthetic com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter O(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        return p0.b;
    }

    private static final void O0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p5, java.util.List p6)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v6_1.next());
            com.yunke.common.net.entity.WxzTreeEntity v1_1 = v0_3.m().isChecked();
            boolean v2_0 = p5.t0();
            String v3_1 = v0_3.m().getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "node.entity.id");
            boolean v2_1 = v2_0.k(v3_1);
            if (v1_1 != v2_1) {
                v0_3.m().setChecked(v2_1);
            }
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.O0(p5, v0_3.l());
        }
        return;
    }

    public static final synthetic com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel P(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        return p0.t0();
    }

    private final void P0()
    {
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, com.yunke.helper.ui.tree.model.TreeNode p1, boolean p2)
    {
        p0.u0(p1, p2);
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, com.yunke.helper.ui.tree.model.TreeNode p1)
    {
        p0.z0(p1);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, com.yunke.helper.ui.tree.model.TreeNode p1)
    {
        p0.I0(p1);
        return;
    }

    public static final synthetic void T(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        p0.M0();
        return;
    }

    public static final synthetic void U(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        p0.N0();
        return;
    }

    public static final synthetic void V(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0)
    {
        p0.P0();
        return;
    }

    private final void W(com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        if ((!p5.v()) || (!p5.l().isEmpty())) {
            if (p5.n()) {
                String v1_1 = p5.m().getName();
                StringBuilder v2_1 = new StringBuilder();
                v2_1.append("预选节点已有子数据，直接应用级联选择: ");
                v2_1.append(v1_1);
                com.yunke.util.LogUtils.a.c(v2_1.toString());
                this.I0(p5);
            }
            return;
        } else {
            String v1_4 = p5.m().getName();
            StringBuilder v2_3 = new StringBuilder();
            v2_3.append("预选节点需要加载子数据: ");
            v2_3.append(v1_4);
            com.yunke.util.LogUtils.a.c(v2_3.toString());
            this.A0(p5);
            return;
        }
    }

    private final void X()
    {
        com.yunke.util.LogUtils.a.c("开始应用预选级联逻辑（不自动展开）");
        java.util.Iterator v0_2 = this.e.iterator();
        while (v0_2.hasNext()) {
            String v1_2 = ((com.yunke.helper.ui.tree.model.TreeNode) v0_2.next());
            if (v1_2.m().isChecked()) {
                String v1_4 = v1_2.m().getName();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("预选节点标记为完整选择: ");
                v3_1.append(v1_4);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
            }
        }
        return;
    }

    private final void Y()
    {
        java.util.Set v0_3 = this.t0().h();
        java.util.List v1_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_3, 10));
        java.util.Set v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            v1_4.add(((com.yunke.common.net.entity.WxzTreeEntity) v0_1.next()).getId());
        }
        java.util.Set v0_2 = kotlin.collections.CollectionsKt.toSet(v1_4);
        if (!v0_2.isEmpty()) {
            String v2_1 = v0_2.size();
            StringBuilder v3_1 = new StringBuilder();
            v3_1.append("开始自动展开包含预选项目的节点，预选项目数: ");
            v3_1.append(v2_1);
            com.yunke.util.LogUtils.a.c(v3_1.toString());
            this.j0(this.e, v0_2);
        }
        return;
    }

    private final void Z(com.yunke.helper.ui.tree.model.TreeNode p16, java.util.List p17)
    {
        String v1_7 = p16.m().getName();
        String v2_24 = p16.m().getId();
        java.util.Set v3_17 = com.yunke.util.LogUtils.a;
        v3_17.c("=== 构建子树开始 ===");
        com.yunke.util.LogUtils v4_2 = new StringBuilder();
        v4_2.append("父节点: ");
        v4_2.append(v1_7);
        v4_2.append(" (ID: ");
        v4_2.append(v2_24);
        v4_2.append(")");
        v3_17.c(v4_2.toString());
        String v2_13 = p17.size();
        com.yunke.util.LogUtils v4_5 = new StringBuilder();
        v4_5.append("新数据数量: ");
        v4_5.append(v2_13);
        v3_17.c(v4_5.toString());
        String v2_16 = p16.l().size();
        com.yunke.util.LogUtils v4_7 = new StringBuilder();
        v4_7.append("现有子节点数量: ");
        v4_7.append(v2_16);
        v3_17.c(v4_7.toString());
        if (!p16.l().isEmpty()) {
            String v2_20 = p16.l();
            java.util.Set v3_11 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_20, 10));
            String v2_22 = v2_20.iterator();
            while (v2_22.hasNext()) {
                v3_11.add(((com.yunke.helper.ui.tree.model.TreeNode) v2_22.next()).m().getId());
            }
            String v2_23 = kotlin.collections.CollectionsKt.toSet(v3_11);
            java.util.Set v3_12 = p16.l();
            String v5_22 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_12, 10));
            java.util.Set v3_13 = v3_12.iterator();
            while (v3_13.hasNext()) {
                v5_22.add(((com.yunke.helper.ui.tree.model.TreeNode) v3_13.next()).m().getName());
            }
            java.util.Set v3_15 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p17, 10));
            String v6_12 = p17.iterator();
            while (v6_12.hasNext()) {
                v3_15.add(((com.yunke.common.net.entity.WxzTreeEntity) v6_12.next()).getId());
            }
            java.util.Set v3_16 = kotlin.collections.CollectionsKt.toSet(v3_15);
            String v6_14 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p17, 10));
            com.yunke.util.LogUtils v4_10 = p17.iterator();
            while (v4_10.hasNext()) {
                v6_14.add(((com.yunke.common.net.entity.WxzTreeEntity) v4_10.next()).getName());
            }
            com.yunke.util.LogUtils v4_11 = com.yunke.util.LogUtils.a;
            String v7_16 = new StringBuilder();
            v7_16.append("现有子节点: ");
            v7_16.append(v5_22);
            v4_11.c(v7_16.toString());
            String v5_2 = new StringBuilder();
            v5_2.append("新数据子节点: ");
            v5_2.append(v6_14);
            v4_11.c(v5_2.toString());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_23, v3_16)) {
                v4_11.c("数据不同，需要重新构建");
                String v5_7 = new StringBuilder();
                v5_7.append("现有IDs: ");
                v5_7.append(v2_23);
                v4_11.c(v5_7.toString());
                String v2_2 = new StringBuilder();
                v2_2.append("新数据IDs: ");
                v2_2.append(v3_16);
                v4_11.c(v2_2.toString());
            } else {
                v4_11.c("数据完全相同，跳过重复构建");
                v4_11.c("=== 构建子树结束（跳过）===");
                return;
            }
        }
        com.yunke.util.LogUtils.a.c("清空现有子节点，开始重新构建");
        p16.l().clear();
        String v0_1 = p17.iterator();
        String v2_6 = 0;
        while (v0_1.hasNext()) {
            java.util.Set v3_4 = v0_1.next();
            com.yunke.util.LogUtils v4_3 = (v2_6 + 1);
            if (v2_6 < null) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            String v6_2 = ((com.yunke.common.net.entity.WxzTreeEntity) v3_4);
            String v5_11 = new com.yunke.helper.ui.tree.model.TreeNode(v6_2, (p16.q() + 1), 0, 0, 0, 0, 60, 0);
            java.util.Set v3_6 = this.t0();
            String v7_2 = v6_2.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "entity.id");
            if (v3_6.k(v7_2)) {
                v6_2.setChecked(1);
                String v7_3 = v6_2.getName();
                String v8_4 = new StringBuilder();
                v8_4.append("子节点预选: ");
                v8_4.append(v7_3);
                v8_4.append(" 已选中");
                com.yunke.util.LogUtils.a.c(v8_4.toString());
            }
            String v6_4;
            p16.a(v5_11);
            String v7_6 = v6_2.getName();
            if (!v6_2.isDept()) {
                v6_4 = "用户";
            } else {
                v6_4 = "部门";
            }
            String v8_6 = new StringBuilder();
            v8_6.append("添加子节点[");
            v8_6.append(v2_6);
            v8_6.append("]: ");
            v8_6.append(v7_6);
            v8_6.append(" (");
            v8_6.append(v6_4);
            v8_6.append(")");
            com.yunke.util.LogUtils.a.c(v8_6.toString());
            v2_6 = v4_3;
        }
        String v0_2 = com.yunke.util.LogUtils.a;
        String v1_1 = p16.l().size();
        String v2_8 = new StringBuilder();
        v2_8.append("构建完成，最终子节点数量: ");
        v2_8.append(v1_1);
        v0_2.c(v2_8.toString());
        v0_2.c("=== 构建子树结束 ===");
        this.M0();
        return;
    }

    private final void a0(java.util.List p11)
    {
        this.e.clear();
        int v11_3 = p11.iterator();
        while (v11_3.hasNext()) {
            String v2_1 = ((com.yunke.common.net.entity.WxzTreeEntity) v11_3.next());
            com.yunke.helper.ui.tree.model.TreeNode v1_1 = new com.yunke.helper.ui.tree.model.TreeNode(v2_1, 0, 0, 0, 0, 0, 60, 0);
            java.util.List v0_3 = this.t0();
            StringBuilder v3_1 = v2_1.getId();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
            if (v0_3.k(v3_1)) {
                v2_1.setChecked(1);
                String v2_2 = v2_1.getName();
                StringBuilder v3_3 = new StringBuilder();
                v3_3.append("根级预选: ");
                v3_3.append(v2_2);
                v3_3.append(" 已选中");
                com.yunke.util.LogUtils.a.c(v3_3.toString());
            }
            this.e.add(v1_1);
        }
        this.X();
        int v11_2 = this.b;
        if (v11_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v11_2 = 0;
        }
        v11_2.setTreeData(this.e);
        this.P0();
        this.M0();
        return;
    }

    private final void b0(com.yunke.helper.ui.tree.model.TreeNode p4)
    {
        com.yunke.helper.ui.tree.model.TreeNode v4_1 = p4.r();
        if ((v4_1 != null) && ((this.K0(v4_1)) && (!v4_1.m().isChecked()))) {
            v4_1.m().setChecked(1);
            this.t0().o(1, v4_1.m());
            this.b0(v4_1);
        }
        return;
    }

    private final kotlin.Pair c0(java.util.List p3)
    {
        Integer v0_1 = new kotlin.jvm.internal.Ref$IntRef();
        Integer v1_2 = new kotlin.jvm.internal.Ref$IntRef();
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.d0(v0_1, v1_2, p3);
        return new kotlin.Pair(Integer.valueOf(v0_1.element), Integer.valueOf(v1_2.element));
    }

    private static final void d0(kotlin.jvm.internal.Ref$IntRef p2, kotlin.jvm.internal.Ref$IntRef p3, java.util.List p4)
    {
        java.util.Iterator v4_1 = p4.iterator();
        while (v4_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v4_1.next());
            if (!v0_3.v()) {
                p3.element = (p3.element + 1);
            } else {
                p2.element = (p2.element + 1);
            }
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.d0(p2, p3, v0_3.l());
        }
        return;
    }

    private final void e0(com.yunke.helper.ui.tree.model.TreeNode p1)
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.f0(this, p1);
        return;
    }

    private static final void f0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p4, com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        java.util.Iterator v5_2 = p5.l().iterator();
        while (v5_2.hasNext()) {
            com.yunke.helper.ui.tree.model.TreeNode v0_0 = ((com.yunke.helper.ui.tree.model.TreeNode) v5_2.next());
            if (v0_0.m().isChecked()) {
                v0_0.m().setChecked(0);
                p4.t0().o(0, v0_0.m());
            }
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.f0(p4, v0_0);
        }
        return;
    }

    private final void g0(com.yunke.helper.ui.tree.model.TreeNode p4)
    {
        com.yunke.helper.ui.tree.model.TreeNode v4_1 = p4.r();
        while (v4_1 != null) {
            if ((v4_1.m().isChecked()) && (!this.K0(v4_1))) {
                v4_1.m().setChecked(0);
                this.t0().o(0, v4_1.m());
            }
            v4_1 = v4_1.r();
        }
        return;
    }

    private final void h0()
    {
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.i0(this, this.e);
        return;
    }

    private static final void i0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            if (v0_3.v()) {
                if (!v0_3.l().isEmpty()) {
                    int v1_3 = p2.b;
                    if (v1_3 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_3 = 0;
                    }
                    v1_3.expandNodeWithData(v0_3);
                    com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.i0(p2, v0_3.l());
                } else {
                    p2 = p2.z0(v0_3);
                }
            }
        }
        return;
    }

    private final void initLiveData()
    {
        this.t0().g().observe(this, new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initLiveData$1(this)));
        this.t0().j().observe(this, new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initLiveData$2(this)));
        return;
    }

    private final void j0(java.util.List p6, java.util.Set p7)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v6_1.next());
            if ((this.E0(v0_3, p7)) && (v0_3.v())) {
                String v2_1 = v0_3.m().getName();
                StringBuilder v3_1 = new StringBuilder();
                v3_1.append("展开节点: ");
                v3_1.append(v2_1);
                com.yunke.util.LogUtils.a.c(v3_1.toString());
                if (!v0_3.l().isEmpty()) {
                    int v1_5 = this.b;
                    if (v1_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        v1_5 = 0;
                    }
                    v1_5.expandNodeWithData(v0_3);
                    this.j0(v0_3.l(), p7);
                } else {
                    this.z0(v0_3);
                }
            }
        }
        return;
    }

    private final java.util.List k0(java.util.List p2)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.l0(v0_1, p2);
        return v0_1;
    }

    private static final void l0(java.util.List p1, java.util.List p2)
    {
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v2_1.next());
            p1.add(v0_3);
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.l0(p1, v0_3.l());
        }
        return;
    }

    private final java.util.List m0(java.util.List p2)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.n0(v0_1, p2);
        return v0_1;
    }

    private static final void n0(java.util.List p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            if (v0_3.x()) {
                p2.add(v0_3);
            }
            com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.n0(p2, v0_3.l());
        }
        return;
    }

    private final int o0(com.yunke.common.net.entity.WxzTreeEntity p3)
    {
        java.util.List v0 = this.e;
        int v3_2 = p3.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "entity.id");
        int v3_3 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.p0(v0, v3_2, 0);
        if (v3_3 == 0) {
            return 0;
        } else {
            return v3_3.intValue();
        }
    }

    private static final Integer p0(java.util.List p2, String p3, int p4)
    {
        Integer v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            Integer v0_4 = ((com.yunke.helper.ui.tree.model.TreeNode) v2_1.next());
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_4.m().getId(), p3)) {
                Integer v0_1 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.p0(v0_4.l(), p3, (p4 + 1));
                if (v0_1 != null) {
                    return v0_1;
                }
            } else {
                return Integer.valueOf(p4);
            }
        }
        return 0;
    }

    private final String q0(com.yunke.common.net.entity.WxzTreeEntity p3)
    {
        java.util.List v0 = this.e;
        String v3_1 = p3.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "entity.id");
        return com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.r0(v0, v3_1);
    }

    private static final String r0(java.util.List p3, String p4)
    {
        String v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            String v0_4 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            java.util.Iterator v1_1 = v0_4.l().iterator();
            while (v1_1.hasNext()) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.ui.tree.model.TreeNode) v1_1.next()).m().getId(), p4)) {
                    return v0_4.m().getId();
                }
            }
            String v0_1 = com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity.r0(v0_4.l(), p4);
            if (v0_1 != null) {
                return v0_1;
            }
        }
        return 0;
    }

    private final java.util.List s0()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.LinkedHashSet v1_1 = new java.util.LinkedHashSet();
        java.util.Iterator v2_1 = this.e.iterator();
        while (v2_1.hasNext()) {
            this.F0(((com.yunke.helper.ui.tree.model.TreeNode) v2_1.next()), v0_1, v1_1);
        }
        return v0_1;
    }

    private final com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel t0()
    {
        return ((com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel) this.c.getValue());
    }

    private final void u0(com.yunke.helper.ui.tree.model.TreeNode p3, boolean p4)
    {
        if (p4 == null) {
            p3.m().setChecked(0);
            this.t0().o(0, p3.m());
            this.e0(p3);
            this.g0(p3);
        } else {
            p3.m().setChecked(1);
            this.t0().o(1, p3.m());
            this.G0(p3);
            this.b0(p3);
        }
        this.P0();
        return;
    }

    private final void v0()
    {
        this.b = new com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter();
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_5 = this.a;
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_3 = v0_2.recyclerView;
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$2 v1_0 = this.b;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v1_0 = 0;
        }
        v0_3.setAdapter(v1_0);
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_4 = this.b;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_4 = 0;
        }
        v0_4.setOnSelectionChangeListener(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$1(this));
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_6 = this.b;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_6 = 0;
        }
        v0_6.setOnExpandCollapseListener(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$2(this));
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3 v0_7 = this.b;
        if (v0_7 != null) {
            v2 = v0_7;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2.setOnItemChildClickListener(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initRecyclerView$3(this));
        return;
    }

    private final void w0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initTitle$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.a(this, "组织架构");
        com.yunke.view.TitlebarUI v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setTitleClickListener(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initTitle$1(this));
        return;
    }

    private static final void x0(com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.L0();
        return;
    }

    private final boolean y0(com.yunke.helper.ui.tree.model.TreeNode p5)
    {
        if (p5.m().isChecked()) {
            if ((!p5.x()) && (!p5.l().isEmpty())) {
                java.util.Iterator v5_1 = p5.l();
                if ((v5_1 == null) || (!v5_1.isEmpty())) {
                    java.util.Iterator v5_2 = v5_1.iterator();
                    while (v5_2.hasNext()) {
                        boolean v0_6 = ((com.yunke.helper.ui.tree.model.TreeNode) v5_2.next());
                        if ((!v0_6.m().isChecked()) || (!this.y0(v0_6))) {
                            return 0;
                        }
                    }
                } else {
                    return 1;
                }
            }
            return 1;
        } else {
            return 0;
        }
    }

    private final void z0(com.yunke.helper.ui.tree.model.TreeNode p8)
    {
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_5 = p8.m().getId();
        retrofit2.Call v1_4 = com.yunke.util.LogUtils.a;
        StringBuilder v2_21 = p8.m().getName();
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v3_0 = new StringBuilder();
        v3_0.append("开始加载子数据: ");
        v3_0.append(v2_21);
        v3_0.append(" (ID: ");
        v3_0.append(v0_5);
        v3_0.append(")");
        v1_4.c(v3_0.toString());
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v3_1 = 0;
        if (!p8.n()) {
            if (!this.f.containsKey(v0_5)) {
                com.yunke.common.net.d.C().i(new com.yunke.common.net.request.WxzTreeBody().showUser(this.d).id(v0_5).onlyUseAuth(1).productIds(kotlin.collections.CollectionsKt.listOf("wxz"))).enqueue(new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$loadChildrenData$1(p8, this, v0_5));
                return;
            } else {
                com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_6 = this.f.get(v0_5);
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
                com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_7 = ((java.util.List) v0_6);
                StringBuilder v2_17 = v0_7.size();
                String v5_2 = new StringBuilder();
                v5_2.append("使用缓存数据: ");
                v5_2.append(v2_17);
                v5_2.append(" 个子项");
                v1_4.c(v5_2.toString());
                if (v0_7.isEmpty()) {
                    com.yunke.common.util.a.b(this, "该部门下暂无数据");
                    return;
                } else {
                    this.Z(p8, v0_7);
                    if (p8.m().isChecked()) {
                        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_11 = p8.m().getName();
                        StringBuilder v2_23 = new StringBuilder();
                        v2_23.append("父节点已预选，应用级联选择（缓存）: ");
                        v2_23.append(v0_11);
                        v1_4.c(v2_23.toString());
                        this.I0(p8);
                    }
                    com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_13 = this.b;
                    if (v0_13 != null) {
                        v3_1 = v0_13;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    v3_1.expandNodeWithData(p8);
                    this.P0();
                    this.M0();
                    return;
                }
            }
        } else {
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_2 = p8.m().getName();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("节点已有子数据，直接展开: ");
            v2_1.append(v0_2);
            v1_4.c(v2_1.toString());
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter v0_4 = this.b;
            if (v0_4 != null) {
                v3_1 = v0_4;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3_1.expandNodeWithData(p8);
            this.P0();
            this.M0();
            return;
        }
    }

    protected void initView()
    {
        com.yunke.util.LogUtils v0_0 = this.getIntent();
        com.yunke.helper.ui.tree.c v1_0 = 0;
        if (v0_0 != null) {
            this.d = v0_0.getBooleanExtra("showUser", 0);
            com.yunke.util.LogUtils v0_1 = v0_0.getStringExtra("data");
            if (v0_1 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "it");
                if (v0_1.length() <= 0) {
                    v0_1 = 0;
                }
                if (v0_1 != null) {
                    com.yunke.util.LogUtils v0_2 = new com.google.gson.Gson().fromJson(v0_1, new com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity$initView$1$2$type$1().getType());
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "Gson().fromJson(json, type)");
                    com.yunke.util.LogUtils v0_3 = ((java.util.List) v0_2);
                    com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel v3_3 = v0_3.size();
                    int v4_4 = new StringBuilder();
                    v4_4.append("预选数据: ");
                    v4_4.append(v3_3);
                    v4_4.append(" 个项目");
                    com.yunke.util.LogUtils.a.c(v4_4.toString());
                    com.yunke.util.LogUtils v0_4 = v0_3.iterator();
                    while (v0_4.hasNext()) {
                        String v5_2;
                        String v2_15 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_4.next());
                        int v4_6 = v2_15.getName();
                        if (!v2_15.isDept()) {
                            v5_2 = "用户";
                        } else {
                            v5_2 = "部门";
                        }
                        StringBuilder v6_1 = new StringBuilder();
                        v6_1.append("预选项目: ");
                        v6_1.append(v4_6);
                        v6_1.append(" (");
                        v6_1.append(v5_2);
                        v6_1.append(")");
                        com.yunke.util.LogUtils.a.c(v6_1.toString());
                        this.t0().o(1, v2_15);
                    }
                    String v2_10 = this.t0().f();
                    com.yunke.helper.ui.tree.viewModel.TaskTreeHierarchicalViewModel v3_8 = new StringBuilder();
                    v3_8.append("预选完成，ViewModel中选择数量: ");
                    v3_8.append(v2_10);
                    com.yunke.util.LogUtils.a.c(v3_8.toString());
                }
            }
        }
        this.w0();
        this.v0();
        this.initLiveData();
        this.C0();
        com.yunke.util.LogUtils v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.btnConfirm.setOnClickListener(this);
        com.yunke.util.LogUtils v0_8 = this.a;
        if (v0_8 != null) {
            v1_0 = v0_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.slSearch.setOnClickListener(new com.yunke.helper.ui.tree.c(this));
        return;
    }

    public void onClick(android.view.View p7)
    {
        String v7_2;
        String v0_0 = 0;
        if (p7 == null) {
            v7_2 = 0;
        } else {
            v7_2 = Integer.valueOf(p7.getId());
        }
        String v1_9 = this.a;
        if (v1_9 != null) {
            v0_0 = v1_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        String v0_2 = v0_0.btnConfirm.getId();
        if ((v7_2 != null) && (v7_2.intValue() == v0_2)) {
            String v7_3 = this.s0();
            String v1_1 = v7_3.size();
            com.yunke.util.LogUtils v2_1 = new StringBuilder();
            v2_1.append("智能选择结果: ");
            v2_1.append(v1_1);
            v2_1.append(" 个项目");
            com.yunke.util.LogUtils.a.c(v2_1.toString());
            String v0_4 = v7_3.iterator();
            while (v0_4.hasNext()) {
                String v1_8;
                String v1_6 = ((com.yunke.common.net.entity.WxzTreeEntity) v0_4.next());
                String v3_1 = v1_6.getName();
                if (!v1_6.isDept()) {
                    v1_8 = "用户";
                } else {
                    v1_8 = "部门";
                }
                StringBuilder v4_1 = new StringBuilder();
                v4_1.append("返回项目: ");
                v4_1.append(v3_1);
                v4_1.append(" (");
                v4_1.append(v1_8);
                v4_1.append(")");
                com.yunke.util.LogUtils.a.c(v4_1.toString());
            }
            if (v7_3.isEmpty()) {
                com.yunke.common.util.a.b(this, "请至少选择一个项目");
            } else {
                com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("data", com.yunke.util.GsonUtils.a.d(v7_3))}));
                return;
            }
        }
        return;
    }

    protected void refresh()
    {
        this.f.clear();
        this.C0();
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityTaskTreeHierarchicalBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.from(this))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
