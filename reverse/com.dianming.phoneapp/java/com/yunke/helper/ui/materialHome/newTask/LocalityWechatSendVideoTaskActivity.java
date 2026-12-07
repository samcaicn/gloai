package com.yunke.helper.ui.materialHome.newTask;
public final class LocalityWechatSendVideoTaskActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int j = 8;
    private com.yunke.helper.ui.databinding.ActivityLocalityWechatSendVideoTaskBinding a;
    private com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter b;
    private final kotlin.Lazy c;
    private final int d;
    private com.lxj.xpopup.core.BasePopupView e;
    private String f;
    private java.util.ArrayList g;
    private String h;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener i;

    static LocalityWechatSendVideoTaskActivity()
    {
        return;
    }

    public LocalityWechatSendVideoTaskActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel), new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = 1;
        this.f = "1";
        this.h = "locality_wechat_send_video_type";
        this.i = new com.yunke.helper.ui.materialHome.newTask.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity.Y(p0, p1, p2, p3);
        return;
    }

    public static final synthetic void K(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0, String p1, String p2)
    {
        p0.S(p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityLocalityWechatSendVideoTaskBinding L(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.a;
    }

    public static final synthetic java.util.ArrayList M(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter N(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.b;
    }

    public static final synthetic com.lxj.xpopup.core.BasePopupView O(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.e;
    }

    public static final synthetic int P(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.d;
    }

    public static final synthetic String Q(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0)
    {
        return p0.h;
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    private final void S(String p14, String p15)
    {
        String v0_2 = com.blankj.utilcode.util.p1.b(com.blankj.utilcode.util.p1.K());
        com.yunke.common.net.request.TaskAddSnsNewsBody v1_1 = new com.yunke.common.net.request.TaskAddSnsNewsBody();
        v1_1.setTaskType(15);
        String v2_0 = "1";
        v1_1.setTaskTypeQ("1");
        v1_1.setAddType(1);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_wechat_send_video_type")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_tiktok_send_video_type")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_xhs_send_video_type")) {
                    v1_1.setIsCondition("1");
                }
            } else {
                v1_1.setIsCondition("2");
            }
        } else {
            v1_1.setIsCondition("3");
        }
        String v4_9 = new StringBuilder();
        v4_9.append("任务");
        v4_9.append(v0_2);
        v1_1.setTaskName(v4_9.toString());
        v1_1.setAddScene("APP");
        v1_1.setMaterialSource("1");
        v1_1.setType(p14);
        String v0_1 = "";
        v1_1.setTopic("");
        String v4_10 = this.a;
        com.yunke.helper.ui.databinding.ActivityLocalityWechatSendVideoTaskBinding v10 = 0;
        if (v4_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_10 = 0;
        }
        v1_1.setStartTime(v4_10.timeRangeChooseView.getStartTime());
        String v4_13 = this.a;
        if (v4_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_13 = 0;
        }
        v1_1.setEndTime(v4_13.timeRangeChooseView.getEndTime());
        String v4_16 = this.f;
        String v11_1 = new StringBuilder();
        v11_1.append("userType===");
        v11_1.append(v4_16);
        com.yunke.util.j.a("LogInterceptor", v11_1.toString());
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            String v4_22 = this.g;
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_22);
            v1_1.setDoMansElement(this.U(v4_22));
        }
        String v4_24 = this.a;
        if (v4_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_24 = 0;
        }
        String v4_27 = v4_24.edit.getText().toString();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p14, "1")) {
            v1_1.setRemark(v4_27);
            v1_1.setContent(p15);
        } else {
            v1_1.setContent(v4_27);
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_tiktok_send_video_type")) {
            v1_1.setRemark(v4_27);
            v1_1.setLocation("");
            v1_1.setCondition("{}");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_xhs_send_video_type")) {
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v14_6 = this.a;
            if (v14_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v14_6 = 0;
            }
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v14_9 = v14_6.etTitle.getText().toString();
            if (!android.text.TextUtils.isEmpty(v14_9)) {
                String v15_2 = this.b;
                if (v15_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                    v15_2 = 0;
                }
                if (v15_2.getData().size() == 1) {
                    String v15_5 = this.b;
                    if (v15_5 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v15_5 = 0;
                    }
                    if (android.text.TextUtils.isEmpty(((com.luck.picture.lib.entity.LocalMedia) v15_5.getData().get(0)).getPath())) {
                        v1_1.setType("9");
                    }
                }
                v1_1.setTitle(v14_9);
                v1_1.setCondition("");
            } else {
                com.yunke.common.util.a.b(this, "请输入标题");
                return;
            }
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_wechat_send_video_type")) {
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v14_12 = this.a;
            if (v14_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v14_12 = 0;
            }
            com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v14_14 = v14_12.shareCircleChooseView.h();
            if (v14_14 == null) {
                v2_0 = "0";
            }
            if (v14_14 != null) {
                com.yunke.helper.ui.materialHome.newTask.view.ShareCircleChooseView v14_15 = this.a;
                if (v14_15 != null) {
                    v10 = v14_15;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_1 = v10.shareCircleChooseView.getShareContent();
            }
            v1_1.setWechatVideoTaskConfig(new com.yunke.repository.model.WechatVideoTaskConfigModel(v2_0, v0_1));
        }
        com.yunke.common.net.d.D().b(v1_1).enqueue(new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$addTask$1(this));
        return;
    }

    private final java.util.ArrayList U(java.util.ArrayList p5)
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

    private final boolean W(String p4)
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

    private final com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel X()
    {
        return ((com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel) this.c.getValue());
    }

    private static final void Y(com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v1_0 = 0;
        if (p5.getId() != 2131363534) {
            if (p5.getId() == 2131363392) {
                int v4_2 = p3.b;
                if (v4_2 != 0) {
                    v1_0 = v4_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                }
                int v4_6 = ((com.luck.picture.lib.entity.LocalMedia) v1_0.getData().get(p6)).getRealPath();
                int v0_4 = new StringBuilder();
                v0_4.append("path: ");
                v0_4.append(v4_6);
                com.yunke.util.LogUtils.a.c(v0_4.toString());
                if (!android.text.TextUtils.isEmpty(v4_6)) {
                    new com.lxj.xpopup.XPopup$Builder(p3).e0(1).u(((android.widget.ImageView) p5), v4_6, new com.lxj.xpopup.util.e(2131231034)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
                } else {
                    p3.T(new java.util.ArrayList());
                    return;
                }
            }
        } else {
            int v4_13 = p3.b;
            if (v4_13 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                v4_13 = 0;
            }
            v4_13.removeAt(p6);
            int v4_14 = p3.b;
            if (v4_14 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                v4_14 = 0;
            }
            if (v4_14.getData().isEmpty()) {
                int v4_19 = new com.luck.picture.lib.entity.LocalMedia();
                v4_19.setRealPath("");
                com.lxj.xpopup.core.ImageViewerPopupView v3_6 = p3.b;
                if (v3_6 != null) {
                    v1_0 = v3_6;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                }
                v1_0.addData(v4_19);
                return;
            }
        }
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
            v1_3.c(v0_1, 0, new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$showTaskPeople$$inlined$forActivityResult$default$1(this));
            return;
        } else {
            return;
        }
    }

    private final void initLiveData()
    {
        this.X().c().observe(this, new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$initLiveData$1(this)));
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
        v0_2.setOnItemChildClickListener(this.i);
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

    public final void T(java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        com.hjq.permissions.g0.a0(this).q(new String[] {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.CAMERA"})).s(new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$choosePhoto$1(this, p5));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener V()
    {
        return this.i;
    }

    protected void initView()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_13;
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.getIntent();
        boolean v1_0 = 0;
        if (v0_0 == null) {
            v0_13 = 0;
        } else {
            v0_13 = v0_0.getStringExtra("sendType");
        }
        if (!android.text.TextUtils.isEmpty(v0_13)) {
            this.h = String.valueOf(v0_13);
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_12;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_tiktok_send_video_type")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_xhs_send_video_type")) {
                v0_12 = "发视频号任务";
            } else {
                v0_12 = "发笔记任务";
            }
        } else {
            v0_12 = "发视频任务";
        }
        String v3_3 = com.yunke.login.l0.C().userType;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "getNotNullAPPUser().userType");
        this.f = v3_3;
        String v3_4 = this.a;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        String v2_8;
        int v5_0 = 8;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_xhs_send_video_type")) {
            v2_8 = 8;
        } else {
            v2_8 = 0;
        }
        v3_4.etTitle.setVisibility(v2_8);
        String v2_9 = this.a;
        if (v2_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_9 = 0;
        }
        v2_9.titleBar.Y(v0_12);
        androidx.constraintlayout.widget.ConstraintLayout v0_14 = this.a;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.tvBtn.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.slClear.setOnClickListener(this);
        androidx.constraintlayout.widget.ConstraintLayout v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.tvPersonnel.setOnClickListener(this);
        this.initRv();
        this.initLiveData();
        androidx.constraintlayout.widget.ConstraintLayout v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.titleBar.D(new com.yunke.helper.ui.materialHome.newTask.LocalityWechatSendVideoTaskActivity$initView$1(this));
        if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
            this.X().d();
        }
        this.g = new java.util.ArrayList();
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        String v2_2;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.f, "0")) {
            v2_2 = 0;
        } else {
            v2_2 = 8;
        }
        v0_1.clPersonnel.setVisibility(v2_2);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.timeRangeChooseView.i("开始时间", "结束时间");
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.a;
        if (v0_5 != null) {
            v1_0 = v0_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_wechat_send_video_type")) {
            v5_0 = 0;
        }
        v1_0.clShareCircle.setVisibility(v5_0);
        return;
    }

    protected void onActivityResult(int p3, int p4, android.content.Intent p5)
    {
        super.onActivityResult(p3, p4, p5);
        if ((p3 == this.d) && (p4 == -1)) {
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_8 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p5);
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_8, "null cannot be cast to non-null type java.util.ArrayList<com.luck.picture.lib.entity.LocalMedia?>");
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_9 = ((java.util.ArrayList) v3_8);
            Object v4_2 = new java.util.ArrayList();
            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_1 = v3_9.iterator();
            do {
                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_1 = 0;
                if (!v3_1.hasNext()) {
                    if (!v4_2.isEmpty()) {
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_3 = this.b;
                        if (v3_3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v3_3 = 0;
                        }
                        v3_3.getData().clear();
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_5 = this.b;
                        if (v3_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v3_5 = 0;
                        }
                        Object v4_3 = v4_2.get(0);
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "list[0]");
                        v3_5.addData(v4_3);
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v3_7 = this.b;
                        if (v3_7 != null) {
                            v0_1 = v3_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        }
                        v0_1.notifyDataSetChanged();
                    }
                } else {
                    String v5_4 = ((com.luck.picture.lib.entity.LocalMedia) v3_1.next());
                    if (v5_4 != null) {
                        v0_1 = v5_4.getRealPath();
                    }
                    if (!android.text.TextUtils.isEmpty(v0_1)) {
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v5_4);
                        com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v0_3 = v5_4.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "it!!.realPath");
                    }
                }
            } while(this.W(v0_3));
            v4_2.add(v5_4);
        }
        return;
    }

    public void onClick(android.view.View p8)
    {
        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_28;
        java.util.List v0_0 = 0;
        if (p8 == null) {
            v8_28 = 0;
        } else {
            v8_28 = Integer.valueOf(p8.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.slClear.getId();
        if ((v8_28 == null) || (v8_28.intValue() != v1_2)) {
            String v1_3 = this.a;
            if (v1_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_3 = 0;
            }
            String v1_5 = v1_3.tvPersonnel.getId();
            if ((v8_28 == null) || (v8_28.intValue() != v1_5)) {
                String v1_6 = this.a;
                if (v1_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_6 = 0;
                }
                String v1_8 = v1_6.tvBtn.getId();
                if ((v8_28 != null) && (v8_28.intValue() == v1_8)) {
                    com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_37 = this.b;
                    if (v8_37 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v8_37 = 0;
                    }
                    if (v8_37.getData().size() <= 1) {
                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_40 = this.a;
                        if (v8_40 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_40 = 0;
                        }
                        if (android.text.TextUtils.isEmpty(v8_40.edit.getText().toString())) {
                            com.yunke.helper.util.f.a("请正确设置内容");
                            return;
                        }
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(this.f, "1")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.f, "2"))) {
                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_49 = this.g;
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_49);
                        if (v8_49.isEmpty()) {
                            com.yunke.helper.util.f.a("执行人员不能为空");
                            return;
                        }
                    }
                    if ((kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_wechat_send_video_type")) || (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_tiktok_send_video_type"))) {
                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_1 = this.b;
                        if (v8_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                            v8_1 = 0;
                        }
                        if (v8_1.getData().size() == 1) {
                            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_4 = this.b;
                            if (v8_4 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                v8_4 = 0;
                            }
                            if (android.text.TextUtils.isEmpty(((com.luck.picture.lib.entity.LocalMedia) v8_4.getData().get(0)).getPath())) {
                                com.yunke.helper.util.f.a("请选择视频内容");
                                return;
                            }
                        }
                    }
                    if (kotlin.jvm.internal.Intrinsics.areEqual(this.h, "locality_xhs_send_video_type")) {
                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_12 = this.a;
                        if (v8_12 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_12 = 0;
                        }
                        if (android.text.TextUtils.isEmpty(v8_12.etTitle.getText().toString())) {
                            com.yunke.common.util.a.b(this, "请输入标题");
                            return;
                        }
                    }
                    com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_0 = Boolean.FALSE;
                    com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_23 = new com.lxj.xpopup.XPopup$Builder(this).V(1).N(v2_0).Z(1).S(v2_0).r(new com.yunke.helper.dialog.loading.PushLoadingDialog(this, "正在上传"));
                    this.e = v8_23;
                    if (v8_23 != null) {
                        v8_23.P();
                    }
                    com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_24 = this.b;
                    if (v8_24 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                        v8_24 = 0;
                    }
                    com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_25 = v8_24.getData();
                    if ((v8_25 == null) || (!v8_25.isEmpty())) {
                        com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_26 = v8_25.iterator();
                        while (v8_26.hasNext()) {
                            com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_6 = ((com.luck.picture.lib.entity.LocalMedia) v8_26.next());
                            if ((!android.text.TextUtils.isEmpty(v2_6.getRealPath())) && (new java.io.File(v2_6.getRealPath()).exists())) {
                                com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_27 = this.X();
                                com.yunke.helper.ui.materialHome.adapter.GridViewPhotoAdapter v2_9 = this.b;
                                if (v2_9 != null) {
                                    v0_0 = v2_9;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mPhotoAdapter");
                                }
                                v8_27.b(v0_0.getData());
                                return;
                            }
                        }
                    }
                    this.S("1", "");
                }
                return;
            } else {
                this.Z();
                return;
            }
        } else {
            com.yunke.helper.ui.materialHome.viewModel.NewSnsTaskViewModel v8_29 = this.a;
            if (v8_29 != null) {
                v0_0 = v8_29;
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
        int v0_5 = this.getWindow().getDecorView();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "window.decorView");
        v0_5.setSystemUiVisibility(1280);
        this.getWindow().setStatusBarColor(this.getResources().getColor(2131100677));
        int v0_2 = com.yunke.helper.ui.databinding.ActivityLocalityWechatSendVideoTaskBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…atSendVideoTaskActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    protected void setSelfTheme()
    {
        super.setSelfTheme();
        return;
    }
}
