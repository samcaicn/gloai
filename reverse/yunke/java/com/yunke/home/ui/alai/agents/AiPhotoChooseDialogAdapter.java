package com.yunke.home.ui.alai.agents;
public final class AiPhotoChooseDialogAdapter extends com.chad.library.adapter4.BaseQuickAdapter {

    public AiPhotoChooseDialogAdapter()
    {
        super(0, 1, 0);
        return;
    }

    public void m(com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter$VH p2, int p3, com.yunke.home.model.vo.EnterpriseEntity p4)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "holder");
        if (p4 != null) {
            String v3_1;
            String v3_7 = p4.isChoose();
            android.widget.ImageView v0_0 = p2.a();
            if (v3_7 == null) {
                v3_1 = 8;
            } else {
                v3_1 = 0;
            }
            v0_0.ivHeadChoose.setVisibility(v3_1);
            android.widget.ImageView v2_2 = p2.a().ivHead;
            if (!android.text.TextUtils.isEmpty(p4.getIcon())) {
                com.bumptech.glide.Glide.with(this.getContext()).load(p4.getIcon()).into(v2_2);
                return;
            } else {
                com.bumptech.glide.Glide.with(this.getContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_szyg_ai_tx)).into(v2_2);
                return;
            }
        } else {
            return;
        }
    }

    public com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter$VH n(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter$VH v0_2 = new com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.m(((com.yunke.home.ui.alai.agents.AiPhotoChooseDialogAdapter$VH) p1), p2, ((com.yunke.home.model.vo.EnterpriseEntity) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.n(p1, p2, p3);
    }
}
