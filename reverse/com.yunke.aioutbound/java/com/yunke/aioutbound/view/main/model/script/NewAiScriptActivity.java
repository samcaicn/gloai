package com.yunke.aioutbound.view.main.model.script;
public final class NewAiScriptActivity extends com.yunke.module_base.view.activity.ViewModelActivity {
    public int callType;
    private final ts2 formCallback;
    private final u7 openingAudioChooser;
    public com.yunke.module_api.bean.ScriptListApiBean scriptBean;
    private final java.util.List sections;
    private boolean suppressScrollSelect;

    public NewAiScriptActivity()
    {
        this.callType = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType();
        this.sections = new java.util.ArrayList();
        this.formCallback = new ts2(this);
        u7 v0_3 = this.registerForActivityResult(new t7(2), new ns2(this));
        v0_3.getClass();
        this.openingAudioChooser = v0_3;
        return;
    }

    public static final synthetic void access$confirmDeleteVariable(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, String p1)
    {
        p0.confirmDeleteVariable(p1);
        return;
    }

    public static final synthetic u7 access$getOpeningAudioChooser$p(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0)
    {
        return p0.openingAudioChooser;
    }

    public static final synthetic void access$showVariableEditDialog(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, boolean p1, String p2)
    {
        p0.showVariableEditDialog(p1, p2);
        return;
    }

