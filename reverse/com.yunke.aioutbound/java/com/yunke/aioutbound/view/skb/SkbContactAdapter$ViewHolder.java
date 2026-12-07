package com.yunke.aioutbound.view.skb;
public final class SkbContactAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemSkbContactBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.aioutbound.view.skb.SkbContactAdapter c;

    public SkbContactAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemSkbContactBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.skb.SkbContactAdapter p4)
    {
        p2.getClass();
        p3.getClass();
        super(p2);
        super.a = p2;
        super.b = p3;
        super.c = p4;
        return;
    }

    public final void bindData(Object p17, int p18)
    {
        ((com.yunke.module_api.bean.SkbClueBean) p17).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = this.a;
        v2_3.tvPhone.setText(tm2.L(((com.yunke.module_api.bean.SkbClueBean) p17).getCellPhone()));
        v2_3.tvContactName.setText(((com.yunke.module_api.bean.SkbClueBean) p17).getName());
        v2_3.tvCompany.setText(((com.yunke.module_api.bean.SkbClueBean) p17).getCompanyName());
        v2_3.tvPosition.setText(((com.yunke.module_api.bean.SkbClueBean) p17).getPosition());
        wg0 v3_12 = ((com.yunke.module_api.bean.SkbClueBean) p17).getCreateAiCallTaskTime();
        if ((v3_12 != null) && (!kotlin.text.StringsKt.isBlank(v3_12))) {
            v2_3.tvAiCallTaskTime.setVisibility(0);
            wg0 v3_15 = v2_3.tvAiCallTaskTime;
            String v7_0 = ((com.yunke.module_api.bean.SkbClueBean) p17).getCreateAiCallTaskTime();
            try {
                java.util.Calendar v9_2 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(v7_0);
            } catch (Exception) {
                java.util.Calendar v10_1 = 0;
                java.util.Calendar v9_5 = kotlin.text.StringsKt.toDoubleOrNull(kotlin.text.StringsKt.trim(v7_0).toString());
                if (v9_5 == null) {
                    java.util.Calendar v9_6 = 0;
                } else {
                    v9_6 = Long.valueOf(((long) v9_5.doubleValue()));
                }
                if (v9_6 == null) {
                    if (v10_1 != null) {
                        String v4_5;
                        String v7_1 = java.util.Calendar.getInstance();
                        v7_1.getClass();
                        java.util.Calendar v9_7 = java.util.Calendar.getInstance();
                        v9_7.setTimeInMillis(v10_1.getTimeInMillis());
                        v9_7.set(11, 0);
                        v9_7.set(12, 0);
                        v9_7.set(13, 0);
                        v9_7.set(14, 0);
                        java.util.Calendar v14 = java.util.Calendar.getInstance();
                        v14.setTimeInMillis(v7_1.getTimeInMillis());
                        v14.set(11, 0);
                        v14.set(12, 0);
                        v14.set(13, 0);
                        v14.set(14, 0);
                        String v4_2 = ((int) ((v14.getTimeInMillis() - v9_7.getTimeInMillis()) / 86400000));
                        if (v4_2 > 3) {
                            if (v4_2 > 7) {
                                v4_5 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v10_1.getTime());
                                v4_5.getClass();
                            } else {
                                v4_5 = "近7天有外呼";
                            }
                        } else {
                            v4_5 = "近3天有外呼";
                        }
                        v7_0 = v4_5;
                    }
                    v3_15.setText(v7_0);
                } else {
                    java.util.Calendar v11_3 = java.util.Calendar.getInstance();
                    v11_3.setTimeInMillis(v9_6.longValue());
                    v10_1 = v11_3;
                }
            } catch (Exception) {
            }
            if (v9_2 == null) {
            } else {
                v10_1 = java.util.Calendar.getInstance();
                v10_1.setTime(v9_2);
            }
        } else {
            v2_3.tvAiCallTaskTime.setVisibility(8);
        }
        wg0 v3_2 = this.c;
        java.util.Date v5_4 = v2_3.cbSelect;
        if (!v3_2.f) {
            v5_4.setVisibility(8);
            v2_3.getRoot().setOnClickListener(new s04(this, p18, ((com.yunke.module_api.bean.SkbClueBean) p17), 2));
            v2_3.getRoot().setOnLongClickListener(new wg0(5, this, ((com.yunke.module_api.bean.SkbClueBean) p17)));
        } else {
            v5_4.setVisibility(0);
            v2_3.cbSelect.setChecked(v3_2.g.contains(((com.yunke.module_api.bean.SkbClueBean) p17).getId()));
            v2_3.cbSelect.setOnClickListener(new dt1(13, this, ((com.yunke.module_api.bean.SkbClueBean) p17)));
            v2_3.getRoot().setOnClickListener(new t01(this, 19));
        }
        return;
    }
}
