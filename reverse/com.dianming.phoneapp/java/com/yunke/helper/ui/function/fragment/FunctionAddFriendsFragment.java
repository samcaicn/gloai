package com.yunke.helper.ui.function.fragment;
public final class FunctionAddFriendsFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int k = 8;
    private com.yunke.helper.ui.databinding.FragmentAddFriendsBinding e;
    private final kotlin.Lazy f;
    private java.util.List g;
    private final java.util.ArrayList h;
    private String i;
    private final kotlin.Lazy j;

    static FunctionAddFriendsFragment()
    {
        return;
    }

    public FunctionAddFriendsFragment()
    {
        kotlin.Lazy v0_7 = new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.TabViewModels), new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$special$$inlined$viewModels$default$2(v0_7), new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$special$$inlined$viewModels$default$3(v0_7, this));
        this.g = new java.util.ArrayList();
        this.h = new java.util.ArrayList();
        this.i = "";
        this.j = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$tabUIItems$2(this));
        return;
    }

    private final com.yunke.helper.ui.function.viewModel.TabViewModels A()
    {
        return ((com.yunke.helper.ui.function.viewModel.TabViewModels) this.f.getValue());
    }

    private final void B(com.yunke.repository.model.HomeFunctionItem p21)
    {
        try {
            String v0_5 = p21.getTabItem().size();
            Boolean v1_6 = 0;
            int v2 = 0;
        } catch (Exception) {
            return;
        }
        while (v2 < v0_5) {
            String v3_5;
            String v3_1 = ((com.yunke.repository.model.TabItem) p21.getTabItem().get(v2));
            if (!kotlin.text.StringsKt.contains$default(v3_1.getTabText(), "群内", v1_6, 2, 0)) {
                if (!kotlin.text.StringsKt.contains$default(v3_1.getTabText(), "通讯录", v1_6, 2, 0)) {
                    v3_5 = "key_add_near_people_cache";
                } else {
                    v3_5 = "key_contact_friends_cache";
                }
            } else {
                v3_5 = "key_group_add_friends_cache";
            }
            int v19;
            String v4_3 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            String v3_6 = v4_3.g(v3_5);
            if (v3_6 == null) {
                v19 = v0_5;
            } else {
                com.yunke.helper.ui.function.AddTabSetting v6_2 = v3_6.getKey();
                String v7_2 = new StringBuilder();
                v7_2.append("--operationCacheEntity--");
                v7_2.append(v6_2);
                com.yunke.util.LogUtils.a.c(v7_2.toString());
                com.yunke.helper.ui.function.viewModel.TabViewModels v5_2 = this.A();
                String v4_4 = v4_3.h(String.valueOf(v2));
                String v7_3 = v3_6.getGroupName();
                if (v7_3 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "operationCacheEntity.groupName ?: \"\"");
                } else {
                    v7_3 = "";
                }
                String v9_2 = v3_6.getMessage();
                if (v9_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_2, "operationCacheEntity.message ?: \"\"");
                } else {
                    v9_2 = "";
                }
                boolean v10_2 = v3_6.getLabel();
                if (v10_2) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "operationCacheEntity.label ?: \"\"");
                } else {
                    v10_2 = "";
                }
                String v11_2 = v3_6.isFirstPhoto();
                boolean v12_1 = v3_6.getRemark();
                if (v12_1) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "operationCacheEntity.remark ?: \"\"");
                } else {
                    v12_1 = "";
                }
                String v13_2 = v3_6.getLabelType();
                if (v13_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v13_2, "operationCacheEntity.labelType ?: \"0\"");
                } else {
                    v13_2 = "0";
                }
                String v13_3 = kotlin.jvm.internal.Intrinsics.areEqual(v13_2, "0");
                String v14_2 = v3_6.getCityString();
                if (v14_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v14_2, "operationCacheEntity.cityString ?: \"\"");
                } else {
                    v14_2 = "";
                }
                Boolean v1_0;
                String v15_4 = v3_6.getAddStartIndex();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_4, "operationCacheEntity.addStartIndex");
                Boolean v1_8 = kotlin.text.StringsKt.toIntOrNull(v15_4);
                if (v1_8 == null) {
                    v1_0 = 0;
                } else {
                    v1_0 = v1_8.intValue();
                }
                Boolean v1_2 = String.valueOf((v1_0 + 1));
                String v15_1 = v3_6.getIntervalTime();
                Boolean v17_0 = "5";
                if (v15_1 != null) {
                    v19 = v0_5;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_1, "operationCacheEntity.intervalTime ?: \"5\"");
                } else {
                    v19 = v0_5;
                    v15_1 = "5";
                }
                if (!android.text.TextUtils.isEmpty(v3_6.getAddCount())) {
                    v17_0 = v3_6.getAddCount();
                }
                String v0_4 = v17_0;
                Boolean v17_1 = v1_2;
                String v16_0;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "if (TextUtils.isEmpty(op…ationCacheEntity.addCount");
                if (v3_6.getNoteType() != 0) {
                    v16_0 = 0;
                } else {
                    v16_0 = 1;
                }
                String v18;
                Boolean v1_5 = Boolean.valueOf(v16_0);
                String v3_2 = v3_6.getKey();
                if (v3_2 != null) {
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "operationCacheEntity.key ?: \"\"");
                    v18 = v3_2;
                } else {
                    v18 = "";
                }
                v5_2.l(v4_4, new com.yunke.helper.ui.function.AddTabSetting(v7_3, v9_2, v10_2, v11_2, v12_1, v13_3, v14_2, v17_1, v15_1, v0_4, v1_5, v18));
            }
            v2++;
            v0_5 = v19;
            v1_6 = 0;
        }
        return;
    }

    private final void C()
    {
        java.util.ArrayList v0_3 = ((java.util.ArrayList) new com.google.gson.Gson().fromJson(new com.yunke.helper.g().a(this.requireContext(), "province.json"), new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initJsonData$jsonBean$1().getType()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "jsonBean");
        this.g = v0_3;
        int v2_2 = 0;
        while (v2_2 < v0_3.size()) {
            java.util.ArrayList v3_2 = new java.util.ArrayList();
            java.util.ArrayList v4_3 = ((com.yunke.helper.JsonBean) v0_3.get(v2_2)).getCityList().size();
            int v5 = 0;
            while (v5 < v4_3) {
                v3_2.add(((com.yunke.helper.JsonBean$CityBean) ((com.yunke.helper.JsonBean) v0_3.get(v2_2)).getCityList().get(v5)).getName());
                v5++;
            }
            this.h.add(v3_2);
            v2_2++;
        }
        return;
    }

    private final void E(String p20)
    {
        String v3_5 = this.A().h().getValue();
        com.yunke.helper.ui.function.AddTabSetting v4_0 = new StringBuilder();
        v4_0.append("--viewModel.tab.value--");
        v4_0.append(v3_5);
        v4_0.append("----tab--");
        v4_0.append(p20);
        com.yunke.util.LogUtils.a.c(v4_0.toString());
        com.yunke.helper.ui.function.viewModel.TabViewModels v2_2 = this.A();
        String v3_2 = this.i;
        String v5_1 = this.e;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        String v5_4 = v5_1.etGroup.getText().toString();
        boolean v8_1 = this.e;
        if (!v8_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v8_1 = 0;
        }
        boolean v8_4 = v8_1.etCommentMessage.getText().toString();
        String v9_1 = this.e;
        if (v9_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        String v9_4 = v9_1.etLabel.getText().toString();
        boolean v10_1 = this.e;
        if (!v10_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_1 = 0;
        }
        boolean v10_3 = v10_1.swRemarkBtn.m();
        String v11_1 = this.e;
        if (v11_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_1 = 0;
        }
        String v11_4 = v11_1.etRemarkMessage.getText().toString();
        String v12_1 = this.e;
        if (v12_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_1 = 0;
        }
        String v12_3 = v12_1.tvRegionalLeft.isSelected();
        String v13_1 = this.e;
        if (v13_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v13_1 = 0;
        }
        String v13_4 = v13_1.etRegional.getText().toString();
        String v14_1 = this.e;
        if (v14_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v14_1 = 0;
        }
        String v14_5 = v14_1.layoutStartIndex.editStartIndexCount.getText().toString();
        Boolean v15_3 = this.e;
        if (v15_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v15_3 = 0;
        }
        Boolean v15_1 = v15_3.layoutTime.editTime.getText().toString();
        String v6_0 = this.e;
        if (v6_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_0 = 0;
        }
        String v6_4 = v6_0.layoutCount.editCount.getText().toString();
        com.yunke.helper.ui.function.AddTabSetting v4_1 = this.e;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        Boolean v18 = Boolean.valueOf(v4_1.tvAddKeyLeft.isSelected());
        com.yunke.helper.ui.function.AddTabSetting v4_5 = this.e;
        if (v4_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_5 = 0;
        }
        v2_2.l(v3_2, new com.yunke.helper.ui.function.AddTabSetting(v5_4, v8_4, v9_4, v10_3, v11_4, v12_3, v13_4, v14_5, v15_1, v6_4, v18, v4_5.etAddKey.getText().toString()));
        this.A().m(p20);
        return;
    }

    private final void F(String p2, String p3, String p4, String p5, boolean p6, String p7, String p8, String p9, int p10, String p11, String p12)
    {
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setGroupName(p2);
        v0_1.setMessage(p3);
        v0_1.setAddStartIndex(p4);
        v0_1.setLabel(p5);
        v0_1.setFirstPhoto(p6);
        v0_1.setRemark(p7);
        v0_1.setLabelType(p8);
        v0_1.setCityString(p9);
        v0_1.setNoteType(p10);
        v0_1.setKey(p11);
        v0_1.setIntervalTime(p12);
        com.yunke.common.utils.b0.s("key_group_add_friends_cache", new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private final void G(String p2, String p3, boolean p4, String p5, String p6, String p7, String p8, String p9)
    {
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(p3);
        v0_1.setFirstPhoto(p4);
        v0_1.setAddStartIndex(p5);
        v0_1.setIntervalTime(p6);
        v0_1.setLabel(p7);
        v0_1.setAddCount(p8);
        v0_1.setRemark(p9);
        com.yunke.common.utils.b0.s(p2, new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private final varargs void H(kotlin.Pair[] p6)
    {
        int v0 = p6.length;
        int v1 = 0;
        while (v1 < v0) {
            android.widget.EditText v2_1 = p6[v1];
            android.widget.TextView v3_1 = ((android.widget.TextView) v2_1.component1());
            v3_1.setOnClickListener(new com.yunke.helper.ui.function.fragment.b(v3_1, ((android.widget.EditText) v2_1.component2())));
            v1++;
        }
        return;
    }

    private static final void I(android.widget.TextView p0, android.widget.EditText p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$textView");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$editText");
        String v0_1 = p0.getText();
        if (v0_1 != null) {
            String v0_2 = v0_1.toString();
            if (v0_2 != null) {
                p1.setText(v0_2);
            }
        }
        return;
    }

    private final void J(android.widget.TextView p4)
    {
        com.bigkoo.pickerview.view.a v4_4 = new m.a(this.requireContext(), new com.yunke.helper.ui.function.fragment.a(this, p4)).G("城市选择").l(-16777216).A(-16777216).i(20).a();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_4, "OptionsPickerBuilder(req…            .build<Any>()");
        v4_4.H(this.g, this.h);
        v4_4.x();
        return;
    }

    private static final void K(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p1, android.widget.TextView p2, int p3, int p4, int p5, android.view.View p6)
    {
        StringBuilder v5_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$view");
        String v6_1 = "";
        if (p1.g.isEmpty()) {
            v5_4 = "";
        } else {
            v5_4 = ((com.yunke.helper.JsonBean) p1.g.get(p3)).getPickerViewText();
        }
        if ((p1.h.size() > 0) && (((java.util.ArrayList) p1.h.get(p3)).size() > 0)) {
            v6_1 = ((String) ((java.util.ArrayList) p1.h.get(p3)).get(p4));
        }
        String v1_10;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "if (options2Items.size >… \"\"\n                    }");
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "opt1tx");
        String v1_9 = v5_4.substring(0, (v5_4.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "this as java.lang.String…ing(startIndex, endIndex)");
        String v3_2 = v6_1.substring(0, (v6_1.length() - 1));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "this as java.lang.String…ing(startIndex, endIndex)");
        if (android.text.TextUtils.isEmpty(p2.getText().toString())) {
            StringBuilder v4_6 = new StringBuilder();
            v4_6.append(v1_9);
            v4_6.append(v3_2);
            v1_10 = v4_6.toString();
        } else {
            StringBuilder v4_7 = p2.getText();
            StringBuilder v5_11 = new StringBuilder();
            v5_11.append(v4_7);
            v5_11.append("#");
            v5_11.append(v1_9);
            v5_11.append(v3_2);
            v1_10 = v5_11.toString();
        }
        p2.setText(v1_10);
        return;
    }

    private final void L()
    {
        androidx.fragment.app.FragmentActivity v1_0 = this.e;
        com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v13 = 0;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        int v20;
        androidx.fragment.app.FragmentActivity v1_3 = kotlin.text.StringsKt.toIntOrNull(v1_0.layoutCount.editCount.getText().toString());
        String v2_0 = 0;
        if (v1_3 == null) {
            v20 = 0;
        } else {
            v20 = v1_3.intValue();
        }
        androidx.fragment.app.FragmentActivity v14_0 = this.A().e(this.i);
        if (v14_0 != null) {
            com.yunke.repository.model.TabItem v3_3 = v14_0.getTabText();
            if ((v3_3 != null) && ((!kotlin.text.StringsKt.contains$default(v3_3, "通讯录", 0, 2, 0)) && (v20 == 0))) {
                com.yunke.common.util.a.b(this.requireContext(), "请设置添加数量");
                return;
            }
        }
        if (v14_0 != null) {
            String v4_13 = v14_0.getTabText();
            if ((v4_13 != null) && ((kotlin.text.StringsKt.contains$default(v4_13, "群内", 0, 2, 0) == 1) && (v14_0.getIntentType() <= 0))) {
                androidx.fragment.app.FragmentActivity v1_23 = this.e;
                if (v1_23 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_23 = 0;
                }
                if (android.text.TextUtils.isEmpty(v1_23.etGroup.getText().toString())) {
                    com.yunke.common.util.a.b(this.requireContext(), "请设置群组名称");
                    return;
                }
            }
        }
        androidx.fragment.app.FragmentActivity v1_28;
        if (v14_0 == null) {
            v1_28 = 0;
        } else {
            v1_28 = v14_0.getIntentType();
        }
        androidx.fragment.app.FragmentActivity v1_33;
        String v4_0 = "";
        if (v1_28 <= null) {
            androidx.fragment.app.FragmentActivity v1_29 = this.e;
            if (v1_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_29 = 0;
            }
            v1_33 = v1_29.etGroup.getText().toString();
        } else {
            v1_33 = "";
        }
        android.text.Editable v5_24 = this.e;
        if (v5_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_24 = 0;
        }
        android.text.Editable v5_27 = v5_24.etCommentMessage.getText().toString();
        String v6_0 = (v5_27.length() - 1);
        String v7_5 = 0;
        String v8_4 = 0;
        while (v7_5 <= v6_0) {
            int v9_4;
            if (v8_4 != null) {
                v9_4 = v6_0;
            } else {
                v9_4 = v7_5;
            }
            int v9_0;
            if (kotlin.jvm.internal.Intrinsics.compare(v5_27.charAt(v9_4), 32) > 0) {
                v9_0 = 0;
            } else {
                v9_0 = 1;
            }
            if (v8_4 != null) {
                if (v9_0 == 0) {
                    break;
                }
                v6_0--;
            } else {
                if (v9_0 != 0) {
                    v7_5++;
                } else {
                    v8_4 = 1;
                }
            }
        }
        String v15_0 = v5_27.subSequence(v7_5, (v6_0 + 1)).toString();
        android.text.Editable v5_1 = this.e;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        android.text.Editable v5_7;
        android.text.Editable v5_6 = kotlin.text.StringsKt.toIntOrNull(v5_1.layoutStartIndex.editStartIndexCount.getText().toString());
        if (v5_6 == null) {
            v5_7 = 0;
        } else {
            v5_7 = v5_6.intValue();
        }
        int v9_1;
        if (v5_7 <= null) {
            v9_1 = 0;
        } else {
            v9_1 = (v5_7 - 1);
        }
        android.text.Editable v5_9 = this.e;
        if (v5_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_9 = 0;
        }
        android.text.Editable v5_14 = kotlin.text.StringsKt.toIntOrNull(v5_9.layoutTime.editTime.getText().toString());
        if (v5_14 != null) {
            v2_0 = v5_14.intValue();
        }
        String v10_0 = v2_0;
        String v2_1 = this.e;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        String v16;
        if (!v2_1.swRemarkBtn.m()) {
            v16 = "";
        } else {
            String v2_4 = this.e;
            if (v2_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_4 = 0;
            }
            v16 = v2_4.etRemarkMessage.getText().toString();
        }
        String v2_8 = this.e;
        if (v2_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_8 = 0;
        }
        String v21_0 = v2_8.etLabel.getText().toString();
        String v2_11 = this.e;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        if (!v2_11.tvRegionalLeft.isSelected()) {
            String v2_14 = this.e;
            if (v2_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_14 = 0;
            }
            v4_0 = v2_14.etRegional.getText().toString();
        }
        String v22 = v4_0;
        String v2_17 = this.e;
        if (v2_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_17 = 0;
        }
        String v23;
        if (!v2_17.tvAddKeyLeft.isSelected()) {
            v23 = "1";
        } else {
            v23 = "0";
        }
        String v2_20;
        if (v14_0 == null) {
            v2_20 = 0;
        } else {
            v2_20 = Integer.valueOf(v14_0.getId());
        }
        if ((v2_20 == null) || (v2_20.intValue() != 16)) {
            if ((v2_20 == null) || (v2_20.intValue() != 1)) {
                int v18_1 = v9_1;
                int v19_1 = v10_0;
                String v4_9 = v21_0;
                if ((v2_20 != null) && (v2_20.intValue() == 50)) {
                    androidx.fragment.app.FragmentActivity v1_16 = this.e;
                    if (v1_16 != null) {
                        v13 = v1_16;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    String v2_31 = v15_0;
                    String v6_9 = v4_9;
                    this.G("key_add_near_people_cache", v2_31, v13.swRemarkBtn.m(), String.valueOf(v18_1), String.valueOf(v19_1), v6_9, String.valueOf(v20), v16);
                    if (com.yunke.helper.task.m4.p2(this.requireActivity(), v2_31, "0", v18_1, v16, v6_9, v19_1, v20)) {
                        this.requireActivity().finish();
                    }
                }
            } else {
                com.yunke.repository.model.TabItem v3_2 = String.valueOf(v9_1);
                String v2_26 = this.e;
                if (v2_26 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_26 = 0;
                }
                String v2_28 = v2_26.swRemarkBtn.m();
                String v6_5 = this.e;
                if (v6_5 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_5 = 0;
                }
                String v7_2;
                if (!v6_5.tvRegionalLeft.isSelected()) {
                    v7_2 = "1";
                } else {
                    v7_2 = "0";
                }
                int v18_0 = v9_1;
                int v9_2 = Integer.parseInt(v23);
                String v4_3 = this.e;
                if (v4_3 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v4_3 = 0;
                }
                int v19_0 = v10_0;
                String v2_29 = v15_0;
                String v4_7 = v21_0;
                void v0_2 = this.F(v1_33, v2_29, v3_2, v4_7, v2_28, v16, v7_2, v22, v9_2, v4_3.etAddKey.getText().toString(), String.valueOf(v10_0));
                com.yunke.repository.model.TabItem v3_4 = v14_0;
                androidx.fragment.app.FragmentActivity v14_1 = v0_2.requireActivity();
                android.text.Editable v5_18 = v0_2.e;
                if (v5_18 != null) {
                    v13 = v5_18;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                if (com.yunke.helper.task.m4.o2(v14_1, v2_29, v16, "", v18_0, v19_0, v20, v4_7, v22, v23, v13.etAddKey.getText().toString(), v1_33, v3_4.getIntentType())) {
                    v0_2.requireActivity().finish();
                    return;
                }
            }
        } else {
            androidx.fragment.app.FragmentActivity v1_5 = this.e;
            if (v1_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_5 = 0;
            }
            void v0_1 = this.G("key_contact_friends_cache", v15_0, v1_5.swRemarkBtn.m(), String.valueOf(v9_1), String.valueOf(v10_0), "", "5", "");
            androidx.fragment.app.FragmentActivity v1_9 = v0_1.requireActivity();
            String v2_23 = v0_1.e;
            if (v2_23 != null) {
                v13 = v2_23;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            if (com.yunke.helper.task.m4.j2(v1_9, v15_0, v10_0, v13.swRemarkBtn.m(), v9_1)) {
                v0_1.requireActivity().finish();
                return;
            }
        }
        return;
    }

    private final void N(String p13)
    {
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.z(), p13);
        android.widget.TextView v0_22 = ((com.yunke.helper.ui.function.AddTabSetting) this.A().j(p13));
        String v1_6 = this.e;
        com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v3 = 0;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        String v5_0;
        String v1_7 = v1_6.etGroup;
        String v4 = "";
        if (v0_22 == null) {
            v5_0 = "";
        } else {
            v5_0 = v0_22.s();
            if (v5_0 == null) {
            }
        }
        v1_7.setText(v5_0);
        String v1_8 = this.e;
        if (v1_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_8 = 0;
        }
        String v5_1;
        String v1_9 = v1_8.etCommentMessage;
        if (v0_22 == null) {
            v5_1 = "";
        } else {
            v5_1 = v0_22.q();
            if (v5_1 == null) {
            }
        }
        v1_9.setText(v5_1);
        String v1_16 = this.e;
        if (v1_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_16 = 0;
        }
        String v5_4;
        String v1_18 = v1_16.etLabel;
        if (v0_22 == null) {
            v5_4 = "";
        } else {
            v5_4 = v0_22.t();
            if (v5_4 == null) {
            }
        }
        v1_18.setText(v5_4);
        String v1_19 = this.e;
        if (v1_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_19 = 0;
        }
        boolean v6_12;
        String v1_20 = v1_19.swRemarkBtn;
        String v5_2 = 0;
        if (v0_22 == null) {
            v6_12 = 0;
        } else {
            v6_12 = v0_22.w();
        }
        v1_20.setChecked(v6_12);
        String v1_21 = this.e;
        if (v1_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_21 = 0;
        }
        boolean v6_13;
        String v1_22 = v1_21.etRemarkMessage;
        if (v0_22 == null) {
            v6_13 = "";
        } else {
            v6_13 = v0_22.x();
            if (!v6_13) {
            }
        }
        v1_22.setText(v6_13);
        String v1_23 = this.e;
        if (v1_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_23 = 0;
        }
        boolean v6_14;
        String v1_24 = v1_23.etRegional;
        if (v0_22 == null) {
            v6_14 = "";
        } else {
            v6_14 = v0_22.v();
            if (!v6_14) {
            }
        }
        v1_24.setText(v6_14);
        String v1_25 = this.e;
        if (v1_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_25 = 0;
        }
        boolean v6_15;
        String v1_27 = v1_25.layoutStartIndex.editStartIndexCount;
        if (v0_22 == null) {
            v6_15 = "1";
        } else {
            v6_15 = v0_22.y();
            if (!v6_15) {
            }
        }
        v1_27.setText(v6_15);
        String v1_28 = this.e;
        if (v1_28 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_28 = 0;
        }
        int v7_0;
        String v1_30 = v1_28.layoutTime.editTime;
        boolean v6_0 = "5";
        if (v0_22 == null) {
            v7_0 = "5";
        } else {
            v7_0 = v0_22.z();
            if (v7_0 == 0) {
            }
        }
        v1_30.setText(v7_0);
        String v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_2 = v1_0.layoutCount.editCount;
        if (v0_22 != null) {
            int v7_1 = v0_22.r();
            if (v7_1 != 0) {
                v6_0 = v7_1;
            }
        }
        v1_2.setText(v6_0);
        String v1_3 = this.e;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        boolean v6_1;
        String v1_4 = v1_3.etAddKey;
        if (v0_22 == null) {
            v6_1 = "";
        } else {
            v6_1 = v0_22.p();
            if (!v6_1) {
            }
        }
        boolean v6_2;
        v1_4.setText(v6_1);
        String v1_5 = 1;
        if (v0_22 == null) {
            v6_2 = 1;
        } else {
            v6_2 = v0_22.u();
        }
        int v7_2 = this.e;
        if (v7_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_2 = 0;
        }
        String v9_0;
        if (!v6_2) {
            v9_0 = 0;
        } else {
            v9_0 = 8;
        }
        v7_2.clRegionalSetting.setVisibility(v9_0);
        int v7_4 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        String v9_1 = this.e;
        if (v9_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        String v9_3 = kotlin.collections.CollectionsKt.listOf(v9_1.tvRegionalLeft);
        int v10_0 = this.e;
        if (v10_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_0 = 0;
        }
        int v10_1 = v10_0.ivRegionalLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "binding.ivRegionalLeft");
        v7_4.m(v9_3, v10_1, v6_2);
        String v9_4 = this.e;
        if (v9_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_4 = 0;
        }
        String v9_6 = kotlin.collections.CollectionsKt.listOf(v9_4.tvRegionalRight);
        int v10_2 = this.e;
        if (v10_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_2 = 0;
        }
        android.widget.TextView v0_2;
        int v10_3 = v10_2.ivRegionalRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "binding.ivRegionalRight");
        v7_4.m(v9_6, v10_3, (v6_2 ^ 1));
        if (v0_22 == null) {
            v0_2 = 1;
        } else {
            android.widget.TextView v0_1 = v0_22.o();
            if (v0_1 == null) {
            } else {
                v0_2 = v0_1.booleanValue();
            }
        }
        boolean v6_4 = this.e;
        if (!v6_4) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_4 = 0;
        }
        boolean v6_6 = kotlin.collections.CollectionsKt.listOf(v6_4.tvAddKeyLeft);
        String v9_7 = this.e;
        if (v9_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_7 = 0;
        }
        String v9_8 = v9_7.ivAddKeyLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_8, "binding.ivAddKeyLeft");
        v7_4.m(v6_6, v9_8, v0_2);
        boolean v6_7 = this.e;
        if (!v6_7) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_7 = 0;
        }
        boolean v6_9 = kotlin.collections.CollectionsKt.listOf(v6_7.tvAddKeyRight);
        String v9_9 = this.e;
        if (v9_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_9 = 0;
        }
        android.widget.TextView v0_6;
        String v9_10 = v9_9.ivAddKeyRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_10, "binding.ivAddKeyRight");
        v7_4.m(v6_9, v9_10, (v0_2 ^ 1));
        android.widget.TextView v0_5 = this.A().e(p13);
        if (v0_5 == null) {
            v0_6 = 0;
        } else {
            v0_6 = v0_5.getTabText();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v0_6);
        boolean v6_11 = kotlin.text.StringsKt.contains$default(v0_6, "通讯录", 0, 2, 0);
        String v9_11 = this.e;
        if (v9_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_11 = 0;
        }
        int v10_6;
        if (!v6_11) {
            v10_6 = 8;
        } else {
            v10_6 = 0;
        }
        v9_11.tvRemarkHint.setVisibility(v10_6);
        String v9_13 = this.e;
        if (v9_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_13 = 0;
        }
        int v10_10;
        String v9_14 = v9_13.clRemarkEditSetting;
        if (!v6_11) {
            int v10_7 = this.e;
            if (v10_7 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_7 = 0;
            }
            if (!v10_7.swRemarkBtn.m()) {
                v10_10 = 8;
            } else {
                v10_10 = 0;
            }
        }
        v9_14.setVisibility(v10_10);
        String v9_15 = this.e;
        if (v9_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_15 = 0;
        }
        int v10_11;
        if (v6_11) {
            v10_11 = 8;
        } else {
            v10_11 = 0;
        }
        int v10_14;
        v9_15.clLabel.setVisibility(v10_11);
        int v10_13 = this.A().e(p13);
        if (v10_13 == 0) {
            v10_14 = 0;
        } else {
            v10_14 = Integer.valueOf(v10_13.getIntentType());
        }
        kotlin.jvm.internal.Intrinsics.checkNotNull(v10_14);
        if (v10_14.intValue() <= 0) {
            v1_5 = 0;
        }
        int v10_18 = new StringBuilder();
        v10_18.append("--viewModel.getItemTab(tab)?.intentType--");
        v10_18.append(v1_5);
        com.yunke.util.LogUtils.a.c(v10_18.toString());
        String v1_11 = this.e;
        if (v1_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_11 = 0;
        }
        int v10_20;
        if (!kotlin.text.StringsKt.contains$default(v0_6, "群", 0, 2, 0)) {
            v10_20 = 8;
        } else {
            v10_20 = 0;
        }
        v1_11.groupAdd.setVisibility(v10_20);
        String v1_13 = this.e;
        if (v1_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_13 = 0;
        }
        android.widget.TextView v0_11;
        String v1_14 = v1_13.clGroup;
        if (!kotlin.text.StringsKt.contains$default(v0_6, "群", 0, 2, 0)) {
            v0_11 = 8;
        } else {
            android.widget.TextView v0_10;
            android.widget.TextView v0_9 = this.A().e(p13);
            if (v0_9 == null) {
                v0_10 = -1;
            } else {
                v0_10 = v0_9.getIntentType();
            }
            if (v0_10 > null) {
            } else {
                v0_11 = 0;
            }
        }
        v1_14.setVisibility(v0_11);
        android.widget.TextView v0_12 = this.e;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        if (v6_11) {
            v5_2 = 8;
        }
        android.widget.TextView v0_16;
        v0_12.clCount.setVisibility(v5_2);
        String v13_1 = this.A().e(p13);
        android.widget.TextView v0_15 = this.getActivity();
        if (!(v0_15 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v0_16 = 0;
        } else {
            v0_16 = ((com.yunke.helper.ui.function.FunctionActivity) v0_15);
        }
        if (v0_16 != null) {
            String v1_17;
            if (v13_1 == null) {
                v1_17 = "";
            } else {
                v1_17 = v13_1.getTopText();
                if (v1_17 == null) {
                }
            }
            if (v13_1 != null) {
                String v5_3 = v13_1.getTopTextHint();
                if (v5_3 != null) {
                    v4 = v5_3;
                }
            }
            v0_16.M(v1_17, v4);
        }
        android.widget.TextView v0_17 = this.e;
        if (v0_17 != null) {
            v3 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v3.layoutTab.tvTabCount.setText(this.y(v13_1));
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0, android.widget.TextView p1, int p2, int p3, int p4, android.view.View p5)
    {
        com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment.K(p0, p1, p2, p3, p4, p5);
        return;
    }

    public static synthetic void q(android.widget.TextView p0, android.widget.EditText p1, android.view.View p2)
    {
        com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment.I(p0, p1, p2);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentAddFriendsBinding r(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String s(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.TabViewModels t(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0)
    {
        return p0.A();
    }

    public static final synthetic void u(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.B(p1);
        return;
    }

    public static final synthetic void v(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0)
    {
        p0.C();
        return;
    }

    public static final synthetic void w(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0, String p1)
    {
        p0.i = p1;
        return;
    }

    public static final synthetic void x(com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment p0, String p1)
    {
        p0.N(p1);
        return;
    }

    private final java.util.List z()
    {
        return ((java.util.List) this.j.getValue());
    }

    public final void D()
    {
        this.A().d().observe(this, new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initLiveData$1(this)));
        this.A().h().observe(this, new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initLiveData$2(this)));
        this.A().g().observe(this, new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initLiveData$3(this)));
        return;
    }

    public final void M()
    {
        String v3_0;
        String v0_4 = this.A().e(this.i);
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
        this.M();
        return;
    }

    public void n()
    {
        com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v6 = 0;
        kotlinx.coroutines.BuildersKt.launch$default(com.yunke.common.AppScopeKt.getDefaultScope(), 0, 0, new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initData$1(this, 0), 3, 0);
        this.A().k(this.getArguments());
        this.D();
        com.yunke.helper.ui.function.FunctionUiHelper v0_15 = this.e;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.layoutTab.clCenter.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_24 = this.e;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_24 = 0;
        }
        v0_24.layoutTab.clLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_27 = this.e;
        if (v0_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_27 = 0;
        }
        v0_27.layoutTab.clRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_30 = this.e;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.layoutStartIndex.tvStartIndexSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_33 = this.e;
        if (v0_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_33 = 0;
        }
        v0_33.layoutTime.tvTimeSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_36 = this.e;
        if (v0_36 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_36 = 0;
        }
        v0_36.layoutCount.tvCountSetting.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_39 = this.e;
        if (v0_39 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_39 = 0;
        }
        v0_39.tvRegionalLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_41 = this.e;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.tvRegionalRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_43 = this.e;
        if (v0_43 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_43 = 0;
        }
        v0_43.tvAddKeyLeft.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_45 = this.e;
        if (v0_45 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_45 = 0;
        }
        v0_45.tvAddKeyRight.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_47 = this.e;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.layoutBottom.tvBtn.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_50 = this.e;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.layoutBottom.clVideo.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvRegionalDialog.setOnClickListener(this);
        com.yunke.helper.ui.function.FunctionUiHelper v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.layoutBottom.tvBtn.setText("启动微信开始添加");
        com.yunke.helper.ui.function.FunctionUiHelper v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.swRemarkBtn.u(new com.yunke.helper.ui.function.fragment.FunctionAddFriendsFragment$initData$2(this));
        com.yunke.helper.ui.function.FunctionUiHelper v0_9 = this.e;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        com.yunke.helper.ui.function.FunctionUiHelper v0_10 = v0_9.tvCommentHint1;
        String v2_3 = this.e;
        if (v2_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_3 = 0;
        }
        String v2_4 = v2_3.tvCommentHint2;
        String v3_0 = this.e;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        String v3_1 = v3_0.tvCommentHint3;
        java.util.ArrayList v4_0 = this.e;
        if (v4_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_0 = 0;
        }
        com.yunke.helper.ui.function.FunctionUiHelper v0_12 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v0_10, v2_4, v3_1, v4_0.tvCommentHint4}));
        String v2_6 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v0_12, 10));
        com.yunke.helper.ui.function.FunctionUiHelper v0_13 = v0_12.iterator();
        while (v0_13.hasNext()) {
            java.util.ArrayList v4_11 = ((android.widget.TextView) v0_13.next());
            android.widget.EditText v5_4 = this.e;
            if (v5_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_4 = 0;
            }
            v2_6.add(kotlin.TuplesKt.to(v4_11, v5_4.etCommentMessage));
        }
        java.util.ArrayList v4_4 = new kotlin.Pair[0];
        String v2_8 = ((kotlin.Pair[]) v2_6.toArray(v4_4));
        this.H(((kotlin.Pair[]) java.util.Arrays.copyOf(v2_8, v2_8.length)));
        String v2_11 = this.e;
        if (v2_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_11 = 0;
        }
        String v2_12 = v2_11.tvRemark1;
        java.util.ArrayList v4_6 = this.e;
        if (v4_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_6 = 0;
        }
        java.util.ArrayList v4_7 = v4_6.tvRemark2;
        android.widget.EditText v5_0 = this.e;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        android.widget.EditText v5_1 = v5_0.tvRemark3;
        android.widget.TextView v7_0 = this.e;
        if (v7_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_0 = 0;
        }
        String v2_14 = kotlin.collections.CollectionsKt.listOf(new android.widget.TextView[] {v2_12, v4_7, v5_1, v7_0.tvRemark4}));
        java.util.ArrayList v4_9 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v2_14, 10));
        String v2_15 = v2_14.iterator();
        while (v2_15.hasNext()) {
            String v3_11 = ((android.widget.TextView) v2_15.next());
            android.widget.EditText v5_2 = this.e;
            if (v5_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v5_2 = 0;
            }
            v4_9.add(kotlin.TuplesKt.to(v3_11, v5_2.etRemarkMessage));
        }
        com.yunke.helper.ui.function.FunctionUiHelper v0_16 = new kotlin.Pair[0];
        com.yunke.helper.ui.function.FunctionUiHelper v0_18 = ((kotlin.Pair[]) v4_9.toArray(v0_16));
        this.H(((kotlin.Pair[]) java.util.Arrays.copyOf(v0_18, v0_18.length)));
        com.yunke.helper.ui.function.FunctionUiHelper v0_21 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        String v2_17 = this.e;
        if (v2_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_17 = 0;
        }
        String v2_18 = v2_17.etGroup;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_18, "binding.etGroup");
        v0_21.r(v2_18);
        String v2_19 = this.e;
        if (v2_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_19 = 0;
        }
        String v2_20 = v2_19.etCommentMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_20, "binding.etCommentMessage");
        v0_21.r(v2_20);
        String v2_21 = this.e;
        if (v2_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_21 = 0;
        }
        String v2_22 = v2_21.etLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_22, "binding.etLabel");
        v0_21.r(v2_22);
        String v2_23 = this.e;
        if (v2_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_23 = 0;
        }
        String v2_24 = v2_23.etRemarkMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_24, "binding.etRemarkMessage");
        v0_21.r(v2_24);
        String v2_25 = this.e;
        if (v2_25 != null) {
            v6 = v2_25;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.EditText v1_2 = v6.etRegional;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.etRegional");
        v0_21.r(v1_2);
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentAddFriendsBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.e = v0_2;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = v0_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "binding.root");
        return v0_3;
    }

    public void onClick(android.view.View p10)
    {
        com.yunke.helper.ui.function.FunctionUiHelper v1_4;
        androidx.fragment.app.FragmentActivity v0_0 = 0;
        if (!p10) {
            v1_4 = 0;
        } else {
            v1_4 = Integer.valueOf(p10.getId());
        }
        java.util.List v2_2 = this.e;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        java.util.List v2_15 = v2_2.layoutTab.clLeft.getId();
        if ((v1_4 == null) || (v1_4.intValue() != v2_15)) {
            java.util.List v2_29 = this.e;
            if (v2_29 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v2_29 = 0;
            }
            java.util.List v2_44 = v2_29.layoutTab.clCenter.getId();
            if ((v1_4 == null) || (v1_4.intValue() != v2_44)) {
                java.util.List v2_46 = this.e;
                if (v2_46 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v2_46 = 0;
                }
                java.util.List v2_49 = v2_46.layoutTab.clRight.getId();
                if ((v1_4 == null) || (v1_4.intValue() != v2_49)) {
                    java.util.List v2_50 = this.e;
                    if (v2_50 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v2_50 = 0;
                    }
                    java.util.List v2_53 = v2_50.layoutStartIndex.tvStartIndexSetting.getId();
                    if ((v1_4 == null) || (v1_4.intValue() != v2_53)) {
                        java.util.List v2_56 = this.e;
                        if (v2_56 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_56 = 0;
                        }
                        java.util.List v2_59 = v2_56.layoutTime.tvTimeSetting.getId();
                        if ((v1_4 == null) || (v1_4.intValue() != v2_59)) {
                            java.util.List v2_1 = this.e;
                            if (v2_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v2_1 = 0;
                            }
                            java.util.List v2_5 = v2_1.layoutCount.tvCountSetting.getId();
                            if ((v1_4 == null) || (v1_4.intValue() != v2_5)) {
                                java.util.List v2_10 = this.e;
                                if (v2_10 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v2_10 = 0;
                                }
                                java.util.List v2_13 = v2_10.layoutBottom.clVideo.getId();
                                if ((v1_4 == null) || (v1_4.intValue() != v2_13)) {
                                    java.util.List v2_14 = this.e;
                                    if (v2_14 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_14 = 0;
                                    }
                                    java.util.List v2_17 = v2_14.tvRegionalLeft.getId();
                                    int v5_2 = 1;
                                    if ((v1_4 == null) || (v1_4.intValue() != v2_17)) {
                                        java.util.List v2_18 = this.e;
                                        if (v2_18 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v2_18 = 0;
                                        }
                                        java.util.List v2_20 = v2_18.tvRegionalRight.getId();
                                        if ((v1_4 == null) || (v1_4.intValue() != v2_20)) {
                                            java.util.List v2_30 = this.e;
                                            if (v2_30 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_30 = 0;
                                            }
                                            java.util.List v2_32 = v2_30.tvAddKeyLeft.getId();
                                            if ((v1_4 == null) || (v1_4.intValue() != v2_32)) {
                                                java.util.List v2_33 = this.e;
                                                if (v2_33 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v2_33 = 0;
                                                }
                                                java.util.List v2_35 = v2_33.tvAddKeyRight.getId();
                                                if ((v1_4 == null) || (v1_4.intValue() != v2_35)) {
                                                    boolean v10_5 = this.e;
                                                    if (!v10_5) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v10_5 = 0;
                                                    }
                                                    boolean v10_7 = v10_5.tvRegionalDialog.getId();
                                                    if ((v1_4 == null) || (v1_4.intValue() != v10_7)) {
                                                        boolean v10_10 = this.e;
                                                        if (v10_10) {
                                                            v0_0 = v10_10;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        boolean v10_13 = v0_0.layoutBottom.tvBtn.getId();
                                                        if ((v1_4 != null) && ((v1_4.intValue() == v10_13) && (com.yunke.helper.f0.a()))) {
                                                            if (com.yunke.common.utils.b0.n()) {
                                                                androidx.fragment.app.FragmentActivity v0_11 = this.requireActivity();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "requireActivity()");
                                                                if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v0_11)) {
                                                                    this.L();
                                                                }
                                                            } else {
                                                                new com.yunke.helper.r0(this.requireActivity()).show();
                                                                return;
                                                            }
                                                        }
                                                        return;
                                                    } else {
                                                        boolean v10_8 = this.e;
                                                        if (v10_8) {
                                                            v0_0 = v10_8;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        boolean v10_9 = v0_0.etRegional;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_9, "binding.etRegional");
                                                        this.J(v10_9);
                                                        return;
                                                    }
                                                }
                                            }
                                            com.yunke.helper.ui.function.FunctionUiHelper v1_5 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                            java.util.List v2_36 = this.e;
                                            if (v2_36 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_36 = 0;
                                            }
                                            java.util.List v2_39 = kotlin.collections.CollectionsKt.listOf(v2_36.tvAddKeyLeft);
                                            android.widget.ImageView v4_8 = this.e;
                                            if (v4_8 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v4_8 = 0;
                                            }
                                            android.widget.ImageView v4_9 = v4_8.ivAddKeyLeft;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "binding.ivAddKeyLeft");
                                            com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_10 = p10.getId();
                                            int v8_3 = this.e;
                                            if (v8_3 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v8_3 = 0;
                                            }
                                            com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_11;
                                            if (v7_10 != v8_3.tvAddKeyLeft.getId()) {
                                                v7_11 = 0;
                                            } else {
                                                v7_11 = 1;
                                            }
                                            v1_5.m(v2_39, v4_9, v7_11);
                                            java.util.List v2_41 = this.e;
                                            if (v2_41 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v2_41 = 0;
                                            }
                                            java.util.List v2_43 = kotlin.collections.CollectionsKt.listOf(v2_41.tvAddKeyRight);
                                            android.widget.ImageView v4_10 = this.e;
                                            if (v4_10 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v4_10 = 0;
                                            }
                                            android.widget.ImageView v4_11 = v4_10.ivAddKeyRight;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_11, "binding.ivAddKeyRight");
                                            boolean v10_4 = p10.getId();
                                            com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_13 = this.e;
                                            if (v7_13 != null) {
                                                v0_0 = v7_13;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            if (v10_4 != v0_0.tvAddKeyRight.getId()) {
                                                v5_2 = 0;
                                            }
                                            v1_5.m(v2_43, v4_11, v5_2);
                                            return;
                                        }
                                    }
                                    com.yunke.helper.ui.function.FunctionUiHelper v1_1 = this.e;
                                    if (v1_1 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v1_1 = 0;
                                    }
                                    com.yunke.helper.ui.function.FunctionUiHelper v1_2 = v1_1.clRegionalSetting;
                                    java.util.List v2_21 = p10.getId();
                                    android.widget.ImageView v4_0 = this.e;
                                    if (v4_0 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v4_0 = 0;
                                    }
                                    java.util.List v2_22;
                                    if (v2_21 != v4_0.tvRegionalLeft.getId()) {
                                        v2_22 = 0;
                                    } else {
                                        v2_22 = 8;
                                    }
                                    v1_2.setVisibility(v2_22);
                                    com.yunke.helper.ui.function.FunctionUiHelper v1_3 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                    java.util.List v2_23 = this.e;
                                    if (v2_23 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_23 = 0;
                                    }
                                    java.util.List v2_25 = kotlin.collections.CollectionsKt.listOf(v2_23.tvRegionalLeft);
                                    android.widget.ImageView v4_4 = this.e;
                                    if (v4_4 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v4_4 = 0;
                                    }
                                    android.widget.ImageView v4_5 = v4_4.ivRegionalLeft;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_5, "binding.ivRegionalLeft");
                                    com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_3 = p10.getId();
                                    int v8_0 = this.e;
                                    if (v8_0 == 0) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_0 = 0;
                                    }
                                    com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_4;
                                    if (v7_3 != v8_0.tvRegionalLeft.getId()) {
                                        v7_4 = 0;
                                    } else {
                                        v7_4 = 1;
                                    }
                                    v1_3.m(v2_25, v4_5, v7_4);
                                    java.util.List v2_26 = this.e;
                                    if (v2_26 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v2_26 = 0;
                                    }
                                    java.util.List v2_28 = kotlin.collections.CollectionsKt.listOf(v2_26.tvRegionalRight);
                                    android.widget.ImageView v4_6 = this.e;
                                    if (v4_6 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v4_6 = 0;
                                    }
                                    android.widget.ImageView v4_7 = v4_6.ivRegionalRight;
                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_7, "binding.ivRegionalRight");
                                    boolean v10_3 = p10.getId();
                                    com.yunke.helper.ui.databinding.FragmentAddFriendsBinding v7_6 = this.e;
                                    if (v7_6 != null) {
                                        v0_0 = v7_6;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    if (v10_3 != v0_0.tvRegionalRight.getId()) {
                                        v5_2 = 0;
                                    }
                                    v1_3.m(v2_28, v4_7, v5_2);
                                    return;
                                } else {
                                    this.M();
                                    return;
                                }
                            } else {
                                com.yunke.helper.ui.function.FunctionUiHelper v1_0 = this.requireActivity();
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "requireActivity()");
                                java.util.List v2_7 = this.e;
                                if (v2_7 != null) {
                                    v0_0 = v2_7;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                }
                                androidx.fragment.app.FragmentActivity v0_4 = v0_0.layoutCount.editCount;
                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "binding.layoutCount.editCount");
                                com.yunke.helper.ui.function.FunctionUiHelper.a.t(v1_0, v0_4);
                                return;
                            }
                        } else {
                            com.yunke.helper.ui.function.FunctionUiHelper v1_8 = this.requireActivity();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "requireActivity()");
                            java.util.List v2_60 = this.e;
                            if (v2_60 != null) {
                                v0_0 = v2_60;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            androidx.fragment.app.FragmentActivity v0_2 = v0_0.layoutTime.editTime;
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "binding.layoutTime.editTime");
                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v1_8, v0_2);
                            return;
                        }
                    } else {
                        com.yunke.helper.ui.function.FunctionUiHelper v1_7 = this.requireActivity();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "requireActivity()");
                        java.util.List v2_54 = this.e;
                        if (v2_54 != null) {
                            v0_0 = v2_54;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        androidx.fragment.app.FragmentActivity v0_14 = v0_0.layoutStartIndex.editStartIndexCount;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "binding.layoutStartIndex.editStartIndexCount");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v1_7, v0_14);
                        return;
                    }
                } else {
                    this.E("right");
                    return;
                }
            } else {
                this.E("center");
                return;
            }
        } else {
            this.E("left");
            return;
        }
    }

    public final String y(com.yunke.repository.model.TabItem p6)
    {
        String v0_2;
        if (!com.yunke.helper.o0.e()) {
            StringBuilder v2_5 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_5, "requireContext()");
            String v3_0 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getCurrentWechatId()");
            String v0_1 = com.yunke.util.FunctionalFrequencyUtil.a.h(v2_5, v3_0);
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0_1);
            v2_1.append(" 人");
            v0_2 = v2_1.toString();
        } else {
            v0_2 = "无限制";
        }
        String v6_1 = this.A().b(p6);
        StringBuilder v2_4 = new StringBuilder();
        v2_4.append("今日可用 ");
        v2_4.append(v0_2);
        v2_4.append(" | 累计添加 ");
        v2_4.append(v6_1);
        v2_4.append(" 人");
        return v2_4.toString();
    }
}
