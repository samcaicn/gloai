package com.yunke.home.ui.pasterbank.add.local;
public final class ShowLocalPasterBankAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;
    public final j4.l c;

    public ShowLocalPasterBankAdapter(j4.l p3, j4.l p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "onMenuClick");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "onItemClick");
        super(0, 1, 0);
        super.b = p3;
        super.c = p4;
        return;
    }

    public static synthetic void u(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter.y(p0, p1, p2);
        return;
    }

    public static synthetic void v(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter.x(p0, p1, p2);
        return;
    }

    public static final void x(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.b.invoke(Integer.valueOf(p1.getAbsoluteAdapterPosition()));
        return;
    }

    public static final void y(com.yunke.home.ui.pasterbank.add.local.ShowLocalPasterBankAdapter p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, android.view.View p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p0, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$viewHolder");
        p0.c.invoke(Integer.valueOf(p1.getAbsoluteAdapterPosition()));
        return;
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.db.table.PasterMaterialGroupEntity) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.model.db.table.PasterMaterialGroupEntity p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        com.yunke.home.ui.pasterbank.add.local.v v0_18 = ((com.yunke.home.databinding.ItemShowVideoBankSayBinding) p4.a()).ivShowChange;
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_18, "ivShowChange");
        x.c.r(v0_18);
        ((com.yunke.home.databinding.ItemShowVideoBankSayBinding) p4.a()).tvName.setText(p5.getGroupName());
        com.yunke.home.ui.pasterbank.add.local.v v0_4 = p5.getMaterialSceneCount();
        android.view.View v5_1 = p5.getMaterialPasterCount();
        StringBuilder v1_2 = new StringBuilder();
        v1_2.append("场景 <font color=\'#0375FF\'>");
        v1_2.append(v0_4);
        v1_2.append("</font> 贴片 <font color=\'#0375FF\'>");
        v1_2.append(v5_1);
        v1_2.append("</font>");
        android.view.View v5_4 = android.text.Html.fromHtml(v1_2.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_4, "fromHtml(...)");
        ((com.yunke.home.databinding.ItemShowVideoBankSayBinding) p4.a()).tvDetails.setText(v5_4);
        ((com.yunke.home.databinding.ItemShowVideoBankSayBinding) p4.a()).ivShowChange.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.u(this, p4));
        p4.itemView.setOnClickListener(new com.yunke.home.ui.pasterbank.add.local.v(this, p4));
        return;
    }

    public com.yunke.home.databinding.ItemShowVideoBankSayBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemShowVideoBankSayBinding v0_1 = com.yunke.home.databinding.ItemShowVideoBankSayBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
