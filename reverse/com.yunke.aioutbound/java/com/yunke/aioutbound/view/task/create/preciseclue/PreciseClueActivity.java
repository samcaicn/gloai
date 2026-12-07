package com.yunke.aioutbound.view.task.create.preciseclue;
public final class PreciseClueActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    private static final wd3 Companion = None;
    public static final int REQUEST_AREA_SELECT = 1001;
    private final java.util.Map advancedAdapters;
    private final java.util.Map advancedMultiMap;
    private com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter areaAdapter;
    private final java.util.Map basicAdapters;
    private final java.util.List flatLevel1SceneIds;
    private final java.util.List flatLevel2Scenes;
    private String industryId;
    private com.yunke.aioutbound.dialog.DataListDialog sceneDialog;
    private final java.util.List sceneList;
    private final java.util.List selectedAreas;
    private String selectedLevel1SceneId;
    private com.yunke.module_api.bean.Level2Scene selectedScene;

    static PreciseClueActivity()
    {
        com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.Companion = new wd3();
        return;
    }

    public PreciseClueActivity()
    {
        this.basicAdapters = new java.util.LinkedHashMap();
        this.advancedAdapters = new java.util.LinkedHashMap();
        this.sceneList = new java.util.ArrayList();
        this.flatLevel2Scenes = new java.util.ArrayList();
        this.flatLevel1SceneIds = new java.util.ArrayList();
        this.selectedAreas = new java.util.ArrayList();
        this.advancedMultiMap = new java.util.LinkedHashMap();
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter access$getAreaAdapter$p(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return p0.areaAdapter;
    }

    public static final synthetic java.util.List access$getSelectedAreas$p(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return p0.selectedAreas;
    }

    public static final synthetic void access$handleBasicInfoSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p1, int p2, com.yunke.aioutbound.bean.PreciseClueTagBean p3, boolean p4)
    {
        p0.handleBasicInfoSelect(p1, p2, p3, p4);
        return;
    }

    public static final synthetic void access$handleMultiSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p1, int p2, com.yunke.aioutbound.bean.PreciseClueTagBean p3)
    {
        p0.handleMultiSelect(p1, p2, p3);
        return;
    }

    public static final synthetic void access$handleSingleSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p1, int p2, com.yunke.aioutbound.bean.PreciseClueTagBean p3)
    {
        p0.handleSingleSelect(p1, p2, p3);
        return;
    }

    public static final synthetic void access$selectScene(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, int p1, boolean p2)
    {
        p0.selectScene(p1, p2);
        return;
    }

    public static final synthetic void access$updateAreaVisibility(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        p0.updateAreaVisibility();
        return;
    }

    private final String getBasicInfoTitle(String p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "gender")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "age")) {
                return p2;
            } else {
                String v1_1 = this.getString(com.yunke.lib_common.R$string.age_range);
                v1_1.getClass();
                return v1_1;
            }
        } else {
            String v1_2 = this.getString(com.yunke.lib_common.R$string.gender);
            v1_2.getClass();
            return v1_2;
        }
    }

    private final String getBasicOptionDisplayName(String p3)
    {
        boolean v0_0 = p3.hashCode();
        if (v0_0 == 70) {
            if (p3.equals("F")) {
                return "女";
            }
        } else {
            if (v0_0 == 77) {
                if (p3.equals("M")) {
                    return "男";
                }
            } else {
                if ((v0_0 == 64897) && (p3.equals("ALL"))) {
                    String v2_4 = this.getString(com.yunke.lib_common.R$string.not_limited);
                    v2_4.getClass();
                    return v2_4;
                }
            }
        }
        return p3;
    }

    private final java.util.List getSelectedValues(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p4)
    {
        if (p4 != null) {
            java.util.ArrayList v3_2 = p4.getList();
            if (v3_2 != null) {
                java.util.ArrayList v3_4 = ((Iterable) v3_2);
                java.util.ArrayList v4_2 = new java.util.ArrayList();
                java.util.ArrayList v3_0 = v3_4.iterator();
                while (v3_0.hasNext()) {
                    int v0_3 = v3_0.next();
                    if (((com.yunke.aioutbound.bean.PreciseClueTagBean) v0_3).isSelected()) {
                        v4_2.add(v0_3);
                    }
                }
                java.util.ArrayList v3_1 = new java.util.ArrayList;
                v3_1(kotlin.collections.CollectionsKt.i(v4_2));
                int v0_2 = v4_2.size();
                int v1_0 = 0;
                while (v1_0 < v0_2) {
                    String v2_0 = v4_2.get(v1_0);
                    v1_0++;
                    v3_1.add(((com.yunke.aioutbound.bean.PreciseClueTagBean) v2_0).getId());
                }
                return v3_1;
            }
        }
        return kotlin.collections.CollectionsKt.emptyList();
    }

    private final void handleBasicInfoSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p5, int p6, com.yunke.aioutbound.bean.PreciseClueTagBean p7, boolean p8)
    {
        if (p5 != null) {
            int v4_2 = p5.getList();
            if (v4_2 != 0) {
                if ((p8 == null) || (!kotlin.jvm.internal.Intrinsics.areEqual(p7.getId(), "ALL"))) {
                    if (p8 == null) {
                        p7.setSelected((p7.isSelected() ^ 1));
                    } else {
                        p7.setSelected((p7.isSelected() ^ 1));
                        int v4_4 = ((Iterable) v4_2).iterator();
                        while (v4_4.hasNext()) {
                            com.yunke.aioutbound.bean.PreciseClueTagBean v6_4 = v4_4.next();
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.aioutbound.bean.PreciseClueTagBean) v6_4).getId(), "ALL")) {
                            }
                            com.yunke.aioutbound.bean.PreciseClueTagBean v6_5 = ((com.yunke.aioutbound.bean.PreciseClueTagBean) v6_4);
                            if (v6_5 != null) {
                                v6_5.setSelected(0);
                            }
                        }
                        v6_4 = 0;
                    }
                } else {
                    int v4_6 = ((Iterable) v4_2).iterator();
                    int v7_5 = 0;
                    while (v4_6.hasNext()) {
                        com.yunke.aioutbound.bean.PreciseClueTagBean v8_2 = v4_6.next();
                        int v0_1 = (v7_5 + 1);
                        if (v7_5 < 0) {
                            kotlin.collections.CollectionsKt.throwIndexOverflow();
                        }
                        int v7_6;
                        if (v7_5 != p6) {
                            v7_6 = 0;
                        } else {
                            v7_6 = 1;
                        }
                        ((com.yunke.aioutbound.bean.PreciseClueTagBean) v8_2).setSelected(v7_6);
                        v7_5 = v0_1;
                    }
                }
                p5.notifyDataSetChanged();
            }
        }
        return;
    }

    private final void handleMultiSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p1, int p2, com.yunke.aioutbound.bean.PreciseClueTagBean p3)
    {
        p3.setSelected((p3.isSelected() ^ 1));
        if (p1 != null) {
            p1.notifyDataSetChanged();
        }
        return;
    }

    private final void handleSingleSelect(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p4, int p5, com.yunke.aioutbound.bean.PreciseClueTagBean p6)
    {
        if (p4 != null) {
            java.util.Iterator v3_0 = p4.getList();
            if (v3_0 != null) {
                java.util.Iterator v3_2 = ((Iterable) v3_0).iterator();
                int v0_1 = 0;
                while (v3_2.hasNext()) {
                    com.yunke.aioutbound.bean.PreciseClueTagBean v1_1 = v3_2.next();
                    int v2 = (v0_1 + 1);
                    if (v0_1 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    int v0_0;
                    if (v0_1 != p5) {
                        v0_0 = 0;
                    } else {
                        v0_0 = 1;
                    }
                    ((com.yunke.aioutbound.bean.PreciseClueTagBean) v1_1).setSelected(v0_0);
                    v0_1 = v2;
                }
                p4.notifyDataSetChanged();
            }
        }
        return;
    }

    private final void initAreaAdapter()
    {
        int v0_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
        androidx.recyclerview.widget.RecyclerView v1_5 = new com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter();
        v1_5.a = new cs2(this, 24);
        this.areaAdapter = v1_5;
        androidx.recyclerview.widget.RecyclerView v1_1 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_1 != null) {
            androidx.recyclerview.widget.RecyclerView v1_2 = v1_1.rvArea;
            if (v1_2 != null) {
                v1_2.setLayoutManager(new com.yunke.aioutbound.view.task.create.preciseclue.SingleLineLayoutManager());
                v1_2.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v0_1, 0, v0_1, (v0_1 * 2)));
                v1_2.setAdapter(this.areaAdapter);
            }
        }
        return;
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setListener$lambda$2(p0);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setListener$lambda$3(p0);
    }

    public static synthetic kotlin.Unit n(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setListener$lambda$4(p0);
    }

    public static synthetic kotlin.Unit o(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, com.yunke.module_api.bean.PreciseClueBean p1)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    public static synthetic kotlin.Unit p(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setListener$lambda$0(p0);
    }

    public static synthetic kotlin.Unit q(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, com.yunke.module_api.bean.PreciseClueTaskBean p1)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    public static synthetic kotlin.Unit r(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        return com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.setListener$lambda$1(p0);
    }

    private final void renderAdvancedFilter(java.util.List p17)
    {
        android.widget.LinearLayout v1_1 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_1 != null) {
            android.widget.LinearLayout v1_2 = v1_1.llAdvancedFilter;
            if (v1_2 != null) {
                int v2_0;
                int v2_4 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
                if (v2_4 == 0) {
                    v2_0 = 0;
                } else {
                    v2_0 = v2_4.tvAdvancedTitle;
                }
                v1_2.removeAllViews();
                this.advancedAdapters.clear();
                this.advancedMultiMap.clear();
                if ((((java.util.Collection) p17) != null) && (!((java.util.Collection) p17).isEmpty())) {
                    int v4_4 = 0;
                    v1_2.setVisibility(0);
                    if (v2_0 != 0) {
                        v2_0.setVisibility(0);
                    }
                    int v2_2 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
                    java.util.Iterator v6_3 = ((Iterable) p17).iterator();
                    int v7_0 = 1;
                    while (v6_3.hasNext()) {
                        com.yunke.aioutbound.bean.PreciseClueTagBean v5_0;
                        com.yunke.module_api.bean.AdvancedFilterOption v8_2 = ((com.yunke.module_api.bean.AdvancedFilterOption) v6_3.next());
                        String v9 = v8_2.getKey();
                        if (v9 != null) {
                            android.view.View v10_2 = android.view.LayoutInflater.from(this.getContext()).inflate(ap3.item_precise_clue_filter_section, v1_2, v4_4);
                            int v11_3 = ((android.widget.TextView) v10_2.findViewById(jo3.tvFilterTitle));
                            boolean v12_0 = v8_2.getName();
                            if (!v12_0) {
                                v12_0 = "";
                            }
                            v11_3.setText(v12_0);
                            if (v7_0 != 0) {
                                int v7_2;
                                int v7_1 = v11_3.getParent();
                                if (!(v7_1 instanceof android.view.View)) {
                                    v7_2 = 0;
                                } else {
                                    v7_2 = ((android.view.View) v7_1);
                                }
                                if (v7_2 != 0) {
                                    int v11_6;
                                    int v11_5 = v7_2.getLayoutParams();
                                    if (!(v11_5 instanceof android.widget.LinearLayout$LayoutParams)) {
                                        v11_6 = 0;
                                    } else {
                                        v11_6 = ((android.widget.LinearLayout$LayoutParams) v11_5);
                                    }
                                    if (v11_6 != 0) {
                                        v11_6.topMargin = v4_4;
                                    }
                                    v7_2.setLayoutParams(v11_6);
                                }
                                v7_0 = v4_4;
                            }
                            boolean v12_4;
                            if (!kotlin.jvm.internal.Intrinsics.areEqual(v8_2.getRequired(), Boolean.TRUE)) {
                                v12_4 = 8;
                            } else {
                                v12_4 = v4_4;
                            }
                            int v13_1;
                            ((android.widget.TextView) v10_2.findViewById(jo3.tvFilterRequired)).setVisibility(v12_4);
                            int v11_12 = ((androidx.recyclerview.widget.RecyclerView) v10_2.findViewById(jo3.rvFilterTags));
                            boolean v12_6 = new com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter();
                            int v13_0 = v8_2.getMulti();
                            if (v13_0 == 0) {
                                v13_1 = v4_4;
                            } else {
                                v13_1 = v13_0.booleanValue();
                            }
                            java.util.List v15_1;
                            this.advancedMultiMap.put(v9, Boolean.valueOf(v13_1));
                            String v14_1 = v8_2.getOptions();
                            if (v14_1 == null) {
                                v15_1 = kotlin.collections.CollectionsKt.emptyList();
                            } else {
                                String v14_2 = ((Iterable) v14_1);
                                v15_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v14_2));
                                java.util.Map v3_1 = v14_2.iterator();
                                while (v3_1.hasNext()) {
                                    String v14_5 = ((String) v3_1.next());
                                    v15_1.add(new com.yunke.aioutbound.bean.PreciseClueTagBean(v14_5, v14_5, kotlin.jvm.internal.Intrinsics.areEqual(v14_5, v8_2.getDefault())));
                                }
                            }
                            v12_6.setOnItemClickListener(new kl0(v13_1, this, v12_6));
                            v11_12.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
                            v5_0 = 0;
                            v11_12.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v2_2, 0, v2_2, (v2_2 * 2)));
                            v11_12.setAdapter(v12_6);
                            v12_6.setList(v15_1);
                            this.advancedAdapters.put(v9, v12_6);
                            v1_2.addView(v10_2);
                        } else {
                            v5_0 = v4_4;
                        }
                        v4_4 = v5_0;
                    }
                } else {
                    v1_2.setVisibility(8);
                    if (v2_0 != 0) {
                        v2_0.setVisibility(8);
                    }
                }
            }
        }
        return;
    }

    private final void renderBasicInfo(java.util.Map p21)
    {
        android.widget.LinearLayout v1_1 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_1 != null) {
            android.widget.LinearLayout v1_2 = v1_1.llBasicInfo;
            if (v1_2 != null) {
                v1_2.removeAllViews();
                this.basicAdapters.clear();
                if (!p21.isEmpty()) {
                    v1_2.setVisibility(0);
                    int v3_1 = com.yunke.lib_common.util.DisplayUtil.dip2px(this.getContext(), 1090519040);
                    java.util.Iterator v4_2 = p21.entrySet().iterator();
                    int v5_0 = 1;
                    while (v4_2.hasNext()) {
                        java.util.Map v6_4 = ((java.util.Map$Entry) v4_2.next());
                        String v7_1 = ((String) v6_4.getKey());
                        java.util.Map v6_6 = ((java.util.List) v6_4.getValue());
                        android.view.View v8_2 = android.view.LayoutInflater.from(this.getContext()).inflate(ap3.item_precise_clue_filter_section, v1_2, 0);
                        android.view.ViewGroup$LayoutParams v9_3 = ((android.widget.TextView) v8_2.findViewById(jo3.tvFilterTitle));
                        v9_3.setText(this.getBasicInfoTitle(v7_1));
                        if (v5_0 != 0) {
                            int v5_2;
                            int v5_1 = v9_3.getParent();
                            android.widget.LinearLayout$LayoutParams v10_1 = 0;
                            if (!(v5_1 instanceof android.view.View)) {
                                v5_2 = 0;
                            } else {
                                v5_2 = ((android.view.View) v5_1);
                            }
                            if (v5_2 != 0) {
                                android.view.ViewGroup$LayoutParams v9_5 = v5_2.getLayoutParams();
                                if ((v9_5 instanceof android.widget.LinearLayout$LayoutParams)) {
                                    v10_1 = ((android.widget.LinearLayout$LayoutParams) v9_5);
                                }
                                if (v10_1 != null) {
                                    v10_1.topMargin = 0;
                                }
                                v5_2.setLayoutParams(v10_1);
                            }
                            v5_0 = 0;
                        }
                        ((android.widget.TextView) v8_2.findViewById(jo3.tvFilterRequired)).setVisibility(0);
                        android.view.ViewGroup$LayoutParams v9_11 = ((androidx.recyclerview.widget.RecyclerView) v8_2.findViewById(jo3.rvFilterTags));
                        android.widget.LinearLayout$LayoutParams v10_4 = new com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter();
                        boolean v11_3 = ((Iterable) v6_6);
                        java.util.ArrayList v12_1 = new java.util.ArrayList(kotlin.collections.CollectionsKt.i(v11_3));
                        boolean v11_4 = v11_3.iterator();
                        while (v11_4.hasNext()) {
                            String v15_1 = ((String) v11_4.next());
                            v12_1.add(new com.yunke.aioutbound.bean.PreciseClueTagBean(v15_1, this.getBasicOptionDisplayName(v15_1), 0, 4, 0));
                        }
                        v10_4.setOnItemClickListener(new qf(this, v10_4, v6_6, 12));
                        v9_11.setLayoutManager(new com.library.flowlayout.FlowLayoutManager());
                        v9_11.addItemDecoration(new com.yunke.lib_common.recycler.SpaceItemDecoration(v3_1, 0, v3_1, (v3_1 * 2)));
                        v9_11.setAdapter(v10_4);
                        v10_4.setList(v12_1);
                        this.basicAdapters.put(v7_1, v10_4);
                        v1_2.addView(v8_2);
                    }
                } else {
                    v1_2.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    private final void resetAdapterSelection(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter p3)
    {
        if (p3 != null) {
            java.util.Iterator v2_0 = p3.getList();
            if (v2_0 != null) {
                java.util.Iterator v2_2 = ((Iterable) v2_0).iterator();
                while (v2_2.hasNext()) {
                    ((com.yunke.aioutbound.bean.PreciseClueTagBean) v2_2.next()).setSelected(0);
                }
            }
        }
        if (p3 != null) {
            p3.notifyDataSetChanged();
        }
        return;
    }

    private final void resetAll()
    {
        java.util.List v2 = 0;
        if (this.sceneList.size() != 1) {
            this.selectedScene = 0;
            this.selectedLevel1SceneId = 0;
            java.util.Map v0_2 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_2 != null) {
                java.util.Map v0_3 = v0_2.tvSceneValue;
                if (v0_3 != null) {
                    v0_3.setText("");
                }
            }
            java.util.Map v0_7 = ((Iterable) this.sceneList).iterator();
            while (v0_7.hasNext()) {
                ((jz0) v0_7.next()).f(0);
            }
        } else {
            com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.selectScene$default(this, 0, 0, 2, 0);
        }
        this.selectedAreas.clear();
        java.util.Map v0_10 = this.areaAdapter;
        if (v0_10 != null) {
            v0_10.setList(this.selectedAreas);
        }
        this.updateAreaVisibility();
        java.util.Map v0_14 = ((Iterable) this.basicAdapters.values()).iterator();
        while (v0_14.hasNext()) {
            this.resetAdapterSelection(((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) v0_14.next()));
        }
        if (this.sceneList.size() != 1) {
            java.util.Map v0_20 = ((Iterable) this.advancedAdapters.values()).iterator();
            while (v0_20.hasNext()) {
                this.resetAdapterSelection(((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) v0_20.next()));
            }
            java.util.Map v0_22 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_22 != null) {
                java.util.Map v0_23 = v0_22.llAdvancedFilter;
                if (v0_23 != null) {
                    v0_23.removeAllViews();
                    v0_23.setVisibility(8);
                }
            }
            java.util.Map v0_25 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_25 != null) {
                java.util.Map v0_26 = v0_25.tvAdvancedTitle;
                if (v0_26 != null) {
                    v0_26.setVisibility(8);
                }
            }
            this.advancedAdapters.clear();
            this.advancedMultiMap.clear();
            return;
        } else {
            java.util.Map v0_28 = this.selectedScene;
            if (v0_28 != null) {
                v2 = v0_28.getAdvancedFilterOption();
            }
            this.renderAdvancedFilter(v2);
            return;
        }
    }

    private final void savePreciseClue()
    {
        if (this.selectedScene != null) {
            if (!this.selectedAreas.isEmpty()) {
                int v0_1 = this.basicAdapters.entrySet().iterator();
                while (v0_1.hasNext()) {
                    yd3 v1_17 = ((java.util.Map$Entry) v0_1.next());
                    if (this.getSelectedValues(((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) v1_17.getValue())).isEmpty()) {
                        int v0_9 = this.getBasicInfoTitle(((String) v1_17.getKey()));
                        yd3 v1_23 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
                        if (v1_23 != null) {
                            yd3 v1_24 = v1_23.getToastLd();
                            if (v1_24 != null) {
                                v1_24.postValue(this.getString(com.yunke.lib_common.R$string.please_select_required_tag, new Object[] {v0_9})));
                                return;
                            }
                        }
                    }
                }
                int v0_2 = this.selectedScene;
                if (v0_2 != 0) {
                    int v0_3 = v0_2.getAdvancedFilterOption();
                    if (v0_3 != 0) {
                        int v0_10 = ((Iterable) v0_3).iterator();
                        while (v0_10.hasNext()) {
                            yd3 v1_13 = ((com.yunke.module_api.bean.AdvancedFilterOption) v0_10.next());
                            String v2_2 = v1_13.getKey();
                            if ((v2_2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v1_13.getRequired(), Boolean.TRUE))) {
                                int v3_9 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) this.advancedAdapters.get(v2_2));
                                if ((v3_9 != 0) && (this.getSelectedValues(v3_9).isEmpty())) {
                                    int v0_5 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
                                    if (v0_5 == 0) {
                                        return;
                                    } else {
                                        int v0_6 = v0_5.getToastLd();
                                        if (v0_6 == 0) {
                                            return;
                                        } else {
                                            yd3 v1_14 = v1_13.getName();
                                            if (v1_14 != null) {
                                                v2_2 = v1_14;
                                            }
                                            v0_6.postValue(this.getString(com.yunke.lib_common.R$string.please_select_required_tag, new Object[] {v2_2})));
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                java.util.LinkedHashMap v8_1 = new java.util.LinkedHashMap();
                int v0_20 = this.basicAdapters.entrySet().iterator();
                while (v0_20.hasNext()) {
                    yd3 v1_8 = ((java.util.Map$Entry) v0_20.next());
                    String v2_1 = ((String) v1_8.getKey());
                    yd3 v1_11 = this.getSelectedValues(((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) v1_8.getValue()));
                    if (!((java.util.Collection) v1_11).isEmpty()) {
                        v8_1.put(v2_1, v1_11);
                    }
                }
                String v2_7 = new java.util.ArrayList();
                int v0_21 = this.selectedScene;
                if (v0_21 == 0) {
                    kotlin.collections.MapsKt.emptyMap();
                } else {
                    int v0_23 = v0_21.getAdvancedFilterOption();
                    if (v0_23 == 0) {
                    } else {
                        int v0_24 = ((Iterable) v0_23);
                        int v3_15 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.i(v0_24)), 16));
                        int v0_25 = v0_24.iterator();
                        while (v0_25.hasNext()) {
                            yd3 v1_6 = v0_25.next();
                            v3_15.put(((com.yunke.module_api.bean.AdvancedFilterOption) v1_6).getKey(), v1_6);
                        }
                    }
                }
                int v0_29 = this.advancedAdapters.entrySet().iterator();
                while (v0_29.hasNext()) {
                    yd3 v1_1 = ((java.util.Map$Entry) v0_29.next());
                    int v3_1 = ((String) v1_1.getKey());
                    yd3 v1_4 = this.getSelectedValues(((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueTagAdapter) v1_1.getValue()));
                    if (!((java.util.Collection) v1_4).isEmpty()) {
                        v2_7.add(new com.yunke.module_api.bean.KeyValueArray(v3_1, v1_4));
                    }
                }
                int v3_17 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
                if (v3_17 != 0) {
                    androidx.lifecycle.MutableLiveData v4_9;
                    int v0_31 = this.industryId;
                    if (v0_31 != 0) {
                        v4_9 = v0_31;
                    } else {
                        v4_9 = "";
                    }
                    String v5;
                    int v0_32 = this.selectedLevel1SceneId;
                    if (v0_32 != 0) {
                        v5 = v0_32;
                    } else {
                        v5 = "";
                    }
                    int v0_35;
                    int v0_34 = this.selectedScene;
                    if (v0_34 == 0) {
                        v0_35 = 0;
                    } else {
                        v0_35 = v0_34.getLevel2ScenesId();
                    }
                    int v6 = v0_35;
                    com.yunke.aioutbound.bean.PreciseClueAreaBean v7_1 = ((com.yunke.aioutbound.bean.PreciseClueAreaBean) kotlin.collections.CollectionsKt.first(this.selectedAreas));
                    v7_1.getClass();
                    kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v3_17), 0, 0, new yd3(v2_7, v3_17, v4_9, v5, v6, v7_1, v8_1, 0), 3, 0);
                }
            } else {
                int v0_13 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
                if (v0_13 != 0) {
                    int v0_14 = v0_13.getToastLd();
                    if (v0_14 != 0) {
                        v0_14.postValue(this.getString(com.yunke.lib_common.R$string.please_select_clue_area));
                        return;
                    }
                }
            }
        } else {
            int v0_16 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
            if (v0_16 != 0) {
                int v0_17 = v0_16.getToastLd();
                if (v0_17 != 0) {
                    v0_17.postValue(this.getString(com.yunke.lib_common.R$string.please_select_clue_scene));
                    return;
                }
            }
        }
        return;
    }

    private final void selectScene(int p6, boolean p7)
    {
        if ((p6 >= 0) && ((p6 < ((java.util.Collection) this.flatLevel2Scenes).size()) && ((p6 >= 0) && (p6 < ((java.util.Collection) this.sceneList).size())))) {
            com.yunke.aioutbound.dialog.DataListDialog v0_3 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_3 != null) {
                com.yunke.aioutbound.dialog.DataListDialog v0_4 = v0_3.tvSceneValue;
                if (v0_4 != null) {
                    v0_4.setText(((jz0) this.sceneList.get(p6)).c());
                }
            }
            com.yunke.aioutbound.dialog.DataListDialog v0_8 = ((Iterable) this.sceneList).iterator();
            int v2_0 = 0;
            while (v0_8.hasNext()) {
                jz0 v3_1 = v0_8.next();
                int v4 = (v2_0 + 1);
                if (v2_0 < 0) {
                    kotlin.collections.CollectionsKt.throwIndexOverflow();
                }
                int v2_1;
                if (v2_0 != p6) {
                    v2_1 = 0;
                } else {
                    v2_1 = 1;
                }
                ((jz0) v3_1).f(v2_1);
                v2_0 = v4;
            }
            com.yunke.aioutbound.dialog.DataListDialog v0_9 = this.sceneDialog;
            if (v0_9 != null) {
                v0_9.d(p6);
            }
            if (p7 != null) {
                java.util.List v7_1 = this.sceneDialog;
                if (v7_1 != null) {
                    v7_1.e();
                }
            }
            int v6_4;
            this.selectedScene = ((com.yunke.module_api.bean.Level2Scene) this.flatLevel2Scenes.get(p6));
            this.selectedLevel1SceneId = ((String) this.flatLevel1SceneIds.get(p6));
            int v6_3 = this.selectedScene;
            if (v6_3 == 0) {
                v6_4 = 0;
            } else {
                v6_4 = v6_3.getAdvancedFilterOption();
            }
            this.renderAdvancedFilter(v6_4);
        }
        return;
    }

    public static synthetic void selectScene$default(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0, int p1, boolean p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.selectScene(p1, p2);
        return;
    }

    private static final kotlin.Unit setListener$lambda$0(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        p0.showSceneDialog();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$1(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p3)
    {
        com.alibaba.android.arouter.facade.Postcard v0_1 = new android.os.Bundle();
        v0_1.putSerializable("extra_selected_areas", new java.util.ArrayList(((java.util.Collection) p3.selectedAreas)));
        Class vtmp1 = p3.getClass();
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AreaSelectActivity").with(v0_1).navigation(p3, 1001);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$2(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p3)
    {
        com.alibaba.android.arouter.facade.Postcard v0_1 = new android.os.Bundle();
        v0_1.putSerializable("extra_selected_areas", new java.util.ArrayList(((java.util.Collection) p3.selectedAreas)));
        Class vtmp1 = p3.getClass();
        com.alibaba.android.arouter.launcher.ARouter.getInstance().build("/App/AreaSelectActivity").with(v0_1).navigation(p3, 1001);
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$3(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        p0.resetAll();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setListener$lambda$4(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p0)
    {
        p0.savePreciseClue();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p10, com.yunke.module_api.bean.PreciseClueBean p11)
    {
        if (p11 != 0) {
            int v0_1;
            p10.flatLevel2Scenes.clear();
            p10.flatLevel1SceneIds.clear();
            p10.sceneList.clear();
            int v0_9 = p11.getIndustry();
            if (v0_9 == 0) {
                v0_1 = 0;
            } else {
                v0_1 = v0_9.getIndustryId();
            }
            p10.industryId = v0_1;
            int v0_2 = p11.getIndustry();
            if (v0_2 != 0) {
                int v0_3 = v0_2.getLevel1Scenes();
                if (v0_3 != 0) {
                    int v0_5 = ((Iterable) v0_3).iterator();
                    while (v0_5.hasNext()) {
                        com.yunke.module_api.bean.Level1Scene v3_2 = ((com.yunke.module_api.bean.Level1Scene) v0_5.next());
                        java.util.Iterator v4_0 = v3_2.getLevel2Scenes();
                        if (v4_0 != null) {
                            java.util.Iterator v4_2 = ((Iterable) v4_0).iterator();
                            while (v4_2.hasNext()) {
                                String v5_2 = ((com.yunke.module_api.bean.Level2Scene) v4_2.next());
                                p10.flatLevel2Scenes.add(v5_2);
                                String v6_1 = p10.flatLevel1SceneIds;
                                java.util.List v7_0 = v3_2.getLevel1ScenesId();
                                String v8 = "";
                                if (v7_0 == null) {
                                    v7_0 = "";
                                }
                                v6_1.add(v7_0);
                                java.util.List v7_2 = p10.sceneList;
                                jz0 v9_2 = new jz0(ec4.c(v3_2.getLevel1ScenesName(), "-", v5_2.getLevel2ScenesName()), 0, 0);
                                String v5_3 = v5_2.getLevel2ScenesId();
                                if (v5_3 != null) {
                                    v8 = v5_3;
                                }
                                v9_2.e(v8);
                                v7_2.add(v9_2);
                            }
                        }
                    }
                }
            }
            int v11_1 = p11.getBasicInfo();
            if (v11_1 != 0) {
                p10 = p10.renderBasicInfo(v11_1);
            }
            if (p10.sceneList.size() == 1) {
                com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity.selectScene$default(p10, 0, 0, 2, 0);
            }
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueActivity p2, com.yunke.module_api.bean.PreciseClueTaskBean p3)
    {
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_precise_clue_task");
        p3.getClass();
        v0_1.postLiveData(p3);
        p2.finish();
        p2.exitFromRight();
        return kotlin.Unit.INSTANCE;
    }

    private final void showSceneDialog()
    {
        if (this.sceneDialog == null) {
            com.yunke.aioutbound.dialog.DataListDialog v0_2 = new com.yunke.aioutbound.dialog.DataListDialog(this.getContext());
            v0_2.g(this.sceneList);
            v0_2.c().setOnItemClickListener(new fs2(this, 26));
            this.sceneDialog = v0_2;
        }
        com.yunke.aioutbound.dialog.DataListDialog v3_1 = this.sceneDialog;
        if (v3_1 != null) {
            v3_1.f();
        }
        return;
    }

    private final void updateAreaVisibility()
    {
        if (!this.selectedAreas.isEmpty()) {
            int v0_7 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_7 != 0) {
                int v0_8 = v0_7.tvAreaValue;
                if (v0_8 != 0) {
                    v0_8.setVisibility(4);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_2 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v3_2 != null) {
                androidx.recyclerview.widget.RecyclerView v3_3 = v3_2.rvArea;
                if (v3_3 != null) {
                    v3_3.setVisibility(0);
                }
            }
        } else {
            int v0_3 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v0_3 != 0) {
                int v0_4 = v0_3.tvAreaValue;
                if (v0_4 != 0) {
                    v0_4.setVisibility(0);
                }
            }
            androidx.recyclerview.widget.RecyclerView v3_5 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
            if (v3_5 != null) {
                androidx.recyclerview.widget.RecyclerView v3_6 = v3_5.rvArea;
                if (v3_6 != null) {
                    v3_6.setVisibility(8);
                    return;
                }
            }
        }
        return;
    }

    public void initData()
    {
        com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            int v1_2 = this.getString(com.yunke.lib_common.R$string.precise_clue);
            v1_2.getClass();
            v0_0.setTitleText(v1_2);
        }
        com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel v0_3 = this.getToolBarView();
        if (v0_3 != null) {
            v0_3.setMenuLayoutVisibility(8);
        }
        this.initAreaAdapter();
        com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel v0_2 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
        if (v0_2 != null) {
            v0_2.loadData(this.getContext());
        }
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onActivityResult(int p2, int p3, android.content.Intent p4)
    {
        super.onActivityResult(p2, p3, p4);
        if ((p2 == 1001) && ((p3 == -1) && (p4 != null))) {
            com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter v2_1;
            com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter v2_5 = p4.getSerializableExtra("result_areas");
            if (!(v2_5 instanceof java.util.ArrayList)) {
                v2_1 = 0;
            } else {
                v2_1 = ((java.util.ArrayList) v2_5);
            }
            if (v2_1 != null) {
                this.selectedAreas.clear();
                this.selectedAreas.addAll(v2_1);
                com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueAreaAdapter v2_2 = this.areaAdapter;
                if (v2_2 != null) {
                    v2_2.setList(this.selectedAreas);
                }
                this.updateAreaVisibility();
            }
        }
        return;
    }

    public void setListener()
    {
        vd3 v1_15;
        com.yunke.lib_common.listener.ViewClick v0 = com.yunke.lib_common.listener.ViewClick.INSTANCE;
        vd3 v1_7 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        android.widget.TextView v2 = 0;
        if (v1_7 == null) {
            v1_15 = 0;
        } else {
            v1_15 = v1_7.sceneSelectLayout;
        }
        vd3 v1_2;
        v0.setOnTouchListener(v1_15, new vd3(this, 0));
        vd3 v1_1 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_1 == null) {
            v1_2 = 0;
        } else {
            v1_2 = v1_1.tvAreaValue;
        }
        vd3 v1_6;
        v0.setOnTouchListener(v1_2, new vd3(this, 1));
        vd3 v1_5 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_5 == null) {
            v1_6 = 0;
        } else {
            v1_6 = v1_5.clArea;
        }
        vd3 v1_10;
        v0.setOnTouchListener(v1_6, new vd3(this, 2));
        vd3 v1_9 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_9 == null) {
            v1_10 = 0;
        } else {
            v1_10 = v1_9.btnReset;
        }
        v0.setOnTouchListener(v1_10, new vd3(this, 3));
        vd3 v1_12 = ((com.yunke.aioutbound.databinding.ActivityPreciseClueBinding) this.viewBinding());
        if (v1_12 != null) {
            v2 = v1_12.btnSave;
        }
        v0.setOnTouchListener(v2, new vd3(this, 4));
        return;
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        androidx.lifecycle.MutableLiveData v0_4 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
        if (v0_4 != null) {
            androidx.lifecycle.MutableLiveData v0_5 = v0_4.a;
            if (v0_5 != null) {
                v0_5.observe(this, new l32(18, new ud3(this, 0)));
            }
        }
        androidx.lifecycle.MutableLiveData v0_1 = ((com.yunke.aioutbound.view.task.create.preciseclue.PreciseClueViewModel) this.viewModel());
        if (v0_1 != null) {
            androidx.lifecycle.MutableLiveData v0_2 = v0_1.b;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(18, new ud3(this, 1)));
            }
        }
        return;
    }
}
