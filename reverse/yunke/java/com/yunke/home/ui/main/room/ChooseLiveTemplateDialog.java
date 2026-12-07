package com.yunke.home.ui.main.room;
public final class ChooseLiveTemplateDialog extends com.lxj.xpopup.core.BottomPopupView {
    public static final com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$Companion Companion;
    public android.widget.TextView A;
    public android.widget.TextView B;
    public android.widget.ImageView C;
    public androidx.cardview.widget.CardView D;
    public android.widget.ImageView E;
    public android.widget.TextView F;
    public final java.util.List G;
    public int H;
    public com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio I;
    public com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$a w;
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator x;
    public net.lucode.hackware.magicindicator.MagicIndicator y;
    public android.widget.TextView z;

    static ChooseLiveTemplateDialog()
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.Companion = new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$Companion(0);
        return;
    }

    public ChooseLiveTemplateDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.G = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$Companion.access$buildTemplateOptions(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.Companion);
        super.I = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_9_16;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.Z(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.a0(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.c0(p0, p1);
        return;
    }

    public static synthetic void Q(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog.b0(p0, p1);
        return;
    }

    public static final synthetic android.widget.ImageView R(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0)
    {
        return p0.E;
    }

    public static final synthetic android.widget.ImageView S(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0)
    {
        return p0.C;
    }

    public static final synthetic androidx.cardview.widget.CardView T(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0)
    {
        return p0.D;
    }

    public static final synthetic java.util.List U(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0)
    {
        return p0.G;
    }

    public static final synthetic android.widget.TextView V(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0)
    {
        return p0.F;
    }

    public static final synthetic void W(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, int p1)
    {
        p0.d0(p1);
        return;
    }

    private final void X()
    {
        int v0_5 = new net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator(this.getContext());
        this.x = v0_5;
        v0_5.setScrollPivotX(1051931443);
        int v0_1 = this.x;
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v2 = 0;
        if (v0_1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
            v0_1 = 0;
        }
        v0_1.setAdapter(new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$c(this));
        int v0_2 = this.y;
        if (v0_2 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("magicIndicator");
            v0_2 = 0;
        }
        net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator v3_2 = this.x;
        if (v3_2 != null) {
            v2 = v3_2;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("commonNavigator");
        }
        v0_2.setNavigator(v2);
        this.d0(0);
        return;
    }

    private final void Y()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.findViewById(com.yunke.home.R$id.ivVideoImage);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "findViewById(...)");
        this.C = ((android.widget.ImageView) v0_6);
        androidx.constraintlayout.widget.ConstraintLayout v0_34 = this.findViewById(com.yunke.home.R$id.ivImage);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_34, "findViewById(...)");
        this.E = ((android.widget.ImageView) v0_34);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.findViewById(com.yunke.home.R$id.cardView);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "findViewById(...)");
        this.D = ((androidx.cardview.widget.CardView) v0_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.findViewById(com.yunke.home.R$id.tvDesc);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.F = ((android.widget.TextView) v0_7);
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.findViewById(com.yunke.home.R$id.magic_indicator);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.y = ((net.lucode.hackware.magicindicator.MagicIndicator) v0_10);
        androidx.constraintlayout.widget.ConstraintLayout v0_13 = this.findViewById(com.yunke.home.R$id.tv_ratio_9_16);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_13, "findViewById(...)");
        this.z = ((android.widget.TextView) v0_13);
        androidx.constraintlayout.widget.ConstraintLayout v0_16 = this.findViewById(com.yunke.home.R$id.tv_ratio_16_9);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_16, "findViewById(...)");
        this.A = ((android.widget.TextView) v0_16);
        androidx.constraintlayout.widget.ConstraintLayout v0_19 = this.findViewById(com.yunke.home.R$id.tv_ratio_4_3);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_19, "findViewById(...)");
        this.B = ((android.widget.TextView) v0_19);
        androidx.constraintlayout.widget.ConstraintLayout v0_21 = this.z;
        com.yunke.home.ui.main.room.d v1_1 = 0;
        if (v0_21 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio9To16");
            v0_21 = 0;
        }
        v0_21.setOnClickListener(new com.yunke.home.ui.main.room.a(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_24 = this.A;
        if (v0_24 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio16To9");
            v0_24 = 0;
        }
        v0_24.setOnClickListener(new com.yunke.home.ui.main.room.b(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_26 = this.B;
        if (v0_26 != null) {
            v1_1 = v0_26;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio4To3");
        }
        v1_1.setOnClickListener(new com.yunke.home.ui.main.room.c(this));
        this.f0();
        this.X();
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_bottom)).setOnClickListener(new com.yunke.home.ui.main.room.d(this));
        return;
    }

    public static final void Z(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_9_16;
        p0.f0();
        return;
    }

    public static final void a0(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_16_9;
        p0.f0();
        return;
    }

    public static final void b0(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.I = com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_4_3;
        p0.f0();
        return;
    }

    public static final void c0(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog p2, android.view.View p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        com.yunke.api.live.model.RoomType v3_4 = ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b) kotlin.collections.CollectionsKt___CollectionsKt.e0(p2.G, p2.H));
        if (v3_4 != null) {
            com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$a v0_1 = p2.w;
            if (v0_1 != null) {
                v0_1.a(v3_4.b(), p2.I);
            }
            p2.p();
            return;
        } else {
            return;
        }
    }

    private final void d0(int p10)
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b v0_2 = ((com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$b) kotlin.collections.CollectionsKt___CollectionsKt.e0(this.G, p10));
        if (v0_2 != null) {
            this.H = p10;
            int v1_0 = this.y;
            if (v1_0 == 0) {
                kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("magicIndicator");
                v1_0 = 0;
            }
            v1_0.c(p10);
            kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$loadVideoVIewByIndex$1(this, v0_2, 0), 3, 0);
            return;
        } else {
            return;
        }
    }

    public void D()
    {
        super.D();
        this.Y();
        return;
    }

    public final com.yunke.home.ui.main.room.ChooseLiveTemplateDialog e0(com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final void f0()
    {
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio v0_0 = this.z;
        String v1 = 0;
        if (v0_0 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio9To16");
            v0_0 = 0;
        }
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio v2_0;
        int v4 = 0;
        if (this.I != com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_9_16) {
            v2_0 = 0;
        } else {
            v2_0 = 1;
        }
        this.g0(v0_0, v2_0);
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio v0_1 = this.A;
        if (v0_1 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio16To9");
            v0_1 = 0;
        }
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio v2_2;
        if (this.I != com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_16_9) {
            v2_2 = 0;
        } else {
            v2_2 = 1;
        }
        this.g0(v0_1, v2_2);
        com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio v0_3 = this.B;
        if (v0_3 != null) {
            v1 = v0_3;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("tvRatio4To3");
        }
        if (this.I == com.yunke.home.ui.main.room.ChooseLiveTemplateDialog$CanvasRatio.RATIO_4_3) {
            v4 = 1;
        }
        this.g0(v1, v4);
        return;
    }

    public final void g0(android.widget.TextView p2, boolean p3)
    {
        int v0_0;
        if (!p3) {
            v0_0 = 17170445;
        } else {
            v0_0 = com.yunke.home.R$drawable.bg_ff_5;
        }
        int v0_1;
        p2.setBackgroundResource(v0_0);
        android.graphics.Typeface v1_3 = this.getContext();
        if (!p3) {
            v0_1 = com.yunke.base.R$color.text_black9;
        } else {
            v0_1 = com.yunke.base.R$color.text_black3;
        }
        android.graphics.Typeface v1_2;
        p2.setTextColor(androidx.core.content.ContextCompat.getColor(v1_3, v0_1));
        if (!p3) {
            v1_2 = android.graphics.Typeface.DEFAULT;
        } else {
            v1_2 = android.graphics.Typeface.DEFAULT_BOLD;
        }
        p2.setTypeface(v1_2);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_live_template;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1057803469));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
