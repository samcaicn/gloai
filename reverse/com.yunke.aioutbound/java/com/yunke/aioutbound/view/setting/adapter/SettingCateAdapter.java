package com.yunke.aioutbound.view.setting.adapter;
public final class SettingCateAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final v34 d;

    public SettingCateAdapter(com.yunke.lib_common.listener.OnItemClickListener p1, com.yunke.lib_common.listener.OnItemClickListener p2, com.yunke.lib_common.listener.OnItemClickListener p3, v34 p4)
    {
        p1.getClass();
        p2.getClass();
        this.a = p1;
        this.b = p2;
        this.c = p3;
        this.d = p4;
        return;
    }

    public synthetic SettingCateAdapter(com.yunke.lib_common.listener.OnItemClickListener p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.lib_common.listener.OnItemClickListener p4, v34 p5, int p6, kotlin.jvm.internal.DefaultConstructorMarker p7)
    {
        if ((p6 & 4) != 0) {
            p4 = 0;
        }
        if ((p6 & 8) != 0) {
            p5 = 0;
        }
        this(p2, p3, p4, p5);
        return;
    }

    public final int getItemViewType(int p1)
    {
        return ((x34) this.getMList().get(p1)).l();
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p8, int p9)
    {
        p8.getClass();
        if (p9 != 2) {
            com.yunke.aioutbound.databinding.ItemSettingCateBinding v2 = com.yunke.aioutbound.databinding.ItemSettingCateBinding.inflate(this.getLayoutInflater(p8), p8, 0);
            v2.getClass();
            return new com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter$ViewHolder(p8, v2, this.a, this.b, this.c, this.d);
        } else {
            com.yunke.aioutbound.databinding.ItemSettingTriggerTipBinding v7_2 = com.yunke.aioutbound.databinding.ItemSettingTriggerTipBinding.inflate(this.getLayoutInflater(p8), p8, 0);
            v7_2.getClass();
            return new com.yunke.aioutbound.view.setting.adapter.SettingCateAdapter$TipViewHolder(v7_2);
        }
    }
}
