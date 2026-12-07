package com.yunke.home.ui.interactionbank.detail.keyword;
public final class ChooseLabelDialog extends com.lxj.xpopup.core.BottomPopupView {
    public final java.util.List A;
    public com.yunke.home.ui.dialog.AddKeywordDialog B;
    public android.widget.FrameLayout C;
    public android.widget.TextView D;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a w;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter x;
    public com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter y;
    public final java.util.List z;

    public ChooseLabelDialog(android.content.Context p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        super(p2);
        super.z = new java.util.ArrayList();
        super.A = new java.util.ArrayList();
        return;
    }

    public static synthetic void N(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog.S(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p0, android.view.View p1)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog.T(p0, p1);
        return;
    }

    public static final synthetic com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a P(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p0)
    {
        return p0.w;
    }

    public static final synthetic void Q(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p0)
    {
        p0.X();
        return;
    }

    private final void R()
    {
        androidx.constraintlayout.widget.ConstraintLayout v0_5 = this.findViewById(com.yunke.home.R$id.f_rv_remote);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "findViewById(...)");
        this.C = ((android.widget.FrameLayout) v0_5);
        androidx.constraintlayout.widget.ConstraintLayout v0_23 = this.findViewById(com.yunke.home.R$id.tvExpand);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_23, "findViewById(...)");
        this.D = ((android.widget.TextView) v0_23);
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.interactionbank.detail.keyword.b(this));
        this.x = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter(0, 1, 0);
        androidx.constraintlayout.widget.ConstraintLayout v0_9 = this.findViewById(com.yunke.home.R$id.rv);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "findViewById(...)");
        androidx.constraintlayout.widget.ConstraintLayout v0_10 = ((androidx.recyclerview.widget.RecyclerView) v0_9);
        v0_10.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 4));
        java.util.List v3_2 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v3_2, "getContext(...)");
        v0_10.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(4, com.android.lib.base.utils.j.b(v3_2, 12), 0));
        v0_10.setAdapter(this.x);
        if (this.z.size() <= 16) {
            androidx.constraintlayout.widget.ConstraintLayout v0_14 = this.x;
            if (v0_14 != null) {
                v0_14.a(this.z);
            }
        } else {
            androidx.constraintlayout.widget.ConstraintLayout v0_15 = this.x;
            if (v0_15 != null) {
                v0_15.a(this.z.subList(0, 16));
            }
        }
        this.y = new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter(new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$initViews$2(this));
        androidx.constraintlayout.widget.ConstraintLayout v0_20 = this.findViewById(com.yunke.home.R$id.rv_my);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_20, "findViewById(...)");
        androidx.constraintlayout.widget.ConstraintLayout v0_21 = ((androidx.recyclerview.widget.RecyclerView) v0_20);
        v0_21.setLayoutManager(new androidx.recyclerview.widget.GridLayoutManager(this.getContext(), 4));
        java.util.List v2_14 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_14, "getContext(...)");
        v0_21.addItemDecoration(new com.luck.picture.lib.decoration.GridSpacingItemDecoration(4, com.android.lib.base.utils.j.b(v2_14, 12), 0));
        v0_21.setAdapter(this.y);
        androidx.constraintlayout.widget.ConstraintLayout v0_22 = this.y;
        if (v0_22 != null) {
            v0_22.a(this.A);
        }
        ((androidx.constraintlayout.widget.ConstraintLayout) this.findViewById(com.yunke.home.R$id.cl_bottom)).setOnClickListener(new com.yunke.home.ui.interactionbank.detail.keyword.c(this));
        return;
    }

    public static final void S(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.p();
        return;
    }

    public static final void T(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        java.util.ArrayList v4_2 = new java.util.ArrayList();
        java.util.Iterator v0_5 = p3.x;
        if (v0_5 != null) {
            java.util.Iterator v0_6 = v0_5.g();
            if (v0_6 != null) {
                java.util.Iterator v0_0 = v0_6.iterator();
                while (v0_0.hasNext()) {
                    com.yunke.home.model.vo.ChooseLabelVO v1_5 = ((com.yunke.home.model.vo.ChooseLabelVO) v0_0.next());
                    if (v1_5.isChoose()) {
                        v4_2.add(v1_5);
                    }
                }
            }
        }
        java.util.Iterator v0_1 = p3.y;
        if (v0_1 != null) {
            java.util.Iterator v0_2 = v0_1.g();
            if (v0_2 != null) {
                java.util.Iterator v0_3 = v0_2.iterator();
                while (v0_3.hasNext()) {
                    com.yunke.home.model.vo.ChooseLabelVO v1_3 = ((com.yunke.home.model.vo.ChooseLabelVO) v0_3.next());
                    if (v1_3.isChoose()) {
                        v4_2.add(v1_3);
                    }
                }
            }
        }
        java.util.Iterator v0_4 = p3.w;
        if (v0_4 != null) {
            v0_4.b(v4_2);
        }
        p3.p();
        return;
    }

    public void D()
    {
        super.D();
        this.R();
        return;
    }

    public final void U(com.android.lib.base.data.Resource p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "resource");
        if (!(p3 instanceof p.b)) {
            if ((p3 instanceof p.a)) {
                int v0_6 = this.B;
                if (v0_6 != 0) {
                    v0_6.p();
                }
                this.A.add(((p.a) p3).c());
                com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter v2_1 = this.y;
                if (v2_1 != null) {
                    int v0_2;
                    if (v2_1.getItemCount() <= 0) {
                        v0_2 = 0;
                    } else {
                        v0_2 = (v2_1.getItemCount() - 1);
                    }
                    v2_1.e(v0_2, ((p.a) p3).c());
                }
            }
        } else {
            com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter v2_2 = this.B;
            if (v2_2 != null) {
                Object v3_5 = ((p.b) p3).a().getMessage();
                if (v3_5 == null) {
                    v3_5 = "添加失败";
                }
                v2_2.V(v3_5);
                return;
            }
        }
        return;
    }

    public final void V(java.util.List p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "remoteList");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "localList");
        java.util.List v0_2 = this.x;
        if (v0_2 == null) {
            this.z.clear();
            this.z.addAll(p2);
        } else {
            v0_2.a(p2);
        }
        java.util.List v2_1 = this.y;
        if (v2_1 == null) {
            this.A.clear();
            this.A.addAll(p3);
            return;
        } else {
            v2_1.a(p3);
            return;
        }
    }

    public final com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog W(com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.w = p2;
        return this;
    }

    public final void X()
    {
        int v1_3 = this.getContext();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v1_3, "getContext(...)");
        y1.a$a v0_7 = new com.yunke.home.ui.dialog.AddKeywordDialog(v1_3, "添加关键词");
        this.B = v0_7;
        v0_7.U(new com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelDialog$b(this));
        new y1.a$a(this.getContext()).p(Boolean.TRUE).h(0).o(0).k(0).d(this.B).J();
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_label;
    }

    public int getMaxHeight()
    {
        return ((int) (((float) com.lxj.xpopup.util.e.q(this.getContext())) * 1063675494));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
