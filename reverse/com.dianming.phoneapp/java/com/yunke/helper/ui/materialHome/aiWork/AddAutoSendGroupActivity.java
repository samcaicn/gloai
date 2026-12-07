package com.yunke.helper.ui.materialHome.aiWork;
public final class AddAutoSendGroupActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int o = 8;
    private com.yunke.helper.ui.databinding.ActivityAddAnswerBinding a;
    private final kotlin.Lazy b;
    private com.zhy.view.flowlayout.b c;
    private com.zhy.view.flowlayout.b d;
    private com.zhy.view.flowlayout.b e;
    private com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter f;
    private java.util.ArrayList g;
    private int h;
    private String i;
    private String j;
    private long k;
    private long l;
    private boolean m;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener n;

    static AddAutoSendGroupActivity()
    {
        return;
    }

    public AddAutoSendGroupActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel), new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$special$$inlined$viewModels$default$3(0, this));
        this.i = "";
        this.j = "";
        this.m = 1;
        this.n = new com.yunke.helper.ui.materialHome.aiWork.b(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, android.view.View p1)
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.u0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.t0(p0, p1, p2);
        return;
    }

    public static synthetic void L(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, android.widget.CompoundButton p1, boolean p2)
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.s0(p0, p1, p2);
        return;
    }

    public static synthetic void M(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.v0(p0, p1, p2, p3);
        return;
    }

    public static synthetic void N(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, android.widget.TextView p1, java.util.Date p2, android.view.View p3)
    {
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity.z0(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.ActivityAddAnswerBinding O(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter P(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.f;
    }

    public static final synthetic int Q(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.h;
    }

    public static final synthetic com.zhy.view.flowlayout.b R(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.c;
    }

    public static final synthetic java.util.ArrayList S(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.g;
    }

    public static final synthetic String T(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel U(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        return p0.m0();
    }

    public static final synthetic void V(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, java.util.List p1)
    {
        p0.n0(p1);
        return;
    }

    public static final synthetic void W(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, java.util.ArrayList p1)
    {
        p0.o0(p1);
        return;
    }

    public static final synthetic void X(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0)
    {
        p0.p0();
        return;
    }

    public static final synthetic void Y(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, long p1)
    {
        p0.l = p1;
        return;
    }

    public static final synthetic void Z(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, long p1)
    {
        p0.k = p1;
        return;
    }

    public static final synthetic void a0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, java.util.ArrayList p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void b0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, String p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void c0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p0, int p1, int p2)
    {
        p0.swapItem(p1, p2);
        return;
    }

    private final String i0(java.util.ArrayList p10, boolean p11)
    {
        String v10_1 = kotlin.collections.CollectionsKt.joinToString$default(p10, ",", 0, 0, 0, 0, 0, 62, 0);
        com.yunke.util.LogUtils.a.c(v10_1);
        return v10_1;
    }

    private final void initLiveData()
    {
        this.m0().r(this.h);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel.m(this.m0(), 0, 1, 0);
        this.m0().q().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLiveData$1(this)));
        this.m0().k().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLiveData$2(this)));
        this.m0().h().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLiveData$3(this)));
        this.m0().j().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLiveData$4(this)));
        this.m0().i().observe(this, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLiveData$5(this)));
        return;
    }

    private final String l0(java.util.Date p3)
    {
        String v3_1 = new java.text.SimpleDateFormat("HH:mm").format(p3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "format.format(date)");
        return v3_1;
    }

    private final com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel m0()
    {
        return ((com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel) this.b.getValue());
    }

    private final void n0(java.util.List p3)
    {
        com.yunke.util.LogUtils.a.c("initAccurateAdapter-----");
        this.e = new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initAccurateAdapter$1(p3, this);
        com.zhy.view.flowlayout.TagFlowLayout v3_1 = this.a;
        String v0_1 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v3_2 = v3_1.tgAccurate;
        String v1_1 = this.e;
        if (v1_1 != null) {
            v0_1 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAccurateFlowAdapter");
        }
        v3_2.setAdapter(v0_1);
        return;
    }

    private final void o0(java.util.ArrayList p3)
    {
        this.d = new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initFuzzAdapter$1(p3, this);
        com.zhy.view.flowlayout.TagFlowLayout v3_1 = this.a;
        String v0_2 = 0;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v3_3 = v3_1.tgFuzz;
        String v1_0 = this.d;
        if (v1_0 != null) {
            v0_2 = v1_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mFuzzFlowAdapter");
        }
        v3_3.setAdapter(v0_2);
        return;
    }

    private final void p0()
    {
        this.c = new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initLabelAdapter$1(this, this.g);
        com.zhy.view.flowlayout.TagFlowLayout v0_2 = this.a;
        String v1_1 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        com.zhy.view.flowlayout.TagFlowLayout v0_1 = v0_2.glLable;
        String v2_0 = this.c;
        if (v2_0 != null) {
            v1_1 = v2_0;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
        }
        v0_1.setAdapter(v1_1);
        return;
    }

    private final void q0()
    {
        this.f = new com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMessage.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.f;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {2131365517}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.f;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemChildClickListener(this.n);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.rvMessage.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rvMessage;
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v1_1 = this.f;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    private final void r0()
    {
        com.yunke.view.TitlebarUI v0_0 = this.a;
        com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initTitle$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v3_1;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "1")) {
            v3_1 = "默认应答";
        } else {
            v3_1 = "新建应答方案";
        }
        v0_0.titleBar.a(this, v3_1);
        com.yunke.view.TitlebarUI v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.titleBar.setBackground(androidx.core.content.ContextCompat.getColor(this, 2131100676));
        if (this.h > 0) {
            com.yunke.view.TitlebarUI v0_4 = this.a;
            if (v0_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_4 = 0;
            }
            v0_4.titleBar.setRightIvResId(2131231359);
        }
        com.yunke.view.TitlebarUI v0_6 = this.a;
        if (v0_6 != null) {
            v1_0 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.titleBar.setTitleClickListener(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$initTitle$1(this));
        return;
    }

    private static final void s0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            com.zhy.view.flowlayout.TagFlowLayout v3_3 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v4_1 = 0;
            if (v3_3 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_3 = 0;
            }
            v3_3.labelRadio.setChecked(0);
            com.zhy.view.flowlayout.TagFlowLayout v3_1 = p2.a;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.glLable.setVisibility(8);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(8);
        }
        return;
    }

    private final void swapItem(int p6, int p7)
    {
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v0_0 = this.f;
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v0_0 = 0;
        }
        com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v0_3 = ((String) v0_0.getItem(p6));
        int v7_1 = (p7 + p6);
        if (v7_1 >= 0) {
            int v3_0 = this.f;
            if (v3_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
                v3_0 = 0;
            }
            if (v7_1 < v3_0.getData().size()) {
                int v3_3 = this.f;
                if (v3_3 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
                    v3_3 = 0;
                }
                int v3_5 = ((String) v3_3.getItem(v7_1));
                int v4 = this.f;
                if (v4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
                    v4 = 0;
                }
                v4.setData(p6, v3_5);
                int v3_6 = this.f;
                if (v3_6 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
                    v3_6 = 0;
                }
                v3_6.setData(v7_1, v0_3);
                com.yunke.helper.ui.notificationAuto.adapter.AutoAnswerChatMessageAdapter v0_1 = this.f;
                if (v0_1 != null) {
                    v1 = v0_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
                }
                v1.notifyItemMoved(p6, v7_1);
            }
        }
        return;
    }

    private static final void t0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p2, android.widget.CompoundButton p3, boolean p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p4 != null) {
            android.widget.RadioButton v3_1 = p2.a;
            com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v4_1 = 0;
            if (v3_1 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_1 = 0;
            }
            v3_1.allRadio.setChecked(0);
            android.widget.TextView v2_1 = p2.a;
            if (v2_1 != null) {
                v4_1 = v2_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v4_1.tvLabel.setVisibility(0);
        }
        return;
    }

    private static final void u0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p21, android.view.View p22)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "this$0");
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_17 = p21.f;
        boolean v2_0 = 0;
        if (v1_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mChattingMessageAdapter");
            v1_17 = 0;
        }
        if (v1_17.getData().size() != 0) {
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_9 = p21.a;
            if (v1_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_9 = 0;
            }
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_16 = v1_9.editSuffix.getText().toString();
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v4_2 = p21.a;
            if (v4_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v4_2 = 0;
            }
            if (!v4_2.switchSuffix.isChecked()) {
                v1_16 = "";
            } else {
                if (android.text.TextUtils.isEmpty(v1_16)) {
                    v1_16 = "[此消息来自营销数智员工回复]";
                }
            }
            String v11_3 = v1_16;
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_20 = p21.m0().i().getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_20, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            java.util.ArrayList v14_1 = p21.h0(((java.util.ArrayList) v1_20));
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_24 = p21.m0().j().getValue();
            kotlin.jvm.internal.Intrinsics.checkNotNull(v1_24, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            java.util.ArrayList v15_1 = p21.h0(((java.util.ArrayList) v1_24));
            if (kotlin.collections.CollectionsKt.intersect(v14_1, kotlin.collections.CollectionsKt.toSet(v15_1)).isEmpty()) {
                if ((v14_1.isEmpty()) && (v15_1.isEmpty())) {
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_32 = p21.a;
                    if (v1_32 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_32 = 0;
                    }
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_32.editGroupName.getText().toString(), "默认应答")) {
                        com.yunke.common.util.a.b(p21, "请设置关键词！");
                        return;
                    }
                }
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_37 = p21.a;
                if (v1_37 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_37 = 0;
                }
                boolean v19_1 = v1_37.clChooseType.e((p21.m ^ 1));
                com.yunke.common.utils.f.c(p21);
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_39 = p21.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v1_39);
                String v10_2 = p21.i0(v1_39, 0);
                java.util.ArrayList v16_0 = p21.k0();
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_2 = p21.a;
                if (v1_2 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_2 = 0;
                }
                boolean v18_0 = v1_2.switchAiModel.isChecked();
                com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_4 = p21.a;
                if (v1_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_4 = 0;
                }
                int v17_0 = v1_4.switchKnowledgeBase.isChecked();
                if (p21.h <= 0) {
                    boolean v12_0 = v11_3;
                    String v11_0 = v10_2;
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_8 = p21.m0();
                    String v5_0 = p21.a;
                    if (v5_0 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_0 = 0;
                    }
                    String v5_3 = v5_0.editGroupName.getText().toString();
                    long v6_0 = p21.k;
                    long v8 = p21.l;
                    String v10_0 = p21.a;
                    if (v10_0 != null) {
                        v2_0 = v10_0;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    boolean v2_2 = v2_0.switch3.isChecked();
                    java.util.ArrayList v0_3 = p21.m0().k().getValue();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                    v1_8.e(v5_3, v6_0, v8, v11_0, v12_0, v2_2, v14_1, v15_1, ((java.util.ArrayList) v0_3), v16_0, v17_0, v18_0, v19_1);
                    return;
                } else {
                    com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v1_10 = p21.m0();
                    String v5_4 = p21.h;
                    long v6_1 = p21.a;
                    if (v6_1 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v6_1 = 0;
                    }
                    long v6_4 = v6_1.editGroupName.getText().toString();
                    long v7 = p21.k;
                    boolean v12_2 = v11_3;
                    String v11_2 = v10_2;
                    long v9 = p21.l;
                    java.util.ArrayList v13_1 = p21.a;
                    if (v13_1 != null) {
                        v2_0 = v13_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    java.util.ArrayList v13_2 = v2_0.switch3.isChecked();
                    java.util.ArrayList v0_7 = p21.m0().k().getValue();
                    kotlin.jvm.internal.Intrinsics.checkNotNull(v0_7, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
                    v1_10.A(v5_4, v6_4, v7, v9, v11_2, v12_2, v13_2, v14_1, v15_1, ((java.util.ArrayList) v0_7), v16_0, v17_0, v18_0, v19_1);
                    return;
                }
            } else {
                com.yunke.common.util.a.b(p21, "关键词重复，请重新输入！");
                return;
            }
        } else {
            com.yunke.common.util.a.b(p21, "请设置应答内容！");
            return;
        }
    }

    private static final void v0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p3, com.chad.library.adapter.base.BaseQuickAdapter p4, android.view.View p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "view");
        if (p5.getId() == 2131365517) {
            new com.lxj.xpopup.XPopup$Builder(p3).F(p5).S(Boolean.FALSE).n0(5).r(new com.yunke.helper.dialog.NewsGroupDeleteDialog(p3, 0, 2, 0).j0(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$onItemChildClickListener$1$1(p3, p6))).P();
        }
        return;
    }

    private final void x0()
    {
        java.util.HashSet v4_1 = new java.util.HashSet();
        java.util.ArrayList v0_9 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        java.util.ArrayList v5_1 = new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v0_9)) {
            v5_1.addAll(((java.util.Collection) new com.google.gson.Gson().fromJson(v0_9, new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$showSelectLabel$1().getType())));
        }
        java.util.ArrayList v0_3 = this.g;
        if (v0_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v0_3);
            if (v0_3.size() > 0) {
                java.util.ArrayList v0_5 = this.g;
                kotlin.jvm.internal.Intrinsics.checkNotNull(v0_5);
                v4_1.addAll(v0_5);
            }
        }
        new com.yunke.helper.ui.SelectLabel2Dialog("选择微信标签", "更新微信好友标签", this, v4_1, v5_1).g(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$showSelectLabel$2(this)).show();
        return;
    }

    private final void y0(android.widget.TextView p4)
    {
        boolean[] v0_1 = new boolean[6];
        v0_1 = {0, 0, 0, 1, 1, 0};
        new m.b(this, new com.yunke.helper.ui.materialHome.aiWork.a(this, p4)).G("请选择时间").E(-16777216).x(android.graphics.Color.parseColor("#1D7BFF")).h(android.graphics.Color.parseColor("#1D7BFF")).H(v0_1).b().x();
        return;
    }

    private static final void z0(com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity p3, android.widget.TextView p4, java.util.Date p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "$view");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p5, "date");
        String v6_3 = p3.l0(p5);
        if (!android.text.TextUtils.isEmpty(v6_3)) {
            long v0_0 = p4.getId();
            String v1_0 = p3.a;
            if (v1_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_0 = 0;
            }
            if (v0_0 != v1_0.tvStartTime.getId()) {
                p3.l = p5.getTime();
            } else {
                p3.k = p5.getTime();
            }
            com.yunke.util.LogUtils v3_1 = com.yunke.util.LogUtils.a;
            long v0_4 = new StringBuilder();
            v0_4.append("time: ");
            v0_4.append(v6_3);
            v3_1.c(v0_4.toString());
            long v0_6 = p5.getTime();
            String v5_2 = new StringBuilder();
            v5_2.append("timeLong: ");
            v5_2.append(v0_6);
            v3_1.c(v5_2.toString());
            p4.setText(v6_3);
        }
        return;
    }

    public final void d0(boolean p4)
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clNotTime.setSelected(p4);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvFive.setSelected(p4);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v4_1;
        if (p4 == 0) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v1.ivFive.setVisibility(v4_1);
        return;
    }

    public final void e0(boolean p4)
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clTime.setSelected(p4);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTen.setSelected(p4);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v4_1;
        if (p4 == 0) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v1.ivTen.setVisibility(v4_1);
        return;
    }

    public final void f0(boolean p4)
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clTime2.setSelected(p4);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvFifteen.setSelected(p4);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v4_1;
        if (p4 == 0) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v1.ivFifteen.setVisibility(v4_1);
        return;
    }

    public final void g0(boolean p4)
    {
        android.widget.ImageView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clTime3.setSelected(p4);
        android.widget.ImageView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvThirty.setSelected(p4);
        android.widget.ImageView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        int v4_1;
        if (p4 == 0) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        v1.ivThirty.setVisibility(v4_1);
        return;
    }

    public final java.util.ArrayList h0(java.util.ArrayList p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        p2.remove("添加关键词");
        return p2;
    }

    protected void initView()
    {
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_0 = this.a;
        android.widget.RadioButton v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clChooseType.i("", 1);
        if (this.getIntent() != null) {
            this.h = this.getIntent().getIntExtra("groupId", 0);
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_42 = this.getIntent().getStringExtra("type");
            if (v0_42 == null) {
                v0_42 = "1";
            }
            this.i = v0_42;
        }
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_43 = this.a;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        String v6_4;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "1")) {
            v6_4 = "默认应答";
        } else {
            v6_4 = "关键词应答";
        }
        v0_43.tvMessageTitle.setText(v6_4);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "1")) {
            this.m = 0;
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_47 = this.a;
            if (v0_47 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_47 = 0;
            }
            v0_47.clChooseType.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_49 = this.a;
            if (v0_49 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_49 = 0;
            }
            v0_49.editGroupName.setText("默认应答");
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_52 = this.a;
            if (v0_52 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_52 = 0;
            }
            v0_52.clName.setVisibility(8);
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_54 = this.a;
            if (v0_54 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_54 = 0;
            }
            v0_54.clKey.setVisibility(8);
            this.e0(1);
            this.d0(0);
            this.f0(0);
            this.g0(0);
        } else {
            this.m = 1;
            com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_56 = this.a;
            if (v0_56 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_56 = 0;
            }
            v0_56.clDefTime.setVisibility(8);
        }
        this.r0();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_58 = this.a;
        if (v0_58 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_58 = 0;
        }
        v0_58.tvStartTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_60 = this.a;
        if (v0_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_60 = 0;
        }
        v0_60.tvDelayStartTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_62 = this.a;
        if (v0_62 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_62 = 0;
        }
        v0_62.tvDelayEndTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        v0_2.tvMessageTitle.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.tvEndTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.tvLabel.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.clAddMessage.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvFuzzyWords.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.tvPreciseWords.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.clNotTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.clTime.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_19 = this.a;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.clTime2.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_21 = this.a;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.clTime3.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.slAllLabel.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.slWcLabel.setOnClickListener(this);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_28 = this.a;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.allRadio.setChecked(1);
        this.g = new java.util.ArrayList();
        this.k = 0;
        this.l = 0;
        this.q0();
        this.p0();
        this.initLiveData();
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_32 = this.a;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.allRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.c(this));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_35 = this.a;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.labelRadio.setOnCheckedChangeListener(new com.yunke.helper.ui.materialHome.aiWork.d(this));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_37 = this.a;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        com.blankj.utilcode.util.u.q(v0_37.btn, 3000, new com.yunke.helper.ui.materialHome.aiWork.e(this));
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_39 = this.m0();
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v3_8 = this.a;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v3_9 = v3_8.allRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_9, "binding.allRadio");
        v0_39.w(this, 2131232853, v3_9);
        com.yunke.helper.ui.materialHome.aiWork.viewModel.AutoReplyViewModel v0_41 = this.m0();
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v3_10 = this.a;
        if (v3_10 != null) {
            v1_0 = v3_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.RadioButton v1_1 = v1_0.labelRadio;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.labelRadio");
        v0_41.w(this, 2131232853, v1_1);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener j0()
    {
        return this.n;
    }

    public final int k0()
    {
        if (!kotlin.jvm.internal.Intrinsics.areEqual(this.i, "2")) {
            return 0;
        } else {
            int v0_1 = this.a;
            com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v2 = 0;
            if (v0_1 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_1 = 0;
            }
            if (!v0_1.clNotTime.isSelected()) {
                int v0_4 = this.a;
                if (v0_4 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v0_4 = 0;
                }
                if (!v0_4.clTime.isSelected()) {
                    int v0_7 = this.a;
                    if (v0_7 != 0) {
                        v2 = v0_7;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (!v2.clTime2.isSelected()) {
                        return 180;
                    } else {
                        return 120;
                    }
                } else {
                    return 60;
                }
            } else {
                return 0;
            }
        }
    }

    public void onClick(android.view.View p6)
    {
        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_11;
        int v0_0 = 0;
        if (p6 == null) {
            v1_11 = 0;
        } else {
            v1_11 = Integer.valueOf(p6.getId());
        }
        int v2_0 = this.a;
        if (v2_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        int v2_2 = v2_0.tvStartTime.getId();
        if ((v1_11 == null) || (v1_11.intValue() != v2_2)) {
            int v2_5 = this.a;
            if (v2_5 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_5 = 0;
            }
            int v2_9 = v2_5.tvDelayStartTime.getId();
            if ((v1_11 == null) || (v1_11.intValue() != v2_9)) {
                int v2_10 = this.a;
                if (v2_10 == 0) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_10 = 0;
                }
                int v2_12 = v2_10.tvDelayEndTime.getId();
                if ((v1_11 == null) || (v1_11.intValue() != v2_12)) {
                    int v2_13 = this.a;
                    if (v2_13 == 0) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_13 = 0;
                    }
                    int v2_15 = v2_13.tvEndTime.getId();
                    if ((v1_11 == null) || (v1_11.intValue() != v2_15)) {
                        int v2_16 = this.a;
                        if (v2_16 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_16 = 0;
                        }
                        int v2_18 = v2_16.clNotTime.getId();
                        if ((v1_11 == null) || (v1_11.intValue() != v2_18)) {
                            int v2_19 = this.a;
                            if (v2_19 == 0) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_19 = 0;
                            }
                            int v2_21 = v2_19.clTime.getId();
                            if ((v1_11 == null) || (v1_11.intValue() != v2_21)) {
                                int v2_22 = this.a;
                                if (v2_22 == 0) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_22 = 0;
                                }
                                int v2_24 = v2_22.clTime2.getId();
                                if ((v1_11 == null) || (v1_11.intValue() != v2_24)) {
                                    int v2_25 = this.a;
                                    if (v2_25 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_25 = 0;
                                    }
                                    int v2_27 = v2_25.clTime3.getId();
                                    if ((v1_11 == null) || (v1_11.intValue() != v2_27)) {
                                        android.widget.RadioButton v6_2 = this.a;
                                        if (v6_2 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v6_2 = 0;
                                        }
                                        android.widget.RadioButton v6_4 = v6_2.tvLabel.getId();
                                        if ((v1_11 == null) || (v1_11.intValue() != v6_4)) {
                                            android.widget.RadioButton v6_5 = this.a;
                                            if (v6_5 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v6_5 = 0;
                                            }
                                            android.widget.RadioButton v6_7 = v6_5.clAddMessage.getId();
                                            if ((v1_11 == null) || (v1_11.intValue() != v6_7)) {
                                                android.widget.RadioButton v6_18 = this.a;
                                                if (v6_18 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v6_18 = 0;
                                                }
                                                android.widget.RadioButton v6_20 = v6_18.tvMessageTitle.getId();
                                                if ((v1_11 == null) || (v1_11.intValue() != v6_20)) {
                                                    android.widget.RadioButton v6_27 = this.a;
                                                    if (v6_27 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v6_27 = 0;
                                                    }
                                                    android.widget.RadioButton v6_29 = v6_27.slAllLabel.getId();
                                                    if ((v1_11 == null) || (v1_11.intValue() != v6_29)) {
                                                        android.widget.RadioButton v6_32 = this.a;
                                                        if (v6_32 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v6_32 = 0;
                                                        }
                                                        android.widget.RadioButton v6_34 = v6_32.slWcLabel.getId();
                                                        if ((v1_11 != null) && (v1_11.intValue() == v6_34)) {
                                                            android.widget.RadioButton v6_35 = this.a;
                                                            if (v6_35 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v6_35 = 0;
                                                            }
                                                            android.widget.RadioButton v6_36 = v6_35.labelRadio;
                                                            com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_15 = this.a;
                                                            if (v1_15 != null) {
                                                                v0_0 = v1_15;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            v6_36.setChecked((v0_0.labelRadio.isChecked() ^ 1));
                                                        }
                                                    } else {
                                                        android.widget.RadioButton v6_30 = this.a;
                                                        if (v6_30 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v6_30 = 0;
                                                        }
                                                        android.widget.RadioButton v6_31 = v6_30.allRadio;
                                                        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_13 = this.a;
                                                        if (v1_13 != null) {
                                                            v0_0 = v1_13;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        v6_31.setChecked((v0_0.allRadio.isChecked() ^ 1));
                                                        return;
                                                    }
                                                } else {
                                                    android.widget.RadioButton v6_21 = this.a;
                                                    if (v6_21 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v6_21 = 0;
                                                    }
                                                    if (kotlin.jvm.internal.Intrinsics.areEqual(v6_21.titleBar.getTitleText(), "默认应答")) {
                                                        android.widget.RadioButton v6_25 = this.a;
                                                        if (v6_25 != null) {
                                                            v0_0 = v6_25;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        android.widget.RadioButton v6_26 = v0_0.tvMessageTitle;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_26, "binding.tvMessageTitle");
                                                        this.w0(v6_26, "其他智能应答未响应则触发默认应答");
                                                        return;
                                                    }
                                                }
                                                return;
                                            } else {
                                                android.widget.RadioButton v6_11 = ((java.util.List) this.m0().k().getValue());
                                                if (v6_11 == null) {
                                                    v6_11 = new java.util.ArrayList();
                                                }
                                                if (v6_11.size() < 5) {
                                                    new com.yunke.helper.dialog.PushTextDialog(this, "设置应答", "请输入应答").f(new com.yunke.helper.ui.materialHome.aiWork.AddAutoSendGroupActivity$onClick$1(this)).show();
                                                    return;
                                                } else {
                                                    com.yunke.helper.util.f.a("最多设置五条应答！");
                                                    return;
                                                }
                                            }
                                        } else {
                                            this.x0();
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_0 = this.a;
                        if (v1_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_0 = 0;
                        }
                        this.d0(kotlin.jvm.internal.Intrinsics.areEqual(p6, v1_0.clNotTime));
                        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_3 = this.a;
                        if (v1_3 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_3 = 0;
                        }
                        this.e0(kotlin.jvm.internal.Intrinsics.areEqual(p6, v1_3.clTime));
                        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_6 = this.a;
                        if (v1_6 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_6 = 0;
                        }
                        this.f0(kotlin.jvm.internal.Intrinsics.areEqual(p6, v1_6.clTime2));
                        com.yunke.helper.ui.databinding.ActivityAddAnswerBinding v1_9 = this.a;
                        if (v1_9 != null) {
                            v0_0 = v1_9;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        this.g0(kotlin.jvm.internal.Intrinsics.areEqual(p6, v0_0.clTime3));
                        return;
                    }
                }
            }
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(p6, "null cannot be cast to non-null type android.widget.TextView");
        this.y0(((android.widget.TextView) p6));
        return;
    }

    protected void onDestroy()
    {
        com.blankj.utilcode.util.KeyboardUtils.v(this.getWindow());
        super.onDestroy();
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
        int v0_2 = com.yunke.helper.ui.databinding.ActivityAddAnswerBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.f…ddAutoSendGroupActivity))");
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
        this.n = p2;
        return;
    }

    public final void w0(android.view.View p2, String p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "message");
        new com.lxj.xpopup.XPopup$Builder(this).F(p2).S(Boolean.FALSE).q0(j2.d.b).r(new com.yunke.helper.dialog.HorizontalTextDialog(this, p3)).P();
        return;
    }
}
