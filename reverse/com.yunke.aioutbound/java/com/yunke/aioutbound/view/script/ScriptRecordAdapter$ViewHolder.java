package com.yunke.aioutbound.view.script;
public final class ScriptRecordAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemScriptRecordBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;
    public final int d;

    public ScriptRecordAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemScriptRecordBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, int p4)
    {
        p2.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        super.d = p4;
        return;
    }

    public final void a(android.view.View p2, int p3, o p4)
    {
        int v0 = this.d;
        com.yunke.lib_common.listener.OnItemClickListener v1_1 = this.c;
        if (v0 < 0) {
            if (v1_1 != null) {
                v1_1.onItemClick(p2, p3, p4);
            }
        } else {
            if (v1_1 != null) {
                v1_1.onItemClick(p2, v0, p4);
                return;
            }
        }
        return;
    }

    public final void bindData(Object p8, int p9)
    {
        ((o) p8).getClass();
        android.widget.TextView v0_1 = this.b;
        int v2_17 = com.yunke.lib_common.util.DateUtil.INSTANCE;
        v0_1.tvEndTime.setText(v2_17.timestampToString(((long) ((o) p8).b())));
        v0_1.tvStartTime.setText(v2_17.timestampToString(((long) ((o) p8).h())));
        int v2_16 = this.a;
        if (!((o) p8).n()) {
            v0_1.getRoot().setBackground(v2_16.getContext().getDrawable(co3.shape_item_record_voice_bg));
            v0_1.progressBarCustom.setThumb(v2_16.getContext().getDrawable(co3.shape_seek_thumb_bg));
            v0_1.progressBarCustom.setProgressDrawable(v2_16.getContext().getDrawable(co3.shape_voice_progress));
        } else {
            v0_1.getRoot().setBackground(v2_16.getContext().getDrawable(co3.shape_item_record_voice_bg_red));
            v0_1.progressBarCustom.setThumb(v2_16.getContext().getDrawable(co3.shape_seek_thumb_bg_red));
            v0_1.progressBarCustom.setProgressDrawable(v2_16.getContext().getDrawable(co3.shape_voice_progress_red));
        }
        int v3_17 = v0_1.ibPlay;
        if (!((o) p8).l()) {
            if (!((o) p8).n()) {
                v3_17.setImageResource(ep3.ic_item_record_start);
            } else {
                v3_17.setImageResource(ep3.ic_item_record_start_red);
            }
        } else {
            if (!((o) p8).n()) {
                v3_17.setImageResource(ep3.ic_item_record_stop);
            } else {
                v3_17.setImageResource(ep3.ic_item_record_stop_red);
            }
        }
        int v2_2;
        v0_1.progressBarCustom.setEnabled(0);
        v0_1.progressBarCustom.setMax(((o) p8).b());
        v0_1.progressBarCustom.setProgress(((o) p8).h());
        r04 v1_32 = v0_1.tvTextContent;
        if (!((o) p8).m()) {
            v0_1.tvConvertText.setText(v2_16.getContext().getString(com.yunke.lib_common.R$string.convert_text));
            v2_2 = 8;
        } else {
            v0_1.tvTextContent.setText(((o) p8).j());
            v0_1.tvConvertText.setText(v2_16.getContext().getString(com.yunke.lib_common.R$string.cancel_convert_text));
            v2_2 = 0;
        }
        v1_32.setVisibility(v2_2);
        r04 v1_1 = v0_1.tvDelete;
        if (this.d < 0) {
            v1_1.setVisibility(0);
            v0_1.tvConvertText.setVisibility(0);
            v0_1.tvRecordingAgain.setVisibility(0);
            android.widget.TextView v4_3 = v0_1.tvRecordingAgain;
            if (((o) p8).a() != com.yunke.module_db.bean.DataSourceEnum.SERVER.getType()) {
                v4_3.setVisibility(0);
                v0_1.tvDelete.setVisibility(0);
            } else {
                v4_3.setVisibility(8);
                v0_1.tvDelete.setVisibility(8);
            }
        } else {
            v1_1.setVisibility(8);
            v0_1.tvConvertText.setVisibility(8);
            v0_1.tvRecordingAgain.setVisibility(8);
        }
        r04 v1_9 = v0_1.ibPlay;
        if (v1_9 != null) {
            v1_9.setOnClickListener(new r04(this, p9, ((o) p8), 0));
        }
        r04 v1_10 = v0_1.tvDelete;
        if (v1_10 != null) {
            v1_10.setOnClickListener(new r04(this, p9, ((o) p8), 1));
        }
        r04 v1_11 = v0_1.tvRecordingAgain;
        if (v1_11 != null) {
            v1_11.setOnClickListener(new r04(this, p9, ((o) p8), 2));
        }
        android.widget.TextView v0_0 = v0_1.tvConvertText;
        if (v0_0 != null) {
            v0_0.setOnClickListener(new r04(this, p9, ((o) p8), 3));
        }
        return;
    }
}