    public static final synthetic com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel access$viewModel(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0)
    {
        return ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) p0.viewModel());
    }

    private final int anchorTop(android.view.View p3)
    {
        android.view.View v2_2 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) this.viewBinding());
        if (v2_2 != null) {
            android.view.View v2_4 = v2_2.scrollView;
            if (v2_4 != null) {
                int v0 = 0;
                android.view.View v2_5 = v2_4.getChildAt(0);
                if (v2_5 == null) {
                    return p3.getTop();
                }
                while (p3 != v2_5) {
                    v0 += p3.getTop();
                    int v3_1 = p3.getParent();
                    if (!(v3_1 instanceof android.view.View)) {
                        p3 = 0;
                    } else {
                        p3 = ((android.view.View) v3_1);
                    }
                    if (p3 == 0) {
                        break;
                    }
                }
                return v0;
            }
        }
        return p3.getTop();
    }

    private final void bindAllSteps(f9 p7)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel v0_1 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            if (p7 == null) {
                p7 = v0_1.a;
            }
            java.util.Iterator v1_0;
            if (this.callType != com.yunke.module_api.bean.CallTypeEnum.CALL_OUT.getType()) {
                v1_0 = com.yunke.lib_common.R$string.in_script;
            } else {
                v1_0 = com.yunke.lib_common.R$string.out_script;
            }
            java.util.Iterator v1_1 = this.getString(v1_0);
            v1_1.getClass();
            p7.getClass();
            p7.b = v1_1;
            java.util.Iterator v1_4 = ((Iterable) this.sections).iterator();
            while (v1_4.hasNext()) {
                ((qs2) v1_4.next()).c.a(p7, this.formCallback, v0_1.f, v0_1.g);
            }
        }
        return;
    }

    public static synthetic void bindAllSteps$default(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, f9 p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.bindAllSteps(p1);
        return;
    }

    private final void confirmDeleteVariable(String p5)
    {
        com.yunke.module_base.view.dialog.MessageDialog v0_1 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.module_base.view.dialog.MessageDialog v0_7 = v0_1.a;
            if (v0_7 != null) {
                com.yunke.module_base.view.dialog.MessageDialog v0_11 = ((Iterable) v0_7.d).iterator();
                while (v0_11.hasNext()) {
                    ss2 v1_1 = v0_11.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((z9) v1_1).a, p5)) {
                    }
                    ss2 v1_2 = ((z9) v1_1);
                    if ((v1_2 != null) && (v1_2.g)) {
                        com.yunke.module_base.view.dialog.MessageDialog v0_6 = new com.yunke.module_base.view.dialog.MessageDialog(this).onShow().setTitle("删除变量");
                        ss2 v1_3 = v1_2.b;
                        StringBuilder v2_6 = new StringBuilder("确定删除「");
                        v2_6.append(v1_3);
                        v2_6.append("」吗？");
                        v0_6.setContent(v2_6.toString()).setOnClickListener(new ss2(this, p5));
                    }
                }
                v1_1 = 0;
            }
        }
        return;
    }

    private final int dp(float p1)
    {
        return ((int) ((p1 * this.getResources().getDisplayMetrics().density) + 1056964608));
    }

    public static synthetic kotlin.Unit l(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, int p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setupSections$lambda$3(p0, p1);
    }

    public static synthetic kotlin.Unit m(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, long p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setLiveDataListener$lambda$3(p0, p1);
    }

    public static synthetic void n(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setListener$lambda$2(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.openingAudioChooser$lambda$0(p0, p1);
        return;
    }

    private final void onFinishClick()
    {
        String v1_0;
        this.closeKeyBord(this.getCurrentFocus());
        String v1_24 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        int v2_1 = 0;
        if (v1_24 == null) {
            v1_0 = 0;
        } else {
            v1_0 = v1_24.a;
        }
        boolean v3_1 = -1;
        java.io.File v4_1 = 0;
        if ((v1_0 == null) || (!kotlin.text.StringsKt.isBlank(v1_0.a))) {
            if (v1_0 != null) {
                ys2 v9_3 = v1_0.e;
                boolean v10_1 = v1_0.f;
                f9 v11_2 = this.sections.iterator();
                String v12_1 = 0;
                while (v11_2.hasNext()) {
                    if (((qs2) v11_2.next()).a != u9.b) {
                        v12_1++;
                    } else {
                        v3_1 = v12_1;
                        break;
                    }
                }
                boolean v3_5 = kotlin.ranges.RangesKt.coerceAtLeast(v3_1, 0);
                if (!kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "text")) {
                    if (kotlin.jvm.internal.Intrinsics.areEqual(v10_1, "record")) {
                        String v1_22 = v1_0.g;
                        if ((kotlin.text.StringsKt.Y(v1_22, "http://")) || (kotlin.text.StringsKt.Y(v1_22, "https://"))) {
                            v4_1 = 1;
                        }
                        if ((kotlin.text.StringsKt.isBlank(v1_22)) || ((v4_1 == null) && (!new java.io.File(v1_22).exists()))) {
                            String v1_27 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
                            if (v1_27 != null) {
                                String v1_28 = v1_27.getToastLd();
                                if (v1_28 != null) {
                                    v1_28.postValue(this.getString(com.yunke.lib_common.R$string.please_upload_opening_audio));
                                }
                            }
                            this.scrollToSection(v3_5);
                            return;
                        }
                    }
                } else {
                    if (!kotlin.text.StringsKt.isBlank(v9_3)) {
                        if (z04.a(v9_3)) {
                            String v1_11 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
                            if (v1_11 != null) {
                                String v1_12 = v1_11.getToastLd();
                                if (v1_12 != null) {
                                    v1_12.postValue(this.getString(com.yunke.lib_common.R$string.opening_greeting_default_has_var_tip));
                                }
                            }
                            this.scrollToSection(v3_5);
                            return;
                        }
                    } else {
                        String v1_14 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
                        if (v1_14 != null) {
                            String v1_15 = v1_14.getToastLd();
                            if (v1_15 != null) {
                                v1_15.postValue(this.getString(com.yunke.lib_common.R$string.please_enter_default_opening));
                            }
                        }
                        this.scrollToSection(v3_5);
                        return;
                    }
                }
            }
            Long v14_1;
            String v1_31 = this.scriptBean;
            if ((v1_31 == null) || (v1_31.getId() != 0)) {
                String v1_33 = this.scriptBean;
                if (v1_33 == null) {
                    v14_1 = 0;
                } else {
                    v14_1 = Long.valueOf(v1_33.getId());
                }
            }
            String v1_2 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
            if (v1_2 != null) {
                boolean v10_0;
                android.content.Context v13_0 = this.getContext();
                u v0_1 = this.callType;
                v13_0.getClass();
                f9 v11_0 = v1_2.a;
                java.io.File v4_0 = v11_0.e;
                ys2 v9_0 = v11_0.g;
                boolean v3_2 = kotlin.jvm.internal.Intrinsics.areEqual(v11_0.f, "record");
                if ((!v3_2) || ((!kotlin.text.StringsKt.Y(v9_0, "http://")) && (!kotlin.text.StringsKt.Y(v9_0, "https://")))) {
                    v10_0 = 0;
                } else {
                    v10_0 = v9_0;
                }
                if ((v3_2) && (!v10_0)) {
                    v2_1 = new java.io.File(v9_0);
                }
                String v12_0 = v2_1;
                if ((v3_2) || (!kotlin.text.StringsKt.isBlank(v4_0))) {
                    if ((v3_2) || (!z04.a(v4_0))) {
                        if ((v3_2) && ((!v10_0) && ((kotlin.text.StringsKt.isBlank(v9_0)) || ((v12_0 == null) || (v12_0.exists() != 1))))) {
                            v1_2.getToastLd().postValue(v13_0.getString(com.yunke.lib_common.R$string.please_upload_opening_audio));
                            return;
                        } else {
                            u v0_4;
                            int v2_6 = com.yunke.module_api.bean.CallTypeEnum.CALL_OUT;
                            if (v0_1 != v2_6.getType()) {
                                v0_4 = com.yunke.module_api.bean.CallTypeEnum.CALL_IN.getType();
                            } else {
                                v0_4 = v2_6.getType();
                            }
                            int v2_7;
                            u v0_5 = v11_0.j;
                            if (v0_5 == null) {
                                v2_7 = "";
                            } else {
                                v2_7 = v11_0.k;
                            }
                            u v0_6;
                            if (v0_5 == null) {
                                v0_6 = com.yunke.module_api.bean.SwitchApiEnum.CLOSE;
                            } else {
                                v0_6 = com.yunke.module_api.bean.SwitchApiEnum.OPEN;
                            }
                            com.yunke.module_base.vm.BaseViewModel.httpRequest$default(v1_2, new ys2(v10_0, v11_0, v12_0, v13_0, v14_1, v0_4, v0_6.getType(), v2_7, v11_0.n, v11_0.p, v11_0.o, 0), new u(16, v1_2, v13_0), 0, 1, 0, 0, 1, 52, 0);
                        }
                    } else {
                        v1_2.getToastLd().postValue(v13_0.getString(com.yunke.lib_common.R$string.opening_greeting_default_has_var_tip));
                        return;
                    }
                } else {
                    v1_2.getToastLd().postValue(v13_0.getString(com.yunke.lib_common.R$string.please_enter_default_opening));
                    return;
                }
            }
            return;
        } else {
            String v1_17 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
            if (v1_17 != null) {
                String v1_18 = v1_17.getToastLd();
                if (v1_18 != null) {
                    v1_18.postValue(this.getString(com.yunke.lib_common.R$string.please_enter_script_template_name));
                }
            }
            String v1_20 = this.sections.iterator();
            int v2_16 = 0;
            while (v1_20.hasNext()) {
                if (((qs2) v1_20.next()).a != u9.a) {
                    v2_16++;
                } else {
                    v3_1 = v2_16;
                    break;
                }
            }
            this.scrollToSection(kotlin.ranges.RangesKt.coerceAtLeast(v3_1, 0));
            return;
        }
    }

    private final void onSave()
    {
        this.onBackPressed();
        return;
    }

    private static final void openingAudioChooser$lambda$0(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p7, androidx.activity.result.ActivityResult p8)
    {
        if (p8.a == -1) {
            android.net.Uri v8_1 = p8.b;
            if (v8_1 != null) {
                android.net.Uri v8_2 = v8_1.getData();
                if (v8_2 != null) {
                    com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel v0_1 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) p7.viewModel());
                    if (v0_1 != null) {
                        android.content.Context v7_1 = p7.getContext();
                        v7_1.getClass();
                        kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_1), kotlinx.coroutines.Dispatchers.getIO(), 0, new vs2(v7_1, v8_2, v0_1, 0), 2, 0);
                    }
                }
            }
        }
        return;
    }

    public static synthetic void p(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, android.view.View p1)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setListener$lambda$1(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.scrollToSection$lambda$0(p0);
        return;
    }

    public static synthetic void r(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, androidx.core.widget.NestedScrollView p1, int p2, int p3, int p4, int p5)
    {
        com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setListener$lambda$0(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic kotlin.Unit s(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, Boolean p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setLiveDataListener$lambda$1(p0, p1);
    }

    private final void scrollToSection(int p6)
    {
        pe1 v0_1 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) this.viewBinding());
        if (v0_1 != null) {
            long v1_7 = ((qs2) kotlin.collections.CollectionsKt.getOrNull(this.sections, p6));
            if (v1_7 != 0) {
                this.closeKeyBord(this.getCurrentFocus());
                this.suppressScrollSelect = 1;
                v0_1.tabBar.setSelected(p6);
                androidx.core.widget.NestedScrollView v6_1 = v0_1.scrollView;
                v6_1.p((0 - v6_1.getScrollX()), (this.anchorTop(v1_7.b) - v6_1.getScrollY()), 0);
                v0_1.scrollView.postDelayed(new pe1(this, 19), 400);
                return;
            }
        }
        return;
    }

    private static final void scrollToSection$lambda$0(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p1)
    {
        p1.suppressScrollSelect = 0;
        return;
    }

    private static final void setListener$lambda$0(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, androidx.core.widget.NestedScrollView p1, int p2, int p3, int p4, int p5)
    {
        p1.getClass();
        if (!p0.suppressScrollSelect) {
            p0.updateSelectedTabByScroll(p3);
        }
        return;
    }

    private static final void setListener$lambda$1(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, android.view.View p1)
    {
        p0.onFinishClick();
        return;
    }

    private static final void setListener$lambda$2(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p2, android.view.View p3)
    {
        p3 = p2.getContext();
        android.os.Bundle v0_1 = new android.os.Bundle();
        v0_1.putInt("type", p2.callType);
        ee.z(p3, "/App/PromptWizardActivity", v0_1, p3);
        return;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$0(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, f9 p1)
    {
        if (p1 != null) {
            p0.bindAllSteps(p1);
            return kotlin.Unit.INSTANCE;
        } else {
            return kotlin.Unit.INSTANCE;
        }
    }

    private static final kotlin.Unit setLiveDataListener$lambda$1(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p1, Boolean p2)
    {
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_refresh_script_list").postLiveData(Boolean.TRUE);
        p1.onSave();
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$2(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p1, String p2)
    {
        if ((p2 != null) && (p2.length() > 0)) {
            com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView v1_3 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) p1.viewBinding());
            if (v1_3 != null) {
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptPromptStepView v1_4 = v1_3.stepPrompt;
                if (v1_4 != null) {
                    v1_4.setPrompt(p2);
                }
            }
        }
        return kotlin.Unit.INSTANCE;
    }

    private static final kotlin.Unit setLiveDataListener$lambda$3(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p6, long p7)
    {
        kotlin.Unit v6_3 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) p6.viewModel());
        if (v6_3 != null) {
            kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v6_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new xs2(p7, v6_3, 0), 2, 0);
        }
        return kotlin.Unit.INSTANCE;
    }

    private final void setupSections()
    {
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v1_1 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v1_1 != null) {
            int v2_1 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) this.viewBinding());
            if (v2_1 != 0) {
                int v3_4 = u9.a;
                java.util.ArrayList v5_0 = u9.b;
                int v7_0 = u9.c;
                int v9_2 = u9.d;
                int v4_4 = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v3_4, v2_1.headerBase), kotlin.TuplesKt.to(v5_0, v2_1.headerOpening), kotlin.TuplesKt.to(v7_0, v2_1.headerPrompt), kotlin.TuplesKt.to(v9_2, v2_1.headerKnowledge)}));
                int v3_2 = kotlin.collections.MapsKt.linkedMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v3_4, v2_1.stepBase), kotlin.TuplesKt.to(v5_0, v2_1.stepOpening), kotlin.TuplesKt.to(v7_0, v2_1.stepPrompt), kotlin.TuplesKt.to(v9_2, v2_1.stepKnowledge)}));
                java.util.ArrayList v5_2 = v4_4.values();
                v5_2.getClass();
                java.util.ArrayList v5_4 = ((Iterable) v5_2).iterator();
                while (v5_4.hasNext()) {
                    ((android.widget.TextView) v5_4.next()).setVisibility(8);
                }
                java.util.ArrayList v5_5 = v3_2.values();
                v5_5.getClass();
                java.util.ArrayList v5_7 = ((Iterable) v5_5).iterator();
                while (v5_7.hasNext()) {
                    int v6_4 = ((v9) v5_7.next());
                    v6_4.getClass();
                    ((android.view.View) v6_4).setVisibility(8);
                }
                this.sections.clear();
                java.util.ArrayList v5_10 = new java.util.ArrayList();
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v1_3 = ((Iterable) v1_1.e);
                int v6_15 = new java.util.ArrayList();
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v1_4 = v1_3.iterator();
                while (v1_4.hasNext()) {
                    int v7_1 = v1_4.next();
                    ((t9) v7_1).getClass();
                    v6_15.add(v7_1);
                }
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v1_5 = v6_15.size();
                int v8_6 = 0;
                int v9_1 = 0;
                while (v9_1 < v1_5) {
                    android.widget.TextView v10_7 = v6_15.get(v9_1);
                    v9_1++;
                    int v11_1 = (v8_6 + 1);
                    if (v8_6 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    android.widget.TextView v10_8 = ((t9) v10_7);
                    int v8_3 = v10_8.a;
                    x9 v12_5 = ((android.widget.TextView) v4_4.get(v8_3));
                    if (v12_5 != null) {
                        int v13_15 = ((v9) v3_2.get(v8_3));
                        if (v13_15 != 0) {
                            v12_5.setVisibility(0);
                            ((android.view.View) v13_15).setVisibility(0);
                            com.yunke.lib_common.util.AiScriptUiHelper.INSTANCE.applyGradientTitle(v12_5, String.format("%02d  %s", java.util.Arrays.copyOf(new Object[] {Integer.valueOf(v11_1), v10_8.b}), 2)));
                            v5_10.add(this.tabLabel(v8_3));
                            this.sections.add(new qs2(v8_3, v12_5, v13_15));
                        }
                    }
                    v8_6 = v11_1;
                }
                com.yunke.aioutbound.view.main.model.script.widget.AiScriptTabBarView v1_6 = v2_1.tabBar;
                int v2_3 = new os2(this, 4);
                v1_6.getClass();
                v1_6.c = v2_3;
                v1_6.removeAllViews();
                java.util.ArrayList v0_1 = v1_6.a;
                v0_1.clear();
                int v2_5 = v1_6.b(1077936128);
                int v3_6 = v1_6.b(1086324736);
                int v4_1 = v1_6.b(1101004800);
                int v6_0 = v5_10.size();
                int v8_0 = 0;
                int v9_0 = 0;
                while (v9_0 < v6_0) {
                    android.widget.TextView v10_0 = v5_10.get(v9_0);
                    v9_0++;
                    int v11_0 = (v8_0 + 1);
                    if (v8_0 < 0) {
                        kotlin.collections.CollectionsKt.throwIndexOverflow();
                    }
                    android.widget.TextView v10_1 = ((String) v10_0);
                    x9 v12_1 = new android.widget.LinearLayout(v1_6.getContext());
                    v12_1.setOrientation(1);
                    v12_1.setGravity(17);
                    v12_1.setLayoutParams(new android.widget.LinearLayout$LayoutParams(0, -2, 1065353216));
                    v12_1.setPadding(0, v1_6.b(1094713344), 0, v1_6.b(1092616192));
                    v12_1.setOnClickListener(new w9(v1_6, v8_0, 0));
                    int v8_2 = new android.widget.TextView(v1_6.getContext());
                    v8_2.setText(v10_1);
                    v8_2.setTextSize(0, v8_2.getResources().getDimension(com.yunke.lib_common.R$dimen.sp_15));
                    v8_2.setGravity(17);
                    android.widget.TextView v10_6 = new android.widget.TextView(v1_6.getContext());
                    int v13_12 = new android.widget.LinearLayout$LayoutParams(v4_1, v2_5);
                    v13_12.topMargin = v3_6;
                    v10_6.setLayoutParams(v13_12);
                    v10_6.setBackgroundResource(co3.shape_ai_script_tab_indicator);
                    v12_1.addView(v8_2);
                    v12_1.addView(v10_6);
                    v1_6.addView(v12_1);
                    v0_1.add(new x9(v8_2, v10_6));
                    v8_0 = v11_0;
                }
                v1_6.a();
                return;
            }
        }
        return;
    }

    private static final kotlin.Unit setupSections$lambda$3(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, int p1)
    {
        p0.scrollToSection(p1);
        return kotlin.Unit.INSTANCE;
    }

    private final void showVariableEditDialog(boolean p5, String p6)
    {
        com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableEditDialog v0_2 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_2 != null) {
            com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableEditDialog v0_5 = v0_2.a;
            if (v0_5 != null) {
                String v1_0 = 0;
                if (p6 != null) {
                    com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableEditDialog v0_1 = ((Iterable) v0_5.d).iterator();
                    while (v0_1.hasNext()) {
                        android.widget.EditText v2_1 = v0_1.next();
                        if (kotlin.jvm.internal.Intrinsics.areEqual(((z9) v2_1).a, p6)) {
                            v1_0 = v2_1;
                            break;
                        }
                    }
                    v1_0 = ((z9) v1_0);
                }
                if ((p5 != 0) || (v1_0 != null)) {
                    android.widget.EditText v2_3;
                    com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableEditDialog v0_4 = new com.yunke.aioutbound.view.main.model.script.widget.AiScriptVariableEditDialog(this);
                    if (p5 == 0) {
                        v2_3 = this.getString(com.yunke.lib_common.R$string.edit_variable);
                    } else {
                        v2_3 = this.getString(com.yunke.lib_common.R$string.create_variable);
                    }
                    v2_3.getClass();
                    v0_4.e = v2_3;
                    android.widget.EditText v3_5 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) v0_4.getMViewBinding());
                    if (v3_5 != null) {
                        android.widget.EditText v3_6 = v3_5.tvTitle;
                        if (v3_6 != null) {
                            v3_6.setText(v2_3);
                        }
                    }
                    if ((p5 == 0) && (v1_0 != null)) {
                        android.widget.EditText v2_5 = v1_0.b;
                        v2_5.getClass();
                        v0_4.f = v2_5;
                        android.widget.EditText v3_8 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) v0_4.getMViewBinding());
                        if (v3_8 != null) {
                            android.widget.EditText v3_9 = v3_8.etName;
                            if (v3_9 != null) {
                                v3_9.setText(v2_5);
                            }
                        }
                        String v1_1 = v1_0.c;
                        v1_1.getClass();
                        v0_4.g = v1_1;
                        android.widget.EditText v2_7 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) v0_4.getMViewBinding());
                        if (v2_7 != null) {
                            android.widget.EditText v2_8 = v2_7.etValue;
                            if (v2_8 != null) {
                                v2_8.setText(v1_1);
                            }
                        }
                    }
                    v0_4.a = new us2(this, p5, p6);
                    v0_4.setWindow();
                    android.widget.EditText v4_2 = ((com.yunke.aioutbound.databinding.DialogAiScriptVariableEditBinding) v0_4.getMViewBinding());
                    if (v4_2 != null) {
                        if (!v0_4.b) {
                            v4_2.etValue.requestFocus();
                            android.widget.EditText v4_3 = v4_2.etValue;
                            v4_3.setSelection(v4_3.getText().length());
                        } else {
                            v4_2.etName.requestFocus();
                            android.widget.EditText v4_4 = v4_2.etName;
                            v4_4.setSelection(v4_4.getText().length());
                            return;
                        }
                    }
                }
            }
        }
        return;
    }

    public static synthetic void showVariableEditDialog$default(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, boolean p1, String p2, int p3, Object p4)
    {
        if ((p3 & 2) != 0) {
            p2 = 0;
        }
        p0.showVariableEditDialog(p1, p2);
        return;
    }

    public static synthetic kotlin.Unit t(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, String p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setLiveDataListener$lambda$2(p0, p1);
    }

    private final String tabLabel(u9 p1)
    {
        int v0_5 = rs2.$EnumSwitchMapping$0[p1.ordinal()];
        if (v0_5 == 1) {
            return "基础设置";
        } else {
            if (v0_5 == 2) {
                return "开场白";
            } else {
                if (v0_5 == 3) {
                    return "提示词";
                } else {
                    if (v0_5 != 4) {
                        wq1.q();
                        return 0;
                    } else {
                        return "知识库";
                    }
                }
            }
        }
    }

    public static synthetic kotlin.Unit u(com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity p0, f9 p1)
    {
        return com.yunke.aioutbound.view.main.model.script.NewAiScriptActivity.setLiveDataListener$lambda$0(p0, p1);
    }

    private final void updateSelectedTabByScroll(int p9)
    {
        com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding v0_1 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) this.viewBinding());
        if ((v0_1 != null) && (!this.sections.isEmpty())) {
            int v1_0 = this.dp(1103101952);
            int v3 = 0;
            int v2_1 = v0_1.scrollView.getChildAt(0);
            if ((v2_1 == 0) || ((v0_1.scrollView.getHeight() + p9) < (v2_1.getHeight() - v1_0))) {
                int v2_6 = ((java.util.Collection) this.sections).size();
                int v4_3 = 0;
                while ((v3 < v2_6) && (this.anchorTop(((qs2) this.sections.get(v3)).b) <= (p9 + v1_0))) {
                    v4_3 = v3;
                    v3++;
                }
                v0_1.tabBar.setSelected(v4_3);
                return;
            } else {
                v0_1.tabBar.setSelected(kotlin.collections.CollectionsKt.getLastIndex(this.sections));
                return;
            }
        } else {
            return;
        }
    }

    public void initData()
    {
        f9 v0_0 = this.getToolBarView();
        if (v0_0 != null) {
            androidx.lifecycle.MutableLiveData v1_3;
            androidx.lifecycle.MutableLiveData v1_5 = this.scriptBean;
            if (v1_5 == null) {
                v1_3 = this.getString(com.yunke.lib_common.R$string.new_ai_script);
            } else {
                androidx.lifecycle.MutableLiveData v1_1;
                if (v1_5 == null) {
                    v1_1 = this.callType;
                } else {
                    androidx.lifecycle.MutableLiveData v1_0 = v1_5.getScriptType();
                    if (v1_0 == null) {
                    } else {
                        v1_1 = v1_0.intValue();
                    }
                }
                this.callType = v1_1;
                v1_3 = this.getString(com.yunke.lib_common.R$string.edit_ai_script);
            }
            v1_3.getClass();
            v0_0.setTitleText(v1_3);
        }
        f9 v0_1 = this.getToolBarView();
        if (v0_1 != null) {
            v0_1.setMenuLayoutVisibility(8);
        }
        f9 v0_3 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_3 != null) {
            androidx.lifecycle.MutableLiveData v1_6 = this.scriptBean;
            if (v1_6 != null) {
                kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.ViewModelKt.getViewModelScope(v0_3), kotlinx.coroutines.Dispatchers.getIO(), 0, new ws2(v1_6, v0_3, 0), 2, 0);
            } else {
                v0_3.b.postValue(v0_3.a);
            }
        }
        this.setupSections();
        return;
    }

    public boolean isDefaultTitle()
    {
        return 1;
    }

    public void onCreate(android.os.Bundle p2)
    {
        com.alibaba.android.arouter.launcher.ARouter.getInstance().inject(this);
        super.onCreate(p2);
        return;
    }

    public void setListener()
    {
        android.widget.TextView v0_2 = ((com.yunke.aioutbound.databinding.ActivityNewAiScriptBinding) this.viewBinding());
        if (v0_2 != null) {
            v0_2.scrollView.setOnScrollChangeListener(new ns2(this));
            v0_2.btnFinish.setOnClickListener(new ps2(this, 0));
            v0_2.tvGeneratePrompt.setOnClickListener(new ps2(this, 1));
            return;
        } else {
            return;
        }
    }

    public void setLiveDataListener()
    {
        super.setLiveDataListener();
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_6 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_6 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_10 = v0_6.b;
            if (v0_10 != null) {
                v0_10.observe(this, new l32(11, new os2(this, 0)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_1 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_1 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_2 = v0_1.c;
            if (v0_2 != null) {
                v0_2.observe(this, new l32(11, new os2(this, 1)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_5 = ((com.yunke.aioutbound.view.main.model.script.NewAiScriptViewModel) this.viewModel());
        if (v0_5 != null) {
            com.yunke.lib_common.livedata.KLiveData$StickyLiveData v0_7 = v0_5.d;
            if (v0_7 != null) {
                v0_7.observe(this, new l32(11, new os2(this, 2)));
            }
        }
        com.yunke.lib_common.livedata.KLiveData.INSTANCE.with("event_prompt_to_script").observe(this, new l32(11, new os2(this, 3)));
        return;
    }
}
