package com.yunke.aioutbound.view.main.script.backchannel;
public final class BackchannelClipAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemBackchannelClipBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final f d;

    public BackchannelClipAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemBackchannelClipBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, f p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public final void bindData(Object p6, int p7)
    {
        n v1_4;
        ((rj1) p6).getClass();
        android.widget.LinearLayout v0_0 = this.b;
        v0_0.tvText.setText(((rj1) p6).a);
        n v1_10 = v0_0.tvDuration;
        int v2_6 = ((rj1) p6).d;
        StringBuilder v4_1 = new StringBuilder();
        v4_1.append(v2_6);
        v4_1.append("ms");
        v1_10.setText(v4_1.toString());
        if (p7 != ((Number) this.d.invoke()).intValue()) {
            v1_4 = 0;
        } else {
            v1_4 = 1;
        }
        android.content.Context v3_0;
        if (v1_4 == null) {
            v3_0 = co3.shape_backchannel_chip;
        } else {
            v3_0 = co3.shape_backchannel_chip_playing;
        }
        n v1_6;
        v0_0.rootView.setBackgroundResource(v3_0);
        int v2_3 = v0_0.tvText;
        android.content.Context vtmp7 = this.a.getContext();
        if (v1_4 == null) {
            v1_6 = com.yunke.lib_common.R$color.app_text_color;
        } else {
            v1_6 = com.yunke.lib_common.R$color.app_theme_color;
        }
        v2_3.setTextColor(vtmp7.getColor(v1_6));
        v0_0.rootView.setOnClickListener(new n(this, p7, ((rj1) p6), 3));
        return;
    }
}
