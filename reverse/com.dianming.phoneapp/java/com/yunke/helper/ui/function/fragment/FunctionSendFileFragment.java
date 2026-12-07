package com.yunke.helper.ui.function.fragment;
public final class FunctionSendFileFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int o = 8;
    private com.yunke.helper.ui.databinding.FragmentSendFileBinding e;
    private com.yunke.helper.ui.function.adapter.FunctionSendFileAdapter f;
    private final int g;
    private final kotlin.Lazy h;
    private final java.util.Map i;
    private String j;
    private final kotlin.Lazy k;
    private final kotlin.Lazy l;
    private final kotlin.Lazy m;
    private final com.chad.library.adapter.base.listener.OnItemClickListener n;

    static FunctionSendFileFragment()
    {
        return;
    }

    public FunctionSendFileFragment()
    {
        this.g = 1;
        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onItemClickListener$1 v0_17 = new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$special$$inlined$viewModels$default$1(this);
        this.h = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$special$$inlined$viewModels$default$2(v0_17), new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$special$$inlined$viewModels$default$3(v0_17, this));
        this.i = new java.util.LinkedHashMap();
        this.j = "";
        this.k = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$tabUIItems$2(this));
        this.l = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$labelLeftList$2(this));
        this.m = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$labelViewMap$2(this));
        this.n = new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onItemClickListener$1(this);
        return;
    }

    private final java.util.List B()
    {
        return ((java.util.List) this.k.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels C()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.h.getValue());
    }

    private final void G(String p8)
    {
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.B(), p8);
        String v8_1 = this.C().e(p8);
        android.widget.TextView v0_1 = this.e;
        com.yunke.helper.ui.databinding.FragmentSendFileBinding v2 = 0;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutTime.editTime.setText("5");
        android.widget.TextView v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutStartIndex.editStartIndexCount.setText("1");
        String v3_2 = this.z();
        String v4_0 = this.e;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        android.widget.TextView v0_10;
        com.yunke.helper.ui.function.FunctionUiHelper.a.n(v3_2, "left", v4_0.layoutLabel.tvLabelContent, this.i);
        android.widget.TextView v0_8 = this.getActivity();
        if (!(v0_8 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_10 = 0;
        } else {
            v0_10 = ((com.yunke.helper.ui.function.FunctionActivity) v0_8);
        }
        if (v0_10 != null) {
            String v4_3;
            String v3_4 = "";
            if (v8_1 == null) {
                v4_3 = "";
            } else {
                v4_3 = v8_1.getTopText();
                if (v4_3 == null) {
                }
            }
            if (v8_1 != null) {
                String v5_1 = v8_1.getTopTextHint();
                if (v5_1 != null) {
                    v3_4 = v5_1;
                }
            }
            v0_10.M(v4_3, v3_4);
        }
        android.widget.TextView v0_11 = this.e;
        if (v0_11 != null) {
            v2 = v0_11;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v2.layoutTab.tvTabCount.setText(this.x(v8_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentSendFileBinding p(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.List r(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.y();
    }

    public static final synthetic java.util.Map s(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.function.adapter.FunctionSendFileAdapter t(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels u(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0)
    {
        return p0.C();
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0, String p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionSendFileFragment p0, String p1)
    {
        p0.G(p1);
        return;
    }

    private final java.util.List y()
    {
        return ((java.util.List) this.l.getValue());
    }

    private final java.util.Map z()
    {
        return ((java.util.Map) this.m.getValue());
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener A()
    {
        return this.n;
    }

    public final void D()
    {
        this.C().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$initLiveData$1(this)));
        this.C().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$initLiveData$2(this)));
        this.C().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$initLiveData$3(this)));
        return;
    }

    public final void E()
    {
        this.f = new com.yunke.helper.ui.function.adapter.FunctionSendFileAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.e;
        com.yunke.helper.ui.function.adapter.FunctionSendFileAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this.requireContext(), 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.f;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {2131363490}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.f;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemClickListener(this.n);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.e;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.rv.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.e;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rv;
        com.yunke.helper.ui.function.adapter.FunctionSendFileAdapter v1_1 = this.f;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    public final void F()
    {
        String v3_0;
        String v0_4 = this.C().e(this.j);
        androidx.fragment.app.FragmentActivity v2 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "requireActivity()");
        if (v0_4 == null) {
            v3_0 = "";
        } else {
            v3_0 = v0_4.getTabText();
            if (v3_0 == null) {
            }
        }
        String v0_1;
        if (v0_4 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_4.getId());
        }
        com.yunke.helper.ui.web.OperationVideoWebActivity.g.a(v2, v3_0, String.valueOf(v0_1));
        return;
    }

    public void k()
    {
        this.F();
        return;
    }

    public void n()
    {
        this.C().k(this.getArguments());
        this.D();
        this.E();
        com.yunke.helper.ui.function.FunctionUiHelper v0_8 = this.e;
        android.widget.EditText v1_0 = 0;
        if (v0_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_8 = 0;
        }
        v0_8.layoutTab.clCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_16 = this.e;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_16 = 0;
        }
        v0_16.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_19 = this.e;
        if (v0_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_19 = 0;
        }
        v0_19.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_22 = this.e;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_22 = 0;
        }
        v0_22.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_25 = this.e;
        if (v0_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_25 = 0;
        }
        v0_25.layoutTime.tvTimeSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_28 = this.e;
        if (v0_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_28 = 0;
        }
        v0_28.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_31 = this.e;
        if (v0_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_31 = 0;
        }
        v0_31.layoutLabel.clLabelLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_34 = this.e;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.layoutLabel.clLabelCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_37 = this.e;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.layoutLabel.clLabelRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_40 = this.e;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.layoutLabel.tvLabelContent.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_43 = this.e;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        v0_43.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_46 = this.e;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.layoutComment.tvBigEditTitle.setText("设置好友留言信息");
        com.yunke.helper.ui.function.FunctionUiHelper v0_49 = this.e;
        if (v0_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_49 = 0;
        }
        v0_49.layoutComment.etBigMessage.setHint("请填写留言信息");
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutBottom.tvBtn.setText("启动微信开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutStartIndex.tvStartIndexRight.setText("个好友开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.clAddFile.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_10 = this.e;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.databinding.FragmentSendFileBinding v3_3 = this.e;
        if (v3_3 != null) {
            v1_0 = v3_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_2 = v1_0.layoutComment.etBigMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutComment.etBigMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v1_2);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentSendFileBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireContext()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }

    public void onActivityResult(int p7, int p8, android.content.Intent p9)
    {
        super.onActivityResult(p7, p8, p9);
        if ((p7 == this.g) && ((p8 == -1) && (p9 != null))) {
            androidx.constraintlayout.widget.ConstraintLayout v7_5 = p9.getData();
            if (v7_5 != null) {
                int v8_5 = this.requireActivity().getContentResolver().getType(v7_5);
                String v9_1 = com.yunke.util.LogUtils.a;
                com.yunke.common.net.entity.MaterialMsgsEntity v0_2 = new StringBuilder();
                v0_2.append("---mimeType--");
                v0_2.append(v8_5);
                v9_1.c(v0_2.toString());
                if (!android.text.TextUtils.isEmpty(v8_5)) {
                    java.io.File v2 = com.blankj.utilcode.util.s1.g(v7_5);
                    com.yunke.common.net.entity.MaterialMsgsEntity v0_5 = com.yunke.helper.utils.TaskPushFileUtils.a;
                    String v1_1 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "requireContext()");
                    String v1_2 = v0_5.e(v1_1, v7_5);
                    if (v1_2 == null) {
                        String v1_3 = v2.getName();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "file.name");
                        if (v8_5 == 0) {
                            v8_5 = "";
                        }
                        v1_2 = v0_5.d(v1_3, v8_5);
                    }
                    int v8_6 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "requireContext()");
                    androidx.constraintlayout.widget.ConstraintLayout v7_4 = v0_5.a(v8_6, v7_5);
                    int v8_8 = new StringBuilder();
                    v8_8.append("fileNameFromUri: ");
                    v8_8.append(v1_2);
                    v9_1.c(v8_8.toString());
                    int v8_10 = v2.getAbsolutePath();
                    long v4_3 = new StringBuilder();
                    v4_3.append("Selected file: ");
                    v4_3.append(v8_10);
                    v9_1.c(v4_3.toString());
                    String v3_1 = v1_2;
                    String v1_4 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_4, "requireContext()");
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2, "file");
                    if (v0_5.g(v1_4, v2, v3_1, 20971520)) {
                        int v8_15 = this.f;
                        String v9_2 = 0;
                        if (v8_15 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v8_15 = 0;
                        }
                        com.yunke.common.net.entity.MaterialMsgsEntity v0_7 = new com.yunke.common.net.entity.MaterialMsgsEntity();
                        v0_7.setType("5");
                        v0_7.setFileName(v3_1);
                        v0_7.setDesc(v3_1);
                        v0_7.setContent(v2.getAbsolutePath());
                        v0_7.setFileSize(v7_4);
                        v8_15.addData(v0_7);
                        androidx.constraintlayout.widget.ConstraintLayout v7_6 = this.e;
                        if (v7_6 != null) {
                            v9_2 = v7_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v9_2.clAddFile.setVisibility(8);
                    }
                } else {
                    com.yunke.common.util.a.b(this.requireContext(), "无法识别文件，请重新获取");
                    return;
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p18)
    {
        com.yunke.helper.script.CoroutineScriptExecutor v2_11;
        androidx.fragment.app.FragmentActivity v1_0 = 0;
        if (p18 == null) {
            v2_11 = 0;
        } else {
            v2_11 = Integer.valueOf(p18.getId());
        }
        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_6 = this.e;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_10 = v3_6.layoutStartIndex.tvStartIndexSetting.getId();
        if ((v2_11 == null) || (v2_11.intValue() != v3_10)) {
            com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_57 = this.e;
            if (v3_57 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_57 = 0;
            }
            com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_65 = v3_57.layoutTime.tvTimeSetting.getId();
            if ((v2_11 == null) || (v2_11.intValue() != v3_65)) {
                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_69 = this.e;
                if (v3_69 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_69 = 0;
                }
                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_72 = v3_69.layoutBottom.clVideo.getId();
                if ((v2_11 == null) || (v2_11.intValue() != v3_72)) {
                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_73 = this.e;
                    if (v3_73 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_73 = 0;
                    }
                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_76 = v3_73.layoutLabel.clLabelLeft.getId();
                    if ((v2_11 == null) || (v2_11.intValue() != v3_76)) {
                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_77 = this.e;
                        if (v3_77 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_77 = 0;
                        }
                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_80 = v3_77.layoutLabel.clLabelCenter.getId();
                        if ((v2_11 == null) || (v2_11.intValue() != v3_80)) {
                            com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_0 = this.e;
                            if (v3_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_0 = 0;
                            }
                            com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_3 = v3_0.layoutLabel.clLabelRight.getId();
                            if ((v2_11 == null) || (v2_11.intValue() != v3_3)) {
                                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_11 = this.e;
                                if (v3_11 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_11 = 0;
                                }
                                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_14 = v3_11.layoutLabel.tvLabelContent.getId();
                                String v7_1 = "0";
                                androidx.constraintlayout.widget.ConstraintLayout v8_0 = 0;
                                if ((v2_11 == null) || (v2_11.intValue() != v3_14)) {
                                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_34 = this.e;
                                    if (v3_34 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_34 = 0;
                                    }
                                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_36 = v3_34.clAddFile.getId();
                                    if ((v2_11 == null) || (v2_11.intValue() != v3_36)) {
                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_40 = this.e;
                                        if (v3_40 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_40 = 0;
                                        }
                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_43 = v3_40.layoutBottom.tvBtn.getId();
                                        if ((v2_11 != null) && ((v2_11.intValue() == v3_43) && (com.yunke.helper.f0.a()))) {
                                            if (com.yunke.common.utils.b0.n()) {
                                                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_44 = this.requireActivity();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_44, "requireActivity()");
                                                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v3_44)) {
                                                    com.yunke.helper.script.CoroutineScriptExecutor v2_17 = this.f;
                                                    if (v2_17 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                                        v2_17 = 0;
                                                    }
                                                    if (!v2_17.getData().isEmpty()) {
                                                        com.yunke.helper.script.CoroutineScriptExecutor v2_20 = this.f;
                                                        if (v2_20 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                                            v2_20 = 0;
                                                        }
                                                        com.yunke.helper.script.CoroutineScriptExecutor v2_23 = ((com.yunke.common.net.entity.MaterialMsgsEntity) kotlin.collections.CollectionsKt.first(v2_20.getData()));
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_46 = this.e;
                                                        if (v3_46 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_46 = 0;
                                                        }
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_52;
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_51 = kotlin.text.StringsKt.toIntOrNull(v3_46.layoutStartIndex.editStartIndexCount.getText().toString());
                                                        if (v3_51 == null) {
                                                            v3_52 = 0;
                                                        } else {
                                                            v3_52 = v3_51.intValue();
                                                        }
                                                        int v15;
                                                        if (v3_52 <= null) {
                                                            v15 = 0;
                                                        } else {
                                                            v15 = (v3_52 - 1);
                                                        }
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_54 = this.e;
                                                        if (v3_54 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_54 = 0;
                                                        }
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_60 = kotlin.text.StringsKt.toIntOrNull(v3_54.layoutTime.editTime.getText().toString());
                                                        if (v3_60 != null) {
                                                            v8_0 = v3_60.intValue();
                                                        }
                                                        int v16 = v8_0;
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_61 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                        android.content.Context v5_22 = this.e;
                                                        if (v5_22 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v5_22 = 0;
                                                        }
                                                        android.content.Context v5_24 = v5_22.layoutLabel.clLabelCenter;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_24, "binding.layoutLabel.clLabelCenter");
                                                        androidx.constraintlayout.widget.ConstraintLayout v8_1 = this.e;
                                                        if (v8_1 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v8_1 = 0;
                                                        }
                                                        androidx.constraintlayout.widget.ConstraintLayout v8_3 = v8_1.layoutLabel.clLabelRight;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_3, "binding.layoutLabel.clLabelRight");
                                                        String v13_1 = v3_61.i(v5_24, v8_3);
                                                        android.content.Context v5_25 = this.e;
                                                        if (v5_25 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v5_25 = 0;
                                                        }
                                                        android.content.Context v5_27 = v5_25.layoutLabel.clLabelCenter;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_27, "binding.layoutLabel.clLabelCenter");
                                                        androidx.constraintlayout.widget.ConstraintLayout v6_8 = this.e;
                                                        if (v6_8 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v6_8 = 0;
                                                        }
                                                        androidx.constraintlayout.widget.ConstraintLayout v6_10 = v6_8.layoutLabel.clLabelRight;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_10, "binding.layoutLabel.clLabelRight");
                                                        com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_63 = v3_61.j(v5_27, v6_10);
                                                        android.content.Context v5_28 = this.e;
                                                        if (v5_28 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v5_28 = 0;
                                                        }
                                                        com.yunke.helper.script.CoroutineScriptExecutor v2_28;
                                                        String v10_1 = v5_28.layoutComment.etBigMessage.getText().toString();
                                                        String v11_1 = v2_23.getContent();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_1, "entity.content");
                                                        String v12_1 = v2_23.getFileName();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "entity.fileName");
                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v13_1)) {
                                                            v2_28 = String.valueOf(this.i.get(v3_63));
                                                        } else {
                                                            v2_28 = "";
                                                        }
                                                        com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3(new com.yunke.helper.script.entity.WechatSendFileEntity(v10_1, v11_1, v12_1, v13_1, v2_28, v15, v16), 0), "文件分享");
                                                        this.requireActivity().finish();
                                                    } else {
                                                        com.yunke.common.util.a.b(this.requireContext(), "请设置文件内容");
                                                        return;
                                                    }
                                                }
                                            } else {
                                                new com.yunke.helper.r0(this.requireActivity()).show();
                                                return;
                                            }
                                        }
                                    } else {
                                        androidx.fragment.app.FragmentActivity v1_14 = new android.content.Intent("android.intent.action.OPEN_DOCUMENT");
                                        v1_14.addCategory("android.intent.category.OPENABLE");
                                        v1_14.setType("*/*");
                                        com.yunke.helper.script.CoroutineScriptExecutor v2_9 = android.provider.DocumentsContract.buildRootUri("com.android.externalstorage.documents", "primary");
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_9, "buildRootUri(\"com.androi…ge.documents\", \"primary\")");
                                        v1_14.putExtra("android.provider.extra.INITIAL_URI", v2_9);
                                        this.startActivityForResult(v1_14, com.yunke.helper.ui.function.fragment.FunctionSendFileFragment v0.g);
                                        return;
                                    }
                                } else {
                                    com.yunke.helper.script.CoroutineScriptExecutor v2_3 = new android.content.Intent();
                                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_17 = this.C().i().getValue();
                                    kotlin.jvm.internal.Intrinsics.checkNotNull(v3_17);
                                    if (kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) v3_17).getTabText(), "群", 0, 2, 0)) {
                                        v7_1 = "1";
                                    }
                                    v2_3.putExtra("type", v7_1);
                                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_22 = this.e;
                                    if (v3_22 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_22 = 0;
                                    }
                                    com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_25 = v3_22.layoutLabel.tvLabelContent.getText();
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_25, "binding.layoutLabel.tvLabelContent.text");
                                    if (v3_25.length() > 0) {
                                        android.content.Context v5_20 = this.e;
                                        if (v5_20 != null) {
                                            v1_0 = v5_20;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        v2_3.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v1_0.layoutLabel.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                    }
                                    v2_3.putExtra("key", "key_wechat_friend_label");
                                    v2_3.putExtra("function", 1);
                                    v2_3.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                    androidx.fragment.app.FragmentActivity v1_12 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                    if (v1_12 != null) {
                                        v1_12.c(v2_3, 0, new com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$$inlined$forActivityResult$default$1(this));
                                        return;
                                    }
                                }
                            } else {
                                com.yunke.helper.script.CoroutineScriptExecutor v2_0 = com.yunke.util.LogUtils.a;
                                v2_0.c("----click--label---");
                                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_5 = p18.getId();
                                android.content.Context v5_0 = this.e;
                                if (v5_0 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v5_0 = 0;
                                }
                                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_9;
                                if (v3_5 != v5_0.layoutLabel.clLabelLeft.getId()) {
                                    android.content.Context v5_4 = this.e;
                                    if (v5_4 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v5_4 = 0;
                                    }
                                    if (v3_5 != v5_4.layoutLabel.clLabelCenter.getId()) {
                                        android.content.Context v5_8 = this.e;
                                        if (v5_8 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v5_8 = 0;
                                        }
                                        if (v3_5 != v5_8.layoutLabel.clLabelRight.getId()) {
                                            return;
                                        } else {
                                            v3_9 = "right";
                                        }
                                    } else {
                                        v3_9 = "center";
                                    }
                                } else {
                                    v3_9 = "left";
                                }
                                android.content.Context v5_13 = com.yunke.util.GsonUtils.a.d(this.i);
                                androidx.constraintlayout.widget.ConstraintLayout v6_3 = new StringBuilder();
                                v6_3.append("---labelMap==");
                                v6_3.append(v5_13);
                                v6_3.append("---selectedType--");
                                v6_3.append(v3_9);
                                v2_0.c(v6_3.toString());
                                android.content.Context v5_16 = this.z();
                                androidx.constraintlayout.widget.ConstraintLayout v6_4 = this.e;
                                if (v6_4 != null) {
                                    v1_0 = v6_4;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                com.yunke.helper.ui.function.FunctionUiHelper.a.n(v5_16, v3_9, v1_0.layoutLabel.tvLabelContent, this.i);
                                return;
                            }
                        }
                    }
                    return;
                } else {
                    this.F();
                    return;
                }
            } else {
                com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_68 = this.requireActivity();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_68, "requireActivity()");
                android.content.Context v5_29 = this.e;
                if (v5_29 != null) {
                    v1_0 = v5_29;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                androidx.fragment.app.FragmentActivity v1_23 = v1_0.layoutTime.editTime;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_23, "binding.layoutTime.editTime");
                com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_68, v1_23);
                return;
            }
        } else {
            com.yunke.helper.ui.function.fragment.FunctionSendFileFragment$onClick$3 v3_28 = this.requireActivity();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_28, "requireActivity()");
            android.content.Context v5_21 = this.e;
            if (v5_21 != null) {
                v1_0 = v5_21;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            androidx.fragment.app.FragmentActivity v1_16 = v1_0.layoutStartIndex.editStartIndexCount;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_16, "binding.layoutStartIndex.editStartIndexCount");
            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_28, v1_16);
            return;
        }
    }

    public final String x(com.yunke.repository.model.TabItem p3)
    {
        String v3_2 = this.C().b(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("今日可用无限制 | 累计群发 ");
        v0_2.append(v3_2);
        v0_2.append(" 条");
        return v0_2.toString();
    }
}
