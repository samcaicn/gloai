package com.yunke.home.ui.remotescript.create;
public final class LiveScriptGenerateFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$Companion Companion;
    public final kotlin.c a;
    public final String[] b;
    public int c;
    public final String[] d;
    public int e;
    public final String[] f;
    public int g;
    public Long h;
    public Integer i;
    public long j;
    public android.text.method.KeyListener k;

    static LiveScriptGenerateFragment()
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.Companion = new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$Companion(0);
        return;
    }

    public LiveScriptGenerateFragment()
    {
        int v0_6 = kotlin.d.b(kotlin.LazyThreadSafetyMode.NONE, new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$special$$inlined$viewModels$default$2(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$special$$inlined$viewModels$default$1(this)));
        this.a = androidx.fragment.app.FragmentViewModelLazyKt.createViewModelLazy(this, kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.remotescript.CreateLiveScriptViewModel), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$special$$inlined$viewModels$default$3(v0_6), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$special$$inlined$viewModels$default$4(0, v0_6), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$special$$inlined$viewModels$default$5(this, v0_6));
        this.b = new String[] {"幽默风趣", "专业硬核", "情感共鸣", "激情营销"});
        this.c = -1;
        this.d = new String[] {"男", "女"});
        this.e = -1;
        this.f = new String[] {"10%-25%", "25%-50%", "50%-70%"});
        this.g = -1;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.a0(p0, p1, p2);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.T(p0, p1);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.X(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.Y(p0, p1, p2);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.U(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.b0(p0, p1);
        return;
    }

    public static synthetic void G(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.c0(p0, p1, p2);
        return;
    }

    public static synthetic void H(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.R(p0);
        return;
    }

    public static final synthetic Integer I(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0)
    {
        return p0.i;
    }

    public static final synthetic com.yunke.home.ui.remotescript.CreateLiveScriptViewModel J(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0)
    {
        return p0.N();
    }

    public static final synthetic void K(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, boolean p1)
    {
        p0.P(p1);
        return;
    }

    public static final synthetic void L(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, long p1)
    {
        p0.j = p1;
        return;
    }

    public static final synthetic void M(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, boolean p1)
    {
        p0.f0(p1);
        return;
    }

    private final void O()
    {
        this.N().y().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$observeViewModel$1(this)));
        this.N().z().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$observeViewModel$2(this)));
        this.N().x().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$observeViewModel$3(this)));
        this.N().w().observe(this.getViewLifecycleOwner(), new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$observeViewModel$4(this)));
        androidx.lifecycle.MutableLiveData v0_9 = this.N().v();
        androidx.lifecycle.LifecycleOwner v1_3 = this.getViewLifecycleOwner();
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a v4_1 = new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$a;
        v4_1(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$observeViewModel$5(this));
        v0_9.observe(v1_3, v4_1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, boolean p1, int p2, Object p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        p0.P(p1);
        return;
    }

    public static final void R(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        try {
            if (p1.isAdded()) {
                if (p1.getView() != null) {
                    ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).scrollContent.fullScroll(130);
                } else {
                }
            }
        } catch (Exception) {
        }
        return;
    }

    public static final void T(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvScriptResult.setText("");
        com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v2_2 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).slBtnRetry;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_2, "slBtnRetry");
        x.c.e(v2_2);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvBtn.setText("生成提示词");
        p1.N().D();
        p1.e0();
        return;
    }

    public static final void U(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p4, android.view.View p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "this$0");
        if (!kotlin.jvm.internal.Intrinsics.areEqual(p4.N().x().getValue(), Boolean.TRUE)) {
            p4.e0();
            return;
        } else {
            com.android.lib.base.utils.l v5_6;
            com.android.lib.base.utils.l v5_5 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p4.getVb()).tvScriptResult.getText();
            com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v0_0 = 0;
            if (v5_5 == null) {
                v5_6 = 0;
            } else {
                v5_6 = v5_5.toString();
            }
            String v1 = "";
            if (v5_6 == null) {
                v5_6 = "";
            }
            int v2_0 = p4.i;
            if (v2_0 == 0) {
                com.yunke.home.ui.remotescript.CreateLiveScriptViewModel v0_3 = p4.requireActivity().getIntent().getStringExtra("room_id");
                if (v0_3 != null) {
                    v1 = v0_3;
                }
                p4.N().E(v1, p4.h, v5_6);
                return;
            } else {
                String v3_3 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p4.getVb()).etScriptTitle.getText();
                if (v3_3 != null) {
                    String v3_4 = v3_3.toString();
                    if (v3_4 != null) {
                        v0_0 = kotlin.text.StringsKt__StringsKt.T0(v3_4).toString();
                    }
                }
                if (v0_0 != null) {
                    v1 = v0_0;
                }
                if (!kotlin.text.StringsKt__StringsKt.W(v1)) {
                    p4.N().F(v2_0.intValue(), v1, p4.h, v5_6);
                    return;
                } else {
                    Long v4_3 = p4.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_3, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v4_3, "请输入剧本标题");
                    return;
                }
            }
        }
    }

    public static final void X(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new androidx.appcompat.app.AlertDialog$Builder(p2.requireContext()).setTitle("选择主播风格").setItems(((CharSequence[]) p2.b), new com.yunke.home.ui.remotescript.create.h(p2)).show();
        return;
    }

    public static final void Y(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.c = p3;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvStyle.setText(p1.b[p3]);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvStyle.setTextColor(androidx.core.content.ContextCompat.getColor(p1.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    public static final void Z(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new androidx.appcompat.app.AlertDialog$Builder(p2.requireContext()).setTitle("选择主播性别").setItems(((CharSequence[]) p2.d), new com.yunke.home.ui.remotescript.create.g(p2)).show();
        return;
    }

    public static final void a0(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.e = p3;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvAnchorFeature.setText(p1.d[p3]);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvAnchorFeature.setTextColor(androidx.core.content.ContextCompat.getColor(p1.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    public static final void b0(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new androidx.appcompat.app.AlertDialog$Builder(p2.requireContext()).setTitle("选择剧本改写率").setItems(((CharSequence[]) p2.f), new com.yunke.home.ui.remotescript.create.i(p2)).show();
        return;
    }

    public static final void c0(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p1, android.content.DialogInterface p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.g = p3;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvRewriteProportion.setText(p1.f[p3]);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) p1.getVb()).tvRewriteProportion.setTextColor(androidx.core.content.ContextCompat.getColor(p1.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    private final void d0()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment$b(this));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.remotescript.create.LiveScriptGenerateFragment.Z(p0, p1);
        return;
    }

    public final com.yunke.home.ui.remotescript.CreateLiveScriptViewModel N()
    {
        return ((com.yunke.home.ui.remotescript.CreateLiveScriptViewModel) this.a.getValue());
    }

    public final void P(boolean p7)
    {
        com.yunke.home.ui.remotescript.create.d v0_0 = android.os.SystemClock.elapsedRealtime();
        if ((p7 != null) || ((v0_0 - this.j) >= 300)) {
            this.j = v0_0;
            ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).scrollContent.post(new com.yunke.home.ui.remotescript.create.d(this));
            return;
        } else {
            return;
        }
    }

    public final void S()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).slBtnRetry.setVisibility(8);
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).slBtnRetry.setOnClickListener(new com.yunke.home.ui.remotescript.create.e(this));
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.remotescript.create.f(this));
        return;
    }

    public final void V()
    {
        int v0_1;
        if (this.i == null) {
            v0_1 = 0;
        } else {
            v0_1 = 1;
        }
        String v1_3 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvScriptTitleLabel;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "tvScriptTitleLabel");
        x.c.s(v1_3, v0_1);
        android.widget.EditText v3_3 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).etScriptTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_3, "etScriptTitle");
        x.c.s(v3_3, v0_1);
        return;
    }

    public final void W()
    {
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvStyle.setOnClickListener(new com.yunke.home.ui.remotescript.create.a(this));
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvAnchorFeature.setOnClickListener(new com.yunke.home.ui.remotescript.create.b(this));
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvRewriteProportion.setOnClickListener(new com.yunke.home.ui.remotescript.create.c(this));
        return;
    }

    public final void e0()
    {
        String[] v0_3;
        String[] v0_20 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).etPrompt.getText();
        int v1_3 = 0;
        if (v0_20 == null) {
            v0_3 = 0;
        } else {
            String[] v0_33 = v0_20.toString();
            if (v0_33 == null) {
            } else {
                v0_3 = kotlin.text.StringsKt__StringsKt.T0(v0_33).toString();
            }
        }
        String v5;
        if (v0_3 != null) {
            v5 = v0_3;
        } else {
            v5 = "";
        }
        if (!kotlin.text.StringsKt__StringsKt.W(v5)) {
            if (this.c >= 0) {
                if (this.e >= 0) {
                    if (this.g >= 0) {
                        String[] v0_17;
                        String[] v0_15 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).etNum.getText();
                        if (v0_15 == null) {
                            v0_17 = 0;
                        } else {
                            String[] v0_16 = v0_15.toString();
                            if (v0_16 == null) {
                            } else {
                                v0_17 = kotlin.text.StringsKt__StringsKt.T0(v0_16).toString();
                            }
                        }
                        if (v0_17 == null) {
                            v0_17 = "";
                        }
                        String[] v0_21;
                        String[] v0_19 = kotlin.text.s.l(v0_17);
                        if (v0_19 == null) {
                            v0_21 = 0;
                        } else {
                            v0_21 = v0_19.intValue();
                        }
                        int v4 = v0_21;
                        if ((2000 > v4) || (v4 >= 50001)) {
                            int v10_4 = this.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_4, "requireContext(...)");
                            com.android.lib.base.utils.l.a.d(v10_4, "生成字数需在2000-50000之间");
                            return;
                        } else {
                            String[] v0_28 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).etAudience.getText();
                            if (v0_28 != null) {
                                String[] v0_29 = v0_28.toString();
                                if (v0_29 != null) {
                                    v1_3 = kotlin.text.StringsKt__StringsKt.T0(v0_29).toString();
                                }
                            }
                            String v9;
                            if (v1_3 != 0) {
                                v9 = v1_3;
                            } else {
                                v9 = "";
                            }
                            this.N().o(v4, v5, this.b[this.c], this.f[this.g], this.d[this.e], v9);
                            return;
                        }
                    } else {
                        int v10_6 = this.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_6, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v10_6, "请选择剧本改写率");
                        return;
                    }
                } else {
                    int v10_1 = this.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_1, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v10_1, "请选择主播性别");
                    return;
                }
            } else {
                int v10_2 = this.requireContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_2, "requireContext(...)");
                com.android.lib.base.utils.l.a.d(v10_2, "请选择主播风格");
                return;
            }
        } else {
            int v10_3 = this.requireContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v10_3, "requireContext(...)");
            com.android.lib.base.utils.l.a.d(v10_3, "提示词为空");
            return;
        }
    }

    public final void f0(boolean p2)
    {
        int v1_1;
        android.widget.EditText v0_2 = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvScriptResult;
        if (!p2) {
            v1_1 = 0;
        } else {
            v1_1 = this.k;
        }
        v0_2.setKeyListener(v1_1);
        v0_2.setFocusable(p2);
        v0_2.setFocusableInTouchMode(p2);
        v0_2.setCursorVisible(p2);
        return;
    }

    public void onViewPrepared(android.view.View p4, android.os.Bundle p5)
    {
        int v4_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "view");
        int v4_2 = this.getArguments();
        Integer v5_1 = 0;
        if (v4_2 == 0) {
            v4_1 = 0;
        } else {
            v4_1 = v4_2.getString("prompt");
        }
        if (v4_1 == 0) {
            v4_1 = "";
        }
        Integer v0_1;
        Integer v0_0 = this.getArguments();
        if (v0_0 == null) {
            v0_1 = 0;
        } else {
            v0_1 = Long.valueOf(v0_0.getLong("goods_id"));
        }
        this.h = v0_1;
        Integer v0_3 = this.getArguments();
        if (v0_3 != null) {
            Integer v0_5 = Integer.valueOf(v0_3.getInt("category_id", -1));
            if (v0_5.intValue() > 0) {
                v5_1 = v0_5;
            }
        }
        this.i = v5_1;
        ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).etPrompt.setText(v4_1);
        this.k = ((com.yunke.home.databinding.FragmentLiveScriptGenerateBinding) this.getVb()).tvScriptResult.getKeyListener();
        this.f0(0);
        this.d0();
        this.W();
        this.S();
        this.V();
        this.O();
        return;
    }
}
