package com.yunke.module_auxiliary.window;
public final class AuxiliaryAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private boolean chatVisible;
    private java.util.List mList;

    public AuxiliaryAdapter(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "mList");
        this.mList = p2;
        this.chatVisible = 1;
        return;
    }

    public final boolean getChatVisible()
    {
        return this.chatVisible;
    }

    public int getItemCount()
    {
        int v0_1;
        if (!this.chatVisible) {
            v0_1 = 0;
        } else {
            v0_1 = this.mList.size();
        }
        return v0_1;
    }

    public int getItemViewType(int p2)
    {
        int v2_4;
        if (((com.yunke.module_auxiliary.bean.ChatBean) this.mList.get(p2)).getType() != com.yunke.module_auxiliary.bean.ChatEnum.ME) {
            v2_4 = 1;
        } else {
            v2_4 = 0;
        }
        return v2_4;
    }

    public final java.util.List getMList()
    {
        return this.mList;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        if (!(p2 instanceof com.yunke.module_auxiliary.window.AuxiliaryAdapter$LeftViewHolder)) {
            if ((p2 instanceof com.yunke.module_auxiliary.window.AuxiliaryAdapter$RightViewHolder)) {
                ((com.yunke.module_auxiliary.window.AuxiliaryAdapter$RightViewHolder) p2).bindData(((com.yunke.module_auxiliary.bean.ChatBean) this.mList.get(p3)), p3);
            }
        } else {
            ((com.yunke.module_auxiliary.window.AuxiliaryAdapter$LeftViewHolder) p2).bindData(((com.yunke.module_auxiliary.bean.ChatBean) this.mList.get(p3)), p3);
        }
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p5, int p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p5, "parent");
        if (p6 != 1) {
            android.view.View v5_1 = android.view.LayoutInflater.from(p5.getContext()).inflate(com.yunke.module_auxiliary.R$layout.item_chat_right, p5, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v5_1, "inflate(...)");
            return new com.yunke.module_auxiliary.window.AuxiliaryAdapter$RightViewHolder(v5_1);
        } else {
            android.view.LayoutInflater v0_5 = android.view.LayoutInflater.from(p5.getContext()).inflate(com.yunke.module_auxiliary.R$layout.item_chat_left, p5, 0);
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_5, "inflate(...)");
            return new com.yunke.module_auxiliary.window.AuxiliaryAdapter$LeftViewHolder(p5, v0_5);
        }
    }

    public final void setChatVisible(boolean p1)
    {
        this.chatVisible = p1;
        return;
    }

    public final void setMList(java.util.List p2)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "<set-?>");
        this.mList = p2;
        return;
    }

    public final void showChat(boolean p2)
    {
        if (this.chatVisible != p2) {
            this.chatVisible = p2;
            this.notifyDataSetChanged();
            return;
        } else {
            return;
        }
    }
}
