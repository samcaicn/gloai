package com.yunke.helper.ui.function.fragment;
public final class FunctionForwardNineFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int l = 8;
    private com.yunke.helper.ui.databinding.FragmentForwardNineBinding e;
    private final kotlin.Lazy f;
    private final java.util.Map g;
    private String h;
    private final kotlin.Lazy i;
    private final kotlin.Lazy j;
    private final kotlin.Lazy k;

    static FunctionForwardNineFragment()
    {
        return;
    }

    public FunctionForwardNineFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.LinkedHashMap();
        this.h = "";
        this.i = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$tabUIItems$2(this));
        this.j = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$labelLeftList$2(this));
        this.k = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$labelViewMap$2(this));
        return;
    }

    private final java.util.Map A()
    {
        return ((java.util.Map) this.k.getValue());
    }

    private final java.util.ArrayList B(String p10)
    {
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.HashSet v1_1 = new java.util.HashSet();
        java.util.Iterator v2_1 = new String[0];
        String[] v10_3 = ((String[]) kotlin.text.StringsKt.split$default(p10, new String[] {","}), 0, 0, 6, 0).toArray(v2_1));
        java.util.Iterator v2_3 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        new java.util.ArrayList();
        if (!android.text.TextUtils.isEmpty(v2_3)) {
            java.util.Iterator v2_4 = new com.google.gson.Gson().fromJson(v2_3, new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$getPeople$1().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "Gson().fromJson(labelStr…abelEntity?>?>() {}.type)");
            java.util.Iterator v2_7 = ((java.util.ArrayList) v2_4).iterator();
            while (v2_7.hasNext()) {
                java.util.Set v3_9 = ((com.yunke.helper.task.data.LabelEntity) v2_7.next());
                if (kotlin.collections.ArraysKt.contains(v10_3, v3_9.getLabelName())) {
                    java.util.Set v3_10 = v3_9.getLabelFriends();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_10, "labelEntity.labelFriends");
                    v1_1.addAll(v3_10);
                }
            }
            v0_1.addAll(v1_1);
        }
        return v0_1;
    }

    private final java.util.List C()
    {
        return ((java.util.List) this.i.getValue());
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels D()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void E(com.yunke.repository.model.HomeFunctionItem p25)
    {
        String v0_3 = p25.getTabItem().size();
        int v2_1 = 0;
        while (v2_1 < v0_3) {
            String v3_4;
            if (!kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) p25.getTabItem().get(v2_1)).getTabText(), "好友", 0, 2, 0)) {
                v3_4 = "key_chatting_send_group";
            } else {
                v3_4 = "key_group_to_nine_friend_cache";
            }
            String v4_1 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            String v3_5 = v4_1.g(v3_4);
            if (v3_5 != null) {
                com.yunke.helper.ui.function.viewModel.TabViewModels v5_1 = this.D();
                String v6_2 = v4_1.h(String.valueOf(v2_1));
                String v7_0 = v3_5.getLabelType();
                String v9 = "0";
                if (v7_0 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_0, "operationCacheEntity.labelType ?: \"0\"");
                } else {
                    v7_0 = "0";
                }
                String v16 = v4_1.h(v7_0);
                String v7_1 = v3_5.getLabelType();
                if (v7_1 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "operationCacheEntity.labelType ?: \"0\"");
                    v9 = v7_1;
                } else {
                }
                String v4_7;
                java.util.HashMap v17 = kotlin.collections.MapsKt.hashMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v4_1.h(v9), v3_5.getSplit())}));
                if (!android.text.TextUtils.isEmpty(v3_5.getMessage())) {
                    v4_7 = v3_5.getMessage();
                } else {
                    v4_7 = "1";
                }
                String v7_5;
                String v7_3 = v3_5.getAddStartIndex();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "operationCacheEntity.addStartIndex");
                String v7_4 = kotlin.text.StringsKt.toIntOrNull(v7_3);
                if (v7_4 == null) {
                    v7_5 = 0;
                } else {
                    v7_5 = v7_4.intValue();
                }
                String v14 = String.valueOf((v7_5 + 1));
                String v7_7 = v3_5.getIntervalTime();
                if (v7_7 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "operationCacheEntity.intervalTime ?: \"5\"");
                } else {
                    v7_7 = "5";
                }
                String v15 = v7_7;
                java.util.List v21 = v3_5.getmSendList();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "if (TextUtils.isEmpty(op…rationCacheEntity.message");
                v5_1.l(v6_2, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, 0, 0, v14, v15, v16, v17, 0, v4_7, 0, v21, 647, 0));
            }
            v2_1++;
        }
        return;
    }

    private final void H(String p23)
    {
        com.yunke.helper.ui.function.viewModel.TabViewModels v3_6 = this.D().h().getValue();
        String v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_6);
        v4_0.append("----tab--");
        v4_0.append(p23);
        com.yunke.util.LogUtils.a.c(v4_0.toString());
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_3 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.D().j(this.h));
        com.yunke.helper.ui.function.viewModel.TabViewModels v3_3 = this.D();
        String v4_1 = this.h;
        android.text.Editable v5_1 = this.e;
        java.util.List v7 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        String v17 = v5_1.editSendCount.getText().toString();
        com.yunke.helper.ui.function.GroupGeneralTabSetting v8_0 = this.e;
        if (v8_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_0 = 0;
        }
        com.yunke.helper.ui.function.GroupGeneralTabSetting v8_2 = v8_0.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "binding.layoutLabel.clLabelCenter");
        int v9_1 = this.e;
        if (v9_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        int v9_3 = v9_1.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "binding.layoutLabel.clLabelRight");
        String v14 = com.yunke.helper.ui.function.FunctionUiHelper.a.j(v8_2, v9_3);
        java.util.Map v15 = kotlin.collections.MapsKt.toMutableMap(this.g);
        android.text.Editable v5_6 = this.e;
        if (v5_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_6 = 0;
        }
        String v12 = v5_6.layoutStartIndex.editStartIndexCount.getText().toString();
        android.text.Editable v5_10 = this.e;
        if (v5_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_10 = 0;
        }
        String v13 = v5_10.layoutTime.editTime.getText().toString();
        if (v2_3 != null) {
            v7 = v2_3.v();
        }
        v3_3.l(v4_1, new com.yunke.helper.ui.function.GroupGeneralTabSetting(0, 0, 0, v12, v13, v14, v15, 0, v17, 0, v7, 647, 0));
        this.g.clear();
        this.D().m(p23);
        return;
    }

    private final void I(String p2, String p3, String p4, String p5, String p6, boolean p7)
    {
        String v2_1;
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(p2);
        v0_1.setAddStartIndex(p3);
        v0_1.setIntervalTime(p4);
        v0_1.setSplit(p6);
        v0_1.setLabelType(p5);
        if (!p7) {
            v2_1 = "key_chatting_send_group";
        } else {
            v2_1 = "key_group_to_nine_friend_cache";
        }
        com.yunke.common.utils.b0.s(v2_1, new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private final void K(String p20)
    {
        android.widget.TextView v2_2;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.C(), p20);
        android.widget.TextView v2_1 = ((com.yunke.repository.model.TabItem) this.D().i().getValue());
        com.yunke.helper.ui.databinding.FragmentForwardNineBinding v3 = 0;
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getTabText();
        }
        String v8_8;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v2_2);
        android.widget.TextView v2_17 = kotlin.text.StringsKt.contains$default(v2_2, "群", 0, 2, 0);
        android.widget.TextView v7_18 = "群组";
        if (v2_17 == null) {
            v8_8 = "好友";
        } else {
            v8_8 = "群组";
        }
        String v9_6 = this.e;
        if (v9_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_6 = 0;
        }
        String v9_8 = v9_6.layoutStartIndex.tvStartIndexRight;
        com.yunke.helper.ui.function.FunctionUiHelper v11_1 = new StringBuilder();
        v11_1.append("个");
        v11_1.append(v8_8);
        v11_1.append("开始发送");
        v9_8.setText(v11_1.toString());
        String v8_11 = this.e;
        if (v8_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_11 = 0;
        }
        String v8_13 = v8_11.layoutLabel.tvLabelContent;
        if (v2_17 == null) {
            v7_18 = "好友标签";
        }
        String v9_10;
        android.widget.TextView v2_30 = new StringBuilder();
        v2_30.append("点击设置");
        v2_30.append(v7_18);
        v8_13.setHint(v2_30.toString());
        android.widget.TextView v2_35 = ((com.yunke.helper.ui.function.GroupGeneralTabSetting) this.D().j(p20));
        if (v2_35 == null) {
            v9_10 = 0;
        } else {
            v9_10 = v2_35.s();
        }
        android.widget.TextView v7_22;
        String v8_15 = com.yunke.util.GsonUtils.a.d(v9_10);
        String v9_12 = new StringBuilder();
        v9_12.append("---it?.labelMap---");
        v9_12.append(v8_15);
        com.yunke.util.LogUtils.a.c(v9_12.toString());
        if (v2_35 == null) {
            v7_22 = "left";
        } else {
            v7_22 = v2_35.u();
            if (v7_22 == null) {
            }
        }
        String v9_13;
        String v8_17 = this.g;
        if (v2_35 == null) {
            v9_13 = kotlin.collections.MapsKt.emptyMap();
        } else {
            v9_13 = v2_35.s();
            if (v9_13 == null) {
            }
        }
        v8_17.putAll(v9_13);
        com.yunke.helper.ui.function.FunctionUiHelper v11_3 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        String v8_18 = this.A();
        String v9_0 = this.e;
        if (v9_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_0 = 0;
        }
        v11_3.n(v8_18, v7_22, v9_0.layoutLabel.tvLabelContent, this.g);
        android.widget.TextView v7_0 = this.e;
        if (v7_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_0 = 0;
        }
        String v9_3;
        android.widget.TextView v7_1 = v7_0.editSendCount;
        String v8_0 = "1";
        if (v2_35 == null) {
            v9_3 = "1";
        } else {
            v9_3 = v2_35.o();
            if (v9_3 == null) {
            }
        }
        v7_1.setText(v9_3);
        android.widget.TextView v7_2 = this.e;
        if (v7_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        android.widget.TextView v7_4 = v7_2.layoutStartIndex.editStartIndexCount;
        if (v2_35 != null) {
            String v9_4 = v2_35.w();
            if (v9_4 != null) {
                v8_0 = v9_4;
            }
        }
        v7_4.setText(v8_0);
        android.widget.TextView v7_5 = this.e;
        if (v7_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_5 = 0;
        }
        String v8_1;
        android.widget.TextView v7_7 = v7_5.layoutTime.editTime;
        if (v2_35 == null) {
            v8_1 = "5";
        } else {
            v8_1 = v2_35.x();
            if (v8_1 == null) {
            }
        }
        v7_7.setText(v8_1);
        android.widget.TextView v7_8 = this.e;
        if (v7_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        String v8_2;
        android.widget.TextView v7_10 = v7_8.layoutBottom.tvResume;
        if (v2_35 == null) {
            v8_2 = 0;
        } else {
            v8_2 = v2_35.v();
        }
        if ((v8_2 != null) && (!v8_2.isEmpty())) {
            String v8_4 = 0;
        } else {
            v8_4 = 8;
        }
        v7_10.setVisibility(v8_4);
        android.widget.TextView v7_11 = this.e;
        if (v7_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_11 = 0;
        }
        android.widget.TextView v2_3;
        android.widget.TextView v7_13 = v7_11.layoutBottom.tvBtn;
        if (v2_35 == null) {
            v2_3 = 0;
        } else {
            v2_3 = v2_35.v();
        }
        if ((v2_3 != null) && (!v2_3.isEmpty())) {
            android.widget.TextView v2_5 = 2131233005;
        } else {
            v2_5 = 2131232962;
        }
        android.widget.TextView v2_8;
        v7_13.setBackgroundResource(v2_5);
        String v1_1 = this.D().e(p20);
        android.widget.TextView v2_7 = this.getActivity();
        if (!(v2_7 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v2_8 = 0;
        } else {
            v2_8 = ((com.yunke.helper.ui.function.FunctionActivity) v2_7);
        }
        if (v2_8 != null) {
            String v8_5;
            android.widget.TextView v7_15 = "";
            if (v1_1 == null) {
                v8_5 = "";
            } else {
                v8_5 = v1_1.getTopText();
                if (v8_5 == null) {
                }
            }
            if (v1_1 != null) {
                String v9_5 = v1_1.getTopTextHint();
                if (v9_5 != null) {
                    v7_15 = v9_5;
                }
            }
            v2_8.M(v8_5, v7_15);
        }
        android.widget.TextView v2_9 = this.e;
        if (v2_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_9 = 0;
        }
        android.widget.TextView v12_1 = v2_9.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "binding.layoutLabel.tvLeftTop");
        android.widget.TextView v2_12 = this.e;
        if (v2_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_12 = 0;
        }
        android.widget.TextView v13 = v2_12.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13, "binding.layoutLabel.tvLeftBottom");
        android.widget.TextView v2_15 = this.e;
        if (v2_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_15 = 0;
        }
        android.widget.TextView v14 = v2_15.layoutLabel.tvCenterTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14, "binding.layoutLabel.tvCenterTop");
        android.widget.TextView v2_19 = this.e;
        if (v2_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_19 = 0;
        }
        android.widget.TextView v15 = v2_19.layoutLabel.tvCenterBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15, "binding.layoutLabel.tvCenterBottom");
        android.widget.TextView v2_22 = this.e;
        if (v2_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_22 = 0;
        }
        android.widget.TextView v2_24 = v2_22.layoutLabel.tvRightTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_24, "binding.layoutLabel.tvRightTop");
        android.widget.TextView v7_17 = this.e;
        if (v7_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_17 = 0;
        }
        int v18;
        android.widget.TextView v16;
        android.widget.TextView v7_20 = v7_17.layoutLabel.tvRightBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_20, "binding.layoutLabel.tvRightBottom");
        if (v1_1 == null) {
            v16 = v2_24;
            v18 = 0;
        } else {
            String v8_7 = v1_1.getTabText();
            if ((v8_7 == null) || (kotlin.text.StringsKt.contains$default(v8_7, "好友", 0, 2, 0) != 1)) {
            } else {
                v16 = v2_24;
                v18 = 1;
            }
        }
        v11_3.w(v12_1, v13, v14, v15, v16, v7_20, v18);
        android.widget.TextView v2_25 = this.e;
        if (v2_25 != null) {
            v3 = v2_25;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.layoutTab.tvTabCount.setText(this.y(v1_1));
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentForwardNineBinding p(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String q(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List r(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0)
    {
        return p0.z();
    }

    public static final synthetic java.util.Map s(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0)
    {
        return p0.g;
    }

    public static final synthetic java.util.ArrayList t(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0, String p1)
    {
        return p0.B(p1);
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels u(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0)
    {
        return p0.D();
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.E(p1);
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public static final synthetic void x(com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment p0, String p1)
    {
        p0.K(p1);
        return;
    }

    private final java.util.List z()
    {
        return ((java.util.List) this.j.getValue());
    }

    public final void F()
    {
        com.yunke.helper.ui.function.FunctionUiHelper v0_0 = this.e;
        android.widget.ImageView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.layoutLabel.tvLabelContent.setVisibility(8);
        java.util.List v3_0 = this.z();
        com.yunke.helper.ui.databinding.FragmentForwardNineBinding v4 = this.e;
        if (v4 != null) {
            v1_0 = v4;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.ImageView v1_2 = v1_0.layoutLabel.ivLabelLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutLabel.ivLabelLeft");
        com.yunke.helper.ui.function.FunctionUiHelper.a.m(v3_0, v1_2, 1);
        return;
    }

    public final void G()
    {
        this.D().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$initLiveData$1(this)));
        this.D().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$initLiveData$2(this)));
        this.D().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$initLiveData$3(this)));
        return;
    }

    public final void J()
    {
        String v3_0;
        String v0_4 = this.D().e(this.h);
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
        com.yunke.util.LogUtils.a.c("----onActivityVideoButtonClick---startVideoActivity");
        this.J();
        return;
    }

    public void n()
    {
        this.D().k(this.getArguments());
        this.G();
        this.F();
        android.widget.TextView v0_10 = this.e;
        String v1_0 = 0;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.layoutTab.clCenter.setOnClickListener(this);
        android.widget.TextView v0_15 = this.e;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.layoutTab.clLeft.setOnClickListener(this);
        android.widget.TextView v0_18 = this.e;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_18 = 0;
        }
        v0_18.layoutTab.clRight.setOnClickListener(this);
        android.widget.TextView v0_21 = this.e;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        android.widget.TextView v0_24 = this.e;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.layoutTime.tvTimeSetting.setOnClickListener(this);
        android.widget.TextView v0_27 = this.e;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.tvSendCountSetting.setOnClickListener(this);
        android.widget.TextView v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutBottom.clVideo.setOnClickListener(this);
        android.widget.TextView v0_32 = this.e;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.tvHelp.setOnClickListener(this);
        android.widget.TextView v0_34 = this.e;
        if (v0_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_34 = 0;
        }
        v0_34.layoutBottom.tvBtn.setOnClickListener(this);
        android.widget.TextView v0_37 = this.e;
        if (v0_37 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_37 = 0;
        }
        v0_37.layoutLabel.clLabelLeft.setOnClickListener(this);
        android.widget.TextView v0_40 = this.e;
        if (v0_40 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_40 = 0;
        }
        v0_40.layoutLabel.clLabelCenter.setOnClickListener(this);
        android.widget.TextView v0_43 = this.e;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        v0_43.layoutLabel.clLabelRight.setOnClickListener(this);
        android.widget.TextView v0_46 = this.e;
        if (v0_46 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_46 = 0;
        }
        v0_46.layoutLabel.tvLabelContent.setOnClickListener(this);
        android.widget.TextView v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvHelp.setOnClickListener(this);
        android.widget.TextView v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.layoutBottom.tvBtn.setText("启动微信开始发送");
        android.widget.TextView v0_6 = this.e;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        v0_6.layoutBottom.tvResume.setOnClickListener(this);
        android.widget.TextView v0_9 = this.e;
        if (v0_9 != null) {
            v1_0 = v0_9;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.layoutStartIndex.tvStartIndexRight.setText("个好友开始发送");
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentForwardNineBinding.inflate(android.view.LayoutInflater.from(this.requireContext()));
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

    public void onClick(android.view.View p23)
    {
        androidx.fragment.app.FragmentActivity v1_5;
        java.util.ArrayList v7_0 = 0;
        if (p23 == null) {
            v1_5 = 0;
        } else {
            v1_5 = Integer.valueOf(p23.getId());
        }
        String v2_3 = this.e;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        String v2_14 = v2_3.layoutTab.clLeft.getId();
        String v4_3 = "left";
        if ((v1_5 == null) || (v1_5.intValue() != v2_14)) {
            String v2_37 = this.e;
            if (v2_37 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_37 = 0;
            }
            String v2_55 = v2_37.layoutTab.clCenter.getId();
            if ((v1_5 == null) || (v1_5.intValue() != v2_55)) {
                String v2_66 = this.e;
                if (v2_66 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_66 = 0;
                }
                String v2_75 = v2_66.layoutTab.clRight.getId();
                if ((v1_5 == null) || (v1_5.intValue() != v2_75)) {
                    String v2_84 = this.e;
                    if (v2_84 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_84 = 0;
                    }
                    String v2_100 = v2_84.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((v1_5 == null) || (v1_5.intValue() != v2_100)) {
                        String v2_102 = this.e;
                        if (v2_102 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_102 = 0;
                        }
                        String v2_105 = v2_102.layoutTime.tvTimeSetting.getId();
                        if ((v1_5 == null) || (v1_5.intValue() != v2_105)) {
                            String v2_0 = this.e;
                            if (v2_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_0 = 0;
                            }
                            String v2_2 = v2_0.tvSendCountSetting.getId();
                            if ((v1_5 == null) || (v1_5.intValue() != v2_2)) {
                                String v2_6 = this.e;
                                if (v2_6 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_6 = 0;
                                }
                                String v2_9 = v2_6.layoutBottom.clVideo.getId();
                                if ((v1_5 == null) || (v1_5.intValue() != v2_9)) {
                                    String v2_11 = this.e;
                                    if (v2_11 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_11 = 0;
                                    }
                                    String v2_13 = v2_11.tvHelp.getId();
                                    if ((v1_5 == null) || (v1_5.intValue() != v2_13)) {
                                        String v2_16 = this.e;
                                        if (v2_16 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_16 = 0;
                                        }
                                        String v2_19 = v2_16.layoutLabel.tvLabelContent.getId();
                                        String v12 = "0";
                                        if ((v1_5 == null) || (v1_5.intValue() != v2_19)) {
                                            String v2_39 = this.e;
                                            if (v2_39 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_39 = 0;
                                            }
                                            String v2_42 = v2_39.layoutLabel.clLabelLeft.getId();
                                            if ((v1_5 == null) || (v1_5.intValue() != v2_42)) {
                                                String v2_43 = this.e;
                                                if (v2_43 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v2_43 = 0;
                                                }
                                                String v2_46 = v2_43.layoutLabel.clLabelCenter.getId();
                                                if ((v1_5 == null) || (v1_5.intValue() != v2_46)) {
                                                    String v2_47 = this.e;
                                                    if (v2_47 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v2_47 = 0;
                                                    }
                                                    String v2_51 = v2_47.layoutLabel.clLabelRight.getId();
                                                    if ((v1_5 == null) || (v1_5.intValue() != v2_51)) {
                                                        String v2_61 = this.e;
                                                        if (v2_61 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v2_61 = 0;
                                                        }
                                                        String v2_64 = v2_61.layoutBottom.tvBtn.getId();
                                                        if ((v1_5 == null) || (v1_5.intValue() != v2_64)) {
                                                            String v2_87 = this.e;
                                                            if (v2_87 != null) {
                                                                v7_0 = v2_87;
                                                            } else {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            }
                                                            String v2_90 = v7_0.layoutBottom.tvResume.getId();
                                                            if ((v1_5 != null) && ((v1_5.intValue() == v2_90) && (com.yunke.helper.f0.a()))) {
                                                                if (com.yunke.common.utils.b0.n()) {
                                                                    String v2_91 = this.requireActivity();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_91, "requireActivity()");
                                                                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_91)) {
                                                                        androidx.fragment.app.FragmentActivity v1_60 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                        String v4_22 = this.requireContext();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_22, "requireContext()");
                                                                        v1_60.r(new com.yunke.helper.dialog.AiDefaultDialog(v4_22, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$onClick$3(this))).P();
                                                                        return;
                                                                    }
                                                                } else {
                                                                    new com.yunke.helper.r0(this.requireActivity()).show();
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            if (com.yunke.helper.f0.a()) {
                                                                if (com.yunke.common.utils.b0.n()) {
                                                                    String v2_65 = this.requireActivity();
                                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_65, "requireActivity()");
                                                                    if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_65)) {
                                                                        androidx.fragment.app.FragmentActivity v1_11 = this.e;
                                                                        if (v1_11 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v1_11 = 0;
                                                                        }
                                                                        int v15;
                                                                        androidx.fragment.app.FragmentActivity v1_15 = kotlin.text.StringsKt.toIntOrNull(v1_11.editSendCount.getText().toString());
                                                                        if (v1_15 == null) {
                                                                            v15 = 0;
                                                                        } else {
                                                                            v15 = v1_15.intValue();
                                                                        }
                                                                        if (v15 != 0) {
                                                                            androidx.fragment.app.FragmentActivity v1_17 = this.e;
                                                                            if (v1_17 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v1_17 = 0;
                                                                            }
                                                                            androidx.fragment.app.FragmentActivity v1_23;
                                                                            androidx.fragment.app.FragmentActivity v1_22 = kotlin.text.StringsKt.toIntOrNull(v1_17.layoutStartIndex.editStartIndexCount.getText().toString());
                                                                            if (v1_22 == null) {
                                                                                v1_23 = 0;
                                                                            } else {
                                                                                v1_23 = v1_22.intValue();
                                                                            }
                                                                            int v19;
                                                                            if (v1_23 <= null) {
                                                                                v19 = 0;
                                                                            } else {
                                                                                v19 = (v1_23 - 1);
                                                                            }
                                                                            androidx.fragment.app.FragmentActivity v1_25 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                                            String v2_67 = this.e;
                                                                            if (v2_67 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_67 = 0;
                                                                            }
                                                                            String v2_69 = v2_67.layoutLabel.clLabelCenter;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_69, "binding.layoutLabel.clLabelCenter");
                                                                            boolean v5_8 = this.e;
                                                                            if (!v5_8) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v5_8 = 0;
                                                                            }
                                                                            boolean v5_10 = v5_8.layoutLabel.clLabelRight;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_10, "binding.layoutLabel.clLabelRight");
                                                                            String v8_5 = v1_25.j(v2_69, v5_10);
                                                                            String v2_70 = this.e;
                                                                            if (v2_70 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v2_70 = 0;
                                                                            }
                                                                            String v2_73 = v2_70.layoutLabel.clLabelCenter;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_73, "binding.layoutLabel.clLabelCenter");
                                                                            String v4_18 = this.e;
                                                                            if (v4_18 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v4_18 = 0;
                                                                            }
                                                                            String v4_20 = v4_18.layoutLabel.clLabelRight;
                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_20, "binding.layoutLabel.clLabelRight");
                                                                            String v4_21 = v1_25.i(v2_73, v4_20);
                                                                            boolean v14_4 = v1_25.l(v4_21);
                                                                            androidx.fragment.app.FragmentActivity v16_0 = v1_25.k(v4_21);
                                                                            androidx.fragment.app.FragmentActivity v1_26 = this.e;
                                                                            if (v1_26 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v1_26 = 0;
                                                                            }
                                                                            java.util.ArrayList v18_0;
                                                                            androidx.fragment.app.FragmentActivity v1_31 = kotlin.text.StringsKt.toIntOrNull(v1_26.layoutTime.editTime.getText().toString());
                                                                            if (v1_31 == null) {
                                                                                v18_0 = 0;
                                                                            } else {
                                                                                v18_0 = v1_31.intValue();
                                                                            }
                                                                            int v6_5;
                                                                            androidx.fragment.app.FragmentActivity v1_34 = this.D().e(this.h);
                                                                            if (v1_34 == null) {
                                                                                v6_5 = 0;
                                                                            } else {
                                                                                androidx.fragment.app.FragmentActivity v1_35 = v1_34.getTabText();
                                                                                if ((v1_35 == null) || (kotlin.text.StringsKt.contains$default(v1_35, "好友", 0, 2, 0) != 1)) {
                                                                                } else {
                                                                                    v6_5 = 1;
                                                                                }
                                                                            }
                                                                            boolean v17;
                                                                            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v4_21)) {
                                                                                androidx.fragment.app.FragmentActivity v1_40 = ((String) this.g.get(v8_5));
                                                                                if (v1_40 != null) {
                                                                                    v17 = v1_40;
                                                                                } else {
                                                                                    v17 = "";
                                                                                }
                                                                            }
                                                                            if ((kotlin.jvm.internal.Intrinsics.areEqual("0", v4_21)) || (!android.text.TextUtils.isEmpty(v17))) {
                                                                                void v0_1 = this.I(String.valueOf(v15), String.valueOf(v19), String.valueOf(v18_0), v4_21, v17, v6_5);
                                                                                if (v6_5 == 0) {
                                                                                    if (!com.yunke.helper.task.m4.P2(v0_1.requireActivity(), v15, v16_0, v17, v18_0, v19, 0)) {
                                                                                        return;
                                                                                    } else {
                                                                                        v0_1.requireActivity().finish();
                                                                                        return;
                                                                                    }
                                                                                } else {
                                                                                    androidx.fragment.app.FragmentActivity v1_47 = v0_1.requireActivity();
                                                                                    if (v14_4 == 3) {
                                                                                        v7_0 = v0_1.B(String.valueOf(v0_1.g.get(v8_5)));
                                                                                    }
                                                                                    if (!com.yunke.helper.task.m4.N2(v1_47, v15, v14_4, v17, v7_0, v19, v18_0, 0)) {
                                                                                        return;
                                                                                    } else {
                                                                                        v0_1.requireActivity().finish();
                                                                                        return;
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                                                                                return;
                                                                            }
                                                                        } else {
                                                                            com.yunke.common.util.a.b(this.requireContext(), "请输入要发送的条数");
                                                                            return;
                                                                        }
                                                                    }
                                                                } else {
                                                                    new com.yunke.helper.r0(this.requireActivity()).show();
                                                                    return;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                            androidx.fragment.app.FragmentActivity v1_4 = com.yunke.util.LogUtils.a;
                                            v1_4.c("----click--label---");
                                            String v2_53 = p23.getId();
                                            String v8_1 = this.e;
                                            if (v8_1 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v8_1 = 0;
                                            }
                                            if (v2_53 != v8_1.layoutLabel.clLabelLeft.getId()) {
                                                String v4_8 = this.e;
                                                if (v4_8 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v4_8 = 0;
                                                }
                                                if (v2_53 != v4_8.layoutLabel.clLabelCenter.getId()) {
                                                    String v4_12 = this.e;
                                                    if (v4_12 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v4_12 = 0;
                                                    }
                                                    if (v2_53 != v4_12.layoutLabel.clLabelRight.getId()) {
                                                        return;
                                                    } else {
                                                        v4_3 = "right";
                                                    }
                                                } else {
                                                    v4_3 = "center";
                                                }
                                            }
                                            String v2_57 = com.yunke.util.GsonUtils.a.d(this.g);
                                            boolean v5_5 = new StringBuilder();
                                            v5_5.append("---labelMap==");
                                            v5_5.append(v2_57);
                                            v5_5.append("---selectedType--");
                                            v5_5.append(v4_3);
                                            v1_4.c(v5_5.toString());
                                            String v2_60 = this.A();
                                            boolean v5_6 = this.e;
                                            if (v5_6) {
                                                v7_0 = v5_6;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            com.yunke.helper.ui.function.FunctionUiHelper.a.n(v2_60, v4_3, v7_0.layoutLabel.tvLabelContent, this.g);
                                            return;
                                        } else {
                                            androidx.fragment.app.FragmentActivity v1_3 = new android.content.Intent();
                                            String v2_22 = this.D().i().getValue();
                                            kotlin.jvm.internal.Intrinsics.checkNotNull(v2_22);
                                            if (kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) v2_22).getTabText(), "群", 0, 2, 0)) {
                                                v12 = "1";
                                            }
                                            v1_3.putExtra("type", v12);
                                            String v2_27 = this.e;
                                            if (v2_27 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_27 = 0;
                                            }
                                            String v2_30 = v2_27.layoutLabel.tvLabelContent.getText();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_30, "binding.layoutLabel.tvLabelContent.text");
                                            if (v2_30.length() > 0) {
                                                String v4_6 = this.e;
                                                if (v4_6 != null) {
                                                    v7_0 = v4_6;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                v1_3.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v7_0.layoutLabel.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                            }
                                            v1_3.putExtra("key", "key_wechat_friend_label");
                                            v1_3.putExtra("function", 1);
                                            v1_3.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                            String v2_38 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                            if (v2_38 != null) {
                                                v2_38.c(v1_3, 0, new com.yunke.helper.ui.function.fragment.FunctionForwardNineFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                return;
                                            }
                                        }
                                        return;
                                    } else {
                                        com.yunke.helper.ui.wxcontacts.AddressBookWebActivity.N(this.requireActivity(), "操作指引", 0, "");
                                        return;
                                    }
                                } else {
                                    this.J();
                                    return;
                                }
                            } else {
                                String v2_4 = this.requireActivity();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_4, "requireActivity()");
                                String v4_1 = this.e;
                                if (v4_1 != null) {
                                    v7_0 = v4_1;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                String v3_2 = v7_0.editSendCount;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "binding.editSendCount");
                                com.yunke.helper.ui.function.FunctionUiHelper.a.t(v2_4, v3_2);
                                return;
                            }
                        } else {
                            String v2_106 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_106, "requireActivity()");
                            String v4_25 = this.e;
                            if (v4_25 != null) {
                                v7_0 = v4_25;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            String v3_1 = v7_0.layoutTime.editTime;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "binding.layoutTime.editTime");
                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v2_106, v3_1);
                            return;
                        }
                    } else {
                        String v2_101 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_101, "requireActivity()");
                        String v4_23 = this.e;
                        if (v4_23 != null) {
                            v7_0 = v4_23;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        String v3_19 = v7_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_19, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v2_101, v3_19);
                        return;
                    }
                } else {
                    this.H("right");
                    return;
                }
            } else {
                this.H("center");
                return;
            }
        } else {
            this.H("left");
            return;
        }
    }

    public final String y(com.yunke.repository.model.TabItem p3)
    {
        String v3_2 = this.D().b(p3);
        StringBuilder v0_2 = new StringBuilder();
        v0_2.append("今日可用无限制 | 累计群发 ");
        v0_2.append(v3_2);
        v0_2.append(" 次");
        return v0_2.toString();
    }
}
