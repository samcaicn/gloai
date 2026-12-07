package com.yunke.home.ui.script.create;
public final class CreateScriptFragment extends com.android.lib.base.fragment.BaseUIFragment {
    public static final com.yunke.home.ui.script.create.CreateScriptFragment$Companion Companion;
    public final String[] a;
    public int b;
    public final String[] c;
    public int d;
    public String e;
    public String f;
    public java.util.List g;
    public com.yunke.home.model.response.GoodsBean h;
    public boolean i;
    public boolean j;
    public final androidx.activity.result.ActivityResultLauncher k;
    public final androidx.activity.result.ActivityResultLauncher l;
    public final androidx.activity.result.ActivityResultLauncher m;
    public final androidx.activity.result.ActivityResultLauncher n;

    static CreateScriptFragment()
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.Companion = new com.yunke.home.ui.script.create.CreateScriptFragment$Companion(0);
        return;
    }

    public CreateScriptFragment()
    {
        this.a = new String[] {"电商带货直播", "本地生活团购直播", "线索转化直播", "知识付费直播", "品牌品宣直播"});
        this.b = -1;
        this.c = new String[] {"通用带货风", "文采风", "种草风"});
        this.d = -1;
        this.g = new java.util.ArrayList();
        androidx.activity.result.ActivityResultLauncher v0_5 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.create.k(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "registerForActivityResult(...)");
        this.k = v0_5;
        androidx.activity.result.ActivityResultLauncher v0_8 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.create.l(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_8, "registerForActivityResult(...)");
        this.l = v0_8;
        androidx.activity.result.ActivityResultLauncher v0_11 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.create.m(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_11, "registerForActivityResult(...)");
        this.m = v0_11;
        androidx.activity.result.ActivityResultLauncher v0_14 = this.registerForActivityResult(new androidx.activity.result.contract.ActivityResultContracts$StartActivityForResult(), new com.yunke.home.ui.script.create.n(this));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_14, "registerForActivityResult(...)");
        this.n = v0_14;
        return;
    }

    public static synthetic void A(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.Z(p0, p1, p2);
        return;
    }

    public static synthetic void B(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.content.DialogInterface p1, int p2)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.e0(p0, p1, p2);
        return;
    }

    public static synthetic void C(com.yunke.home.ui.script.create.CreateScriptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.P(p0, p1);
        return;
    }

    public static synthetic void D(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.S(p0, p1);
        return;
    }

    public static synthetic void E(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.U(p0, p1);
        return;
    }

    public static synthetic void F(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.b0(p0, p1);
        return;
    }

    public static synthetic void G(com.yunke.home.ui.script.create.CreateScriptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.Q(p0, p1);
        return;
    }

    public static synthetic void H(com.yunke.home.ui.script.create.CreateScriptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.N(p0, p1);
        return;
    }

    public static synthetic void I(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.W(p0, p1);
        return;
    }

    public static synthetic void J(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.d0(p0, p1);
        return;
    }

    public static synthetic void K(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.Y(p0, p1);
        return;
    }

    public static final synthetic boolean L(com.yunke.home.ui.script.create.CreateScriptFragment p0)
    {
        return p0.j;
    }

    public static final synthetic com.yunke.home.model.response.GoodsBean M(com.yunke.home.ui.script.create.CreateScriptFragment p0)
    {
        return p0.h;
    }

    public static final void N(com.yunke.home.ui.script.create.CreateScriptFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            java.util.List v3_1 = com.yunke.home.ui.newai.dataset.DatasetChooseActivity.Companion.getResultDatasets(p3.getData());
            p2.g.clear();
            p2.g.addAll(v3_1);
            p2.g0();
            return;
        } else {
            return;
        }
    }

    public static final void O(com.yunke.home.ui.script.create.CreateScriptFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            com.yunke.home.model.response.GoodsBean v3_1 = com.yunke.home.ui.goods.GoodsChooseActivity.Companion.getResultGoods(p3.getData());
            if (v3_1 != null) {
                p2.h = v3_1;
                p2.h0();
                return;
            }
        }
        return;
    }

    public static final void P(com.yunke.home.ui.script.create.CreateScriptFragment p2, androidx.activity.result.ActivityResult p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        if (p3.getResultCode() == -1) {
            int v0_7 = p3.getData();
            if (v0_7 != 0) {
                int v0_1 = v0_7.getStringExtra("model_id");
                if (v0_1 != 0) {
                    android.widget.TextView v3_2;
                    android.widget.TextView v3_1 = p3.getData();
                    if (v3_1 == null) {
                        v3_2 = "";
                    } else {
                        v3_2 = v3_1.getStringExtra("model_name");
                        if (v3_2 == null) {
                        }
                    }
                    p2.e = v0_1;
                    p2.f = v3_2;
                    if (kotlin.text.StringsKt__StringsKt.W(v3_2)) {
                        v3_2 = "请选择模型";
                    }
                    ((com.yunke.home.databinding.FragmentCreateScriptBinding) p2.getVb()).tvModel.setText(v3_2);
                    ((com.yunke.home.databinding.FragmentCreateScriptBinding) p2.getVb()).tvModel.setTextColor(androidx.core.content.ContextCompat.getColor(p2.requireContext(), com.yunke.home.R$color.color_33));
                }
            }
        }
        return;
    }

    public static final void Q(com.yunke.home.ui.script.create.CreateScriptFragment p7, androidx.activity.result.ActivityResult p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        if (p8.getResultCode() == -1) {
            String v8_2 = p8.getData();
            if (v8_2 != null) {
                String v8_1 = v8_2.getStringExtra("script_content");
                if ((v8_1 != null) && (p7.i)) {
                    kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(p7), 0, 0, new com.yunke.home.ui.script.create.CreateScriptFragment$scriptGenerateLauncher$1$1(p7, v8_1, 0), 3, 0);
                }
            }
        }
        return;
    }

    public static final void S(com.yunke.home.ui.script.create.CreateScriptFragment p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.content.Intent v4_3 = p3.g;
        String v0_2 = new java.util.ArrayList(kotlin.collections.p.t(v4_3, 10));
        android.content.Intent v4_4 = v4_3.iterator();
        while (v4_4.hasNext()) {
            v0_2.add(((com.yunke.home.model.response.Dataset) v4_4.next()).getId());
        }
        android.content.Intent v4_2 = new android.content.Intent(p3.requireContext(), com.yunke.home.ui.newai.dataset.DatasetChooseActivity);
        if (!v0_2.isEmpty()) {
            v4_2.putStringArrayListExtra("preselected_dataset_ids", new java.util.ArrayList(v0_2));
        }
        p3.m.launch(v4_2);
        return;
    }

    public static final void U(com.yunke.home.ui.script.create.CreateScriptFragment p6, android.view.View p7)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "this$0");
        com.android.lib.base.utils.l v7_3 = p6.b;
        if ((v7_3 >= null) && (v7_3 < 5)) {
            com.android.lib.base.utils.l v7_6 = p6.d;
            if ((v7_6 >= null) && (v7_6 < 3)) {
                com.android.lib.base.utils.l v7_2 = p6.f;
                if ((v7_2 != null) && (!kotlin.text.StringsKt__StringsKt.W(v7_2))) {
                    String v2_3 = com.yunke.home.ui.script.create.y.a.c(p6.b, p6.d, p6.h);
                    if (v2_3 != null) {
                        if (!p6.i) {
                            android.content.Context v6_2 = p6.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_2, "requireContext(...)");
                            com.yunke.home.ui.script.create.ScriptGenerateActivity.Companion.start(v6_2, v2_3, v7_2);
                            return;
                        } else {
                            com.yunke.home.ui.script.create.ScriptGenerateActivity$Companion v0_3 = p6.k;
                            android.content.Context v6_3 = p6.requireContext();
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_3, "requireContext(...)");
                            v0_3.launch(com.yunke.home.ui.script.create.ScriptGenerateActivity.Companion.intentForReturn(v6_3, v2_3, v7_2));
                            return;
                        }
                    } else {
                        android.content.Context v6_5 = p6.requireContext();
                        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_5, "requireContext(...)");
                        com.android.lib.base.utils.l.a.d(v6_5, "请先选择直播类型和剧本风格");
                        return;
                    }
                } else {
                    android.content.Context v6_6 = p6.requireContext();
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_6, "requireContext(...)");
                    com.android.lib.base.utils.l.a.d(v6_6, "请先选择模型");
                    return;
                }
            }
        }
        android.content.Context v6_1 = p6.requireContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_1, "requireContext(...)");
        com.android.lib.base.utils.l.a.d(v6_1, "请先选择直播类型和剧本风格");
        return;
    }

    public static final void W(com.yunke.home.ui.script.create.CreateScriptFragment p5, android.view.View p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "this$0");
        android.content.Intent v6_2 = new android.content.Intent(p5.requireContext(), com.yunke.home.ui.goods.GoodsChooseActivity);
        long v0_4 = p5.h;
        if (v0_4 != 0) {
            long v0_1 = Long.valueOf(v0_4.getId());
            if (v0_1.longValue() <= 0) {
                v0_1 = 0;
            }
            if (v0_1 != 0) {
                v6_2.putExtra("preselected_goods_id", v0_1.longValue());
            }
        }
        p5.n.launch(v6_2);
        return;
    }

    public static final void Y(com.yunke.home.ui.script.create.CreateScriptFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new androidx.appcompat.app.AlertDialog$Builder(p2.requireContext()).setTitle("选择直播类型").setItems(((CharSequence[]) p2.a), new com.yunke.home.ui.script.create.f(p2)).show();
        return;
    }

    public static final void Z(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.b = p2;
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) p0.getVb()).tvLiveType.setText(((String) kotlin.collections.i.G(p0.a, p2)));
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) p0.getVb()).tvLiveType.setTextColor(androidx.core.content.ContextCompat.getColor(p0.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    public static final void b0(com.yunke.home.ui.script.create.CreateScriptFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        android.content.Intent v3_2 = new android.content.Intent(p2.requireContext(), com.yunke.home.ui.newai.model.NewAiModelChooseActivity);
        String v0_1 = p2.e;
        if (v0_1 != null) {
            v3_2.putExtra("selected_model_id", v0_1);
        }
        p2.l.launch(v3_2);
        return;
    }

    public static final void d0(com.yunke.home.ui.script.create.CreateScriptFragment p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        new androidx.appcompat.app.AlertDialog$Builder(p2.requireContext()).setTitle("选择剧本风格").setItems(((CharSequence[]) p2.c), new com.yunke.home.ui.script.create.e(p2)).show();
        return;
    }

    public static final void e0(com.yunke.home.ui.script.create.CreateScriptFragment p0, android.content.DialogInterface p1, int p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.d = p2;
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) p0.getVb()).tvScriptStyle.setText(((String) kotlin.collections.i.G(p0.c, p2)));
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) p0.getVb()).tvScriptStyle.setTextColor(androidx.core.content.ContextCompat.getColor(p0.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    private final void f0()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).titleBar.t(new com.yunke.home.ui.script.create.CreateScriptFragment$a(this));
        return;
    }

    private final void g0()
    {
        android.widget.TextView v0_2;
        android.widget.TextView v0_3 = this.g.size();
        int v1_3 = ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvDataset;
        if (v0_3 != null) {
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append("已选 ");
            v2_1.append(v0_3);
            v2_1.append(" 个知识库，点击可修改");
            v0_2 = v2_1.toString();
        } else {
            v0_2 = "请选择知识库";
        }
        v1_3.setText(v0_2);
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvDataset.setTextColor(androidx.core.content.ContextCompat.getColor(this.requireContext(), com.yunke.home.R$color.color_33));
        return;
    }

    public static synthetic void z(com.yunke.home.ui.script.create.CreateScriptFragment p0, androidx.activity.result.ActivityResult p1)
    {
        com.yunke.home.ui.script.create.CreateScriptFragment.O(p0, p1);
        return;
    }

    public final void R()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvDataset.setOnClickListener(new com.yunke.home.ui.script.create.o(this));
        return;
    }

    public final void T()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).slBtn.setOnClickListener(new com.yunke.home.ui.script.create.d(this));
        return;
    }

    public final void V()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).clGoods.setOnClickListener(new com.yunke.home.ui.script.create.g(this));
        return;
    }

    public final void X()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvLiveType.setOnClickListener(new com.yunke.home.ui.script.create.h(this));
        return;
    }

    public final void a0()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvModel.setOnClickListener(new com.yunke.home.ui.script.create.i(this));
        return;
    }

    public final void c0()
    {
        ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvScriptStyle.setOnClickListener(new com.yunke.home.ui.script.create.j(this));
        return;
    }

    public final void h0()
    {
        com.bumptech.glide.RequestBuilder v0_0 = this.h;
        if (v0_0 != null) {
            String v4_1;
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsPlaceholder.setVisibility(8);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).ivGoodsThumb.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsName.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsPrice.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsName.setText(v0_0.getName());
            com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions v1_15 = ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsPrice;
            boolean v2_4 = (((double) v0_0.getPrice()) / 4636737291354636288);
            if (v0_0.getOriginPrice() <= 0) {
                v4_1 = "";
            } else {
                String v6_3 = (((double) v0_0.getOriginPrice()) / 4636737291354636288);
                String v4_3 = new StringBuilder();
                v4_3.append(" 原价¥");
                v4_3.append(v6_3);
                v4_1 = v4_3.toString();
            }
            com.bumptech.glide.RequestBuilder v0_11;
            StringBuilder v5_2 = new StringBuilder();
            v5_2.append("¥");
            v5_2.append(v2_4);
            v5_2.append(v4_1);
            v1_15.setText(v5_2.toString());
            com.bumptech.glide.RequestBuilder v0_10 = v0_0.getMainPicPaths();
            if (v0_10 == null) {
                v0_11 = 0;
            } else {
                v0_11 = ((String) kotlin.collections.CollectionsKt___CollectionsKt.d0(v0_10));
            }
            if ((v0_11 != null) && (!kotlin.text.StringsKt__StringsKt.W(v0_11))) {
                ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this).load(v0_11).transition(com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions.withCrossFade()).centerCrop()).into(((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).ivGoodsThumb);
                return;
            } else {
                ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).ivGoodsThumb.setImageDrawable(0);
                return;
            }
        } else {
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsPlaceholder.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).ivGoodsThumb.setVisibility(8);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsName.setVisibility(8);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvGoodsPrice.setVisibility(8);
            return;
        }
    }

    public void onViewPrepared(android.view.View p2, android.os.Bundle p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "view");
        androidx.constraintlayout.widget.ConstraintLayout v2_5 = this.getArguments();
        if (v2_5 != null) {
            androidx.constraintlayout.widget.ConstraintLayout v2_19 = ((com.yunke.home.model.response.GoodsBean) v2_5.getParcelable("goods"));
            if (v2_19 != null) {
                this.h = v2_19;
            }
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_2;
        androidx.constraintlayout.widget.ConstraintLayout v2_1 = this.getArguments();
        if (v2_1 == null) {
            v2_2 = 0;
        } else {
            v2_2 = v2_1.getBoolean("return_script_mode", 0);
        }
        androidx.constraintlayout.widget.ConstraintLayout v2_4;
        this.i = v2_2;
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = this.getArguments();
        if (v2_3 == null) {
            v2_4 = 0;
        } else {
            v2_4 = v2_3.getBoolean("return_content_only", 0);
        }
        this.j = v2_4;
        if ((this.h == null) && (v2_4 == null)) {
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvSectionGoods.setVisibility(0);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).clGoods.setVisibility(0);
            this.V();
            this.h0();
        } else {
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).tvSectionGoods.setVisibility(8);
            ((com.yunke.home.databinding.FragmentCreateScriptBinding) this.getVb()).clGoods.setVisibility(8);
        }
        this.f0();
        this.X();
        this.c0();
        this.a0();
        this.R();
        this.T();
        return;
    }
}
