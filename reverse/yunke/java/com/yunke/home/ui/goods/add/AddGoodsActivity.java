package com.yunke.home.ui.goods.add;
public final class AddGoodsActivity extends com.android.lib.base.activity.BaseActivity {
    public static final com.yunke.home.ui.goods.add.AddGoodsActivity$Companion Companion;
    public com.yunke.home.databinding.ActivityAddGoodsBinding a;
    public final kotlin.c b;
    public final java.util.List c;
    public final java.util.List d;
    public String e;
    public String f;
    public Long g;
    public int h;

    static AddGoodsActivity()
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.Companion = new com.yunke.home.ui.goods.add.AddGoodsActivity$Companion(0);
        return;
    }

    public AddGoodsActivity()
    {
        this.b = new androidx.lifecycle.ViewModelLazy(kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(com.yunke.home.ui.goods.add.AddGoodsViewModel), new com.yunke.home.ui.goods.add.AddGoodsActivity$special$$inlined$viewModels$default$2(this), new com.yunke.home.ui.goods.add.AddGoodsActivity$special$$inlined$viewModels$default$1(this), new com.yunke.home.ui.goods.add.AddGoodsActivity$special$$inlined$viewModels$default$3(0, this));
        this.c = new java.util.ArrayList();
        this.d = new java.util.ArrayList();
        return;
    }

    public static final synthetic com.yunke.home.ui.goods.add.AddGoodsViewModel A(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.H();
    }

    public static final synthetic boolean B(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.I();
    }

    public static final synthetic void C(com.yunke.home.ui.goods.add.AddGoodsActivity p0, com.yunke.home.model.response.GoodsBean p1)
    {
        p0.K(p1);
        return;
    }

    public static final synthetic void D(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        p0.L();
        return;
    }

    public static final synthetic void E(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        p0.M();
        return;
    }

    public static final void G(int p0, java.util.List p1, j4.a p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$pathList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$onRemove");
        if ((p0 >= 0) && (p0 < p1.size())) {
            p1.remove(p0);
            p2.invoke();
        }
        return;
    }

    public static final void O(com.yunke.home.ui.goods.add.AddGoodsActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        android.app.AlertDialog$Builder v0_4 = new String[0];
        String[] v4_4 = ((String[]) com.yunke.home.ui.goods.b.a.a().toArray(v0_4));
        new android.app.AlertDialog$Builder(p3).setTitle("选择一级类目").setItems(((CharSequence[]) v4_4), new com.yunke.home.ui.goods.add.h(p3, v4_4)).show();
        return;
    }

    public static final void P(com.yunke.home.ui.goods.add.AddGoodsActivity p1, String[] p2, android.content.DialogInterface p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$items");
        p1.e = ((String) kotlin.collections.i.G(p2, p4));
        android.widget.TextView v2_1 = 0;
        p1.f = 0;
        int v3_1 = p1.a;
        if (v3_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_1 = 0;
        }
        v3_1.tvCategory1.setText(p1.e);
        int v3_3 = p1.a;
        if (v3_3 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_3 = 0;
        }
        v3_3.tvCategory1.setTextColor(androidx.core.content.ContextCompat.getColor(p1, com.yunke.home.R$color.color_33));
        int v3_6 = p1.a;
        if (v3_6 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v3_6 = 0;
        }
        v3_6.tvCategory2.setText("请选择二级类目");
        int v3_8 = p1.a;
        if (v3_8 != 0) {
            v2_1 = v3_8;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v2_1.tvCategory2.setTextColor(androidx.core.content.ContextCompat.getColor(p1, com.yunke.home.R$color.color_99));
        return;
    }

    public static final void Q(com.yunke.home.ui.goods.add.AddGoodsActivity p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        String v4_3 = p3.e;
        if (v4_3 != null) {
            kotlin.jvm.internal.Intrinsics.checkNotNull(v4_3);
            CharSequence[] v1_5 = new String[0];
            String v4_2 = ((String[]) com.yunke.home.ui.goods.b.a.b(v4_3).toArray(v1_5));
            if (v4_2.length != 0) {
                new android.app.AlertDialog$Builder(p3).setTitle("选择二级类目").setItems(((CharSequence[]) v4_2), new com.yunke.home.ui.goods.add.g(p3, v4_2)).show();
                return;
            } else {
                android.widget.Toast.makeText(p3, "暂无二级类目", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(p3, "请先选择一级类目", 0).show();
            return;
        }
    }

    public static final void R(com.yunke.home.ui.goods.add.AddGoodsActivity p1, String[] p2, android.content.DialogInterface p3, int p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$items");
        p1.f = ((String) kotlin.collections.i.G(p2, p4));
        android.widget.TextView v2_1 = p1.a;
        int v3_1 = 0;
        if (v2_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v2_1 = 0;
        }
        v2_1.tvCategory2.setText(p1.f);
        android.widget.TextView v2_3 = p1.a;
        if (v2_3 != null) {
            v3_1 = v2_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v3_1.tvCategory2.setTextColor(androidx.core.content.ContextCompat.getColor(p1, com.yunke.home.R$color.color_33));
        return;
    }

    public static final void U(com.yunke.home.ui.goods.add.AddGoodsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.d.size() < 10) {
            p1.J((10 - p1.d.size()), new com.yunke.home.ui.goods.add.AddGoodsActivity$setupDetailPics$1$1(p1));
            return;
        } else {
            android.widget.Toast.makeText(p1, "最多上传10张详情图", 0).show();
            return;
        }
    }

    public static final void W(com.yunke.home.ui.goods.add.AddGoodsActivity p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p1.c.size() < 5) {
            p1.J((5 - p1.c.size()), new com.yunke.home.ui.goods.add.AddGoodsActivity$setupMainPics$1$1(p1));
            return;
        } else {
            android.widget.Toast.makeText(p1, "最多上传5张主图", 0).show();
            return;
        }
    }

    public static final void X(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.Y();
        return;
    }

    public static synthetic void n(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.W(p0, p1);
        return;
    }

    public static synthetic void o(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.X(p0, p1);
        return;
    }

    public static synthetic void p(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.O(p0, p1);
        return;
    }

    public static synthetic void q(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.Q(p0, p1);
        return;
    }

    public static synthetic void r(int p0, java.util.List p1, j4.a p2, android.view.View p3)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.G(p0, p1, p2, p3);
        return;
    }

    public static synthetic void s(com.yunke.home.ui.goods.add.AddGoodsActivity p0, String[] p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.R(p0, p1, p2, p3);
        return;
    }

    public static synthetic void t(com.yunke.home.ui.goods.add.AddGoodsActivity p0, String[] p1, android.content.DialogInterface p2, int p3)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.P(p0, p1, p2, p3);
        return;
    }

    public static synthetic void u(com.yunke.home.ui.goods.add.AddGoodsActivity p0, android.view.View p1)
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity.U(p0, p1);
        return;
    }

    public static final synthetic java.util.List v(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.d;
    }

    public static final synthetic Long w(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.g;
    }

    public static final synthetic int x(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.h;
    }

    public static final synthetic java.util.List y(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.c;
    }

    public static final synthetic com.yunke.home.databinding.ActivityAddGoodsBinding z(com.yunke.home.ui.goods.add.AddGoodsActivity p0)
    {
        return p0.a;
    }

    public final android.widget.FrameLayout F(String p5, int p6, java.util.List p7, j4.a p8)
    {
        int v0_12 = ((int) (((float) 80) * this.getResources().getDisplayMetrics().density));
        android.widget.ImageView v1_2 = ((int) (((float) 8) * this.getResources().getDisplayMetrics().density));
        android.widget.FrameLayout v2_4 = new android.widget.FrameLayout(this);
        int v3_1 = new android.widget.LinearLayout$LayoutParams(v0_12, v0_12);
        v3_1.setMarginEnd(v1_2);
        v2_4.setLayoutParams(v3_1);
        int v0_3 = new android.widget.ImageView(this);
        v0_3.setLayoutParams(new android.widget.FrameLayout$LayoutParams(-1, -1));
        v0_3.setScaleType(android.widget.ImageView$ScaleType.CENTER_CROP);
        ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this).load(p5).centerCrop()).into(v0_3);
        v2_4.addView(v0_3);
        int v5_7 = ((int) (((float) 24) * this.getResources().getDisplayMetrics().density));
        int v0_10 = ((int) (((float) 4) * this.getResources().getDisplayMetrics().density));
        android.widget.ImageView v1_14 = new android.widget.ImageView(this);
        com.yunke.home.ui.goods.add.a v4_1 = new android.widget.FrameLayout$LayoutParams;
        v4_1(v5_7, v5_7);
        v4_1.gravity = 8388661;
        v4_1.topMargin = v0_10;
        v4_1.rightMargin = v0_10;
        v1_14.setLayoutParams(v4_1);
        v1_14.setImageResource(17301560);
        v1_14.setPadding(v0_10, v0_10, v0_10, v0_10);
        com.yunke.home.ui.goods.add.a v4_3 = new com.yunke.home.ui.goods.add.a;
        v4_3(p6, p7, p8);
        v1_14.setOnClickListener(v4_3);
        v2_4.addView(v1_14);
        return v2_4;
    }

    public final com.yunke.home.ui.goods.add.AddGoodsViewModel H()
    {
        return ((com.yunke.home.ui.goods.add.AddGoodsViewModel) this.b.getValue());
    }

    public final boolean I()
    {
        if (this.g == null) {
            return 0;
        } else {
            return 1;
        }
    }

    public final void J(int p2, j4.l p3)
    {
        j1.f.b(this).e(k1.d.c()).h(p2).l(2).a(0).g(l2.a.g()).forResult(new com.yunke.home.ui.goods.add.AddGoodsActivity$a(p3));
        return;
    }

    public final void K(com.yunke.home.model.response.GoodsBean p6)
    {
        this.h = p6.getOriginPrice();
        java.util.List v0_7 = this.a;
        java.util.List v1_1 = 0;
        if (v0_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_7 = 0;
        }
        v0_7.etGoodsTitle.setText(p6.getName());
        java.util.List v0_5 = this.a;
        if (v0_5 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_5 = 0;
        }
        v0_5.etPrice.setText(new java.math.BigDecimal(p6.getPrice()).movePointLeft(2).stripTrailingZeros().toPlainString());
        this.e = p6.getFirstCategory();
        this.f = p6.getSecondCategory();
        java.util.List v0_10 = p6.getFirstCategory();
        if (v0_10 != null) {
            String v3_6 = this.a;
            if (v3_6 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v3_6 = 0;
            }
            v3_6.tvCategory1.setText(v0_10);
            java.util.List v0_11 = this.a;
            if (v0_11 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v0_11 = 0;
            }
            v0_11.tvCategory1.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.home.R$color.color_33));
        }
        java.util.List v0_13 = p6.getSecondCategory();
        if (v0_13 != null) {
            String v3_10 = this.a;
            if (v3_10 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v3_10 = 0;
            }
            v3_10.tvCategory2.setText(v0_13);
            java.util.List v0_14 = this.a;
            if (v0_14 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v0_14 = 0;
            }
            v0_14.tvCategory2.setTextColor(androidx.core.content.ContextCompat.getColor(this, com.yunke.home.R$color.color_33));
        }
        java.util.List v0_16 = this.a;
        if (v0_16 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_16 = 0;
        }
        java.util.List v0_17 = v0_16.etSaleTips;
        String v3_14 = p6.getSaleTips();
        String v4_0 = "";
        if (v3_14 == null) {
            v3_14 = "";
        }
        v0_17.setText(v3_14);
        java.util.List v0_18 = this.a;
        if (v0_18 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_18 = 0;
        }
        java.util.List v0_19 = v0_18.etDiscounts;
        String v3_15 = p6.getDiscounts();
        if (v3_15 == null) {
            v3_15 = "";
        }
        v0_19.setText(v3_15);
        java.util.List v0_21 = this.a;
        if (v0_21 != null) {
            v1_1 = v0_21;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        java.util.List v0_22 = v1_1.etSalesGuarantee;
        java.util.List v1_2 = p6.getSalesGuarantee();
        if (v1_2 != null) {
            v4_0 = v1_2;
        }
        v0_22.setText(v4_0);
        this.c.clear();
        java.util.List v0_2 = p6.getMainPicPaths();
        if (v0_2 != null) {
            this.c.addAll(v0_2);
        }
        this.d.clear();
        java.util.List v6_1 = p6.getDetailPicPaths();
        if (v6_1 != null) {
            this.d.addAll(v6_1);
        }
        this.M();
        this.L();
        return;
    }

    public final void L()
    {
        android.widget.LinearLayout v0_0 = this.a;
        android.widget.FrameLayout v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        android.widget.LinearLayout v0_1 = v0_0.llDetailPics;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "llDetailPics");
        v0_1.removeAllViews();
        com.yunke.home.databinding.ActivityAddGoodsBinding v3_1 = this.d.iterator();
        int v4 = 0;
        int v5_0 = 0;
        while (v3_1.hasNext()) {
            String v6_1 = v3_1.next();
            int v7 = (v5_0 + 1);
            if (v5_0 < 0) {
                kotlin.collections.o.s();
            }
            v0_1.addView(this.F(((String) v6_1), v5_0, this.d, new com.yunke.home.ui.goods.add.AddGoodsActivity$refreshDetailPicsUi$1$1(this)));
            v5_0 = v7;
        }
        com.yunke.home.databinding.ActivityAddGoodsBinding v3_2 = this.a;
        if (v3_2 != null) {
            v1_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        android.widget.FrameLayout v1_1 = v1_0.flAddDetailPic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "flAddDetailPic");
        if (this.d.size() >= 10) {
            v4 = 8;
        }
        v1_1.setVisibility(v4);
        v0_1.addView(v1_1);
        return;
    }

    public final void M()
    {
        android.widget.LinearLayout v0_0 = this.a;
        android.widget.FrameLayout v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        android.widget.LinearLayout v0_1 = v0_0.llMainPics;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "llMainPics");
        v0_1.removeAllViews();
        com.yunke.home.databinding.ActivityAddGoodsBinding v3_1 = this.c.iterator();
        int v4 = 0;
        int v5_0 = 0;
        while (v3_1.hasNext()) {
            String v6_1 = v3_1.next();
            int v7 = (v5_0 + 1);
            if (v5_0 < 0) {
                kotlin.collections.o.s();
            }
            v0_1.addView(this.F(((String) v6_1), v5_0, this.c, new com.yunke.home.ui.goods.add.AddGoodsActivity$refreshMainPicsUi$1$1(this)));
            v5_0 = v7;
        }
        com.yunke.home.databinding.ActivityAddGoodsBinding v3_2 = this.a;
        if (v3_2 != null) {
            v1_0 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        android.widget.FrameLayout v1_1 = v1_0.flAddMainPic;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "flAddMainPic");
        if (this.c.size() >= 5) {
            v4 = 8;
        }
        v1_1.setVisibility(v4);
        v0_1.addView(v1_1);
        return;
    }

    public final void N()
    {
        android.widget.TextView v0_0 = this.a;
        com.yunke.home.ui.goods.add.e v1_0 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.tvCategory1.setOnClickListener(new com.yunke.home.ui.goods.add.d(this));
        android.widget.TextView v0_1 = this.a;
        if (v0_1 != null) {
            v1_0 = v0_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v1_0.tvCategory2.setOnClickListener(new com.yunke.home.ui.goods.add.e(this));
        return;
    }

    public final void S()
    {
        android.text.InputFilter[] v0_0 = this.a;
        com.yunke.home.databinding.ActivityAddGoodsBinding v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.etGoodsTitle.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(80)})));
        android.text.InputFilter[] v0_9 = this.a;
        if (v0_9 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_9 = 0;
        }
        android.text.InputFilter[] v0_10 = v0_9.etGoodsTitle;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "etGoodsTitle");
        v0_10.addTextChangedListener(new com.yunke.home.ui.goods.add.AddGoodsActivity$c(this));
        android.text.InputFilter[] v0_11 = this.a;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_11 = 0;
        }
        v0_11.tvTitleCount.setText("0/80");
        android.text.InputFilter[] v0_13 = this.a;
        if (v0_13 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_13 = 0;
        }
        v0_13.etSaleTips.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(700)})));
        android.text.InputFilter[] v0_15 = this.a;
        if (v0_15 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_15 = 0;
        }
        android.text.InputFilter[] v0_16 = v0_15.etSaleTips;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "etSaleTips");
        v0_16.addTextChangedListener(new com.yunke.home.ui.goods.add.AddGoodsActivity$d(this));
        android.text.InputFilter[] v0_17 = this.a;
        if (v0_17 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_17 = 0;
        }
        v0_17.tvSaleTipsCount.setText("0/700");
        android.text.InputFilter[] v0_20 = this.a;
        if (v0_20 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_20 = 0;
        }
        v0_20.etDiscounts.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(100)})));
        android.text.InputFilter[] v0_22 = this.a;
        if (v0_22 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_22 = 0;
        }
        android.text.InputFilter[] v0_23 = v0_22.etDiscounts;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "etDiscounts");
        v0_23.addTextChangedListener(new com.yunke.home.ui.goods.add.AddGoodsActivity$e(this));
        android.text.InputFilter[] v0_24 = this.a;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_24 = 0;
        }
        v0_24.tvDiscountsCount.setText("0/100");
        android.text.InputFilter[] v0_26 = this.a;
        if (v0_26 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_26 = 0;
        }
        v0_26.etSalesGuarantee.setFilters(((android.text.InputFilter[]) new android.text.InputFilter$LengthFilter[] {new android.text.InputFilter$LengthFilter(100)})));
        android.text.InputFilter[] v0_1 = this.a;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_1 = 0;
        }
        android.text.InputFilter[] v0_2 = v0_1.etSalesGuarantee;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "etSalesGuarantee");
        v0_2.addTextChangedListener(new com.yunke.home.ui.goods.add.AddGoodsActivity$f(this));
        android.text.InputFilter[] v0_3 = this.a;
        if (v0_3 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_3 = 0;
        }
        v0_3.tvSalesGuaranteeCount.setText("0/100");
        android.widget.EditText v6_1 = this.a;
        if (v6_1 != null) {
            v1 = v6_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v1.etPrice.setFilters(((android.text.InputFilter[]) new com.yunke.home.ui.goods.add.AddGoodsActivity$g[] {new com.yunke.home.ui.goods.add.AddGoodsActivity$g()})));
        return;
    }

    public final void T()
    {
        android.widget.FrameLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.flAddDetailPic.setOnClickListener(new com.yunke.home.ui.goods.add.f(this));
        return;
    }

    public final void V()
    {
        android.widget.FrameLayout v0_0 = this.a;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        v0_0.flAddMainPic.setOnClickListener(new com.yunke.home.ui.goods.add.c(this));
        return;
    }

    public final void Y()
    {
        com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1 v0_0 = this.a;
        android.widget.Toast v2_2 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v0_0 = 0;
        }
        com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1 v0_12 = kotlin.text.StringsKt__StringsKt.T0(v0_0.etGoodsTitle.getText().toString()).toString();
        if (v0_12.length() != 0) {
            if (!this.c.isEmpty()) {
                String v4_6 = this.a;
                if (v4_6 == null) {
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                    v4_6 = 0;
                }
                String v4_11 = kotlin.text.StringsKt__StringsKt.T0(v4_6.etPrice.getText().toString()).toString();
                if (v4_11.length() != 0) {
                    String v6_2 = kotlin.text.r.j(v4_11);
                    if ((v6_2 != null) && (v6_2.doubleValue() > 0)) {
                        String v6_5 = this.a;
                        if (v6_5 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                            v6_5 = 0;
                        }
                        kotlin.text.StringsKt__StringsKt.T0(v6_5.etLandUrl.getText().toString()).toString();
                        String v6_10 = this.e;
                        String v7_1 = this.f;
                        String v8_2 = this.a;
                        if (v8_2 == null) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                            v8_2 = 0;
                        }
                        String v8_7 = kotlin.text.StringsKt__StringsKt.T0(v8_2.etSaleTips.getText().toString()).toString();
                        int v9_1 = this.a;
                        if (v9_1 == 0) {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                            v9_1 = 0;
                        }
                        int v9_6 = kotlin.text.StringsKt__StringsKt.T0(v9_1.etDiscounts.getText().toString()).toString();
                        androidx.lifecycle.LifecycleCoroutineScope v10_1 = this.a;
                        if (v10_1 != null) {
                            v2_2 = v10_1;
                        } else {
                            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                        }
                        android.widget.Toast v2_0 = kotlin.text.StringsKt__StringsKt.T0(v2_2.etSalesGuarantee.getText().toString()).toString();
                        int v3_4 = new java.math.BigDecimal(v4_11).movePointRight(2).setScale(0, java.math.RoundingMode.HALF_UP).intValue();
                        this.showLoadingDialog();
                        androidx.lifecycle.LifecycleCoroutineScope v10_0 = androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this);
                        com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1 v13 = new com.yunke.home.ui.goods.add.AddGoodsActivity$submit$1;
                        v13(this, v0_12, v3_4, v6_10, v7_1, v8_7, v9_6, v2_0, 0);
                        kotlinx.coroutines.g.b(v10_0, 0, 0, v13, 3, 0);
                        return;
                    } else {
                        android.widget.Toast.makeText(this, "请输入有效的商品标价", 0).show();
                        return;
                    }
                } else {
                    android.widget.Toast.makeText(this, "请输入商品标价", 0).show();
                    return;
                }
            } else {
                android.widget.Toast.makeText(this, "请至少上传1张商品主图", 0).show();
                return;
            }
        } else {
            android.widget.Toast.makeText(this, "请输入商品标题", 0).show();
            return;
        }
    }

    public Integer layout()
    {
        return Integer.valueOf(com.yunke.home.R$layout.activity_add_goods);
    }

    public bridge synthetic Object layout()
    {
        return this.layout();
    }

    public void setupViews(android.os.Bundle p5)
    {
        com.gyf.immersionbar.i.m0(this).f0(1, 1045220557).E();
        Long v5_1 = com.yunke.home.databinding.ActivityAddGoodsBinding.bind(this.findViewById(com.yunke.home.R$id.add_goods_root));
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "bind(...)");
        this.a = v5_1;
        Long v5_3 = Long.valueOf(this.getIntent().getLongExtra("key_goods_id", -1));
        com.yunke.home.ui.goods.add.AddGoodsActivity$b v1_1 = 0;
        if (v5_3.longValue() <= 0) {
            v5_3 = 0;
        }
        this.g = v5_3;
        if (this.I()) {
            Long v5_5 = this.a;
            if (v5_5 == null) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
                v5_5 = 0;
            }
            v5_5.titleBar.H("编辑商品");
        }
        Long v5_7 = this.a;
        if (v5_7 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
            v5_7 = 0;
        }
        v5_7.titleBar.t(new com.yunke.home.ui.goods.add.AddGoodsActivity$h(this));
        this.S();
        this.V();
        this.T();
        this.N();
        Long v5_10 = this.a;
        if (v5_10 != null) {
            v1_1 = v5_10;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("vb");
        }
        v1_1.btnSubmit.setOnClickListener(new com.yunke.home.ui.goods.add.b(this));
        this.H().e().observe(this, new com.yunke.home.ui.goods.add.AddGoodsActivity$b(new com.yunke.home.ui.goods.add.AddGoodsActivity$setupViews$4(this)));
        this.H().d().observe(this, new com.yunke.home.ui.goods.add.AddGoodsActivity$b(new com.yunke.home.ui.goods.add.AddGoodsActivity$setupViews$5(this)));
        Long v5_17 = this.g;
        if (v5_17 != null) {
            this.H().f(v5_17.longValue());
        }
        return;
    }
}
