package com.yunke.home.ui.interactionbank.detail.keyword;
public final class ChooseLabelAdapter extends com.android.lib.base.adapter.recycler.SimpleRecyclerAdapter {
    public final j4.a b;

    public ChooseLabelAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public ChooseLabelAdapter(j4.a p3)
    {
        super(0, 1, 0);
        super.b = p3;
        return;
    }

    public synthetic ChooseLabelAdapter(j4.a p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 0;
        }
        this(p1);
        return;
    }

    public static synthetic void u(com.yunke.home.model.vo.ChooseLabelVO p0, com.android.lib.base.adapter.recycler.BindingViewHolder p1, com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter p2, android.view.View p3)
    {
        com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter.w(p0, p1, p2, p3);
        return;
    }

    public static final void w(com.yunke.home.model.vo.ChooseLabelVO p1, com.android.lib.base.adapter.recycler.BindingViewHolder p2, com.yunke.home.ui.interactionbank.detail.keyword.ChooseLabelAdapter p3, android.view.View p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "$item");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "$viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "this$0");
        if ((!p1.getShowAddItem()) || (p2.getBindingAdapterPosition() != (p3.getItemCount() - 1))) {
            p1.setChoose((p1.isChoose() ^ 1));
            p3.notifyItemChanged(p2.getBindingAdapterPosition());
            return;
        } else {
            j4.a v1_2 = p3.b;
            if (v1_2 != null) {
                v1_2.invoke();
            }
            return;
        }
    }

    public bridge synthetic void n(com.android.lib.base.adapter.recycler.BindingViewHolder p1, Object p2)
    {
        this.v(p1, ((com.yunke.home.model.vo.ChooseLabelVO) p2));
        return;
    }

    public bridge synthetic androidx.viewbinding.ViewBinding t(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        return this.x(p1, p2);
    }

    public void v(com.android.lib.base.adapter.recycler.BindingViewHolder p4, com.yunke.home.model.vo.ChooseLabelVO p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "viewHolder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "item");
        if (!p5.getShowAddItem()) {
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).getRoot().setEnabled(p5.getChooseAble());
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setTextColor(((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.getContext().getColor(com.yunke.home.R$color.selector_common_check_text_color));
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setText(p5.getName());
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setSelected(p5.isChoose());
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).getRoot().setSelected(p5.isChoose());
        } else {
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setText("添加");
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setSelected(0);
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).getRoot().setSelected(0);
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).getRoot().setEnabled(1);
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setTextColor(android.graphics.Color.parseColor("#6C7B92"));
            ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).tvTypeComment.setCompoundDrawablesWithIntrinsicBounds(com.yunke.home.R$drawable.icon_add_keyword, 0, 0, 0);
        }
        ((com.yunke.home.databinding.ItemChooseLabelBinding) p4.a()).getRoot().setOnClickListener(new com.yunke.home.ui.interactionbank.detail.keyword.a(p5, p4, this));
        return;
    }

    public com.yunke.home.databinding.ItemChooseLabelBinding x(android.view.ViewGroup p1, android.view.LayoutInflater p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "parent");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "inflater");
        com.yunke.home.databinding.ItemChooseLabelBinding v0_3 = com.yunke.home.databinding.ItemChooseLabelBinding.inflate(p2, p1, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return v0_3;
    }
}
