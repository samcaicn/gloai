package com.yunke.material;
public final class WindowQuickReplySearchActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    private com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding a;
    private final kotlin.Lazy b;
    private com.yunke.material.adapter.WindowQuickReplyAdapter c;
    private final com.chad.library.adapter.base.listener.OnItemClickListener d;

    public WindowQuickReplySearchActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.material.vm.WindowQuickReplySearchViewModel), new com.yunke.material.WindowQuickReplySearchActivity$special$$inlined$viewModels$default$2(this), new com.yunke.material.WindowQuickReplySearchActivity$special$$inlined$viewModels$default$1(this));
        this.d = new com.yunke.material.WindowQuickReplySearchActivity$onItemClickListener$1(this);
        return;
    }

    public static synthetic void J(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.WindowQuickReplySearchActivity.R(p0, p1);
        return;
    }

    public static synthetic void K(kotlin.jvm.functions.Function1 p0, Object p1)
    {
        com.yunke.material.WindowQuickReplySearchActivity.T(p0, p1);
        return;
    }

    public static synthetic void L(com.yunke.material.WindowQuickReplySearchActivity p0)
    {
        com.yunke.material.WindowQuickReplySearchActivity.W(p0);
        return;
    }

    public static synthetic void M(com.yunke.material.WindowQuickReplySearchActivity p0, com.yunke.material.MaterialLiveDataStatus p1)
    {
        com.yunke.material.WindowQuickReplySearchActivity.S(p0, p1);
        return;
    }

    public static final synthetic com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding N(com.yunke.material.WindowQuickReplySearchActivity p0)
    {
        return p0.a;
    }

    public static final synthetic com.yunke.material.adapter.WindowQuickReplyAdapter O(com.yunke.material.WindowQuickReplySearchActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.material.vm.WindowQuickReplySearchViewModel P(com.yunke.material.WindowQuickReplySearchActivity p0)
    {
        return p0.V();
    }

    private final void Q()
    {
        this.V().b().observe(this, new com.yunke.material.m1(new com.yunke.material.WindowQuickReplySearchActivity$a(this)));
        this.V().c().observeStatus(this, new com.yunke.material.n1(this));
        this.V().c().observe(this, new com.yunke.material.o1(new com.yunke.material.WindowQuickReplySearchActivity$b(this)));
        return;
    }

    private static final void R(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private static final void S(com.yunke.material.WindowQuickReplySearchActivity p4, com.yunke.material.MaterialLiveDataStatus p5)
    {
        String v5_6;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (p5 != null) {
            v5_6 = com.yunke.material.WindowQuickReplySearchActivity$WhenMappings.a[p5.ordinal()];
        } else {
            v5_6 = -1;
        }
        if (v5_6 == 1) {
            com.yunke.util.LogUtils.a.c("-----数据状态 RESET");
            p4.refresh();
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

    private static final void T(kotlin.jvm.functions.Function1 p1, Object p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$tmp0");
        p1.invoke(p2);
        return;
    }

    private final com.yunke.material.vm.WindowQuickReplySearchViewModel V()
    {
        return ((com.yunke.material.vm.WindowQuickReplySearchViewModel) this.b.getValue());
    }

    private static final void W(com.yunke.material.WindowQuickReplySearchActivity p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.refresh();
        return;
    }

    private final void initRv()
    {
        this.c = new com.yunke.material.adapter.WindowQuickReplyAdapter();
        androidx.recyclerview.widget.RecyclerView v0_4 = this.a;
        com.yunke.material.adapter.WindowQuickReplyAdapter v2 = 0;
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
        v3_5.addChildClickViewIds(new int[] {com.yunke.material.R$id.iv_video, com.yunke.material.R$id.iv_image}));
        androidx.recyclerview.widget.RecyclerView v3_6 = this.c;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemClickListener(this.d);
        androidx.recyclerview.widget.RecyclerView v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.srlArticle.setOnRefreshListener(new com.yunke.material.l1(this));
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
        com.yunke.material.adapter.WindowQuickReplyAdapter v1_1 = this.c;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemClickListener U()
    {
        return this.d;
    }

    protected void initView()
    {
        android.widget.EditText v0_0 = this.a;
        com.yunke.material.WindowQuickReplySearchActivity$initView$1 v1_0 = 0;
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
        this.Q();
        android.widget.EditText v0_15 = this.a;
        if (v0_15 != null) {
            v1_0 = v0_15;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_0.etSearch.addTextChangedListener(new com.yunke.material.WindowQuickReplySearchActivity$initView$1(this));
        return;
    }

    public void onClick(android.view.View p8)
    {
        com.yunke.material.vm.WindowQuickReplySearchViewModel v8_20;
        String v0_0 = 0;
        if (p8 == null) {
            v8_20 = 0;
        } else {
            v8_20 = Integer.valueOf(p8.getId());
        }
        String v1_0 = this.a;
        if (v1_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_0 = 0;
        }
        String v1_8 = v1_0.tvTypeText.getId();
        if ((v8_20 == null) || (v8_20.intValue() != v1_8)) {
            String v1_12 = this.a;
            if (v1_12 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_12 = 0;
            }
            String v1_14 = v1_12.tvTypeLink.getId();
            if ((v8_20 == null) || (v8_20.intValue() != v1_14)) {
                String v1_15 = this.a;
                if (v1_15 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_15 = 0;
                }
                String v1_17 = v1_15.tvTypeFile.getId();
                if ((v8_20 == null) || (v8_20.intValue() != v1_17)) {
                    String v1_18 = this.a;
                    if (v1_18 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v1_18 = 0;
                    }
                    String v1_20 = v1_18.rlBack.getId();
                    if ((v8_20 == null) || (v8_20.intValue() != v1_20)) {
                        String v1_1 = this.a;
                        if (v1_1 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v1_1 = 0;
                        }
                        String v1_3 = v1_1.ivCancel.getId();
                        if ((v8_20 == null) || (v8_20.intValue() != v1_3)) {
                            String v1_5 = this.a;
                            if (v1_5 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v1_5 = 0;
                            }
                            String v1_7 = v1_5.tvSearch.getId();
                            if ((v8_20 != null) && (v8_20.intValue() == v1_7)) {
                                com.yunke.material.vm.WindowQuickReplySearchViewModel v8_8 = this.a;
                                if (v8_8 == null) {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    v8_8 = 0;
                                }
                                if (!android.text.TextUtils.isEmpty(v8_8.etSearch.getText().toString())) {
                                    com.yunke.material.vm.WindowQuickReplySearchViewModel v8_13 = this.a;
                                    if (v8_13 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_13 = 0;
                                    }
                                    v8_13.clType.setVisibility(8);
                                    com.yunke.material.vm.WindowQuickReplySearchViewModel v8_15 = this.a;
                                    if (v8_15 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_15 = 0;
                                    }
                                    v8_15.tvText.setVisibility(8);
                                    com.yunke.material.vm.WindowQuickReplySearchViewModel v8_17 = this.a;
                                    if (v8_17 == null) {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                        v8_17 = 0;
                                    }
                                    v8_17.srlArticle.setVisibility(0);
                                    com.yunke.material.vm.WindowQuickReplySearchViewModel v8_19 = this.V();
                                    String v1_9 = this.a;
                                    if (v1_9 != null) {
                                        v0_0 = v1_9;
                                    } else {
                                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                    }
                                    String v1_11;
                                    String v0_3 = v0_0.etSearch.getText().toString();
                                    String v1_10 = this.getIntent();
                                    if (v1_10 == null) {
                                        v1_11 = "1";
                                    } else {
                                        v1_11 = v1_10.getStringExtra("type");
                                        if (v1_11 == null) {
                                        }
                                    }
                                    v8_19.g(v0_3, v1_11);
                                }
                            }
                            return;
                        } else {
                            com.yunke.material.vm.WindowQuickReplySearchViewModel v8_5 = this.a;
                            if (v8_5 != null) {
                                v0_0 = v8_5;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            v0_0.etSearch.setText("");
                            return;
                        }
                    } else {
                        com.yunke.material.vm.WindowQuickReplySearchViewModel v8_27 = this.V().b().getValue();
                        kotlin.jvm.internal.Intrinsics.checkNotNull(v8_27);
                        if (((Number) v8_27).intValue() <= 0) {
                            this.finish();
                            return;
                        } else {
                            com.yunke.material.vm.WindowQuickReplySearchViewModel v8_30 = this.a;
                            if (v8_30 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_30 = 0;
                            }
                            v8_30.etSearch.setText("");
                            this.V().h(0);
                            com.yunke.material.vm.WindowQuickReplySearchViewModel v8_33 = this.a;
                            if (v8_33 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_33 = 0;
                            }
                            v8_33.clType.setVisibility(0);
                            com.yunke.material.vm.WindowQuickReplySearchViewModel v8_1 = this.a;
                            if (v8_1 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                                v8_1 = 0;
                            }
                            v8_1.tvText.setVisibility(0);
                            com.yunke.material.vm.WindowQuickReplySearchViewModel v8_3 = this.a;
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
                    this.V().h(5);
                    return;
                }
            } else {
                this.V().h(4);
                return;
            }
        } else {
            this.V().h(1);
            return;
        }
    }

    protected void refresh()
    {
        this.V().d(1);
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.material.databinding.ActivityIndividualMaterialSearchBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…uickReplySearchActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }
}
