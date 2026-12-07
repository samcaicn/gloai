package com.yunke.helper.ui.materialHome.newTask;
public final class NewTaskWechatLabelActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding a;
    private com.yunke.helper.ui.materialHome.newTask.adapter.NewTaskWechatLabelAdapter b;
    private String c;
    private java.util.ArrayList d;
    private java.util.List e;
    private String f;
    private boolean g;
    private final java.util.Map h;
    private com.chad.library.adapter.base.listener.OnItemClickListener i;

    static NewTaskWechatLabelActivity()
    {
        return;
    }

    public NewTaskWechatLabelActivity()
    {
        this.c = "0";
        this.e = kotlin.collections.CollectionsKt.emptyList();
        this.f = "";
        this.h = new java.util.LinkedHashMap();
        this.i = new com.yunke.helper.ui.materialHome.newTask.f(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity.R(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding K(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.List L(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.newTask.adapter.NewTaskWechatLabelAdapter M(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p0)
    {
        return p0.b;
    }

    public static final synthetic java.util.Map N(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p0)
    {
        return p0.h;
    }

    private static final void R(com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity p5, com.chad.library.adapter.base.BaseQuickAdapter p6, android.view.View p7, int p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        android.widget.CheckBox v6_3 = p5.b;
        String v0_0 = 0;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_3 = 0;
        }
        android.widget.CheckBox v6_2 = ((com.yunke.helper.task.data.LabelEntity) v6_3.getData().get(p8));
        int v2 = 1;
        v6_2.setFlag(Boolean.valueOf((v6_2.getFlag().booleanValue() ^ 1)));
        java.util.Map v1_4 = p5.h;
        String v3 = v6_2.getLabelName();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3, "clickedItem.labelName");
        android.widget.CheckBox v6_4 = v6_2.getFlag();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "clickedItem.flag");
        v1_4.put(v3, v6_4);
        android.widget.CheckBox v6_5 = p5.b;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v6_5 = 0;
        }
        v6_5.notifyItemChanged(p8);
        android.widget.CheckBox v6_6 = p5.a;
        if (v6_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_6 = 0;
        }
        android.widget.CheckBox v6_8 = v6_6.checkboxAll;
        boolean v8_1 = p5.b;
        if (v8_1) {
            v0_0 = v8_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        java.util.Iterator v7_1 = v0_0.getData();
        if ((v7_1 == null) || (!v7_1.isEmpty())) {
            java.util.Iterator v7_2 = v7_1.iterator();
            while (v7_2.hasNext()) {
                boolean v8_6 = ((com.yunke.helper.task.data.LabelEntity) v7_2.next()).getFlag();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "it.flag");
                if (!v8_6.booleanValue()) {
                    v2 = 0;
                    break;
                }
            }
        }
        v6_8.setChecked(v2);
        p5.T();
        return;
    }

    private final void initRv()
    {
        this.b = new com.yunke.helper.ui.materialHome.newTask.adapter.NewTaskWechatLabelAdapter();
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        com.yunke.helper.ui.materialHome.newTask.adapter.NewTaskWechatLabelAdapter v2 = 0;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.chad.library.adapter.base.listener.OnItemClickListener v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232645);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        com.chad.library.adapter.base.listener.OnItemClickListener v3_5 = this.a;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        v3_5.rv.addItemDecoration(v0_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = v0_4.rv;
        com.chad.library.adapter.base.listener.OnItemClickListener v3_7 = this.b;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_7 = 0;
        }
        v0_6.setAdapter(v3_7);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.b;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_7 = 0;
        }
        v0_7.setOnItemClickListener(this.i);
        this.S();
        androidx.constraintlayout.widget.ConstraintLayout v0_8 = this.a;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = v0_8.clAll;
        int v1_1 = this.b;
        if (v1_1 != 0) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        int v1_4;
        if (!v2.getData().isEmpty()) {
            v1_4 = 0;
        } else {
            v1_4 = 8;
        }
        v0_9.setVisibility(v1_4);
        return;
    }

    public final void O(boolean p9)
    {
        java.util.Iterator v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_2 = v0_0.getData().iterator();
        int v3 = 0;
        while (v0_2.hasNext()) {
            int v4_1 = v0_2.next();
            int v5 = (v3 + 1);
            if (v3 < 0) {
                kotlin.collections.CollectionsKt.throwIndexOverflow();
            }
            int v4_2 = ((com.yunke.helper.task.data.LabelEntity) v4_1);
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_2.getFlag(), Boolean.valueOf(p9))) {
                v4_2.setFlag(Boolean.valueOf(p9));
                java.util.Map v6_3 = this.h;
                int v4_3 = v4_2.getLabelName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "item.labelName");
                v6_3.put(v4_3, Boolean.valueOf(p9));
                int v4_4 = this.b;
                if (v4_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v4_4 = 0;
                }
                v4_4.notifyItemChanged(v3);
            }
            v3 = v5;
        }
        return;
    }

    public final java.util.ArrayList P()
    {
        java.util.Set v0_0 = this.h;
        java.util.ArrayList v1_3 = new java.util.LinkedHashMap();
        java.util.Set v0_3 = v0_0.entrySet().iterator();
        while (v0_3.hasNext()) {
            Object v2_1 = ((java.util.Map$Entry) v0_3.next());
            if (((Boolean) v2_1.getValue()).booleanValue()) {
                v1_3.put(v2_1.getKey(), v2_1.getValue());
            }
        }
        return new java.util.ArrayList(v1_3.keySet());
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener Q()
    {
        return this.i;
    }

    public final void S()
    {
        android.widget.CheckBox v0_1;
        java.util.Iterator v1_1 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "1")) {
            v0_1 = this.f;
            if (v0_1.length() <= 0) {
                v0_1 = 0;
            }
            if (v0_1 == null) {
                v0_1 = "key_wechat_only_labels";
            }
        } else {
            v0_1 = "key_wechat_group_name";
        }
        android.widget.CheckBox v0_2 = com.yunke.common.utils.b0.h(v0_1, "");
        boolean v3_0 = this.c;
        String v4_3 = new StringBuilder();
        v4_3.append("----setData---");
        v4_3.append(v3_0);
        v4_3.append("------string----");
        v4_3.append(v0_2);
        com.yunke.util.LogUtils.a.c(v4_3.toString());
        if (android.text.TextUtils.isEmpty(v0_2)) {
            android.widget.CheckBox v0_4 = this.b;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v0_4 = 0;
            }
            v0_4.setNewInstance(0);
            return;
        } else {
            android.widget.CheckBox v0_6 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_2, new com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity$setData$type$1().getType()));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "list");
            int v2_7 = v0_6.iterator();
            while (v2_7.hasNext()) {
                String v4_1 = ((com.yunke.helper.task.data.LabelEntity) v2_7.next());
                Boolean v5_0 = this.d;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v5_0);
                Boolean v5_1 = v5_0.contains(v4_1.getLabelName());
                java.util.Map v6_1 = this.h;
                String v7 = v4_1.getLabelName();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7, "it.labelName");
                v6_1.put(v7, Boolean.valueOf(v5_1));
                v4_1.setFlag(Boolean.valueOf(v5_1));
            }
            this.e = v0_6;
            int v2_8 = this.b;
            if (v2_8 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v2_8 = 0;
            }
            v2_8.setNewInstance(kotlin.collections.CollectionsKt.toMutableList(v0_6));
            android.widget.CheckBox v0_8 = this.a;
            if (v0_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_8 = 0;
            }
            android.widget.CheckBox v0_10 = v0_8.checkboxAll;
            int v2_9 = this.b;
            if (v2_9 != 0) {
                v1_1 = v2_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            java.util.Iterator v1_2 = v1_1.getData();
            int v2_10 = 1;
            if ((v1_2 == null) || (!v1_2.isEmpty())) {
                java.util.Iterator v1_3 = v1_2.iterator();
                while (v1_3.hasNext()) {
                    boolean v3_8 = ((com.yunke.helper.task.data.LabelEntity) v1_3.next()).getFlag();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_8, "it.flag");
                    if (!v3_8.booleanValue()) {
                        v2_10 = 0;
                        break;
                    }
                }
            }
            v0_10.setChecked(v2_10);
            this.T();
            return;
        }
    }

    public final void T()
    {
        String v0_0 = this.e;
        String v1_3 = new java.util.ArrayList();
        String v0_4 = v0_0.iterator();
        while (v0_4.hasNext()) {
            String v2_4 = v0_4.next();
            StringBuilder v3_6 = ((com.yunke.helper.task.data.LabelEntity) v2_4).getFlag();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_6, "it.flag");
            if (v3_6.booleanValue()) {
                v1_3.add(v2_4);
            }
        }
        String v0_6 = v1_3.size();
        String v1_1 = 0;
        if (v0_6 <= null) {
            String v0_1 = this.a;
            if (v0_1 != null) {
                v1_1 = v0_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.tvCount.setText("");
            return;
        } else {
            StringBuilder v3_0 = this.a;
            if (v3_0 != null) {
                v1_1 = v3_0;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            String v2_3;
            String v1_4 = v1_1.tvCount;
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) {
                v2_3 = "群组";
            } else {
                v2_3 = "标签";
            }
            StringBuilder v3_3 = new StringBuilder();
            v3_3.append("已选中");
            v3_3.append(v0_6);
            v3_3.append("个");
            v3_3.append(v2_3);
            v1_4.setText(v3_3.toString());
            return;
        }
    }

    protected void initView()
    {
        android.widget.EditText v0_2;
        this.d = new java.util.ArrayList();
        android.widget.EditText v0_4 = this.getIntent();
        com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity$initView$2 v1_0 = 0;
        if (v0_4 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_4.getStringArrayListExtra("data");
        }
        java.util.ArrayList v2_1;
        java.util.ArrayList v2_0 = this.getIntent();
        if (v2_0 == null) {
            v2_1 = 0;
        } else {
            v2_1 = v2_0.getStringExtra("type");
        }
        if (v2_1 == null) {
            v2_1 = "0";
        }
        java.util.ArrayList v2_3;
        this.c = v2_1;
        java.util.ArrayList v2_2 = this.getIntent();
        if (v2_2 == null) {
            v2_3 = 0;
        } else {
            v2_3 = v2_2.getStringExtra("key");
        }
        if (v2_3 == null) {
            v2_3 = "";
        }
        this.f = v2_3;
        java.util.ArrayList v2_4 = this.getIntent();
        String v4_1 = 0;
        if (v2_4 != null) {
            v4_1 = v2_4.getBooleanExtra("function", 0);
        }
        this.g = v4_1;
        if ((v0_2 != null) && (!v0_2.isEmpty())) {
            java.util.ArrayList v2_6 = this.d;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_6);
            v2_6.addAll(v0_2);
        }
        android.widget.EditText v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        String v4_4;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) {
            v4_4 = "选择群组";
        } else {
            v4_4 = "选择标签";
        }
        v0_5.titleBar.Y(v4_4);
        this.initRv();
        android.widget.EditText v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity$initView$1 v3_3;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) {
            v3_3 = "更新群组";
        } else {
            v3_3 = "更新标签";
        }
        v0_7.tvUpdate.setText(v3_3);
        android.widget.EditText v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvUpdate.setOnClickListener(this);
        android.widget.EditText v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvBtn.setOnClickListener(this);
        android.widget.EditText v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.clAll.setOnClickListener(this);
        android.widget.EditText v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity$initView$1(this));
        android.widget.EditText v0_17 = this.a;
        if (v0_17 != null) {
            v1_0 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.edit.addTextChangedListener(new com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity$initView$2(this));
        return;
    }

    public void onClick(android.view.View p6)
    {
        boolean v6_5;
        com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding v0_0 = 0;
        if (!p6) {
            v6_5 = 0;
        } else {
            v6_5 = Integer.valueOf(p6.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.tvBtn.getId();
        if ((!v6_5) || (v6_5.intValue() != v1_2)) {
            int v1_3 = this.a;
            if (v1_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            int v1_5 = v1_3.tvUpdate.getId();
            if ((!v6_5) || (v6_5.intValue() != v1_5)) {
                int v1_7 = this.a;
                if (v1_7 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_7 = 0;
                }
                int v1_9 = v1_7.clAll.getId();
                if ((v6_5) && (v6_5.intValue() == v1_9)) {
                    boolean v6_21 = this.a;
                    if (!v6_21) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_21 = 0;
                    }
                    boolean v6_22 = v6_21.checkboxAll;
                    int v1_10 = this.a;
                    if (v1_10 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_10 = 0;
                    }
                    v6_22.setChecked((v1_10.checkboxAll.isChecked() ^ 1));
                    boolean v6_1 = this.a;
                    if (v6_1) {
                        v0_0 = v6_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    this.O(v0_0.checkboxAll.isChecked());
                    this.T();
                }
            } else {
                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(this)) {
                    com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding v0_3 = "materialHome.newTask.NewTaskWechatLabelActivity";
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(this.c, "0")) {
                        if (this.g) {
                            v0_3 = "function.FunctionActivity";
                        }
                        if (com.yunke.helper.task.m4.x3(this, v0_3)) {
                            this.finish();
                            return;
                        }
                    } else {
                        if (this.f.length() != 0) {
                            if (com.yunke.helper.task.m4.A3(this, "function.FunctionActivity")) {
                                this.finish();
                                return;
                            }
                        } else {
                            if (this.g) {
                                v0_3 = "function.FunctionActivity";
                            }
                            if (com.yunke.helper.task.m4.r3(this, v0_3, 1)) {
                                this.finish();
                                return;
                            }
                        }
                    }
                }
            }
            return;
        } else {
            com.demon.corektx.ActivityResultApiKt.finishResult(this, new kotlin.Pair[] {kotlin.TuplesKt.to("labels", this.P())}));
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityNewTaskWechatLabelBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…TaskWechatLabelActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemClickListener(com.chad.library.adapter.base.listener.OnItemClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.i = p2;
        return;
    }
}
