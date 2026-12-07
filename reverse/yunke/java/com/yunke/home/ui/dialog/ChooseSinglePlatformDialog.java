package com.yunke.home.ui.dialog;
public final class ChooseSinglePlatformDialog extends com.lxj.xpopup.core.BottomPopupView {
    public com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a w;
    public androidx.recyclerview.widget.RecyclerView x;
    public com.yunke.home.ui.dialog.ChooseSingleLabelAdapter y;
    public final java.util.List z;

    public ChooseSinglePlatformDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChooseSinglePlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChooseSinglePlatformDialog.Q(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a O(com.yunke.home.ui.dialog.ChooseSinglePlatformDialog p0)
    {
        return p0.w;
    }

    private final void P()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.r(this));
        this.y = new com.yunke.home.ui.dialog.ChooseSingleLabelAdapter(new com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$initViews$2(this));
        this.x = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter v0_7 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        String v1_1 = this.x;
        if (v1_1 != null) {
            v1_1.setLayoutManager(v0_7);
        }
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter v0_8 = this.x;
        if (v0_8 != null) {
            int v3_0 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getContext(...)");
            v0_8.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(3, com.android.lib.base.utils.j.b(v3_0, 12), 0));
        }
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter v0_10 = this.x;
        if (v0_10 != null) {
            v0_10.setAdapter(this.y);
        }
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter v0_12 = this.findViewById(com.yunke.home.R$id.cl_bottom);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_12, "findViewById(...)");
        x.c.e(v0_12);
        com.yunke.home.ui.dialog.ChooseSingleLabelAdapter v0_13 = this.y;
        if (v0_13 != null) {
            v0_13.a(this.z);
        }
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.ChooseSinglePlatformDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public void D()
    {
        super.D();
        this.P();
        return;
    }

    public final com.yunke.home.ui.dialog.ChooseSinglePlatformDialog R(com.yunke.home.ui.dialog.ChooseSinglePlatformDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_platform;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1061997773));
    }

    public int getMaxWidth()
    {
        return -1;
    }

    public final void setData(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "list");
        java.util.List v0_1 = this.y;
        if (v0_1 == null) {
            this.z.clear();
            this.z.addAll(p2);
            return;
        } else {
            v0_1.a(p2);
            return;
        }
    }
}
