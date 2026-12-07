package com.yunke.home.ui.dialog;
public final class ChoosePlatformDialog extends com.lxj.xpopup.core.BottomPopupView {
    public androidx.recyclerview.widget.RecyclerView w;
    public com.yunke.home.ui.dialog.ChooseLabelAdapter x;
    public final java.util.List y;

    public ChoosePlatformDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.y = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.dialog.ChoosePlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChoosePlatformDialog.R(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.dialog.ChoosePlatformDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.dialog.ChoosePlatformDialog.Q(p0, p1);
        return;
    }

    private final void P()
    {
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.dialog.l(this));
        this.x = new com.yunke.home.ui.dialog.ChooseLabelAdapter();
        this.w = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv));
        com.yunke.home.ui.dialog.ChooseLabelAdapter v0_5 = new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 3);
        com.yunke.home.ui.dialog.m v1_1 = this.w;
        if (v1_1 != null) {
            v1_1.setLayoutManager(v0_5);
        }
        com.yunke.home.ui.dialog.ChooseLabelAdapter v0_7 = this.w;
        if (v0_7 != null) {
            int v3_0 = this.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_0, "getContext(...)");
            v0_7.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(3, com.android.lib.base.utils.j.b(v3_0, 12), 0));
        }
        com.yunke.home.ui.dialog.ChooseLabelAdapter v0_9 = this.w;
        if (v0_9 != null) {
            v0_9.setAdapter(this.x);
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_bottom)).setOnClickListener(new com.yunke.home.ui.dialog.m(this));
        com.yunke.home.ui.dialog.ChooseLabelAdapter v0_13 = this.x;
        if (v0_13 != null) {
            v0_13.a(this.y);
        }
        return;
    }

    public static final void Q(com.yunke.home.ui.dialog.ChoosePlatformDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void R(com.yunke.home.ui.dialog.ChoosePlatformDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        java.util.Iterator v4_1 = p3.x;
        kotlin.jvm.internal.Intrinsics.checkNotNull(v4_1);
        java.util.Iterator v4_2 = v4_1.g();
        java.util.ArrayList v0_1 = new java.util.ArrayList();
        java.util.Iterator v4_3 = v4_2.iterator();
        while (v4_3.hasNext()) {
            Object v1_1 = v4_3.next();
            if (((com.yunke.home.model.vo.ChoosePlatformVO) v1_1).isChoose()) {
                v0_1.add(v1_1);
            }
        }
        p3.p();
        return;
    }

    public void D()
    {
        super.D();
        this.P();
        return;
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
        java.util.List v0_1 = this.x;
        if (v0_1 == null) {
            this.y.clear();
            this.y.addAll(p2);
            return;
        } else {
            v0_1.a(p2);
            return;
        }
    }
}
