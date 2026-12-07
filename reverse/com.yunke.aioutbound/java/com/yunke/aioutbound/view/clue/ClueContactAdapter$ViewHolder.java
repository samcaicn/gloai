package com.yunke.aioutbound.view.clue;
public final class ClueContactAdapter$ViewHolder extends com.yunke.module_base.view.adapter.BaseAdapter$BaseViewHolder {
    public final com.yunke.aioutbound.databinding.ItemClueContactBinding a;
    public final com.yunke.lib_common.listener.OnItemClickListener b;
    public final com.yunke.aioutbound.view.clue.ClueContactAdapter c;

    public ClueContactAdapter$ViewHolder(android.view.ViewGroup p1, com.yunke.aioutbound.databinding.ItemClueContactBinding p2, com.yunke.lib_common.listener.OnItemClickListener p3, com.yunke.aioutbound.view.clue.ClueContactAdapter p4)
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
        ((com.yunke.module_api.bean.JingClueBean) p17).getClass();
        androidx.constraintlayout.widget.ConstraintLayout v2_3 = this.a;
        v2_3.tvPhone.setText(tm2.L(((com.yunke.module_api.bean.JingClueBean) p17).getCellPhone()));
        v2_3.tvContactName.setText(((com.yunke.module_api.bean.JingClueBean) p17).getName());
        v2_3.tvCompany.setText(((com.yunke.module_api.bean.JingClueBean) p17).getCompanyName());
        v2_3.tvPosition.setText(((com.yunke.module_api.bean.JingClueBean) p17).getPosition());
        wg0 v3_12 = ((com.yunke.module_api.bean.JingClueBean) p17).getCreateAiCallTaskTime();
        if ((v3_12 != null) && (!kotlin.text.StringsKt.isBlank(v3_12))) {
            v2_3.tvAiCallTaskTime.setVisibility(0);
            wg0 v3_15 = v2_3.tvAiCallTaskTime;
            String v6_3 = ((com.yunke.module_api.bean.JingClueBean) p17).getCreateAiCallTaskTime();
            try {
                java.util.Locale v8_5 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).parse(v6_3);
            } catch (Exception) {
                java.util.Calendar v9_1 = 0;
                java.util.Locale v8_8 = kotlin.text.StringsKt.toDoubleOrNull(kotlin.text.StringsKt.trim(v6_3).toString());
                if (v8_8 == null) {
                    java.util.Locale v8_9 = 0;
                } else {
                    v8_9 = Long.valueOf(((long) v8_8.doubleValue()));
                }
                if (v8_9 == null) {
                    if (v9_1 != null) {
                        String v6_6 = java.util.Calendar.getInstance();
                        v6_6.getClass();
                        java.util.Locale v8_10 = java.util.Calendar.getInstance();
                        v8_10.setTimeInMillis(v9_1.getTimeInMillis());
                        v8_10.set(11, 0);
                        v8_10.set(12, 0);
                        v8_10.set(13, 0);
                        v8_10.set(14, 0);
                        java.util.Calendar v14 = java.util.Calendar.getInstance();
                        v14.setTimeInMillis(v6_6.getTimeInMillis());
                        v14.set(11, 0);
                        v14.set(12, 0);
                        v14.set(13, 0);
                        v14.set(14, 0);
                        String v6_0 = ((int) ((v14.getTimeInMillis() - v8_10.getTimeInMillis()) / 86400000));
                        if (v6_0 > 3) {
                            if (v6_0 > 7) {
                                v6_3 = new java.text.SimpleDateFormat("yyyy-MM-dd HH:mm:ss", java.util.Locale.getDefault()).format(v9_1.getTime());
                                v6_3.getClass();
                            } else {
                                v6_3 = "近7天有外呼";
                            }
                        } else {
                            v6_3 = "近3天有外呼";
                        }
                    }
                    v3_15.setText(v6_3);
                } else {
                    java.util.Calendar v10_4 = java.util.Calendar.getInstance();
                    v10_4.setTimeInMillis(v8_9.longValue());
                    v9_1 = v10_4;
                }
            } catch (Exception) {
            }
            if (v8_5 == null) {
            } else {
                v9_1 = java.util.Calendar.getInstance();
                v9_1.setTime(v8_5);
            }
        } else {
            v2_3.tvAiCallTaskTime.setVisibility(8);
        }
        wg0 v3_2 = this.c;
        java.util.Date v7_1 = v2_3.cbSelect;
        if (!v3_2.f) {
            v7_1.setVisibility(8);
            v2_3.getRoot().setOnClickListener(new n(this, p18, ((com.yunke.module_api.bean.JingClueBean) p17), 6));
            v2_3.getRoot().setOnLongClickListener(new wg0(0, this, ((com.yunke.module_api.bean.JingClueBean) p17)));
        } else {
            v7_1.setVisibility(0);
            v2_3.cbSelect.setChecked(v3_2.g.contains(((com.yunke.module_api.bean.JingClueBean) p17).getId()));
            v2_3.cbSelect.setOnClickListener(new m9(10, this, ((com.yunke.module_api.bean.JingClueBean) p17)));
            v2_3.getRoot().setOnClickListener(new i(this, 17));
        }
        return;
    }
}
