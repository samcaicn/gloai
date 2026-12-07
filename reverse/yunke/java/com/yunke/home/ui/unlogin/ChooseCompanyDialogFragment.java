package com.yunke.home.ui.unlogin;
public final class ChooseCompanyDialogFragment extends com.lxj.xpopup.core.BottomPopupView {
    public com.lihang.ShadowLayout A;
    public final java.util.List w;
    public final com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a x;
    public j4.l y;
    public j4.a z;

    public ChooseCompanyDialogFragment(android.content.Context p2, java.util.List p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "options");
        super(p2);
        super.w = p3;
        super.x = new com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a(new com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$adapter$1(super));
        return;
    }

    public static synthetic void N(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment.T(p0, p1);
        return;
    }

    public static synthetic void O(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment.U(p0, p1);
        return;
    }

    public static synthetic void P(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment.S(p0, p1);
        return;
    }

    public static final synthetic void Q(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0)
    {
        p0.X();
        return;
    }

    private final void R()
    {
        j4.a v0 = this.z;
        if (v0 != null) {
            v0.invoke();
        }
        this.p();
        return;
    }

    public static final void S(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R();
        return;
    }

    public static final void T(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        p0.R();
        return;
    }

    public static final void U(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment p0, android.view.View p1)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        com.yunke.base.model.account.CompanyOption v1_2 = p0.x.n();
        if (v1_2 != null) {
            j4.l v0_1 = p0.y;
            if (v0_1 != null) {
                v0_1.invoke(v1_2);
            }
        }
        return;
    }

    public void D()
    {
        super.D();
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a v0_13 = ((androidx.recyclerview.widget.RecyclerView) this.findViewById(com.yunke.home.R$id.rv_company));
        v0_13.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this.getContext()));
        v0_13.setAdapter(this.x);
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a v0_2 = this.findViewById(com.yunke.home.R$id.sl_ok);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_2, "findViewById(...)");
        this.A = ((com.lihang.ShadowLayout) v0_2);
        ((android.widget.ImageView) this.findViewById(com.yunke.home.R$id.iv_closed)).setOnClickListener(new com.yunke.home.ui.unlogin.a(this));
        ((com.lihang.ShadowLayout) this.findViewById(com.yunke.home.R$id.sl_cancel)).setOnClickListener(new com.yunke.home.ui.unlogin.b(this));
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a v0_11 = this.A;
        if (v0_11 == null) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("okButton");
            v0_11 = 0;
        }
        v0_11.setOnClickListener(new com.yunke.home.ui.unlogin.c(this));
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a v0_14 = this.x;
        java.util.List v1_9 = this.w.iterator();
        int v2_0 = 0;
        while (v1_9.hasNext()) {
            if (!kotlin.jvm.internal.Intrinsics.areEqual(((com.yunke.base.model.account.CompanyOption) v1_9.next()).getCanLogin(), Boolean.TRUE)) {
                v2_0++;
            }
            v0_14.r(v2_0);
            this.x.submitList(this.w);
            this.X();
            return;
        }
        v2_0 = -1;
        v0_14.r(v2_0);
        this.x.submitList(this.w);
        this.X();
        return;
    }

    public final com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment V(j4.a p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.z = p2;
        return this;
    }

    public final com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment W(j4.l p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "listener");
        this.y = p2;
        return this;
    }

    public final void X()
    {
        int v0_2;
        if (this.x.n() == null) {
            v0_2 = 0;
        } else {
            v0_2 = 1;
        }
        int v1 = this.A;
        com.lihang.ShadowLayout v2 = 0;
        if (v1 == 0) {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("okButton");
            v1 = 0;
        }
        v1.setEnabled(v0_2);
        int v4_1 = this.A;
        if (v4_1 != 0) {
            v2 = v4_1;
        } else {
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException("okButton");
        }
        int v4_2;
        if (v0_2 == 0) {
            v4_2 = 1056964608;
        } else {
            v4_2 = 1065353216;
        }
        v2.setAlpha(v4_2);
        return;
    }

    public int getImplLayoutId()
    {
        return com.yunke.home.R$layout.dialog_choose_company;
    }

    public int getMaxHeight()
    {
        return ((int) (((double) com.lxj.xpopup.util.e.q(this.getContext())) * 4603579539098121011));
    }

    public int getMaxWidth()
    {
        return -1;
    }
}
