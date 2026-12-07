package com.yunke.home.ui.dialog;
public final class ChooseLiveTypeDialog extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.cardview.widget.CardView A;
    public android.widget.ImageView B;
    public android.widget.TextView C;
    public final java.util.List D;
    public int E;
    public com.yunke.home.ui.dialog.ChooseLiveTypeDialog$a w;
    public net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator x;
    public net.lucode.hackware.magicindicator.MagicIndicator y;
    public android.widget.ImageView z;

    public ChooseLiveTypeDialog(android.content.Context p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "context");
        super(p5);
        super.D = kotlin.collections.o.m(new String[] {"视频录播", "实景直播", "融合直播", "抠绿直播", "数字人"}));
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog.W(p0, p1);
        return;
    }

    public static final synthetic java.util.List O(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0)
    {
        return p0.D;
    }

    public static final synthetic android.widget.ImageView P(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0)
    {
        return p0.B;
    }

    public static final synthetic android.widget.ImageView Q(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0)
    {
        return p0.z;
    }

    public static final synthetic androidx.cardview.widget.CardView R(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0)
    {
        return p0.A;
    }

    public static final synthetic android.widget.TextView S(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0)
    {
        return p0.C;
    }

    public static final synthetic void T(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p0, int p1)
    {
        p0.X(p1);
        return;
    }

    private final void V()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_6 = this.findViewById(com.yunke.home.R$id.ivVideoImage);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_6, "findViewById(...)");
        this.z = ((android.widget.ImageView) v0_6);
        androidx.constraintlayout.widget.ConstraintLayout v0_17 = this.findViewById(com.yunke.home.R$id.ivImage);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_17, "findViewById(...)");
        this.B = ((android.widget.ImageView) v0_17);
        androidx.constraintlayout.widget.ConstraintLayout v0_3 = this.findViewById(com.yunke.home.R$id.cardView);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "findViewById(...)");
        this.A = ((androidx.cardview.widget.CardView) v0_3);
        androidx.constraintlayout.widget.ConstraintLayout v0_7 = this.findViewById(com.yunke.home.R$id.tvDesc);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "findViewById(...)");
        this.C = ((android.widget.TextView) v0_7);
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = this.findViewById(com.yunke.home.R$id.magic_indicator);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_10, "findViewById(...)");
        this.y = ((net.lucode.hackware.magicindicator.MagicIndicator) v0_10);
        this.U();
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_bottom)).setOnClickListener(new com.yunke.home.ui.dialog.j(this));
        return;
    }

    public static final void W(com.yunke.home.ui.dialog.ChooseLiveTypeDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.ui.dialog.ChooseLiveTypeDialog$a v2_1 = p1.w;
        if (v2_1 != null) {
            v2_1.a(com.yunke.api.live.model.LiveTypeKt.intToLiveType((p1.E + 1)));
        }
        p1.p();
        return;
    }

    public void D()
    {
        super.D();
        this.V();
        return;
    }

    public final void U()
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
        v0_1.setAdapter(new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$b(this));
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
        this.X(0);
        return;
    }

    public final void X(int p9)
    {
        this.E = p9;
        int v0_0 = this.y;
        if (v0_0 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("magicIndicator");
            v0_0 = 0;
        }
        v0_0.c(p9);
        kotlinx.coroutines.g.b(androidx.lifecycle.LifecycleOwnerKt.getLifecycleScope(this), 0, 0, new com.yunke.home.ui.dialog.ChooseLiveTypeDialog$loadVideoVIewByIndex$1(p9, this, 0), 3, 0);
        return;
    }

    public final com.yunke.home.ui.dialog.ChooseLiveTypeDialog Y(com.yunke.home.ui.dialog.ChooseLiveTypeDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_live_type;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1057803469));
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(com.yunke.api.live.model.LivePlatform p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "livePlatform");
        return;
    }
}
