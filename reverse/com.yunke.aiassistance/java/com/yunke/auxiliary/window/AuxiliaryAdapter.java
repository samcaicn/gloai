package com.yunke.auxiliary.window;
public final class AuxiliaryAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private java.util.List mList;

    public AuxiliaryAdapter(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mList");
        this.mList = p2;
        return;
    }

    public int getItemCount()
    {
        return this.mList.size();
    }

    public int getItemViewType(int p2)
    {
        if (((com.yunke.auxiliary.bean.ChatBean) this.mList.get(p2)).getType() != com.yunke.auxiliary.bean.ChatEnum.ME) {
            return 1;
        } else {
            return 0;
        }
    }

    public final java.util.List getMList()
    {
        return this.mList;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        if (!(p2 instanceof com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder)) {
            if ((p2 instanceof com.yunke.auxiliary.window.AuxiliaryAdapter$RightViewHolder)) {
                ((com.yunke.auxiliary.window.AuxiliaryAdapter$RightViewHolder) p2).bindData(((com.yunke.auxiliary.bean.ChatBean) this.mList.get(p3)), p3);
            }
            return;
        } else {
            ((com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder) p2).bindData(((com.yunke.auxiliary.bean.ChatBean) this.mList.get(p3)), p3);
            return;
        }
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p3, int p4, java.util.List p5)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "payloads");
        if ((((java.util.Collection) p5).isEmpty()) || (!(p3 instanceof com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder))) {
            super.onBindViewHolder(p3, p4, p5);
            return;
        } else {
            java.util.List v4_2 = ((com.yunke.auxiliary.bean.ChatBean) this.mList.get(p4));
            android.widget.TextView v5_2 = ((com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder) p3).getTvContent();
            android.content.Context v0_3 = ((com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder) p3).getParent().getContext();
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "getContext(...)");
            String v1_1 = v4_2.getContent();
            if (v1_1 == null) {
                v1_1 = "";
            }
            v5_2.setText(((com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder) p3).highlightKeywords$module_auxiliary_release(v0_3, v1_1, v4_2.getKeywords()));
            return;
        }
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "parent");
        if (p6 != 1) {
            android.view.View v5_1 = android.view.LayoutInflater.from(p5.getContext()).inflate(com.yunke.auxiliary.R$layout.item_chat_right, p5, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "inflate(...)");
            return ((androidx.recyclerview.widget.RecyclerView$ViewHolder) new com.yunke.auxiliary.window.AuxiliaryAdapter$RightViewHolder(v5_1));
        } else {
            android.view.LayoutInflater v0_5 = android.view.LayoutInflater.from(p5.getContext()).inflate(com.yunke.auxiliary.R$layout.item_chat_left, p5, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "inflate(...)");
            return ((androidx.recyclerview.widget.RecyclerView$ViewHolder) new com.yunke.auxiliary.window.AuxiliaryAdapter$LeftViewHolder(p5, v0_5));
        }
    }

    public final void setMList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.mList = p2;
        return;
    }
}
