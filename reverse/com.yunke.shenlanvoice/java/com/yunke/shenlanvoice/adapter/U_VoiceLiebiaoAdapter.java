package com.yunke.shenlanvoice.adapter;
public class U_VoiceLiebiaoAdapter extends androidx.recyclerview.widget.RecyclerView$Adapter {
    private final android.content.Context context;
    private java.util.List datas;
    private com.yunke.shenlanvoice.activity.VoicePlayerListener listener;
    private boolean selected;

    public U_VoiceLiebiaoAdapter(android.content.Context p1)
    {
        this.context = p1;
        return;
    }

    private String formatTime(int p5)
    {
        String v5_2 = (p5 % 3600000);
        int v2_3 = ((v5_2 / 60000) + ((p5 / 3600000) * 60));
        String v5_7 = ((v5_2 % 60000) / 1000);
        java.util.Formatter v0_1 = new java.util.Formatter();
        Object[] v1_2 = new Object[2];
        v1_2[0] = Integer.valueOf(v2_3);
        v1_2[1] = Integer.valueOf(v5_7);
        return v0_1.format("%02d:%02d", v1_2).toString();
    }

    public int getItemCount()
    {
        int v0_1;
        int v0_0 = this.datas;
        if (v0_0 != 0) {
            v0_1 = v0_0.size();
        } else {
            v0_1 = 0;
        }
        return v0_1;
    }

    public boolean isSelected()
    {
        return this.selected;
    }

    public synthetic void lambda$onBindViewHolder$0$U_VoiceLiebiaoAdapter(com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder p1, String p2, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3, android.view.View p4)
    {
        if (com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(p1).getVisibility() != 0) {
            com.yunke.shenlanvoice.activity.VoicePlayerListener v1_3 = this.listener;
            if (v1_3 != null) {
                v1_3.didSlectChaKanXq(p3);
            }
        } else {
            if (android.text.TextUtils.isEmpty(p2)) {
                p3.setSelect((p3.isSelect() ^ 1));
                com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(p1).setSelected(p3.isSelect());
                com.yunke.shenlanvoice.activity.VoicePlayerListener v1_2 = this.listener;
                if (v1_2 != null) {
                    v1_2.didSelectedCount(p3);
                }
            }
        }
        return;
    }

    public synthetic boolean lambda$onBindViewHolder$1$U_VoiceLiebiaoAdapter(com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder p1, String p2, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p3, android.view.View p4)
    {
        if ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(p1).getVisibility() == 8) && (android.text.TextUtils.isEmpty(p2))) {
            com.yunke.shenlanvoice.activity.VoicePlayerListener v1_5 = this.listener;
            if (v1_5 != null) {
                v1_5.didClickLongKehu(p3);
            }
        }
        return 1;
    }

    public synthetic void lambda$onBindViewHolder$2$U_VoiceLiebiaoAdapter(com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder p1, com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean p2, android.view.View p3)
    {
        if (com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(p1).getVisibility() == 8) {
            com.yunke.shenlanvoice.activity.VoicePlayerListener v1_3 = this.listener;
            if (v1_3 != null) {
                v1_3.didSelectedVoiceShowPop(p2);
            }
        }
        return;
    }

    public void onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder p6, int p7)
    {
        com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean v7_2 = ((com.yunke.shenlanvoice.model.U_VoiceEditVM$DataBean$PageBean) this.datas.get(p7));
        ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).mTvTitle.setText(v7_2.getTheme());
        ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).mTvTime.setText(v7_2.getCreatetime());
        android.widget.LinearLayout v0_1 = v7_2.getCustomer_Name();
        if (!android.text.TextUtils.isEmpty(v0_1)) {
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_kehu.setText(new StringBuilder().append("关联客户：").append(v0_1).toString());
            com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6)).setImageResource(2131492865);
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_kehu.setTextColor(android.graphics.Color.parseColor("#1A78FF"));
        } else {
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_kehu.setText("无关联客户");
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_kehu.setTextColor(android.graphics.Color.parseColor("#8B9BB3"));
            com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6)).setImageResource(2131165319);
            com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6)).setSelected(v7_2.isSelect());
        }
        ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_zcurrtion.setText(this.formatTime((v7_2.getVoicetime() * 1000)));
        int v3_1 = 0;
        if (v7_2.getType() != 1) {
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_shangchuan.setVisibility(8);
        } else {
            ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).tv_shangchuan.setVisibility(0);
        }
        com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$$ExternalSyntheticLambda0 v1_14 = com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$000(((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6));
        if (!this.selected) {
            v3_1 = 8;
        }
        v1_14.setVisibility(v3_1);
        ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).itemView.setOnClickListener(new com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$$ExternalSyntheticLambda1(this, ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6), v0_1, v7_2));
        ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6).itemView.setOnLongClickListener(new com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$$ExternalSyntheticLambda2(this, ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6), v0_1, v7_2));
        com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder.access$100(((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6)).setOnClickListener(new com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$$ExternalSyntheticLambda0(this, ((com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder) p6), v7_2));
        return;
    }

    public androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p3, int p4)
    {
        return new com.yunke.shenlanvoice.adapter.U_VoiceLiebiaoAdapter$ViewHolder(this, android.view.LayoutInflater.from(this.context).inflate(2131427422, p3, 0));
    }

    public void setDatas(java.util.List p1)
    {
        this.datas = p1;
        this.notifyDataSetChanged();
        return;
    }

    public void setListener(com.yunke.shenlanvoice.activity.VoicePlayerListener p1)
    {
        this.listener = p1;
        return;
    }

    public void setSelected(boolean p1)
    {
        this.selected = p1;
        this.notifyDataSetChanged();
        return;
    }
}
