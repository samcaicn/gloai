package com.yunke.material;
public final class IndividualMaterialSearchActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding a;
    private final kotlin.Lazy b;
    private com.yunke.material.adapter.IndividualMaterialAdapter c;
    private final com.chad.library.adapter.base.listener.OnItemChildClickListener d;

    public IndividualMaterialSearchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.IndividualMaterialSearchViewModel), new com.yunke.material.IndividualMaterialSearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.material.IndividualMaterialSearchActivity$special$$inlined$viewModels$default$1(this));
        this.d = new com.yunke.material.IndividualMaterialSearchActivity$onItemChildClickListener$1(this);
        return;
    }

    public static synthetic void J(com.yunke.material.IndividualMaterialSearchActivity p0)
    {
        com.yunke.material.IndividualMaterialSearchActivity.V(p0);
        return;
    }

    public static synthetic void K(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.IndividualMaterialSearchActivity.R(p0, p1);
        return;
    }

    public static synthetic void L(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.IndividualMaterialSearchActivity.Q(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding M(com.yunke.material.IndividualMaterialSearchActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.material.adapter.IndividualMaterialAdapter N(com.yunke.material.IndividualMaterialSearchActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.material.vm.IndividualMaterialSearchViewModel O(com.yunke.material.IndividualMaterialSearchActivity p0)
    {
        return p0.U();
    }

    private final void P()
    {
        this.U().c().observe(this, new com.yunke.material.o(new com.yunke.material.IndividualMaterialSearchActivity$a(this)));
        this.U().b().observe(this, new com.yunke.material.p(new com.yunke.material.IndividualMaterialSearchActivity$b(this)));
        return;
    }

    private static final void Q(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void R(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private final com.yunke.material.vm.IndividualMaterialSearchViewModel U()
    {
        return ((com.yunke.material.vm.IndividualMaterialSearchViewModel) this.b.getValue());
    }

    private static final void V(com.yunke.material.IndividualMaterialSearchActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.material.adapter.IndividualMaterialAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        com.yunke.material.adapter.IndividualMaterialAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rvMaterial.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        androidx.recyclerview.widget.RecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        androidx.recyclerview.widget.RecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, com.yunke.material.R$drawable.line_transparent_10dp_di);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        androidx.recyclerview.widget.RecyclerView v3_5 = this.c;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {com.yunke.material.R$id.image, com.yunke.material.R$id.image_video, com.yunke.material.R$id.send_group, com.yunke.material.R$id.ll_share, com.yunke.material.R$id.more}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.c;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemChildClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.srlArticle.setOnRefreshListener(new com.yunke.material.q(this));
        androidx.recyclerview.widget.RecyclerView v3_9 = this.a;
        if (v3_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_9 = 0;
        }
        v3_9.rvMaterial.addItemDecoration(v0_3);
        androidx.recyclerview.widget.RecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        androidx.recyclerview.widget.RecyclerView v0_6 = v0_5.rvMaterial;
        com.yunke.material.adapter.IndividualMaterialAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    public final void S(java.util.List p4, int p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "ids");
        com.yunke.common.utils.f.b();
        com.yunke.material.adapter.IndividualMaterialAdapter v4_4 = p4.iterator();
        while (v4_4.hasNext()) {
            com.yunke.common.net.d.with().D0(new com.yunke.common.net.request.material.TransmitMaterialBody().id(((String) v4_4.next()))).enqueue(new com.yunke.material.IndividualMaterialSearchActivity$deleteMaterial$1(this));
        }
        com.yunke.common.utils.f.a();
        com.yunke.material.adapter.IndividualMaterialAdapter v4_1 = this.c;
        com.yunke.material.adapter.IndividualMaterialAdapter v0_1 = 0;
        if (v4_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v4_1 = 0;
        }
        v4_1.getData().remove(p5);
        com.yunke.material.adapter.IndividualMaterialAdapter v4_3 = this.c;
        if (v4_3 != null) {
            v0_1 = v4_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_1.notifyDataSetChanged();
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener T()
    {
        return this.d;
    }

    protected void initView()
    {
        android.widget.EditText v0_0 = this.a;
        com.yunke.material.IndividualMaterialSearchActivity$initView$1 v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.tvTypeText.setOnClickListener(this);
        android.widget.EditText v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.tvTypeLink.setOnClickListener(this);
        android.widget.EditText v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.tvTypeFile.setOnClickListener(this);
        android.widget.EditText v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        v0_5.rlBack.setOnClickListener(this);
        android.widget.EditText v0_7 = this.a;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_7 = 0;
        }
        v0_7.ivCancel.setOnClickListener(this);
        android.widget.EditText v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.tvSearch.setOnClickListener(this);
        if (com.yunke.common.net.PrivateDomainAddress.a.b()) {
            android.widget.EditText v0_13 = this.a;
            if (v0_13 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v0_13 = 0;
            }
            v0_13.tvTypeLink.setVisibility(4);
        }
        this.initRv();
        this.P();
        android.widget.EditText v0_15 = this.a;
        if (v0_15 != null) {
            v1_0 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etSearch.addTextChangedListener(new com.yunke.material.IndividualMaterialSearchActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        com.yunke.material.vm.IndividualMaterialSearchViewModel v8_20;
        String v0_0 = 0;
        if (p8 == null) {
            v8_20 = 0;
        } else {
            v8_20 = Integer.valueOf(p8.getId());
        }
        com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_8 = v1_0.tvTypeText.getId();
        if ((v8_20 == null) || (v8_20.intValue() != v1_8)) {
            com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_10 = this.a;
            if (v1_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_10 = 0;
            }
            com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_12 = v1_10.tvTypeLink.getId();
            if ((v8_20 == null) || (v8_20.intValue() != v1_12)) {
                com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_13 = this.a;
                if (v1_13 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_13 = 0;
                }
                com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_15 = v1_13.tvTypeFile.getId();
                if ((v8_20 == null) || (v8_20.intValue() != v1_15)) {
                    com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_16 = this.a;
                    if (v1_16 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_16 = 0;
                    }
                    com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_18 = v1_16.rlBack.getId();
                    if ((v8_20 == null) || (v8_20.intValue() != v1_18)) {
                        com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_1 = this.a;
                        if (v1_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_1 = 0;
                        }
                        com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_3 = v1_1.ivCancel.getId();
                        if ((v8_20 == null) || (v8_20.intValue() != v1_3)) {
                            com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_5 = this.a;
                            if (v1_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_5 = 0;
                            }
                            com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_7 = v1_5.tvSearch.getId();
                            if ((v8_20 != null) && (v8_20.intValue() == v1_7)) {
                                com.yunke.material.vm.IndividualMaterialSearchViewModel v8_8 = this.a;
                                if (v8_8 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_8 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(v8_8.etSearch.getText().toString())) {
                                    com.yunke.material.vm.IndividualMaterialSearchViewModel v8_13 = this.a;
                                    if (v8_13 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_13 = 0;
                                    }
                                    v8_13.clType.setVisibility(8);
                                    com.yunke.material.vm.IndividualMaterialSearchViewModel v8_15 = this.a;
                                    if (v8_15 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_15 = 0;
                                    }
                                    v8_15.tvText.setVisibility(8);
                                    com.yunke.material.vm.IndividualMaterialSearchViewModel v8_17 = this.a;
                                    if (v8_17 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_17 = 0;
                                    }
                                    v8_17.srlArticle.setVisibility(0);
                                    com.yunke.material.vm.IndividualMaterialSearchViewModel v8_19 = this.U();
                                    com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding v1_9 = this.a;
                                    if (v1_9 != null) {
                                        v0_0 = v1_9;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    v8_19.g(v0_0.etSearch.getText().toString());
                                }
                            }
                            return;
                        } else {
                            com.yunke.material.vm.IndividualMaterialSearchViewModel v8_5 = this.a;
                            if (v8_5 != null) {
                                v0_0 = v8_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.etSearch.setText("");
                            return;
                        }
                    } else {
                        com.yunke.material.vm.IndividualMaterialSearchViewModel v8_27 = this.U().c().getValue();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_27);
                        if (((Number) v8_27).intValue() <= 0) {
                            this.finish();
                            return;
                        } else {
                            com.yunke.material.vm.IndividualMaterialSearchViewModel v8_30 = this.a;
                            if (v8_30 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_30 = 0;
                            }
                            v8_30.etSearch.setText("");
                            this.U().h(0);
                            com.yunke.material.vm.IndividualMaterialSearchViewModel v8_33 = this.a;
                            if (v8_33 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_33 = 0;
                            }
                            v8_33.clType.setVisibility(0);
                            com.yunke.material.vm.IndividualMaterialSearchViewModel v8_1 = this.a;
                            if (v8_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_1 = 0;
                            }
                            v8_1.tvText.setVisibility(0);
                            com.yunke.material.vm.IndividualMaterialSearchViewModel v8_3 = this.a;
                            if (v8_3 != null) {
                                v0_0 = v8_3;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.srlArticle.setVisibility(8);
                            return;
                        }
                    }
                } else {
                    this.U().h(5);
                    return;
                }
            } else {
                this.U().h(4);
                return;
            }
        } else {
            this.U().h(1);
            return;
        }
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…lMaterialSearchActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
