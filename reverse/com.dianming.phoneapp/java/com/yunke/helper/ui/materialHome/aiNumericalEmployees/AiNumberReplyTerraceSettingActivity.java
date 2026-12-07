package com.yunke.helper.ui.materialHome.aiNumericalEmployees;
public final class AiNumberReplyTerraceSettingActivity extends com.yunke.view.YunkeBaseActivity {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding a;
    private String b;
    private int c;
    private boolean d;
    private com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter e;
    private java.util.List f;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener g;

    static AiNumberReplyTerraceSettingActivity()
    {
        return;
    }

    public AiNumberReplyTerraceSettingActivity()
    {
        this.b = "";
        this.c = 5;
        this.f = new java.util.ArrayList();
        this.g = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.f0(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.Q(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity.T(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void L(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0)
    {
        p0.O();
        return;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter M(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0)
    {
        return p0.e;
    }

    public static final synthetic void N(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0, java.util.List p1)
    {
        p0.f = p1;
        return;
    }

    private final void O()
    {
        kotlin.Pair[] v0_0 = this.a;
        int v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        kotlin.Pair[] v0_11 = v0_0.clTime.getChooseId();
        if (v0_11 > null) {
            kotlin.Pair[] v0_2 = kotlin.TuplesKt.to("time", Integer.valueOf(v0_11));
            StringBuilder v3_2 = kotlin.TuplesKt.to("data", this.P());
            String v4_1 = this.a;
            if (v4_1 != null) {
                v1_0 = v4_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            kotlin.Pair[] v0_4 = kotlin.collections.CollectionsKt.mutableListOf(new kotlin.Pair[] {v0_2, v3_2, kotlin.TuplesKt.to("isBlock", Boolean.valueOf(v1_0.clBlock.getIsBlock()))}));
            if (!this.f.isEmpty()) {
                int v1_7 = com.yunke.util.GsonUtils.a;
                v0_4.add(kotlin.TuplesKt.to("msgReplyConfigs", v1_7.d(this.f)));
                String v2_6 = com.yunke.helper.script.Script.a.n();
                int v1_8 = v1_7.d(this.f);
                StringBuilder v3_6 = new StringBuilder();
                v3_6.append("msgReplyConfigs==");
                v3_6.append(v1_8);
                com.yunke.util.j.a(v2_6, v3_6.toString());
            }
            int v1_11 = new kotlin.Pair[0];
            kotlin.Pair[] v0_7 = ((kotlin.Pair[]) v0_4.toArray(v1_11));
            com.demon.corektx.ActivityResultApiKt.finishResult(this, ((kotlin.Pair[]) java.util.Arrays.copyOf(v0_7, v0_7.length)));
            return;
        } else {
            com.yunke.common.util.a.b(this, "请输入正确的获取时间");
            return;
        }
    }

    private final String P()
    {
        int v0_0 = this.e;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_0 = 0;
        }
        String v3_0 = "";
        if (!v0_0.getData().isEmpty()) {
            int v0_1 = this.e;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v0_1 = 0;
            }
            int v0_3 = v0_1.getData().size();
            int v4 = 0;
            while (v4 < v0_3) {
                String v5_0 = this.e;
                if (v5_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                    v5_0 = 0;
                }
                if (((com.yunke.repository.model.GetNumberChooseReplyModel) v5_0.getData().get(v4)).isChoose()) {
                    String v5_5 = this.e;
                    if (v5_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                        v5_5 = 0;
                    }
                    String v5_9 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v5_5.getData().get(v4)).getType();
                    StringBuilder v6_1 = new StringBuilder();
                    v6_1.append(v3_0);
                    v6_1.append(v5_9);
                    v6_1.append(",");
                    v3_0 = v6_1.toString();
                }
                v4++;
            }
            return v3_0;
        } else {
            return "";
        }
    }

    private static final void Q(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.O();
        return;
    }

    private final boolean R(String p2)
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "wechat")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "qw")) {
                return 0;
            } else {
                return com.yunke.helper.autoTask.AiGetAppSettingUtil.a.C();
            }
        } else {
            return com.yunke.helper.autoTask.AiGetAppSettingUtil.a.E();
        }
    }

    private final boolean S(String p2)
    {
        if ((!kotlin.jvm.internal.Intrinsics.areEqual(p2, "wechat")) && (!kotlin.jvm.internal.Intrinsics.areEqual(p2, "qw"))) {
            return 0;
        } else {
            return 1;
        }
    }

    private static final void T(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        if (p5.getId() == 2131363745) {
            com.demon.core.DeMonActivityResult v4_1 = p3.e;
            if (v4_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
                v4_1 = 0;
            }
            com.demon.core.DeMonActivityResult v4_4 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v4_1.getItem(p6));
            if (p3.S(v4_4.getType())) {
                com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$onItemChildClickListener$lambda$8$$inlined$forActivityResult$default$1 v5_4 = p3.R(v4_4.getType());
                android.content.Intent v0_3 = new android.content.Intent();
                v0_3.putExtra("position", p6);
                com.yunke.util.GsonUtils v6_1 = com.yunke.util.GsonUtils.a;
                v0_3.putExtra("data", v6_1.d(v4_4));
                v0_3.putExtra("isMotoType", v5_4);
                v0_3.putExtra("platformType", v4_4.getType());
                if (!p3.f.isEmpty()) {
                    v0_3.putExtra("msgReplyConfigs", v6_1.d(p3.f));
                }
                v0_3.setClass(p3, com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity);
                com.demon.core.DeMonActivityResult v4_12 = com.demon.corektx.ActivityResultApiKt.getActivityResult(p3);
                if (v4_12 != null) {
                    v4_12.c(v0_3, 0, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$onItemChildClickListener$lambda$8$$inlined$forActivityResult$default$1(p3));
                    return;
                }
            } else {
                com.yunke.common.util.a.b(p3, "暂不支持该平台的回复设置");
                return;
            }
        }
        return;
    }

    private final void initRv()
    {
        this.e = new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.AiNumericalEmployeesChooseReplyWindowAdapter();
        androidx.recyclerview.widget.ItemTouchHelper v0_8 = this.a;
        java.util.Iterator v2 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.rvList.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.ItemTouchHelper v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        java.util.Iterator v3_9 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_9);
        v0_6.setDrawable(v3_9);
        java.util.Iterator v3_10 = this.a;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_10 = 0;
        }
        v3_10.rvList.addItemDecoration(v0_6);
        androidx.recyclerview.widget.ItemTouchHelper v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_9 = v0_7.rvList;
        java.util.Iterator v3_12 = this.e;
        if (v3_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v3_12 = 0;
        }
        v0_9.setAdapter(v3_12);
        androidx.recyclerview.widget.ItemTouchHelper v0_14 = kotlin.jvm.internal.TypeIntrinsics.asMutableList(new com.google.gson.Gson().fromJson(this.b, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$initRv$type$1().getType()));
        if ((v0_14 != null) && ((!v0_14.isEmpty()) && (!this.f.isEmpty()))) {
            java.util.Iterator v3_18 = this.f;
            java.util.LinkedHashMap v6_2 = new java.util.LinkedHashMap(kotlin.ranges.RangesKt.coerceAtLeast(kotlin.collections.MapsKt.mapCapacity(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v3_18, 10)), 16));
            java.util.Iterator v3_19 = v3_18.iterator();
            while (v3_19.hasNext()) {
                com.yunke.repository.model.GetNumberChooseReplyModel v5_10 = v3_19.next();
                v6_2.put(((com.yunke.repository.model.MsgReplyConfigsEntity) v5_10).getPlatform(), v5_10);
            }
            java.util.Iterator v3_20 = v0_14.iterator();
            while (v3_20.hasNext()) {
                com.yunke.repository.model.GetNumberChooseReplyModel v5_9 = ((com.yunke.repository.model.GetNumberChooseReplyModel) v3_20.next());
                com.yunke.repository.model.MsgReplyConfigsEntity v7_3 = ((com.yunke.repository.model.MsgReplyConfigsEntity) v6_2.get(com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyPlatformSettingActivity.u.a(v5_9.getType())));
                if (v7_3 != null) {
                    v5_9.setReplySetting(v7_3);
                }
            }
        }
        java.util.Iterator v3_1 = this.e;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v3_1 = 0;
        }
        v3_1.setNewInstance(v0_14);
        androidx.recyclerview.widget.ItemTouchHelper v0_2 = this.e;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.g);
        com.yunke.repository.model.GetNumberChooseReplyModel v5_0 = this.e;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("replyAdapter");
            v5_0 = 0;
        }
        androidx.recyclerview.widget.ItemTouchHelper v0_4 = new androidx.recyclerview.widget.ItemTouchHelper(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.adapter.DragCallback(v5_0));
        java.util.Iterator v3_6 = this.a;
        if (v3_6 != null) {
            v2 = v3_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v0_4.attachToRecyclerView(v2.rvList);
        return;
    }

    public final void initLiveData()
    {
        return;
    }

    protected void initView()
    {
        com.hjq.bar.TitleBar v0_13 = String.valueOf(this.getIntent().getStringExtra("data"));
        this.b = v0_13;
        if (!android.text.TextUtils.isEmpty(v0_13)) {
            this.c = this.getIntent().getIntExtra("time", 5);
            int v2_1 = 0;
            this.d = this.getIntent().getBooleanExtra("isBlock", 0);
            com.hjq.bar.TitleBar v0_6 = this.getIntent().getStringExtra("msgReplyConfigs");
            if (v0_6 != null) {
                com.hjq.bar.TitleBar v0_8 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$initView$1$type$1().getType()));
                if ((v0_8 != null) && (!v0_8.isEmpty())) {
                    this.f = kotlin.collections.CollectionsKt.toMutableList(v0_8);
                }
            }
            this.initRv();
            this.initLiveData();
            com.hjq.bar.TitleBar v0_11 = this.a;
            com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$initView$3 v1_8 = 0;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_11 = 0;
            }
            com.blankj.utilcode.util.u.q(v0_11.btn, 3000, new com.yunke.helper.ui.materialHome.aiNumericalEmployees.e0(this));
            com.hjq.bar.TitleBar v0_14 = this.a;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_14 = 0;
            }
            v0_14.clTime.o(this.c, 1);
            com.hjq.bar.TitleBar v0_16 = this.a;
            if (v0_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_16 = 0;
            }
            v0_16.clBlock.settingBean(this.d);
            com.hjq.bar.TitleBar v0_18 = this.a;
            if (v0_18 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_18 = 0;
            }
            if (!com.yunke.common.utils.b0.b("key_motorola", 0)) {
                v2_1 = 8;
            }
            v0_18.clBlock.setVisibility(v2_1);
            com.hjq.bar.TitleBar v0_20 = this.a;
            if (v0_20 != null) {
                v1_8 = v0_20;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_8.titleBar.D(new com.yunke.helper.ui.materialHome.aiNumericalEmployees.AiNumberReplyTerraceSettingActivity$initView$3(this));
            return;
        } else {
            this.finish();
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityAiNumberReplySettingWindowBinding.inflate(android.view.LayoutInflater.from(this));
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
