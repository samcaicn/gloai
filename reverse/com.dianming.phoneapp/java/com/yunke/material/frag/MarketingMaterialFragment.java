package com.yunke.material.frag;
public final class MarketingMaterialFragment extends androidx.fragment.app.Fragment {
    private com.yunke.material.databinding.FragmentMarketingMaterialBinding a;
    private com.yunke.material.adapter.MarketingMaterialAdapter b;
    private com.yunke.material.adapter.MaterialLabelAdapter c;
    private com.zhy.view.flowlayout.b d;
    private androidx.recyclerview.widget.RecyclerView e;
    private com.zhy.view.flowlayout.TagFlowLayout f;
    private final kotlin.Lazy g;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener h;

    public MarketingMaterialFragment()
    {
        com.yunke.material.frag.n v0_4 = new com.yunke.material.frag.MarketingMaterialFragment$special$$inlined$viewModels$default$1(this);
        this.g = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.MarketingMaterialViewModel), new com.yunke.material.frag.MarketingMaterialFragment$special$$inlined$viewModels$default$2(v0_4), new com.yunke.material.frag.MarketingMaterialFragment$special$$inlined$viewModels$default$3(v0_4, this));
        this.h = new com.yunke.material.frag.n(this);
        return;
    }

    public static final synthetic void A(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        p0.W();
        return;
    }

    public static final synthetic void B(com.yunke.material.frag.MarketingMaterialFragment p0, com.zhy.view.flowlayout.b p1)
    {
        p0.d = p1;
        return;
    }

    private final void C()
    {
        androidx.lifecycle.MutableLiveData v0_5 = this.M().c();
        com.yunke.material.frag.MarketingMaterialFragment$bindLiveData$3 v1_3 = this.requireActivity();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "requireActivity()");
        v0_5.observeStatus(v1_3, new com.yunke.material.frag.o(this));
        this.M().c().observe(this.requireActivity(), new com.yunke.material.frag.p(new com.yunke.material.frag.MarketingMaterialFragment$a(this)));
        this.M().b().observe(this, new com.yunke.material.frag.q(new com.yunke.material.frag.MarketingMaterialFragment$bindLiveData$3(this)));
        return;
    }

    private static final void D(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void E(com.yunke.material.frag.MarketingMaterialFragment p4, com.yunke.material.MaterialLiveDataStatus p5)
    {
        String v5_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5 != null) {
            v5_6 = com.yunke.material.frag.MarketingMaterialFragment$WhenMappings.b[p5.ordinal()];
        } else {
            v5_6 = -1;
        }
        if (v5_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            p4.W();
            return;
        } else {
            com.yunke.util.LogUtils v2 = 0;
            if (v5_6 == 2) {
                com.yunke.util.LogUtils v4_1 = p4.a;
                if (v4_1 != null) {
                    v2 = v4_1;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v2.srlArticle.setRefreshing(1);
                com.yunke.util.LogUtils.a.c("-----数据状态 START");
                return;
            } else {
                if (v5_6 == 3) {
                    com.yunke.util.LogUtils v4_4 = p4.a;
                    if (v4_4 != null) {
                        v2 = v4_4;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    }
                    v2.srlArticle.setRefreshing(0);
                    com.yunke.util.LogUtils.a.c("-----数据状态 SUCCESS");
                    return;
                } else {
                    if (v5_6 == 4) {
                        com.yunke.util.LogUtils v4_7 = p4.a;
                        if (v4_7 != null) {
                            v2 = v4_7;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        }
                        v2.srlArticle.setRefreshing(0);
                        com.yunke.util.LogUtils.a.c("-----数据状态 ERROR");
                        return;
                    } else {
                        if (v5_6 == 5) {
                            com.yunke.util.LogUtils v4_10 = p4.a;
                            if (v4_10 != null) {
                                v2 = v4_10;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v2.srlArticle.setRefreshing(0);
                            com.yunke.util.LogUtils.a.c("-----数据状态 COMPLETE");
                            return;
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    private static final void F(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private final void G(android.app.Activity p6, String p7)
    {
        if (!android.text.TextUtils.isEmpty(p7)) {
            if ((!kotlin.text.StringsKt.startsWith$default(p7, "http://", 0, 2, 0)) && (!kotlin.text.StringsKt.startsWith$default(p7, "https://", 0, 2, 0))) {
                StringBuilder v1_2 = new StringBuilder();
                v1_2.append("http://");
                v1_2.append(p7);
                p7 = v1_2.toString();
            }
            com.yunke.common.module.web.WebActivity.N(p6, p7);
            return;
        } else {
            return;
        }
    }

    private final String H(com.yunke.common.net.entity.material.MaterialEntity p10)
    {
        String v1_0;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_2 = p10.getContent();
        String v2_0 = 0;
        if (v1_2 == null) {
            v1_0 = 0;
        } else {
            v1_0 = kotlin.text.StringsKt.trim(v1_2).toString();
        }
        String v3_0 = "";
        if (v1_0 == null) {
            v1_0 = "";
        }
        if (v1_0.length() > 0) {
            v0_1.add(v1_0);
        }
        if (com.yunke.common.net.entity.MaterialTypeEnum.TYPE_LINK == com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p10.getType())) {
            int v10_1 = p10.getLinkUrl();
            if (v10_1 != 0) {
                v2_0 = kotlin.text.StringsKt.trim(v10_1).toString();
            }
            if (v2_0 != null) {
                v3_0 = v2_0;
            }
            if (v3_0.length() > 0) {
                v0_1.add(v3_0);
            }
        }
        return kotlin.collections.CollectionsKt.joinToString$default(v0_1, "\n", 0, 0, 0, 0, 0, 62, 0);
    }

    private final java.util.ArrayList I(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        String v1_0;
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        String v1_10 = com.yunke.common.net.entity.MaterialTypeEnum.obtainByType(p5.getType());
        if (v1_10 != null) {
            v1_0 = com.yunke.material.frag.MarketingMaterialFragment$WhenMappings.a[v1_10.ordinal()];
        } else {
            v1_0 = -1;
        }
        if (v1_0 == 1) {
            if (!android.text.TextUtils.isEmpty(p5.getVideoUrl())) {
                v0_1.add(new com.yunke.common.net.entity.DownloadModel(p5.getVideoUrl(), "video"));
            }
        } else {
            if (v1_0 == 2) {
                String v5_2 = p5.getPics();
                if (v5_2 != null) {
                    String v5_3 = v5_2.iterator();
                    while (v5_3.hasNext()) {
                        String v1_8 = ((String) v5_3.next());
                        if (!android.text.TextUtils.isEmpty(v1_8)) {
                            v0_1.add(new com.yunke.common.net.entity.DownloadModel(v1_8, "image"));
                        }
                    }
                }
            } else {
                if ((v1_0 == 3) && (!android.text.TextUtils.isEmpty(p5.getImagePath()))) {
                    v0_1.add(new com.yunke.common.net.entity.DownloadModel(p5.getImagePath(), "image"));
                    return v0_1;
                }
            }
        }
        return v0_1;
    }

    private final void J(com.yunke.common.net.entity.material.MaterialEntity p3)
    {
        String v3_1 = this.H(p3);
        if (v3_1.length() != 0) {
            int v0_0;
            int v0_3 = this.requireContext().getSystemService("clipboard");
            if (!(v0_3 instanceof android.content.ClipboardManager)) {
                v0_0 = 0;
            } else {
                v0_0 = ((android.content.ClipboardManager) v0_3);
            }
            if (v0_0 != 0) {
                v0_0.setPrimaryClip(android.content.ClipData.newPlainText("marketing_material_content", v3_1));
                com.yunke.helper.util.f.a("已复制到剪切板");
                return;
            } else {
                com.yunke.helper.util.f.a("复制失败，请稍后重试");
                return;
            }
        } else {
            com.yunke.helper.util.f.a("当前素材没有可复制的文本内容");
            return;
        }
    }

    private final void K(com.yunke.common.net.entity.material.MaterialEntity p5)
    {
        String v5_1 = this.I(p5);
        if (!v5_1.isEmpty()) {
            android.content.Context v1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1, "requireContext()");
            com.yunke.service.MarketingMaterialDownloadService.d.d(v1, "营销素材", v5_1, new com.yunke.material.frag.MarketingMaterialFragment$downloadMaterialMedia$1());
            return;
        } else {
            com.yunke.helper.util.f.a("当前素材没有可下载的图片或视频");
            return;
        }
    }

    private final com.yunke.material.vm.MarketingMaterialViewModel M()
    {
        return ((com.yunke.material.vm.MarketingMaterialViewModel) this.g.getValue());
    }

    private final void N()
    {
        com.yunke.util.LogUtils v0_2;
        com.yunke.util.LogUtils v0_0 = this.getArguments();
        if (v0_0 == null) {
            v0_2 = 0;
        } else {
            v0_2 = v0_0.getInt("type", 0);
        }
        String v2_1 = this.a;
        String v3 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v2_1 = 0;
        }
        v2_1.clLabel.setVisibility(8);
        String v2_4 = new com.yunke.material.adapter.MaterialLabelAdapter();
        this.c = v2_4;
        v2_4.setOnItemClickListener(new com.yunke.material.frag.r(this));
        String v2_5 = this.e;
        if (v2_5 != null) {
            v2_5.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext(), 0, 0));
        }
        String v1_1 = this.e;
        if (v1_1 != null) {
            String v2_6 = this.c;
            if (v2_6 != null) {
                v3 = v2_6;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v1_1.setAdapter(v3);
        }
        if (v0_2 <= null) {
            com.yunke.util.LogUtils.a.c("----buyong获取标签");
            return;
        } else {
            com.yunke.util.LogUtils.a.c("----去获取标签");
            this.M().h(v0_2);
            return;
        }
    }

    private static final void O(com.yunke.material.frag.MarketingMaterialFragment p4, com.chad.library.adapter.base.BaseQuickAdapter p5, android.view.View p6, int p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "<anonymous parameter 0>");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "<anonymous parameter 1>");
        com.yunke.material.vm.MarketingMaterialViewModel v5_1 = p4.c;
        String v6_1 = 0;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_1 = 0;
        }
        com.yunke.material.vm.MarketingMaterialViewModel v5_3 = v5_1.getData().iterator();
        while (v5_3.hasNext()) {
            boolean v1_7 = ((com.yunke.common.net.entity.MaterialLabelEntity) v5_3.next());
            int v2_0 = v1_7.getId();
            String v3_0 = p4.c;
            if (v3_0 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
                v3_0 = 0;
            }
            if (!v2_0.equals(((com.yunke.common.net.entity.MaterialLabelEntity) v3_0.getData().get(p7)).getId())) {
                v1_7.setSelected(0);
            } else {
                v1_7.setSelected((v1_7.isSelected() ^ 1));
            }
        }
        com.yunke.material.vm.MarketingMaterialViewModel v5_4 = p4.c;
        if (v5_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v5_4 = 0;
        }
        v5_4.notifyDataSetChanged();
        com.yunke.material.vm.MarketingMaterialViewModel v5_5 = p4.M();
        boolean v1_1 = p4.c;
        if (!v1_1) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v1_1 = 0;
        }
        String v4_1;
        if (!((com.yunke.common.net.entity.MaterialLabelEntity) v1_1.getData().get(p7)).isSelected()) {
            v4_1 = "";
        } else {
            String v4_2 = p4.c;
            if (v4_2 != null) {
                v6_1 = v4_2;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            }
            v4_1 = ((com.yunke.common.net.entity.MaterialLabelEntity) v6_1.getData().get(p7)).getId();
        }
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "if (mLabelAdapter.data[p…data[position].id else \"\"");
        v5_5.i(v4_1);
        return;
    }

    private final void P()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_0 = this.a;
        android.view.View v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        this.e = ((androidx.recyclerview.widget.RecyclerView) v0_0.clLabel.findViewById(com.yunke.material.R$id.label_rv));
        androidx.constraintlayout.widget.ConstraintLayout v0_2 = this.a;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_2 = 0;
        }
        this.f = ((com.zhy.view.flowlayout.TagFlowLayout) v0_2.clLabel.findViewById(com.yunke.material.R$id.gl_lable));
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.a;
        if (v0_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_6 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = ((androidx.constraintlayout.widget.ConstraintLayout) v0_6.clLabel.findViewById(com.yunke.material.R$id.cl_rv));
        androidx.constraintlayout.widget.ConstraintLayout v3_2 = this.a;
        if (v3_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v3_5 = ((androidx.constraintlayout.widget.ConstraintLayout) v3_2.clLabel.findViewById(com.yunke.material.R$id.cl_flow));
        v3_5.setOnClickListener(new com.yunke.material.frag.s(v0_9, v3_5, this));
        com.yunke.material.databinding.FragmentMarketingMaterialBinding v4_3 = this.a;
        if (v4_3 != null) {
            v1_0 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.clLabel.findViewById(com.yunke.material.R$id.v_fade).setOnClickListener(new com.yunke.material.frag.t(v0_9, v3_5, this));
        return;
    }

    private static final void Q(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.MarketingMaterialFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(0);
        p1.setVisibility(8);
        int v0_1 = p2.c;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelAdapter");
            v0_1 = 0;
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    private static final void R(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.MarketingMaterialFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.setVisibility(8);
        p1.setVisibility(0);
        int v0_1 = p2.d;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mLabelFlowAdapter");
            v0_1 = 0;
        }
        v0_1.e();
        return;
    }

    private final void S()
    {
        com.yunke.material.adapter.MarketingMaterialAdapter v3 = 0;
        androidx.recyclerview.widget.RecyclerView v0_6 = new com.yunke.material.adapter.MarketingMaterialAdapter(0, 0, 3, 0);
        this.b = v0_6;
        v0_6.setAnimationEnable(1);
        androidx.recyclerview.widget.RecyclerView v0_1 = this.b;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_1 = 0;
        }
        v0_1.setAnimationWithDefault(com.chad.library.adapter.base.BaseQuickAdapter$AnimationType.AlphaIn);
        androidx.recyclerview.widget.RecyclerView v0_2 = this.b;
        if (v0_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_2 = 0;
        }
        v0_2.setOnItemChildClickListener(this.h);
        androidx.recyclerview.widget.RecyclerView v0_3 = this.b;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v0_3 = 0;
        }
        android.content.Context v6 = com.yunke.material.R$id.btn_group;
        int v8 = com.yunke.material.R$id.btn_download;
        v0_3.addChildClickViewIds(new int[] {com.yunke.material.R$id.video_container, com.yunke.material.R$id.ll_link_container}));
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.requireContext()));
        androidx.recyclerview.widget.RecyclerView v0_8 = new androidx.recyclerview.widget.DividerItemDecoration(this.requireContext(), 1);
        com.yunke.material.adapter.MarketingMaterialAdapter v1_2 = androidx.core.content.ContextCompat.getDrawable(this.requireActivity(), com.yunke.material.R$drawable.line_transparent_10dp_di);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v1_2);
        v0_8.setDrawable(v1_2);
        com.yunke.material.adapter.MarketingMaterialAdapter v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        v1_3.srlArticle.setOnRefreshListener(new com.yunke.material.frag.m(this));
        com.yunke.material.adapter.MarketingMaterialAdapter v1_6 = this.a;
        if (v1_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_6 = 0;
        }
        v1_6.rvMaterial.addItemDecoration(v0_8);
        androidx.recyclerview.widget.RecyclerView v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_10 = v0_9.rvMaterial;
        com.yunke.material.adapter.MarketingMaterialAdapter v1_8 = this.b;
        if (v1_8 != null) {
            v3 = v1_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_10.setAdapter(v3);
        return;
    }

    private static final void T(com.yunke.material.frag.MarketingMaterialFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.W();
        return;
    }

    private static final void V(com.yunke.material.frag.MarketingMaterialFragment p2, com.chad.library.adapter.base.BaseQuickAdapter p3, android.view.View p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        com.yunke.common.net.entity.material.MaterialEntity v3_15 = p4.getId();
        com.yunke.common.net.entity.material.MaterialEntity v0_2 = 0;
        if (v3_15 != com.yunke.material.R$id.video_container) {
            if (v3_15 != com.yunke.material.R$id.btn_share) {
                if (v3_15 != com.yunke.material.R$id.ll_link_container) {
                    if (v3_15 != com.yunke.material.R$id.btn_group) {
                        if (v3_15 != com.yunke.material.R$id.btn_copy) {
                            if (v3_15 == com.yunke.material.R$id.btn_download) {
                                com.yunke.common.net.entity.material.MaterialEntity v3_1 = p2.b;
                                if (v3_1 != null) {
                                    v0_2 = v3_1;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                }
                                p2.K(((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                            }
                            return;
                        } else {
                            com.yunke.common.net.entity.material.MaterialEntity v3_5 = p2.b;
                            if (v3_5 != null) {
                                v0_2 = v3_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            }
                            p2.J(((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                            return;
                        }
                    } else {
                        com.yunke.common.net.entity.material.MaterialEntity v3_10 = p2.b;
                        if (v3_10 != null) {
                            v0_2 = v3_10;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                        }
                        p2.X(1, ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                        return;
                    }
                } else {
                    com.yunke.common.net.entity.material.MaterialEntity v3_14 = p2.requireActivity();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_14, "requireActivity()");
                    int v4_9 = p2.b;
                    if (v4_9 != 0) {
                        v0_2 = v4_9;
                    } else {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    }
                    int v4_13 = ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)).getLinkUrl();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_13, "mAdapter.data[position].linkUrl");
                    p2.G(v3_14, v4_13);
                    return;
                }
            } else {
                com.yunke.common.net.entity.material.MaterialEntity v3_16 = p2.b;
                if (v3_16 != null) {
                    v0_2 = v3_16;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                }
                p2.X(0, ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)));
                return;
            }
        } else {
            com.yunke.common.net.entity.material.MaterialEntity v3_21 = new android.content.Intent();
            int v4_16 = p2.b;
            if (v4_16 != 0) {
                v0_2 = v4_16;
            } else {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            }
            v3_21.putExtra("url", ((com.yunke.common.net.entity.material.MaterialEntity) v0_2.getData().get(p5)).getVideoUrl());
            v3_21.setClass(p2.requireContext(), com.yunke.material.PlayVideoActivity);
            p2.startActivity(v3_21);
            return;
        }
    }

    private final void W()
    {
        com.yunke.util.LogUtils.a.c("-----数据刷新---refresh-----");
        int v3 = 0;
        com.yunke.material.vm.MarketingMaterialViewModel.g(this.M(), 0, 1, 0);
        com.yunke.material.vm.MarketingMaterialViewModel v0_1 = this.M();
        android.os.Bundle v1_1 = this.getArguments();
        if (v1_1 != null) {
            v3 = v1_1.getInt("type", 0);
        }
        v0_1.h(v3);
        return;
    }

    private final void X(int p5, com.yunke.common.net.entity.material.MaterialEntity p6)
    {
        retrofit2.Call v0_0 = com.yunke.common.net.d.with();
        com.yunke.material.frag.MarketingMaterialFragment$verifyDeletion$1 v1_4 = new com.yunke.common.net.request.MaterialInfoBody();
        int v2_0 = p6.getId();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_0, "entity.id");
        v0_0.m(v1_4.setId(Integer.parseInt(v2_0))).enqueue(new com.yunke.material.frag.MarketingMaterialFragment$verifyDeletion$1(p5, this, p6));
        return;
    }

    public static synthetic void m(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.MarketingMaterialFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.MarketingMaterialFragment.Q(p0, p1, p2, p3);
        return;
    }

    public static synthetic void n(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.MarketingMaterialFragment.F(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        com.yunke.material.frag.MarketingMaterialFragment.T(p0);
        return;
    }

    public static synthetic void p(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.frag.MarketingMaterialFragment.D(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.material.frag.MarketingMaterialFragment p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.frag.MarketingMaterialFragment.E(p0, p1);
        return;
    }

    public static synthetic void r(androidx.constraintlayout.widget.ConstraintLayout p0, androidx.constraintlayout.widget.ConstraintLayout p1, com.yunke.material.frag.MarketingMaterialFragment p2, android.view.View p3)
    {
        com.yunke.material.frag.MarketingMaterialFragment.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void s(com.yunke.material.frag.MarketingMaterialFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.frag.MarketingMaterialFragment.V(p0, p1, p2, p3);
        return;
    }

    public static synthetic void t(com.yunke.material.frag.MarketingMaterialFragment p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.material.frag.MarketingMaterialFragment.O(p0, p1, p2, p3);
        return;
    }

    public static final synthetic com.yunke.material.databinding.FragmentMarketingMaterialBinding u(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.a;
    }

    public static final synthetic com.zhy.view.flowlayout.TagFlowLayout v(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.f;
    }

    public static final synthetic com.yunke.material.adapter.MarketingMaterialAdapter w(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.b;
    }

    public static final synthetic com.yunke.material.adapter.MaterialLabelAdapter x(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.c;
    }

    public static final synthetic com.zhy.view.flowlayout.b y(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.d;
    }

    public static final synthetic com.yunke.material.vm.MarketingMaterialViewModel z(com.yunke.material.frag.MarketingMaterialFragment p0)
    {
        return p0.M();
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener L()
    {
        return this.h;
    }

    public final com.yunke.material.frag.MarketingMaterialFragment U(int p4, int p5)
    {
        android.os.Bundle v0_1 = new android.os.Bundle();
        com.yunke.material.frag.MarketingMaterialFragment v1_1 = new com.yunke.material.frag.MarketingMaterialFragment();
        v0_1.putInt("type", p4);
        v0_1.putInt("materialType", p5);
        v1_1.setArguments(v0_1);
        return v1_1;
    }

    public android.view.View onCreateView(android.view.LayoutInflater p1, android.view.ViewGroup p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "inflater");
        androidx.constraintlayout.widget.ConstraintLayout v1_2 = com.yunke.material.databinding.FragmentMarketingMaterialBinding.inflate(android.view.LayoutInflater.from(this.requireActivity()));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_2, "inflate(LayoutInflater.from(requireActivity()))");
        this.a = v1_2;
        if (v1_2 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_2 = 0;
        }
        androidx.constraintlayout.widget.ConstraintLayout v1_3 = v1_2.getRoot();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "binding.root");
        return v1_3;
    }

    public void onResume()
    {
        super.onResume();
        this.W();
        return;
    }

    public void onViewCreated(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        super.onViewCreated(p2, p3);
        this.M().extras(this.getArguments());
        this.P();
        this.N();
        this.S();
        this.C();
        return;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.h = p2;
        return;
    }
}
