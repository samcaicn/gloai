package com.yunke.aioutbound.view.window.adapter;
public final class RecordPopupAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemRecordPopupBinding a;

    public RecordPopupAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemRecordPopupBinding p2)
    {
        p2.getClass();
        super(p2);
        super.a = p2;
        return;
    }

    public final void bindData(Object p2, int p3)
    {
        ((String) p2).getClass();
        android.widget.TextView v1_2 = this.a;
        if (v1_2 != null) {
            android.view.View v0 = v1_2.lineView;
            if (v0 != null) {
                int v3_1;
                if (p3 != 0) {
                    v3_1 = 0;
                } else {
                    v3_1 = 8;
                }
                v0.setVisibility(v3_1);
            }
        }
        v1_2.tvContent.setText(((String) p2));
        return;
    }
}
