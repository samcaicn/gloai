package com.yunke.helper.ui.function.fragment;
public final class FunctionSendMessageFragment extends com.yunke.view.YunkeBaseFragment implements android.view.View$OnClickListener, com.yunke.helper.ui.function.ActivityButtonClickReceiver {
    public static final int r = 8;
    private com.yunke.helper.ui.databinding.FragmentSendMessageBinding e;
    private final kotlin.Lazy f;
    private com.yunke.helper.ui.function.adapter.SendMessageGridViewAdapter g;
    private String h;
    private final java.util.Map i;
    private final int j;
    private final int k;
    private final int l;
    private final kotlin.Lazy m;
    private final kotlin.Lazy n;
    private final kotlin.Lazy o;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener p;
    private kotlinx.coroutines.Job q;

    static FunctionSendMessageFragment()
    {
        return;
    }

    public FunctionSendMessageFragment()
    {
        com.yunke.helper.ui.function.fragment.c v0_6 = new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$special$$inlined$viewModels$default$1(this);
        this.f = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel), new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$special$$inlined$viewModels$default$2(v0_6), new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$special$$inlined$viewModels$default$3(v0_6, this));
        this.h = "";
        this.i = new java.util.LinkedHashMap();
        this.j = 10000;
        this.k = 1;
        this.l = 2;
        this.m = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$tabUIItems$2(this));
        this.n = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$labelLeftList$2(this));
        this.o = kotlin.LazyKt.lazy(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$labelViewMap$2(this));
        this.p = new com.yunke.helper.ui.function.fragment.c(this);
        return;
    }

    public static final synthetic void A(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, java.util.List p1)
    {
        p0.Z(p1);
        return;
    }

    public static final synthetic void B(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, String p1, long p2)
    {
        p0.a0(p1, p2);
        return;
    }

    public static final synthetic void C(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, String p1)
    {
        p0.h0(p1);
        return;
    }

    private final java.util.List D()
    {
        java.util.Iterator v0_0 = this.g;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData();
        java.util.ArrayList v1_1 = new java.util.ArrayList();
        java.util.Iterator v0_1 = v0_3.iterator();
        while (v0_1.hasNext()) {
            int v3_4;
            Object v2_1 = v0_1.next();
            int v3_2 = ((com.luck.picture.lib.entity.LocalMedia) v2_1).getRealPath();
            if ((v3_2 != 0) && (v3_2.length() != 0)) {
                v3_4 = 0;
            } else {
                v3_4 = 1;
            }
            if (v3_4 == 0) {
                v1_1.add(v2_1);
            }
        }
        return v1_1;
    }

    private final java.util.List F()
    {
        return ((java.util.List) this.n.getValue());
    }

    private final java.util.Map G()
    {
        return ((java.util.Map) this.o.getValue());
    }

    private final boolean I(String p5)
    {
        java.util.Iterator v0_0 = this.g;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
            v0_0 = 0;
        }
        java.util.Iterator v0_3 = v0_0.getData();
        if ((v0_3 == null) || (!v0_3.isEmpty())) {
            java.util.Iterator v0_1 = v0_3.iterator();
            while (v0_1.hasNext()) {
                boolean v2_3 = ((com.luck.picture.lib.entity.LocalMedia) v0_1.next());
                int v3_0 = v2_3.getRealPath();
                if ((v3_0 != 0) && ((v3_0.length() != 0) && (kotlin.jvm.internal.Intrinsics.areEqual(v2_3.getRealPath(), p5)))) {
                    return 1;
                }
            }
            return 0;
        } else {
            return 0;
        }
    }

    private final java.util.List J()
    {
        return ((java.util.List) this.m.getValue());
    }

    private final com.yunke.common.net.entity.TaskMassTextingLocalityEntity K(int p2, String p3, int p4, String p5, int p6, String p7, boolean p8, boolean p9, int p10, int p11, int p12, boolean p13, int p14, boolean p15, int p16)
    {
        com.yunke.common.net.entity.TaskMassTextingLocalityEntity v0_1 = new com.yunke.common.net.entity.TaskMassTextingLocalityEntity();
        v0_1.setType(p2);
        v0_1.setTaskKey(p4);
        v0_1.setCondition(p3);
        v0_1.setIsCondition(p5);
        v0_1.setSearchType(p6);
        v0_1.setContent(p7);
        v0_1.setShield(p8);
        v0_1.setFirstImgAndVideo(p9);
        v0_1.setNumberOfPeoplePerBatch(p10);
        v0_1.setDivideIntoSeveralBatches(p11);
        v0_1.setFirstStart(p12);
        v0_1.setBatch(p13);
        v0_1.setAllNumber(p14);
        v0_1.setHasImgOrVideo(p15);
        v0_1.setEndIndex(p16);
        v0_1.setRefreshTitle(1);
        return v0_1;
    }

    private final com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel L()
    {
        return ((com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel) this.f.getValue());
    }

    private final void P()
    {
        androidx.recyclerview.widget.RecyclerView v0_1 = new com.yunke.helper.ui.function.adapter.SendMessageGridViewAdapter();
        this.g = v0_1;
        v0_1.addChildClickViewIds(new int[] {2131363534, 2131363392}));
        androidx.recyclerview.widget.RecyclerView v0_2 = this.g;
        com.yunke.helper.ui.function.adapter.SendMessageGridViewAdapter v2_0 = 0;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.p);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.e;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.requireContext(), 5));
        androidx.recyclerview.widget.RecyclerView v0_5 = this.e;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rvMaterial;
        com.yunke.helper.ui.function.adapter.SendMessageGridViewAdapter v3_2 = this.g;
        if (v3_2 != null) {
            v2_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
        }
        v0_6.setAdapter(v2_0);
        return;
    }

    private final void Q(com.yunke.repository.model.HomeFunctionItem p6)
    {
        try {
            StringBuilder v0_2 = p6.getTabItem().size();
            int v1_1 = 0;
        } catch (String v6_2) {
            String v6_3 = v6_2.getMessage();
            StringBuilder v0_1 = new StringBuilder();
            v0_1.append("---init--canc---");
            v0_1.append(v6_3);
            com.yunke.util.j.d(v0_1.toString());
            return;
        }
        while (v1_1 < v0_2) {
            this.R(((com.yunke.repository.model.TabItem) p6.getTabItem().get(v1_1)), com.yunke.helper.ui.function.FunctionUiHelper.a.h(String.valueOf(v1_1)));
            v1_1++;
        }
        return;
    }

    private final void R(com.yunke.repository.model.TabItem p20, String p21)
    {
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v1_0;
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v1_7 = p20.getTabText();
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, "群发助手")) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_7, "好友")) {
                v1_0 = "key_message_send_group_cache_setting";
            } else {
                v1_0 = "key_message_send_friend_cache_setting";
            }
        } else {
            v1_0 = "key_group_send_massage_cache";
        }
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v1_1 = com.yunke.helper.ui.function.FunctionUiHelper.a.g(v1_0);
        if (v1_1 == null) {
            return;
        } else {
            String v3_4;
            com.yunke.util.LogUtils.a.c("---创建素材实体并从缓存中恢复文件路径---");
            java.util.LinkedHashMap v8_1 = new java.util.LinkedHashMap();
            String v2_5 = new com.yunke.helper.ui.function.SendMessageMaterialEntity(0, 0, 0, 7, 0);
            String v3_3 = v1_1.getFilePath();
            if (v3_3 == null) {
                v3_4 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                String v5_3 = new java.util.ArrayList();
                String v3_5 = v3_3.iterator();
                while (v3_5.hasNext()) {
                    String v6_6 = v3_5.next();
                    java.util.HashMap v7_7 = ((String) v6_6);
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_7, "it");
                    if ((v7_7.length() > 0) && (new java.io.File(v7_7).exists())) {
                        v5_3.add(v6_6);
                    }
                }
                v3_4 = new java.util.ArrayList(kotlin.collections.CollectionsKt.collectionSizeOrDefault(v5_3, 10));
                String v5_4 = v5_3.iterator();
                while (v5_4.hasNext()) {
                    String v6_5;
                    String v6_2 = ((String) v5_4.next());
                    java.util.HashMap v7_5 = new com.luck.picture.lib.entity.LocalMedia();
                    v7_5.setRealPath(v6_2);
                    v7_5.setPath(v6_2);
                    if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getMessageType(), "图片")) {
                        v6_5 = "video/mp4";
                    } else {
                        v6_5 = "image/jpeg";
                    }
                    v7_5.setMimeType(v6_5);
                    v3_4.add(v7_5);
                }
            }
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v1_1.getMessageType(), "图片")) {
                v2_5.k(v3_4);
                v2_5.j("right");
            } else {
                v2_5.i(v3_4);
                v2_5.j("left");
            }
            boolean v9_6;
            v8_1.put(p21, v2_5);
            String v2_8 = v1_1.getAddCount();
            String v3_0 = "";
            if (v2_8 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_8, "operationCacheEntity.addCount?:\"\"");
                v9_6 = v2_8;
            } else {
                v9_6 = "";
            }
            String v2_11 = kotlin.text.StringsKt.split$default(v9_6, new String[] {"-"}), 0, 0, 6, 0);
            String v5_6 = this.L();
            String v6_12 = v1_1.getMessage();
            if (v6_12 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_12, "operationCacheEntity.message ?: \"\"");
            } else {
                v6_12 = "";
            }
            java.util.HashMap v7_11 = com.yunke.helper.ui.function.FunctionUiHelper.a;
            boolean v9_7 = v1_1.getLabelType();
            if (v9_7) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_7, "operationCacheEntity.labelType ?: \"0\"");
            } else {
                v9_7 = "0";
            }
            boolean v9_0 = v7_11.h(v9_7);
            String v11_0 = v1_1.getLabelType();
            if (v11_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_0, "operationCacheEntity.labelType?:\"0\"");
            } else {
                v11_0 = "0";
            }
            java.util.HashMap v7_3 = kotlin.collections.MapsKt.hashMapOf(new kotlin.Pair[] {kotlin.TuplesKt.to(v7_11.h(v11_0), v1_1.getSplit())}));
            String v11_2 = v5_6;
            String v5_0 = v6_12;
            String v6_0 = v9_0;
            boolean v9_1 = v1_1.isFirstPhoto();
            boolean v12_1 = v1_1.getAddStartIndex();
            if (v12_1) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_1, "operationCacheEntity.addStartIndex?:\"0\"");
            } else {
                v12_1 = "0";
            }
            boolean v12_3;
            boolean v12_2 = kotlin.text.StringsKt.toIntOrNull(v12_1);
            if (!v12_2) {
                v12_3 = 0;
            } else {
                v12_3 = v12_2.intValue();
            }
            boolean v12_5 = String.valueOf((v12_3 + 1));
            String v15_0 = v1_1.getIntervalTime();
            if (v15_0 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_0, "operationCacheEntity.intervalTime ?: \"5\"");
            } else {
                v15_0 = "5";
            }
            String v14_2 = "0";
            String v10_0 = v12_5;
            String v16_1;
            boolean v12_6 = v1_1.ismFlag();
            if (v1_1.getmBatch() > 0) {
                v16_1 = v1_1.getmBatch();
            } else {
                v16_1 = 200;
            }
            java.util.List v17_1;
            String v16_2 = String.valueOf(v16_1);
            if (v1_1.getmBatchChange() > 0) {
                v17_1 = v1_1.getmBatchChange();
            } else {
                v17_1 = 15;
            }
            java.util.List v17_2 = String.valueOf(v17_1);
            String v13_3 = ((String) v2_11.get(0));
            if (v13_3 != null) {
                v3_0 = v13_3;
            } else {
            }
            if (v2_11.size() != 1) {
                v14_2 = ((String) v2_11.get(1));
            } else {
            }
            com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v1_5 = v1_1.getmSendList();
            if (v1_5 != null) {
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "operationCacheEntity.getmSendList() ?: emptyList()");
            } else {
                v1_5 = kotlin.collections.CollectionsKt.emptyList();
            }
            v11_2.i(p21, new com.yunke.helper.ui.function.SendMessageTabSetting(v5_0, v6_0, v7_3, v8_1, v9_1, v10_0, v15_0, v12_6, v16_2, v17_2, v3_0, v14_2, v1_5));
            return;
        }
    }

    private static final void S(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p11, String p12)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "this$0");
        String v0_1 = com.yunke.util.LogUtils.a;
        String v1_8 = new StringBuilder();
        v1_8.append("---count---");
        v1_8.append(p12);
        v0_1.c(v1_8.toString());
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v2_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p12, "发送所有好友")) {
            String v1_2 = p11.e;
            if (v1_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_2 = 0;
            }
            v1_2.tvSendingRangeLeft.setText("群发范围");
            String v1_4 = p11.e;
            if (v1_4 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_4 = 0;
            }
            v1_4.clSendingRangeParent.setVisibility(0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p12, "count");
            String v12_2 = p12.substring(0, kotlin.text.StringsKt.indexOf$default(p12, "-", 0, 0, 6, 0));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_2, "this as java.lang.String…ing(startIndex, endIndex)");
            String v1_11 = new StringBuilder();
            v1_11.append("--substring--");
            v1_11.append(v12_2);
            v0_1.c(v1_11.toString());
            String v0_2 = p11.e;
            if (v0_2 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_2 = 0;
            }
            v0_2.editSendingRangeLeft.setText(v12_2);
            android.widget.EditText v11_1 = p11.e;
            if (v11_1 != null) {
                v2_0 = v11_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            android.widget.EditText v11_2 = v2_0.editSendingRangeRight;
            String v12_5 = p12.substring((kotlin.text.StringsKt.indexOf$default(p12, "-", 0, 0, 6, 0) + 1));
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v12_5, "this as java.lang.String).substring(startIndex)");
            v11_2.setText(v12_5);
            return;
        } else {
            String v12_6 = p11.e;
            if (v12_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v12_6 = 0;
            }
            v12_6.clSendingRangeParent.setVisibility(8);
            android.widget.EditText v11_3 = p11.e;
            if (v11_3 != null) {
                v2_0 = v11_3;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            }
            v2_0.tvSendingRangeLeft.setText("所有好友");
            return;
        }
    }

    private static final void T(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p10, com.chad.library.adapter.base.BaseQuickAdapter p11, android.view.View p12, int p13)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p10, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p11, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p12, "view");
        String v2 = 0;
        if (p12.getId() != 2131363534) {
            if (p12.getId() == 2131363392) {
                boolean v11_10 = p10.g;
                if (!v11_10) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                    v11_10 = 0;
                }
                boolean v11_14 = ((com.luck.picture.lib.entity.LocalMedia) v11_10.getData().get(p13)).getRealPath();
                int v0_4 = new StringBuilder();
                v0_4.append("path: ");
                v0_4.append(v11_14);
                com.yunke.util.LogUtils.a.c(v0_4.toString());
                if (!android.text.TextUtils.isEmpty(v11_14)) {
                    new com.lxj.xpopup.XPopup$Builder(p10.requireContext()).e0(1).u(((android.widget.ImageView) p12), v11_14, new com.lxj.xpopup.util.e(2131231034)).b0(0).d0(android.graphics.Color.parseColor("#000000")).P();
                } else {
                    java.util.ArrayList v6_1 = new java.util.ArrayList();
                    boolean v11_19 = p10.g;
                    if (!v11_19) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                        v11_19 = 0;
                    }
                    if (v11_19.getData().size() > 1) {
                        boolean v11_23 = p10.g;
                        if (!v11_23) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                            v11_23 = 0;
                        }
                        v6_1.addAll(v11_23.getData());
                        v6_1.remove((v6_1.size() - 1));
                    }
                    androidx.fragment.app.FragmentActivity v4 = p10.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "requireActivity()");
                    boolean v11_28 = p10.e;
                    if (!v11_28) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v11_28 = 0;
                    }
                    boolean v7 = v11_28.tvMaterialLeft.isSelected();
                    boolean v11_1 = p10.e;
                    if (!v11_1) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v11_1 = 0;
                    }
                    boolean v11_4;
                    if (!v11_1.tvMaterialLeft.isSelected()) {
                        v11_4 = p10.l;
                    } else {
                        v11_4 = p10.k;
                    }
                    int v8 = v11_4;
                    boolean v11_6 = p10.L().d(p10.h);
                    if (v11_6) {
                        v2 = v11_6.getTabText();
                    }
                    com.yunke.helper.ui.function.FunctionUiHelper.a.e(v4, p10, v6_1, v7, v8, Boolean.valueOf(kotlin.jvm.internal.Intrinsics.areEqual(v2, "群发助手")));
                    return;
                }
            }
            return;
        } else {
            com.lxj.xpopup.core.ImageViewerPopupView v10_1 = p10.g;
            if (v10_1 != null) {
                v2 = v10_1;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
            }
            v2.removeAt(p13);
            return;
        }
    }

    private final void U(java.util.Map p19)
    {
        java.util.List v1_6 = ((com.yunke.helper.ui.function.SendMessageTabSetting) this.L().h(this.h));
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v2_1 = this.L();
        String v3 = this.h;
        String v5_0 = this.e;
        if (v5_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_0 = 0;
        }
        String v5_4 = v5_0.layoutComment.etCommentMessage.getText().toString();
        boolean v9_1 = this.e;
        if (!v9_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_1 = 0;
        }
        boolean v9_3 = v9_1.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_3, "binding.layoutLabel.clLabelCenter");
        String v10_2 = this.e;
        if (v10_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_2 = 0;
        }
        String v10_4 = v10_2.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "binding.layoutLabel.clLabelRight");
        java.util.Map v8_2 = com.yunke.helper.ui.function.FunctionUiHelper.a.j(v9_3, v10_4);
        boolean v9_5 = kotlin.collections.MapsKt.toMutableMap(this.i);
        String v10_5 = this.e;
        if (v10_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v10_5 = 0;
        }
        String v10_8 = v10_5.layoutFirst.swFirstBtn.m();
        String v11_2 = this.e;
        if (v11_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_2 = 0;
        }
        String v11_5 = v11_2.editStartIndexCount.getText().toString();
        boolean v12_1 = this.e;
        if (!v12_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v12_1 = 0;
        }
        boolean v12_4 = v12_1.editTime.getText().toString();
        String v13_1 = this.e;
        if (v13_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v13_1 = 0;
        }
        String v13_3 = v13_1.swSendCount.m();
        String v14_1 = this.e;
        if (v14_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v14_1 = 0;
        }
        String v14_4 = v14_1.editBatchCount.getText().toString();
        String v15_1 = this.e;
        if (v15_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v15_1 = 0;
        }
        String v15_4 = v15_1.editBatchCountCount.getText().toString();
        String v6_3 = this.e;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        String v6_1 = v6_3.editSendingRangeLeft.getText().toString();
        java.util.List v17_0 = v1_6;
        java.util.List v1_0 = this.e;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        java.util.List v1_3;
        String v16 = v1_0.editSendingRangeRight.getText().toString();
        if (v17_0 == null) {
            v1_3 = kotlin.collections.CollectionsKt.emptyList();
        } else {
            v1_3 = v17_0.x();
            if (v1_3 == null) {
            }
        }
        v2_1.i(v3, new com.yunke.helper.ui.function.SendMessageTabSetting(v5_4, v8_2, v9_5, p19, v10_8, v11_5, v12_4, v13_3, v14_4, v15_4, v6_1, v16, v1_3));
        return;
    }

    private final void V(String p9)
    {
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v0_2;
        com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel v0_6 = ((com.yunke.helper.ui.function.SendMessageTabSetting) this.L().h(this.h));
        if (v0_6 == null) {
            v0_2 = new java.util.LinkedHashMap();
        } else {
            v0_2 = v0_6.v();
            if (v0_2 == null) {
            }
        }
        com.yunke.helper.ui.function.SendMessageMaterialEntity v1_2 = ((com.yunke.helper.ui.function.SendMessageMaterialEntity) v0_2.get(this.h));
        if (v1_2 == null) {
            v1_2 = new com.yunke.helper.ui.function.SendMessageMaterialEntity(0, 0, 0, 7, 0);
        }
        String v2_2 = this.e;
        if (v2_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_2 = 0;
        }
        if (!v2_2.tvMaterialLeft.isSelected()) {
            v1_2.k(this.D());
        } else {
            v1_2.i(this.D());
        }
        v0_2.put(this.h, v1_2);
        this.U(v0_2);
        this.i.clear();
        this.L().j(p9);
        return;
    }

    private final void W(String p2, java.util.List p3, boolean p4, String p5, String p6, String p7, int p8, int p9, boolean p10, String p11, String p12)
    {
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(p2);
        v0_1.setFilePath(p3);
        v0_1.setFirstPhoto(p4);
        v0_1.setMessageType(p12);
        com.yunke.util.LogUtils v2_1 = this.e;
        String v3_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        com.yunke.util.LogUtils v2_3 = v2_1.editTime.getText();
        if (v2_3 == null) {
            v3_1 = "5";
        } else {
            com.yunke.util.LogUtils v2_4 = v2_3.toString();
            if (v2_4 == null) {
            } else {
                if (v2_4.length() > 0) {
                    v3_1 = v2_4;
                }
                if (v3_1 == null) {
                }
            }
        }
        v0_1.setIntervalTime(v3_1);
        v0_1.setAddStartIndex(p5);
        v0_1.setLabelType(p6);
        v0_1.setAddCount(p11);
        v0_1.setmFlag(p10);
        v0_1.setmBatch(p8);
        v0_1.setmBatchChange(p9);
        v0_1.setSplit(p7);
        com.yunke.util.LogUtils v2_6 = com.yunke.common.utils.b0.h("key_group_send_massage_cache", "");
        StringBuilder v4_3 = new java.util.HashMap();
        if (!android.text.TextUtils.isEmpty(v2_6)) {
            com.yunke.util.LogUtils v2_7 = new com.google.gson.Gson().fromJson(v2_6, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$setCache$2().getType());
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_7, "Gson().fromJson(string, …>() {\n            }.type)");
            v4_3 = ((java.util.Map) v2_7);
        }
        v4_3.put("wxz", new com.google.gson.Gson().toJson(v0_1));
        com.yunke.common.utils.b0.s("key_group_send_massage_cache", new com.google.gson.Gson().toJson(v4_3));
        String v3_4 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v4_9 = new StringBuilder();
        v4_9.append("--operationCacheEntity--");
        v4_9.append(v3_4);
        com.yunke.util.LogUtils.a.c(v4_9.toString());
        return;
    }

    private final void X(String p2, String p3, String p4, java.util.List p5, boolean p6, String p7, String p8, String p9, String p10, String p11)
    {
        com.yunke.common.net.entity.OperationCacheEntity v0_1 = new com.yunke.common.net.entity.OperationCacheEntity();
        v0_1.setMessage(p3);
        v0_1.setMessageType(p4);
        v0_1.setFilePath(p5);
        v0_1.setFirstPhoto(p6);
        v0_1.setRemark(p7);
        v0_1.setAddStartIndex(p8);
        v0_1.setIntervalTime(p9);
        v0_1.setLabelType(p10);
        v0_1.setSplit(p11);
        String v4_2 = com.yunke.util.GsonUtils.a.d(v0_1);
        StringBuilder v5_2 = new StringBuilder();
        v5_2.append("--operationCacheEntity--");
        v5_2.append(v4_2);
        com.yunke.util.LogUtils.a.c(v5_2.toString());
        com.yunke.common.utils.b0.s(p2, new com.google.gson.Gson().toJson(v0_1));
        return;
    }

    private final void Z(java.util.List p12)
    {
        com.yunke.service.FilesCopyService$Companion v0_1;
        com.yunke.service.FilesCopyService$Companion v0_9 = this.L().d(this.h);
        android.content.Context v1_0 = 0;
        if (v0_9 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Integer.valueOf(v0_9.getIntentType());
        }
        String v2_0 = this.e;
        if (v2_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_0 = 0;
        }
        String v2_4 = v2_0.layoutComment.etCommentMessage.getText().toString();
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$settingTask$2 v4_5 = (v2_4.length() - 1);
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v7_1 = 0;
        androidx.constraintlayout.widget.ConstraintLayout v8_3 = 0;
        while (v7_1 <= v4_5) {
            String v9_0;
            if (v8_3 != null) {
                v9_0 = v4_5;
            } else {
                v9_0 = v7_1;
            }
            String v9_3;
            if (kotlin.jvm.internal.Intrinsics.compare(v2_4.charAt(v9_0), 32) > 0) {
                v9_3 = 0;
            } else {
                v9_3 = 1;
            }
            if (v8_3 != null) {
                if (v9_3 == null) {
                    break;
                }
                v4_5--;
            } else {
                if (v9_3 != null) {
                    v7_1++;
                } else {
                    v8_3 = 1;
                }
            }
        }
        String v2_6 = v2_4.subSequence(v7_1, (v4_5 + 1)).toString();
        if (((v0_1 != null) && (v0_1.intValue() == 5)) || ((v2_6.length() != 0) || (!this.D().isEmpty()))) {
            String v5_13;
            String v5_12 = this.L().d(this.h);
            if (v5_12 == null) {
                v5_13 = 0;
            } else {
                v5_13 = v5_12.getTabText();
            }
            if ((!kotlin.jvm.internal.Intrinsics.areEqual(v5_13, "群发助手")) || (!kotlin.text.StringsKt.startsWith$default(v2_6, "http", 0, 2, 0))) {
                String v5_17 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                String v6_1 = this.e;
                if (v6_1 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v6_1 = 0;
                }
                String v6_3 = v6_1.layoutLabel.clLabelCenter;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "binding.layoutLabel.clLabelCenter");
                androidx.constraintlayout.widget.ConstraintLayout v8_4 = this.e;
                if (v8_4 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_4 = 0;
                }
                androidx.constraintlayout.widget.ConstraintLayout v8_6 = v8_4.layoutLabel.clLabelRight;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_6, "binding.layoutLabel.clLabelRight");
                String v6_4 = v5_17.i(v6_3, v8_6);
                androidx.constraintlayout.widget.ConstraintLayout v8_0 = this.e;
                if (v8_0 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v8_0 = 0;
                }
                androidx.constraintlayout.widget.ConstraintLayout v8_2 = v8_0.layoutLabel.clLabelCenter;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v8_2, "binding.layoutLabel.clLabelCenter");
                com.yunke.helper.ui.databinding.FragmentSendMessageBinding v7_0 = this.e;
                if (v7_0 != null) {
                    v1_0 = v7_0;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                android.content.Context v1_5;
                android.content.Context v1_2 = v1_0.layoutLabel.clLabelRight;
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutLabel.clLabelRight");
                android.content.Context v1_3 = v5_17.j(v8_2, v1_2);
                if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v6_4)) {
                    v1_5 = ((String) this.i.get(v1_3));
                } else {
                    v1_5 = "";
                }
                if ((kotlin.jvm.internal.Intrinsics.areEqual("0", v6_4)) || (!android.text.TextUtils.isEmpty(v1_5))) {
                    if ((v0_1 == null) || (v0_1.intValue() != 5)) {
                        if (this.D().isEmpty()) {
                            this.f0(v2_6, p12);
                            return;
                        } else {
                            android.content.Context v1_7 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "requireContext()");
                            java.util.ArrayList v3_4 = this.D();
                            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$settingTask$2 v4_1 = new java.util.ArrayList();
                            java.util.ArrayList v3_5 = v3_4.iterator();
                            while (v3_5.hasNext()) {
                                String v5_5 = ((com.luck.picture.lib.entity.LocalMedia) v3_5.next()).getRealPath();
                                if (v5_5 != null) {
                                    v4_1.add(v5_5);
                                }
                            }
                            com.yunke.service.FilesCopyService.e.d(v1_7, new java.util.ArrayList(v4_1), new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$settingTask$2(this, v2_6, p12));
                            return;
                        }
                    } else {
                        this.f0(v2_6, p12);
                        return;
                    }
                } else {
                    com.yunke.common.util.a.b(this.requireContext(), "请设置标签内容");
                    return;
                }
            } else {
                com.yunke.common.util.a.b(this.requireContext(), "不支持链接类型");
                return;
            }
        } else {
            com.yunke.common.util.a.b(this.requireContext(), "请设置发送内容");
            return;
        }
    }

    private final void a0(String p11, long p12)
    {
        if ((this.getView() != null) && (this.isAdded())) {
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$2 v0_7 = this.q;
            if (v0_7 != null) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_7, 0, 1, 0);
            }
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$2 v0_1 = this.getViewLifecycleOwner();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "viewLifecycleOwner");
            this.q = kotlinx.coroutines.BuildersKt.launch$default(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(v0_1), 0, 0, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$2(p12, this, p11, 0), 3, 0);
            return;
        } else {
            int v3_2 = this.q;
            if (v3_2 != 0) {
                kotlinx.coroutines.Job$DefaultImpls.cancel$default(v3_2, 0, 1, 0);
            }
            int v6_2 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this);
            int v7_1 = new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$showToast$1;
            v7_1(p12, this, p11, 0);
            this.q = kotlinx.coroutines.BuildersKt.launch$default(v6_2, 0, 0, v7_1, 3, 0);
            return;
        }
    }

    static synthetic void b0(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, String p1, long p2, int p4, Object p5)
    {
        if ((p4 & 2) != 0) {
            p2 = 1000;
        }
        p0.a0(p1, p2);
        return;
    }

    private final void h0(String p23)
    {
        Boolean v6_1;
        com.yunke.repository.model.FunctionUiModelKt.updateUIState(this.J(), p23);
        android.widget.TextView v2_2 = ((com.yunke.repository.model.TabItem) this.L().g().getValue());
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v5 = 0;
        if (v2_2 == null) {
            v6_1 = 0;
        } else {
            Boolean v6_0 = v2_2.getTabText();
            if (v6_0 == null) {
            } else {
                v6_1 = Boolean.valueOf(kotlin.text.StringsKt.contains$default(v6_0, "群聊", 0, 2, 0));
            }
        }
        android.widget.TextView v7_18 = this.e;
        if (v7_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_18 = 0;
        }
        android.widget.ImageView v11_18;
        android.widget.TextView v7_20 = v7_18.layoutComment.notGroup;
        Boolean v10_0 = 1;
        if (v2_2 == null) {
            v11_18 = 0;
        } else {
            android.widget.ImageView v11_16 = v2_2.getTabText();
            if ((v11_16 == null) || (kotlin.text.StringsKt.contains$default(v11_16, "群", 0, 2, 0) != 1)) {
            } else {
                v11_18 = 8;
            }
        }
        v7_20.setVisibility(v11_18);
        android.widget.TextView v7_21 = this.e;
        if (v7_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_21 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v12_3;
        android.widget.TextView v7_23 = v7_21.layoutLabel.tvLabelContent;
        android.widget.ImageView v11_19 = Boolean.TRUE;
        String v13_0 = "群组";
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, v11_19)) {
            v12_3 = "好友标签";
        } else {
            v12_3 = "群组";
        }
        android.widget.TextView v2_28;
        com.yunke.helper.ui.function.FunctionUiHelper v14_7 = new StringBuilder();
        v14_7.append("点击设置");
        v14_7.append(v12_3);
        v7_23.setHint(v14_7.toString());
        if (v2_2 == null) {
            v2_28 = 0;
        } else {
            android.widget.TextView v2_26 = v2_2.getTabText();
            if ((v2_26 == null) || (kotlin.text.StringsKt.contains$default(v2_26, "群发助手", 0, 2, 0) != 1)) {
            } else {
                v2_28 = 1;
            }
        }
        android.widget.TextView v7_29 = this.e;
        if (v7_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_29 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v12_5;
        if (v2_28 == null) {
            v12_5 = 8;
        } else {
            v12_5 = 0;
        }
        v7_29.tvStartIndexHint.setVisibility(v12_5);
        android.widget.TextView v7_31 = this.e;
        if (v7_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_31 = 0;
        }
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v12_6;
        if (v2_28 == null) {
            v12_6 = 8;
        } else {
            v12_6 = 0;
        }
        v7_31.clSendCount.setVisibility(v12_6);
        android.widget.TextView v7_33 = this.e;
        if (v7_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_33 = 0;
        }
        android.widget.TextView v2_1;
        android.widget.TextView v7_35 = v7_33.layoutComment.etCommentMessage;
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v12_0 = "";
        if (v2_28 == null) {
            v2_1 = "、链接";
        } else {
            v2_1 = "";
        }
        com.yunke.helper.ui.function.FunctionUiHelper v14_1 = new StringBuilder();
        v14_1.append("填写消息内容、支持文本、表情");
        v14_1.append(v2_1);
        v7_35.setHint(v14_1.toString());
        android.widget.TextView v2_4 = this.e;
        if (v2_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_4 = 0;
        }
        android.widget.TextView v2_5 = v2_4.tvStartIndexRight;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(v6_1, v11_19)) {
            v13_0 = "好友";
        }
        String v13_1;
        android.widget.TextView v7_2 = new StringBuilder();
        v7_2.append("个");
        v7_2.append(v13_0);
        v7_2.append("开始发送");
        v2_5.setText(v7_2.toString());
        android.widget.TextView v2_8 = ((com.yunke.helper.ui.function.SendMessageTabSetting) this.L().h(p23));
        android.widget.TextView v7_4 = com.yunke.util.LogUtils.a;
        android.widget.ImageView v11_2 = com.yunke.util.GsonUtils.a;
        if (v2_8 == null) {
            v13_1 = 0;
        } else {
            v13_1 = v2_8.t();
        }
        String v13_4;
        String v13_2 = v11_2.d(v13_1);
        com.yunke.helper.ui.function.FunctionUiHelper v14_3 = new StringBuilder();
        v14_3.append("---it?.labelMap---");
        v14_3.append(v13_2);
        v7_4.c(v14_3.toString());
        if (v2_8 == null) {
            v13_4 = 0;
        } else {
            v13_4 = v2_8.x();
        }
        android.widget.TextView v7_5;
        android.widget.ImageView v11_3 = v11_2.d(v13_4);
        String v13_6 = new StringBuilder();
        v13_6.append("---it。sendList---");
        v13_6.append(v11_3);
        v7_4.c(v13_6.toString());
        if (v2_8 == null) {
            v7_5 = "left";
        } else {
            v7_5 = v2_8.u();
            if (v7_5 == null) {
            }
        }
        String v13_7;
        android.widget.ImageView v11_5 = this.i;
        if (v2_8 == null) {
            v13_7 = kotlin.collections.MapsKt.emptyMap();
        } else {
            v13_7 = v2_8.t();
            if (v13_7 == null) {
            }
        }
        v11_5.putAll(v13_7);
        com.yunke.helper.ui.function.FunctionUiHelper v14_5 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        android.widget.ImageView v11_6 = this.G();
        String v13_8 = this.e;
        if (v13_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v13_8 = 0;
        }
        v14_5.n(v11_6, v7_5, v13_8.layoutLabel.tvLabelContent, this.i);
        android.widget.TextView v7_6 = this.e;
        if (v7_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_6 = 0;
        }
        android.widget.ImageView v11_7;
        android.widget.TextView v7_8 = v7_6.layoutComment.etCommentMessage;
        if (v2_8 == null) {
            v11_7 = 0;
        } else {
            v11_7 = v2_8.r();
        }
        v7_8.setText(v11_7);
        android.widget.TextView v7_10 = this.e;
        if (v7_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_10 = 0;
        }
        android.widget.ImageView v11_10;
        android.widget.TextView v7_12 = v7_10.layoutComment.tvNot;
        if (v2_8 == null) {
            v11_10 = 0;
        } else {
            android.widget.ImageView v11_8 = v2_8.r();
            if ((v11_8 == null) || (kotlin.text.StringsKt.contains$default(v11_8, "{备注}", 0, 2, 0) != 1)) {
            } else {
                v11_10 = 1;
            }
        }
        v7_12.setSelected(v11_10);
        android.widget.TextView v7_13 = this.e;
        if (v7_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_13 = 0;
        }
        String v3_2;
        android.widget.TextView v7_15 = v7_13.layoutComment.tvLoveNot;
        if (v2_8 == null) {
            v3_2 = 0;
        } else {
            android.widget.ImageView v11_11 = v2_8.r();
            if ((v11_11 == null) || (kotlin.text.StringsKt.contains$default(v11_11, "{特殊备注}", 0, 2, 0) != 1)) {
            } else {
                v3_2 = 1;
            }
        }
        String v3_4;
        v7_15.setSelected(v3_2);
        if (v2_8 == null) {
            v3_4 = 0;
        } else {
            String v3_3 = v2_8.v();
            if (v3_3 == null) {
            } else {
                v3_4 = ((com.yunke.helper.ui.function.SendMessageMaterialEntity) v3_3.get(p23));
            }
        }
        android.widget.TextView v7_16;
        if (v3_4 == null) {
            v7_16 = 0;
        } else {
            v7_16 = v3_4.g();
        }
        android.widget.TextView v7_17 = kotlin.jvm.internal.Intrinsics.areEqual(v7_16, "right");
        android.widget.ImageView v11_13 = (v7_17 ^ 1);
        String v13_13 = this.e;
        if (v13_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v13_13 = 0;
        }
        String v13_15 = kotlin.collections.CollectionsKt.listOf(v13_13.tvMaterialLeft);
        android.widget.TextView v15_3 = this.e;
        if (v15_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v15_3 = 0;
        }
        android.widget.TextView v15_4 = v15_3.ivMaterialLeft;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_4, "binding.ivMaterialLeft");
        v14_5.m(v13_15, v15_4, v11_13);
        android.widget.TextView v4_2 = this.e;
        if (v4_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_2 = 0;
        }
        android.widget.TextView v4_4 = kotlin.collections.CollectionsKt.listOf(v4_2.tvMaterialRight);
        android.widget.ImageView v11_14 = this.e;
        if (v11_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v11_14 = 0;
        }
        android.widget.ImageView v11_15 = v11_14.ivMaterialRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v11_15, "binding.ivMaterialRight");
        v14_5.m(v4_4, v11_15, v7_17);
        android.widget.TextView v4_6 = new java.util.ArrayList();
        if (v7_17 != null) {
            String v3_6;
            if (v3_4 == null) {
                v3_6 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v3_6 = v3_4.h();
                if (v3_6 == null) {
                }
            }
            v4_6.addAll(v3_6);
        } else {
            String v3_7;
            if (v3_4 == null) {
                v3_7 = kotlin.collections.CollectionsKt.emptyList();
            } else {
                v3_7 = v3_4.f();
                if (v3_7 == null) {
                }
            }
            v4_6.addAll(v3_7);
        }
        String v3_9 = new com.luck.picture.lib.entity.LocalMedia();
        v3_9.setRealPath("");
        v4_6.add(v3_9);
        String v3_10 = this.g;
        if (v3_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
            v3_10 = 0;
        }
        v3_10.setNewInstance(v4_6);
        String v3_12 = this.e;
        if (v3_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_12 = 0;
        }
        android.widget.TextView v4_7;
        String v3_14 = v3_12.layoutFirst.swFirstBtn;
        if (v2_8 == null) {
            v4_7 = 0;
        } else {
            v4_7 = v2_8.s();
        }
        v3_14.setChecked(v4_7);
        String v3_15 = this.e;
        if (v3_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_15 = 0;
        }
        android.widget.TextView v4_8;
        String v3_16 = v3_15.editStartIndexCount;
        if (v2_8 == null) {
            v4_8 = "1";
        } else {
            v4_8 = v2_8.A();
            if (v4_8 == null) {
            }
        }
        v3_16.setText(v4_8);
        String v3_17 = this.e;
        if (v3_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_17 = 0;
        }
        android.widget.TextView v4_9;
        String v3_18 = v3_17.editTime;
        if (v2_8 == null) {
            v4_9 = "5";
        } else {
            v4_9 = v2_8.B();
            if (v4_9 == null) {
            }
        }
        v3_18.setText(v4_9);
        if (v2_8 != null) {
            v10_0 = v2_8.w();
        }
        String v3_19 = this.e;
        if (v3_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_19 = 0;
        }
        v3_19.swSendCount.setChecked(v10_0);
        String v3_21 = this.e;
        if (v3_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_21 = 0;
        }
        android.widget.TextView v4_10;
        String v3_22 = v3_21.editBatchCount;
        if (v2_8 == null) {
            v4_10 = "200";
        } else {
            v4_10 = v2_8.p();
            if (v4_10 == null) {
            }
        }
        v3_22.setText(v4_10);
        String v3_23 = this.e;
        if (v3_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_23 = 0;
        }
        android.widget.TextView v4_11;
        String v3_24 = v3_23.editBatchCountCount;
        if (v2_8 == null) {
            v4_11 = "15";
        } else {
            v4_11 = v2_8.q();
            if (v4_11 == null) {
            }
        }
        v3_24.setText(v4_11);
        String v3_25 = this.e;
        if (v3_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_25 = 0;
        }
        android.widget.TextView v4_12;
        if (v10_0 == null) {
            v4_12 = 0;
        } else {
            v4_12 = 8;
        }
        v3_25.clSendingRange.setVisibility(v4_12);
        String v3_27 = this.e;
        if (v3_27 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_27 = 0;
        }
        android.widget.TextView v4_13;
        String v3_28 = v3_27.editSendingRangeLeft;
        if (v2_8 == null) {
            v4_13 = "";
        } else {
            v4_13 = v2_8.y();
            if (v4_13 == null) {
            }
        }
        v3_28.setText(v4_13);
        String v3_29 = this.e;
        if (v3_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_29 = 0;
        }
        android.widget.TextView v4_14;
        String v3_30 = v3_29.editSendingRangeRight;
        if (v2_8 == null) {
            v4_14 = "";
        } else {
            v4_14 = v2_8.z();
            if (v4_14 == null) {
            }
        }
        v3_30.setText(v4_14);
        String v3_31 = this.e;
        if (v3_31 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_31 = 0;
        }
        android.widget.TextView v4_15;
        String v3_32 = v3_31.clSendingRangeParent;
        if (v2_8 == null) {
            v4_15 = 0;
        } else {
            v4_15 = v2_8.y();
        }
        if ((v4_15 != null) && (v4_15.length() != 0)) {
            android.widget.TextView v4_17 = 0;
        } else {
            v4_17 = 8;
        }
        v3_32.setVisibility(v4_17);
        String v3_33 = this.e;
        if (v3_33 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_33 = 0;
        }
        android.widget.TextView v4_18;
        String v3_34 = v3_33.tvSendingRangeLeft;
        if (v2_8 == null) {
            v4_18 = 0;
        } else {
            v4_18 = v2_8.y();
        }
        if ((v4_18 != null) && (v4_18.length() != 0)) {
            android.widget.TextView v4_20 = "群发范围";
        } else {
            v4_20 = "全部好友";
        }
        v3_34.setText(v4_20);
        this.Y(v10_0);
        String v3_35 = this.e;
        if (v3_35 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_35 = 0;
        }
        android.widget.TextView v4_21;
        String v3_37 = v3_35.layoutBottom.tvResume;
        if (v2_8 == null) {
            v4_21 = 0;
        } else {
            v4_21 = v2_8.x();
        }
        if ((v4_21 != null) && (!v4_21.isEmpty())) {
            android.widget.TextView v4_23 = 0;
        } else {
            v4_23 = 8;
        }
        v3_37.setVisibility(v4_23);
        String v3_38 = this.e;
        if (v3_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_38 = 0;
        }
        android.widget.TextView v2_10;
        String v3_40 = v3_38.layoutBottom.tvBtn;
        if (v2_8 == null) {
            v2_10 = 0;
        } else {
            v2_10 = v2_8.x();
        }
        if ((v2_10 != null) && (!v2_10.isEmpty())) {
            android.widget.TextView v2_12 = 2131233005;
        } else {
            v2_12 = 2131232962;
        }
        android.widget.TextView v2_15;
        v3_40.setBackgroundResource(v2_12);
        com.yunke.repository.model.TabItem v1_1 = this.L().d(p23);
        android.widget.TextView v2_14 = this.getActivity();
        if (!(v2_14 instanceof com.yunke.helper.ui.function.FunctionActivity)) {
            v2_15 = 0;
        } else {
            v2_15 = ((com.yunke.helper.ui.function.FunctionActivity) v2_14);
        }
        if (v2_15 != null) {
            String v3_42;
            if (v1_1 == null) {
                v3_42 = "";
            } else {
                v3_42 = v1_1.getTopText();
                if (v3_42 == null) {
                }
            }
            if (v1_1 != null) {
                android.widget.TextView v4_24 = v1_1.getTopTextHint();
                if (v4_24 != null) {
                    v12_0 = v4_24;
                }
            }
            v2_15.M(v3_42, v12_0);
        }
        android.widget.TextView v2_16 = this.e;
        if (v2_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_16 = 0;
        }
        android.widget.TextView v15_5 = v2_16.layoutLabel.tvLeftTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_5, "binding.layoutLabel.tvLeftTop");
        android.widget.TextView v2_19 = this.e;
        if (v2_19 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_19 = 0;
        }
        android.widget.TextView v2_21 = v2_19.layoutLabel.tvLeftBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_21, "binding.layoutLabel.tvLeftBottom");
        String v3_44 = this.e;
        if (v3_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_44 = 0;
        }
        String v3_46 = v3_44.layoutLabel.tvCenterTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_46, "binding.layoutLabel.tvCenterTop");
        android.widget.TextView v4_26 = this.e;
        if (v4_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_26 = 0;
        }
        android.widget.TextView v4_28 = v4_26.layoutLabel.tvCenterBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_28, "binding.layoutLabel.tvCenterBottom");
        android.widget.TextView v7_25 = this.e;
        if (v7_25 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_25 = 0;
        }
        android.widget.TextView v7_27 = v7_25.layoutLabel.tvRightTop;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_27, "binding.layoutLabel.tvRightTop");
        android.widget.TextView v9_2 = this.e;
        if (v9_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v9_2 = 0;
        }
        android.widget.TextView v9_4 = v9_2.layoutLabel.tvRightBottom;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_4, "binding.layoutLabel.tvRightBottom");
        v14_5.w(v15_5, v2_21, v3_46, v4_28, v7_27, v9_4, kotlin.jvm.internal.Intrinsics.areEqual(v6_1, Boolean.FALSE));
        android.widget.TextView v2_22 = this.e;
        if (v2_22 != null) {
            v5 = v2_22;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5.layoutTab.tvTabCount.setText(this.E(v1_1));
        this.M(v1_1);
        return;
    }

    public static synthetic void p(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, String p1)
    {
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.S(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.T(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.helper.ui.databinding.FragmentSendMessageBinding r(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.e;
    }

    public static final synthetic String s(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List t(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.F();
    }

    public static final synthetic java.util.Map u(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.i;
    }

    public static final synthetic int v(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.helper.ui.function.viewModel.FunctionSendMessageViewModel w(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0)
    {
        return p0.L();
    }

    public static final synthetic void x(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, com.yunke.repository.model.HomeFunctionItem p1)
    {
        p0.Q(p1);
        return;
    }

    public static final synthetic void y(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, com.yunke.repository.model.TabItem p1, String p2)
    {
        p0.R(p1, p2);
        return;
    }

    public static final synthetic void z(com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment p0, String p1)
    {
        p0.h = p1;
        return;
    }

    public final String E(com.yunke.repository.model.TabItem p6)
    {
        if (p6 != null) {
            String v0_2 = p6.getTabText();
            if ((v0_2 != null) && (kotlin.text.StringsKt.contains$default(v0_2, "群发助手", 0, 2, 0) == 1)) {
                String v6_3 = this.L().b(p6);
                String v0_8 = new StringBuilder();
                v0_8.append("今日可用 无限制 | 累计群发 ");
                v0_8.append(v6_3);
                v0_8.append(" 次");
                return v0_8.toString();
            }
        }
        String v0_4;
        if (!com.yunke.helper.o0.e()) {
            StringBuilder v2_0 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "requireContext()");
            String v3_1 = com.yunke.common.utils.b0.d();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_1, "getCurrentWechatId()");
            String v0_3 = com.yunke.util.FunctionalFrequencyUtil.a.p(v2_0, v3_1);
            StringBuilder v2_2 = new StringBuilder();
            v2_2.append(v0_3);
            v2_2.append(" 条");
            v0_4 = v2_2.toString();
        } else {
            v0_4 = "无限制";
        }
        String v6_1 = this.L().b(p6);
        StringBuilder v2_5 = new StringBuilder();
        v2_5.append("今日可用 ");
        v2_5.append(v0_4);
        v2_5.append(" | 累计群发 ");
        v2_5.append(v6_1);
        v2_5.append(" 条");
        return v2_5.toString();
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener H()
    {
        return this.p;
    }

    public final void M(com.yunke.repository.model.TabItem p9)
    {
        int v1_0;
        String v0_0 = -1;
        if (p9 == null) {
            v1_0 = -1;
        } else {
            v1_0 = p9.getIntentType();
        }
        int v1_1;
        int v2 = 0;
        if (v1_0 <= 0) {
            v1_1 = 0;
        } else {
            v1_1 = 1;
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_0 = this.e;
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v4 = 0;
        if (v3_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_0 = 0;
        }
        int v7_0;
        if (v1_1 == 0) {
            v7_0 = 8;
        } else {
            v7_0 = 0;
        }
        v3_0.clContinue.setVisibility(v7_0);
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = this.e;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        int v7_1;
        if (v1_1 != 0) {
            v7_1 = 8;
        } else {
            v7_1 = 0;
        }
        v3_2.clTab.setVisibility(v7_1);
        androidx.constraintlayout.widget.ConstraintLayout v3_4 = this.e;
        if (v3_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        int v7_2;
        if (v1_1 != 0) {
            v7_2 = 8;
        } else {
            v7_2 = 0;
        }
        v3_4.clComment.setVisibility(v7_2);
        androidx.constraintlayout.widget.ConstraintLayout v3_6 = this.e;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_6 = 0;
        }
        int v7_3;
        if (v1_1 != 0) {
            v7_3 = 8;
        } else {
            v7_3 = 0;
        }
        v3_6.clMaterial.setVisibility(v7_3);
        androidx.constraintlayout.widget.ConstraintLayout v3_8 = this.e;
        if (v3_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_8 = 0;
        }
        if (v1_1 != 0) {
            v2 = 8;
        }
        v3_8.clFirst.setVisibility(v2);
        if (v1_1 != 0) {
            if (p9 != null) {
                v0_0 = p9.getIntentType();
            }
            if (v0_0 == 5) {
                android.widget.TextView v9_2 = this.e;
                if (v9_2 != null) {
                    v4 = v9_2;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v4.tvContinueText.setText("本次任务已选对话消息");
            }
        }
        return;
    }

    public final void N()
    {
        com.yunke.helper.ui.function.FunctionUiHelper v0_0 = this.e;
        android.widget.ImageView v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.layoutLabel.tvLabelContent.setVisibility(8);
        java.util.List v3_0 = this.F();
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v4 = this.e;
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

    public final void O()
    {
        this.L().c().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initLiveData$1(this)));
        this.L().f().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initLiveData$2(this)));
        this.L().e().observe(this, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initLiveData$3(this)));
        return;
    }

    public final void Y(boolean p7)
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.e;
        com.yunke.helper.ui.databinding.FragmentSendMessageBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        int v5_0;
        int v3 = 8;
        if (!p7) {
            v5_0 = 8;
        } else {
            v5_0 = 0;
        }
        v0_0.clBatch.setVisibility(v5_0);
        androidx.constraintlayout.widget.ConstraintLayout v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        int v5_1;
        if (!p7) {
            v5_1 = 8;
        } else {
            v5_1 = 0;
        }
        v0_1.clBatchCount.setVisibility(v5_1);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.e;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        if (!p7) {
            v3 = 0;
        }
        v1.clSendingRange.setVisibility(v3);
        return;
    }

    public final void c0(String p19, String p20, String p21, int p22, int p23, boolean p24, String p25, java.util.List p26)
    {
        int v3_4;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p19, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "labelSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p21, "labelType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p25, "fileType");
        int v2_1 = this.requireActivity();
        String v5_0 = "";
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", p20)) {
            v3_4 = ((String) this.i.get(p21));
        } else {
            v3_4 = "";
        }
        int v9 = (this.D().isEmpty() ^ 1);
        if (kotlin.jvm.internal.Intrinsics.areEqual("1", p20)) {
            v5_0 = ((String) this.i.get(p21));
        }
        if (com.yunke.helper.task.m4.B4(v2_1, 0, 0, p19, v3_4, p23, p20, p22, v9, v5_0, p24, p25, this.D().size(), 1, 0, "", p26)) {
            this.requireActivity().finish();
        }
        return;
    }

    public final void d0(String p27, String p28, String p29, int p30, boolean p31, String p32, java.util.List p33)
    {
        String v11_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p27, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p28, "labelSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p29, "labelType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p32, "fileType");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p28, "1")) {
            v11_0 = "";
        } else {
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2 v2_9 = ((String) this.i.get(p29));
            if (v2_9 == null) {
                v2_9 = "";
            }
            v11_0 = v2_9.toString();
        }
        int v8_1;
        int v17 = 1;
        if ((kotlin.jvm.internal.Intrinsics.areEqual(p28, "0")) || (kotlin.jvm.internal.Intrinsics.areEqual(p28, "1"))) {
            v8_1 = 0;
        } else {
            v8_1 = 1;
        }
        String v13_2;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p28, "1")) {
            v13_2 = "1";
        } else {
            v13_2 = "2";
        }
        int v14_1 = kotlin.jvm.internal.Intrinsics.areEqual(p28, "1");
        androidx.fragment.app.FragmentActivity v1_34 = this.e;
        if (v1_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_34 = 0;
        }
        int v15_1;
        androidx.fragment.app.FragmentActivity v1_38 = kotlin.text.StringsKt.toIntOrNull(v1_34.editSendingRangeLeft.getText().toString());
        if (v1_38 == null) {
            v15_1 = 0;
        } else {
            v15_1 = v1_38.intValue();
        }
        androidx.fragment.app.FragmentActivity v1_41 = this.e;
        if (v1_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_41 = 0;
        }
        int v16;
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2 v2_0 = -1;
        if (!v1_41.swSendCount.m()) {
            androidx.fragment.app.FragmentActivity v1_44 = this.e;
            if (v1_44 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_44 = 0;
            }
            androidx.fragment.app.FragmentActivity v1_49 = kotlin.text.StringsKt.toIntOrNull(v1_44.editSendingRangeRight.getText().toString());
            if (v1_49 == null) {
                v16 = -1;
            } else {
                v16 = v1_49.intValue();
            }
        }
        androidx.fragment.app.FragmentActivity v1_51 = this.e;
        if (v1_51 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_51 = 0;
        }
        androidx.fragment.app.FragmentActivity v1_1;
        if (v1_51.swSendCount.m()) {
            v1_1 = p30;
        } else {
            v1_1 = Math.max(p30, v15_1);
        }
        int v20 = Math.max((v1_1 - 1), 0);
        androidx.fragment.app.FragmentActivity v1_3 = this.e;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        androidx.fragment.app.FragmentActivity v1_8;
        androidx.fragment.app.FragmentActivity v1_7 = kotlin.text.StringsKt.toIntOrNull(v1_3.editBatchCount.getText().toString());
        if (v1_7 == null) {
            v1_8 = 200;
        } else {
            v1_8 = v1_7.intValue();
        }
        int v21 = v1_8;
        androidx.fragment.app.FragmentActivity v1_9 = this.e;
        if (v1_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_9 = 0;
        }
        if (v1_9.swSendCount.m()) {
            androidx.fragment.app.FragmentActivity v1_12 = this.e;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            androidx.fragment.app.FragmentActivity v1_18;
            androidx.fragment.app.FragmentActivity v1_17 = kotlin.text.StringsKt.toIntOrNull(v1_12.editBatchCountCount.getText().toString());
            if (v1_17 == null) {
                v1_18 = 1;
            } else {
                v1_18 = v1_17.intValue();
            }
            v2_0 = (v1_18 * v21);
        }
        int v22 = v2_0;
        if (v21 <= 0) {
            com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.b0(this, "每批次人数必须大于 0", 0, 2, 0);
        }
        androidx.fragment.app.FragmentActivity v1_21 = com.yunke.common.utils.b0.h("key_wechat_friend_label", "");
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2 v2_4 = new StringBuilder();
        v2_4.append("isCondition222===");
        v2_4.append(v1_21);
        com.yunke.util.j.a("群发助手", v2_4.toString());
        if ((v8_1 != 0) && (android.text.TextUtils.isEmpty(v11_0))) {
            v11_0 = String.valueOf(this.i.get(p29));
        }
        androidx.fragment.app.FragmentActivity v1_27;
        java.util.List v3_1 = v11_0;
        if (p27.length() <= 0) {
            v1_27 = 2;
        } else {
            v1_27 = 1;
        }
        String v4_1 = this.e;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_1 = 0;
        }
        String v11_1;
        String v4_5 = kotlin.text.StringsKt.toIntOrNull(v4_1.editBatchCountCount.getText().toString());
        if (v4_5 == null) {
            v11_1 = 1;
        } else {
            v11_1 = v4_5.intValue();
        }
        String v4_7 = this.e;
        if (v4_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v4_7 = 0;
        }
        int v12_0 = v20;
        String v10_1 = v21;
        int v25 = v15_1;
        java.util.List v3_2 = v16;
        String v13_1 = new com.google.gson.Gson().toJson(this.K(v1_27, v3_1, 4, v13_2, v14_1, p27, v8_1, p31, v10_1, v11_1, v12_0, v4_7.swSendCount.m(), v22, (this.D().isEmpty() ^ 1), v16));
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2 v2_12 = new StringBuilder();
        v2_12.append("json");
        v2_12.append(v13_1);
        com.yunke.util.j.a("群发助手", v2_12.toString());
        String v4_14 = this.D();
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2 v2_16 = new java.util.ArrayList();
        String v4_15 = v4_14.iterator();
        while (v4_15.hasNext()) {
            String v5_9 = ((com.luck.picture.lib.entity.LocalMedia) v4_15.next()).getRealPath();
            if (v5_9 != null) {
                v2_16.add(v5_9);
            }
        }
        String v6_6;
        String v4_16 = String.valueOf(v12_0);
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", p28)) {
            v6_6 = String.valueOf(this.i.get(p29));
        } else {
            v6_6 = "";
        }
        int v7_3 = this.e;
        if (v7_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_3 = 0;
        }
        int v7_7 = kotlin.text.StringsKt.toIntOrNull(v7_3.editBatchCountCount.getText().toString());
        if (v7_7 != 0) {
            v17 = v7_7.intValue();
        }
        int v8_0 = v17;
        int v7_8 = this.e;
        if (v7_8 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_8 = 0;
        }
        boolean v9_2 = v7_8.swSendCount.m();
        int v7_11 = new StringBuilder();
        v7_11.append(v25);
        v7_11.append("-");
        v7_11.append(v3_2);
        void v0_3 = this.W(p27, v2_16, p31, v4_16, p28, v6_6, v10_1, v8_0, v9_2, v7_11.toString(), p32);
        com.yunke.helper.script.Script.a.A(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startGroupFriend$2(v13_1, p33, v0_3), "群发助手");
        if (v0_3.isAdded()) {
            v0_3.requireActivity().finish();
        }
        return;
    }

    public final void e0(String p14, String p15, String p16, int p17, int p18, boolean p19, String p20, java.util.List p21)
    {
        androidx.fragment.app.FragmentActivity v0_2;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p14, "message");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p15, "labelSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p16, "labelType");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "fileType");
        String v1_0 = this.requireActivity();
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", p15)) {
            v0_2 = ((String) this.i.get(p16));
        } else {
            v0_2 = "";
        }
        if (com.yunke.helper.task.m4.U3(v1_0, p14, v0_2, p15, p17, (this.D().isEmpty() ^ 1), p18, p19, p20, this.D().size(), 1, 0, p21)) {
            this.requireActivity().finish();
        }
        return;
    }

    public final void f0(String p20, java.util.List p21)
    {
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment v0_0 = this;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p20, "message");
        String v1_34 = this.e;
        String v4_0 = 0;
        if (v1_34 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_34 = 0;
        }
        String v1_13;
        String v1_10 = kotlin.text.StringsKt.toIntOrNull(v1_34.editStartIndexCount.getText().toString());
        androidx.fragment.app.FragmentActivity v5_2 = 0;
        if (v1_10 == null) {
            v1_13 = 0;
        } else {
            v1_13 = v1_10.intValue();
        }
        String v8_6;
        if (v1_13 <= null) {
            v8_6 = 0;
        } else {
            v8_6 = (v1_13 - 1);
        }
        String v1_23 = this.e;
        if (v1_23 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_23 = 0;
        }
        String v1_33 = kotlin.text.StringsKt.toIntOrNull(v1_23.editTime.getText().toString());
        if (v1_33 != null) {
            v5_2 = v1_33.intValue();
        }
        String v10_6 = v5_2;
        String v1_35 = com.yunke.helper.ui.function.FunctionUiHelper.a;
        androidx.fragment.app.FragmentActivity v5_7 = this.e;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_7 = 0;
        }
        androidx.fragment.app.FragmentActivity v5_9 = v5_7.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_9, "binding.layoutLabel.clLabelCenter");
        String v7_4 = this.e;
        if (v7_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_4 = 0;
        }
        String v7_6 = v7_4.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_6, "binding.layoutLabel.clLabelRight");
        androidx.fragment.app.FragmentActivity v5_10 = v1_35.i(v5_9, v7_6);
        String v7_7 = this.e;
        if (v7_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_7 = 0;
        }
        String v7_9 = v7_7.layoutLabel.clLabelCenter;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_9, "binding.layoutLabel.clLabelCenter");
        androidx.fragment.app.FragmentActivity v6_5 = this.e;
        if (v6_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_5 = 0;
        }
        androidx.fragment.app.FragmentActivity v6_7 = v6_5.layoutLabel.clLabelRight;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "binding.layoutLabel.clLabelRight");
        String v1_36 = v1_35.j(v7_9, v6_7);
        androidx.fragment.app.FragmentActivity v6_8 = this.e;
        if (v6_8 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_8 = 0;
        }
        androidx.fragment.app.FragmentActivity v6_1 = v6_8.layoutFirst.swFirstBtn.m();
        String v7_10 = this.e;
        if (v7_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v7_10 = 0;
        }
        String v3_17;
        if (!v7_10.tvMaterialLeft.isSelected()) {
            v3_17 = "视频";
        } else {
            v3_17 = "图片";
        }
        int v9_2;
        String v7_1 = v3_17;
        String v11_0 = "";
        if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v5_10)) {
            v9_2 = ((String) this.i.get(v1_36));
        } else {
            v9_2 = "";
        }
        String v12_1 = this.L().d(this.h);
        if ((v12_1 == null) || (v12_1.getIntentType() != 5)) {
            int v9_3 = v5_10;
            androidx.fragment.app.FragmentActivity v5_0 = v8_6;
            String v12_3 = v10_6;
            String v8_1 = this.L().d(this.h);
            if (v8_1 != null) {
                v4_0 = v8_1.getTabText();
            }
            if (v4_0 != null) {
                String v8_2 = v4_0.hashCode();
                if (v8_2 == 731630) {
                    String v14_0 = v1_36;
                    int v13_2 = v5_0;
                    if (v4_0.equals("好友")) {
                        if ((p21 == null) || (p21.isEmpty())) {
                            String v1_7 = this.D();
                            String v4_2 = new java.util.ArrayList();
                            String v1_8 = v1_7.iterator();
                            while (v1_8.hasNext()) {
                                String v2_8 = ((com.luck.picture.lib.entity.LocalMedia) v1_8.next()).getRealPath();
                                if (v2_8 != null) {
                                    v4_2.add(v2_8);
                                }
                                return;
                            }
                            String v1_9 = String.valueOf(v13_2);
                            String v8_3 = String.valueOf(v12_3);
                            if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v9_3)) {
                                v11_0 = String.valueOf(this.i.get(v14_0));
                            }
                            String v3_0 = v7_1;
                            androidx.fragment.app.FragmentActivity v5_1 = v6_1;
                            this.X("key_message_send_friend_cache_setting", p20, v3_0, v4_2, v5_1, "", v1_9, v8_3, v9_3, v11_0);
                            v0_0 = this;
                            v7_1 = v3_0;
                            v6_1 = v5_1;
                        }
                        v0_0.c0(p20, v9_3, v14_0, v12_3, v13_2, v6_1, v7_1, p21);
                    }
                } else {
                    if (v8_2 == 1045798) {
                        String v14_1 = v1_36;
                        int v13_3 = v5_0;
                        if (v4_0.equals("群聊")) {
                            if ((p21 == null) || (p21.isEmpty())) {
                                String v1_17 = this.D();
                                String v4_5 = new java.util.ArrayList();
                                String v1_18 = v1_17.iterator();
                                while (v1_18.hasNext()) {
                                    String v2_18 = ((com.luck.picture.lib.entity.LocalMedia) v1_18.next()).getRealPath();
                                    if (v2_18 != null) {
                                        v4_5.add(v2_18);
                                    }
                                }
                                String v1_19 = String.valueOf(v13_3);
                                String v8_5 = String.valueOf(v12_3);
                                if (!kotlin.jvm.internal.Intrinsics.areEqual("0", v9_3)) {
                                    v11_0 = String.valueOf(this.i.get(v14_1));
                                }
                                String v3_2 = v7_1;
                                androidx.fragment.app.FragmentActivity v5_4 = v6_1;
                                this.X("key_message_send_group_cache_setting", p20, v3_2, v4_5, v5_4, "", v1_19, v8_5, v9_3, v11_0);
                                v0_0 = this;
                                v7_1 = v3_2;
                                v6_1 = v5_4;
                            }
                            v0_0.e0(p20, v9_3, v14_1, v12_3, v13_3, v6_1, v7_1, p21);
                            return;
                        }
                    } else {
                        if ((v8_2 == 994752047) && (v4_0.equals("群发助手"))) {
                            com.hjq.permissions.g0.a0(this.requireActivity()).q(new String[] {"android.permission.PACKAGE_USAGE_STATS"})).s(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startTask$1(this, p20, v9_3, v1_36, v5_0, v6_1, v7_1, p21));
                            return;
                        }
                    }
                }
            }
        } else {
            String v2_20 = this.L().d(this.h);
            if (v2_20 != null) {
                v4_0 = v2_20.getMsgs();
            }
            if ((v4_0 != null) && (v4_0.length() != 0)) {
                java.util.List v16_1 = ((java.util.List) new com.google.gson.Gson().fromJson(v4_0, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$startTask$json$1().getType()));
                androidx.fragment.app.FragmentActivity v6_3 = this.requireActivity();
                if (kotlin.jvm.internal.Intrinsics.areEqual("1", v5_10)) {
                    v11_0 = ((String) this.i.get(v1_36));
                }
                if (com.yunke.helper.task.m4.v4(v6_3, v9_2, v8_6, v5_10, v10_6, v11_0, "", 1, "", 0, v16_1, 1)) {
                    this.requireActivity().finish();
                    return;
                }
            } else {
                com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment.b0(this, "数据异常", 0, 2, 0);
                return;
            }
        }
        return;
    }

    public final void g0()
    {
        String v3_0;
        String v0_4 = this.L().d(this.h);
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
        this.g0();
        return;
    }

    public void n()
    {
        this.L().extras(this.getArguments());
        this.P();
        this.O();
        this.N();
        android.widget.EditText v0_14 = this.e;
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$4 v1_0 = 0;
        if (v0_14 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_14 = 0;
        }
        v0_14.layoutTab.clCenter.setOnClickListener(this);
        android.widget.EditText v0_29 = this.e;
        if (v0_29 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_29 = 0;
        }
        v0_29.layoutTab.clLeft.setOnClickListener(this);
        android.widget.EditText v0_38 = this.e;
        if (v0_38 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_38 = 0;
        }
        v0_38.layoutTab.clRight.setOnClickListener(this);
        android.widget.EditText v0_41 = this.e;
        if (v0_41 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_41 = 0;
        }
        v0_41.layoutLabel.clLabelLeft.setOnClickListener(this);
        android.widget.EditText v0_44 = this.e;
        if (v0_44 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_44 = 0;
        }
        v0_44.layoutLabel.clLabelCenter.setOnClickListener(this);
        android.widget.EditText v0_47 = this.e;
        if (v0_47 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_47 = 0;
        }
        v0_47.layoutLabel.clLabelRight.setOnClickListener(this);
        android.widget.EditText v0_50 = this.e;
        if (v0_50 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_50 = 0;
        }
        v0_50.layoutLabel.tvLabelContent.setOnClickListener(this);
        android.widget.EditText v0_53 = this.e;
        if (v0_53 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_53 = 0;
        }
        v0_53.tvStartIndexSetting.setOnClickListener(this);
        android.widget.EditText v0_55 = this.e;
        if (v0_55 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_55 = 0;
        }
        v0_55.tvTimeSetting.setOnClickListener(this);
        android.widget.EditText v0_57 = this.e;
        if (v0_57 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_57 = 0;
        }
        v0_57.layoutBottom.clVideo.setOnClickListener(this);
        android.widget.EditText v0_60 = this.e;
        if (v0_60 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_60 = 0;
        }
        v0_60.layoutComment.tvNoteHint.setOnClickListener(this);
        android.widget.EditText v0_63 = this.e;
        if (v0_63 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_63 = 0;
        }
        v0_63.tvMaterialLeft.setOnClickListener(this);
        android.widget.EditText v0_65 = this.e;
        if (v0_65 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_65 = 0;
        }
        v0_65.tvMaterialRight.setOnClickListener(this);
        android.widget.EditText v0_1 = this.e;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.layoutBottom.tvBtn.setOnClickListener(this);
        android.widget.EditText v0_4 = this.e;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.layoutComment.tvNot.setOnClickListener(this);
        android.widget.EditText v0_7 = this.e;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.layoutComment.tvLoveNot.setOnClickListener(this);
        android.widget.EditText v0_10 = this.e;
        if (v0_10 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_10 = 0;
        }
        v0_10.tvBatchSetting.setOnClickListener(this);
        android.widget.EditText v0_12 = this.e;
        if (v0_12 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_12 = 0;
        }
        v0_12.tvBatchCountSetting.setOnClickListener(this);
        android.widget.EditText v0_15 = this.e;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_15 = 0;
        }
        v0_15.tvSendingRangeSetting.setOnClickListener(this);
        android.widget.EditText v0_17 = this.e;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_17 = 0;
        }
        v0_17.layoutBottom.tvBtn.setText("启动微信开始发送");
        android.widget.EditText v0_21 = this.e;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_21 = 0;
        }
        v0_21.layoutBottom.tvResume.setOnClickListener(this);
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$3 v3_1 = this.e;
        if (v3_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$3 v3_3 = v3_1.layoutComment.etCommentMessage;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "binding.layoutComment.etCommentMessage");
        com.yunke.helper.ui.function.FunctionUiHelper.a.r(v3_3);
        android.widget.EditText v0_26 = this.e;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_26 = 0;
        }
        v0_26.layoutComment.etCommentMessage.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$1(this));
        android.widget.EditText v0_30 = this.e;
        if (v0_30 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_30 = 0;
        }
        v0_30.swSendCount.u(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$2(this));
        android.widget.EditText v0_32 = this.e;
        if (v0_32 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_32 = 0;
        }
        v0_32.editBatchCount.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$3(this));
        android.widget.EditText v0_34 = this.e;
        if (v0_34 != null) {
            v1_0 = v0_34;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.editBatchCountCount.addTextChangedListener(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$initData$4(this));
        return;
    }

    public android.view.View o()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = com.yunke.helper.ui.databinding.FragmentSendMessageBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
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

    public void onActivityResult(int p9, int p10, android.content.Intent p11)
    {
        super.onActivityResult(p9, p10, p11);
        if (p10 == -1) {
            com.yunke.helper.ui.function.SendMessageMaterialEntity v10_6 = this.e;
            com.yunke.helper.ui.databinding.FragmentSendMessageBinding v1 = 0;
            if (v10_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v10_6 = 0;
            }
            com.yunke.helper.ui.function.SendMessageMaterialEntity v10_2;
            if (!v10_6.tvMaterialLeft.isSelected()) {
                v10_2 = this.l;
            } else {
                v10_2 = this.k;
            }
            if (p9 == v10_2) {
                java.util.LinkedHashMap v9_1 = com.luck.picture.lib.PictureSelector.obtainMultipleResult(p11);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v9_1, "obtainMultipleResult(data)");
                java.util.LinkedHashMap v9_2 = kotlin.collections.CollectionsKt.filterNotNull(v9_1);
                com.yunke.helper.ui.function.SendMessageMaterialEntity v10_5 = new java.util.ArrayList();
                java.util.LinkedHashMap v9_3 = v9_2.iterator();
                while (v9_3.hasNext()) {
                    String v11_7 = v9_3.next();
                    com.yunke.helper.ui.function.SendMessageMaterialEntity v2_1 = ((com.luck.picture.lib.entity.LocalMedia) v11_7);
                    int v3_0 = v2_1.getRealPath();
                    if ((v3_0 != 0) && (v3_0.length() != 0)) {
                        com.yunke.helper.ui.function.SendMessageMaterialEntity v2_2 = v2_1.getRealPath();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "it.realPath");
                        if (!this.I(v2_2)) {
                            v10_5.add(v11_7);
                        }
                    }
                }
                String v11_10 = com.yunke.util.GsonUtils.a.d(v10_5);
                com.yunke.helper.ui.function.SendMessageMaterialEntity v2_5 = new StringBuilder();
                v2_5.append("--localMedia--");
                v2_5.append(v11_10);
                com.yunke.util.LogUtils.a.c(v2_5.toString());
                if (!v10_5.isEmpty()) {
                    java.util.LinkedHashMap v9_6 = this.g;
                    if (v9_6 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                        v9_6 = 0;
                    }
                    java.util.LinkedHashMap v9_12;
                    if (v9_6.getData().size() > 1) {
                        java.util.LinkedHashMap v9_9 = this.g;
                        if (v9_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                            v9_9 = 0;
                        }
                        v9_12 = (v9_9.getData().size() - 1);
                    } else {
                        v9_12 = 0;
                    }
                    com.yunke.helper.ui.function.SendMessageMaterialEntity v2_7 = this.g;
                    if (v2_7 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                        v2_7 = 0;
                    }
                    v2_7.addData(v9_12, v10_5);
                    java.util.LinkedHashMap v9_13 = this.g;
                    if (v9_13 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                        v9_13 = 0;
                    }
                    java.util.LinkedHashMap v9_17;
                    v9_13.notifyDataSetChanged();
                    java.util.LinkedHashMap v9_16 = ((com.yunke.helper.ui.function.SendMessageTabSetting) this.L().h(this.h));
                    if (v9_16 == null) {
                        v9_17 = new java.util.LinkedHashMap();
                    } else {
                        v9_17 = v9_16.v();
                        if (v9_17 == null) {
                        }
                    }
                    com.yunke.helper.ui.function.SendMessageMaterialEntity v10_11 = ((com.yunke.helper.ui.function.SendMessageMaterialEntity) v9_17.get(this.h));
                    if (v10_11 == null) {
                        v10_11 = new com.yunke.helper.ui.function.SendMessageMaterialEntity(0, 0, 0, 7, 0);
                    }
                    String v11_1 = this.e;
                    if (v11_1 != null) {
                        v1 = v11_1;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    if (!v1.tvMaterialLeft.isSelected()) {
                        v10_11.k(this.D());
                    } else {
                        v10_11.i(this.D());
                    }
                    v9_17.put(this.h, v10_11);
                    this.U(v9_17);
                }
            }
        }
        return;
    }

    public void onClick(android.view.View p17)
    {
        java.util.ArrayList v2_10;
        String v1_0 = 0;
        if (p17 == null) {
            v2_10 = 0;
        } else {
            v2_10 = Integer.valueOf(p17.getId());
        }
        String v3_5 = this.e;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_5 = 0;
        }
        String v3_16 = v3_5.layoutTab.clLeft.getId();
        int v5_2 = "left";
        if ((v2_10 == null) || (v2_10.intValue() != v3_16)) {
            String v3_30 = this.e;
            if (v3_30 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v3_30 = 0;
            }
            String v3_45 = v3_30.layoutTab.clCenter.getId();
            if ((v2_10 == null) || (v2_10.intValue() != v3_45)) {
                String v3_64 = this.e;
                if (v3_64 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v3_64 = 0;
                }
                String v3_83 = v3_64.layoutTab.clRight.getId();
                if ((v2_10 == null) || (v2_10.intValue() != v3_83)) {
                    String v3_98 = this.e;
                    if (v3_98 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_98 = 0;
                    }
                    String v3_101 = v3_98.layoutComment.tvNot.getId();
                    int v8_5 = 0;
                    if ((v2_10 == null) || (v2_10.intValue() != v3_101)) {
                        String v3_113 = this.e;
                        if (v3_113 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_113 = 0;
                        }
                        String v3_119 = v3_113.layoutComment.tvLoveNot.getId();
                        if ((v2_10 == null) || (v2_10.intValue() != v3_119)) {
                            String v3_10 = this.e;
                            if (v3_10 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v3_10 = 0;
                            }
                            String v3_13 = v3_10.layoutLabel.clLabelLeft.getId();
                            if ((v2_10 == null) || (v2_10.intValue() != v3_13)) {
                                String v3_14 = this.e;
                                if (v3_14 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v3_14 = 0;
                                }
                                String v3_18 = v3_14.layoutLabel.clLabelCenter.getId();
                                if ((v2_10 == null) || (v2_10.intValue() != v3_18)) {
                                    String v3_19 = this.e;
                                    if (v3_19 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v3_19 = 0;
                                    }
                                    String v3_22 = v3_19.layoutLabel.clLabelRight.getId();
                                    if ((v2_10 == null) || (v2_10.intValue() != v3_22)) {
                                        String v3_31 = this.e;
                                        if (v3_31 == null) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v3_31 = 0;
                                        }
                                        String v3_33 = v3_31.tvStartIndexSetting.getId();
                                        if ((v2_10 == null) || (v2_10.intValue() != v3_33)) {
                                            String v3_35 = this.e;
                                            if (v3_35 == null) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v3_35 = 0;
                                            }
                                            String v3_37 = v3_35.tvTimeSetting.getId();
                                            if ((v2_10 == null) || (v2_10.intValue() != v3_37)) {
                                                String v3_40 = this.e;
                                                if (v3_40 == null) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v3_40 = 0;
                                                }
                                                String v3_43 = v3_40.tvBatchSetting.getId();
                                                if ((v2_10 == null) || (v2_10.intValue() != v3_43)) {
                                                    String v3_46 = this.e;
                                                    if (v3_46 == null) {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        v3_46 = 0;
                                                    }
                                                    String v3_48 = v3_46.tvBatchCountSetting.getId();
                                                    if ((v2_10 == null) || (v2_10.intValue() != v3_48)) {
                                                        String v3_50 = this.e;
                                                        if (v3_50 == null) {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                            v3_50 = 0;
                                                        }
                                                        String v3_52 = v3_50.tvSendingRangeSetting.getId();
                                                        if ((v2_10 == null) || (v2_10.intValue() != v3_52)) {
                                                            String v3_53 = this.e;
                                                            if (v3_53 == null) {
                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                v3_53 = 0;
                                                            }
                                                            String v3_56 = v3_53.layoutLabel.tvLabelContent.getId();
                                                            if ((v2_10 == null) || (v2_10.intValue() != v3_56)) {
                                                                String v3_78 = this.e;
                                                                if (v3_78 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v3_78 = 0;
                                                                }
                                                                String v3_81 = v3_78.layoutBottom.clVideo.getId();
                                                                if ((v2_10 == null) || (v2_10.intValue() != v3_81)) {
                                                                    String v3_82 = this.e;
                                                                    if (v3_82 == null) {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        v3_82 = 0;
                                                                    }
                                                                    String v3_86 = v3_82.layoutComment.tvNoteHint.getId();
                                                                    if ((v2_10 == null) || (v2_10.intValue() != v3_86)) {
                                                                        String v3_88 = this.e;
                                                                        if (v3_88 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v3_88 = 0;
                                                                        }
                                                                        String v3_90 = v3_88.tvMaterialLeft.getId();
                                                                        if ((v2_10 == null) || (v2_10.intValue() != v3_90)) {
                                                                            String v3_91 = this.e;
                                                                            if (v3_91 == null) {
                                                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                v3_91 = 0;
                                                                            }
                                                                            String v3_93 = v3_91.tvMaterialRight.getId();
                                                                            if ((v2_10 == null) || (v2_10.intValue() != v3_93)) {
                                                                                String v3_108 = this.e;
                                                                                if (v3_108 == null) {
                                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    v3_108 = 0;
                                                                                }
                                                                                String v3_111 = v3_108.layoutBottom.tvBtn.getId();
                                                                                if ((v2_10 == null) || (v2_10.intValue() != v3_111)) {
                                                                                    String v3_114 = this.e;
                                                                                    if (v3_114 != null) {
                                                                                        v1_0 = v3_114;
                                                                                    } else {
                                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                                    }
                                                                                    String v1_29 = v1_0.layoutBottom.tvResume.getId();
                                                                                    if ((v2_10 != null) && ((v2_10.intValue() == v1_29) && (com.yunke.helper.f0.a()))) {
                                                                                        if (com.yunke.common.utils.b0.n()) {
                                                                                            java.util.ArrayList v2_34 = this.requireActivity();
                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_34, "requireActivity()");
                                                                                            if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v2_34)) {
                                                                                                String v1_35 = new com.lxj.xpopup.XPopup$Builder(this.requireContext());
                                                                                                String v4_9 = this.requireContext();
                                                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_9, "requireContext()");
                                                                                                v1_35.r(new com.yunke.helper.dialog.AiDefaultDialog(v4_9, "继续执行上一次任务", "将从上一次中断处继续执行，任务的设置条件和发送内容均使用上一次", "取消", "确定").a0(new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$onClick$5(this))).P();
                                                                                            }
                                                                                        } else {
                                                                                            new com.yunke.helper.r0(this.requireActivity()).show();
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    if (com.yunke.helper.f0.a()) {
                                                                                        if (com.yunke.common.utils.b0.n()) {
                                                                                            String v3_112 = this.requireActivity();
                                                                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_112, "requireActivity()");
                                                                                            if (com.yunke.helper.ui.wxWindows.TaskPermissionUtil.a.i(v3_112)) {
                                                                                                this.Z(0);
                                                                                                return;
                                                                                            }
                                                                                        } else {
                                                                                            new com.yunke.helper.r0(this.requireActivity()).show();
                                                                                            return;
                                                                                        }
                                                                                    }
                                                                                }
                                                                                return;
                                                                            }
                                                                        }
                                                                        java.util.ArrayList v2_23;
                                                                        java.util.ArrayList v2_22 = ((com.yunke.helper.ui.function.SendMessageTabSetting) this.L().h(this.h));
                                                                        if (v2_22 == null) {
                                                                            v2_23 = new java.util.LinkedHashMap();
                                                                        } else {
                                                                            v2_23 = v2_22.v();
                                                                            if (v2_23 == null) {
                                                                            }
                                                                        }
                                                                        String v3_97 = ((com.yunke.helper.ui.function.SendMessageMaterialEntity) v2_23.get(this.h));
                                                                        if (v3_97 == null) {
                                                                            v3_97 = new com.yunke.helper.ui.function.SendMessageMaterialEntity(0, 0, 0, 7, 0);
                                                                        }
                                                                        com.lxj.xpopup.core.BasePopupView v6_8 = this.e;
                                                                        if (v6_8 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v6_8 = 0;
                                                                        }
                                                                        if (!v6_8.tvMaterialLeft.isSelected()) {
                                                                            v3_97.k(this.D());
                                                                        } else {
                                                                            v3_97.i(this.D());
                                                                        }
                                                                        com.lxj.xpopup.core.BasePopupView v6_13 = p17.getId();
                                                                        int v10_14 = this.e;
                                                                        if (v10_14 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v10_14 = 0;
                                                                        }
                                                                        if (v6_13 != v10_14.tvMaterialLeft.getId()) {
                                                                            v5_2 = "right";
                                                                        }
                                                                        v3_97.j(v5_2);
                                                                        v2_23.put(this.h, v3_97);
                                                                        void v0_1 = this.U(v2_23);
                                                                        java.util.ArrayList v2_25 = com.yunke.helper.ui.function.FunctionUiHelper.a;
                                                                        int v5_21 = v0_1.e;
                                                                        if (v5_21 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v5_21 = 0;
                                                                        }
                                                                        int v5_23 = kotlin.collections.CollectionsKt.listOf(v5_21.tvMaterialLeft);
                                                                        com.lxj.xpopup.core.BasePopupView v6_14 = v0_1.e;
                                                                        if (v6_14 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v6_14 = 0;
                                                                        }
                                                                        com.lxj.xpopup.core.BasePopupView v6_15 = v6_14.ivMaterialLeft;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_15, "binding.ivMaterialLeft");
                                                                        int v7_4 = p17.getId();
                                                                        int v10_17 = v0_1.e;
                                                                        if (v10_17 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v10_17 = 0;
                                                                        }
                                                                        int v7_5;
                                                                        if (v7_4 != v10_17.tvMaterialLeft.getId()) {
                                                                            v7_5 = 0;
                                                                        } else {
                                                                            v7_5 = 1;
                                                                        }
                                                                        v2_25.m(v5_23, v6_15, v7_5);
                                                                        int v5_24 = v0_1.e;
                                                                        if (v5_24 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v5_24 = 0;
                                                                        }
                                                                        int v5_26 = kotlin.collections.CollectionsKt.listOf(v5_24.tvMaterialRight);
                                                                        com.lxj.xpopup.core.BasePopupView v6_16 = v0_1.e;
                                                                        if (v6_16 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v6_16 = 0;
                                                                        }
                                                                        com.lxj.xpopup.core.BasePopupView v6_17 = v6_16.ivMaterialRight;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_17, "binding.ivMaterialRight");
                                                                        int v7_7 = p17.getId();
                                                                        int v10_20 = v0_1.e;
                                                                        if (v10_20 == 0) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v10_20 = 0;
                                                                        }
                                                                        if (v7_7 == v10_20.tvMaterialRight.getId()) {
                                                                            v8_5 = 1;
                                                                        }
                                                                        v2_25.m(v5_26, v6_17, v8_5);
                                                                        java.util.ArrayList v2_27 = new java.util.ArrayList();
                                                                        int v5_27 = p17.getId();
                                                                        com.lxj.xpopup.core.BasePopupView v6_18 = v0_1.e;
                                                                        if (v6_18 == null) {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                            v6_18 = 0;
                                                                        }
                                                                        if (v5_27 != v6_18.tvMaterialLeft.getId()) {
                                                                            String v3_102 = v3_97.h();
                                                                            if (v3_102 == null) {
                                                                                v3_102 = kotlin.collections.CollectionsKt.emptyList();
                                                                            }
                                                                            v2_27.addAll(v3_102);
                                                                        } else {
                                                                            String v3_103 = v3_97.f();
                                                                            if (v3_103 == null) {
                                                                                v3_103 = kotlin.collections.CollectionsKt.emptyList();
                                                                            }
                                                                            v2_27.addAll(v3_103);
                                                                        }
                                                                        String v3_105 = new com.luck.picture.lib.entity.LocalMedia();
                                                                        v3_105.setRealPath("");
                                                                        v2_27.add(v3_105);
                                                                        String v3_106 = v0_1.g;
                                                                        if (v3_106 != null) {
                                                                            v1_0 = v3_106;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("gridViewAdapter");
                                                                        }
                                                                        v1_0.setNewInstance(v2_27);
                                                                        return;
                                                                    } else {
                                                                        String v3_87 = this.requireContext();
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_87, "requireContext()");
                                                                        int v5_19 = this.e;
                                                                        if (v5_19 != 0) {
                                                                            v1_0 = v5_19;
                                                                        } else {
                                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                        }
                                                                        String v1_24 = v1_0.layoutComment.tvNoteHint;
                                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_24, "binding.layoutComment.tvNoteHint");
                                                                        com.yunke.helper.ui.function.FunctionUiHelper.a.v(v3_87, v1_24);
                                                                        return;
                                                                    }
                                                                } else {
                                                                    this.g0();
                                                                    return;
                                                                }
                                                            } else {
                                                                String v3_63;
                                                                java.util.ArrayList v2_17 = new android.content.Intent();
                                                                String v3_59 = this.L().g().getValue();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNull(v3_59);
                                                                if (!kotlin.text.StringsKt.contains$default(((com.yunke.repository.model.TabItem) v3_59).getTabText(), "群聊", 0, 2, 0)) {
                                                                    v3_63 = "0";
                                                                } else {
                                                                    v3_63 = "1";
                                                                }
                                                                v2_17.putExtra("type", v3_63);
                                                                String v3_65 = this.e;
                                                                if (v3_65 == null) {
                                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    v3_65 = 0;
                                                                }
                                                                String v3_68 = v3_65.layoutLabel.tvLabelContent.getText();
                                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_68, "binding.layoutLabel.tvLabelContent.text");
                                                                if (v3_68.length() > 0) {
                                                                    int v5_18 = this.e;
                                                                    if (v5_18 != 0) {
                                                                        v1_0 = v5_18;
                                                                    } else {
                                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                                    }
                                                                    v2_17.putStringArrayListExtra("data", new java.util.ArrayList(kotlin.text.StringsKt.split$default(v1_0.layoutLabel.tvLabelContent.getText().toString(), new String[] {","}), 0, 0, 6, 0)));
                                                                }
                                                                v2_17.putExtra("function", 1);
                                                                v2_17.putExtra("key", "key_wechat_friend_label");
                                                                v2_17.setClass(this.requireActivity(), com.yunke.helper.ui.materialHome.newTask.NewTaskWechatLabelActivity);
                                                                String v1_22 = com.demon.corektx.ActivityResultApiKt.getActivityResult(this);
                                                                if (v1_22 != null) {
                                                                    v1_22.c(v2_17, 0, new com.yunke.helper.ui.function.fragment.FunctionSendMessageFragment$onClick$$inlined$forActivityResult$default$1(this));
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            new com.yunke.helper.ui.SelectMassRangePeopleCount(this.requireActivity()).e(new com.yunke.helper.ui.function.fragment.d(this)).show();
                                                            return;
                                                        }
                                                    } else {
                                                        String v3_49 = this.requireActivity();
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_49, "requireActivity()");
                                                        int v5_14 = this.e;
                                                        if (v5_14 != 0) {
                                                            v1_0 = v5_14;
                                                        } else {
                                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                        }
                                                        String v1_9 = v1_0.editBatchCountCount;
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_9, "binding.editBatchCountCount");
                                                        com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_49, v1_9);
                                                        return;
                                                    }
                                                } else {
                                                    String v3_44 = this.requireActivity();
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_44, "requireActivity()");
                                                    int v5_13 = this.e;
                                                    if (v5_13 != 0) {
                                                        v1_0 = v5_13;
                                                    } else {
                                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    }
                                                    String v1_8 = v1_0.editBatchCount;
                                                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_8, "binding.editBatchCount");
                                                    com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_44, v1_8);
                                                    return;
                                                }
                                            } else {
                                                String v3_38 = this.requireActivity();
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_38, "requireActivity()");
                                                int v5_12 = this.e;
                                                if (v5_12 != 0) {
                                                    v1_0 = v5_12;
                                                } else {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                }
                                                String v1_7 = v1_0.editTime;
                                                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_7, "binding.editTime");
                                                com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_38, v1_7);
                                                return;
                                            }
                                        } else {
                                            String v3_34 = this.requireActivity();
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_34, "requireActivity()");
                                            int v5_11 = this.e;
                                            if (v5_11 != 0) {
                                                v1_0 = v5_11;
                                            } else {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            }
                                            String v1_6 = v1_0.editStartIndexCount;
                                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "binding.editStartIndexCount");
                                            com.yunke.helper.ui.function.FunctionUiHelper.a.t(v3_34, v1_6);
                                            return;
                                        }
                                    } else {
                                        java.util.ArrayList v2_6 = com.yunke.util.LogUtils.a;
                                        v2_6.c("----click--label---");
                                        String v3_24 = p17.getId();
                                        int v8_0 = this.e;
                                        if (v8_0 == 0) {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                            v8_0 = 0;
                                        }
                                        if (v3_24 != v8_0.layoutLabel.clLabelLeft.getId()) {
                                            int v5_3 = this.e;
                                            if (v5_3 == 0) {
                                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                v5_3 = 0;
                                            }
                                            if (v3_24 != v5_3.layoutLabel.clLabelCenter.getId()) {
                                                int v5_7 = this.e;
                                                if (v5_7 == 0) {
                                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                                    v5_7 = 0;
                                                }
                                                if (v3_24 != v5_7.layoutLabel.clLabelRight.getId()) {
                                                    return;
                                                } else {
                                                    v5_2 = "right";
                                                }
                                            } else {
                                                v5_2 = "center";
                                            }
                                        }
                                        String v3_26 = com.yunke.util.GsonUtils.a.d(this.i);
                                        com.lxj.xpopup.core.BasePopupView v6_3 = new StringBuilder();
                                        v6_3.append("---labelMap==");
                                        v6_3.append(v3_26);
                                        v6_3.append("---selectedType--");
                                        v6_3.append(v5_2);
                                        v2_6.c(v6_3.toString());
                                        String v3_29 = this.G();
                                        com.lxj.xpopup.core.BasePopupView v6_4 = this.e;
                                        if (v6_4 != null) {
                                            v1_0 = v6_4;
                                        } else {
                                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        }
                                        com.yunke.helper.ui.function.FunctionUiHelper.a.n(v3_29, v5_2, v1_0.layoutLabel.tvLabelContent, this.i);
                                        return;
                                    }
                                }
                            }
                            return;
                        }
                    }
                    java.util.ArrayList v2_40 = p17.getId();
                    String v3_120 = this.e;
                    if (v3_120 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v3_120 = 0;
                    }
                    if (v2_40 == v3_120.layoutComment.tvNot.getId()) {
                        v8_5 = 1;
                    }
                    java.util.ArrayList v2_2;
                    java.util.ArrayList v2_0 = this.e;
                    if (v8_5 == 0) {
                        if (v2_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_0 = 0;
                        }
                        v2_2 = v2_0.layoutComment.tvNot;
                    } else {
                        if (v2_0 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v2_0 = 0;
                        }
                        v2_2 = v2_0.layoutComment.tvLoveNot;
                    }
                    String v3_3;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "if (isNot) binding.layou…nding.layoutComment.tvNot");
                    String v3_1 = this.e;
                    if (v8_5 == 0) {
                        if (v3_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_1 = 0;
                        }
                        v3_3 = v3_1.layoutComment.tvLoveNot;
                    } else {
                        if (v3_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v3_1 = 0;
                        }
                        v3_3 = v3_1.layoutComment.tvNot;
                    }
                    int v5_1;
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "if (isNot) binding.layou…g.layoutComment.tvLoveNot");
                    if (v8_5 == 0) {
                        v5_1 = "{特殊备注}";
                    } else {
                        v5_1 = "{备注}";
                    }
                    if (!v2_2.isSelected()) {
                        v3_3.setSelected(1);
                        String v3_6 = this.e;
                        if (v3_6 != null) {
                            v1_0 = v3_6;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        String v1_2 = v1_0.layoutComment.etCommentMessage;
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "binding.layoutComment.etCommentMessage");
                        com.yunke.helper.ui.function.FunctionUiHelper.a.q(v1_2, v5_1);
                        return;
                    } else {
                        com.yunke.common.util.a.b(this.requireContext(), "备注类型只允许单个插入，可多次插入同一个类型");
                        return;
                    }
                } else {
                    this.V("right");
                    return;
                }
            } else {
                this.V("center");
                return;
            }
        } else {
            this.V("left");
            return;
        }
    }
}
