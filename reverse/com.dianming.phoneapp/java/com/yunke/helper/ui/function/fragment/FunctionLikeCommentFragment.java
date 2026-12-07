package com.yunke.helper.ui.function.fragment;
public final class FunctionLikeCommentFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.FragmentFunctionLikeCommentBinding e;
    private final kotlin.Lazy f;
    private String g;
    private final kotlin.Lazy h;

    static FunctionLikeCommentFragment()
    {
        return;
    }

    public FunctionLikeCommentFragment()
    {
        kotlin.Lazy v0_6 = new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$special$$inlined$viewModels$default$2(v0_6), new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$special$$inlined$viewModels$default$3(v0_6, this));
        this.g = "";
        this.h = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$tabUIItems$2(this));
        return;
    }

    private final void C(String p8)
    {
        boolean v3_3;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.w(), p8);
        String v0_16 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.x().j(p8));
        com.yunke.helper.ui.function.FunctionActivity v2_0 = com.yunke.util.GsonUtils.a.d(v0_16);
        boolean v3_2 = new StringBuilder();
        v3_2.append("----it--it--");
        v3_2.append(v2_0);
        com.yunke.util.LogUtils.a.c(v3_2.toString());
        String v1_3 = this.t().layoutComment.etBigMessage;
        com.yunke.helper.ui.function.FunctionActivity v2_2 = 0;
        if (v0_16 == null) {
            v3_3 = 0;
        } else {
            v3_3 = v0_16.n();
        }
        com.yunke.repository.model.TabItem v4_1;
        v1_3.setText(v3_3);
        String v1_6 = this.t().layoutNew.swFirst;
        boolean v3_4 = 0;
        if (v0_16 == null) {
            v4_1 = 0;
        } else {
            v4_1 = v0_16.p();
        }
        String v0_8;
        v1_6.setChecked(v4_1);
        String v1_8 = this.t().editCommentCount;
        if (v0_16 == null) {
            v0_8 = "5";
        } else {
            v0_8 = v0_16.w();
            if (v0_8 == null) {
            }
        }
        String v0_17;
        v1_8.setText(v0_8);
        String v0_12 = ((com.yunke.repository.model.HomeFunctionItem) this.x().d().getValue());
        String v1_0 = "";
        if (v0_12 == null) {
            v0_17 = "";
        } else {
            String v0_13 = v0_12.getTabItem();
            if (v0_13 == null) {
            } else {
                String v0_15 = v0_13.iterator();
                while (v0_15.hasNext()) {
                    com.yunke.repository.model.TabItem v4_3 = v0_15.next();
                    if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.repository.model.TabItem) v4_3).getType(), p8)) {
                    }
                    com.yunke.repository.model.TabItem v4_4 = ((com.yunke.repository.model.TabItem) v4_3);
                    if (v4_4 == null) {
                    } else {
                        v0_17 = v4_4.getTabText();
                        if (v0_17 == null) {
                        }
                    }
                }
                v4_3 = 0;
            }
        }
        if (kotlin.text.StringsKt.contains$default(v0_17, "仅点赞", 0, 2, 0)) {
            v3_4 = 8;
        }
        String v0_2;
        this.t().groupComment.setVisibility(v3_4);
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_17, "仅点赞")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_17, "仅评论")) {
                v0_2 = "启动微信开始点评";
            } else {
                v0_2 = "启动微信开始评论";
            }
        } else {
            v0_2 = "启动微信开始点赞";
        }
        this.t().layoutBottom.tvBtn.setText(v0_2);
        String v8_1 = this.x().e(p8);
        String v0_4 = this.getActivity();
        if ((v0_4 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v2_2 = ((com.yunke.helper.ui.function.FunctionActivity) v0_4);
        }
        if (v2_2 != null) {
            String v0_5;
            if (v8_1 == null) {
                v0_5 = "";
            } else {
                v0_5 = v8_1.getTopText();
                if (v0_5 == null) {
                }
            }
            if (v8_1 != null) {
                String v8_2 = v8_1.getTopTextHint();
                if (v8_2 != null) {
                    v1_0 = v8_2;
                }
            }
            v2_2.M(v0_5, v1_0);
        }
        this.t().layoutTab.tvTabCount.setText(this.u());
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentFunctionLikeCommentBinding p(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p0)
    {
        return p0.t();
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p0)
    {
        return p0.g;
    }

    public static final synthetic void r(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void s(com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment p0, String p1)
    {
        p0.C(p1);
        return;
    }

    private final com.yunke.helper.ui.databinding.FragmentFunctionLikeCommentBinding t()
    {
        com.yunke.helper.ui.databinding.FragmentFunctionLikeCommentBinding v0 = this.e;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0);
        return v0;
    }

    private final java.util.List w()
    {
        return ((java.util.List) this.h.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels x()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void z(String p18)
    {
        String v2_8 = this.x().h().getValue();
        com.yunke.helper.ui.function.GroupGeneralTabSetting v3_3 = new StringBuilder();
        v3_3.append("--viewModel.tab.value--");
        v3_3.append(v2_8);
        v3_3.append("----tab--");
        v3_3.append(p18);
        com.yunke.util.LogUtils.a.c(v3_3.toString());
        com.yunke.helper.ui.function.viewModel.TabViewModels v1_1 = this.x();
        String v2_5 = ((String) this.x().h().getValue());
        if (v2_5 == null) {
            v2_5 = "left";
        }
        v1_1.l(v2_5, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, this.t().layoutComment.etBigMessage.getText().toString(), this.t().layoutNew.swFirst.m(), this.t().editCommentCount.getText().toString(), 0, 0, 0, 0, 0, 0, 0, 2033, 0));
        this.x().m(p18);
        return;
    }

    public final void A()
    {
        String v3_0;
        String v0_4 = this.x().e(this.g);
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

    public final String B()
    {
        String v0_0 = this.v();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "仅点赞")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v0_0, "仅评论")) {
                return "0";
            } else {
                return "2";
            }
        } else {
            return "1";
        }
    }

    public void k()
    {
        this.A();
        return;
    }

    public void n()
    {
        com.yunke.util.LogUtils.a.c("-----initData---");
        this.x().k(this.getArguments());
        this.y();
        this.t().layoutTab.clCenter.setOnClickListener(this);
        this.t().layoutTab.clLeft.setOnClickListener(this);
        this.t().layoutTab.clRight.setOnClickListener(this);
        this.t().tvCountSetting.setOnClickListener(this);
        this.t().layoutBottom.tvBtn.setOnClickListener(this);
        this.t().layoutBottom.clVideo.setOnClickListener(this);
        this.t().editCommentCount.setText("5");
        this.t().layoutComment.tvBigEditHint.setVisibility(8);
        this.t().layoutComment.etBigMessage.setHint("请在此处设置要评论的文本内容");
        this.t().layoutComment.tvBigEditTitle.setText("设置评论内容");
        this.t().layoutNew.tvFirstTitle.setText("今日最新");
        this.t().layoutNew.tvFirstHint.setText("只操作好友今日最新的一条朋友圈");
        android.widget.EditText v1_10 = this.t().layoutComment.etBigMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_10, "binding.layoutComment.etBigMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v1_10);
        return;
    }

    public android.view.View o()
    {
        this.e = com.yunke.helper.ui.databinding.FragmentFunctionLikeCommentBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.t().getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "binding.root");
        return v0_1;
    }

    public void onClick(android.view.View p5)
    {
        androidx.fragment.app.FragmentActivity v5_1;
        if (p5 == null) {
            v5_1 = 0;
        } else {
            v5_1 = Integer.valueOf(p5.getId());
        }
        androidx.fragment.app.FragmentActivity v0_1 = this.t().layoutTab.clLeft.getId();
        if ((v5_1 == null) || (v5_1.intValue() != v0_1)) {
            androidx.fragment.app.FragmentActivity v0_7 = this.t().layoutTab.clCenter.getId();
            if ((v5_1 == null) || (v5_1.intValue() != v0_7)) {
                androidx.fragment.app.FragmentActivity v0_11 = this.t().layoutTab.clRight.getId();
                if ((v5_1 == null) || (v5_1.intValue() != v0_11)) {
                    androidx.fragment.app.FragmentActivity v0_14 = this.t().tvCountSetting.getId();
                    if ((v5_1 == null) || (v5_1.intValue() != v0_14)) {
                        androidx.fragment.app.FragmentActivity v0_20 = this.t().layoutBottom.clVideo.getId();
                        if ((v5_1 == null) || (v5_1.intValue() != v0_20)) {
                            androidx.fragment.app.FragmentActivity v0_25 = this.t().layoutBottom.tvBtn.getId();
                            if ((v5_1 != null) && (v5_1.intValue() == v0_25)) {
                                androidx.fragment.app.FragmentActivity v0_27 = this.B();
                                String v2_5 = new StringBuilder();
                                v2_5.append("--typeSelected()--");
                                v2_5.append(v0_27);
                                com.yunke.util.LogUtils.a.c(v2_5.toString());
                                if (com.yunke.helper.f0.a()) {
                                    if (com.yunke.common.utils.b0.n()) {
                                        androidx.fragment.app.FragmentActivity v0_0 = this.requireActivity();
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_0, "requireActivity()");
                                        if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_0)) {
                                            androidx.fragment.app.FragmentActivity v5_11;
                                            androidx.fragment.app.FragmentActivity v5_10 = kotlin.text.StringsKt.toIntOrNull(this.t().editCommentCount.getText().toString());
                                            if (v5_10 == null) {
                                                v5_11 = 0;
                                            } else {
                                                v5_11 = v5_10.intValue();
                                            }
                                            if (com.yunke.helper.task.m4.M3(this.requireActivity(), v5_11, this.t().layoutNew.swFirst.m(), this.B(), this.t().layoutComment.etBigMessage.getText().toString())) {
                                                this.requireActivity().finish();
                                            }
                                        }
                                    } else {
                                        new com.yunke.helper.r0(this.requireActivity()).show();
                                        return;
                                    }
                                }
                            }
                            return;
                        } else {
                            this.A();
                            return;
                        }
                    } else {
                        androidx.fragment.app.FragmentActivity v0_15 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_15, "requireActivity()");
                        boolean v1_9 = this.t().editCommentCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "binding.editCommentCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v0_15, v1_9);
                        return;
                    }
                } else {
                    this.z("right");
                    return;
                }
            } else {
                this.z("center");
                return;
            }
        } else {
            this.z("left");
            return;
        }
    }

    public void onDestroyView()
    {
        super.onDestroyView();
        this.e = 0;
        return;
    }

    public final String u()
    {
        String v1_5;
        String v0_1 = new com.yunke.repository.model.TabItem(0, 0, 0, 0, 0, 0, 0, 127, 0);
        v0_1.setId(142);
        if (!com.yunke.helper.o0.e()) {
            StringBuilder v3_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "requireContext()");
            String v4_1 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getCurrentWechatId()");
            String v1_3 = com.yunke.util.FunctionalFrequencyUtil.a.w(v3_0, v4_1);
            StringBuilder v3_2 = new StringBuilder();
            v3_2.append(v1_3);
            v3_2.append(" 条");
            v1_5 = v3_2.toString();
        } else {
            v1_5 = "无限制";
        }
        String v0_2 = this.x().b(v0_1);
        StringBuilder v3_5 = new StringBuilder();
        v3_5.append("今日可用 ");
        v3_5.append(v1_5);
        v3_5.append(" | 累计点评 ");
        v3_5.append(v0_2);
        v3_5.append(" 条");
        return v3_5.toString();
    }

    public final String v()
    {
        String v0_3 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {this.t().layoutTab.tvLeft, this.t().layoutTab.tvCenter, this.t().layoutTab.tvRight})).iterator();
        while (v0_3.hasNext()) {
            android.widget.TextView v1_1 = v0_3.next();
            if (((android.widget.TextView) v1_1).isSelected()) {
            }
            android.widget.TextView v1_2 = ((android.widget.TextView) v1_1);
            if (v1_2 != null) {
                String v0_6 = v1_2.getText();
                if (v0_6 != null) {
                    String v0_7 = v0_6.toString();
                    if (v0_7 != null) {
                        return v0_7;
                    }
                }
            }
            return "";
        }
        v1_1 = 0;
    }

    public final void y()
    {
        this.x().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$initLiveData$1(this)));
        this.x().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$initLiveData$2(this)));
        this.x().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionLikeCommentFragment$initLiveData$3(this)));
        return;
    }
}
