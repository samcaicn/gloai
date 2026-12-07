package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter$b implements com.chad.library.adapter4.BaseMultiItemAdapter$c {

    public TiktokChooseLabelLabelAdapter$b()
    {
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder a(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.i(p1, p2, p3);
    }

    public bridge synthetic void g(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.h(((com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyHeaderVH) p1), p2, ((com.yunke.home.ui.interactionbank.detail.keyword.f) p3));
        return;
    }

    public void h(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyHeaderVH p1, int p2, com.yunke.home.ui.interactionbank.detail.keyword.f p3)
    {
        String v2_0;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "holder");
        android.widget.TextView v0_6 = p1.a().tvMyText;
        if (p3 == null) {
            v2_0 = 0;
        } else {
            String v2_2 = p3.a();
            if (v2_2 == null) {
            } else {
                v2_0 = v2_2.getName();
            }
        }
        v0_6.setText(v2_0);
        p1.a().tvMessage.setText("");
        p1.a().tvEdit.setVisibility(8);
        return;
    }

    public com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyHeaderVH i(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding v0_3 = com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding.inflate(android.view.LayoutInflater.from(p1), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$MyHeaderVH(v0_3);
    }
}
