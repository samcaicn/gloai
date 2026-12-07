package com.yunke.helper.ui.materialHome.aiWork;
public final class AiTiktokGrowUpActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int h = 8;
    private com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokGrowthAdapter c;
    private final String d;
    private com.yunke.repository.model.TiktokGrowUpSettingEntity e;
    private boolean f;
    private final kotlin.Lazy g;

    static AiTiktokGrowUpActivity()
    {
        return;
    }

    public AiTiktokGrowUpActivity()
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity v0_1 = ;
v0_1.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$2(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$1(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$3(0, v0_1));
        v0_1.d = "dy";
        v0_1.e = new com.yunke.repository.model.TiktokGrowUpSettingEntity(0, "dy", 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 268435453, 0);
        v0_1.g = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$5(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$4(v0_1), new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$special$$inlined$viewModels$default$6(0, v0_1));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity.V(p0);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding K(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.repository.model.TiktokGrowUpSettingEntity L(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        return p0.e;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokGrowthAdapter M(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        return p0.c;
    }

    public static final synthetic String N(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel O(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        return p0.T();
    }

    public static final synthetic void P(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0, com.yunke.repository.model.TiktokGrowUpSettingEntity p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void Q(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0, boolean p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void R(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0, boolean p1)
    {
        p0.X(p1);
        return;
    }

    public static final synthetic void S(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p0)
    {
        p0.Z();
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel T()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.GrowUpModel) this.b.getValue());
    }

    private final com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM U()
    {
        return ((com.yunke.helper.ui.tiktok.viewmodel.TiktokTokerVideoVM) this.g.getValue());
    }

    private static final void V(com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.X(1);
        return;
    }

    private final void X(boolean p3)
    {
        this.T().e(p3, this.d);
        return;
    }

    private final void Z()
    {
        com.yunke.util.j.a("抖音成长", "-----进入设置");
        this.startActivity(new android.content.Intent(this, com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpSettingNewActivity));
        return;
    }

    private final void initLiveData()
    {
        this.T().b().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$initLiveData$1(this)));
        this.T().j().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$initLiveData$2(this)));
        this.T().d().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$initLiveData$3(this)));
        return;
    }

    private final void initRv()
    {
        com.yunke.helper.widget.EmptyTaskView v0_1 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokGrowthAdapter();
        this.c = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131364611, 2131364581}));
        com.yunke.helper.widget.EmptyTaskView v0_2 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.adapter.AiTiktokGrowthAdapter v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.widget.EmptyTaskView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        com.yunke.helper.widget.EmptyTaskView v0_5 = v0_4.rv;
        String v3_2 = this.c;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_2 = 0;
        }
        v0_5.setAdapter(v3_2);
        com.yunke.helper.widget.EmptyTaskView v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.t(this));
        com.yunke.helper.widget.EmptyTaskView v0_8 = this.c;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_8 = 0;
        }
        v0_8.setAnimationEnable(1);
        com.yunke.helper.widget.EmptyTaskView v0_9 = this.c;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_9 = 0;
        }
        v0_9.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        com.yunke.helper.widget.EmptyTaskView v0_10 = this.c;
        if (v0_10 != null) {
            v2_0 = v0_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v2_0.setEmptyView(new com.yunke.helper.widget.EmptyTaskView(this, 2131233174, "暂无记录"));
        return;
    }

    public final void W(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        new com.lxj.xpopup.XPopup$Builder(p4).r(new com.yunke.helper.dialog.AiPointReminderDialog(p4, p5).a0(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$showAiDialog$1(p5, p4, this))).P();
        return;
    }

    public final void Y(android.app.Activity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "activity");
        if (com.yunke.helper.accessibility.n.H0(com.yunke.helper.accessibility.n.o0())) {
            int v8_1 = com.yunke.util.GsonUtils.a.d(this.e);
            String v0_2 = new StringBuilder();
            v0_2.append("json==");
            v0_2.append(v8_1);
            com.yunke.util.j.a("AI抖音成长任务传入json", v0_2.toString());
            kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getMainScope(), 0, 0, new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$startTask$1(this, 0), 3, 0);
            return;
        } else {
            String v0_4 = Boolean.FALSE;
            new com.lxj.xpopup.XPopup$Builder(this).M(v0_4).N(v0_4).Z(1).r(new com.yunke.helper.dialog.PermissionDialog(this)).P();
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiTiktokGrowUpActivity$initView$1(this));
        this.initRv();
        this.initLiveData();
        android.widget.TextView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.ivStart.setOnClickListener(this);
        android.widget.TextView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.clLeft.setOnClickListener(this);
        android.widget.TextView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.clRight.setOnClickListener(this);
        android.widget.TextView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivL.setSelected(1);
        android.widget.TextView v0_9 = this.a;
        if (v0_9 != null) {
            v1 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.tvL.setSelected(1);
        return;
    }

    public void onClick(android.view.View p8)
    {
        androidx.constraintlayout.widget.ConstraintLayout v8_9;
        com.yunke.helper.utils.AiDialogUtil v0_0 = 0;
        if (p8 == null) {
            v8_9 = 0;
        } else {
            v8_9 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1_3 = v1_1.clLeft.getId();
        if ((v8_9 == null) || (v8_9.intValue() != v1_3)) {
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1_6 = v1_4.clRight.getId();
            if ((v8_9 == null) || (v8_9.intValue() != v1_6)) {
                com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding v1_0 = this.a;
                if (v1_0 != null) {
                    v0_0 = v1_0;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.utils.AiDialogUtil v0_2 = v0_0.ivStart.getId();
                if ((v8_9 != null) && (v8_9.intValue() == v0_2)) {
                    if (this.f) {
                        androidx.constraintlayout.widget.ConstraintLayout v8_6 = this.U().c();
                        if (v8_6 <= null) {
                            if (v8_6 != -1) {
                                this.Y(this);
                            } else {
                                com.yunke.helper.utils.AiDialogUtil.a.a(this, this.U().b());
                                return;
                            }
                        } else {
                            this.W(this, v8_6);
                            return;
                        }
                    } else {
                        this.Z();
                        return;
                    }
                }
                return;
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v8_23 = this.a;
                if (v8_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_23 = 0;
                }
                v8_23.ivL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_25 = this.a;
                if (v8_25 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_25 = 0;
                }
                v8_25.tvL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_27 = this.a;
                if (v8_27 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_27 = 0;
                }
                v8_27.ivR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_29 = this.a;
                if (v8_29 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_29 = 0;
                }
                v8_29.tvR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_31 = this.a;
                if (v8_31 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_31 = 0;
                }
                v8_31.clData.setVisibility(8);
                androidx.constraintlayout.widget.ConstraintLayout v8_1 = this.a;
                if (v8_1 != null) {
                    v0_0 = v8_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.clTutorial.setVisibility(0);
                return;
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v8_10 = this.a;
            if (v8_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_10 = 0;
            }
            v8_10.ivL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_12 = this.a;
            if (v8_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_12 = 0;
            }
            v8_12.tvL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_14 = this.a;
            if (v8_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_14 = 0;
            }
            v8_14.ivR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_17 = this.a;
            if (v8_17 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_17 = 0;
            }
            v8_17.tvR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_19 = this.a;
            if (v8_19 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_19 = 0;
            }
            v8_19.clData.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_21 = this.a;
            if (v8_21 != null) {
                v0_0 = v8_21;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v0_0.clTutorial.setVisibility(8);
            return;
        }
    }

    protected void onResume()
    {
        super.onResume();
        this.X(1);
        this.T().i(this.d);
        this.T().a(29);
        this.U().e();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiTiktokGrowUpBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…@AiTiktokGrowUpActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
