package com.yunke.home.ui.liveStream.paster.remote;
public final class ChoosePasterRemoteAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.l b;

    public ChoosePasterRemoteAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public ChoosePasterRemoteAdapter(j4.l p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic ChoosePasterRemoteAdapter(j4.l p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.model.vo.ChoosePasterGroupVO p0, com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter.y(p0, p1, p2, p3);
        return;
    }

    public static synthetic void v(com.yunke.home.model.vo.ChoosePasterGroupVO p0, com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, android.view.View p3)
    {
        com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter.x(p0, p1, p2, p3);
        return;
    }

    public static final void x(com.yunke.home.model.vo.ChoosePasterGroupVO p1, com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if (!p1.getPasterSceneList().isEmpty()) {
            j4.l v1_1 = p2.b;
            if (v1_1 != null) {
                v1_1.invoke(Integer.valueOf(p3.getAbsoluteAdapterPosition()));
            }
            return;
        } else {
            Integer v2_3 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "分组内没有素材，请先去添加");
            return;
        }
    }

    public static final void y(com.yunke.home.model.vo.ChoosePasterGroupVO p1, com.yunke.home.ui.liveStream.paster.remote.ChoosePasterRemoteAdapter p2, com.android.lib.base.adapter.recycler.BindingViewHolder p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "this$0");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "$viewHolder");
        if (!p1.getPasterSceneList().isEmpty()) {
            j4.l v1_1 = p2.b;
            if (v1_1 != null) {
                v1_1.invoke(Integer.valueOf(p3.getAbsoluteAdapterPosition()));
            }
            return;
        } else {
            Integer v2_3 = p4.getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v2_3, "getContext(...)");
            com.android.lib.base.utils.l.a.d(v2_3, "分组内没有素材，请先去添加");
            return;
        }
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.w(p1, ((com.yunke.home.model.vo.ChoosePasterGroupVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.z(p1, p2);
    }

    public void w(com.android.lib.base.adapter.recycler.BindingViewHolder p5, com.yunke.home.model.vo.ChoosePasterGroupVO p6)
    {
        com.yunke.home.ui.liveStream.paster.remote.b v1_8;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p6, "item");
        ((com.yunke.home.databinding.ItemChoosePasterBankSayBinding) p5.a()).tvName.setText(p6.getName());
        android.widget.ImageView v0_2 = p6.getPasterSceneList().size();
        com.yunke.home.ui.liveStream.paster.remote.b v1_1 = p6.getPasterSceneList().size();
        StringBuilder v2_1 = new StringBuilder();
        v2_1.append("共<font color=\'#0375FF\'>");
        v2_1.append(v0_2);
        v2_1.append("</font>个场景<font color=\'#0375FF\'>");
        v2_1.append(v1_1);
        v2_1.append("</font>张贴片");
        android.widget.ImageView v0_7 = android.text.Html.fromHtml(v2_1.toString(), 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_7, "fromHtml(...)");
        ((com.yunke.home.databinding.ItemChoosePasterBankSayBinding) p5.a()).tvDetails.setText(v0_7);
        if (!p6.isChoose()) {
            v1_8 = com.yunke.home.R$drawable.icon_choose_no_item;
        } else {
            v1_8 = com.yunke.home.R$drawable.icon_choose_item;
        }
        ((com.yunke.home.databinding.ItemChoosePasterBankSayBinding) p5.a()).ivChoose.setImageResource(v1_8);
        p5.itemView.setOnClickListener(new com.yunke.home.ui.liveStream.paster.remote.a(p6, this, p5));
        ((com.yunke.home.databinding.ItemChoosePasterBankSayBinding) p5.a()).ivChoose.setOnClickListener(new com.yunke.home.ui.liveStream.paster.remote.b(p6, this, p5));
        return;
    }

    public com.yunke.home.databinding.ItemChoosePasterBankSayBinding z(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChoosePasterBankSayBinding v0_1 = com.yunke.home.databinding.ItemChoosePasterBankSayBinding.inflate(android.view.LayoutInflater.from(p1.getContext()), p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_1, "inflate(...)");
        return v0_1;
    }
}
