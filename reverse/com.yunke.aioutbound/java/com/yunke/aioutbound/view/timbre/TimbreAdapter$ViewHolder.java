package com.yunke.aioutbound.view.timbre;
public final class TimbreAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final android.view.ViewGroup a;
    public final com.yunke.aioutbound.databinding.ItemTimbreBinding b;
    public final com.yunke.lib_common.listener.OnItemClickListener c;

    public TimbreAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemTimbreBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p1;
        super.b = p2;
        super.c = p3;
        return;
    }

    public final void bindData(Object p9, int p10)
    {
        ((com.yunke.module_api.bean.TimbreBean) p9).getClass();
        int v1_13 = this.a;
        int v2_1 = this.b;
        if (!kotlin.text.StringsKt.Y(((com.yunke.module_api.bean.TimbreBean) p9).getResourceId(), "http")) {
            v2_1.ivHead.setImageResource(v1_13.getContext().getResources().getIdentifier(((com.yunke.module_api.bean.TimbreBean) p9).getResourceId(), "mipmap", v1_13.getContext().getPackageName()));
        } else {
            int v3_12 = v1_13.getContext();
            v3_12.getClass();
            com.yunke.lib_common.util.GlideUtil.INSTANCE.loadCircleImage(v3_12, ((com.yunke.module_api.bean.TimbreBean) p9).getResourceId(), v2_1.ivHead);
        }
        v2_1.tvName.setText(((com.yunke.module_api.bean.TimbreBean) p9).getName());
        int v3_14 = v2_1.ibPlay;
        if (!((com.yunke.module_api.bean.TimbreBean) p9).isPlaying()) {
            v3_14.setImageResource(ep3.ic_item_record_start);
        } else {
            v3_14.setImageResource(ep3.ic_item_record_stop);
        }
        int v3_17;
        v2_1.ibPlay.setEnabled(((com.yunke.module_api.bean.TimbreBean) p9).isAudioAvailable());
        int v4_3 = 1050253722;
        if (!((com.yunke.module_api.bean.TimbreBean) p9).isAudioAvailable()) {
            v3_17 = 1050253722;
        } else {
            v3_17 = 1065353216;
        }
        v2_1.ibPlay.setAlpha(v3_17);
        v2_1.tvDownload.setEnabled(((com.yunke.module_api.bean.TimbreBean) p9).isAudioAvailable());
        if (((com.yunke.module_api.bean.TimbreBean) p9).isAudioAvailable()) {
            v4_3 = 1065353216;
        }
        v2_1.tvDownload.setAlpha(v4_3);
        if (!((com.yunke.module_api.bean.TimbreBean) p9).isSelected()) {
            v2_1.getRoot().setBackground(v1_13.getContext().getDrawable(co3.shape_item_bg_white));
            v2_1.recordLayout.setVisibility(8);
            v2_1.cloneLine.setVisibility(8);
            v2_1.tvClone.setVisibility(8);
            v2_1.tvDownload.setVisibility(8);
        } else {
            int v5_5;
            v2_1.getRoot().setBackground(v1_13.getContext().getDrawable(co3.shape_item_timbre_bg_p));
            int v5_28 = com.yunke.lib_common.util.DateUtil.INSTANCE;
            v2_1.tvEndTime.setText(v5_28.timestampToString(((long) ((com.yunke.module_api.bean.TimbreBean) p9).getEndTime())));
            v2_1.tvStartTime.setText(v5_28.timestampToString(((long) ((com.yunke.module_api.bean.TimbreBean) p9).getStartTime())));
            v2_1.progressBarCustom.setEnabled(0);
            v2_1.progressBarCustom.setMax(((com.yunke.module_api.bean.TimbreBean) p9).getEndTime());
            v2_1.progressBarCustom.setProgress(((com.yunke.module_api.bean.TimbreBean) p9).getStartTime());
            if (((com.yunke.module_api.bean.TimbreBean) p9).getUrl().length() <= 0) {
                v5_5 = 8;
            } else {
                v5_5 = 0;
            }
            v2_1.recordLayout.setVisibility(v5_5);
            if (((com.yunke.module_api.bean.TimbreBean) p9).getVoiceType() != null) {
                android.widget.TextView v0_8 = ((com.yunke.module_api.bean.TimbreBean) p9).getVoiceType();
                int v5_7 = dl4.a.a();
                if ((v0_8 != null) && (v0_8.intValue() == v5_7)) {
                    v2_1.cloneLine.setVisibility(0);
                    v2_1.tvClone.setVisibility(0);
                    if (!((com.yunke.module_api.bean.TimbreBean) p9).getPendingClone()) {
                        v2_1.tvClone.setText(v1_13.getContext().getString(com.yunke.lib_common.R$string.reclone));
                        v2_1.tvDownload.setVisibility(0);
                        int v5_13 = v2_1.tvType;
                        if (((com.yunke.module_api.bean.TimbreBean) p9).getType().length() <= 0) {
                            v5_13.setVisibility(8);
                        } else {
                            v5_13.setText(((com.yunke.module_api.bean.TimbreBean) p9).getType());
                            v2_1.tvType.setVisibility(0);
                        }
                        int v5_14 = v2_1.tvContent;
                        if (((com.yunke.module_api.bean.TimbreBean) p9).getRemark().length() <= 0) {
                            v5_14.setVisibility(8);
                        } else {
                            v5_14.setText(((com.yunke.module_api.bean.TimbreBean) p9).getRemark());
                            v2_1.tvContent.setVisibility(0);
                        }
                        android.widget.TextView v0_28 = ((com.yunke.module_api.bean.TimbreBean) p9).getVoiceType();
                        int v5_17 = dl4.a.a();
                        if ((v0_28 == null) || (v0_28.intValue() != v5_17)) {
                            int v5_20 = dl4.b.a();
                            if ((v0_28 == null) || (v0_28.intValue() != v5_20)) {
                                v2_1.tvTag.setVisibility(8);
                            } else {
                                v2_1.tvTag.setVisibility(0);
                                v2_1.tvTag.setText(v1_13.getContext().getString(com.yunke.lib_common.R$string.enterprise));
                                v2_1.tvTag.setBackgroundResource(co3.shape_timbre_item_enterprise_tag);
                                v2_1.tvTag.setTextColor(fn0.a(v1_13.getContext(), un3.white));
                            }
                        } else {
                            v2_1.tvTag.setVisibility(0);
                            v2_1.tvTag.setText(v1_13.getContext().getString(com.yunke.lib_common.R$string.personal));
                            v2_1.tvTag.setBackgroundResource(co3.shape_timbre_item_personal_tag);
                            v2_1.tvTag.setTextColor(fn0.a(v1_13.getContext(), com.yunke.lib_common.R$color.app_theme_color));
                        }
                        v2_1.tvDownload.setOnClickListener(new cl4(this, p10, ((com.yunke.module_api.bean.TimbreBean) p9), 0));
                        v2_1.tvClone.setOnClickListener(new cl4(this, p10, ((com.yunke.module_api.bean.TimbreBean) p9), 1));
                        v2_1.ibPlay.setOnClickListener(new cl4(this, p10, ((com.yunke.module_api.bean.TimbreBean) p9), 2));
                        v2_1.getRoot().setOnClickListener(new cl4(this, p10, ((com.yunke.module_api.bean.TimbreBean) p9), 3));
                        return;
                    } else {
                        v2_1.tvDownload.setVisibility(4);
                        v2_1.tvClone.setText(v1_13.getContext().getString(com.yunke.lib_common.R$string.cloning));
                    }
                }
            }
            v2_1.tvDownload.setVisibility(8);
            v2_1.cloneLine.setVisibility(8);
            v2_1.tvClone.setVisibility(8);
        }
    }
}
