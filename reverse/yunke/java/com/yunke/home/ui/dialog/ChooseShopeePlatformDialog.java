package com.yunke.home.ui.dialog;
public final class ChooseShopeePlatformDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.model.vo.PlatformVersionVo A;
    public int B;
    public com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$a w;
    public androidx.recyclerview.widget.RecyclerView x;
    public com.yunke.home.ui.dialog.ChooseVersionLabelAdapter y;
    public final java.util.List z;

    public ChooseShopeePlatformDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = new java.util.ArrayList();
        super.B = -1;
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseShopeePlatformDialog.R(p0, p1);
        return;
    }

    public static final synthetic void P(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog p0, com.yunke.home.model.vo.PlatformVersionVo p1)
    {
        p0.A = p1;
        return;
    }

    private final void Q()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.o(this));
        this.y = new com.yunke.home.ui.dialog.ChooseVersionLabelAdapter(this.B, new com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$initViews$2(this));
        this.x = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter v0_7 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        com.yunke.home.ui.dialog.p v1_1 = this.x;
        if (v1_1 != null) {
            v1_1.setLayoutManager(v0_7);
        }
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter v0_8 = this.x;
        if (v0_8 != null) {
            int v3_0 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getContext(...)");
            v0_8.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(3, com.android.lib.base.utils.j.b(v3_0, 12), 0));
        }
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter v0_10 = this.x;
        if (v0_10 != null) {
            v0_10.setAdapter(this.y);
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_bottom)).setOnClickListener(new com.yunke.home.ui.dialog.p(this));
        com.yunke.home.ui.dialog.ChooseVersionLabelAdapter v0_14 = this.y;
        if (v0_14 != null) {
            v0_14.a(this.z);
        }
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void S(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        com.yunke.home.model.vo.PlatformVersionVo v2_1 = p1.A;
        if (v2_1 != null) {
            com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$a v0 = p1.w;
            if (v0 != null) {
                v0.a(v2_1);
            }
            p1.p();
        }
        return;
    }

    public void D()
    {
        super.D();
        this.Q();
        return;
    }

    public final void T(java.util.List p5, com.yunke.home.model.vo.PlatformVersionVo p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "list");
        int v0_1 = 0;
        if (p6 != 0) {
            int v1 = p5.size();
            while (v0_1 < v1) {
                if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.home.model.vo.PlatformVersionVo) p5.get(v0_1)).getPackageName(), p6.getPackageName())) {
                    v0_1++;
                }
            }
            v0_1 = -1;
        }
        this.B = v0_1;
        this.A = ((com.yunke.home.model.vo.PlatformVersionVo) p5.get(v0_1));
        int v6_3 = this.y;
        if (v6_3 == 0) {
            this.z.clear();
            this.z.addAll(p5);
            return;
        } else {
            v6_3.a(p5);
            return;
        }
    }

    public final com.yunke.home.ui.dialog.ChooseShopeePlatformDialog U(com.yunke.home.ui.dialog.ChooseShopeePlatformDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_shopee_platform;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1061997773));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
