package com.yunke.home.ui.timbre;
public final class ChooseSpeakerFilterDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$Companion D;
    public final java.util.List A;
    public final java.util.List B;
    public final java.util.List C;
    public final com.yunke.api.home.model.PublicVoiceSearchFields w;
    public final j4.l x;
    public com.yunke.home.ui.timbre.f y;
    public final java.util.List z;

    static ChooseSpeakerFilterDialog()
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog.D = new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$Companion(0);
        return;
    }

    public ChooseSpeakerFilterDialog(android.content.Context p2, com.yunke.api.home.model.PublicVoiceSearchFields p3, com.yunke.home.ui.timbre.f p4, j4.l p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "selection");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "onConfirm");
        super(p2);
        super.w = p3;
        super.x = p5;
        super.y = p4;
        super.z = new java.util.ArrayList();
        super.A = new java.util.ArrayList();
        super.B = new java.util.ArrayList();
        super.C = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog.Y(p0, p1);
        return;
    }

    public static synthetic void O(j4.l p0, com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a p1, com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p2, android.view.View p3)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog.U(p0, p1, p2, p3);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog.a0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog.Z(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.timbre.f R(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0)
    {
        return p0.y;
    }

    public static final synthetic void S(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0, com.yunke.home.ui.timbre.f p1)
    {
        p0.y = p1;
        return;
    }

    public static final void U(j4.l p0, com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a p1, com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "$onSelected");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$option");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        p0.invoke(p1.b());
        p2.d0();
        return;
    }

    public static final void Y(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void Z(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p7, android.view.View p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p7, "this$0");
        p7.y = new com.yunke.home.ui.timbre.f(0, 0, 0, 0, 15, 0);
        p7.d0();
        return;
    }

    public static final void a0(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        p1.x.invoke(p1.y);
        p1.p();
        return;
    }

    public void D()
    {
        super.D();
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.timbre.b(this));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_reset)).setOnClickListener(new com.yunke.home.ui.timbre.c(this));
        ((android.widget.TextView) this.findViewById(com.yunke.home.R$id.tv_confirm)).setOnClickListener(new com.yunke.home.ui.timbre.d(this));
        this.V();
        return;
    }

    public final void T(android.widget.LinearLayout p9, java.util.List p10, String p11, java.util.List p12, j4.l p13)
    {
        p12.clear();
        p9.removeAllViews();
        int v1_6 = this.getContext().getString(com.yunke.home.R$string.timbre_filter_all);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_6, "getString(...)");
        java.util.Iterator v10_3 = kotlin.collections.CollectionsKt___CollectionsKt.S(kotlin.collections.CollectionsKt___CollectionsKt.q0(kotlin.collections.n.e(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a(v1_6, 0)), p10), 3).iterator();
        while (v10_3.hasNext()) {
            android.widget.LinearLayout$LayoutParams v5_3;
            int v1_2 = ((java.util.List) v10_3.next());
            android.widget.LinearLayout v2_2 = new android.widget.LinearLayout(this.getContext());
            int v3_1 = 0;
            v2_2.setOrientation(0);
            v2_2.setGravity(16);
            android.view.View v4_2 = new android.widget.LinearLayout$LayoutParams(-1, -2);
            if (p9.getChildCount() != 0) {
                android.widget.LinearLayout$LayoutParams v5_2 = v2_2.getContext();
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_2, "getContext(...)");
                v5_3 = com.android.lib.base.utils.j.b(v5_2, 8);
            } else {
                v5_3 = 0;
            }
            v4_2.topMargin = v5_3;
            v2_2.setLayoutParams(v4_2);
            android.view.View v4_3 = v1_2.iterator();
            while (v4_3.hasNext()) {
                android.widget.LinearLayout$LayoutParams v5_8 = ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a) v4_3.next());
                android.widget.TextView v6_3 = this.X(v5_8);
                v6_3.setOnClickListener(new com.yunke.home.ui.timbre.e(p13, v5_8, this));
                p12.add(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$b(v5_8, v6_3));
                v2_2.addView(v6_3);
            }
            int v1_5 = (3 - v1_2.size());
            while (v3_1 < v1_5) {
                v2_2.addView(new android.view.View(this.getContext()), this.b0());
                v3_1++;
            }
            p9.addView(v2_2);
        }
        this.c0(p12, p11);
        return;
    }

    public final void V()
    {
        String v0_1;
        String v0_4 = this.findViewById(com.yunke.home.R$id.ll_gender_options);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_4, "findViewById(...)");
        String v3_2 = ((android.widget.LinearLayout) v0_4);
        String v0_8 = this.w;
        java.util.List v8 = 0;
        if (v0_8 == null) {
            v0_1 = 0;
        } else {
            v0_1 = v0_8.getGenders();
        }
        com.yunke.home.ui.timbre.f v15_4;
        this.T(v3_2, this.e0(v0_1), this.y.e(), this.z, new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$bindOptions$1(this));
        com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog v9 = this;
        com.yunke.home.ui.timbre.f v15_2 = this.findViewById(com.yunke.home.R$id.ll_age_options);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_2, "findViewById(...)");
        android.widget.LinearLayout v10_1 = ((android.widget.LinearLayout) v15_2);
        com.yunke.home.ui.timbre.f v15_3 = this.w;
        if (v15_3 == null) {
            v15_4 = 0;
        } else {
            v15_4 = v15_3.getAges();
        }
        com.yunke.home.ui.timbre.f v15_9;
        v9.T(v10_1, this.e0(v15_4), v9.y.c(), v9.A, new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$bindOptions$2(v9));
        com.yunke.home.ui.timbre.f v15_7 = this.findViewById(com.yunke.home.R$id.ll_language_options);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_7, "findViewById(...)");
        android.widget.LinearLayout v10_3 = ((android.widget.LinearLayout) v15_7);
        com.yunke.home.ui.timbre.f v15_8 = this.w;
        if (v15_8 == null) {
            v15_9 = 0;
        } else {
            v15_9 = v15_8.getLanguages();
        }
        if (v15_9 == null) {
            v15_9 = kotlin.collections.o.j();
        }
        java.util.List v11_2 = new java.util.ArrayList(kotlin.collections.p.t(v15_9, 10));
        com.yunke.home.ui.timbre.f v15_10 = v15_9.iterator();
        while (v15_10.hasNext()) {
            String v0_10 = ((com.yunke.api.home.model.PublicVoiceLanguageOption) v15_10.next());
            v11_2.add(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a(v0_10.getLabel(), v0_10.getValue()));
        }
        v9.T(v10_3, v11_2, v9.y.f(), v9.B, new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$bindOptions$4(v9));
        com.yunke.home.ui.timbre.f v15_13 = this.findViewById(com.yunke.home.R$id.ll_category_options);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v15_13, "findViewById(...)");
        android.widget.LinearLayout v10_5 = ((android.widget.LinearLayout) v15_13);
        com.yunke.home.ui.timbre.f v15_14 = this.w;
        if (v15_14 != null) {
            v8 = v15_14.getCategories();
        }
        v9.T(v10_5, this.e0(v8), v9.y.d(), v9.C, new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$bindOptions$5(v9));
        return;
    }

    public final android.graphics.drawable.GradientDrawable W(boolean p5)
    {
        android.graphics.drawable.GradientDrawable v0_1 = new android.graphics.drawable.GradientDrawable();
        v0_1.setShape(0);
        int v1_5 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_5, "getContext(...)");
        v0_1.setCornerRadius(((float) com.android.lib.base.utils.j.b(v1_5, 17)));
        if (p5 == 0) {
            v0_1.setColor(androidx.core.content.ContextCompat.getColor(this.getContext(), 17170443));
            int v4_1 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4_1, "getContext(...)");
            v0_1.setStroke(com.android.lib.base.utils.j.b(v4_1, 1), android.graphics.Color.parseColor("#E9E9E9"));
            return v0_1;
        } else {
            v0_1.setColor(androidx.core.content.ContextCompat.getColor(this.getContext(), 17170443));
            int v5_7 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_7, "getContext(...)");
            v0_1.setStroke(com.android.lib.base.utils.j.b(v5_7, 1), androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.home.R$color.color_1d7bff));
            return v0_1;
        }
    }

    public final android.widget.TextView X(com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a p6)
    {
        android.widget.TextView v0_1 = new android.widget.TextView(this.getContext());
        v0_1.setText(p6.a());
        v0_1.setGravity(17);
        v0_1.setMaxLines(1);
        v0_1.setTextSize(1095761920);
        v0_1.setIncludeFontPadding(0);
        int v1_0 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_0, "getContext(...)");
        int v1_2 = com.android.lib.base.utils.j.b(v1_0, 8);
        android.content.Context v4 = v0_1.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v4, "getContext(...)");
        v0_1.setPadding(v1_2, 0, com.android.lib.base.utils.j.b(v4, 8), 0);
        v0_1.setLayoutParams(this.b0());
        return v0_1;
    }

    public final android.widget.LinearLayout$LayoutParams b0()
    {
        int v1_1 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_1, "getContext(...)");
        android.widget.LinearLayout$LayoutParams v0_1 = new android.widget.LinearLayout$LayoutParams(0, com.android.lib.base.utils.j.b(v1_1, 34), 1065353216);
        int v5_1 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "getContext(...)");
        v0_1.setMarginEnd(com.android.lib.base.utils.j.b(v5_1, 8));
        return v0_1;
    }

    public final void c0(java.util.List p6, String p7)
    {
        java.util.Iterator v6_1 = p6.iterator();
        while (v6_1.hasNext()) {
            int v4;
            android.widget.TextView v0_3 = ((com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$b) v6_1.next());
            android.graphics.Typeface v1_2 = kotlin.jvm.internal.Intrinsics.areEqual(v0_3.a().b(), p7);
            v0_3.b().setBackground(this.W(v1_2));
            android.widget.TextView v2_1 = v0_3.b();
            int v3_1 = this.getContext();
            if (v1_2 == null) {
                v4 = com.yunke.home.R$color.color_99;
            } else {
                v4 = com.yunke.home.R$color.color_1d7bff;
            }
            android.graphics.Typeface v1_3;
            v2_1.setTextColor(androidx.core.content.ContextCompat.getColor(v3_1, v4));
            android.widget.TextView v0_1 = v0_3.b();
            if (v1_2 == null) {
                v1_3 = android.graphics.Typeface.DEFAULT;
            } else {
                v1_3 = android.graphics.Typeface.DEFAULT_BOLD;
            }
            v0_1.setTypeface(v1_3);
        }
        return;
    }

    public final void d0()
    {
        this.c0(this.z, this.y.e());
        this.c0(this.A, this.y.c());
        this.c0(this.B, this.y.f());
        this.c0(this.C, this.y.d());
        return;
    }

    public final java.util.List e0(java.util.List p5)
    {
        if (p5 == null) {
            p5 = kotlin.collections.o.j();
        }
        this = new java.util.ArrayList;
        this();
        java.util.ArrayList v5_3 = p5.iterator();
        while (v5_3.hasNext()) {
            int v0_3 = v5_3.next();
            if (!kotlin.text.StringsKt__StringsKt.W(((String) v0_3))) {
                this.add(v0_3);
            }
        }
        java.util.ArrayList v5_2 = new java.util.ArrayList(kotlin.collections.p.t(this, 10));
        int v0_2 = this.size();
        int v1_0 = 0;
        while (v1_0 < v0_2) {
            String v2_0 = this.get(v1_0);
            v1_0++;
            v5_2.add(new com.yunke.home.ui.timbre.ChooseSpeakerFilterDialog$a(((String) v2_0), ((String) v2_0)));
        }
        return v5_2;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_speaker_filter;
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
