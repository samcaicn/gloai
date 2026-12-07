package com.yunke.home.ui.remotescript.create;
public final class LiveScriptPromptFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$Companion Companion;
    public final kotlin.c a;
    public final kotlin.c b;
    public com.yunke.home.model.response.GoodsBean c;
    public long d;
    public android.text.method.KeyListener e;
    public final androidx.activity.result.ActivityResultLauncher f;

    static LiveScriptPromptFragment()
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.Companion = new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$Companion(0);
        return;
    }

    public LiveScriptPromptFragment()
    {
        androidx.activity.result.ActivityResultLauncher v0_9 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$special$$inlined$viewModels$default$3(v0_9), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$special$$inlined$viewModels$default$4(0, v0_9), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$special$$inlined$viewModels$default$5(this, v0_9));
        this.b = kotlin.d.a(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$cloudCategoryId$2(this));
        androidx.activity.result.ActivityResultLauncher v0_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.remotescript.create.m(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "registerForActivityResult(...)");
        this.f = v0_8;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.W(p0, p1);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.R(p0);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.U(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.T(p0, p1);
        return;
    }

    public static final synthetic Integer E(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0)
    {
        return p0.K();
    }

    public static final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel F(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0)
    {
        return p0.M();
    }

    public static final synthetic void G(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, boolean p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void H(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, long p1)
    {
        p0.d = p1;
        return;
    }

    public static final synthetic void I(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, boolean p1)
    {
        p0.Y(p1);
        return;
    }

    private final com.yunke.home.ui.remotescript.CreateLiveScriptViewModel M()
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel) this.a.getValue());
    }

    public static final void N(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            com.yunke.home.model.response.GoodsBean v3_1 = com.yunke.home.ui.goods.GoodsChooseActivity.Companion.getResultGoods(p3.getData());
            if (v3_1 != null) {
                p2.c = v3_1;
                p2.J(v3_1);
                return;
            }
        }
        return;
    }

    private final void O()
    {
        this.M().s().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$observeViewModel$1(this)));
        this.M().t().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$observeViewModel$2(this)));
        this.M().r().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$observeViewModel$3(this)));
        androidx.lifecycle.LiveData v0_7 = this.M().q();
        androidx.lifecycle.LifecycleOwner v1_2 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$a v4_1 = new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$a;
        v4_1(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$observeViewModel$4(this));
        v0_7.observe(v1_2, v4_1);
        return;
    }

    private final void P(boolean p7)
    {
        com.yunke.home.ui.remotescript.create.n v0_0 = android.os.SystemClock.elapsedRealtime();
        if ((p7 != null) || ((v0_0 - this.d) >= 300)) {
            this.d = v0_0;
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).scrollContent.post(new com.yunke.home.ui.remotescript.create.n(this));
            return;
        } else {
            return;
        }
    }

    public static synthetic void Q(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.P(p1);
        return;
    }

    public static final void R(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if ((p1.isAdded()) && (p1.getView() != null)) {
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p1.getVb()).scrollContent.fullScroll(130);
        }
        return;
    }

    private final void S()
    {
        com.lihang.ShadowLayout v0_6 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).slBtnRetry;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "slBtnRetry");
        x.c.e(v0_6);
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.remotescript.create.j(this));
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).slBtnRetry.setOnClickListener(new com.yunke.home.ui.remotescript.create.k(this));
        return;
    }

    public static final void T(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p7, android.view.View p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        String v0_1 = "";
        StringBuilder v1_0 = 0;
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p7.M().r().getValue(), Boolean.TRUE)) {
            com.android.lib.base.utils.l v8_13 = p7.c;
            if ((v8_13 == null) || (v8_13.getId() <= 0)) {
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v7_5 = p7.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_5, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v7_5, "请先从商品库选择商品");
                return;
            } else {
                com.android.lib.base.utils.l v8_22;
                com.android.lib.base.utils.l v8_20 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p7.getVb()).etSaleGoods.getText();
                if (v8_20 == null) {
                    v8_22 = 0;
                } else {
                    com.android.lib.base.utils.l v8_21 = v8_20.toString();
                    if (v8_21 == null) {
                    } else {
                        v8_22 = kotlin.text.StringsKt__StringsKt.T0(v8_21).toString();
                    }
                }
                if (v8_22 == null) {
                    v8_22 = "";
                }
                if (!kotlin.text.StringsKt__StringsKt.W(v8_22)) {
                    String v3_7;
                    String v3_5 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p7.getVb()).etPrice.getText();
                    if (v3_5 == null) {
                        v3_7 = 0;
                    } else {
                        String v3_6 = v3_5.toString();
                        if (v3_6 == null) {
                        } else {
                            v3_7 = kotlin.text.StringsKt__StringsKt.T0(v3_6).toString();
                        }
                    }
                    if (v3_7 == null) {
                        v3_7 = "";
                    }
                    if (!kotlin.text.StringsKt__StringsKt.W(v3_7)) {
                        String v4_4 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p7.getVb()).etGoodsExtra.getText();
                        if (v4_4 != null) {
                            String v4_5 = v4_4.toString();
                            if (v4_5 != null) {
                                v1_0 = kotlin.text.StringsKt__StringsKt.T0(v4_5).toString();
                            }
                        }
                        if (v1_0 != null) {
                            v0_1 = v1_0;
                        }
                        if (!kotlin.text.StringsKt__StringsKt.W(v0_1)) {
                            StringBuilder v1_4 = new StringBuilder();
                            v1_4.append(v0_1);
                            v1_4.append("\n价格：");
                            v1_4.append(v3_7);
                            p7.M().n(v8_22, v1_4.toString());
                            return;
                        } else {
                            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v7_1 = p7.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_1, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v7_1, "请输入商品补充信息");
                            return;
                        }
                    } else {
                        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v7_2 = p7.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_2, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v7_2, "商品价格为空，请重新选择商品");
                        return;
                    }
                } else {
                    com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v7_3 = p7.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_3, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v7_3, "商品名称为空，请重新选择商品");
                    return;
                }
            }
        } else {
            com.android.lib.base.utils.l v8_8 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p7.getVb()).tvPromptResult.getText();
            if (v8_8 != null) {
                v1_0 = v8_8.toString();
            }
            if (v1_0 != null) {
                v0_1 = v1_0;
            }
            if (!kotlin.text.StringsKt__StringsKt.W(v0_1)) {
                p7.L(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$setupButton$1$1(p7, v0_1));
                return;
            } else {
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v7_4 = p7.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v7_4, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v7_4, "提示词为空，请重新生成");
                return;
            }
        }
    }

    public static final void U(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p1.getVb()).tvPromptResult.setText("");
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v2_2 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p1.getVb()).slBtnRetry;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "slBtnRetry");
        x.c.e(v2_2);
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p1.getVb()).tvBtn.setText("生成提示词");
        p1.M().C();
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) p1.getVb()).slBtn.performClick();
        return;
    }

    public static final void W(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        android.content.Intent v6_2 = new android.content.Intent(p5.requireContext(), com.yunke.home.ui.goods.GoodsChooseActivity);
        long v0_4 = p5.c;
        if (v0_4 != 0) {
            long v0_1 = Long.valueOf(v0_4.getId());
            if (v0_1.longValue() <= 0) {
                v0_1 = 0;
            }
            if (v0_1 != 0) {
                v6_2.putExtra("preselected_goods_id", v0_1.longValue());
            }
        }
        p5.f.launch(v6_2);
        return;
    }

    private final void X()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment$b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptPromptFragment.N(p0, p1);
        return;
    }

    public final void J(com.yunke.home.model.response.GoodsBean p14)
    {
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).etSaleGoods.setText(p14.getName());
        if (p14.getPrice() <= 0) {
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).etPrice.setText("");
        } else {
            ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).etPrice.setText(String.valueOf((((double) p14.getPrice()) / 4636737291354636288)));
        }
        java.util.ArrayList v4_1 = new java.util.ArrayList();
        if (p14.getOriginPrice() > 0) {
            String v5_2 = (((double) p14.getOriginPrice()) / 4636737291354636288);
            String v0_13 = new StringBuilder();
            v0_13.append("原价：¥");
            v0_13.append(v5_2);
            v4_1.add(v0_13.toString());
        }
        String v0_15 = p14.getFirstCategory();
        String v1_0 = 0;
        if (v0_15 != null) {
            if (kotlin.text.StringsKt__StringsKt.W(v0_15)) {
                v0_15 = 0;
            }
            if (v0_15 != null) {
                StringBuilder v2_2 = new StringBuilder();
                v2_2.append("类目：");
                v2_2.append(v0_15);
                v4_1.add(v2_2.toString());
            }
        }
        String v0_17 = p14.getSaleTips();
        if (v0_17 != null) {
            if (kotlin.text.StringsKt__StringsKt.W(v0_17)) {
                v0_17 = 0;
            }
            if (v0_17 != null) {
                StringBuilder v2_5 = new StringBuilder();
                v2_5.append("卖点：");
                v2_5.append(v0_17);
                v4_1.add(v2_5.toString());
            }
        }
        String v0_19 = p14.getDiscounts();
        if (v0_19 != null) {
            if (kotlin.text.StringsKt__StringsKt.W(v0_19)) {
                v0_19 = 0;
            }
            if (v0_19 != null) {
                StringBuilder v2_8 = new StringBuilder();
                v2_8.append("优惠福利：");
                v2_8.append(v0_19);
                v4_1.add(v2_8.toString());
            }
        }
        String v14_5 = p14.getSalesGuarantee();
        if (v14_5 != null) {
            if (!kotlin.text.StringsKt__StringsKt.W(v14_5)) {
                v1_0 = v14_5;
            }
            if (v1_0 != null) {
                String v14_2 = new StringBuilder();
                v14_2.append("售后保障：");
                v14_2.append(v1_0);
                v4_1.add(v14_2.toString());
            }
        }
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).etGoodsExtra.setText(kotlin.collections.CollectionsKt___CollectionsKt.k0(v4_1, "；\n", 0, 0, 0, 0, 0, 62, 0));
        return;
    }

    public final Integer K()
    {
        return ((Integer) this.b.getValue());
    }

    public final void L(j4.l p7)
    {
        String v0_0 = this.c;
        Long v1 = 0;
        if (v0_0 != null) {
            String v0_3 = Long.valueOf(v0_0.getId());
            if (v0_3.longValue() > 0) {
                v1 = v0_3;
            }
        }
        if (v1 != null) {
            p7.invoke(v1);
            return;
        } else {
            android.content.Context v6_1 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v6_1, "请先从商品库选择商品");
            return;
        }
    }

    public final void V()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).tvChooseGoods.setOnClickListener(new com.yunke.home.ui.remotescript.create.l(this));
        return;
    }

    public final void Y(boolean p2)
    {
        int v1_1;
        android.widget.EditText v0_2 = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).tvPromptResult;
        if (!p2) {
            v1_1 = 0;
        } else {
            v1_1 = this.e;
        }
        v0_2.setKeyListener(v1_1);
        v0_2.setFocusable(p2);
        v0_2.setFocusableInTouchMode(p2);
        v0_2.setCursorVisible(p2);
        return;
    }

    public void onViewPrepared(android.view.View p1, android.os.Bundle p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "view");
        this.e = ((com.yunke.home.databinding.FragmentLiveScriptPromptBinding) this.getVb()).tvPromptResult.getKeyListener();
        this.Y(0);
        this.X();
        this.V();
        this.S();
        this.O();
        return;
    }
}
