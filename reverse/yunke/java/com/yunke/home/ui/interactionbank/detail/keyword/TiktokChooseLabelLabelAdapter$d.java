package com.yunke.home.ui.interactionbank.detail.keyword;
public final class TiktokChooseLabelLabelAdapter$d implements com.chad.library.adapter4.BaseMultiItemAdapter$c {
    public final synthetic com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter a;

    public TiktokChooseLabelLabelAdapter$d(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter p1)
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
        this.h(((com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherChannelHeaderVH) p1), p2, ((com.yunke.home.ui.interactionbank.detail.keyword.f) p3));
        return;
    }

    public void h(com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherChannelHeaderVH p3, int p4, com.yunke.home.ui.interactionbank.detail.keyword.f p5)
    {
        int v5_1;
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p3, "holder");
        android.widget.ImageView v4_4 = p3.a().tvContent;
        if (p5 == 0) {
            v5_1 = 0;
        } else {
            int v5_5 = p5.a();
            if (v5_5 == 0) {
            } else {
                v5_1 = v5_5.getName();
            }
        }
        int v5_4;
        v4_4.setText(v5_1);
        int v0 = 0;
        if (com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
            v5_4 = 0;
        } else {
            v5_4 = 8;
        }
        p3.a().ivAdd.setVisibility(v5_4);
        if (com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter.r(this.a)) {
            v0 = 8;
        }
        p3.a().ivOtherDel.setVisibility(v0);
        return;
    }

    public com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherChannelHeaderVH i(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.databinding.ItemTiktokMaterialLabelOtherChannelBinding v0_3 = com.yunke.home.databinding.ItemTiktokMaterialLabelOtherChannelBinding.inflate(android.view.LayoutInflater.from(p1), p2, 0);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v0_3, "inflate(...)");
        return new com.yunke.home.ui.interactionbank.detail.keyword.TiktokChooseLabelLabelAdapter$OtherChannelHeaderVH(v0_3);
    }
}
