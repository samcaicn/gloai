package com.yunke.helper.ui.wxWindows;
public final class WechatLastMessageResultActivity extends com.yunke.view.YunkeBaseActivity implements android.view.View$OnClickListener {
    public static final int l = 8;
    private com.yunke.helper.ui.databinding.ActivityWechatLastMessageResultBinding a;
    private com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter b;
    private final kotlin.Lazy c;
    private String d;
    private String e;
    private String f;
    private int g;
    private final String[] h;
    private final java.util.Map i;
    private final java.util.Map j;
    private com.chad.library.adapter.base.listener.OnItemChildClickListener k;

    static WechatLastMessageResultActivity()
    {
        return;
    }

    public WechatLastMessageResultActivity()
    {
        this.c = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel), new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$special$$inlined$viewModels$default$2(this), new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$special$$inlined$viewModels$default$1(this), new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$special$$inlined$viewModels$default$3(0, this));
        this.d = "";
        this.e = "";
        this.f = "";
        this.h = new String[] {"", ".", "..", "..."});
        this.i = new java.util.LinkedHashMap();
        this.j = new java.util.LinkedHashMap();
        this.k = new com.yunke.helper.ui.wxWindows.r(this);
        return;
    }

    public static synthetic void J(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0, com.chad.library.adapter.base.BaseQuickAdapter p1, android.view.View p2, int p3)
    {
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity.U(p0, p1, p2, p3);
        return;
    }

    public static final synthetic java.util.Map K(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0)
    {
        return p0.j;
    }

    public static final synthetic java.util.Map L(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter M(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0)
    {
        return p0.b;
    }

    public static final synthetic int N(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0)
    {
        return p0.g;
    }

    public static final synthetic String O(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0)
    {
        return p0.d;
    }

    private final com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel Q()
    {
        return ((com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel) this.c.getValue());
    }

    private static final void U(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p1, com.chad.library.adapter.base.BaseQuickAdapter p2, android.view.View p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "adapter");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "view");
        com.lxj.xpopup.util.e v2_1 = p1.b;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v2_1 = 0;
        }
        com.lxj.xpopup.util.e v2_4 = ((com.yunke.helper.entity.LastMessageMqttItemEntity) v2_1.getData().get(p4));
        com.lxj.xpopup.XPopup$Builder v4_1 = p3.getId();
        if (v4_1 == 2131363584) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getAnswer_type(), "3")) {
                if (kotlin.jvm.internal.Intrinsics.areEqual(v2_4.getAnswer_type(), "2")) {
                    new com.lxj.xpopup.XPopup$Builder(p1).u(((android.widget.ImageView) p3), v2_4.getFile_url(), new com.lxj.xpopup.util.e()).P();
                }
            } else {
                android.widget.ImageView v3_3 = new android.content.Intent();
                v3_3.putExtra("url", v2_4.getFile_url());
                v3_3.setClass(p1, com.yunke.material.PlayVideoActivity);
                p1.startActivity(v3_3);
                return;
            }
        } else {
            if (v4_1 == 2131365296) {
                p1.R(v2_4.getAnswer());
                return;
            } else {
                if (v4_1 == 2131365759) {
                    p1.S(1);
                    p1.Q().c(p1.e, p1.f);
                    return;
                }
            }
        }
        return;
    }

    private final void V(String p4)
    {
        com.yunke.helper.script.CoroutineScriptExecutor.a.g(new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$quickShare$1(this, p4, 0), "辅助回复");
        return;
    }

    public static synthetic void Y(com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity p0, android.widget.TextView p1, String[] p2, long p3, int p5, Object p6)
    {
        if ((p5 & 4) != 0) {
            p3 = 3000;
        }
        p0.X(p1, p2, p3);
        return;
    }

    private final void Z(android.widget.TextView p11, String[] p12, long p13, boolean p15)
    {
        this.a0(p11);
        this.j.put(p11, Integer.valueOf(0));
        this.i.put(p11, kotlinx.coroutines.BuildersKt.launch$default(kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(kotlinx.coroutines.Dispatchers.getMain()), 0, 0, new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$startTextSwitcher$job$1(this, p11, p12, p15, p13, 0), 3, 0));
        return;
    }

    public final com.chad.library.adapter.base.listener.OnItemChildClickListener P()
    {
        return this.k;
    }

    public final void R(String p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "text");
        int v0_4 = this.a;
        com.yunke.helper.ui.databinding.ActivityWechatLastMessageResultBinding v1 = 0;
        if (v0_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.clEdit.setVisibility(0);
        int v0_1 = this.a;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.rv.setVisibility(8);
        int v0_3 = this.a;
        if (v0_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_3 = 0;
        }
        v0_3.etEdit.setText(p5);
        android.widget.EditText v5_1 = this.a;
        if (v5_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v5_1 = 0;
        }
        android.widget.EditText v5_2 = v5_1.etEdit;
        int v0_6 = this.a;
        if (v0_6 != 0) {
            v1 = v0_6;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v5_2.setSelection(v1.etEdit.getText().length());
        return;
    }

    public final void S(boolean p6)
    {
        String v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityWechatLastMessageResultBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clLoading.setVisibility(0);
        String v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clResult.setVisibility(8);
        long v3_1 = this.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_1 = 0;
        }
        long v3_2 = v3_1.ivGif;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "binding.ivGif");
        com.yunke.common.util.GlideUtils.a.j(this, 2131232214, v3_2);
        String v0_5 = new String[] {"正在分析问题", "正在逻辑推理", "正在生成答案"});
        long v3_4 = this.a;
        if (v3_4 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_4 = 0;
        }
        android.widget.TextView v6_1;
        if (p6 != null) {
            v6_1 = "重新生成中";
        } else {
            v6_1 = ((CharSequence) kotlin.collections.ArraysKt.first(v0_5));
        }
        v3_4.tvLoading.setText(v6_1);
        android.widget.TextView v6_3 = this.a;
        if (v6_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v6_3 = 0;
        }
        android.widget.TextView v6_4 = v6_3.tvLoading;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_4, "binding.tvLoading");
        this.X(v6_4, v0_5, 3000);
        android.widget.TextView v6_5 = this.a;
        if (v6_5 != null) {
            v1 = v6_5;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        android.widget.TextView v6_6 = v1.tvLoadingText;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "binding.tvLoadingText");
        this.W(v6_6);
        return;
    }

    public final void T()
    {
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_0 = this.a;
        com.yunke.helper.ui.databinding.ActivityWechatLastMessageResultBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_0 = 0;
        }
        v0_0.clResult.setVisibility(0);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        v0_1.clLoading.setVisibility(8);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_3 = this.a;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1.rv.setVisibility(0);
        return;
    }

    public final void W(android.widget.TextView p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        this.Z(p8, this.h, 500, 1);
        return;
    }

    public final void X(android.widget.TextView p8, String[] p9, long p10)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p8, "view");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p9, "messages");
        this.Z(p8, p9, p10, 0);
        return;
    }

    public final void a0(android.widget.TextView p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        java.util.Map v0_5 = ((kotlinx.coroutines.Job) this.i.get(p4));
        if (v0_5 != null) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(v0_5, 0, 1, 0);
        }
        this.i.remove(p4);
        this.j.remove(p4);
        return;
    }

    public final void b0()
    {
        String v0_4 = this.i.values().iterator();
        while (v0_4.hasNext()) {
            kotlinx.coroutines.Job$DefaultImpls.cancel$default(((kotlinx.coroutines.Job) v0_4.next()), 0, 1, 0);
        }
        this.i.clear();
        this.j.clear();
        com.yunke.util.j.c("辅助回复", "stopAll---关闭动画");
        return;
    }

    public final void initLiveData()
    {
        this.Q().b().observe(this, new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$sam$androidx_lifecycle_Observer$0(new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$initLiveData$1(this)));
        return;
    }

    public final void initRv()
    {
        this.b = new com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter();
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_4 = this.a;
        com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter v2 = 0;
        if (v0_4 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_4 = 0;
        }
        v0_4.rv.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_3 = new androidx.recyclerview.widget.DividerItemDecoration(this, 1);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v3_4 = androidx.core.content.ContextCompat.getDrawable(this, 2131232651);
        kotlin.jvm.internal.Intrinsics.checkNotNull(v3_4);
        v0_3.setDrawable(v3_4);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v3_5 = this.b;
        if (v3_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_5 = 0;
        }
        v3_5.addChildClickViewIds(new int[] {2131365759, 2131365296, 2131363584}));
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v3_6 = this.b;
        if (v3_6 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            v3_6 = 0;
        }
        v3_6.setOnItemChildClickListener(this.k);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v3_7 = this.a;
        if (v3_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v3_7 = 0;
        }
        v3_7.rv.addItemDecoration(v0_3);
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_5 = 0;
        }
        com.yunke.helper.ui.materialHome.view.MaxHeightRecyclerView v0_6 = v0_5.rv;
        com.yunke.helper.ui.wxWindows.adapter.WechatLastMessageAdapter v1_1 = this.b;
        if (v1_1 != null) {
            v2 = v1_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        }
        v0_6.setAdapter(v2);
        return;
    }

    protected void initView()
    {
        com.hjq.bar.TitleBar v0_1;
        com.yunke.util.j.c("辅助回复", "当前启动WechatLastMessageResultActivity-----");
        com.hjq.bar.TitleBar v0_8 = this.getIntent();
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$initView$2 v1_1 = 0;
        if (v0_8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_8.getStringExtra("wxid");
        }
        String v2_0 = "";
        if (v0_1 == null) {
            v0_1 = "";
        }
        com.hjq.bar.TitleBar v0_3;
        this.d = v0_1;
        com.hjq.bar.TitleBar v0_2 = this.getIntent();
        if (v0_2 == null) {
            v0_3 = 0;
        } else {
            v0_3 = v0_2.getStringExtra("batchId");
        }
        if (v0_3 == null) {
            v0_3 = "";
        }
        com.hjq.bar.TitleBar v0_5;
        this.f = v0_3;
        com.hjq.bar.TitleBar v0_4 = this.getIntent();
        if (v0_4 == null) {
            v0_5 = 0;
        } else {
            v0_5 = v0_4.getStringExtra("body");
        }
        if (v0_5 != null) {
            v2_0 = v0_5;
        }
        com.hjq.bar.TitleBar v0_7;
        this.e = v2_0;
        com.hjq.bar.TitleBar v0_6 = this.getIntent();
        if (v0_6 == null) {
            v0_7 = 0;
        } else {
            v0_7 = v0_6.getIntExtra("platform", 0);
        }
        this.g = v0_7;
        this.S(0);
        this.initRv();
        this.initLiveData();
        com.hjq.bar.TitleBar v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_9 = 0;
        }
        v0_9.ivLoadingClose.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_11 = 0;
        }
        v0_11.tvClear.setOnClickListener(this);
        com.hjq.bar.TitleBar v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_13 = 0;
        }
        v0_13.slBtn.setOnClickListener(this);
        com.jeremyliao.liveeventbus.LiveEventBus.get("push_ai_last_message_result").observe(this, new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$initView$1(this));
        com.hjq.bar.TitleBar v0_17 = this.a;
        if (v0_17 != null) {
            v1_1 = v0_17;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
        }
        v1_1.titleBar.D(new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$initView$2(this));
        return;
    }

    public void onClick(android.view.View p5)
    {
        com.yunke.helper.script.CoroutineScriptExecutor v5_19;
        String v0_0 = 0;
        if (p5 == null) {
            v5_19 = 0;
        } else {
            v5_19 = Integer.valueOf(p5.getId());
        }
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_3 = this.a;
        if (v1_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v1_3 = 0;
        }
        com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_8 = v1_3.ivLoadingClose.getId();
        if ((v5_19 == null) || (v5_19.intValue() != v1_8)) {
            com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_9 = this.a;
            if (v1_9 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                v1_9 = 0;
            }
            com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_11 = v1_9.tvClear.getId();
            if ((v5_19 == null) || (v5_19.intValue() != v1_11)) {
                com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_12 = this.a;
                if (v1_12 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                    v1_12 = 0;
                }
                com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2 v1_14 = v1_12.slBtn.getId();
                if ((v5_19 != null) && (v5_19.intValue() == v1_14)) {
                    com.yunke.helper.script.CoroutineScriptExecutor v5_24 = this.a;
                    if (v5_24 == null) {
                        kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                        v5_24 = 0;
                    }
                    if (v5_24.clEdit.getVisibility() != 0) {
                        com.yunke.helper.script.CoroutineScriptExecutor v5_27 = this.b;
                        if (v5_27 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v5_27 = 0;
                        }
                        if (v5_27.getData().size() == 1) {
                            com.yunke.helper.script.CoroutineScriptExecutor v5_30 = this.b;
                            if (v5_30 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v5_30 = 0;
                            }
                            if (kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.helper.entity.LastMessageMqttItemEntity) v5_30.getData().get(0)).getAnswer_type(), "1")) {
                                com.yunke.helper.script.CoroutineScriptExecutor v5_4 = this.b;
                                if (v5_4 != null) {
                                    v0_0 = v5_4;
                                } else {
                                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                }
                                this.V(((com.yunke.helper.entity.LastMessageMqttItemEntity) v0_0.getData().get(0)).getAnswer());
                                this.finish();
                                return;
                            }
                        }
                        com.yunke.helper.script.CoroutineScriptExecutor v5_36 = this.b;
                        if (v5_36 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                            v5_36 = 0;
                        }
                        if (!v5_36.getData().isEmpty()) {
                            com.yunke.helper.script.CoroutineScriptExecutor v5_39 = this.Q();
                            com.yunke.helper.ui.wxWindows.viewModel.WechatLastMessageResultViewModel v2_0 = this.b;
                            if (v2_0 == null) {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                                v2_0 = 0;
                            }
                            com.yunke.helper.script.CoroutineScriptExecutor v5_1 = v5_39.a(v2_0.getData());
                            if (v5_1.isEmpty()) {
                                com.yunke.helper.script.CoroutineScriptExecutor.a.j(new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$2(this, 0), "辅助回复");
                                this.finish();
                            } else {
                                com.yunke.service.DownloadResourcesService.e.e(this, v5_1, new com.yunke.helper.ui.wxWindows.WechatLastMessageResultActivity$onClick$1(this));
                                return;
                            }
                        } else {
                            com.yunke.common.util.a.b(this, "暂无内容");
                            return;
                        }
                    } else {
                        com.yunke.helper.script.CoroutineScriptExecutor v5_9 = this.a;
                        if (v5_9 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            v5_9 = 0;
                        }
                        if (v5_9.etEdit.getText().toString().length() != 0) {
                            com.yunke.helper.script.CoroutineScriptExecutor v5_14 = this.a;
                            if (v5_14 != null) {
                                v0_0 = v5_14;
                            } else {
                                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                            }
                            this.V(v0_0.etEdit.getText().toString());
                            this.finish();
                            return;
                        } else {
                            com.yunke.common.util.a.b(this, "请输入内容");
                            return;
                        }
                    }
                }
                return;
            } else {
                com.yunke.helper.script.CoroutineScriptExecutor v5_20 = this.a;
                if (v5_20 != null) {
                    v0_0 = v5_20;
                } else {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
                }
                v0_0.etEdit.setText("");
                return;
            }
        } else {
            this.finish();
            return;
        }
    }

    protected void onDestroy()
    {
        super.onDestroy();
        com.yunke.util.j.c("辅助回复", "当前关闭WechatLastMessageResultActivity-----");
        return;
    }

    protected void onStart()
    {
        super.onStart();
        this.overridePendingTransition(0, 0);
        return;
    }

    protected void refresh()
    {
        return;
    }

    protected int setContentId()
    {
        int v0_1 = com.yunke.helper.ui.databinding.ActivityWechatLastMessageResultBinding.inflate(android.view.LayoutInflater.from(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(LayoutInflater.f…stMessageResultActivity))");
        this.a = v0_1;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("binding");
            v0_1 = 0;
        }
        this.setRootView(v0_1.getRoot());
        return 0;
    }

    public final void setOnItemChildClickListener(com.chad.library.adapter.base.listener.OnItemChildClickListener p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.k = p2;
        return;
    }
}
