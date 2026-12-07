package com.yunke.home.ui.pasterbank.add.local;
public final class AddPasterAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public final j4.l a;

    public AddPasterAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public AddPasterAdapter(j4.l p3)
    {
        super(0, 1, 0);
        super.a = p3;
        return;
    }

    public synthetic AddPasterAdapter(j4.l p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic void m(int p0, com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter.r(p0, p1, p2);
        return;
    }

    public static synthetic void n(int p0, com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter.s(p0, p1, p2);
        return;
    }

    public static synthetic void o(com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p0, int p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter.t(p0, p1, p2);
        return;
    }

    private final void p(int p4, int p5)
    {
        if ((this.getItems().size() > p4) && (this.getItems().size() > p5)) {
            int v0_4 = ((com.yunke.home.model.db.table.PasterMaterialEntity) this.getItems().get(p4)).getOrder();
            ((com.yunke.home.model.db.table.PasterMaterialEntity) this.getItems().get(p4)).setOrder(((com.yunke.home.model.db.table.PasterMaterialEntity) this.getItems().get(p5)).getOrder());
            ((com.yunke.home.model.db.table.PasterMaterialEntity) this.getItems().get(p5)).setOrder(v0_4);
            this.move(p4, p5);
        }
        return;
    }

    public static final void r(int p0, com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 > 0) {
            int v2_1 = (p0 - 1);
            void v1_1 = p1.p(p0, v2_1);
            v1_1.notifyItemChanged(p0);
            v1_1.notifyItemChanged(v2_1);
        }
        return;
    }

    public static final void s(int p0, com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "this$0");
        if (p0 <= p1.getItemCount()) {
            int v2_2 = (p0 + 1);
            void v1_1 = p1.p(p0, v2_2);
            v1_1.notifyItemChanged(p0);
            v1_1.notifyItemChanged(v2_2);
        }
        return;
    }

    public static final void t(com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter p0, int p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        j4.l v0_1 = p0.a;
        if (v0_1 != null) {
            v0_1.invoke(Integer.valueOf(p1));
        }
        return;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.q(((com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter$VH) p1), p2, ((com.yunke.home.model.db.table.PasterMaterialEntity) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.u(p1, p2, p3);
    }

    public void q(com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter$VH p6, int p7, com.yunke.home.model.db.table.PasterMaterialEntity p8)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "holder");
        if (p8 != null) {
            int v3_0;
            p6.a().tvName.setText(p8.getPasterName());
            android.widget.ImageView v0_1 = p6.a();
            com.yunke.home.ui.pasterbank.add.local.b v1_0 = 8;
            int v2 = 0;
            if (p7 != 0) {
                v3_0 = 0;
            } else {
                v3_0 = 8;
            }
            int v4_2;
            v0_1.ivUp.setVisibility(v3_0);
            if ((p7 != 0) && (p7 != (this.getItemCount() - 1))) {
                v4_2 = 0;
            } else {
                v4_2 = 8;
            }
            p6.a().vLine.setVisibility(v4_2);
            if ((p7 != 0) && (p7 != (this.getItemCount() - 1))) {
                v1_0 = 0;
            }
            p6.a().vLine02.setVisibility(v1_0);
            android.widget.ImageView v0_9 = p6.a().ivDown;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_9, "ivDown");
            if (p7 != (this.getItemCount() - 1)) {
                v2 = 1;
            }
            x.c.s(v0_9, v2);
            p6.a().ivUp.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.a(p7, this));
            p6.a().ivDown.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.b(p7, this));
            ((com.bumptech.glide.RequestBuilder) com.bumptech.glide.Glide.with(this.getContext()).load(p8.getFilePath()).centerCrop()).into(p6.a().ivImg);
            p6.a().clBase.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.c(this, p7));
            return;
        } else {
            return;
        }
    }

    public com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter$VH u(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter$VH v0_2 = new com.yunke.home.ui.pasterbank.add.local.AddPasterAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }
}
