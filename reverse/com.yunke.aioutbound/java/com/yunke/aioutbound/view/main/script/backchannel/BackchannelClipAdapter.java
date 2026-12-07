package com.yunke.aioutbound.view.main.script.backchannel;
public final class BackchannelClipAdapter extends com.yunke.module_base.view.adapter.BaseAdapter {
    public final com.yunke.lib_common.listener.OnItemClickListener a;
    public int b;

    public BackchannelClipAdapter(com.yunke.lib_common.listener.OnItemClickListener p1)
    {
        p1.getClass();
        this.a = p1;
        this.b = -1;
        return;
    }

    public final int f(rj1 p3)
    {
        int v2_2 = this.getMList().iterator();
        int v0 = 0;
        while (v2_2.hasNext()) {
            if (((rj1) v2_2.next()) != p3) {
                v0++;
            } else {
                return v0;
            }
        }
        return -1;
    }

    public final androidx.recyclerview.widget.RecyclerView$ViewHolder onCreateViewHolder(android.view.ViewGroup p4, int p5)
    {
        p4.getClass();
        com.yunke.aioutbound.databinding.ItemBackchannelClipBinding v0_1 = com.yunke.aioutbound.databinding.ItemBackchannelClipBinding.inflate(this.getLayoutInflater(p4), p4, 0);
        v0_1.getClass();
        return new com.yunke.aioutbound.view.main.script.backchannel.BackchannelClipAdapter$ViewHolder(p4, v0_1, this.a, new f(this, 5));
    }
}
