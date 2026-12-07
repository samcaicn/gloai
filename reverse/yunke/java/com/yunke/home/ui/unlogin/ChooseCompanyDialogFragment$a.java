package com.yunke.home.ui.unlogin;
public final class ChooseCompanyDialogFragment$a extends com.chad.library.adapter4.BaseQuickAdapter {
    public final j4.a a;
    public int b;

    public ChooseCompanyDialogFragment$a(j4.a p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onSelectionChanged");
        super(0, 1, 0);
        super.a = p3;
        super.b = -1;
        return;
    }

    public static synthetic void m(boolean p0, com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a p1, String p2, int p3, android.view.View p4)
    {
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a.p(p0, p1, p2, p3, p4);
        return;
    }

    public static final void p(boolean p0, com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$a p1, String p2, int p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 != null) {
            j4.a v0_2 = p1.b;
            if (v0_2 != p3) {
                p1.b = p3;
                if (v0_2 >= null) {
                    p1.notifyItemChanged(v0_2);
                }
                p1.notifyItemChanged(p3);
                p1.a.invoke();
                return;
            } else {
                return;
            }
        } else {
            android.content.Context v3_1 = p1.getContext();
            if (p2 == 0) {
                p2 = p1.getContext().getString(com.yunke.home.R$string.login_company_unavailable);
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(p2, "getString(...)");
            } else {
                if (kotlin.text.StringsKt__StringsKt.W(p2)) {
                    p2 = 0;
                }
                if (p2 == 0) {
                }
            }
            com.android.lib.base.utils.l.a.d(v3_1, p2);
            return;
        }
    }

    public final com.yunke.base.model.account.CompanyOption n()
    {
        boolean v0_0 = this.b;
        if ((v0_0) && (v0_0 < this.getItemCount())) {
            com.yunke.base.model.account.CompanyOption v3_2 = ((com.yunke.base.model.account.CompanyOption) this.getItem(this.b));
            if ((v3_2 != null) && (kotlin.jvm.internal.Intrinsics.areEqual(v3_2.getCanLogin(), Boolean.TRUE))) {
                return v3_2;
            }
        }
        return 0;
    }

    public void o(com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$b p6, int p7, com.yunke.base.model.account.CompanyOption p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        if (p8 != null) {
            boolean v0_4 = p6.a().tvCompanyName;
            com.yunke.home.ui.unlogin.d v1_0 = p8.getCompanyName();
            int v2_0 = "";
            if (v1_0 == null) {
                v1_0 = p8.getCompanyCode();
                if (v1_0 == null) {
                    v1_0 = "";
                }
            } else {
                if (kotlin.text.StringsKt__StringsKt.W(v1_0)) {
                    v1_0 = 0;
                }
                if (v1_0 == null) {
                }
            }
            int v4_1;
            v0_4.setText(v1_0);
            boolean v0_2 = kotlin.jvm.internal.Intrinsics.areEqual(p8.getCanLogin(), Boolean.TRUE);
            String v8_1 = p8.getStatusMessage();
            int v3_1 = 0;
            if ((!v0_2) && ((v8_1 != null) && (!kotlin.text.StringsKt__StringsKt.W(v8_1)))) {
                v4_1 = 0;
            } else {
                v4_1 = 8;
            }
            p6.a().tvCompanyStatus.setVisibility(v4_1);
            com.yunke.home.ui.unlogin.d v1_4 = p6.a();
            if (v8_1 != null) {
                v2_0 = v8_1;
            }
            int v2_1;
            v1_4.tvCompanyStatus.setText(v2_0);
            if (!v0_2) {
                v2_1 = 1055286886;
            } else {
                v2_1 = 1065353216;
            }
            p6.itemView.setAlpha(v2_1);
            if (p7 == this.b) {
                v3_1 = 1;
            }
            p6.itemView.setSelected(v3_1);
            p6.itemView.setOnClickListener(new com.yunke.home.ui.unlogin.d(v0_2, this, v8_1, p7));
            return;
        } else {
            return;
        }
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.o(((com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$b) p1), p2, ((com.yunke.base.model.account.CompanyOption) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.q(p1, p2, p3);
    }

    public com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$b q(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$b v0_2 = new com.yunke.home.ui.unlogin.ChooseCompanyDialogFragment$b;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public final void r(int p1)
    {
        this.b = p1;
        return;
    }
}
