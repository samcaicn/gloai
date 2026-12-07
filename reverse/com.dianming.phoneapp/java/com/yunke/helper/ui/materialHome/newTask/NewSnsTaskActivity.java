package com.yunke.helper.ui.materialHome.newTask;
public final class NewSnsTaskActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.ActivityNewSnsTaskBinding a;
    private com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter b;
    private final kotlin.Lazy c;
    private final int d;
    private com.lxj.xpopup.core.BasePopupView e;
    private String f;
    private java.util.ArrayList g;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener h;

    static NewSnsTaskActivity()
    {
        return;
    }

    public NewSnsTaskActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel), new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = 1;
        this.f = com.yunke.login.l0.C().userType;
        this.h = new com.yunke.helper.ui.materialHome.newTask.e(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity.X(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0, String p1, String p2)
    {
        p0.R(p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityNewSnsTaskBinding L(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList M(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter N(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int P(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0)
    {
        return p0.d;
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    private final void R(String p8, String p9)
    {
        String v0_4 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        v1_1.setTaskType(1);
        String v3_22 = new StringBuilder();
        v3_22.append("任务");
        v3_22.append(v0_4);
        v1_1.setTaskName(v3_22.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("1");
        v1_1.setType(p8);
        String v3_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityNewSnsTaskBinding v4_1 = 0;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        v1_1.setStartTime(v3_0.timeRangeChooseView.getStartTime());
        String v3_3 = this.a;
        if (v3_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_3 = 0;
        }
        v1_1.setEndTime(v3_3.timeRangeChooseView.getEndTime());
        v1_1.setTaskTypeQ("1");
        v1_1.setIsCondition("1");
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            String v3_10 = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_10);
            v1_1.setDoMansElement(this.T(v3_10));
        }
        String v3_12 = this.a;
        if (v3_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_12 = 0;
        }
        if (v3_12.tvVisibility.getText().toString().length() > 0) {
            String v3_17 = this.a;
            if (v3_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_17 = 0;
            }
            v1_1.setCondition(v3_17.tvVisibility.getText().toString());
            v1_1.setIsCondition("2");
        }
        v1_1.setSearchType(1);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p8, "1")) {
            retrofit2.Call v8_5 = this.a;
            if (v8_5 != null) {
                v4_1 = v8_5;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.setRemark(v4_1.edit.getText().toString());
            v1_1.setContent(p9);
        } else {
            retrofit2.Call v8_9 = this.a;
            if (v8_9 != null) {
                v4_1 = v8_9;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v1_1.setContent(v4_1.edit.getText().toString());
        }
        com.yunke.common.net.d.D().b(v1_1).enqueue(new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$addTask$1(this));
        return;
    }

    private final java.util.ArrayList T(java.util.ArrayList p5)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v5_1 = p5.iterator();
        while (v5_1.hasNext()) {
            boolean v1_0 = ((com.yunke.common.net.entity.WxzTreeEntity) v5_1.next());
            com.yunke.common.net.request.DoMansElementBody v2_1 = new com.yunke.common.net.request.DoMansElementBody();
            v2_1.setId(v1_0.getId());
            v2_1.setPid(v1_0.getPid());
            v2_1.setName(v1_0.getName());
            v2_1.setDept(v1_0.isDept());
            v0_1.add(v2_1);
        }
        return v0_1;
    }

    private final boolean V(String p4)
    {
        java.util.Iterator v0_0 = this.b;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData().iterator();
        while (v0_3.hasNext()) {
            boolean v1_2 = ((com.luck.picture.lib.entity.LocalMedia) v0_3.next());
            if ((!android.text.TextUtils.isEmpty(v1_2.getRealPath())) && (v1_2.getRealPath().equals(p4))) {
                return 1;
            }
        }
        return 0;
    }

    private final com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel W()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel) this.c.getValue());
    }

    private static final void X(com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "view");
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2 = 0;
        if (p6.getId() != 2131363534) {
            if (p6.getId() == 2131363392) {
                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_3 = p4.b;
                if (v5_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    v5_3 = 0;
                }
                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_7 = ((com.luck.picture.lib.entity.LocalMedia) v5_3.getData().get(p7)).getRealPath();
                String v0_5 = new StringBuilder();
                v0_5.append("path: ");
                v0_5.append(v5_7);
                com.yunke.util.LogUtils.a.c(v0_5.toString());
                if (!android.text.TextUtils.isEmpty(v5_7)) {
                    new com.lxj.xpopup.XPopup$Builder(p4).e0(1).u(((android.widget.ImageView) p6), v5_7, new com.lxj.xpopup.util.e(2131231034)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
                } else {
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_13 = new java.util.ArrayList();
                    int v6_5 = p4.b;
                    if (v6_5 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v6_5 = 0;
                    }
                    if (v6_5.getData().size() > 1) {
                        int v6_8 = p4.b;
                        if (v6_8 != 0) {
                            v2 = v6_8;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        }
                        v5_13.addAll(v2.getData());
                        v5_13.remove((v5_13.size() - 1));
                    }
                    p4.S(v5_13);
                    return;
                }
            }
        } else {
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_15 = p4.b;
            if (v5_15 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                v5_15 = 0;
            }
            v5_15.removeAt(p7);
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_16 = p4.b;
            if (v5_16 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                v5_16 = 0;
            }
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_18 = v5_16.getData().iterator();
            while (v5_18.hasNext()) {
                int v6_1 = v5_18.next();
                String v7_3 = ((com.luck.picture.lib.entity.LocalMedia) v6_1).getRealPath();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "it.realPath");
                if (v7_3.length() == 0) {
                }
                if (v6_1 == 0) {
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v5_1 = p4.b;
                    if (v5_1 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v5_1 = 0;
                    }
                    int v6_3 = new com.luck.picture.lib.entity.LocalMedia();
                    v6_3.setRealPath("");
                    v5_1.addData(v6_3);
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v4_1 = p4.b;
                    if (v4_1 != null) {
                        v2 = v4_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    }
                    v2.notifyDataSetChanged();
                    return;
                }
            }
            v6_1 = 0;
        }
        return;
    }

    private final void Y()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.List v0_12 = com.yunke.common.utils.b0.h("key_wechat_only_labels", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_12)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_12, new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$showSelectLabel$1().getType())));
        }
        java.util.List v0_3 = this.a;
        kotlin.text.Regex v1_2 = 0;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        if (v0_3.tvVisibility.getText().toString().length() > 0) {
            java.util.List v0_8 = this.a;
            if (v0_8 != null) {
                v1_2 = v0_8;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            java.util.List v0_10 = v1_2.tvVisibility.getText();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "binding.tvVisibility.text");
            v4_1.addAll(new kotlin.text.Regex(",").split(v0_10, 0));
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void Z()
    {
        android.content.Intent v0_1 = new android.content.Intent(this, com.yunke.helper.ui.tree.TaskTreeHierarchicalActivity);
        v0_1.putExtra("showUser", 1);
        String v1_5 = this.g;
        if ((v1_5 != null) && (!v1_5.isEmpty())) {
            v0_1.putExtra("data", com.yunke.util.GsonUtils.a.d(this.g));
        }
        String v1_3 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
        if (v1_3 != null) {
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    private final void initLiveData()
    {
        this.W().c().observe(this, new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$initLiveData$1(this)));
        return;
    }

    private final void initRv()
    {
        java.util.ArrayList v0_1 = new com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter();
        this.b = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131363534, 2131363392}));
        java.util.ArrayList v0_2 = this.b;
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.h);
        java.util.ArrayList v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rvGrid.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this, 3));
        java.util.ArrayList v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        java.util.ArrayList v0_6 = v0_5.rvGrid;
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_2 = this.b;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
            v3_2 = 0;
        }
        v0_6.setAdapter(v3_2);
        java.util.ArrayList v0_8 = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_4 = new com.luck.picture.lib.entity.LocalMedia();
        v3_4.setRealPath("");
        v0_8.add(v3_4);
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_5 = this.b;
        if (v3_5 != null) {
            v2_0 = v3_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
        }
        v2_0.setNewInstance(v0_8);
        return;
    }

    public final void S(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$choosePhoto$1(this, p5));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener U()
    {
        return this.h;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_0 = this.a;
        String v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvComment.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slClear.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.tvVisibility.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvPersonnel.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        int v3 = 8;
        v0_9.groupNote.setVisibility(8);
        this.initRv();
        this.initLiveData();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.NewSnsTaskActivity$initView$1(this));
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            this.W().d();
        }
        this.g = new java.util.ArrayList();
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, "0")) {
            v3 = 0;
        }
        v0_21.clPersonnel.setVisibility(v3);
        com.yunke.helper.ui.materialHome.view.TimeRangeChooseView v0_23 = this.a;
        if (v0_23 != null) {
            v1_0 = v0_23;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.timeRangeChooseView.i("开始时间", "结束时间");
        return;
    }

    protected void onActivityResult(int p5, int p6, android.content.Intent p7)
    {
        super.onActivityResult(p5, p6, p7);
        if ((p5 == this.d) && (p6 == -1)) {
            com.luck.picture.lib.entity.LocalMedia v5_7 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p7);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "obtainMultipleResult(data)");
            com.luck.picture.lib.entity.LocalMedia v5_1 = kotlin.collections.CollectionsKt.toMutableList(v5_7);
            if (!v5_1.isEmpty()) {
                String v6_2 = this.b;
                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_1 = 0;
                if (v6_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    v6_2 = 0;
                }
                v6_2.setNewInstance(v5_1);
                String v6_5 = ((com.luck.picture.lib.entity.LocalMedia) kotlin.collections.CollectionsKt.first(v5_1)).getMimeType();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "localMedia.first().mimeType");
                if ((kotlin.text.StringsKt.contains$default(v6_5, "image", 0, 2, 0)) && (v5_1.size() <= 8)) {
                    com.luck.picture.lib.entity.LocalMedia v5_4 = this.b;
                    if (v5_4 != null) {
                        v0_1 = v5_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    }
                    com.luck.picture.lib.entity.LocalMedia v5_6 = new com.luck.picture.lib.entity.LocalMedia();
                    v5_6.setRealPath("");
                    v0_1.addData(v5_6);
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p7)
    {
        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_26;
        java.util.List v0_0 = 0;
        if (p7 == null) {
            v7_26 = 0;
        } else {
            v7_26 = Integer.valueOf(p7.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.slClear.getId();
        if ((v7_26 == null) || (v7_26.intValue() != v1_2)) {
            String v1_3 = this.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            String v1_5 = v1_3.tvVisibility.getId();
            if ((v7_26 == null) || (v7_26.intValue() != v1_5)) {
                String v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                String v1_8 = v1_6.tvComment.getId();
                if ((v7_26 == null) || (v7_26.intValue() != v1_8)) {
                    String v1_9 = this.a;
                    if (v1_9 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_9 = 0;
                    }
                    String v1_11 = v1_9.tvPersonnel.getId();
                    if ((v7_26 == null) || (v7_26.intValue() != v1_11)) {
                        String v1_12 = this.a;
                        if (v1_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_12 = 0;
                        }
                        String v1_14 = v1_12.tvBtn.getId();
                        if ((v7_26 != null) && (v7_26.intValue() == v1_14)) {
                            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_38 = this.b;
                            if (v7_38 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                v7_38 = 0;
                            }
                            if (v7_38.getData().size() <= 1) {
                                com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_2 = this.a;
                                if (v7_2 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v7_2 = 0;
                                }
                                if (android.text.TextUtils.isEmpty(v7_2.edit.getText().toString())) {
                                    com.yunke.helper.util.f.a("请正确设置内容");
                                    return;
                                }
                            }
                            if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
                                com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_11 = this.g;
                                kotlin.jvm.internal.Intrinsics.checkNotNull(v7_11);
                                if (v7_11.isEmpty()) {
                                    com.yunke.helper.util.f.a("执行人员不能为空");
                                    return;
                                }
                            }
                            java.io.File v5_1 = Boolean.FALSE;
                            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_19 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v5_1).Z(1).S(v5_1).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                            this.e = v7_19;
                            if (v7_19 != null) {
                                v7_19.P();
                            }
                            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_20 = this.b;
                            if (v7_20 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                v7_20 = 0;
                            }
                            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_21 = v7_20.getData();
                            if ((v7_21 == null) || (!v7_21.isEmpty())) {
                                com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_22 = v7_21.iterator();
                                while (v7_22.hasNext()) {
                                    boolean v4_6 = ((com.luck.picture.lib.entity.LocalMedia) v7_22.next());
                                    if ((!android.text.TextUtils.isEmpty(v4_6.getRealPath())) && (new java.io.File(v4_6.getRealPath()).exists())) {
                                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_23 = this.W();
                                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_1 = this.b;
                                        if (v2_1 != null) {
                                            v0_0 = v2_1;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                        }
                                        v7_23.b(v0_0.getData());
                                        return;
                                    }
                                }
                            }
                            this.R("1", "");
                        }
                        return;
                    } else {
                        this.Z();
                        return;
                    }
                } else {
                    java.util.List v0_2 = Boolean.FALSE;
                    new com.lxj.xpopup.XPopup$Builder(this).M(v0_2).j0(v0_2).H(0).d0(0).r(new com.yunke.helper.dialog.SnsTaskCommentContentDialog(this)).P();
                    return;
                }
            } else {
                this.Y();
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v7_27 = this.a;
            if (v7_27 != null) {
                v0_0 = v7_27;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.edit.setText("");
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.lxj.xpopup.core.BasePopupView v0_0 = this.e;
        if (v0_0 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_0);
            if (v0_0.H()) {
                com.lxj.xpopup.core.BasePopupView v0_2 = this.e;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_2);
                v0_2.t();
            }
        }
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityNewSnsTaskBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…this@NewSnsTaskActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
