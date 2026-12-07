package com.yunke.helper.ui.function.fragment;
public final class FunctionClearNonFriendFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int i = 8;
    private com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding e;
    private final kotlin.Lazy f;
    private String g;
    private final kotlin.Lazy h;

    static FunctionClearNonFriendFragment()
    {
        return;
    }

    public FunctionClearNonFriendFragment()
    {
        kotlin.Lazy v0_6 = new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$special$$inlined$viewModels$default$2(v0_6), new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$special$$inlined$viewModels$default$3(v0_6, this));
        this.g = "";
        this.h = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$tabUIItems$2(this));
        return;
    }

    private final void A(String p22)
    {
        com.yunke.helper.ui.function.viewModel.TabViewModels v1_2 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.x().j(this.g));
        String v2_2 = this.x();
        String v3 = this.g;
        CharSequence v4_0 = this.e;
        java.util.List v6 = 0;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        boolean v17 = v4_0.rbPrecise.isChecked();
        CharSequence v4_2 = this.e;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        String v9 = v4_2.etCommentMessage.getText().toString();
        CharSequence v4_5 = this.e;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        boolean v10 = v4_5.layoutFirst.swFirst.m();
        CharSequence v4_8 = this.e;
        if (v4_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_8 = 0;
        }
        String v11 = v4_8.layoutStartIndex.editStartIndexCount.getText().toString();
        CharSequence v4_12 = this.e;
        if (v4_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_12 = 0;
        }
        String v15 = v4_12.tvLabelContent.getText().toString();
        if (v1_2 != null) {
            v6 = v1_2.v();
        }
        v2_2.l(v3, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, v9, v10, v11, 0, 0, 0, v15, 0, v17, v6, 369, 0));
        this.x().m(p22);
        return;
    }

    private final void B(int p3, android.widget.RadioButton p4)
    {
        android.graphics.drawable.Drawable v3_1 = this.getResources().getDrawable(p3);
        v3_1.setBounds(0, 0, 50, 50);
        p4.setCompoundDrawables(v3_1, 0, 0, 0);
        return;
    }

    private final void E(String p11)
    {
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.w(), p11);
        android.widget.TextView v0_17 = this.x().e(p11);
        String v2_0 = 8;
        int v5 = 0;
        com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v6 = 0;
        if (v0_17 != null) {
            android.widget.TextView v0_2 = kotlin.text.StringsKt.contains$default(v0_17.getTabText(), "消息", 0, 2, 0);
            String v7_8 = this.e;
            if (v7_8 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_8 = 0;
            }
            int v8_0;
            if (v0_2 == null) {
                v8_0 = 0;
            } else {
                v8_0 = 8;
            }
            v7_8.clModel.setVisibility(v8_0);
            String v7_10 = this.e;
            if (v7_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_10 = 0;
            }
            int v8_1;
            if (v0_2 == null) {
                v8_1 = 8;
            } else {
                v8_1 = 0;
            }
            v7_10.tvCommentHint.setVisibility(v8_1);
            String v7_12 = this.e;
            if (v7_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v7_12 = 0;
            }
            android.widget.TextView v0_13;
            if (v0_2 == null) {
                v0_13 = "选择模式";
            } else {
                v0_13 = "设置验证信息";
            }
            v7_12.tvCommentTitle.setText(v0_13);
        }
        android.widget.TextView v0_16 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.x().j(p11));
        String v7_14 = this.e;
        if (v7_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_14 = 0;
        }
        String v9_2;
        String v7_15 = v7_14.rbPrecise;
        if (v0_16 == null) {
            v9_2 = 1;
        } else {
            v9_2 = v0_16.q();
        }
        String v9_3;
        if (v9_2 != 1) {
            v9_3 = 0;
        } else {
            v9_3 = 1;
        }
        v7_15.setChecked(v9_3);
        String v7_16 = this.e;
        if (v7_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_16 = 0;
        }
        if ((v0_16 == null) || (v0_16.q())) {
            String v9_5 = 0;
        } else {
            v9_5 = 1;
        }
        v7_16.rbQuick.setChecked(v9_5);
        String v7_18 = this.e;
        if (v7_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_18 = 0;
        }
        if ((v0_16 == null) || (v0_16.q())) {
            String v9_7 = 0;
        } else {
            v9_7 = 1;
        }
        String v9_8;
        if (v9_7 == null) {
            v9_8 = "首先查朋友圈是否被屏蔽，若被屏蔽则向该好友发一条消息，进一步验证是否已被拉黑删除";
        } else {
            v9_8 = "仅朋友圈是否被屏蔽，被屏蔽不一定代表被拉黑删除";
        }
        String v1_1;
        v7_18.tvModelHint.setText(v9_8);
        String v7_21 = this.x().e(p11);
        if (v7_21 == null) {
            v1_1 = 0;
        } else {
            String v7_22 = v7_21.getTabText();
            if ((v7_22 == null) || (kotlin.text.StringsKt.contains$default(v7_22, "消息", 0, 2, 0) != 1)) {
            } else {
                v1_1 = 1;
            }
        }
        if (v1_1 == null) {
            String v1_2 = this.e;
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            if ((v0_16 == null) || (v0_16.q())) {
                String v7_1 = 0;
            } else {
                v7_1 = 1;
            }
            String v7_2;
            if (v7_1 == null) {
                v7_2 = 0;
            } else {
                v7_2 = 8;
            }
            v1_2.clEditComment.setVisibility(v7_2);
        } else {
            String v1_4 = this.e;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            v1_4.clEditComment.setVisibility(0);
        }
        String v1_6 = this.e;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        String v7_3;
        String v1_7 = v1_6.etCommentMessage;
        if (v0_16 == null) {
            v7_3 = 0;
        } else {
            v7_3 = v0_16.n();
        }
        v1_7.setText(v7_3);
        String v1_8 = this.e;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        String v7_6;
        String v1_9 = v1_8.tvNot;
        if (v0_16 == null) {
            v7_6 = 0;
        } else {
            String v7_4 = v0_16.n();
            if ((v7_4 == null) || (kotlin.text.StringsKt.contains$default(v7_4, "{备注}", 0, 2, 0) != 1)) {
            } else {
                v7_6 = 1;
            }
        }
        v1_9.setSelected(v7_6);
        String v1_10 = this.e;
        if (v1_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_10 = 0;
        }
        String v3_1;
        String v1_11 = v1_10.tvLoveNot;
        if (v0_16 == null) {
            v3_1 = 0;
        } else {
            String v7_7 = v0_16.n();
            if ((v7_7 == null) || (kotlin.text.StringsKt.contains$default(v7_7, "{特殊备注}", 0, 2, 0) != 1)) {
            } else {
                v3_1 = 1;
            }
        }
        v1_11.setSelected(v3_1);
        String v1_12 = this.e;
        if (v1_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_12 = 0;
        }
        String v3_2;
        String v1_14 = v1_12.layoutFirst.swFirst;
        if (v0_16 == null) {
            v3_2 = 0;
        } else {
            v3_2 = v0_16.p();
        }
        v1_14.setChecked(v3_2);
        String v1_15 = this.e;
        if (v1_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_15 = 0;
        }
        String v3_3;
        String v1_17 = v1_15.layoutStartIndex.editStartIndexCount;
        if (v0_16 == null) {
            v3_3 = "1";
        } else {
            v3_3 = v0_16.w();
            if (v3_3 == null) {
            }
        }
        v1_17.setText(v3_3);
        String v1_18 = this.e;
        if (v1_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_18 = 0;
        }
        String v3_4;
        String v1_19 = v1_18.tvLabelContent;
        if (v0_16 == null) {
            v3_4 = 0;
        } else {
            v3_4 = v0_16.t();
        }
        v1_19.setText(v3_4);
        String v1_20 = this.e;
        if (v1_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_20 = 0;
        }
        String v3_5;
        String v1_22 = v1_20.layoutBottom.tvResume;
        if (v0_16 == null) {
            v3_5 = 0;
        } else {
            v3_5 = v0_16.v();
        }
        if ((v3_5 != null) && (!v3_5.isEmpty())) {
            String v3_7 = 0;
        } else {
            v3_7 = 1;
        }
        if (v3_7 == null) {
            v2_0 = 0;
        }
        v1_22.setVisibility(v2_0);
        String v1_23 = this.e;
        if (v1_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_23 = 0;
        }
        android.widget.TextView v0_3;
        String v1_25 = v1_23.layoutBottom.tvBtn;
        if (v0_16 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_16.v();
        }
        if ((v0_3 == null) || (v0_3.isEmpty())) {
            v5 = 1;
        }
        android.widget.TextView v0_5;
        if (v5 != 0) {
            v0_5 = 2131232962;
        } else {
            v0_5 = 2131233005;
        }
        android.widget.TextView v0_8;
        v1_25.setBackgroundResource(v0_5);
        String v11_1 = this.x().e(p11);
        android.widget.TextView v0_7 = this.getActivity();
        if (!(v0_7 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_8 = 0;
        } else {
            v0_8 = ((com.yunke.helper.ui.function.FunctionActivity) v0_7);
        }
        if (v0_8 != null) {
            String v2_1;
            String v1_27 = "";
            if (v11_1 == null) {
                v2_1 = "";
            } else {
                v2_1 = v11_1.getTopText();
                if (v2_1 == null) {
                }
            }
            if (v11_1 != null) {
                String v3_8 = v11_1.getTopTextHint();
                if (v3_8 != null) {
                    v1_27 = v3_8;
                }
            }
            v0_8.M(v2_1, v1_27);
        }
        android.widget.TextView v0_9 = this.e;
        if (v0_9 != null) {
            v6 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v6.layoutTab.tvTabCount.setText(this.v(v11_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding p(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0)
    {
        return p0.g;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels r(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0)
    {
        return p0.x();
    }

    public static final synthetic void s(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.y(p1);
        return;
    }

    public static final synthetic void t(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0, String p1)
    {
        p0.g = p1;
        return;
    }

    public static final synthetic void u(com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment p0, String p1)
    {
        p0.E(p1);
        return;
    }

    private final java.util.List w()
    {
        return ((java.util.List) this.h.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels x()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void y(com.yunke.repository.model.HomeFunctionItem p23)
    {
        String v0_1 = p23.getTabItem().size();
        int v2_0 = 0;
        while (v2_0 < v0_1) {
            com.yunke.common.net.entity.OperationCacheEntity v3_4;
            if (!kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) p23.getTabItem().get(v2_0)).getTabText(), "消息", 0, 2, 0)) {
                v3_4 = "key_quick_and_message_dead_powder_cache";
            } else {
                v3_4 = "key_message_detection_dead_powder_cache";
            }
            String v4_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            com.yunke.common.net.entity.OperationCacheEntity v3_5 = v4_1.g(v3_4);
            if (v3_5 != null) {
                com.yunke.helper.ui.function.viewModel.TabViewModels v5_1 = this.x();
                String v4_2 = v4_1.h(String.valueOf(v2_0));
                String v6_2 = v3_5.getMessageType();
                if (v6_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "operationCacheEntity.messageType ?: \"0\"");
                } else {
                    v6_2 = "0";
                }
                String v10;
                boolean v18 = kotlin.jvm.internal.Intrinsics.areEqual(v6_2, "0");
                String v6_3 = v3_5.getMessage();
                if (v6_3 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "operationCacheEntity.message?:\"\"");
                    v10 = v6_3;
                } else {
                    v10 = "";
                }
                String v6_6;
                boolean v11 = v3_5.isFirstPhoto();
                String v6_4 = v3_5.getAddStartIndex();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "operationCacheEntity.addStartIndex");
                String v6_5 = kotlin.text.StringsKt.toIntOrNull(v6_4);
                if (v6_5 == null) {
                    v6_6 = 0;
                } else {
                    v6_6 = v6_5.intValue();
                }
                String v16;
                String v12 = String.valueOf((v6_6 + 1));
                String v6_8 = v3_5.getSplit();
                if (v6_8 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_8, "operationCacheEntity.split?:\"\"");
                    v16 = v6_8;
                } else {
                    v16 = "";
                }
                v5_1.l(v4_2, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, v10, v11, v12, 0, 0, 0, v16, 0, v18, v3_5.getmSendList(), 369, 0));
            }
            v2_0++;
        }
        return;
    }

    public final void C(String p2, String p3, boolean p4, String p5, String p6, boolean p7)
    {
        String v2_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "startIndex");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "label");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "messageType");
        com.yunke.common.net.entity.OperationCacheEntity v0_5 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_5.setMessage(p2);
        v0_5.setFirstPhoto(p4);
        v0_5.setAddStartIndex(p3);
        v0_5.setSplit(p5);
        v0_5.setMessageType(p6);
        if (!p7) {
            v2_1 = "key_quick_and_message_dead_powder_cache";
        } else {
            v2_1 = "key_message_detection_dead_powder_cache";
        }
        com.yunke.common.utils.b0.s(v2_1, new com.google.gson.Gson().toJson(v0_5));
        return;
    }

    public final void D()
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

    public void k()
    {
        this.D();
        return;
    }

    public void n()
    {
        this.x().k(this.getArguments());
        this.z();
        com.yunke.helper.ui.function.FunctionUiHelper v0_4 = this.e;
        android.widget.EditText v1_0 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutTab.clCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_21 = this.e;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_26 = this.e;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_32 = this.e;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_35 = this.e;
        if (v0_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_35 = 0;
        }
        v0_35.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_38 = this.e;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.tvNoteHint.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_40 = this.e;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.tvLabelContent.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_42 = this.e;
        if (v0_42 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_42 = 0;
        }
        v0_42.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_45 = this.e;
        if (v0_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_45 = 0;
        }
        v0_45.clQuick.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_47 = this.e;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.clPrecise.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_49 = this.e;
        if (v0_49 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_49 = 0;
        }
        v0_49.tvNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_51 = this.e;
        if (v0_51 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_51 = 0;
        }
        v0_51.tvLoveNot.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_53 = this.e;
        if (v0_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_53 = 0;
        }
        v0_53.layoutBottom.tvResume.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        com.yunke.helper.ui.function.FunctionUiHelper v0_2 = v0_1.rbQuick;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.rbQuick");
        this.B(2131232853, v0_2);
        com.yunke.helper.ui.function.FunctionUiHelper v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        com.yunke.helper.ui.function.FunctionUiHelper v0_5 = v0_3.rbPrecise;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "binding.rbPrecise");
        this.B(2131232853, v0_5);
        com.yunke.helper.ui.function.FunctionUiHelper v0_6 = this.e;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.layoutFirst.tvFirstTitle.setText("删除非好友");
        com.yunke.helper.ui.function.FunctionUiHelper v0_10 = this.e;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.layoutFirst.tvFirstHint.setText("如果不删除，备注为A00非好友_的昵称");
        com.yunke.helper.ui.function.FunctionUiHelper v0_14 = this.e;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.layoutBottom.tvBtn.setText("启动微信开始清理");
        com.yunke.helper.ui.function.FunctionUiHelper v0_17 = this.e;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.layoutStartIndex.tvStartIndexRight.setText("个好友开始发送");
        com.yunke.helper.ui.function.FunctionUiHelper v0_20 = this.e;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_20 = 0;
        }
        v0_20.etCommentMessage.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$initData$1(this));
        com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding v3_8 = this.e;
        if (v3_8 != null) {
            v1_0 = v3_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_1 = v1_0.etCommentMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.etCommentMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v1_1);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentClearNonFriendBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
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

    public void onClick(android.view.View p20)
    {
        boolean v2_15;
        androidx.fragment.app.FragmentActivity v1_0 = 0;
        if (p20 == null) {
            v2_15 = 0;
        } else {
            v2_15 = Integer.valueOf(p20.getId());
        }
        boolean v3_2 = this.e;
        if (!v3_2) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        boolean v3_13 = v3_2.layoutTab.clLeft.getId();
        if ((!v2_15) || (v2_15.intValue() != v3_13)) {
            boolean v3_25 = this.e;
            if (!v3_25) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_25 = 0;
            }
            boolean v3_39 = v3_25.layoutTab.clCenter.getId();
            if ((!v2_15) || (v2_15.intValue() != v3_39)) {
                boolean v3_55 = this.e;
                if (!v3_55) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_55 = 0;
                }
                boolean v3_63 = v3_55.layoutTab.clRight.getId();
                if ((!v2_15) || (v2_15.intValue() != v3_63)) {
                    boolean v3_66 = this.e;
                    if (!v3_66) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_66 = 0;
                    }
                    boolean v3_70 = v3_66.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((!v2_15) || (v2_15.intValue() != v3_70)) {
                        boolean v3_72 = this.e;
                        if (!v3_72) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_72 = 0;
                        }
                        boolean v3_75 = v3_72.layoutBottom.clVideo.getId();
                        if ((!v2_15) || (v2_15.intValue() != v3_75)) {
                            boolean v3_76 = this.e;
                            if (!v3_76) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_76 = 0;
                            }
                            boolean v3_0 = v3_76.tvNoteHint.getId();
                            if ((!v2_15) || (v2_15.intValue() != v3_0)) {
                                boolean v3_3 = this.e;
                                if (!v3_3) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_3 = 0;
                                }
                                boolean v3_5 = v3_3.clQuick.getId();
                                com.yunke.helper.dialog.AiDefaultDialog v7_1 = 0;
                                android.content.Context v8_0 = 1;
                                if ((!v2_15) || (v2_15.intValue() != v3_5)) {
                                    boolean v3_7 = this.e;
                                    if (!v3_7) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_7 = 0;
                                    }
                                    boolean v3_9 = v3_7.clPrecise.getId();
                                    if ((!v2_15) || (v2_15.intValue() != v3_9)) {
                                        boolean v3_18 = this.e;
                                        if (!v3_18) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_18 = 0;
                                        }
                                        boolean v3_20 = v3_18.tvNot.getId();
                                        if ((!v2_15) || (v2_15.intValue() != v3_20)) {
                                            boolean v3_21 = this.e;
                                            if (!v3_21) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_21 = 0;
                                            }
                                            boolean v3_23 = v3_21.tvLoveNot.getId();
                                            if ((!v2_15) || (v2_15.intValue() != v3_23)) {
                                                boolean v3_35 = this.e;
                                                if (!v3_35) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v3_35 = 0;
                                                }
                                                boolean v3_37 = v3_35.tvLabelContent.getId();
                                                if ((!v2_15) || (v2_15.intValue() != v3_37)) {
                                                    boolean v3_50 = this.e;
                                                    if (!v3_50) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_50 = 0;
                                                    }
                                                    boolean v3_53 = v3_50.layoutBottom.tvBtn.getId();
                                                    if ((!v2_15) || (v2_15.intValue() != v3_53)) {
                                                        boolean v3_67 = this.e;
                                                        if (v3_67) {
                                                            v1_0 = v3_67;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        androidx.fragment.app.FragmentActivity v1_29 = v1_0.layoutBottom.tvResume.getId();
                                                        if ((v2_15) && ((v2_15.intValue() == v1_29) && (com.yunke.helper.f0.a()))) {
                                                            if (com.yunke.common.utils.b0.n()) {
                                                                boolean v2_40 = this.requireActivity();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_40, "requireActivity()");
                                                                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_40)) {
                                                                    androidx.fragment.app.FragmentActivity v1_35 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                    android.content.Context v8_1 = this.requireContext();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_1, "requireContext()");
                                                                    v1_35.r(new com.yunke.helper.dialog.AiDefaultDialog(v8_1, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$onClick$3(this))).P();
                                                                }
                                                            } else {
                                                                new com.yunke.helper.r0(this.requireActivity()).show();
                                                                return;
                                                            }
                                                        }
                                                    } else {
                                                        if (com.yunke.helper.f0.a()) {
                                                            if (com.yunke.common.utils.b0.n()) {
                                                                boolean v3_54 = this.requireActivity();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_54, "requireActivity()");
                                                                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v3_54)) {
                                                                    boolean v2_22 = this.e;
                                                                    if (!v2_22) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v2_22 = 0;
                                                                    }
                                                                    boolean v2_25 = v2_22.etCommentMessage.getText().toString();
                                                                    boolean v3_57 = (v2_25.length() - 1);
                                                                    String v5_17 = 0;
                                                                    android.content.Context v6_1 = 0;
                                                                    while (v5_17 <= v3_57) {
                                                                        androidx.fragment.app.FragmentActivity v10_3;
                                                                        if (v6_1 != null) {
                                                                            v10_3 = v3_57;
                                                                        } else {
                                                                            v10_3 = v5_17;
                                                                        }
                                                                        androidx.fragment.app.FragmentActivity v10_6;
                                                                        if (kotlin.jvm.internal.Intrinsics.compare(v2_25.charAt(v10_3), 32) > 0) {
                                                                            v10_6 = 0;
                                                                        } else {
                                                                            v10_6 = 1;
                                                                        }
                                                                        if (v6_1 != null) {
                                                                            if (v10_6 == null) {
                                                                                break;
                                                                            }
                                                                            v3_57--;
                                                                        } else {
                                                                            if (v10_6 != null) {
                                                                                v5_17++;
                                                                            } else {
                                                                                v6_1 = 1;
                                                                            }
                                                                            return;
                                                                        }
                                                                    }
                                                                    String v11_2 = v2_25.subSequence(v5_17, (v3_57 + 1)).toString();
                                                                    boolean v2_27 = this.e;
                                                                    if (!v2_27) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v2_27 = 0;
                                                                    }
                                                                    com.yunke.helper.dialog.AiDefaultDialog v14_1;
                                                                    if (!v2_27.rbPrecise.isChecked()) {
                                                                        v14_1 = "1";
                                                                    } else {
                                                                        v14_1 = "0";
                                                                    }
                                                                    boolean v2_32 = this.x().e(this.g);
                                                                    if (!v2_32) {
                                                                        if (kotlin.jvm.internal.Intrinsics.areEqual(v14_1, "0")) {
                                                                            if (v11_2.length() == 0) {
                                                                                com.yunke.common.util.a.b(this.requireContext(), "请填写自定义检测信息");
                                                                                return;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        android.content.Context v6_2 = v2_32.getTabText();
                                                                        if ((v6_2 == null) || (kotlin.text.StringsKt.contains$default(v6_2, "消息", 0, 2, 0) != 1)) {
                                                                        }
                                                                    }
                                                                    android.content.Context v6_6 = this.e;
                                                                    if (v6_6 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v6_6 = 0;
                                                                    }
                                                                    android.content.Context v6_12;
                                                                    android.content.Context v6_11 = kotlin.text.StringsKt.toIntOrNull(v6_6.layoutStartIndex.editStartIndexCount.getText().toString());
                                                                    if (v6_11 == null) {
                                                                        v6_12 = 0;
                                                                    } else {
                                                                        v6_12 = v6_11.intValue();
                                                                    }
                                                                    String v13_1;
                                                                    if (v6_12 <= null) {
                                                                        v13_1 = 0;
                                                                    } else {
                                                                        v13_1 = (v6_12 - 1);
                                                                    }
                                                                    android.content.Context v6_14 = this.e;
                                                                    if (v6_14 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v6_14 = 0;
                                                                    }
                                                                    int v15_0 = v6_14.layoutFirst.swFirst.m();
                                                                    android.content.Context v6_17 = this.e;
                                                                    if (v6_17 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v6_17 = 0;
                                                                    }
                                                                    android.content.Context v6_18;
                                                                    String v17 = v6_17.tvLabelContent.getText().toString();
                                                                    if (!v2_32) {
                                                                        v6_18 = 0;
                                                                    } else {
                                                                        boolean v2_33 = v2_32.getTabText();
                                                                        if ((!v2_33) || (kotlin.text.StringsKt.contains$default(v2_33, "消息", 0, 2, 0) != 1)) {
                                                                        } else {
                                                                            v6_18 = 1;
                                                                        }
                                                                    }
                                                                    androidx.fragment.app.FragmentActivity v1_18 = v11_2;
                                                                    this.C(v1_18, String.valueOf(v13_1), v15_0, v17, v14_1, v6_18);
                                                                    if (v6_18 == null) {
                                                                        String v16;
                                                                        androidx.fragment.app.FragmentActivity v12_1 = this.requireActivity();
                                                                        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v14_1)) {
                                                                            v16 = "";
                                                                        } else {
                                                                            v16 = v1_18;
                                                                        }
                                                                        if (com.yunke.helper.task.m4.l3(v12_1, v13_1, v14_1, v15_0, v16, v17, 0)) {
                                                                            this.requireActivity().finish();
                                                                            return;
                                                                        }
                                                                    } else {
                                                                        if (com.yunke.helper.task.m4.a4(this.requireActivity(), v1_18, v15_0, v17, v13_1, 0)) {
                                                                            this.requireActivity().finish();
                                                                            return;
                                                                        }
                                                                    }
                                                                }
                                                            } else {
                                                                new com.yunke.helper.r0(this.requireActivity()).show();
                                                                return;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    boolean v2_17 = new android.content.Intent();
                                                    v2_17.putExtra("type", "0");
                                                    boolean v3_40 = this.e;
                                                    if (!v3_40) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_40 = 0;
                                                    }
                                                    boolean v3_42 = v3_40.tvLabelContent.getText();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_42, "binding.tvLabelContent.text");
                                                    if (v3_42.length() > 0) {
                                                        String v5_15 = this.e;
                                                        if (v5_15 != null) {
                                                            v1_0 = v5_15;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        v2_17.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v1_0.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                                    }
                                                    v2_17.putExtra("key", "key_wechat_friend_label");
                                                    v2_17.putExtra("function", 1);
                                                    v2_17.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                                    androidx.fragment.app.FragmentActivity v1_15 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                    if (v1_15 != null) {
                                                        v1_15.c(v2_17, 0, new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                        }
                                        boolean v2_9 = p20.getId();
                                        boolean v3_24 = this.e;
                                        if (!v3_24) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_24 = 0;
                                        }
                                        if (v2_9 == v3_24.tvNot.getId()) {
                                            v7_1 = 1;
                                        }
                                        boolean v2_11;
                                        boolean v2_10 = this.e;
                                        if (v7_1 == null) {
                                            if (!v2_10) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_10 = 0;
                                            }
                                            v2_11 = v2_10.tvNot;
                                        } else {
                                            if (!v2_10) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_10 = 0;
                                            }
                                            v2_11 = v2_10.tvLoveNot;
                                        }
                                        boolean v3_30;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_11, "if (isNot) binding.tvLoveNot else binding.tvNot");
                                        boolean v3_29 = this.e;
                                        if (v7_1 == null) {
                                            if (!v3_29) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_29 = 0;
                                            }
                                            v3_30 = v3_29.tvLoveNot;
                                        } else {
                                            if (!v3_29) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_29 = 0;
                                            }
                                            v3_30 = v3_29.tvNot;
                                        }
                                        String v5_13;
                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_30, "if (isNot) binding.tvNot else binding.tvLoveNot");
                                        if (v7_1 == null) {
                                            v5_13 = "{特殊备注}";
                                        } else {
                                            v5_13 = "{备注}";
                                        }
                                        if (!v2_11.isSelected()) {
                                            v3_30.setSelected(1);
                                            boolean v3_32 = this.e;
                                            if (v3_32) {
                                                v1_0 = v3_32;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            androidx.fragment.app.FragmentActivity v1_5 = v1_0.etCommentMessage;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "binding.etCommentMessage");
                                            com.yunke.helper.ui.function.FunctionUiHelper.a.q(v1_5, v5_13);
                                            return;
                                        } else {
                                            com.yunke.common.util.a.b(this.requireContext(), "备注类型只允许单个插入，可多次插入同一个类型");
                                            return;
                                        }
                                    }
                                }
                                boolean v2_1 = this.e;
                                if (!v2_1) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_1 = 0;
                                }
                                boolean v2_2 = v2_1.rbQuick;
                                boolean v3_11 = p20.getId();
                                String v5_1 = this.e;
                                if (v5_1 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v5_1 = 0;
                                }
                                boolean v3_12;
                                if (v3_11 != v5_1.clQuick.getId()) {
                                    v3_12 = 0;
                                } else {
                                    v3_12 = 1;
                                }
                                v2_2.setChecked(v3_12);
                                boolean v2_3 = this.e;
                                if (!v2_3) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_3 = 0;
                                }
                                boolean v2_4 = v2_3.rbPrecise;
                                boolean v3_14 = p20.getId();
                                String v5_4 = this.e;
                                if (v5_4 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v5_4 = 0;
                                }
                                if (v3_14 != v5_4.clPrecise.getId()) {
                                    v8_0 = 0;
                                }
                                v2_4.setChecked(v8_0);
                                boolean v2_5 = this.e;
                                if (!v2_5) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_5 = 0;
                                }
                                boolean v2_6 = v2_5.tvModelHint;
                                boolean v3_15 = p20.getId();
                                String v5_7 = this.e;
                                if (v5_7 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v5_7 = 0;
                                }
                                boolean v3_16;
                                if (v3_15 != v5_7.clQuick.getId()) {
                                    v3_16 = "首先查朋友圈是否被屏蔽，若被屏蔽则向该好友发一条消息，进一步验证是否已被拉黑删除";
                                } else {
                                    v3_16 = "仅朋友圈是否被屏蔽，被屏蔽不一定代表被拉黑删除";
                                }
                                v2_6.setText(v3_16);
                                boolean v2_7 = this.e;
                                if (!v2_7) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_7 = 0;
                                }
                                boolean v2_8 = v2_7.clEditComment;
                                boolean v3_17 = p20.getId();
                                String v5_11 = this.e;
                                if (v5_11 != null) {
                                    v1_0 = v5_11;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                if (v3_17 == v1_0.clQuick.getId()) {
                                    v7_1 = 8;
                                }
                                v2_8.setVisibility(v7_1);
                                return;
                            } else {
                                boolean v3_1 = this.requireContext();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "requireContext()");
                                String v5_0 = this.e;
                                if (v5_0 != null) {
                                    v1_0 = v5_0;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                androidx.fragment.app.FragmentActivity v1_1 = v1_0.tvNoteHint;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "binding.tvNoteHint");
                                com.yunke.helper.ui.function.FunctionUiHelper.a.v(v3_1, v1_1);
                                return;
                            }
                        } else {
                            this.D();
                            return;
                        }
                    } else {
                        boolean v3_71 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_71, "requireActivity()");
                        String v5_22 = this.e;
                        if (v5_22 != null) {
                            v1_0 = v5_22;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        androidx.fragment.app.FragmentActivity v1_40 = v1_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_40, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_71, v1_40);
                        return;
                    }
                } else {
                    this.A("right");
                    return;
                }
            } else {
                this.A("center");
                return;
            }
        } else {
            this.A("left");
            return;
        }
    }

    public final String v(com.yunke.repository.model.TabItem p3)
    {
        String v3_2 = this.x().b(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("今日可用无限制 | 累计检测 ");
        v0_2.append(v3_2);
        v0_2.append(" 人");
        return v0_2.toString();
    }

    public final void z()
    {
        this.x().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$initLiveData$1(this)));
        this.x().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$initLiveData$2(this)));
        this.x().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionClearNonFriendFragment$initLiveData$3(this)));
        return;
    }
}
