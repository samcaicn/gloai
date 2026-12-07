package com.yunke.helper.ui.materialHome.aiWork;
public final class AiWeChatGrowthActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int d = 8;
    private com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding a;
    private final kotlin.Lazy b;
    private com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatGrowthAdapter c;

    static AiWeChatGrowthActivity()
    {
        return;
    }

    public AiWeChatGrowthActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$special$$inlined$viewModels$default$3(0, this));
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity p0)
    {
        com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity.L(p0);
        return;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel K()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AiCustomerProfileAnalysisViewModel) this.b.getValue());
    }

    private static final void L(com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.N();
        return;
    }

    private final void N()
    {
        com.yunke.view.YunkeNumberTextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3 = 0;
        v0_0.srlRefresh.setRefreshing(0);
        String v4_0 = "";
        com.yunke.view.YunkeNumberTextView v0_1 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_list", "");
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            com.yunke.view.YunkeNumberTextView v0_3 = ((java.util.List) new com.google.gson.Gson().fromJson(v0_1, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$showHistoryList$list$1().getType()));
            int v5_3 = this.c;
            if (v5_3 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                v5_3 = 0;
            }
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type kotlin.collections.MutableList<com.yunke.common.net.entity.AIWeChatGrowthLocalityEntity>");
            v5_3.setNewInstance(kotlin.jvm.internal.TypeIntrinsics.asMutableList(v0_3));
        }
        com.yunke.view.YunkeNumberTextView v0_6 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_time_number", "");
        if (!android.text.TextUtils.isEmpty(v0_6)) {
            int v5_8;
            com.yunke.view.YunkeNumberTextView v0_9;
            com.yunke.view.YunkeNumberTextView v0_8 = ((com.yunke.common.net.entity.AIWeChatGrowthLocalityTimeEntity) new com.google.gson.Gson().fromJson(v0_6, new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$showHistoryList$timeBean$1().getType()));
            if (v0_8 == null) {
                v0_9 = 0;
                v5_8 = 0;
            } else {
                String v4_1 = v0_8.getTodayNumber();
                v5_8 = v0_8.getAllNumber();
                v4_0 = v0_8.getToday();
                v0_9 = v4_1;
            }
            if (kotlin.jvm.internal.Intrinsics.areEqual(java.text.DateFormat.getDateInstance(3, java.util.Locale.getDefault()).format(new java.util.Date()), v4_0)) {
                v3 = v0_9;
            }
            com.yunke.view.YunkeNumberTextView v0_12 = this.a;
            if (v0_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_12 = 0;
            }
            v0_12.tvInteraction.setText(String.valueOf(v5_8));
            com.yunke.view.YunkeNumberTextView v0_14 = this.a;
            if (v0_14 != null) {
                v2 = v0_14;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2.tvNowInteraction.setText(String.valueOf(v3));
        }
        return;
    }

    private final void initLiveData()
    {
        this.K().e();
        return;
    }

    private final void initRv()
    {
        androidx.recyclerview.widget.RecyclerView v0_0 = this.a;
        String v2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.srlRefresh.setOnRefreshListener(new com.yunke.helper.ui.materialHome.aiWork.s1(this));
        androidx.recyclerview.widget.RecyclerView v0_2 = new com.yunke.helper.ui.materialHome.aiWork.adapter.AiWxChatGrowthAdapter();
        this.c = v0_2;
        v0_2.addChildClickViewIds(new int[] {2131364611, 2131364581}));
        androidx.recyclerview.widget.RecyclerView v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_6 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_6 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_6);
        v0_6.setDrawable(v3_6);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.rv.addItemDecoration(v0_6);
        androidx.recyclerview.widget.RecyclerView v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_8 = v0_7.rv;
        String v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_8.setAdapter(v2);
        this.N();
        return;
    }

    public final void M(android.app.Activity p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "activity");
        new com.lxj.xpopup.XPopup$Builder(p4).r(new com.yunke.helper.dialog.AiPointReminderDialog(p4, p5).a0(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$showAiDialog$1(p5, p4, this))).P();
        return;
    }

    public final void O(android.app.Activity p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p13, "activity");
        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.j(this, 1)) {
            com.yunke.helper.script.Script v13_1 = com.yunke.common.utils.b0.h("key_ai_wechat_growth_setting", "");
            String v0_2 = new StringBuilder();
            v0_2.append("json==");
            v0_2.append(v13_1);
            com.yunke.util.j.a("AI微信成长初始json", v0_2.toString());
            if (com.blankj.utilcode.util.h.R("com.tencent.mm")) {
                String v0_7;
                if (!android.text.TextUtils.isEmpty(v13_1)) {
                    v0_7 = v13_1;
                } else {
                    v0_7 = com.yunke.util.GsonUtils.a.d(new com.yunke.repository.model.WeChatGrowthTaskModel(0, 0, 0, 0, 0, 0, 0, 127, 0));
                }
                StringBuilder v2_4 = new StringBuilder();
                v2_4.append("json==");
                v2_4.append(v13_1);
                com.yunke.util.j.a("AI微信成长任务传入json", v2_4.toString());
                com.yunke.helper.script.Script.a.D(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$startTask$1(v0_7), "AI微信成长");
                return;
            } else {
                com.yunke.helper.util.f.a("未安装微信");
                return;
            }
        } else {
            return;
        }
    }

    protected void initView()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.titleBar.D(new com.yunke.helper.ui.materialHome.aiWork.AiWeChatGrowthActivity$initView$1(this));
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
        androidx.constraintlayout.widget.ConstraintLayout v8_4;
        com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v0_0 = 0;
        if (p8 == null) {
            v8_4 = 0;
        } else {
            v8_4 = Integer.valueOf(p8.getId());
        }
        com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1_1 = this.a;
        if (v1_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_1 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1_3 = v1_1.clLeft.getId();
        if ((v8_4 == null) || (v8_4.intValue() != v1_3)) {
            com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1_4 = this.a;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1_6 = v1_4.clRight.getId();
            if ((v8_4 == null) || (v8_4.intValue() != v1_6)) {
                com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v1_0 = this.a;
                if (v1_0 != null) {
                    v0_0 = v1_0;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding v0_2 = v0_0.ivStart.getId();
                if ((v8_4 != null) && (v8_4.intValue() == v0_2)) {
                    this.O(this);
                }
                return;
            } else {
                androidx.constraintlayout.widget.ConstraintLayout v8_18 = this.a;
                if (v8_18 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_18 = 0;
                }
                v8_18.ivL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_20 = this.a;
                if (v8_20 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_20 = 0;
                }
                v8_20.tvL.setSelected(0);
                androidx.constraintlayout.widget.ConstraintLayout v8_22 = this.a;
                if (v8_22 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_22 = 0;
                }
                v8_22.ivR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_24 = this.a;
                if (v8_24 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_24 = 0;
                }
                v8_24.tvR.setSelected(1);
                androidx.constraintlayout.widget.ConstraintLayout v8_26 = this.a;
                if (v8_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_26 = 0;
                }
                v8_26.clData.setVisibility(8);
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
            androidx.constraintlayout.widget.ConstraintLayout v8_5 = this.a;
            if (v8_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_5 = 0;
            }
            v8_5.ivL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_7 = this.a;
            if (v8_7 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_7 = 0;
            }
            v8_7.tvL.setSelected(1);
            androidx.constraintlayout.widget.ConstraintLayout v8_9 = this.a;
            if (v8_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_9 = 0;
            }
            v8_9.ivR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_12 = this.a;
            if (v8_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_12 = 0;
            }
            v8_12.tvR.setSelected(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_14 = this.a;
            if (v8_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v8_14 = 0;
            }
            v8_14.clData.setVisibility(0);
            androidx.constraintlayout.widget.ConstraintLayout v8_16 = this.a;
            if (v8_16 != null) {
                v0_0 = v8_16;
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
        this.K().b();
        this.N();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAiWeChatGrowBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…@AiWeChatGrowthActivity))");
        this.a = v0_2;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.setRootView(v0_2.getRoot());
        return 0;
    }
}
