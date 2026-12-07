package com.yunke.home.ui.newai.agents.create;
public final class ALCreateAgentFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$Companion Companion;
    public final kotlin.c a;
    public String b;
    public boolean c;
    public boolean d;
    public com.yunke.home.model.response.Model e;
    public String f;
    public com.yunke.home.model.vo.NewInteractiveStrategyVO g;
    public java.util.List h;
    public final java.util.List i;
    public final String[] j;
    public final kotlin.c k;
    public final androidx.activity.result.ActivityResultLauncher l;

    static ALCreateAgentFragment()
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.Companion = new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$Companion(0);
        return;
    }

    public ALCreateAgentFragment()
    {
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$special$$inlined$activityViewModels$default$1(this), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$special$$inlined$activityViewModels$default$2(0, this), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$special$$inlined$activityViewModels$default$3(this));
        this.f = "";
        this.g = new com.yunke.home.model.vo.NewInteractiveStrategyVO(0, 0, 0, 0, 0, 0, 0, 127, 0);
        this.h = kotlin.collections.o.j();
        String v3 = "https://wxz-file.oss-cn-beijing.aliyuncs.com/szyg-avatar/03.png";
        this.i = kotlin.collections.o.m(new String[] {"https://wxz-file.oss-cn-beijing.aliyuncs.com/szyg-avatar/01.png", "https://wxz-file.oss-cn-beijing.aliyuncs.com/szyg-avatar/06.png"}));
        this.j = new String[] {"中文", "英语", "泰语", "印尼语"});
        this.k = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$selectedDatasetAdapter$2(this));
        androidx.activity.result.ActivityResultLauncher v0_13 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.newai.agents.create.a(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "registerForActivityResult(...)");
        this.l = v0_13;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.c0(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.a0(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.b0(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.Z(p0, p1);
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, com.yunke.home.model.response.Model p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic String F(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0)
    {
        return p0.b;
    }

    public static final synthetic String[] G(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.List H(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0)
    {
        return p0.h;
    }

    public static final synthetic com.yunke.home.model.response.Model I(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0)
    {
        return p0.e;
    }

    public static final synthetic void J(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, String p1)
    {
        p0.W(p1);
        return;
    }

    public static final synthetic void K(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, java.util.List p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, String p1)
    {
        p0.f = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, com.yunke.home.model.response.Model p1)
    {
        p0.e = p1;
        return;
    }

    public static final synthetic void N(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0)
    {
        p0.h0();
        return;
    }

    public static final void Q(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            p2.R().b(com.yunke.home.ui.newai.dataset.DatasetChooseActivity.Companion.getResultDatasets(p3.getData()));
            p2.h0();
            return;
        } else {
            return;
        }
    }

    private final void U()
    {
        this.S().getModelList().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$b(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$observeViewModel$1(this)));
        this.S().e().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$b(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$observeViewModel$2(this)));
        androidx.lifecycle.MutableLiveData v0_4 = this.S().f();
        androidx.lifecycle.LifecycleOwner v1_1 = this.getViewLifecycleOwner();
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$b v4_1 = new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$b;
        v4_1(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$observeViewModel$3(this));
        v0_4.observe(v1_1, v4_1);
        return;
    }

    private final void Y()
    {
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivPhotoEdit.setOnClickListener(new com.yunke.home.ui.newai.agents.create.b(this));
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).clAddFile.setOnClickListener(new com.yunke.home.ui.newai.agents.create.c(this));
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAiModelSetting.setOnClickListener(new com.yunke.home.ui.newai.agents.create.d(this));
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.newai.agents.create.e(this));
        return;
    }

    public static final void Z(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d0();
        return;
    }

    public static final void a0(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.e0();
        return;
    }

    public static final void b0(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.f0();
        return;
    }

    public static final void c0(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.g0();
        return;
    }

    private final void g0()
    {
        int v4_1;
        String v2_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etName.getText().toString()).toString();
        String v3_1 = kotlin.text.StringsKt__StringsKt.T0(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etCareer.getText().toString()).toString();
        String v5_1 = kotlin.text.StringsKt__StringsKt.T0(String.valueOf(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etDescribe.getText())).toString();
        String v0_19 = this.e;
        if (v0_19 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v0_19.getId();
        }
        if (v2_1.length() != 0) {
            if (v3_1.length() != 0) {
                if (v5_1.length() != 0) {
                    if ((v4_1 != 0) && (v4_1.length() != 0)) {
                        String v6_3;
                        String v0_26 = this.f;
                        if (v0_26.length() <= 0) {
                            v6_3 = 0;
                        } else {
                            v6_3 = v0_26;
                        }
                        String v0_28 = this.R().g();
                        String v7_1 = new java.util.ArrayList(kotlin.collections.p.t(v0_28, 10));
                        String v0_30 = v0_28.iterator();
                        while (v0_30.hasNext()) {
                            v7_1.add(((com.yunke.home.model.response.Dataset) v0_30.next()).getId());
                        }
                        if (v7_1.isEmpty()) {
                            v7_1 = 0;
                        }
                        String v0_32 = v6_3;
                        String v6_4 = v5_1;
                        String v5_2 = v4_1;
                        int v4_2 = v3_1;
                        String v3_2 = v2_1;
                        String v2_2 = this.b;
                        if ((this.c) && ((v2_2 != null) && (v2_2.length() != 0))) {
                            this.S().h(v2_2, v3_2, v4_2, v5_2, v6_4, v0_32, v7_1);
                            return;
                        } else {
                            this.S().d(v3_2, v4_2, v5_2, v6_4, v0_32, v7_1);
                            return;
                        }
                    } else {
                        android.content.Context v9_1 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "requireContext(...)");
                        com.yunke.base.utils.s.a.a(v9_1, "请选择大模型");
                        return;
                    }
                } else {
                    android.content.Context v9_2 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "requireContext(...)");
                    com.yunke.base.utils.s.a.a(v9_2, "请设置主播人设设定");
                    return;
                }
            } else {
                android.content.Context v9_3 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "requireContext(...)");
                com.yunke.base.utils.s.a.a(v9_3, "请设置描述");
                return;
            }
        } else {
            android.content.Context v9_4 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v9_4, "请设置姓名");
            return;
        }
    }

    public static synthetic void z(com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment.Q(p0, p1);
        return;
    }

    public final void O()
    {
        String v0_6;
        int v1 = 0;
        if (!this.c) {
            v0_6 = 1;
        } else {
            String v0_1 = this.b;
            if ((v0_1 != null) && (v0_1.length() != 0)) {
            } else {
                v0_6 = 0;
            }
        }
        int v4_0;
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etName.setEnabled(v0_6);
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etDescribe.setEnabled(v0_6);
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etCareer.setEnabled(v0_6);
        android.widget.ImageView v2_9 = this.getVb();
        if (v0_6 == null) {
            v4_0 = 8;
        } else {
            v4_0 = 0;
        }
        int v4_1;
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) v2_9).slBtn.setVisibility(v4_0);
        android.widget.ImageView v2_12 = this.getVb();
        if (v0_6 == null) {
            v4_1 = 8;
        } else {
            v4_1 = 0;
        }
        int v4_2;
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) v2_12).clAddFile.setVisibility(v4_1);
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAiModelSetting.setClickable(v0_6);
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAiModelSetting.setFocusable(v0_6);
        android.widget.ImageView v2_21 = this.getVb();
        if (v0_6 == null) {
            v4_2 = 8;
        } else {
            v4_2 = 0;
        }
        int v4_3;
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) v2_21).ivPhotoEdit.setVisibility(v4_2);
        android.widget.ImageView v2_24 = this.getVb();
        if (v0_6 == null) {
            v4_3 = 0;
        } else {
            v4_3 = 8;
        }
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) v2_24).ivLearningLock.setVisibility(v4_3);
        android.widget.ImageView v2_27 = this.getVb();
        if (v0_6 != null) {
            v1 = 8;
        }
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) v2_27).ivAiModelLock.setVisibility(v1);
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAiGenerate.setVisibility(8);
        android.widget.ImageView v5_3 = ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivPhotoEdit;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_3, "ivPhotoEdit");
        x.c.e(v5_3);
        return;
    }

    public final void P(com.yunke.home.model.response.Model p3)
    {
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAiName.setText(p3.getModel_name());
        if (android.text.TextUtils.isEmpty(p3.getLogo())) {
            com.bumptech.glide.Glide.with(this).load(Integer.valueOf(com.yunke.home.R$drawable.icon_mr_logo)).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivAi);
            return;
        } else {
            com.bumptech.glide.Glide.with(this).load(p3.getLogo()).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivAi);
            return;
        }
    }

    public final com.yunke.home.ui.newai.adapter.SelectedDatasetAdapter R()
    {
        return ((com.yunke.home.ui.newai.adapter.SelectedDatasetAdapter) this.k.getValue());
    }

    public final com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel S()
    {
        return ((com.yunke.home.ui.newai.agents.create.ALCreateAgentViewModel) this.a.getValue());
    }

    public final void T()
    {
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).rvLearning.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).rvLearning.setAdapter(this.R());
        return;
    }

    public final String V(String p4)
    {
        timber.log.Timber$a v4_2 = ((com.yunke.home.model.response.Agent) com.blankj.utilcode.util.i.c(p4, com.yunke.home.model.response.Agent));
        if (v4_2 != null) {
            ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etName.setText(v4_2.getName());
            ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etCareer.setText(v4_2.getDescription());
            ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).etDescribe.setText(v4_2.getPrompt());
            com.bumptech.glide.RequestBuilder v1_7 = v4_2.getAvatar();
            if (v1_7 != null) {
                if (v1_7.length() <= 0) {
                    v1_7 = 0;
                } else {
                }
                if (v1_7 != null) {
                    this.f = v1_7;
                    com.bumptech.glide.Glide.with(this).load(v1_7).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivPhoto);
                }
            }
            this.e = v4_2.getModel();
            this.P(v4_2.getModel());
            com.bumptech.glide.RequestBuilder v1_11 = v4_2.getDatasets();
            if (v1_11 != null) {
                this.R().b(v1_11);
                this.h0();
            }
            return v4_2.getId();
        } else {
            return 0;
        }
    }

    public final void W(String p4)
    {
        y.d v0_0 = this.g;
        v0_0.setAiNumberPersonSwitch(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.k());
        v0_0.setAiNumberPersonCommentTime(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.getReplyCoolingTimeValue());
        v0_0.setAiNumberPersonLiveTime(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.getWarmUpCoolingTimeValue());
        v0_0.setLiveTimerInteractiveTime(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.getTimerCoolingTimeValue());
        v0_0.setAiLanguage(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.getLocale());
        y.d v0_4 = com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h();
        com.yunke.home.model.vo.NewInteractiveStrategyVO v1_19 = new StringBuilder();
        v1_19.append("home_new_interactive_strategy_");
        v1_19.append(p4);
        v0_4.c(v1_19.toString(), this.g);
        if (this.d) {
            v0_4.c("home_new_interactive_strategy_current", this.g);
        }
        return;
    }

    public final void X()
    {
        com.yunke.home.model.vo.NewInteractiveStrategyVO v1_5;
        com.yunke.home.view.AgentConfigView v0_4;
        if (!this.c) {
            v1_5 = new com.yunke.home.model.vo.NewInteractiveStrategyVO(0, 0, 0, 0, 0, 0, 0, 127, 0);
            v0_4 = v1_5;
        } else {
            com.yunke.home.view.AgentConfigView v0_2 = this.b;
            if ((v0_2 != null) && (v0_2.length() != 0)) {
                com.yunke.home.view.AgentConfigView v0_13 = this.b;
                com.yunke.home.model.vo.NewInteractiveStrategyVO v1_11 = new StringBuilder();
                v1_11.append("home_new_interactive_strategy_");
                v1_11.append(v0_13);
                v0_4 = ((com.yunke.home.model.vo.NewInteractiveStrategyVO) com.yunke.base.YKAppContext.Companion.getContext().getStorageManager().h().d(v1_11.toString(), com.yunke.home.model.vo.NewInteractiveStrategyVO));
                if (v0_4 == null) {
                    v1_5 = new com.yunke.home.model.vo.NewInteractiveStrategyVO(0, 0, 0, 0, 0, 0, 0, 127, 0);
                }
            }
        }
        this.g = v0_4;
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.l(this.g.getAiNumberPersonSwitch(), this.g.getAiNumberPersonCommentTime(), this.g.getAiNumberPersonLiveTime(), this.g.getLiveTimerInteractiveTime(), this.g.getAiLanguage());
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).agentView.setOnCoolingTimeClick(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$setupAgentConfig$1(this));
        return;
    }

    public final void d0()
    {
        com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog v1_2 = Boolean.FALSE;
        y1.a$a v0_3 = new y1.a$a(this.requireContext()).i(v1_2).j(v1_2);
        com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$c v2_0 = this.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext(...)");
        v0_3.d(new com.yunke.home.ui.alai.agents.ChooseAiPhotoDialog(v2_0, this.f, this.i).V(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$c(this))).J();
        return;
    }

    public final void e0()
    {
        androidx.activity.result.ActivityResultLauncher v0_3 = this.R().g();
        String v1_2 = new java.util.ArrayList(kotlin.collections.p.t(v0_3, 10));
        androidx.activity.result.ActivityResultLauncher v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            v1_2.add(((com.yunke.home.model.response.Dataset) v0_1.next()).getId());
        }
        androidx.activity.result.ActivityResultLauncher v0_2 = this.l;
        android.content.Intent v2_2 = new android.content.Intent(this.requireContext(), com.yunke.home.ui.alai.dataset.ALDatasetChooseActivity);
        if (!v1_2.isEmpty()) {
            java.util.ArrayList v4_3 = new java.util.ArrayList;
            v4_3(v1_2);
            v2_2.putStringArrayListExtra("preselected_dataset_ids", v4_3);
        }
        v0_2.launch(v2_2);
        return;
    }

    public final void f0()
    {
        if (!this.h.isEmpty()) {
            String v0_4 = this.h;
            String[] v1_4 = new java.util.ArrayList(kotlin.collections.p.t(v0_4, 10));
            String v0_1 = v0_4.iterator();
            while (v0_1.hasNext()) {
                v1_4.add(((com.yunke.home.model.response.Model) v0_1.next()).getModel_name());
            }
            com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment v2_1 = new String[0];
            String[] v1_1 = ((String[]) v1_4.toArray(v2_1));
            com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment v2_3 = this.h.iterator();
            int v3_0 = 0;
            while (v2_3.hasNext()) {
                int v5_1;
                boolean v4_3 = ((com.yunke.home.model.response.Model) v2_3.next()).getId();
                int v5_0 = this.e;
                if (v5_0 == 0) {
                    v5_1 = 0;
                } else {
                    v5_1 = v5_0.getId();
                }
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v4_3, v5_1)) {
                    v3_0++;
                }
                new com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment(kotlin.ranges.a.d(v3_0, 0), v1_1, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$showModelPicker$1(this)).show(this.getChildFragmentManager(), "ALModelSettingFragment");
                return;
            }
            v3_0 = -1;
            new com.yunke.home.ui.liveStream.interactivestrategy.MultiItemSettingFragment(kotlin.ranges.a.d(v3_0, 0), v1_1, new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$showModelPicker$1(this)).show(this.getChildFragmentManager(), "ALModelSettingFragment");
            return;
        } else {
            String[] v1_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireContext(...)");
            com.yunke.base.utils.s.a.a(v1_3, "大模型加载中，请稍后重试");
            this.S().g();
            return;
        }
    }

    public final void h0()
    {
        String v0_2;
        String v0_4 = this.R().g().size();
        android.widget.TextView v3_3 = ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).tvAddFileHint;
        if (v0_4 != null) {
            StringBuilder v1_1 = new StringBuilder();
            v1_1.append("已选 ");
            v1_1.append(v0_4);
            v1_1.append(" 个知识库，点击可修改");
            v0_2 = v1_1.toString();
        } else {
            v0_2 = "点击添加知识库";
        }
        v3_3.setText(v0_2);
        return;
    }

    public void onViewCreated(android.view.View p3, android.os.Bundle p4)
    {
        com.bumptech.glide.RequestBuilder v3_15;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        super.onViewCreated(p3, p4);
        com.bumptech.glide.RequestBuilder v3_6 = this.getArguments();
        if (v3_6 == null) {
            v3_15 = 0;
        } else {
            v3_15 = v3_6.getString("agent_json");
        }
        android.widget.ImageView v4_2;
        android.widget.ImageView v4_1 = this.getArguments();
        if (v4_1 == null) {
            v4_2 = 0;
        } else {
            v4_2 = v4_1.getBoolean("is_current", 0);
        }
        android.widget.ImageView v4_4;
        this.d = v4_2;
        if ((v3_15 != null) && (v3_15.length() != 0)) {
            v4_4 = 0;
        } else {
            v4_4 = 1;
        }
        this.c = (v4_4 ^ 1);
        if (v4_4 != null) {
            ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).titleBar.H("创建数智员工");
        } else {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v3_15);
            this.b = this.V(v3_15);
            ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).titleBar.H("编辑数智员工");
        }
        ((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.newai.agents.create.ALCreateAgentFragment$a(this));
        this.T();
        this.X();
        this.O();
        if ((this.c) || (this.i.isEmpty())) {
            if ((this.c) && (!this.i.isEmpty())) {
                com.bumptech.glide.Glide.with(this).load(((String) this.i.get(0))).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivPhoto);
            }
        } else {
            this.f = ((String) this.i.get(0));
            com.bumptech.glide.Glide.with(this).load(this.f).into(((com.yunke.home.databinding.ActivityCreateAgentBinding) this.getVb()).ivPhoto);
        }
        this.Y();
        this.U();
        this.h0();
        this.S().g();
        return;
    }
}
