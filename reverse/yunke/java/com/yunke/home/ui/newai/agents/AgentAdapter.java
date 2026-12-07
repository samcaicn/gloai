package com.yunke.home.ui.newai.agents;
public final class AgentAdapter extends com.chad.library.adapter4.BaseQuickAdapter {
    public final boolean a;

    public AgentAdapter()
    {
        this(0, 1, 0);
        return;
    }

    public AgentAdapter(boolean p3)
    {
        super(0, 1, 0);
        super.a = p3;
        return;
    }

    public synthetic AgentAdapter(boolean p1, int p2, kotlin.jvm.internal.DefaultConstructorMarker p3)
    {
        if ((p2 & 1) != 0) {
            p1 = 1;
        }
        this(p1);
        return;
    }

    public void m(com.yunke.home.ui.newai.agents.AgentAdapter$VH p4, int p5, com.yunke.home.model.response.Agent p6)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p4, "holder");
        if (p6 != null) {
            int v1_1;
            p4.a().tvName.setText(p6.getName());
            Integer v5_4 = p4.a().tvContent;
            int v0_0 = p6.getDescription();
            int v1_0 = p6.getPrompt();
            StringBuilder v2_1 = new StringBuilder();
            v2_1.append(v0_0);
            v2_1.append("\n");
            v2_1.append(v1_0);
            v5_4.setText(v2_1.toString());
            Integer v5_5 = p6.isChoose();
            int v0_3 = p4.a();
            if (v5_5 == null) {
                v1_1 = 8;
            } else {
                v1_1 = 0;
            }
            v0_3.ivHeadBg.setVisibility(v1_1);
            int v0_6 = p4.a().ivHead;
            if (!android.text.TextUtils.isEmpty(p6.getAvatar())) {
                com.bumptech.glide.Glide.with(this.getContext()).load(p6.getAvatar()).into(v0_6);
            } else {
                com.bumptech.glide.Glide.with(this.getContext()).load(Integer.valueOf(com.yunke.home.R$drawable.icon_szyg_ai_tx)).into(v0_6);
            }
            android.widget.TextView v6_7 = p4.a().slSetting;
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(v6_7, "slSetting");
            x.c.s(v6_7, this.a);
            android.widget.TextView v6_9 = p4.a().ivChoose;
            if (v5_5 == null) {
                v6_9.setText("启用");
                v6_9.setBackgroundResource(com.yunke.home.R$drawable.shape_digital_btn_outline_gray);
                v6_9.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.home.R$color.color_33));
            } else {
                v6_9.setText("已启用");
                v6_9.setBackgroundResource(com.yunke.home.R$drawable.shape_digital_btn_solid);
                v6_9.setTextColor(androidx.core.content.ContextCompat.getColor(this.getContext(), com.yunke.home.R$color.color_white));
            }
            Integer v5_2;
            android.widget.ImageView v4_2 = p4.a().ivAllBg;
            com.bumptech.glide.RequestBuilder v3_3 = com.bumptech.glide.Glide.with(this.getContext());
            if (v5_5 != null) {
                v5_2 = com.yunke.home.R$drawable.gif_choose_bg;
            } else {
                v5_2 = com.yunke.home.R$drawable.icon_auto_choose_item_only_bg;
            }
            v3_3.load(Integer.valueOf(v5_2)).into(v4_2);
            return;
        } else {
            return;
        }
    }

    public com.yunke.home.ui.newai.agents.AgentAdapter$VH n(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p1, "context");
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(p2, "parent");
        com.yunke.home.ui.newai.agents.AgentAdapter$VH v0_2 = new com.yunke.home.ui.newai.agents.AgentAdapter$VH;
        v0_2(p2, 0, 2, 0);
        return v0_2;
    }

    public bridge synthetic void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p1, int p2, Object p3)
    {
        this.m(((com.yunke.home.ui.newai.agents.AgentAdapter$VH) p1), p2, ((com.yunke.home.model.response.Agent) p3));
        return;
    }

    public bridge synthetic androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.content.Context p1, android.view.ViewGroup p2, int p3)
    {
        return this.n(p1, p2, p3);
    }
}
