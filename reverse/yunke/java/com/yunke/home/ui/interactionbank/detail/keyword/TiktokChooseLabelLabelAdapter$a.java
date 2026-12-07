package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter$a implements com.chad.library.adapter4.BaseMultiItemAdapter$c {
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter a;

    public TiktokChooseLabelLabelAdapter$a(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p1)
    {
        this.a = p1;
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder a(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.i(p1, p2, p3);
    }

    public bridge synthetic void g(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.h(((com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherHeaderVH) p1), p2, ((com.yunke.home.ui.interactionbank.detail.keyword.f) p3));
        return;
    }

    public void h(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherHeaderVH p1, int p2, com.yunke.home.ui.interactionbank.detail.keyword.f p3)
    {
        String v3_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "holder");
        int v2_9 = p1.a().tvMyText;
        if (p3 == null) {
            v3_1 = 0;
        } else {
            String v3_6 = p3.a();
            if (v3_6 == null) {
            } else {
                v3_1 = v3_6.getName();
            }
        }
        String v3_5;
        v2_9.setText(v3_1);
        p1.a().tvEdit.setVisibility(0);
        if (com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
            v3_5 = "长按拖拽";
        } else {
            v3_5 = "";
        }
        int v0_3;
        p1.a().tvMessage.setText(v3_5);
        android.widget.TextView v1_2 = p1.a().tvEdit;
        if (!com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
            v0_3 = androidx.core.content.ContextCompat.getColor(this.a.getContext(), com.yunke.home.R$color.color_666666);
        } else {
            v0_3 = androidx.core.content.ContextCompat.getColor(this.a.getContext(), com.yunke.home.R$color.color_ffff0000);
        }
        v1_2.setTextColor(v0_3);
        return;
    }

    public com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherHeaderVH i(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding v0_3 = com.yunke.home.databinding.ItemTiktokMaterialLabelMyTitleBinding.inflate(android.view.LayoutInflater.from(p1), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherHeaderVH(v0_3);
    }
}
