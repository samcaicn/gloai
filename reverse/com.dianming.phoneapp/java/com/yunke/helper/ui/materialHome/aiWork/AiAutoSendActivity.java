package com.yunke.helper.ui.materialHome.aiWork;
public final class AiAutoSendActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int e = 8;
    private com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter c;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    static AiAutoSendActivity()
    {
        return;
    }

    public AiAutoSendActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = new com.yunke.helper.ui.materialHome.aiWork.f(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.R(p0);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity.S(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding L(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter M(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel N(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p0)
    {
        return p0.Q();
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel Q()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel) this.b.getValue());
    }

    private static final void R(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel.d(p3.Q(), 1, 0, 2, 0);
        return;
    }

    private static final void S(com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        if (p4.getId() == 2131364626) {
            if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
                boolean v3_3 = p2.c;
                com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter v4_1 = 0;
                if (!v3_3) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    v3_3 = 0;
                }
                boolean v3_6 = ((com.yunke.common.net.entity.AutoReplyHistoryEntity) v3_3.getData().get(p5));
                if (!v3_6.isTiktokType()) {
                    if (!v3_6.isXHSType()) {
                        boolean v3_7 = p2.c;
                        if (v3_7) {
                            v4_1 = v3_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        if (com.yunke.helper.task.m4.p4(p2, ((com.yunke.common.net.entity.AutoReplyHistoryEntity) v4_1.getData().get(p5)).getNickName())) {
                            p2.finish();
                        }
                    } else {
                        com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$onItemChildClickListener$1$2(v3_6), "小红书查询好友");
                        return;
                    }
                } else {
                    com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$onItemChildClickListener$1$1(v3_6), "抖音查询好友");
                    return;
                }
            } else {
                com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter v4_6 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(p2).M(v4_6).N(v4_6).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(p2)).P();
                return;
            }
        }
        return;
    }

    private final void initLiveData()
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel.k(this.Q(), 0, 1, 0);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoSendViewModel.d(this.Q(), 1, 0, 2, 0);
        this.Q().f();
        this.Q().a("1");
        this.Q().i().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$1(this)));
        this.Q().getHistoryLiveData().observeStatus(this, new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$2(this));
        this.Q().e().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$3(this)));
        this.Q().getHistoryLiveData().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$4(this)));
        this.Q().b().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initLiveData$5(this)));
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.g(this));
        androidx.recyclerview.widget.RecyclerView v0_2 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter();
        this.c = v0_2;
        v0_2.addChildClickViewIds(new int[] {2131364626}));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.c;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        v0_3.setOnItemChildClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this, 1, 0));
        androidx.recyclerview.widget.RecyclerView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_7 = v0_6.rv;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AutoReplyHistoryAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_7.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener O()
    {
        return this.d;
    }

    public final android.content.Intent P(String p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "type");
        android.content.Intent v1_1 = new android.content.Intent();
        v1_1.putExtra("type", p4);
        v1_1.setClass(this, com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity);
        if (kotlin.jvm.internal.Intrinsics.areEqual(p4, "2")) {
            int v4_3 = com.yunke.repository.db.AppDB.Companion.get(this).getAutoReplyGroupDao();
            String v0_2 = com.yunke.login.m1.a().userId;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "getNotNullAPPUser().userId");
            int v4_4 = v4_3.autoReplyGroupQueryGroupName("默认应答", v0_2);
            if (v4_4 != 0) {
                v1_1.putExtra("groupId", v4_4.getId());
            }
        }
        return v1_1;
    }

    public final void T(boolean p7)
    {
        com.lihang.ShadowLayout v0_0 = this.a;
        android.content.res.Resources v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3_2;
        if (p7 == 0) {
            v3_2 = "立即开启";
        } else {
            v3_2 = "立即关闭";
        }
        v0_0.tvBtn.setText(v3_2);
        com.lihang.ShadowLayout v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5;
        com.lihang.ShadowLayout v0_2 = v0_1.tvBtn;
        int v3_0 = this.getResources();
        int v4 = 2131100626;
        if (p7 == 0) {
            v5 = 2131100721;
        } else {
            v5 = 2131100626;
        }
        v0_2.setTextColor(v3_0.getColor(v5));
        com.lihang.ShadowLayout v0_3 = this.a;
        if (v0_3 != null) {
            v1_0 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        com.lihang.ShadowLayout v0_4 = v1_0.slBtn;
        android.content.res.Resources v1_1 = this.getResources();
        if (p7 != 0) {
            v4 = 2131100677;
        }
        v0_4.setLayoutBackground(v1_1.getColor(v4));
        return;
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$initView$1(this));
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.slBtn.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.slPermission.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.ivAdd.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clLeft.setOnClickListener(this);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clRight.setOnClickListener(this);
        android.widget.TextView v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.ivL.setSelected(1);
        android.widget.TextView v0_13 = this.a;
        if (v0_13 != null) {
            v1 = v0_13;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvL.setSelected(1);
        return;
    }

    public void onClick(android.view.View p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v8_30;
        com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding v0_0 = 0;
        if (p8 == null) {
            v8_30 = 0;
        } else {
            v8_30 = Integer.valueOf(p8.getId());
        }
        int v1_0 = this.a;
        if (v1_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v1_2 = v1_0.slBtn.getId();
        if ((v8_30 == null) || (v8_30.intValue() != v1_2)) {
            int v1_7 = this.a;
            if (v1_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_7 = 0;
            }
            int v1_9 = v1_7.ivAdd.getId();
            if ((v8_30 == null) || (v8_30.intValue() != v1_9)) {
                int v1_13 = this.a;
                if (v1_13 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_13 = 0;
                }
                int v1_15 = v1_13.slPermission.getId();
                if ((v8_30 == null) || (v8_30.intValue() != v1_15)) {
                    int v1_16 = this.a;
                    if (v1_16 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_16 = 0;
                    }
                    int v1_18 = v1_16.clLeft.getId();
                    if ((v8_30 == null) || (v8_30.intValue() != v1_18)) {
                        int v1_3 = this.a;
                        if (v1_3 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_3 = 0;
                        }
                        int v1_5 = v1_3.clRight.getId();
                        if ((v8_30 != null) && (v8_30.intValue() == v1_5)) {
                            androidx.constraintlayout.widget.ConstraintLayout v8_16 = this.a;
                            if (v8_16 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_16 = 0;
                            }
                            v8_16.ivL.setSelected(0);
                            androidx.constraintlayout.widget.ConstraintLayout v8_18 = this.a;
                            if (v8_18 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_18 = 0;
                            }
                            v8_18.tvL.setSelected(0);
                            androidx.constraintlayout.widget.ConstraintLayout v8_20 = this.a;
                            if (v8_20 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_20 = 0;
                            }
                            v8_20.ivR.setSelected(1);
                            androidx.constraintlayout.widget.ConstraintLayout v8_22 = this.a;
                            if (v8_22 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_22 = 0;
                            }
                            v8_22.tvR.setSelected(1);
                            androidx.constraintlayout.widget.ConstraintLayout v8_24 = this.a;
                            if (v8_24 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_24 = 0;
                            }
                            v8_24.clData.setVisibility(8);
                            androidx.constraintlayout.widget.ConstraintLayout v8_26 = this.a;
                            if (v8_26 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_26 = 0;
                            }
                            v8_26.ivAdd.setVisibility(8);
                            androidx.constraintlayout.widget.ConstraintLayout v8_28 = this.a;
                            if (v8_28 != null) {
                                v0_0 = v8_28;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.clTutorial.setVisibility(0);
                        }
                        return;
                    } else {
                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = this.a;
                        if (v8_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_1 = 0;
                        }
                        v8_1.ivL.setSelected(1);
                        androidx.constraintlayout.widget.ConstraintLayout v8_3 = this.a;
                        if (v8_3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_3 = 0;
                        }
                        v8_3.tvL.setSelected(1);
                        androidx.constraintlayout.widget.ConstraintLayout v8_5 = this.a;
                        if (v8_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_5 = 0;
                        }
                        v8_5.ivR.setSelected(0);
                        androidx.constraintlayout.widget.ConstraintLayout v8_7 = this.a;
                        if (v8_7 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_7 = 0;
                        }
                        v8_7.tvR.setSelected(0);
                        androidx.constraintlayout.widget.ConstraintLayout v8_9 = this.a;
                        if (v8_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_9 = 0;
                        }
                        v8_9.clData.setVisibility(0);
                        androidx.constraintlayout.widget.ConstraintLayout v8_11 = this.a;
                        if (v8_11 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v8_11 = 0;
                        }
                        v8_11.clTutorial.setVisibility(8);
                        androidx.constraintlayout.widget.ConstraintLayout v8_13 = this.a;
                        if (v8_13 != null) {
                            v0_0 = v8_13;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v0_0.ivAdd.setVisibility(0);
                        return;
                    }
                } else {
                    this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity));
                    return;
                }
            } else {
                com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding v0_3 = Boolean.FALSE;
                new com.lxj.xpopup.XPopup$Builder(this).M(v0_3).N(v0_3).r(new com.yunke.helper.dialog.AnswerTypeDialog(this, "新建应答方案", "新建默认回复").b0(new com.yunke.helper.ui.materialHome.aiWork.AiAutoSendActivity$onClick$1(this))).P();
                return;
            }
        } else {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(this.Q().e().getValue(), Boolean.TRUE)) {
                androidx.constraintlayout.widget.ConstraintLayout v8_36 = this.Q().n(this);
                this.Q().p(this, (v8_36 ^ 1));
                this.T((v8_36 ^ 1));
                return;
            } else {
                this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AutoAnswerPermissionCheckActivity));
                return;
            }
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.Q().f();
        this.Q().a("1");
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiAutoSendBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…this@AiAutoSendActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.d = p2;
        return;
    }
}
