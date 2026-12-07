package com.yunke.helper.ui.tree.adapter;
public final class TreeExpandableAdapter extends com.chad.library.adapter.base.BaseQuickAdapter {
    public static final int $stable = 8;
    private kotlin.jvm.functions.Function2 onExpandCollapseListener;
    private kotlin.jvm.functions.Function2 onSelectionChangeListener;

    static TreeExpandableAdapter()
    {
        return;
    }

    public TreeExpandableAdapter()
    {
        super(2131559736, 0, 2, 0);
        super.addChildClickViewIds(new int[] {2131362054, 2131363952, 2131363545}));
        return;
    }

    private static final void collapseAll$collapseRecursively(java.util.List p2)
    {
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v2_1.next());
            if (v0_3.v()) {
                v0_3.b();
                com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.collapseAll$collapseRecursively(v0_3.l());
            }
        }
        return;
    }

    private static final void expandAll$expandRecursively(java.util.List p2)
    {
        java.util.Iterator v2_1 = p2.iterator();
        while (v2_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v2_1.next());
            if ((v0_3.v()) && (v0_3.n())) {
                v0_3.k();
                com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.expandAll$expandRecursively(v0_3.l());
            }
        }
        return;
    }

    private static final void getSelectedDepartments$collectSelectedDepts(java.util.List p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            if ((v0_3.v()) && (v0_3.m().isChecked())) {
                p2.add(v0_3);
            }
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedDepartments$collectSelectedDepts(p2, v0_3.l());
        }
        return;
    }

    private static final void getSelectedNodes$collectSelectedNodes(java.util.List p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            if (v0_3.m().isChecked()) {
                p2.add(v0_3);
            }
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedNodes$collectSelectedNodes(p2, v0_3.l());
        }
        return;
    }

    private static final void getSelectedUsers$collectSelectedUsers(java.util.List p2, java.util.List p3)
    {
        java.util.Iterator v3_1 = p3.iterator();
        while (v3_1.hasNext()) {
            java.util.List v0_3 = ((com.yunke.helper.ui.tree.model.TreeNode) v3_1.next());
            if ((v0_3.x()) && (v0_3.m().isChecked())) {
                p2.add(v0_3);
            }
            com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedUsers$collectSelectedUsers(p2, v0_3.l());
        }
        return;
    }

    private static final void refreshTree$addVisibleNodes(java.util.Set p8, java.util.List p9, java.util.List p10, int p11)
    {
        java.util.Iterator v10_1 = p10.iterator();
        while (v10_1.hasNext()) {
            java.util.List v0_5 = ((com.yunke.helper.ui.tree.model.TreeNode) v10_1.next());
            if ((!v0_5.y()) || (p8.contains(v0_5.m().getId()))) {
                if (p8.contains(v0_5.m().getId())) {
                    String v3_1 = v0_5.m().getName();
                    java.util.List v0_2 = v0_5.m().getId();
                    StringBuilder v4_1 = new StringBuilder();
                    v4_1.append("跳过重复节点: ");
                    v4_1.append(v3_1);
                    v4_1.append(" (ID: ");
                    v4_1.append(v0_2);
                    v4_1.append(")");
                    com.yunke.repository.net.util.LogUtils.INSTANCE.error(v4_1.toString());
                }
            } else {
                p9.add(v0_5);
                int v1_9 = v0_5.m().getId();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "node.entity.id");
                p8.add(v1_9);
                String v3_5 = v0_5.m().getName();
                StringBuilder v4_2 = v0_5.w();
                String v5_2 = v0_5.l().size();
                StringBuilder v6_1 = new StringBuilder();
                v6_1.append("添加可见节点[Level");
                v6_1.append(p11);
                v6_1.append("]: ");
                v6_1.append(v3_5);
                v6_1.append(" (展开=");
                v6_1.append(v4_2);
                v6_1.append(", 子节点=");
                v6_1.append(v5_2);
                v6_1.append(")");
                com.yunke.repository.net.util.LogUtils.INSTANCE.error(v6_1.toString());
                if ((v0_5.w()) && (v0_5.n())) {
                    com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.refreshTree$addVisibleNodes(p8, p9, v0_5.l(), (p11 + 1));
                }
            }
        }
        return;
    }

    static synthetic void refreshTree$addVisibleNodes$default(java.util.Set p0, java.util.List p1, java.util.List p2, int p3, int p4, Object p5)
    {
        if ((p4 & 8) != 0) {
            p3 = 0;
        }
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.refreshTree$addVisibleNodes(p0, p1, p2, p3);
        return;
    }

    private final void setupLevelIndicator(com.chad.library.adapter.base.viewholder.BaseViewHolder p3, com.yunke.helper.ui.tree.model.TreeNode p4)
    {
        int v4_1 = p4.q();
        android.widget.LinearLayout v3_2 = ((android.widget.LinearLayout) p3.getView(2131363952));
        if (v4_1 == 0) {
            v3_2.setBackgroundColor(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100721));
            return;
        } else {
            if (v4_1 == 1) {
                v3_2.setBackgroundColor(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131099714));
                return;
            } else {
                v3_2.setBackgroundColor(androidx.core.content.ContextCompat.getColor(this.getContext(), 2131100721));
                return;
            }
        }
    }

    public final void collapseAll()
    {
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.collapseAll$collapseRecursively(this.getData());
        this.refreshTree();
        return;
    }

    public final void collapseNode(com.yunke.helper.ui.tree.model.TreeNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        if ((p3.v()) && (p3.w())) {
            p3.b();
            this.refreshTree();
            kotlin.jvm.functions.Function2 v0_1 = this.onExpandCollapseListener;
            if (v0_1 != null) {
                v0_1.invoke(p3, Boolean.FALSE);
            }
        }
        return;
    }

    protected void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p10, com.yunke.helper.ui.tree.model.TreeNode p11)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "item");
        com.yunke.common.net.entity.WxzTreeEntity v0_2 = p11.m();
        String v1_11 = ((androidx.constraintlayout.widget.ConstraintLayout) p10.getView(2131362055));
        boolean v2_0 = v1_11.getLayoutParams();
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_0, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        boolean v2_1 = ((android.widget.LinearLayout$LayoutParams) v2_0);
        v2_1.setMarginStart(p11.o(24));
        v1_11.setLayoutParams(v2_1);
        p10.setText(2131365595, v0_2.getName());
        android.widget.ImageView v5_1 = ((android.widget.ImageView) p10.getView(2131363452));
        if (!v0_2.isDept()) {
            int v3_3 = this.getContext();
            String v1_4 = v0_2.getHeadUrl();
            if (v1_4 == null) {
                v1_4 = "";
            }
            com.yunke.common.util.GlideUtils.a.w(v3_3, v1_4, v5_1, 1084227584, 1, 2131232627);
        } else {
            v5_1.setImageResource(2131231874);
        }
        String v1_8 = ((android.widget.ImageView) p10.getView(2131363545));
        if (!v0_2.isDept()) {
            v1_8.setVisibility(8);
        } else {
            v1_8.setVisibility(0);
            if ((!p11.w()) || (!p11.n())) {
                v1_8.setImageResource(2131231423);
            } else {
                v1_8.setImageResource(2131231422);
            }
        }
        android.widget.CheckBox v10_2 = ((android.widget.CheckBox) p10.getView(2131362054));
        v10_2.setVisibility(0);
        v10_2.setChecked(v0_2.isChecked());
        return;
    }

    public bridge synthetic void convert(com.chad.library.adapter.base.viewholder.BaseViewHolder p1, Object p2)
    {
        this.convert(p1, ((com.yunke.helper.ui.tree.model.TreeNode) p2));
        return;
    }

    public final void expandAll()
    {
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.expandAll$expandRecursively(this.getData());
        this.refreshTree();
        return;
    }

    public final void expandNode(com.yunke.helper.ui.tree.model.TreeNode p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "node");
        if ((p3.v()) && (!p3.w())) {
            kotlin.jvm.functions.Function2 v0_3 = this.onExpandCollapseListener;
            if (v0_3 != null) {
                v0_3.invoke(p3, Boolean.TRUE);
            }
        }
        return;
    }

    public final void expandNodeWithData(com.yunke.helper.ui.tree.model.TreeNode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        if ((p2.v()) && (p2.n())) {
            if (!p2.w()) {
                p2.k();
            }
            this.refreshTree();
        }
        return;
    }

    public final kotlin.jvm.functions.Function2 getOnExpandCollapseListener()
    {
        return this.onExpandCollapseListener;
    }

    public final kotlin.jvm.functions.Function2 getOnSelectionChangeListener()
    {
        return this.onSelectionChangeListener;
    }

    public final java.util.List getSelectedDepartments()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedDepartments$collectSelectedDepts(v0_1, this.getData());
        return v0_1;
    }

    public final java.util.List getSelectedNodes()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedNodes$collectSelectedNodes(v0_1, this.getData());
        return v0_1;
    }

    public final java.util.List getSelectedUsers()
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.getSelectedUsers$collectSelectedUsers(v0_1, this.getData());
        return v0_1;
    }

    public final void refreshTree()
    {
        com.yunke.repository.net.util.LogUtils v0_0 = com.yunke.repository.net.util.LogUtils.INSTANCE;
        v0_0.error("=== 适配器刷新开始 ===");
        String v1_27 = this.getData().size();
        StringBuilder v2_18 = new StringBuilder();
        v2_18.append("根数据数量: ");
        v2_18.append(v1_27);
        v0_0.error(v2_18.toString());
        com.yunke.repository.net.util.LogUtils v0_7 = this.getData();
        String v1_20 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_7, 10));
        com.yunke.repository.net.util.LogUtils v0_16 = v0_7.iterator();
        while (v0_16.hasNext()) {
            v1_20.add(((com.yunke.helper.ui.tree.model.TreeNode) v0_16.next()).m().getName());
        }
        String v3_23 = new StringBuilder();
        v3_23.append("根数据列表: ");
        v3_23.append(v1_20);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v3_23.toString());
        com.yunke.repository.net.util.LogUtils v0_19 = new java.util.LinkedHashMap();
        String v1_23 = v1_20.iterator();
        while (v1_23.hasNext()) {
            String v3_27 = v1_23.next();
            Object v4_3 = ((String) v3_27);
            java.util.List v5_13 = v0_19.get(v4_3);
            if (v5_13 == null) {
                v5_13 = new java.util.ArrayList();
                v0_19.put(v4_3, v5_13);
            }
            ((java.util.List) v5_13).add(v3_27);
        }
        String v1_26 = new java.util.LinkedHashMap();
        com.yunke.repository.net.util.LogUtils v0_21 = v0_19.entrySet().iterator();
        while (v0_21.hasNext()) {
            String v3_25 = ((java.util.Map$Entry) v0_21.next());
            if (((java.util.List) v3_25.getValue()).size() > 1) {
                v1_26.put(v3_25.getKey(), v3_25.getValue());
            }
        }
        if (!v1_26.isEmpty()) {
            String v3_36 = new StringBuilder();
            v3_36.append("根数据中发现重复: ");
            v3_36.append(v1_26);
            com.yunke.repository.net.util.LogUtils.INSTANCE.error(v3_36.toString());
            com.yunke.repository.net.util.LogUtils v0_24 = this.getData();
            String v1_30 = new java.util.ArrayList();
            com.yunke.repository.net.util.LogUtils v0_25 = v0_24.iterator();
            while (v0_25.hasNext()) {
                String v3_22 = v0_25.next();
                if (((com.yunke.helper.ui.tree.model.TreeNode) v3_22).r() == null) {
                    v1_30.add(v3_22);
                }
            }
            com.yunke.repository.net.util.LogUtils v0_27 = new java.util.HashSet();
            String v3_39 = new java.util.ArrayList();
            String v1_31 = v1_30.iterator();
            while (v1_31.hasNext()) {
                java.util.List v5_6 = v1_31.next();
                if (v0_27.add(((com.yunke.helper.ui.tree.model.TreeNode) v5_6).m().getId())) {
                    v3_39.add(v5_6);
                }
            }
            String v1_33 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_39, 10));
            java.util.List v5_19 = v3_39.iterator();
            while (v5_19.hasNext()) {
                v1_33.add(((com.yunke.helper.ui.tree.model.TreeNode) v5_19.next()).m().getName());
            }
            java.util.List v5_21 = new StringBuilder();
            v5_21.append("修复后的根节点: ");
            v5_21.append(v1_33);
            com.yunke.repository.net.util.LogUtils.INSTANCE.error(v5_21.toString());
            this.getData().clear();
            this.getData().addAll(v3_39);
        }
        String v6_1 = new java.util.ArrayList();
        java.util.List v5_1 = new java.util.LinkedHashSet();
        com.yunke.repository.net.util.LogUtils v0_3 = this.getData();
        java.util.ArrayList v7_1 = new java.util.ArrayList();
        com.yunke.repository.net.util.LogUtils v0_4 = v0_3.iterator();
        while (v0_4.hasNext()) {
            String v1_22 = v0_4.next();
            if (((com.yunke.helper.ui.tree.model.TreeNode) v1_22).r() == null) {
                v7_1.add(v1_22);
            }
        }
        com.yunke.repository.net.util.LogUtils v0_5 = com.yunke.repository.net.util.LogUtils.INSTANCE;
        String v1_2 = v7_1.size();
        String v3_1 = new StringBuilder();
        v3_1.append("处理的根节点数量: ");
        v3_1.append(v1_2);
        v0_5.error(v3_1.toString());
        String v1_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_1, 10));
        String v3_3 = v7_1.iterator();
        while (v3_3.hasNext()) {
            v1_6.add(((com.yunke.helper.ui.tree.model.TreeNode) v3_3.next()).m().getName());
        }
        String v3_5 = new StringBuilder();
        v3_5.append("处理的根节点列表: ");
        v3_5.append(v1_6);
        v0_5.error(v3_5.toString());
        com.yunke.helper.ui.tree.adapter.TreeExpandableAdapter.refreshTree$addVisibleNodes$default(v5_1, v6_1, v7_1, 0, 8, 0);
        String v1_8 = v6_1.size();
        String v3_7 = new StringBuilder();
        v3_7.append("计算出可见节点数量: ");
        v3_7.append(v1_8);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v3_7.toString());
        com.yunke.repository.net.util.LogUtils v0_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v6_1, 10));
        String v1_11 = v6_1.iterator();
        while (v1_11.hasNext()) {
            v0_9.add(((com.yunke.helper.ui.tree.model.TreeNode) v1_11.next()).m().getName());
        }
        StringBuilder v2_2 = new StringBuilder();
        v2_2.append("可见节点列表: ");
        v2_2.append(v0_9);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v2_2.toString());
        String v1_15 = new java.util.LinkedHashMap();
        com.yunke.repository.net.util.LogUtils v0_10 = v0_9.iterator();
        while (v0_10.hasNext()) {
            StringBuilder v2_12 = v0_10.next();
            String v3_16 = ((String) v2_12);
            java.util.List v5_3 = v1_15.get(v3_16);
            if (v5_3 == null) {
                v5_3 = new java.util.ArrayList();
                v1_15.put(v3_16, v5_3);
            }
            ((java.util.List) v5_3).add(v2_12);
        }
        com.yunke.repository.net.util.LogUtils v0_12 = new java.util.LinkedHashMap();
        String v1_17 = v1_15.entrySet().iterator();
        while (v1_17.hasNext()) {
            StringBuilder v2_10 = ((java.util.Map$Entry) v1_17.next());
            if (((java.util.List) v2_10.getValue()).size() > 1) {
                v0_12.put(v2_10.getKey(), v2_10.getValue());
            }
        }
        if (!v0_12.isEmpty()) {
            StringBuilder v2_8 = new StringBuilder();
            v2_8.append("发现重复节点: ");
            v2_8.append(v0_12);
            com.yunke.repository.net.util.LogUtils.INSTANCE.error(v2_8.toString());
        }
        this.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v6_1));
        com.yunke.repository.net.util.LogUtils.INSTANCE.error("=== 适配器刷新结束 ===");
        return;
    }

    public final void setOnExpandCollapseListener(kotlin.jvm.functions.Function2 p1)
    {
        this.onExpandCollapseListener = p1;
        return;
    }

    public final void setOnSelectionChangeListener(kotlin.jvm.functions.Function2 p1)
    {
        this.onSelectionChangeListener = p1;
        return;
    }

    public final void setTreeData(java.util.List p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "treeData");
        String v0_8 = com.yunke.repository.net.util.LogUtils.INSTANCE;
        v0_8.error("=== 设置树形数据 ===");
        StringBuilder v1_14 = this.getData().size();
        String v2_0 = new StringBuilder();
        v2_0.append("原根数据数量: ");
        v2_0.append(v1_14);
        v0_8.error(v2_0.toString());
        StringBuilder v1_9 = p7.size();
        String v2_12 = new StringBuilder();
        v2_12.append("新数据数量: ");
        v2_12.append(v1_9);
        v0_8.error(v2_12.toString());
        String v0_10 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(p7, 10));
        String v2_14 = p7.iterator();
        while (v2_14.hasNext()) {
            v0_10.add(((com.yunke.helper.ui.tree.model.TreeNode) v2_14.next()).m().getName());
        }
        String v3_10 = new StringBuilder();
        v3_10.append("新数据列表: ");
        v3_10.append(v0_10);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v3_10.toString());
        String v2_17 = new java.util.ArrayList();
        com.yunke.repository.net.util.LogUtils v7_11 = p7.iterator();
        while (v7_11.hasNext()) {
            String v3_3 = v7_11.next();
            if (((com.yunke.helper.ui.tree.model.TreeNode) v3_3).r() == null) {
                v2_17.add(v3_3);
            }
        }
        com.yunke.repository.net.util.LogUtils v7_13 = new java.util.HashSet();
        String v3_14 = new java.util.ArrayList();
        String v2_18 = v2_17.iterator();
        while (v2_18.hasNext()) {
            String v4_7 = v2_18.next();
            if (v7_13.add(((com.yunke.helper.ui.tree.model.TreeNode) v4_7).m().getId())) {
                v3_14.add(v4_7);
            }
        }
        com.yunke.repository.net.util.LogUtils v7_14 = com.yunke.repository.net.util.LogUtils.INSTANCE;
        String v2_19 = v3_14.size();
        String v4_14 = new StringBuilder();
        v4_14.append("过滤后的真正根节点数量: ");
        v4_14.append(v2_19);
        v7_14.error(v4_14.toString());
        String v2_22 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_14, 10));
        String v4_16 = v3_14.iterator();
        while (v4_16.hasNext()) {
            v2_22.add(((com.yunke.helper.ui.tree.model.TreeNode) v4_16.next()).m().getName());
        }
        String v4_18 = new StringBuilder();
        v4_18.append("过滤后的根节点列表: ");
        v4_18.append(v2_22);
        v7_14.error(v4_18.toString());
        com.yunke.repository.net.util.LogUtils v7_16 = new java.util.LinkedHashMap();
        String v0_11 = v0_10.iterator();
        while (v0_11.hasNext()) {
            String v2_10 = v0_11.next();
            String v4_6 = ((String) v2_10);
            int v5_1 = v7_16.get(v4_6);
            if (v5_1 == 0) {
                v5_1 = new java.util.ArrayList();
                v7_16.put(v4_6, v5_1);
            }
            ((java.util.List) v5_1).add(v2_10);
        }
        String v0_13 = new java.util.LinkedHashMap();
        com.yunke.repository.net.util.LogUtils v7_2 = v7_16.entrySet().iterator();
        while (v7_2.hasNext()) {
            String v2_8 = ((java.util.Map$Entry) v7_2.next());
            if (((java.util.List) v2_8.getValue()).size() > 1) {
                v0_13.put(v2_8.getKey(), v2_8.getValue());
            }
        }
        if (!v0_13.isEmpty()) {
            String v2_3 = new StringBuilder();
            v2_3.append("输入数据中发现重复根节点: ");
            v2_3.append(v0_13);
            com.yunke.repository.net.util.LogUtils.INSTANCE.error(v2_3.toString());
        }
        this.getData().clear();
        this.getData().addAll(v3_14);
        String v0_3 = this.getData().size();
        String v2_5 = new StringBuilder();
        v2_5.append("设置后根数据数量: ");
        v2_5.append(v0_3);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v2_5.toString());
        com.yunke.repository.net.util.LogUtils v7_8 = this.getData();
        String v0_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v7_8, 10));
        com.yunke.repository.net.util.LogUtils v7_9 = v7_8.iterator();
        while (v7_9.hasNext()) {
            v0_6.add(((com.yunke.helper.ui.tree.model.TreeNode) v7_9.next()).m().getName());
        }
        StringBuilder v1_4 = new StringBuilder();
        v1_4.append("最终根数据列表: ");
        v1_4.append(v0_6);
        com.yunke.repository.net.util.LogUtils.INSTANCE.error(v1_4.toString());
        this.refreshTree();
        return;
    }

    public final void toggleNode(com.yunke.helper.ui.tree.model.TreeNode p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "node");
        if (!p2.w()) {
            this.expandNode(p2);
            return;
        } else {
            this.collapseNode(p2);
            return;
        }
    }
}
